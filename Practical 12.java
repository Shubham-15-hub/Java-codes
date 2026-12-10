import java.util.Scanner;

abstract class Question {
    String question;

    Question(String question) {
        this.question = question;
    }

    abstract boolean checkAnswer(String answer);
}

class MCQ extends Question {
    String correctAnswer;

    MCQ(String question, String correctAnswer) {
        super(question);
        this.correctAnswer = correctAnswer;
    }

    boolean checkAnswer(String answer) {
        return answer.equalsIgnoreCase(correctAnswer);
    }
}

class TrueFalse extends Question {
    String correctAnswer;

    TrueFalse(String question, String correctAnswer) {
        super(question);
        this.correctAnswer = correctAnswer;
    }

    boolean checkAnswer(String answer) {
        return answer.equalsIgnoreCase(correctAnswer);
    }
}

public class OnlineExam {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Question[] questions = {
            new MCQ("Which language is platform independent?\nA. C\nB. Java\nC. Python\nD. C++", "B"),
            new MCQ("Which keyword is used for inheritance?\nA. this\nB. static\nC. extends\nD. final", "C"),
            new TrueFalse("Java supports multiple inheritance through classes. (True/False)", "False"),
            new TrueFalse("Java is an object-oriented programming language. (True/False)", "True")
        };

        int score = 0;

        for (int i = 0; i < questions.length; i++) {
            try {
                System.out.println("\nQuestion " + (i + 1));
                System.out.println(questions[i].question);

                System.out.print("Enter your answer: ");
                String answer = sc.nextLine().trim();

                if (answer.isEmpty()) {
                    throw new IllegalArgumentException("Answer cannot be empty");
                }

                if (questions[i] instanceof MCQ &&
                    !answer.matches("[A-Da-d]")) {
                    throw new IllegalArgumentException("Enter A, B, C or D");
                }

                if (questions[i] instanceof TrueFalse &&
                    !answer.equalsIgnoreCase("True") &&
                    !answer.equalsIgnoreCase("False")) {
                    throw new IllegalArgumentException("Enter True or False");
                }

                if (questions[i].checkAnswer(answer)) {
                    score++;
                }

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                System.out.println("Question skipped");
            }
        }

        System.out.println("\nExamination Completed");
        System.out.println("Total Questions: " + questions.length);
        System.out.println("Correct Answers: " + score);
        System.out.println("Final Score: " + score + "/" + questions.length);

        sc.close();
    }
}
