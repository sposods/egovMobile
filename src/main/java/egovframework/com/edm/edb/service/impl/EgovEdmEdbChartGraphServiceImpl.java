package egovframework.com.edm.edb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.egovframe.rte.fdl.idgnr.EgovIdGnrService;
import org.springframework.stereotype.Service;

import egovframework.com.edm.edb.service.EdmEdbChartGraph;
import egovframework.com.edm.edb.service.EdmEdbChartGraphVO;
import egovframework.com.edm.edb.service.EgovEdmEdbChartGraphService;
import egovframework.mbl.com.mcg.service.ChartGraph;

/**
 * 개요
 * - 모바일 차트/그래프에 대한 Service Interface를 구현한다.
 *
 * 상세내용
 * - 차트/그래프 데이터에 대한 등록, 수정, 삭제, 조회 기능을 제공한다.
 * - 차트/그래프 데이터에 대한 조회기능은 목록, 상세조회로 구분된다.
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
 *   2011.08.16  정홍규          최초 생성
 *
 * </pre>
 */

@Service("EdmEdbChartGraphService")
public class EgovEdmEdbChartGraphServiceImpl extends EgovAbstractServiceImpl implements
        EgovEdmEdbChartGraphService {

    /**
     * EdmEdbChartGraphDAO
     */
    @Resource(name = "EdmEdbChartGraphDAO")
    private EdmEdbChartGraphDAO edmEdbChartGraphDAO;

    /** ID Generation */
    @Resource(name = "egovChartGraphIdGnrService")
    private EgovIdGnrService idgenService;

    /**
     * 차트/그래프 데이터 상세 조회 관련 비즈니스 구현 메서드
     * @param dmEdbChartGraphData
     * @return Chart/Graph 차트/그래프 데이터
     * @throws Exception
     */
    @Override
	public EdmEdbChartGraph selectEdmEdbChartGraph(EdmEdbChartGraph dmEdbChartGraph) throws Exception {
    	EdmEdbChartGraph ret =
            edmEdbChartGraphDAO.selectEdmEdbChartGraph(dmEdbChartGraph);
        return ret;
    }

    /**
     * 차트/그래프 데이터 목록 조회 관련 비즈니스 구현 메서드
     * @param searchVO
     * @return List 차트/그래프 데이터 목록
     * @throws Exception
     */
    @Override
	public List<?> selectEdmEdbChartGraphList(EdmEdbChartGraphVO searchVO) throws Exception {
        return edmEdbChartGraphDAO.selectEdmEdbChartGraphList(searchVO);
    }

    /**
     * 차트/그래프 데이터의 총 갯수를 조회한다.
     * @param searchVO
     * @return int
     */
    @Override
	public int selectEdmEdbChartGraphListTotCnt(EdmEdbChartGraphVO searchVO)
            throws Exception {
        return edmEdbChartGraphDAO.selectEdmEdbChartGraphListTotCnt(searchVO);
    }
}
