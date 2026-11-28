package I;

import I.AbstractC1262s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T0<T, V extends AbstractC1262s> implements S0<T, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<T, V> f6679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<V, T> f6680b;

    /* JADX WARN: Multi-variable type inference failed */
    public T0(p308oi.l<? super T, ? extends V> lVar, p308oi.l<? super V, ? extends T> lVar2) {
        this.f6679a = lVar;
        this.f6680b = lVar2;
    }

    @Override // I.S0
    public final p308oi.l<T, V> a() {
        return this.f6679a;
    }

    @Override // I.S0
    public final p308oi.l<V, T> b() {
        return this.f6680b;
    }
}
