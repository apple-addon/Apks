package Si;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends Re.C1906e {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20671a = null;

        static {
                Si.b[] r0 = Si.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Si.b r1 = Si.b.FLEXIBLE_LOWER_BOUND     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                Si.b r1 = Si.b.FLEXIBLE_UPPER_BOUND     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                Si.b r1 = Si.b.INFLEXIBLE     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                Si.f.a.f20671a = r0
                return
        }
    }

    @Override // Re.C1906e
    public final p426uj.d0 d(Ei.g0 r2, Si.a r3, p426uj.c0 r4, p426uj.AbstractC6333z r5) {
            r1 = this;
            java.lang.String r0 = "typeAttr"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "typeParameterUpperBoundEraser"
            kotlin.jvm.internal.l.g(r4, r0)
            boolean r0 = r3 instanceof Si.a
            if (r0 != 0) goto L13
            uj.d0 r1 = super.d(r2, r3, r4, r5)
            return r1
        L13:
            boolean r1 = r3.f20657d
            if (r1 == 0) goto L18
            goto L1e
        L18:
            Si.b r1 = Si.b.INFLEXIBLE
            Si.a r3 = r3.c(r1)
        L1e:
            int[] r1 = Si.f.a.f20671a
            Si.b r4 = r3.f20656c
            int r4 = r4.ordinal()
            r1 = r1[r4]
            r4 = 1
            if (r1 == r4) goto L74
            r4 = 2
            if (r1 == r4) goto L38
            r4 = 3
            if (r1 != r4) goto L32
            goto L38
        L32:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L38:
            uj.p0 r1 = r2.B()
            boolean r1 = r1.a()
            if (r1 != 0) goto L52
            uj.f0 r1 = new uj.f0
            uj.p0 r3 = p426uj.p0.INVARIANT
            Bi.m r2 = p232kj.d.e(r2)
            uj.H r2 = r2.o()
            r1.<init>(r2, r3)
            return r1
        L52:
            uj.Y r1 = r5.n0()
            java.util.List r1 = r1.getParameters()
            java.lang.String r4 = "getParameters(...)"
            kotlin.jvm.internal.l.f(r1, r4)
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L6f
            uj.f0 r1 = new uj.f0
            uj.p0 r2 = p426uj.p0.OUT_VARIANCE
            r1.<init>(r5, r2)
            return r1
        L6f:
            uj.e0 r1 = p426uj.m0.k(r2, r3)
            return r1
        L74:
            uj.f0 r1 = new uj.f0
            uj.p0 r2 = p426uj.p0.INVARIANT
            r1.<init>(r5, r2)
            return r1
    }
}
