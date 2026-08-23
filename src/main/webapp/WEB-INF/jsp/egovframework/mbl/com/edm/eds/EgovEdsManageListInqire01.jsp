<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
    
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="validator" uri="http://www.springmodules.org/tags/commons-validator" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!DOCTYPE html>
<html>
	<head>
		<meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no">
		<title>지출현황조회</title>
	
 		<link rel="stylesheet" href="${pageContext.request.contextPath}/css/egovframework/mbl/cmm/jquery.mobile-1.4.5.css"/>
		<link rel="stylesheet" href="${pageContext.request.contextPath}/css/egovframework/mbl/cmm/EgovMobile-1.4.5.css"/>
		<link rel="stylesheet" href="${pageContext.request.contextPath}/css/egovframework/mbl/com/uss/ussCommon.css"/>
		<script type="text/javascript" src="${pageContext.request.contextPath}/js/egovframework/mbl/cmm/jquery-1.11.2.js"></script>
		
		 
		<script type="text/javascript" src="${pageContext.request.contextPath}/js/egovframework/mbl/cmm/jquery.mobile-1.4.5.js"></script>
		<script type="text/javascript" src="${pageContext.request.contextPath}/js/egovframework/mbl/cmm/EgovMobile-1.4.5.js"></script>
		<script type="text/javascript" src="${pageContext.request.contextPath}/js/egovframework/mbl/com/EgovCom.js"></script>
		
		<script type="text/javascript" src="${pageContext.request.contextPath}/validator.mdo"></script>
		<validator:javascript formName="edmManageVO" staticJavascript="false" xhtml="true" cdata="false"/> 
		
		<!-- datebox javascript-->
		<link rel="stylesheet" href="${pageContext.request.contextPath}/css/egovframework/mbl/com/datepicker/jqm-datebox.css"/>

		<script type="text/javascript" src="${pageContext.request.contextPath}/js/egovframework/mbl/com/datepicker/jqm-datebox.core.js"></script>
		<script type="text/javascript" src="${pageContext.request.contextPath}/js/egovframework/mbl/com/datepicker/jqm-datebox.mode.calbox.js"></script>
		<script type="text/javascript" src="${pageContext.request.contextPath}/js/egovframework/mbl/com/datepicker/jqm-datebox.mode.datebox.js"></script>
		<script type="text/javascript" src="${pageContext.request.contextPath}/js/egovframework/mbl/com/datepicker/jqm-datebox.mode.flipbox.js"></script>
		<script type="text/javascript" src="${pageContext.request.contextPath}/js/egovframework/mbl/com/datepicker/jquery.mobile.datebox.i18n.ko.utf8.js"></script>
		
		<script type="text/javaScript" language="javascript">
			<!--
			
			function showView(expenseId, othbcAtConfirm) {
				if(othbcAtConfirm == "N"){
					jPassword("비밀번호 입력", "알림", "a", function(writngPassword){
						if(writngPassword != null){
							$.getJSON("${pageContext.request.contextPath}/uss/olp/cns/CnsltPasswordConfirm.mdo", {cnsltId:cnsltId, writngPassword:writngPassword}, function(json){
	
								if(json.passwordConfirmAt == "Y") {
									document.searchVO.action = "${pageContext.request.contextPath}/uss/olp/cnm/CnsltDetailInqire.mdo?cnsltId=" + cnsltId;					         
									document.searchVO.submit();
								}
								else {
									jAlert("비밀번호 오류", "알림", "a");
								}
							});
						}
					});
				}
				else {
					document.searchVO.action = "${pageContext.request.contextPath}/edm/eds/EdmDetailInqire.mdo?expenseId=" + expenseId;						         
					document.searchVO.submit();
				}
		
			}

			function showList_page(pageIndex) {
				if(document.searchVO.pageIndex.value == pageIndex) {
					return;
				} 

				document.searchVO.pageIndex.value = pageIndex == 0 ? 1 : pageIndex;
				document.searchVO.action = "${pageContext.request.contextPath}/edm/eds/EgovEdmManageListInqire.mdo";					         
				document.searchVO.submit();
			}

			function fn_egov_save() {
				if(!validateEdmManageVO($('#detailForm').get(0))) {
					return;
				}
				
				var url = "${pageContext.request.contextPath}/edm/eds/EdmDtlsRegist.mdo";					         
				$('#detailForm').attr('action', url);
				$('#detailForm').attr('data-ajax', 'false');
				$('#detailForm').submit();	
				
			}
			function fn_regist_page() {
				var pageIndex = document.searchVO.pageIndex.value;
				document.searchVO.pageIndex.value = pageIndex == 0 ? 1 : pageIndex;
				document.searchVO.action = "${pageContext.request.contextPath}/edm/eds/EdmDtlsRegistView.mdo";					         
				document.searchVO.submit();
			}
      		
        	-->
		</script>
				
	</head>
	
	<body>
	
		<!-- 용어사전 List start -->
		<div id="list" data-role="page">

			<!-- header start -->
			<div data-role="header">
				<a href="${pageContext.request.contextPath}/index.jsp" data-icon="home" rel="external">홈</a>
			    <h1>지출 현황</h1>
<%-- 			    <a href="${pageContext.request.contextPath}/edm/eds/EdmDtlsRegistView.mdo" data-icon="plus">등록</a> --%>
<!-- 			    <a href="javascript:fn_regist_page()" data-icon="plus">등록</a> -->
			</div>
			<!-- header end -->
			
			
			
			<!-- contents start -->
			<div data-role="content">

				<form id="searchVO" name="searchVO" method="post" data-role="none" style="height:120px">
					<div id="searchview" style="padding:5px 5px 5px 5px !important; margin:-5px !important; height:50px !important;">
		               	<div class="uss-Search" style="padding:10px 5px 10px 5px !important; margin:-15px 0px 5px 0px !important; height:50px !important;">
							<div class="uss-time">
			        			<span class="uss-dataBox"><input id="searchExpenseStartDt" name="searchExpenseStartDt" type="date" data-role="datebox" data-options='{"mode": "datebox"}' class="new"/></span>
				        		<span class="uss-dataBox"><input id="searchExpenseEndDt" name="searchExpenseEndDt" type="date" data-role="datebox" data-options='{"mode": "datebox"}' class="new"/></span>
			        		</div>
						</div>
						<p/>
						<p/>
						<div class="uss-Search" style="padding:5px 5px 5px 5px !important; margin:12px !important; height:50px !important;">
							<input type="hidden" id="pageIndex" name="pageIndex" value="${searchVO.pageIndex }"/>
			                <span class="uss-dataBox">
			                	<select id="searchCondition" name="searchCondition" data-role="none" class="new">
			                		<option value="categoryNm" <c:if test='${searchVO.searchCondition == "categoryNm"}'>selected="selected"</c:if>>지출구분</option>
			               			<option value="expenseNote" <c:if test='${searchVO.searchCondition == "expenseNote"}'>selected="selected"</c:if>>지출내용</option>
			               		</select>
			               	</span>	
			               	<div class="uss-SearchBox">
				                <input type="text" name="searchKeyword" id="searchKeyword" class="type-text" value="${searchVO.searchKeyword }" data-role="none"/>
				            </div>
							
				            <input type="button" name="btnSearch" id="btnSearch" value="조회" onclick="javascript:showList_page(0);" class="uss-SearchBtn" data-role="none"/>
						</div>
					</div>
				</form>
				
				<ul data-role="listview" data-count-theme="d"> 
					
					<c:choose>
						<c:when test="${empty edsManageList}">
							<li class="com-egovNodata">
		               			<spring:message code="common.nodata.msg"/>
		               		</li>			
						</c:when>
						<c:otherwise>
							<li>
								<table class="inner-table">
							    	<tr class="inner-row">
							        	<td>월</td>
							        	<td>교통비</td>
							        	<td>식료품</td>
							        	<td>통신비</td>
							        	<td>주거비</td>
							        	<td>합계</td>
							    	</tr>
									<c:forEach var="edsManage" items="${edsManageList}">
								    	<tr class="inner-row">
								        	<td>${edsmanage.expenseMonth}</td>
								        	<td>${edsmanage.cat001}</td>
								        	<td>${edsmanage.cat002}</td>
								        	<td>${edsmanage.cat003}</td>
								        	<td>${edsmanage.cat004}</td>
								        	<td>${edsmanage.totalMonthAmount}</td>
								      	</tr>
									</c:forEach>					
							    </table>
							</li>
						</c:otherwise>
					</c:choose>
				</ul>
			</div>
			<!-- contents end -->

			<!-- footer start -->
			<div data-role="footer" data-position="fixed">
				<h4>Copyright (c) MINISTRY OF SECURITY AND PUBLIC ADMINISTRATION.</h4>
			</div>
			<!-- footer end -->
			
		</div>
		<!-- 용어사전 List end -->		
		
	</body>
	
</html>
