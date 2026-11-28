package p281nc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f65852a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final nc.n.a f65853a = null;

        static {
                nc.n$a r0 = new nc.n$a
                r0.<init>()
                nc.n.a.f65853a = r0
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
                goto L30
            L20:
                O0.i$a r0 = O0.i.a.f14365a
                r1 = 2131165414(0x7f0700e6, float:1.7945044E38)
                float r1 = E1.M.f(r2, r1)
                O0.i r0 = S.C2062f1.f(r0, r1)
                E1.M.c(r0, r2)
            L30:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    static {
            nc.n$a r0 = nc.n.a.f65853a
            H0.h r1 = new H0.h
            r2 = 1731407782(0x67332fa6, float:8.4618256E23)
            r3 = 0
            r1.<init>(r2, r0, r3)
            p281nc.n.f65852a = r1
            return
    }
}
