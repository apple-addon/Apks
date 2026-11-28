package I;

import I.AbstractC1262s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w1<V extends I.AbstractC1262s> implements I.n1<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I.B f6926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final I.p1<V> f6927d;

    public w1(int r3, int r4, I.B r5) {
            r2 = this;
            r2.<init>()
            r2.f6924a = r3
            r2.f6925b = r4
            r2.f6926c = r5
            I.p1 r0 = new I.p1
            I.J r1 = new I.J
            r1.<init>(r3, r4, r5)
            r0.<init>(r1)
            r2.f6927d = r0
            return
    }

    @Override // I.n1
    public final int e() {
            r0 = this;
            int r0 = r0.f6925b
            return r0
    }

    @Override // I.n1
    public final int g() {
            r0 = this;
            int r0 = r0.f6924a
            return r0
    }

    @Override // I.j1
    public final V h(long r1, V r3, V r4, V r5) {
            r0 = this;
            I.p1<V extends I.s> r0 = r0.f6927d
            I.s r0 = r0.h(r1, r3, r4, r5)
            return r0
    }

    @Override // I.j1
    public final V i(long r1, V r3, V r4, V r5) {
            r0 = this;
            I.p1<V extends I.s> r0 = r0.f6927d
            I.s r0 = r0.i(r1, r3, r4, r5)
            return r0
    }
}
