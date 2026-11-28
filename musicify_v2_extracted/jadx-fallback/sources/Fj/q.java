package Fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4502a;

    public /* synthetic */ q(int r1) {
            r0 = this;
            r0.f4502a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            r0 = 1
            r1 = 0
            r2 = 0
            int r8 = r8.f4502a
            switch(r8) {
                case 0: goto Lf4;
                case 1: goto Ld6;
                case 2: goto Lcc;
                case 3: goto Lc5;
                case 4: goto Lbe;
                case 5: goto Lb7;
                case 6: goto L67;
                default: goto L8;
            }
        L8:
            java.lang.String r8 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"
            kotlin.jvm.internal.l.e(r9, r8)
            java.util.List r9 = (java.util.List) r9
            K1.f r8 = new K1.f
            java.lang.Object r2 = r9.get(r2)
            float r3 = K1.f.a.f9868b
            z1.I r3 = p507z1.H.f86244D
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            kotlin.jvm.internal.l.c(r2, r4)
            if (r2 == 0) goto L29
            oi.l<java.lang.Object, java.lang.Object> r3 = r3.f86275b
            java.lang.Object r2 = r3.invoke(r2)
            K1.f$a r2 = (K1.f.a) r2
            goto L2a
        L29:
            r2 = r1
        L2a:
            kotlin.jvm.internal.l.d(r2)
            java.lang.Object r0 = r9.get(r0)
            z1.I r3 = p507z1.H.f86245E
            kotlin.jvm.internal.l.c(r0, r4)
            if (r0 == 0) goto L41
            oi.l<java.lang.Object, java.lang.Object> r3 = r3.f86275b
            java.lang.Object r0 = r3.invoke(r0)
            K1.f$c r0 = (K1.f.c) r0
            goto L42
        L41:
            r0 = r1
        L42:
            kotlin.jvm.internal.l.d(r0)
            r3 = 2
            java.lang.Object r9 = r9.get(r3)
            z1.I r3 = p507z1.H.f86246F
            kotlin.jvm.internal.l.c(r9, r4)
            if (r9 == 0) goto L5a
            oi.l<java.lang.Object, java.lang.Object> r1 = r3.f86275b
            java.lang.Object r9 = r1.invoke(r9)
            r1 = r9
            K1.f$b r1 = (K1.f.b) r1
        L5a:
            kotlin.jvm.internal.l.d(r1)
            float r9 = r2.f9871a
            int r0 = r0.f9873a
            int r1 = r1.f9872a
            r8.<init>(r9, r0, r1)
            return r8
        L67:
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            java.lang.String r8 = "<destruct>"
            kotlin.jvm.internal.l.g(r9, r8)
            java.lang.Object r8 = r9.getKey()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r9.getValue()
            boolean r0 = r9 instanceof java.lang.Boolean
            java.lang.String r1 = "\""
            if (r0 != 0) goto Lac
            boolean r0 = r9 instanceof java.lang.Number
            if (r0 == 0) goto L83
            goto Lac
        L83:
            boolean r0 = r9 instanceof java.util.List
            if (r0 == 0) goto L9c
            r2 = r9
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            Vb.N r6 = new Vb.N
            r9 = 5
            r6.<init>(r9)
            java.lang.String r4 = "["
            java.lang.String r5 = "]"
            r3 = 0
            r7 = 25
            java.lang.String r9 = p042bi.v.j0(r2, r3, r4, r5, r6, r7)
            goto Lb0
        L9c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r9)
            r0.append(r1)
            java.lang.String r9 = r0.toString()
            goto Lb0
        Lac:
            java.lang.String r9 = r9.toString()
        Lb0:
            java.lang.String r0 = "\":"
            java.lang.String r8 = J4.C1480w1.d(r1, r8, r0, r9)
            return r8
        Lb7:
            gk.z r9 = (gk.z) r9
            kotlin.Unit r8 = com.apple.mediaservices.amsuikit.pageview.sheets.ServiceMultiPlatterViewKt.g(r9)
            return r8
        Lbe:
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r9 = (com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor) r9
            com.apple.mediaservices.amskit.accounts.MediaAccount r8 = com.apple.mediaservices.amskit.webcontainers.JSAccountOption.b(r9)
            return r8
        Lc5:
            com.apple.mediaservices.amskit.bindings.AuthenticateResult r9 = (com.apple.mediaservices.amskit.bindings.AuthenticateResult) r9
            com.apple.mediaservices.amskit.authentication.AuthenticateResult r8 = com.apple.mediaservices.amskit.authentication.bootstrap.BootstrapAuthenticateTask.a(r9)
            return r8
        Lcc:
            X0.e r9 = (X0.e) r9
            java.lang.String r8 = "$this$LinearProgressIndicator"
            kotlin.jvm.internal.l.g(r9, r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Ld6:
            p0.g0 r9 = (p311p0.g0) r9
            java.lang.Integer r8 = r9.a()
            if (r8 == 0) goto Lf3
            int r8 = r8.intValue()
            E1.h r1 = new E1.h
            long r3 = r9.f67632f
            int r9 = p507z1.W.f86328c
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            int r9 = (int) r3
            int r8 = r8 - r9
            r1.<init>(r2, r8)
        Lf3:
            return r1
        Lf4:
            if (r9 != 0) goto Lf7
            goto Lf8
        Lf7:
            r0 = r2
        Lf8:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r0)
            return r8
    }
}
