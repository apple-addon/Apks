package I;

import I.AbstractC1262s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T0<T, V extends I.AbstractC1262s> implements I.S0<T, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p308oi.l<T, V> f6679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<V, T> f6680b;

    public T0(p308oi.l<? super T, ? extends V> r1, p308oi.l<? super V, ? extends T> r2) {
            r0 = this;
            r0.<init>()
            r0.f6679a = r1
            r0.f6680b = r2
            return
    }

    @Override // I.S0
    public final p308oi.l<T, V> a() {
            r0 = this;
            oi.l<T, V extends I.s> r0 = r0.f6679a
            return r0
    }

    @Override // I.S0
    public final p308oi.l<V, T> b() {
            r0 = this;
            oi.l<V extends I.s, T> r0 = r0.f6680b
            return r0
    }
}
