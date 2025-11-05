package Core32;

public class Program {
    public static void main(String[] args) {
        Student st = new Student();
        st.showFullName("Quynh");
        st.showInfo(21, "Hung Yen", "Viet Nam");

        //1.
        st.showName("Manh", "Quynh");
        //2.
        st.showDetailName("Manh", "Quynh");
    }

}
