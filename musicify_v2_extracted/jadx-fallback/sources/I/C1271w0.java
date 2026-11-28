package I;

import I.AbstractC1262s;

/* JADX INFO: renamed from: I.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1271w0<T, V extends I.AbstractC1262s> implements I.InterfaceC1241h<T, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.j1<V> f6915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I.S0<T, V> f6916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f6917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final T f6918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V f6919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final V f6920f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final V f6921g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6922h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public V f6923i;

    public C1271w0() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public C1271w0(I.InterfaceC1249l<T> r1, I.S0<T, V> r2, T r3, T r4, V r5) {
            r0 = this;
            I.j1 r1 = r1.a(r2)
            r0.<init>()
            r0.f6915a = r1
            r0.f6916b = r2
            r0.f6917c = r4
            r0.f6918d = r3
            oi.l r1 = r2.a()
            java.lang.Object r1 = r1.invoke(r3)
            I.s r1 = (I.AbstractC1262s) r1
            r0.f6919e = r1
            oi.l r1 = r2.a()
            java.lang.Object r1 = r1.invoke(r4)
            I.s r1 = (I.AbstractC1262s) r1
            r0.f6920f = r1
            if (r5 == 0) goto L2e
            I.s r1 = Gj.r.e(r5)
            goto L3c
        L2e:
            oi.l r1 = r2.a()
            java.lang.Object r1 = r1.invoke(r3)
            I.s r1 = (I.AbstractC1262s) r1
            I.s r1 = r1.c()
        L3c:
            r0.f6921g = r1
            r1 = -1
            r0.f6922h = r1
            return
    }

    @Override // I.InterfaceC1241h
    public final boolean a() {
            r0 = this;
            I.j1<V extends I.s> r0 = r0.f6915a
            boolean r0 = r0.a()
            return r0
    }

    @Override // I.InterfaceC1241h
    public final V b(long r8) {
            r7 = this;
            boolean r0 = r7.c(r8)
            if (r0 != 0) goto L14
            V extends I.s r5 = r7.f6920f
            I.j1<V extends I.s> r1 = r7.f6915a
            V extends I.s r4 = r7.f6919e
            V extends I.s r6 = r7.f6921g
            r2 = r8
            I.s r7 = r1.i(r2, r4, r5, r6)
            return r7
        L14:
            V extends I.s r8 = r7.f6923i
            if (r8 != 0) goto L26
            V extends I.s r8 = r7.f6919e
            V extends I.s r9 = r7.f6920f
            V extends I.s r0 = r7.f6921g
            I.j1<V extends I.s> r1 = r7.f6915a
            I.s r8 = r1.d(r8, r9, r0)
            r7.f6923i = r8
        L26:
            return r8
    }

    @Override // I.InterfaceC1241h
    public final long d() {
            r4 = this;
            long r0 = r4.f6922h
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L16
            V extends I.s r0 = r4.f6920f
            I.j1<V extends I.s> r1 = r4.f6915a
            V extends I.s r2 = r4.f6919e
            V extends I.s r3 = r4.f6921g
            long r0 = r1.b(r2, r0, r3)
            r4.f6922h = r0
        L16:
            long r0 = r4.f6922h
            return r0
    }

    @Override // I.InterfaceC1241h
    public final I.S0<T, V> e() {
            r0 = this;
            I.S0<T, V extends I.s> r0 = r0.f6916b
            return r0
    }

    @Override // I.InterfaceC1241h
    public final T f(long r8) {
            r7 = this;
            boolean r0 = r7.c(r8)
            if (r0 != 0) goto L53
            V extends I.s r5 = r7.f6920f
            I.j1<V extends I.s> r1 = r7.f6915a
            V extends I.s r4 = r7.f6919e
            V extends I.s r6 = r7.f6921g
            r2 = r8
            I.s r8 = r1.h(r2, r4, r5, r6)
            int r9 = r8.b()
            r0 = 0
        L18:
            if (r0 >= r9) goto L48
            float r1 = r8.a(r0)
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 == 0) goto L45
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "AnimationVector cannot contain a NaN. "
            r1.<init>(r4)
            r1.append(r8)
            java.lang.String r4 = ". Animation: "
            r1.append(r4)
            r1.append(r7)
            java.lang.String r4 = ", playTimeNanos: "
            r1.append(r4)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            I.C1240g0.b(r1)
        L45:
            int r0 = r0 + 1
            goto L18
        L48:
            I.S0<T, V extends I.s> r7 = r7.f6916b
            oi.l r7 = r7.b()
            java.lang.Object r7 = r7.invoke(r8)
            return r7
        L53:
            T r7 = r7.f6917c
            return r7
    }

    @Override // I.InterfaceC1241h
    public final T g() {
            r0 = this;
            T r0 = r0.f6917c
            return r0
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TargetBasedAnimation: "
            r0.<init>(r1)
            T r1 = r5.f6918d
            r0.append(r1)
            java.lang.String r1 = " -> "
            r0.append(r1)
            T r1 = r5.f6917c
            r0.append(r1)
            java.lang.String r1 = ",initial velocity: "
            r0.append(r1)
            V extends I.s r1 = r5.f6921g
            r0.append(r1)
            java.lang.String r1 = ", duration: "
            r0.append(r1)
            long r1 = r5.d()
            r3 = 1000000(0xf4240, double:4.940656E-318)
            long r1 = r1 / r3
            r0.append(r1)
            java.lang.String r1 = " ms,animationSpec: "
            r0.append(r1)
            I.j1<V extends I.s> r5 = r5.f6915a
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            return r5
    }
}
