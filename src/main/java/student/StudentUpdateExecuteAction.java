package student;
 
import bean.Student;
import dao.StudentDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Action;
 
public class StudentUpdateExecuteAction extends Action {
    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
 
        // 1. フォームからの入力値を受け取る
        // 入学年度を数値に変換
        int entYear = Integer.parseInt(request.getParameter("entYear"));
        String no = request.getParameter("no");
        String name = request.getParameter("name");
        String classNum = request.getParameter("classNum");
        // チェックボックスはチェックがないとnullになるので判定
        boolean isAttend = request.getParameter("isAttend") != null;
 
        // 2. Beanに値をセット
        Student student = new Student();
        student.setEntYear(entYear);
        student.setNo(no);
        student.setName(name);
        student.setClassNum(classNum);
        student.setIsAttend(isAttend);
 
        // 3. DAOを使ってDBを更新
        StudentDAO dao = new StudentDAO();
        boolean isSuccess = dao.save(student);
 
        // 4. 結果に応じて画面を遷移させる
        if (isSuccess) {
            // 更新成功：完了画面（JSP）へフォワード
            request.getRequestDispatcher("student_update_done.jsp").forward(request, response);
        } else {
            // 更新失敗：エラーメッセージを表示
            response.setContentType("text/html; charset=UTF-8");
            response.getWriter().println("<h3>更新に失敗しました。データベースの設定を確認してください。</h3>");
            response.getWriter().println("<a href='StudentList.action'>一覧に戻る</a>");
        }
    }
}