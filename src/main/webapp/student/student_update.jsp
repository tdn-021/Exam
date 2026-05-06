<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>学生管理システム - 変更</title>
   
</head>
<body>
 
    <div class="header-bar">
        <h2>学生情報変更</h2>
        <span>${sessionScope.teacher.name} 様</span>
    </div>
 
    
    <div class="nav-links">
        <a href="StudentList.action">一覧へ戻る</a>
    </div>
 
    <form action="StudentUpdateExecute.action" method="post">
        <table>
            <tr>
                <th>入学年度</th>
                <td>
                    <input type="number" name="entYear" value="${student.entYear}" required>
                </td>
            </tr>
            <tr>
                <th>学生番号</th>
                <td>
                    <input type="text" name="no" value="${student.no}" readonly>
                </td>
            </tr>
            <tr>
                <th>氏名</th>
                <td>
                    <input type="text" name="name" value="${student.name}" required>
                </td>
            </tr>
            <tr>
                <th>クラス</th>
                <td>
                    <input type="text" name="classNum" value="${student.classNum}" required>
                </td>
            </tr>
            <tr>
                <th>在学中</th>
                <td>
                    <input type="checkbox" name="isAttend" value="true" ${student.isAttend ? 'checked' : ''}> 在学中
                </td>
            </tr>
        </table>
 
        <div>
            <button type="submit" class="btn-submit">変更を保存</button>
            <a href="StudentList.action" style="margin-left: 10px; text-decoration: none; color: #666;">キャンセル</a>
        </div>
    </form>
 
</body>
</html>