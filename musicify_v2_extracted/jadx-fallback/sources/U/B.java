package U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class B extends I.Q0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U.InterfaceC2413m f21581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final W.X f21582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f21583d;

    public B(long r2, boolean r4, U.InterfaceC2413m r5, W.X r6) {
            r1 = this;
            r0 = 2
            r1.<init>(r0)
            r1.f21581b = r5
            r1.f21582c = r6
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == 0) goto L12
            int r6 = O1.a.h(r2)
            goto L13
        L12:
            r6 = r5
        L13:
            if (r4 != 0) goto L19
            int r5 = O1.a.g(r2)
        L19:
            r2 = 5
            long r2 = O1.b.b(r6, r5, r2)
            r1.f21583d = r2
            return
    }

    public static U.A F(U.t r8, int r9) {
            U.m r0 = r8.f21581b
            java.lang.Object r3 = r0.f(r9)
            java.lang.Object r4 = r0.d(r9)
            W.X r0 = r8.f21582c
            long r6 = r8.f21583d
            java.util.List r5 = r8.u(r0, r9, r6)
            r1 = r8
            r2 = r9
            U.A r8 = r1.C(r2, r3, r4, r5, r6)
            return r8
    }

    public abstract U.A C(int r1, java.lang.Object r2, java.lang.Object r3, java.util.List<? extends p252m1.y0> r4, long r5);

    @Override // I.Q0
    public final W.Y s(int r8, int r9, long r10, int r12) {
            r7 = this;
            U.m r9 = r7.f21581b
            java.lang.Object r2 = r9.f(r8)
            java.lang.Object r3 = r9.d(r8)
            W.X r9 = r7.f21582c
            java.util.List r4 = r7.u(r9, r8, r10)
            r0 = r7
            r1 = r8
            r5 = r10
            U.A r7 = r0.C(r1, r2, r3, r4, r5)
            return r7
    }
}
