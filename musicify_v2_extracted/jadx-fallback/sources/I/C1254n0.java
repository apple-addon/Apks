package I;

import I.AbstractC1262s;

/* JADX INFO: renamed from: I.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1254n0<V extends I.AbstractC1262s> implements I.j1<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.j1<V> f6808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6809b;

    public C1254n0(I.j1<V> r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f6808a = r1
            r0.f6809b = r2
            return
    }

    @Override // I.j1
    public final boolean a() {
            r0 = this;
            I.j1<V extends I.s> r0 = r0.f6808a
            boolean r0 = r0.a()
            return r0
    }

    @Override // I.j1
    public final long b(V r3, V r4, V r5) {
            r2 = this;
            I.j1<V extends I.s> r0 = r2.f6808a
            long r3 = r0.b(r3, r4, r5)
            long r0 = r2.f6809b
            long r3 = r3 + r0
            return r3
    }

    public final boolean equals(java.lang.Object r7) {
            r6 = this;
            boolean r0 = r7 instanceof I.C1254n0
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            I.n0 r7 = (I.C1254n0) r7
            long r2 = r7.f6809b
            long r4 = r6.f6809b
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto L1c
            I.j1<V extends I.s> r7 = r7.f6808a
            I.j1<V extends I.s> r6 = r6.f6808a
            boolean r6 = kotlin.jvm.internal.l.c(r7, r6)
            if (r6 == 0) goto L1c
            r6 = 1
            return r6
        L1c:
            return r1
    }

    @Override // I.j1
    public final V h(long r4, V r6, V r7, V r8) {
            r3 = this;
            long r0 = r3.f6809b
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 >= 0) goto L7
            return r6
        L7:
            I.j1<V extends I.s> r3 = r3.f6808a
            long r4 = r4 - r0
            I.s r3 = r3.h(r4, r6, r7, r8)
            return r3
    }

    public final int hashCode() {
            r3 = this;
            I.j1<V extends I.s> r0 = r3.f6808a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            long r1 = r3.f6809b
            int r3 = java.lang.Long.hashCode(r1)
            int r3 = r3 + r0
            return r3
    }

    @Override // I.j1
    public final V i(long r4, V r6, V r7, V r8) {
            r3 = this;
            long r0 = r3.f6809b
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 >= 0) goto L7
            return r8
        L7:
            I.j1<V extends I.s> r3 = r3.f6808a
            long r4 = r4 - r0
            I.s r3 = r3.i(r4, r6, r7, r8)
            return r3
    }
}
