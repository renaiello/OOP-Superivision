package Supervision2;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StudentMarks {
    private Map<String, Double> studentMarks = new LinkedHashMap<>();
    
    public void addStudent(String name, Double mark) {
        if (!(studentMarks.containsKey(name))) {this.studentMarks.put(name,mark);}
    }
    public void removeStudent(String name) {
        studentMarks.remove(name);
    }
    public void getMark(String name) {
        studentMarks.get(name);
    }
    public void changeMark(String name, Double mark) {
        studentMarks.put(name, mark);
    }

    public List<String> alphabeticalList(){
        List<String> names = studentMarks.keySet().stream()
                        .sorted() 
                        .toList();
        return names;
    }

    public List<String> topPercentList(Double P){
        int count = (int) Math.ceil(studentMarks.size() * (P / 100.0));
        List<String> names = studentMarks.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .limit(count)
                .map(Map.Entry::getKey)
                .toList();
        return names;
    }

    public Double average(){
        Double average = studentMarks.values().stream()
                            .mapToDouble(Double::doubleValue)
                            .average()
                            .orElse(0.0);
        return average;
    }
}
