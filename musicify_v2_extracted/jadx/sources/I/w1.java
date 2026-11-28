package I;

import I.AbstractC1262s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w1<V extends AbstractC1262s> implements n1<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B f6926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p1<V> f6927d;

    public w1(int i10, int i11, B b10) {
        this.f6924a = i10;
        this.f6925b = i11;
        this.f6926c = b10;
        this.f6927d = new p1<>(new J(i10, i11, b10));
    }

    @Override // I.n1
    public final int e() {
        return this.f6925b;
    }

    @Override // I.n1
    public final int g() {
        return this.f6924a;
    }

    @Override // I.j1
    public final V h(long j10, V v9, V v10, V v11) {
        return (V) this.f6927d.h(j10, v9, v10, v11);
    }

    @Override // I.j1
    public final V i(long j10, V v9, V v10, V v11) {
        return (V) this.f6927d.i(j10, v9, v10, v11);
    }
}
