<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>変更完了</title>
    <style>
        body { font-family: sans-serif; margin: 20px; color: #333; line-height: 1.6; }
        
        /* ヘッダー：線を細く、スッキリと */
        .header {
            background: #f2f2f2;
            padding: 12px 20px;
            border-left: 4px solid #666;
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 40px;
        }
        
        /* メッセージエリア */
        .msg-area { text-align: center; margin-top: 50px; }
        .msg-text { font-size: 1.1rem; margin-bottom: 25px; }
 
        /* リンク：訪問済みは紫、マウスを乗せると下線 */
        .nav-links a { text-decoration: none; margin: 0 15px; font-size: 0.95rem; }
        .nav-links a:link { color: #007bff; }
        .nav-links a:visited { color: purple; }
        .nav-links a:hover { text-decoration: underline; }
    </style>
</head>
<body>
 
    <div class="header">
        <strong>学生管理システム</strong>
        <span>${sessionScope.teacher.name} 様</span>
    </div>
 
    <div class="msg-area">
        <p class="msg-text">学生情報の変更が完了しました。</p>
        
        <div class="nav-links">
            <a href="../student/StudentList.action">学生一覧に戻る</a>
            <a href="${pageContext.request.contextPath}/auth/menu.jsp">ホーム画面へ</a>
        </div>
    </div>
 
</body>
</html>