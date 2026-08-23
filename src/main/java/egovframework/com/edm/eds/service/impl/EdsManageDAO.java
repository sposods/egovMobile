package egovframework.com.edm.eds.service.impl;

import java.util.List;

import org.springframework.stereotype.Repository;

import egovframework.com.cmm.service.impl.EgovComAbstractDAO;
import egovframework.com.edm.edm.service.EdmManageDefaultVO;
import egovframework.com.edm.edm.service.EdmManageVO;

/**
 *
 * 지출현황을 처리하는 DAO 클래스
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
@Repository("EdsManageDAO")
public class EdsManageDAO extends EgovComAbstractDAO {

	/**
	 * 지출현황 조회한다.
	 * @param vo
	 * @return 조회한 글
	 * @exception Exception
	 */
	public List<?> selectEdsList(EdmManageDefaultVO searchVO) throws Exception {

		return list("EdsManageDAO.selectEdsList", searchVO);
		
	}
}
