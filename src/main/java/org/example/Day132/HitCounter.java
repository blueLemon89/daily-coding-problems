package org.example.Day132;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/*
Design and implement a HitCounter class that keeps track of requests (or hits). It should support the following operations:

record(timestamp): records a hit that happened at timestamp
total(): returns the total number of hits recorded
range(lower, upper): returns the number of hits that occurred between timestamps lower and upper (inclusive)
 */
public class HitCounter {

    public record Request(Timestamp timestamp) {}
    private final List<Request> requests;

    public HitCounter() {
        this.requests = new ArrayList<>();
    }

    // records a hit at the current time
    public void record(Timestamp timestamp) {
        if(timestamp == null) {
            return;
        }
        this.requests.add(new Request(timestamp));
    }

    // returns the total number of hits
    public int total() {
        return this.requests.size();
    }

    public List<Request> getRequests() {
        return this.requests;
    }

    // returns the number of hits that occurred between timestamps 'lower' and 'upper' (inclusive) 0 <= lower <= current <= upper
    public int range(Timestamp lower, Timestamp upper) {
        List<Request> temp = getRequests();

        return temp.stream()
                .sorted(Comparator.comparing(Request::timestamp))
                .filter(r -> r.timestamp.after(lower) && r.timestamp.before(upper))
                .toList()
                .size();
    }

    public static void main(String[] args) throws InterruptedException {
        HitCounter counter = new HitCounter();
        Timestamp lower = new Timestamp(System.currentTimeMillis());
        for(int i = 0 ; i < 10; i++) {
            counter.record(new Timestamp(System.currentTimeMillis()));
            Thread.sleep(10);
        }
        Timestamp upper = new Timestamp(System.currentTimeMillis());
        System.out.println(counter.total());

        System.out.println(counter.range(lower, upper));
    }
}
