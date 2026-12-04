package block9.HomeworkBlok9;

import block8.Homework8.model.TestCase;
import block8.Homework8.model.TestStatus;

import javax.lang.model.element.NestingKind;
import java.util.*;

public class TestSuite {

    private List<TestCase> testCases = new ArrayList<>();

    public void add(TestCase testCase){
        testCases.add(testCase);
    }

    public int size(){
        return testCases.size();
    }

    public TestCase findByTitle(String title){
        for (TestCase testCase : testCases){
            if (testCase.getTitle().equals(title)){
                return testCase;
            }
        }
        return null;
    }

    public Map<TestStatus, Integer> countByStatus(){
        Map<TestStatus, Integer> counts = new HashMap<>();

        for (TestStatus status : TestStatus.values()){
            counts.put(status,0);
        }

        for (TestCase testCase : testCases){
            TestStatus status = testCase.getStatus();
            counts.put(status,counts.get(status) +1);
        }
        return counts;
    }

    public List<String> titlesOf(TestStatus status){
        List<String> titles = new ArrayList<>();

        for (TestCase testCase : testCases){
            if (testCase.getStatus() == status){
                titles.add(testCase.getTitle());
            }
        }
        Collections.sort(titles);
        return titles;
    }
}
