import java.util.*;

class CareerPortal {

    static class Student {
        String name;
        String roll;
        String interest;
        String skill;

        Student(String name, String roll, String interest, String skill) {
            this.name = name;
            this.roll = roll;
            this.interest = interest;
            this.skill = skill;
        }
    }

    static class CareerRecommendation {
        String career;
        String roadmap;

        CareerRecommendation(String career, String roadmap) {
            this.career = career;
            this.roadmap = roadmap;
        }

        @Override
        public String toString() {
            return "Recommended Career: " + career + "\nRoadmap: " + roadmap;
        }
    }

    // Mapping interest + skill → career recommendation
    static Map<String, CareerRecommendation> careerMap = new HashMap<>();

    static {
        careerMap.put("AI-Python", new CareerRecommendation("Machine Learning Engineer", "Python → ML → Deep Learning → AI Jobs"));
        careerMap.put("Web-JavaScript", new CareerRecommendation("Full Stack Developer", "HTML → CSS → JS → React → Node.js"));
        careerMap.put("Data-Python", new CareerRecommendation("Data Scientist", "Python → SQL → Statistics → ML"));
        careerMap.put("Cyber-C++", new CareerRecommendation("Cyber Security Analyst", "Networking → Linux → Ethical Hacking"));
        careerMap.put("Doctor-Biology", new CareerRecommendation("Doctor", "MBBS → Specialization → Practice"));
        careerMap.put("Law-Communication", new CareerRecommendation("Advocate", "LLB → Internship → Court Practice"));
        careerMap.put("CA-Accounting", new CareerRecommendation("Chartered Accountant", "CA Foundation → Intermediate → Final"));
        careerMap.put("Business-Communication", new CareerRecommendation("Business Manager", "BBA → MBA → Management Role"));
        careerMap.put("Design-Creativity", new CareerRecommendation("Graphic Designer", "Design Tools → UI/UX → Freelancing"));
        careerMap.put("Journalism-Communication", new CareerRecommendation("Journalist", "Writing → Reporting → Media Industry"));
    }

    public static CareerRecommendation recommendCareer(Student s) {
        String key = s.interest + "-" + s.skill;
        return careerMap.getOrDefault(key, new CareerRecommendation("No Match", "Please select matching interest and skill."));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Career Guidance Portal ===");
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        String roll = sc.nextLine();

        System.out.print("Enter Interest (AI/Web/Data/Cyber/Doctor/Law/CA/Business/Design/Journalism): ");
        String interest = sc.nextLine();

        System.out.print("Enter Skill (Python/JavaScript/C++/Biology/Communication/Accounting/Creativity): ");
        String skill = sc.nextLine();

        Student student = new Student(name, roll, interest, skill);
        CareerRecommendation recommendation = recommendCareer(student);

        System.out.println("\nStudent: " + student.name);
        System.out.println("Roll No: " + student.roll);
        System.out.println(recommendation);
    }
}