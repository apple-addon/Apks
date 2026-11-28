package p421uc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class y implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f76712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p421uc.H f76713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f76714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f76715d;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f76716a = null;

        static {
                uc.H[] r0 = p421uc.H.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                uc.H r1 = p421uc.H.HORIZONTAL     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                uc.H r1 = p421uc.H.VERTICAL     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                uc.y.a.f76716a = r0
                return
        }
    }

    public y(java.lang.String r1, p421uc.H r2, java.util.ArrayList r3, p506z0.InterfaceC7000t0 r4) {
            r0 = this;
            r0.<init>()
            r0.f76712a = r1
            r0.f76713b = r2
            r0.f76714c = r3
            r0.f76715d = r4
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r6, java.lang.Integer r7) {
            r5 = this;
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r7 = r7 & 3
            r0 = 2
            if (r7 != r0) goto L18
            boolean r7 = r6.j()
            if (r7 != 0) goto L14
            goto L18
        L14:
            r6.I()
            goto L69
        L18:
            java.lang.String r7 = r5.f76712a
            if (r7 == 0) goto L2a
            z0.t0 r1 = r5.f76715d
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L69
        L2a:
            r1 = 0
            r2 = 1
            if (r7 == 0) goto L30
            r7 = r2
            goto L31
        L30:
            r7 = r1
        L31:
            int[] r3 = uc.y.a.f76716a
            uc.H r4 = r5.f76713b
            int r4 = r4.ordinal()
            r3 = r3[r4]
            java.util.ArrayList r5 = r5.f76714c
            if (r3 == r2) goto L5d
            if (r3 != r0) goto L4e
            r0 = 866013738(0x339e522a, float:7.372394E-8)
            r6.P(r0)
            p421uc.G.h(r5, r7, r2, r6, r1)
            r6.J()
            goto L69
        L4e:
            r5 = 866005603(0x339e3263, float:7.3666136E-8)
            r6.P(r5)
            r6.J()
            ai.n r5 = new ai.n
            r5.<init>()
            throw r5
        L5d:
            r0 = 866008044(0x339e3bec, float:7.368348E-8)
            r6.P(r0)
            p421uc.G.c(r5, r7, r2, r6, r1)
            r6.J()
        L69:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
