package S1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final H0.h f18971a = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final S1.E.a f18972a = null;

        static {
                S1.E$a r0 = new S1.E$a
                r1 = 2
                r0.<init>(r1)
                S1.E.a.f18972a = r0
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r2 = this;
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r2 = r4.intValue()
                r4 = r2 & 3
                r0 = 2
                r1 = 1
                if (r4 == r0) goto L10
                r4 = r1
                goto L11
            L10:
                r4 = 0
            L11:
                r2 = r2 & r1
                boolean r2 = r3.s(r2, r4)
                if (r2 == 0) goto L19
                goto L1c
            L19:
                r3.I()
            L1c:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    static {
            H0.h r0 = new H0.h
            r1 = 0
            S1.E$a r2 = S1.E.a.f18972a
            r3 = 210148896(0xc869e20, float:2.0741137E-31)
            r0.<init>(r3, r2, r1)
            S1.E.f18971a = r0
            return
    }
}
