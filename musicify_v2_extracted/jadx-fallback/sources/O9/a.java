package O9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f14798a = null;

    /* JADX INFO: renamed from: O9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0149a implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final O9.a.C0149a f14799a = null;

        static {
                O9.a$a r0 = new O9.a$a
                r0.<init>()
                O9.a.C0149a.f14799a = r0
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r1, p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
                r0 = this;
                U.d r1 = (U.InterfaceC2404d) r1
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                java.lang.Number r3 = (java.lang.Number) r3
                int r0 = r3.intValue()
                java.lang.String r3 = "$this$item"
                kotlin.jvm.internal.l.g(r1, r3)
                r0 = r0 & 17
                r1 = 16
                if (r0 != r1) goto L20
                boolean r0 = r2.j()
                if (r0 != 0) goto L1c
                goto L20
            L1c:
                r2.I()
                goto L2b
            L20:
                O0.i$a r0 = O0.i.a.f14365a
                float r1 = p446w0.k6.f79333a
                O0.i r0 = S.C2062f1.i(r0, r1)
                E1.M.c(r0, r2)
            L2b:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            O9.a$a r0 = O9.a.C0149a.f14799a
            H0.h r1 = new H0.h
            r2 = -1929965625(0xffffffff8cf70fc7, float:-3.8065871E-31)
            r3 = 0
            r1.<init>(r2, r0, r3)
            O9.a.f14798a = r1
            return
    }
}
