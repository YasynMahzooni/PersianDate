package cby.date.persian;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

public class Timeline<E> {
    private final String name;
    private final TreeMap<PersianDateTime, E> timeline = new TreeMap<>();
    
    public Timeline(String name) {
        this.name = Objects.requireNonNull(name, "name cannot be null");
    }
    
    public String name() {
        return name;
    }
    
    public E addEvent(PersianDateTime dateTime, E event) {
        Objects.requireNonNull(dateTime, "dateTime cannot be null");
        Objects.requireNonNull(event, "event cannot be null");
        return timeline.put(dateTime, event);
    }
    
    public E removeEvent(PersianDateTime dateTime) {
        Objects.requireNonNull(dateTime, "dateTime cannot be null");
        return timeline.remove(dateTime);
    }
    
    public E findExact(PersianDateTime dateTime) {
        Objects.requireNonNull(dateTime, "dateTime cannot be null");
        return timeline.get(dateTime);
    }
    
    public E floorEvent(PersianDateTime dateTime) {
        Objects.requireNonNull(dateTime, "dateTime cannot be null");
        Map.Entry<PersianDateTime, E> entry = timeline.floorEntry(dateTime);
        return entry == null ? null : entry.getValue();
    }
    
    public E ceilEvent(PersianDateTime dateTime) {
        Objects.requireNonNull(dateTime, "dateTime cannot be null");
        Map.Entry<PersianDateTime, E> entry = timeline.ceilingEntry(dateTime);
        return entry == null ? null : entry.getValue();
    }
    
    public PersianDateTime floorTimestamp(PersianDateTime dateTime) {
        Objects.requireNonNull(dateTime, "dateTime cannot be null");
        return timeline.floorKey(dateTime);
    }
    
    public PersianDateTime ceilTimestamp(PersianDateTime dateTime) {
        Objects.requireNonNull(dateTime, "dateTime cannot be null");
        return timeline.ceilingKey(dateTime);
    }
    
    public Set<PersianDateTime> timestamps() {
        return Collections.unmodifiableSet(timeline.keySet());
    }
    
    public Collection<E> events() {
        return Collections.unmodifiableCollection(timeline.values());
    }
    
    public int size() {
        return timeline.size();
    }
    
    public void clear() {
        timeline.clear();
    }
    
    public boolean containsTimestamp(PersianDateTime dateTime) {
        Objects.requireNonNull(dateTime, "dateTime cannot be null");
        return timeline.containsKey(dateTime);
    }
    
    public boolean containsEvent(E event) {
        Objects.requireNonNull(event, "event cannot be null");
        return timeline.containsValue(event);
    }
    
    @Override
    public String toString() {
        return name + ":{" + timeline.toString() + "}";
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Timeline<E> timeline = (Timeline<E>) o;
        return Objects.equals(name, timeline.name) && Objects.equals(this.timeline, timeline);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(name, timeline);
    }
}
