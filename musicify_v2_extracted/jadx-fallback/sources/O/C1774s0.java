package O;

/* JADX INFO: renamed from: O.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1774s0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.io.Serializable f14235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14237f;

    public /* synthetic */ C1774s0(int r1, java.io.Serializable r2, java.lang.Object r3, java.lang.Object r4, java.lang.Object r5, java.lang.Object r6) {
            r0 = this;
            r0.f14232a = r1
            r0.f14233b = r3
            r0.f14234c = r4
            r0.f14235d = r2
            r0.f14236e = r5
            r0.f14237f = r6
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            int r0 = r7.f14232a
            switch(r0) {
                case 0: goto L42;
                default: goto L5;
            }
        L5:
            r1 = r8
            V.M r1 = (V.M) r1
            java.lang.String r8 = "$this$LazyVerticalGrid"
            kotlin.jvm.internal.l.g(r1, r8)
            java.lang.Object r8 = r7.f14233b
            oi.l r8 = (p308oi.l) r8
            if (r8 == 0) goto L16
            r8.invoke(r1)
        L16:
            java.lang.Object r8 = r7.f14234c
            java.util.List r8 = (java.util.List) r8
            int r2 = r8.size()
            Sb.D3 r0 = new Sb.D3
            java.lang.Object r3 = r7.f14236e
            oi.q r3 = (p308oi.q) r3
            java.lang.Object r4 = r7.f14237f
            oi.p r4 = (p308oi.p) r4
            java.io.Serializable r7 = r7.f14235d
            java.lang.String r7 = (java.lang.String) r7
            r0.<init>(r8, r7, r3, r4)
            H0.h r6 = new H0.h
            r7 = -400696223(0xffffffffe81ddc61, float:-2.9819072E24)
            r8 = 1
            r6.<init>(r7, r0, r8)
            V.L r5 = V.L.f23042a
            r3 = 0
            r4 = 0
            r1.h(r2, r3, r4, r5, r6)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L42:
            java.lang.Float r8 = (java.lang.Float) r8
            float r8 = r8.floatValue()
            java.lang.Object r0 = r7.f14233b
            O.o0 r0 = (O.C1767o0) r0
            Pj.c r1 = r0.f14149e
            O.o0$a r1 = O.C1767o0.e(r1)
            r2 = 1
            if (r1 == 0) goto L86
            r0.f(r1)
            java.lang.Object r0 = r7.f14234c
            kotlin.jvm.internal.F r0 = (kotlin.jvm.internal.F) r0
            T r3 = r0.f62969a
            O.o0$a r3 = (O.C1767o0.a) r3
            O.o0$a r3 = r3.a(r1)
            r0.f62969a = r3
            java.lang.Object r0 = r7.f14236e
            O.m1 r0 = (O.m1) r0
            long r3 = r3.f14153a
            long r3 = r0.e(r3)
            float r0 = r0.i(r3)
            java.io.Serializable r3 = r7.f14235d
            kotlin.jvm.internal.C r3 = (kotlin.jvm.internal.C) r3
            r3.f62966a = r0
            float r0 = r0 - r8
            boolean r8 = O.C1763m0.a(r0)
            r8 = r8 ^ r2
            java.lang.Object r7 = r7.f14237f
            kotlin.jvm.internal.B r7 = (kotlin.jvm.internal.B) r7
            r7.f62965a = r8
        L86:
            if (r1 == 0) goto L89
            goto L8a
        L89:
            r2 = 0
        L8a:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r2)
            return r7
    }
}
