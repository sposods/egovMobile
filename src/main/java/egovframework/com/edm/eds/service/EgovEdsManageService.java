package egovframework.com.edm.eds.service;

import java.util.List;

import egovframework.com.edm.edm.service.EdmManageDefaultVO;
import egovframework.com.edm.edm.service.EdmManageVO;


/**
 *
 * 지출현황을 처리하는 비즈니스 구현 클래스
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
public interface EgovEdsManageService {

    /**
	 * 지출현황 조회한다.
	 * @param vo
	 * @return 조회한 글
	 * @exception Exception
	 */
	List<?> selectEdsList(EdmManageDefaultVO vo) throws Exception;

}

