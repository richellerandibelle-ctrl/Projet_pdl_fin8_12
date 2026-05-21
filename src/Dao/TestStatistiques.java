package Dao;
 
public class TestStatistiques {
    public static void main(String[] args) {
        StatistiquesDao dao = new StatistiquesDao();
        int total = dao.nbSessionsTotal();
        System.out.println("Nombre total de sessions = " + total);
    }
}