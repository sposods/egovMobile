<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ taglib prefix="validator" uri="http://www.springmodules.org/tags/commons-validator" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>

<style type="text/css">
	.layer {display:none; position:fixed; _position:absolute; top:0; left:0; width:100%; height:100%; z-index:100000;}
	.layer_popup { position:absolute; left:10px; top:30px; z-index:10; width:100%; height:100%;}
	.layer_popup #layer_close { position:absolute; z-index:2; right:-2px; top:-2px;}
</style>
<html>

	<head>
		<meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no">
		<!--meta name="autocomplete" content="off"/-->
		<title>지출 현황</title>
		
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/egovframework/mbl/cmm/jquery.mobile-1.4.5.css"/>
		<link rel="stylesheet" href="${pageContext.request.contextPath}/css/egovframework/mbl/cmm/EgovMobile-1.4.5.css"/>
		<link rel="stylesheet" href="${pageContext.request.contextPath}/css/egovframework/mbl/com/uss/ussCommon.css"/>
		<script type="text/javascript" src="${pageContext.request.contextPath}/js/egovframework/mbl/cmm/jquery-1.11.2.js"></script>
		
		 
		<script type="text/javascript" src="${pageContext.request.contextPath}/js/egovframework/mbl/cmm/jquery.mobile-1.4.5.js"></script>
		<script type="text/javascript" src="${pageContext.request.contextPath}/js/egovframework/mbl/cmm/EgovMobile-1.4.5.js"></script>
		<script type="text/javascript" src="${pageContext.request.contextPath}/js/egovframework/mbl/com/cop/smt/sdm/schdul-popup.js"></script>
		
		<!-- datebox javascript-->
		<link rel="stylesheet" href="${pageContext.request.contextPath}/css/egovframework/mbl/com/datepicker/jqm-datebox.css"/>
		
		<link href="<c:url value='/css/egovframework/com/cmm/com.css'/>" rel="stylesheet" type="text/css">

		<script type="text/javascript" src="${pageContext.request.contextPath}/js/egovframework/mbl/com/datepicker/jqm-datebox.core.js"></script>
		<script type="text/javascript" src="${pageContext.request.contextPath}/js/egovframework/mbl/com/datepicker/jqm-datebox.mode.calbox.js"></script>
		<script type="text/javascript" src="${pageContext.request.contextPath}/js/egovframework/mbl/com/datepicker/jqm-datebox.mode.datebox.js"></script>
		<script type="text/javascript" src="${pageContext.request.contextPath}/js/egovframework/mbl/com/datepicker/jqm-datebox.mode.flipbox.js"></script>
		<script type="text/javascript" src="${pageContext.request.contextPath}/js/egovframework/mbl/com/datepicker/jquery.mobile.datebox.i18n.ko.utf8.js"></script>
		
		<script type="text/javascript" src="${pageContext.request.contextPath}/validator.mdo"></script>
		<validator:javascript formName="edmManageVO" staticJavascript="false" xhtml="true" cdata="false"/> 
		
		<script type="text/javaScript" language="javascript">
			<!--

			function fn_show_list() {
				document.detailForm.action = "${pageContext.request.contextPath}/edm/eds/EgovEdsManageListInqire.mdo";					         
				document.detailForm.submit();
			}
        	-->
		</script>
		
	</head>
	
	<body>
		
		<div id="view" data-role="page">
									
			
			<div data-role="header">
				<a href="${pageContext.request.contextPath}/index.jsp" data-icon="home" rel="external">홈</a>
			    <h1>지출현황</h1>
			</div>
			
			<form:form modelAttribute="searchVO" id="detailForm" name="detailForm" method="post">
				<input type="hidden" id="selDate" name="selDate" value="${selDate}"/>
				<input type="hidden" id="path" name="path" value="${path}"/>
				<div data-role="content" class="com-ussContent">
					
					<div data-inline="true">
						<dl class="uss-registOk">
							<!-- dd>
								<c:set var="setCondition" value=""/>
								<fieldset data-role="controlgroup" data-type="horizontal"  data-inline="true" style="float:left !important; width:250px !important;"> 	
				        			<form:radiobutton path="searchCondition" value="categoryNm" label="지출구분"/>
				        			<form:radiobutton path="searchCondition" value="expenseNote" label="지출내용"/>
				        		</fieldset>
								<fieldset data-role="controlgroup" data-type="horizontal"  data-inline="true" style="float:right !important; width:80% !important;"> 	
									<form:input path="searchKeyword" value="${searchVO.searchKeyword}" size="100%" maxlength="70" title="검색어"/>
				        		</fieldset>
							</dd -->
							
							<dd class="department">
								<div class="uss-time" style="float:left !important; width:85% !important;">
				        			<span class="uss-dataBox"><form:input path="searchExpenseStartDt" type="date" data-role="datebox" data-options='{"mode": "datebox"}' class="new"/></span>
					        		<span class="uss-dataBox"><form:input path="searchExpenseEndDt" type="date" data-role="datebox" data-options='{"mode": "datebox"}' class="new"/></span>
				        		</div>
								<div class="ui-block-b" style="float:left !important; width:10% !important;">
									<a href='javascript:fn_show_list();' data-role="button" data-theme="b">조회</a>
								</div>
							</dd>
						</dl>
					</div>
				</div>
				<div class="contents2">	
					<c:choose>
						<c:when test="${empty edsManageList}">
							<div style="width: 100%; overflow-x: auto; -webkit-overflow-scrolling: touch; margin: 10px 0;">
								<table width="100%" cellpadding="8" class="table-search" border="0">
									<tr>
						                <th colspan="6" style="padding: 10px 5px; text-align: center; font-weight: 600;">
			               					<spring:message code="common.nodata.msg"/>
						                </th>
							    	</tr>
			               		</table>
		               		</div>			
						</c:when>
						<c:otherwise>
							<div style="width: 100%; overflow-x: auto; -webkit-overflow-scrolling: touch; margin: 10px 0;">
							    <table class="table-register" summary="지출현황 정보를 제공합니다." style="width: 100%; min-width: 500px; border-collapse: collapse; font-size: 14px; border: 1px solid #ddd;">
							        <thead>
							            <tr style="background-color: #f8f9fa; border-bottom: 2px solid #ccc;">
							                <th style="padding: 10px 5px; text-align: center; font-weight: 600; border: 1px solid #ddd;">년월</th>
							                <th style="padding: 10px 5px; text-align: center; font-weight: 600; border: 1px solid #ddd;">교통비</th>
							                <th style="padding: 10px 5px; text-align: center; font-weight: 600; border: 1px solid #ddd;">식료품</th>
							                <th style="padding: 10px 5px; text-align: center; font-weight: 600; border: 1px solid #ddd;">통신비</th>
							                <th style="padding: 10px 5px; text-align: center; font-weight: 600; border: 1px solid #ddd;">주거비</th>
							                <th style="padding: 10px 5px; text-align: center; font-weight: 600; border: 1px solid #ddd; background-color: #e9ecef;">합계</th>
							            </tr>
							        </thead>
							        <tbody>
							        	<c:set var="cat001Sum" value=""/>
							        	<c:set var="cat002Sum" value=""/>
							        	<c:set var="cat003Sum" value=""/>
							        	<c:set var="cat004Sum" value=""/>
							        	<c:set var="totalMonthAmountSum" value=""/>
							            <c:forEach var="edsManage" items="${edsManageList}">
							                <tr style="border-bottom: 1px solid #ddd;">
							                    <td style="padding: 10px 5px; text-align: center; border: 1px solid #ddd;">${edsManage.expenseMonth}</td>
							                    <td style="padding: 10px 5px; text-align: right; border: 1px solid #ddd;"><fmt:formatNumber value="${edsManage.cat001}" pattern="#,###" /></td>
							                    <td style="padding: 10px 5px; text-align: right; border: 1px solid #ddd;"><fmt:formatNumber value="${edsManage.cat002}" pattern="#,###" /></td>
							                    <td style="padding: 10px 5px; text-align: right; border: 1px solid #ddd;"><fmt:formatNumber value="${edsManage.cat003}" pattern="#,###" /></td>
							                    <td style="padding: 10px 5px; text-align: right; border: 1px solid #ddd;"><fmt:formatNumber value="${edsManage.cat004}" pattern="#,###" /></td>
							                    <td style="padding: 10px 5px; text-align: right; font-weight: bold; border: 1px solid #ddd; background-color: #fdfdfd;"><fmt:formatNumber value="${edsManage.totalMonthAmount}" pattern="#,###" /></td>
							                </tr>
								        	<c:set var="cat001Sum" value="${cat001Sum + edsManage.cat001}"/>
								        	<c:set var="cat002Sum" value="${cat002Sum + edsManage.cat002}"/>
								        	<c:set var="cat003Sum" value="${cat003Sum + edsManage.cat003}"/>
								        	<c:set var="cat004Sum" value="${cat004Sum + edsManage.cat004}"/>
								        	<c:set var="totalMonthAmountSum" value="${totalMonthAmountSum + edsManage.totalMonthAmount}"/>
							            </c:forEach>
							            <tr style="background-color: #f8f9fa; border-bottom: 2px solid #ccc;">
							                <th style="padding: 10px 5px; text-align: center; font-weight: 600; border: 1px solid #ddd;">합계</td>
						                    <th style="padding: 10px 5px; text-align: right; font-weight: 600; border: 1px solid #ddd;"><fmt:formatNumber value="${cat001Sum}" pattern="#,###" /></td>
						                    <th style="padding: 10px 5px; text-align: right; font-weight: 600; border: 1px solid #ddd;"><fmt:formatNumber value="${cat002Sum}" pattern="#,###" /></td>
						                    <th style="padding: 10px 5px; text-align: right; font-weight: 600; border: 1px solid #ddd;"><fmt:formatNumber value="${cat003Sum}" pattern="#,###" /></td>
						                    <th style="padding: 10px 5px; text-align: right; font-weight: 600; border: 1px solid #ddd;"><fmt:formatNumber value="${cat004Sum}" pattern="#,###" /></td>
						                    <th style="padding: 10px 5px; text-align: right; font-weight: 600; border: 1px solid #ddd; background-color: #e9ecef;"><fmt:formatNumber value="${totalMonthAmountSum}" pattern="#,###" /></td>
						                </tr>
							        </tbody>					
							    </table>
							</div>
						</c:otherwise>
					</c:choose>
				
				</div>		
			</form:form>
			
			<!-- footer start -->
			<div data-role="footer" data-position="fixed">
				<h4>Copyright (c) MINISTRY OF SECURITY AND PUBLIC ADMINISTRATION.</h4>
			</div>
			<!-- footer end -->
				
			
								
		</div>
		
	</body>
</html>

