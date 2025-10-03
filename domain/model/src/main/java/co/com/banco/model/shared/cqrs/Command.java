package co.com.banco.model.shared.cqrs;

public record Command<P, C>(P payload, C context) {
}

