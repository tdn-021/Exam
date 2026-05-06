package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.School;
import bean.Student;

public class StudentDAO extends DAO {
	
	String baseSql= "select * from student where school_cd = ?";

	public Student get(String no) throws Exception {
	    Student student = null;
	    Connection con = getConnection();
	    
	    // 1. SQL文の作成（学生番号で検索）
	    String sql = "select * from student where no = ?";
	    PreparedStatement st = con.prepareStatement(sql);
	    st.setString(1, no);
	    
	    // 2. 実行
	    ResultSet rs = st.executeQuery();

	    // 3. 結果があればBeanに詰め替える
	    if (rs.next()) {
	        student = new Student();
	        student.setNo(rs.getString("no"));
	        student.setName(rs.getString("name"));
	        student.setEntYear(rs.getInt("ent_year"));
	        student.setClassNum(rs.getString("class_num"));
	        student.setIsAttend(rs.getBoolean("is_attend"));
	        student.setSchool(rs.getString("school_cd"));
	    }
	    
	    st.close();
	    con.close();
	    
	    // これが null ではない値を返すことで、JSPにデータが表示されます
	    return student;
	}
	public List<Student> postFilter(ResultSet ResultSet,School school) throws Exception{
		return null;
	}
	public List<Student> filter(String school_cd,int entYear,String classNum,boolean isAttend) throws Exception{
		// リストを初期化
		List<Student> list = new ArrayList<>();
		// SQL文の条件
		String conditions = " and ent_year = ? and class_num = ?";
		String order = " order by no asc";
		// SQL文を在学フラグ
		String conditionIsAttend = "";
		// 在学フラグがtrueの場合
		if (isAttend) {
			conditionIsAttend = " and is_attend = true";
		}
		Connection con=getConnection();
		// プリペアードステートメントにSQL文をセット
		PreparedStatement st = con.prepareStatement(baseSql + conditions + conditionIsAttend + order);
		// プリペアードステートメントにバインド
		st.setString(1, school_cd);
		st.setInt(2, entYear);
		st.setString(3, classNum);

		// プリペアードステートメントを実行
		ResultSet resultSet=st.executeQuery();
		// リストへの格納処理を実行
		while (resultSet.next()) {
			// 学生インスタンスを初期化
			Student student = new Student();
			// 学生インスタンスに検索結果をセット
			student.setNo(resultSet.getString("no"));
			student.setName(resultSet.getString("name"));
			student.setEntYear(resultSet.getInt("ent_year"));
			student.setClassNum(resultSet.getString("class_num"));
			student.setIsAttend(resultSet.getBoolean("is_attend"));
			student.setSchool(resultSet.getString("school_cd"));
			// リストに追加
			list.add(student);
		}
		st.close();
		con.close();
		System.out.println(list);
		return list;
		
	}
	public List<Student> filter(String school_cd,int entYear,boolean isAttend) throws Exception{
		// リストを初期化
		List<Student> list = new ArrayList<>();
		// SQL文の条件
		String conditions = " and ent_year = ?";
		String order = " order by no asc";
		// SQL文を在学フラグ
		String conditionIsAttend = "";
		// 在学フラグがtrueの場合
		if (isAttend) {
			conditionIsAttend = " and is_attend = true";
		}
		Connection con=getConnection();
		// プリペアードステートメントにSQL文をセット
		PreparedStatement st = con.prepareStatement(baseSql + conditions + conditionIsAttend + order);
		// プリペアードステートメントにバインド
		st.setString(1, school_cd);
		st.setInt(2, entYear);
		// プリペアードステートメントを実行
		ResultSet resultSet=st.executeQuery();
		// リストへの格納処理を実行
		while (resultSet.next()) {
			// 学生インスタンスを初期化
			Student student = new Student();
			// 学生インスタンスに検索結果をセット
			student.setNo(resultSet.getString("no"));
			student.setName(resultSet.getString("name"));
			student.setEntYear(resultSet.getInt("ent_year"));
			student.setClassNum(resultSet.getString("class_num"));
			student.setIsAttend(resultSet.getBoolean("is_attend"));
			student.setSchool(resultSet.getString("school_cd"));
			// リストに追加
			list.add(student);
		}
		st.close();
		con.close();
		return list;
	}
	public List<Student> filter(String school_cd,boolean isAttend) throws Exception{
		
		// リストを初期化
		List<Student> list = new ArrayList<>();
		// SQL文の条件
		String order = "order by no asc";
		// SQL文を在学フラグ
		String conditionIsAttend = "";
		// 在学フラグがtrueの場合
		if (isAttend) {
			conditionIsAttend = "and is_attend = true";
		}
		Connection con=getConnection();
		// プリペアードステートメントにSQL文をセット
		PreparedStatement st = con.prepareStatement(baseSql + conditionIsAttend + order);
		// プリペアードステートメントに学校コードをバインド
		st.setString(1, school_cd);
		// プリペアードステートメントを実行
		ResultSet resultSet=st.executeQuery();
		// リストへの格納処理を実行
		while (resultSet.next()) {
			// 学生インスタンスを初期化
			Student student = new Student();
			// 学生インスタンスに検索結果をセット
			student.setNo(resultSet.getString("no"));
			student.setName(resultSet.getString("name"));
			student.setEntYear(resultSet.getInt("ent_year"));
			student.setClassNum(resultSet.getString("class_num"));
			student.setIsAttend(resultSet.getBoolean("is_attend"));
			student.setSchool(resultSet.getString("school_cd"));
			// リストに追加
			list.add(student);
		}
		st.close();
		con.close();
		return list;	
	}
	
	public boolean save(Student student) throws Exception {
	    Connection con = getConnection();
	    // 入学年度(ent_year)も更新対象に含める場合は追加してください
	    String sql = "UPDATE student SET name = ?, class_num = ?, is_attend = ?, ent_year = ? WHERE no = ?";
	    PreparedStatement st = con.prepareStatement(sql);

	    st.setString(1, student.getName());
	    st.setString(2, student.getClassNum());
	    st.setBoolean(3, student.getIsAttend());
	    st.setInt(4, student.getEntYear()); // 追加
	    st.setString(5, student.getNo());

	    int result = st.executeUpdate();
	    
	    st.close();
	    con.close();
	    
	    // 更新件数が1件以上あれば成功
	    return result > 0;
	}
	
	
}


