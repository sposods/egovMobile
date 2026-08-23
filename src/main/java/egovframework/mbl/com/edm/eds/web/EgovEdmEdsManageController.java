package egovframework.mbl.com.edm.eds.web;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.property.EgovPropertyService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import egovframework.com.cmm.ComDefaultCodeVO;
import egovframework.com.cmm.EgovMessageSource;
import egovframework.com.cmm.LoginVO;
import egovframework.com.cmm.service.EgovCmmUseService;
import egovframework.com.cmm.util.EgovUserDetailsHelper;
import egovframework.com.edm.edm.service.EdmManageDefaultVO;
import egovframework.com.edm.edm.service.EdmManageVO;
import egovframework.com.edm.eds.service.EgovEdsManageService;
import egovframework.mbl.com.cmm.annotation.IncludedMblInfo;

/**
 *
 * 지출현황를 처리하는 Controller 클래스
 * @author 이율경
 * @since 2011.08.05
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    --------    ---------------------------
 *   2011.08.05  이율경          최초 생성
 *
 * </pre>
 */
@Controller
public class EgovEdmEdsManageController {

    @Resource(name = "EdsManageService")
    private EgovEdsManageService edsManageService;

    /** EgovPropertyService */
    @Resource(name = "propertiesService")
    protected EgovPropertyService propertiesService;

	/** EgovMessageSource */
    @Resource(name="egovMessageSource")
    EgovMessageSource egovMessageSource;

	@Resource(name="EgovCmmUseService")
	private EgovCmmUseService cmmUseService;

    /**
     * 지출관리목록 조회한다.
     * @param searchVO
     * @param model
     * @return mbl/com/edm/edm/EgovEdsManageListInqire
     * @throws Exception
     */

    @RequestMapping(value="/edm/eds/EgovEdsManageListInqire.mdo")
    public String selectEdsManageList(@ModelAttribute("searchVO") EdmManageDefaultVO searchVO,
			@ModelAttribute("edmManageVO") EdmManageVO edmManageVO,
			@RequestParam Map<?, ?> commandMap,
            ModelMap model)
    throws Exception {

        // 권한 체크
        Boolean isAuthenticated = EgovUserDetailsHelper.isAuthenticated();
        if(!isAuthenticated) {
            // return "com/uat/uia/EgovLoginUsr";
            // modelAndView.setViewName("egovframework/mbl/com/uat/uia/EgovLoginUsr");
            return "egovframework/mbl/com/uat/uia/EgovLoginUsr";
        }
        
        
        // 로그인VO에서  사용자 정보 가져오기
        LoginVO	loginVO = (LoginVO)EgovUserDetailsHelper.getAuthenticatedUser();

    	String	uniqId = loginVO.getUniqId();
        String	mberNm 	= loginVO.getName();					// 사용자명
        searchVO.setUniqId(uniqId);						// 작성자명
        edmManageVO.setUniqId(uniqId);
        edmManageVO.setMberNm(mberNm);	

    	model.addAttribute("edmManageVO", edmManageVO);

		
		// 1. 현재 날짜 구하기
        LocalDate today = LocalDate.now();
        // 2. 한달 전, 한달 후 계산하기
        LocalDate startLocalDate = today.minusMonths(1);
        LocalDate endLocalDate = today.plusMonths(1);
        // 3. 포맷터 정의 (yyyy.MM.dd 형식)
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        // 4. String 형식으로 변환
        String startdt = startLocalDate.format(formatter);
        String enddt = endLocalDate.format(formatter);
        if(searchVO.getSearchExpenseStartDt() == null || searchVO.getSearchExpenseStartDt().isEmpty()) {
        	searchVO.setSearchExpenseStartDt(startdt);
        }
        if(searchVO.getSearchExpenseEndDt() == null || searchVO.getSearchExpenseEndDt().isEmpty()) {
        	searchVO.setSearchExpenseEndDt(enddt);
        }
        if(searchVO.getSearchCondition() == null || searchVO.getSearchCondition().isEmpty()) {
        	searchVO.setSearchCondition("categoryNm");
        }

        List<?> edsManageList = edsManageService.selectEdsList(searchVO);
        model.addAttribute("edsManageList", edsManageList);
        
		model.addAttribute("searchVO", searchVO);
    	
    	return "egovframework/mbl/com/edm/eds/EgovEdsManageListInqire";

    }
    
    @IncludedMblInfo(name="지출관리",order = 201 ,gid = 20)
    @RequestMapping(value="/edm/eds/EgovEdsManageListInqire33.mdo")
    public String selectEdsManageList33(
    		@ModelAttribute("searchVO") EdmManageDefaultVO searchVO,
    		ModelMap model)
    throws Exception {

        // 권한 체크
        Boolean isAuthenticated = EgovUserDetailsHelper.isAuthenticated();
        if(!isAuthenticated) {
            return "egovframework/mbl/com/uat/uia/EgovLoginUsr";
        }
        
    	// 로그인VO에서  사용자 정보 가져오기
    	LoginVO	loginVO = (LoginVO)EgovUserDetailsHelper.getAuthenticatedUser();
    	String	uniqId = loginVO.getUniqId();
		searchVO.setUniqId(uniqId);
		
		// 1. 현재 날짜 구하기
        LocalDate today = LocalDate.now();
        // 2. 한달 전, 한달 후 계산하기
        LocalDate startLocalDate = today.minusMonths(1);
        LocalDate endLocalDate = today.plusMonths(1);
        // 3. 포맷터 정의 (yyyy.MM.dd 형식)
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        // 4. String 형식으로 변환
        String startdt = startLocalDate.format(formatter);
        String enddt = endLocalDate.format(formatter);
        searchVO.setSearchExpenseStartDt(startdt);
        searchVO.setSearchExpenseEndDt(enddt);
        
        List<?> edsManageList = edsManageService.selectEdsList(searchVO);
//        List<?> edmManageList = new ArrayList<>();

        model.addAttribute("edsManageList", edsManageList);
        model.addAttribute("listSize", edsManageList.size());

		model.addAttribute("searchVO", searchVO);

        return "egovframework/mbl/com/edm/eds/EgovEdsManageListInqire";

    }
}
