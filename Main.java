import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("💻 Welcome to the Java Learning Quiz! 💻\n");
        System.out.println("Choose Category:");
        System.out.println("1 - Java Basics");
        System.out.println("2 - Networking");
        System.out.println("Choose:");
        int category = input.nextInt();

        String[] Ques;
        String[][] answers;
        int[] correctAnswers;

        // ===== JAVA QUESTIONS =====
        if (category == 1) {

            Ques = new String[]{
                    "Which keyword is used to create a subclass in Java?",
                    "Which of these is NOT a primitive type in Java?",
                    "What is the correct way to start the main method in Java?",
                    "Which operator is used for logical AND?",
                    "What does JVM stand for?"
            };

            answers = new String[][]{
                    {"extends", "implements", "inherits"},
                    {"int", "String", "boolean"},
                    {"public void main(String[] args)", "public static void main(String[] args)", "static void main()"},
                    {"&&", "||", "&"},
                    {"Java Virtual Machine", "Java Variable Method", "Just Very Much"}
            };

            correctAnswers = new int[]{0, 1, 1, 0, 0};
        }

        // ===== NETWORKING QUESTIONS =====
        else {

            Ques = new String[]{
                    "What does TCP stand for?",
                    "Which protocol is used to browse websites?",
                    "What port does HTTP use by default?",
                    "Which command is used to test network connectivity?",
                    "What does IP stand for?"
            };

            answers = new String[][]{
                    {"Transmission Control Protocol", "Transfer Communication Process", "Total Control Program"},
                    {"HTTP", "FTP", "SMTP"},
                    {"80", "21", "443"},
                    {"ping", "format", "compile"},
                    {"Internet Protocol", "Internal Program", "Integrated Process"}
            };

            correctAnswers = new int[]{0, 0, 0, 0, 0};
        }




        questions [] quiz = new questions[Ques.length];
        for (int i = 0; i < Ques.length; i++) {
            quiz[i] = new questions(Ques[i], answers[i], correctAnswers[i]);
        }
        int score=0;


        for (questions q:quiz){
           q.display_qu();
           System.out.print("Enter The Answer"+"1-"+q.answers.length+":");
           //Timer
           long start=System.currentTimeMillis();
           int ans= input.nextInt();
           long end=System.currentTimeMillis();
           long sec=(end-start)/1000;
           if(sec>15){
           System.out.println( "You have taken :"+sec+" "+"Seconds");
           System.out.println("You Have Taken a bit Long Time!");}
           else{System.out.println("You have Taken :"+sec+" "+"Seconds");}
           //Check the answer
           if(q.check(ans-1)){
               System.out.println("HURRY IT IS WRIGHT ");
               score ++;}
          else{
              System.out.println("WRONG THE CORRECT ANSWER WAS: "+q.answers[q.correct]);}
       }


       System.out.println("Quiz Finished! Your final score: " + score + "/" + quiz.length);
       double percent = (score * 100.0) / quiz.length;
       System.out.println("you scored:"+percent+" "+'%');

        //Print tHe score
       if(score== quiz.length){
           System.out.println("You have succefully pass");}
       else if (score >= quiz.length / 2) {
           System.out.println("🎬 Good job! but you need to study more 🍿");}
       else {
           System.out.println("😅 Amazing! BUT YOU COULD DO BETTER");}

    }
}

