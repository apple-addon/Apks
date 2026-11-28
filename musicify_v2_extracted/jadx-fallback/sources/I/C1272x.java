package I;

import I.AbstractC1262s;

/* JADX INFO: renamed from: I.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1272x<T, V extends I.AbstractC1262s> implements I.InterfaceC1241h<T, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.q1 f6928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I.S0<T, V> f6929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f6930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V f6931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V f6932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final V f6933f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final T f6934g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f6935h;

    public C1272x(I.InterfaceC1274y<T> r7, I.S0<T, V> r8, T r9, V r10) {
            r6 = this;
            I.q1 r7 = r7.a()
            r6.<init>()
            r6.f6928a = r7
            r6.f6929b = r8
            r6.f6930c = r9
            oi.l r0 = r8.a()
            java.lang.Object r9 = r0.invoke(r9)
            I.s r9 = (I.AbstractC1262s) r9
            r6.f6931d = r9
            I.s r0 = Gj.r.e(r10)
            r6.f6932e = r0
            oi.l r8 = r8.b()
            I.s r0 = r7.b(r9, r10)
            java.lang.Object r8 = r8.invoke(r0)
            r6.f6934g = r8
            V extends I.s r8 = r7.f6837c
            if (r8 != 0) goto L37
            I.s r8 = r9.c()
            r7.f6837c = r8
        L37:
            V extends I.s r8 = r7.f6837c
            if (r8 == 0) goto L89
            int r8 = r8.b()
            r0 = 0
            r1 = 0
            r3 = r0
        L43:
            if (r3 >= r8) goto L59
            r9.getClass()
            float r4 = r10.a(r3)
            I.G r5 = r7.f6835a
            long r4 = r5.c(r4)
            long r1 = java.lang.Math.max(r1, r4)
            int r3 = r3 + 1
            goto L43
        L59:
            r6.f6935h = r1
            I.s r7 = r7.c(r1, r9, r10)
            I.s r7 = Gj.r.e(r7)
            r6.f6933f = r7
            int r7 = r7.b()
        L69:
            if (r0 >= r7) goto L88
            V extends I.s r8 = r6.f6933f
            float r9 = r8.a(r0)
            I.q1 r10 = r6.f6928a
            float r10 = r10.a()
            float r10 = -r10
            I.q1 r1 = r6.f6928a
            float r1 = r1.a()
            float r9 = p425ui.j.g(r9, r10, r1)
            r8.e(r9, r0)
            int r0 = r0 + 1
            goto L69
        L88:
            return
        L89:
            java.lang.String r6 = "velocityVector"
            kotlin.jvm.internal.l.m(r6)
            r6 = 0
            throw r6
    }

    @Override // I.InterfaceC1241h
    public final boolean a() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // I.InterfaceC1241h
    public final V b(long r3) {
            r2 = this;
            boolean r0 = r2.c(r3)
            if (r0 != 0) goto L11
            V extends I.s r0 = r2.f6932e
            I.q1 r1 = r2.f6928a
            V extends I.s r2 = r2.f6931d
            I.s r2 = r1.c(r3, r2, r0)
            return r2
        L11:
            V extends I.s r2 = r2.f6933f
            return r2
    }

    @Override // I.InterfaceC1241h
    public final long d() {
            r2 = this;
            long r0 = r2.f6935h
            return r0
    }

    @Override // I.InterfaceC1241h
    public final I.S0<T, V> e() {
            r0 = this;
            I.S0<T, V extends I.s> r0 = r0.f6929b
            return r0
    }

    @Override // I.InterfaceC1241h
    public final T f(long r12) {
            r11 = this;
            boolean r0 = r11.c(r12)
            if (r0 != 0) goto L57
            I.S0<T, V extends I.s> r0 = r11.f6929b
            oi.l r0 = r0.b()
            V extends I.s r1 = r11.f6932e
            I.q1 r2 = r11.f6928a
            V extends I.s r11 = r11.f6931d
            V extends I.s r3 = r2.f6836b
            if (r3 != 0) goto L1c
            I.s r3 = r11.c()
            r2.f6836b = r3
        L1c:
            V extends I.s r3 = r2.f6836b
            r4 = 0
            java.lang.String r5 = "valueVector"
            if (r3 == 0) goto L53
            int r3 = r3.b()
            r6 = 0
        L28:
            if (r6 >= r3) goto L46
            V extends I.s r7 = r2.f6836b
            if (r7 == 0) goto L42
            float r8 = r11.a(r6)
            float r9 = r1.a(r6)
            I.G r10 = r2.f6835a
            float r8 = r10.a(r8, r9, r12)
            r7.e(r8, r6)
            int r6 = r6 + 1
            goto L28
        L42:
            kotlin.jvm.internal.l.m(r5)
            throw r4
        L46:
            V extends I.s r11 = r2.f6836b
            if (r11 == 0) goto L4f
            java.lang.Object r11 = r0.invoke(r11)
            return r11
        L4f:
            kotlin.jvm.internal.l.m(r5)
            throw r4
        L53:
            kotlin.jvm.internal.l.m(r5)
            throw r4
        L57:
            T r11 = r11.f6934g
            return r11
    }

    @Override // I.InterfaceC1241h
    public final T g() {
            r0 = this;
            T r0 = r0.f6934g
            return r0
    }
}
