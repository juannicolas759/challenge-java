package co.com.banco.model.shared.cqrs;

public record Query<P, C>(P payload, C context) {
    public Query(C c) {
        this(null, c);
    }
}
