public class questions {
    private String question;
    public String[] answers;
    public int correct;

    public questions(String qu,String[] an, int corr){
        this.question=qu;
        this.answers=an;
        this.correct=corr;
    }

    public boolean check(int answ){

        return answ==correct;
    }

    public void display_qu(){
        System.out.println(question);
        for(int i=0;i<answers.length;i++){
            System.out.println((i+1)+"-"+answers[i]);
        }
    }

}
