package org.shaydi;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.SessionScope;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Component
@SessionScope
public class ResultBean implements Serializable {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
    private final List<Result> results = new CopyOnWriteArrayList<>();
    private String lastClear = null;

    public ResultBean(){}

    public void addResult(Result result) {
        results.add(result);
    }

    public List<Result> getResults() {
        return results;
    }

    public  String getLastClear() { return lastClear; }

    public long countHits(){
        return results.stream().filter(Result::getHit).count();
    }

    public void clear(){
        lastClear = LocalDateTime.now().format(FMT);
        results.clear();
    }
}
