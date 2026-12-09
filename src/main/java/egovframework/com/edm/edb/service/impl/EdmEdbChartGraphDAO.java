package egovframework.com.edm.edb.service.impl;

import java.util.List;

import org.springframework.stereotype.Repository;

import egovframework.com.cmm.service.impl.EgovComAbstractDAO;
import egovframework.com.edm.edb.service.EdmEdbChartGraph;
import egovframework.com.edm.edb.service.EdmEdbChartGraphVO;

/**
 * 개요
 * - 차트/그래프 데이터에 대한 DB상의 접근, 변경을 처리한다.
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

@Repository("EdmEdbChartGraphDAO")
public class EdmEdbChartGraphDAO extends EgovComAbstractDAO {

    /**
     * 차트/그래프 데이터 상세 DB 조회 메서드
     * @param chartGraphVO
     * @return ChartGraphVO 차트/그래프 데이터
     * @throws Exception
     */
    public EdmEdbChartGraph selectEdmEdbChartGraph(EdmEdbChartGraph chartGraph) throws Exception {
        return (EdmEdbChartGraph) selectOne("EdmEdbChartGraphDAO.selectEdmEdbChartGraph",
            chartGraph);
    }

    /**
     * 차트/그래프 데이터 목록 DB 조회 메서드
     * @param chartGraphVO
     * @return List 차트/그래프 데이터 목록
     * @throws Exception
     */
    public List<?> selectEdmEdbChartGraphList(EdmEdbChartGraphVO searchVO) throws Exception {
        return list("EdmEdbChartGraphDAO.selectEdmEdbChartGraphList", searchVO);
    }

    /**
     * 차트/그래프 데이터의 총 갯수를 조회한다.
     * @param searchVO
     * @return int
     * @throws Exception
     */
    public int selectEdmEdbChartGraphListTotCnt(EdmEdbChartGraphVO searchVO)
            throws Exception {
        return (Integer) selectOne(
            "EdmEdbChartGraphDAO.selectEdmEdbChartGraphListTotCnt", searchVO);
    }
}
