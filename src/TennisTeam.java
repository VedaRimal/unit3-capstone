public class TennisTeam {
   //instance variables
   private String name;
   private String type;
   private int experience;
   private int position;
   private double height;
   private boolean win;
   private Ballard Ballard;
   
   //constructor
   public TennisTeam() {
      name = "Rafa";
      type = "Exhibition";
      experience = 0;
      position = 22;
      height = 5.6;
      win = false;
   }

   
   public TennisTeam(String name, String type, int experience, int position, double height, boolean win, Ballard Ballard) {
      this.name = name;
      this.type = type;
      this.experience = experience;
      this.position = position;
      this.height = height;
      this.win = win;
      this.Ballard = Ballard;
   }


   public TennisTeam(String name, int experience, double height, boolean win, Ballard Ballard) {
      this.name = "Joel";
      this.experience = 22;
      this.height = 5.9;
      this.win = false;
      this.Ballard = Ballard;
   }
   
   //methods
   public String getName() {
      //Player will win their game
      return name;
   }
   
   public void setName(String name) {
      //Player will lose their game
      this.name = name;
   }
   
   public void setType(String type) {
      //Player will gain experience
      this.type = type;
   }
   
   public String getType() {
      //Player will update team to newTeam
      return type;
   }
   
   public void setExperience(int experience) {
      //position will increase by 1
      this.experience = experience;   
   }
   
   public int getExperience() {
      //Player will update team to newTeam
      return experience;

   }
   
   public void setPosition(int position) {
      //position will increase by 1
      this.position = position;
   }

   public int getPosition() {
      //Player will update team to newTeam
      return position;
   }
   
   public void setHeight(double height) {
      //position will increase by 1
      this.height = height;
   }
   
   public double getHeight() {
      //Player will update team to newTeam
      return height;
   }
   
   public void setWin(boolean win) {
      //position will increase by 1
      this.win = win;
   }

   public boolean isWin() {
      //Player will update team to newTeam
      return win;
   }
   
   public void setBallard() {
      //position will increase by 1
      this.Ballard = Ballard;
   }

   public static void getBallard() {
      //Player will update team to newTeam
   }

}