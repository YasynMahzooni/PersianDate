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
    
    public void addEvent(PersianDateTime dateTime, E event) {
        Objects.requireNonNull(dateTime, "dateTime cannot be null");
        Objects.requireNonNull(event, "event cannot be null");
        timeline.put(dateTime, event);
    }
    
    public E removeEvent(PersianDateTime dateTime) {
        Objects.requireNonNull(dateTime, "dateTime cannot be null");
        return timeline.remove(dateTime);
    }
    
    public E findExact(PersianDateTime dateTime) {
        Objects.requireNonNull(dateTime, "dateTime cannot be null");
        return timeline.get(dateTime);
    }
    
    public E getFloor(PersianDateTime dateTime) {
        Objects.requireNonNull(dateTime, "dateTime cannot be null");
        Map.Entry<PersianDateTime, E> entry = timeline.floorEntry(dateTime);
        return entry == null ? null : entry.getValue();
    }
    
    public E getCeil(PersianDateTime dateTime) {
        Objects.requireNonNull(dateTime, "dateTime cannot be null");
        Map.Entry<PersianDateTime, E> entry = timeline.ceilingEntry(dateTime);
        return entry == null ? null : entry.getValue();
    }
    
    public Set<PersianDateTime> timestamps() {
        return Collections.unmodifiableSet(timeline.keySet());
    }
    
    public Collection<E> events() {
        return Collections.unmodifiableCollection(timeline.values());
    }
    
    //TODO: add methods(size, toString, equals, etc.)
}
