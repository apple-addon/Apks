package H0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Object f5945a = null;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            H0.i.f5945a = r0
            return
    }

    public static final int a(int r0, int r1) {
            int r1 = r1 % 10
            int r1 = r1 * 3
            int r1 = r1 + 1
            int r0 = r0 << r1
            return r0
    }

    public static final H0.h b(p506z0.InterfaceC6988n r3, int r4, kotlin.jvm.internal.n r5) {
            r0 = 1
            int r1 = java.lang.Integer.rotateLeft(r4, r0)
            java.lang.Object r2 = H0.i.f5945a
            r3.F(r1, r2)
            java.lang.Object r1 = r3.A()
            z0.n$a$a r2 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r2) goto L1b
            H0.h r1 = new H0.h
            r1.<init>(r4, r5, r0)
            r3.t(r1)
            goto L25
        L1b:
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl"
            kotlin.jvm.internal.l.e(r1, r4)
            H0.h r1 = (H0.h) r1
            r1.h(r5)
        L25:
            r3.M()
            return r1
    }

    public static final H0.h c(int r2, boolean r3, p020ai.InterfaceC2826f r4, p506z0.InterfaceC6988n r5) {
            java.lang.Object r0 = r5.A()
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r0 != r1) goto L10
            H0.h r0 = new H0.h
            r0.<init>(r2, r4, r3)
            r5.t(r0)
        L10:
            H0.h r0 = (H0.h) r0
            r0.h(r4)
            return r0
    }

    public static final boolean d(p506z0.Q0 r2, p506z0.Q0 r3) {
            if (r2 == 0) goto L28
            boolean r0 = r2 instanceof p506z0.S0
            if (r0 == 0) goto L26
            boolean r0 = r3 instanceof p506z0.S0
            if (r0 == 0) goto L26
            r0 = r2
            z0.S0 r0 = (p506z0.S0) r0
            boolean r1 = r0.b()
            if (r1 == 0) goto L28
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L28
            z0.a r2 = r0.f85920c
            z0.S0 r3 = (p506z0.S0) r3
            z0.a r3 = r3.f85920c
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L26
            goto L28
        L26:
            r2 = 0
            return r2
        L28:
            r2 = 1
            return r2
    }
}
