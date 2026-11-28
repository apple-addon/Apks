package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6688a;

    public /* synthetic */ X0(int r1) {
            r0 = this;
            r0.f6688a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r10) {
            r9 = this;
            int r9 = r9.f6688a
            switch(r9) {
                case 0: goto Lcd;
                case 1: goto Lc3;
                case 2: goto Lad;
                case 3: goto La6;
                case 4: goto L9f;
                case 5: goto L6f;
                default: goto L5;
            }
        L5:
            java.lang.String r9 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r10, r9)
            java.util.List r10 = (java.util.List) r10
            r9 = 0
            java.lang.Object r9 = r10.get(r9)
            L0.u r0 = p507z1.H.f86255i
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r2 = kotlin.jvm.internal.l.c(r9, r1)
            java.lang.Object r0 = r0.f11357b
            oi.l r0 = (p308oi.l) r0
            r3 = 0
            if (r2 == 0) goto L22
        L20:
            r9 = r3
            goto L2a
        L22:
            if (r9 == 0) goto L20
            java.lang.Object r9 = r0.invoke(r9)
            z1.L r9 = (p507z1.L) r9
        L2a:
            r2 = 1
            java.lang.Object r2 = r10.get(r2)
            boolean r4 = kotlin.jvm.internal.l.c(r2, r1)
            if (r4 == 0) goto L37
        L35:
            r2 = r3
            goto L3f
        L37:
            if (r2 == 0) goto L35
            java.lang.Object r2 = r0.invoke(r2)
            z1.L r2 = (p507z1.L) r2
        L3f:
            r4 = 2
            java.lang.Object r4 = r10.get(r4)
            boolean r5 = kotlin.jvm.internal.l.c(r4, r1)
            if (r5 == 0) goto L4c
        L4a:
            r4 = r3
            goto L54
        L4c:
            if (r4 == 0) goto L4a
            java.lang.Object r4 = r0.invoke(r4)
            z1.L r4 = (p507z1.L) r4
        L54:
            r5 = 3
            java.lang.Object r10 = r10.get(r5)
            boolean r1 = kotlin.jvm.internal.l.c(r10, r1)
            if (r1 == 0) goto L60
            goto L69
        L60:
            if (r10 == 0) goto L69
            java.lang.Object r10 = r0.invoke(r10)
            r3 = r10
            z1.L r3 = (p507z1.L) r3
        L69:
            z1.S r10 = new z1.S
            r10.<init>(r9, r2, r4, r3)
            return r10
        L6f:
            X0.c r10 = (X0.c) r10
            X0.a$b r9 = r10.E1()
            long r1 = r9.d()
            V0.x r0 = r9.a()
            r0.save()
            X0.b r3 = r9.f25374a     // Catch: java.lang.Throwable -> L99
            r8 = 1
            r4 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r5 = 0
            r6 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r7 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r3.g(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L99
            r10.Z1()     // Catch: java.lang.Throwable -> L99
            H.C1151a.i(r9, r1)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L99:
            r0 = move-exception
            r10 = r0
            H.C1151a.i(r9, r1)
            throw r10
        L9f:
            gk.z r10 = (gk.z) r10
            kotlin.Unit r9 = com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt.d(r10)
            return r9
        La6:
            com.apple.mediaservices.amskit.bindings.AMSURL r10 = (com.apple.mediaservices.amskit.bindings.AMSURL) r10
            java.net.URL r9 = com.apple.mediaservices.amskit.idms.IdMSStaticBag.a(r10)
            return r9
        Lad:
            V0.M r10 = (V0.M) r10
            java.lang.String r9 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r10, r9)
            r9 = 1
            r10.v0(r9)
            a0.g r0 = p003a0.h.f28635a
            r10.B1(r0)
            r10.P(r9)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        Lc3:
            android.net.Uri r10 = (android.net.Uri) r10
            java.lang.String r9 = "it"
            kotlin.jvm.internal.l.g(r10, r9)
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            return r9
        Lcd:
            O1.f r10 = (O1.f) r10
            I.o r9 = new I.o
            float r10 = r10.f14397a
            r9.<init>(r10)
            return r9
    }
}
