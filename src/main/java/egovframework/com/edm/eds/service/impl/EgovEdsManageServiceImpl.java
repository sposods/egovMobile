package egovframework.com.edm.eds.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.stereotype.Service;

import egovframework.com.edm.edm.service.EdmManageDefaultVO;
import egovframework.com.edm.edm.service.EdmManageVO;
import egovframework.com.edm.eds.service.EgovEdsManageService;


/**
 *
 * 지출현황을 처리하는  구현 클래스
 * @author 공통서비스 개발팀 박정규
 * @since 2009.04.01
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    --------    ---------------------------
 *   2009.04.01  박정규          최초 생성
 *
 * </pre>
 */
@Service("EdsManageService")
public class EgovEdsManageServiceImpl extends EgovAbstractServiceImpl implements
        EgovEdsManageService {

    @Resource(name="EdsManageDAO")
    private EdsManageDAO EdsManageDAO;

    /**
	 * 지출현황 조회한다.
	 * @param vo
	 * @return 조회한 글
	 * @exception Exception
	 */
    @Override
	public List<?> selectEdsList(EdmManageDefaultVO searchVO) throws Exception {
        return EdsManageDAO.selectEdsList(searchVO);
    }
}
