<%-- 学生一覧JSP --%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>得点管理システム</title>
</head>
<body>
 
<h2>学生管理</h2>
 
<div>
<a href="StudentCreate.action">新規登録</a>
</div>
 
<!-- 🔽 絞り込みフォーム（完成版） -->
<form action="StudentList.action" method="get">
 
	<label>入学年度</label>
	<select name="entYear">
		<option value="">--------</option>
		<option value="2020">2020</option>
		<option value="2021">2021</option>
		<option value="2022">2022</option>
		<option value="2023">2023</option>
		<option value="2024">2024</option>
		<option value="2025">2025</option>
		<option value="2026">2026</option>
	</select>
 
	<label>クラス</label>
	<select name="classNum">
		<option value="">--------</option>
		<option value="101">101</option>
		<option value="102">102</option>
		<option value="201">201</option>
		<option value="202">202</option>		
	</select>
 
	<label>在学中</label>
	<input type="checkbox" name="isAttend" value="true"/>
 
	<button type="submit">絞込み</button>
</form>
 
<c:choose>
 
	<c:when test="${student.size() > 0}">
		<div>検索結果：${student.size()}件</div>
 
		<table border="1">
			<tr>
				<th>入学年度</th>
				<th>学生番号</th>
				<th>氏名</th>
				<th>クラス</th>
				<th>在学中</th>
				<th></th>
			</tr>
 
			<c:forEach var="student" items="${student}">
				<tr>
					<td>${student.entYear}</td>
					<td>${student.no}</td>
					<td>${student.name}</td>
					<td>${student.classNum}</td>
 
					<td>
						<c:choose>
							<c:when test="${student.isAttend}">
								◯
							</c:when>
							<c:otherwise>
								×
							</c:otherwise>
						</c:choose>
					</td>
 
					<td>
						<a href="StudentUpdate.action?no=${student.no}">変更</a>
					</td>
				</tr>
			</c:forEach>
 
		</table>
	</c:when>
 
	<c:otherwise>
		<div>学生情報が存在しませんでした。</div>
	</c:otherwise>
 
</c:choose>
 
</body>
</html>