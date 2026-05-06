package student;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import bean.Student;
import bean.Teacher;
import dao.ClassNumDAO;
import dao.StudentDAO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import tool.Action;

public class StudentListAction extends Action {
	public void execute(
		HttpServletRequest request, HttpServletResponse response
	) throws Exception {
		
		Teacher teacher = new Teacher(); //セッションのteacherを取り出すため
		StudentDAO studentDAO = new StudentDAO();//studentテーブルアクセスのため
		ClassNumDAO classnumDAO = new ClassNumDAO();//classnumテーブルアクセスのため
		List<Student> student = null;//学生一覧保存用
		Map<String, String> errors = new HashMap<>(); // エラーメッセージ用マップ
		
		HttpSession session=request.getSession();//セッション利用
		teacher = (Teacher)session.getAttribute("teacher");//セッションからteacher取り出し

		boolean isAttend=false;
		int entYear=0;//年度
		
		//2回目以降の処理で使用する
		String entYearStr = request.getParameter("entYear");//年度
		String classNum = request.getParameter("classNum");//クラス番号
		String isAttendStr = request.getParameter("isAttend");//在学中チェック
	
		if (entYearStr != null && !entYearStr.isEmpty()) { 
		    entYear = Integer.parseInt(entYearStr);
		}
		if (isAttendStr != null) {
		    isAttend = true;
		}

		// --- 条件分岐の修正 ---
		// 1. 年度とクラス両方が指定された場合
		if (entYear != 0 && classNum != null && !classNum.isEmpty()) {
		    student = studentDAO.filter(teacher.getSchool_cd(), entYear, classNum, isAttend);

		// 2. 年度のみ指定された場合（classNum が null か空文字のとき）
		} else if (entYear != 0 && (classNum == null || classNum.isEmpty())) {
		    student = studentDAO.filter(teacher.getSchool_cd(), entYear, isAttend);

		// 3. 初期状態（年度が未選択のとき）
		} else if (entYear == 0) {
		    student = studentDAO.filter(teacher.getSchool_cd(), isAttend);

		} else {
		    // クラスだけ選んだ場合など
		    errors.put("f1", "クラスを指定する場合は入学年度も指定してください");
		    request.setAttribute("errors", errors);
		    student = studentDAO.filter(teacher.getSchool_cd(), isAttend);
		}
		//List<String> classnum = classnumDAO.filter(School school);
		List<String> classnum = classnumDAO.filter(teacher.getSchool_cd());
		//dao実行の結果、↑クラス番号取得

		request.setAttribute("student",student);//リクエスト属性へ保存
		request.setAttribute("classnum",classnum);//リクエスト属性へ保存

		request.getRequestDispatcher("student_list.jsp").forward(request, response);//フォワード
	}
}
