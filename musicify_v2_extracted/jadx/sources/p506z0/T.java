package p506z0;

import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T<T> extends O0<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t1<T> f85925b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(a aVar) {
        super(aVar);
        G1 g10 = G1.f85886a;
        this.f85925b = g10;
    }

    @Override // p506z0.O0
    public final P0<T> b(T t9) {
        return new P0<>(this, t9, t9 == null, this.f85925b, true);
    }
}
