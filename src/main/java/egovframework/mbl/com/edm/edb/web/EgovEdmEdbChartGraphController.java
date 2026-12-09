package egovframework.mbl.com.edm.edb.web;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.property.EgovPropertyService;
import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.multipart.MultipartHttpServletRequest;
import org.springframework.web.servlet.ModelAndView;
import org.springmodules.validation.commons.DefaultBeanValidator;

import egovframework.com.cmm.LoginVO;
import egovframework.com.cmm.util.EgovUserDetailsHelper;
import egovframework.com.edm.edb.service.EdmEdbChartGraph;
import egovframework.com.edm.edb.service.EdmEdbChartGraphVO;
import egovframework.com.edm.edb.service.EgovEdmEdbChartGraphService;
import egovframework.com.edm.edm.service.EdmManageDefaultVO;
import egovframework.mbl.com.cmm.annotation.IncludedMblInfo;

/**
 * 개요
 * - 차트/그래프 데이터에 대한 Controller를 정의한다.
 *
 * 상세내용
 * - 차트/그래프 데이터에 대한 등록, 수정, 삭제, 조회 요청 사항을 Service와 매핑 처리한다.
 * @author 정홍규
 * @since 2011.08.16
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    --------    ---------------------------
 *   2010.08.16  정홍규          최초 생성
 *
 * </pre>
 */

@Controller
public class EgovEdmEdbChartGraphController {

    /**
     * EgovEdmEdbChartGraphService
     */
    @Resource(name = "EdmEdbChartGraphService")
    private EgovEdmEdbChartGraphService edmEdbChartGraphService;

    /** EgovPropertyService */
    @Resource(name = "propertiesService")
    protected EgovPropertyService propertiesService;

    @Autowired
    private DefaultBeanValidator beanValidator;

    /**
     * 모바일 차트/그래프 화면으로 이동한다.
     * @param model
     * @return "/edm/edb/EgovMobileEdmEdbChartGraph"
     * @throws Exception
     */
    @IncludedMblInfo(name="모바일 차트/그래프",order = 405 ,gid = 40)
    @RequestMapping(value = "/edm/edb/goMobileEdmEdbChartGraph.mdo")
    public String goMobileEdmEdbChartGraph(@ModelAttribute("searchVO") EdmEdbChartGraphVO searchVO, ModelMap model) throws Exception {
    	// 권한 체크
        Boolean isAuthenticated = EgovUserDetailsHelper.isAuthenticated();
        if(!isAuthenticated) {
        	return "egovframework/mbl/com/uat/uia/EgovLoginUsr";
        }

        //EdmEdbChartGraphVO searchVO = new EdmEdbChartGraphVO();
        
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

        return "egovframework/mbl/com/edm/edb/EgovMobileEdmEdbChartGraph";
    }

    /**
     * 모바일 차트/그래프 데이터 목록 조회 Service interface 호출 및 결과를
     * 반환한다.(JSON 통신)
     * @param model
     * @return ModelAndView
     * @throws Exception
     */
    @RequestMapping(value = "/edm/edb/selectMobileEdmEdbChartGraphList.mdo")
    public ModelAndView selectMobileEdmEdbChartGraphList(@ModelAttribute("searchVO") EdmEdbChartGraphVO searchVO, ModelMap model)
            throws Exception {

        ModelAndView modelAndView = new ModelAndView("jsonView");

        //EdmEdbChartGraphVO searchVO = new EdmEdbChartGraphVO();
        
        searchVO.setFirstIndex(0);
        searchVO.setRecordCountPerPage(1000);

        // 권한 체크
        Boolean isAuthenticated = EgovUserDetailsHelper.isAuthenticated();
        if(isAuthenticated) {
        	// 로그인VO에서  사용자 정보 가져오기
        	LoginVO	loginVO = (LoginVO)EgovUserDetailsHelper.getAuthenticatedUser();
        	String	uniqId = loginVO.getUniqId();
    		searchVO.setUniqId(uniqId);
            searchVO.setCategoryId("EXPM04");
            
            List<?> EdmEdbChartGraphList = edmEdbChartGraphService.selectEdmEdbChartGraphList(searchVO);
            modelAndView.addObject("resultList", EdmEdbChartGraphList);
            
        } else {
             modelAndView.setViewName("egovframework/mbl/com/uat/uia/EgovLoginUsr");
        }
        
        return modelAndView;
    }


}
