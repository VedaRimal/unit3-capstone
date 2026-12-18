public class TennisTeamTester {
   public static void main(String[] args) {
      TennisTeam player1 = new TennisTeam();
      System.out.println(player1);
      
      player1.setName("Ballard");
      player1.setType("Singles");
      player1.setExperience(3);
      player1.setPosition(2);
      player1.setHeight(5.9);
      player1.setWin(true);
   }
}