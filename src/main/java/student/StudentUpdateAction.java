package student;
 
import bean.Student;
import dao.StudentDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tool.Action; // 必須：toolパッケージのActionを継承する
 
public class StudentUpdateAction extends Action {
    @Override
    public void execute(HttpServletRequest request, HttpServletResponse response) throws Exception {
        // 1. URLから学生番号を受け取る
        String no = request.getParameter("no");
        
        // 2. DAOで検索（ステップ1で実装した get メソッドを呼ぶ）
        StudentDAO dao = new StudentDAO();
        Student student = dao.get(no);
        
        // 3. デバッグ：ここでコンソールに名前が出るか確認
        if (student != null) {
            System.out.println("取得成功: " + student.getName());
        } else {
            System.out.println("取得失敗: 指定された学生番号 " + no + " は見つかりませんでした。");
        }

        // 4. JSPへ渡す
        request.setAttribute("student", student);
        request.getRequestDispatcher("student_update.jsp").forward(request, response);
    }
}
