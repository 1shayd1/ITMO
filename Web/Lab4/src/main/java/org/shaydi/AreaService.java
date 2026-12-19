package org.shaydi;

import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class AreaService {

    private static final List<Double> rOkay = List.of(1.0, 2.0, 3.0, 4.0, 5.0);
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

    public Result check(double x, double y, double r) {
        long start = System.nanoTime();
        if (!isValid(x,y,r)){
            throw new IllegalArgumentException("Values are out of range");
        }
        boolean hit = checkHit(x,y,r);
        long workTime = (System.nanoTime() - start) / 1000;
        String time = LocalDateTime.now().format(FMT);
        return new Result(x,y,r,hit, time, workTime);
    }

    private boolean isValid(double x, double y, double r) {
        boolean xOk = (-5 <= x) && (x <= 3);
        boolean yOk = (-5 < y) && (y < 5);
        boolean rOk = rOkay.contains(r);
        return xOk && yOk && rOk;
    }

    private boolean checkHit(double x, double y, double r) {
        boolean circle   = x <= 0 && y >= 0 && x * x + y * y <= r * r;
        boolean triangle = x >= 0 && y >= 0 && y <= r - 2 * x;
        boolean square   = x >= 0 && x <= r && y <= 0 && y >= -r;
        return circle || triangle || square;
    }
}
