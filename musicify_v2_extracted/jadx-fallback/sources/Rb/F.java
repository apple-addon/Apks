package Rb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class F implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16980c;

    public /* synthetic */ F(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f16978a = r2
            r0.f16979b = r1
            r0.f16980c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r15 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r15.f16979b
            java.lang.Object r3 = r15.f16980c
            int r15 = r15.f16978a
            switch(r15) {
                case 0: goto L147;
                case 1: goto L123;
                case 2: goto L116;
                case 3: goto Lfa;
                default: goto Lb;
            }
        Lb:
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            java.lang.Object r15 = r3.getValue()
            O1.l r15 = (O1.l) r15
            long r3 = r15.f14406a
            p0.p0 r2 = (p311p0.p0) r2
            U0.c r15 = r2.i()
            r5 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            if (r15 == 0) goto Lf4
            z1.c r7 = r2.m()
            if (r7 == 0) goto Lf4
            java.lang.String r7 = r7.f86347b
            int r7 = r7.length()
            if (r7 != 0) goto L32
            goto Lf4
        L32:
            z0.C0 r7 = r2.f67675s
            java.lang.Object r7 = r7.getValue()
            b0.F0 r7 = (p024b0.F0) r7
            r8 = -1
            if (r7 != 0) goto L3f
            r7 = r8
            goto L47
        L3f:
            int[] r9 = p0.s0.c.f67698a
            int r7 = r7.ordinal()
            r7 = r9[r7]
        L47:
            if (r7 == r8) goto Lf4
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r10 = 2
            r11 = 32
            if (r7 == r1) goto L69
            if (r7 == r10) goto L69
            r1 = 3
            if (r7 != r1) goto L63
            E1.L r1 = r2.n()
            long r12 = r1.f3072b
            int r1 = p507z1.W.f86328c
            long r12 = r12 & r8
        L61:
            int r1 = (int) r12
            goto L73
        L63:
            ai.n r15 = new ai.n
            r15.<init>()
            throw r15
        L69:
            E1.L r1 = r2.n()
            long r12 = r1.f3072b
            int r1 = p507z1.W.f86328c
            long r12 = r12 >> r11
            goto L61
        L73:
            b0.U0 r7 = r2.f67661d
            if (r7 == 0) goto Lf4
            b0.O1 r7 = r7.d()
            if (r7 != 0) goto L7f
            goto Lf4
        L7f:
            b0.U0 r12 = r2.f67661d
            if (r12 == 0) goto Lf4
            b0.k1 r12 = r12.f34390a
            z1.c r12 = r12.f34566a
            if (r12 != 0) goto L8a
            goto Lf4
        L8a:
            E1.B r2 = r2.f67659b
            int r1 = r2.b(r1)
            java.lang.String r2 = r12.f86347b
            int r2 = r2.length()
            int r0 = p425ui.j.h(r1, r0, r2)
            long r1 = r15.f21743a
            long r1 = r7.d(r1)
            long r1 = r1 >> r11
            int r15 = (int) r1
            float r15 = java.lang.Float.intBitsToFloat(r15)
            z1.Q r1 = r7.f34333a
            z1.s r2 = r1.f86314b
            int r0 = r2.d(r0)
            float r7 = r1.f(r0)
            float r1 = r1.g(r0)
            float r12 = java.lang.Math.min(r7, r1)
            float r1 = java.lang.Math.max(r7, r1)
            float r1 = p425ui.j.g(r15, r12, r1)
            r12 = 0
            boolean r7 = O1.l.b(r3, r12)
            if (r7 != 0) goto Ld8
            float r15 = r15 - r1
            float r15 = java.lang.Math.abs(r15)
            long r3 = r3 >> r11
            int r3 = (int) r3
            int r3 = r3 / r10
            float r3 = (float) r3
            int r15 = (r15 > r3 ? 1 : (r15 == r3 ? 0 : -1))
            if (r15 <= 0) goto Ld8
            goto Lf4
        Ld8:
            float r15 = r2.f(r0)
            float r0 = r2.b(r0)
            float r0 = r0 - r15
            float r2 = (float) r10
            float r0 = r0 / r2
            float r0 = r0 + r15
            int r15 = java.lang.Float.floatToRawIntBits(r1)
            long r1 = (long) r15
            int r15 = java.lang.Float.floatToRawIntBits(r0)
            long r3 = (long) r15
            long r0 = r1 << r11
            long r2 = r3 & r8
            long r5 = r0 | r2
        Lf4:
            U0.c r15 = new U0.c
            r15.<init>(r5)
            return r15
        Lfa:
            oi.a r2 = (p308oi.a) r2
            r2.invoke()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            r12 = 0
            r13 = 0
            r4 = r3
            N8.q r4 = (N8.q) r4
            java.lang.String r7 = "GenresFilter"
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r14 = 1008(0x3f0, float:1.413E-42)
            com.apple.android.music.metrics.c.h(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            kotlin.Unit r15 = kotlin.Unit.f62964a
            return r15
        L116:
            oi.a r2 = (p308oi.a) r2
            r2.invoke()
            oi.a r3 = (p308oi.a) r3
            r3.invoke()
            kotlin.Unit r15 = kotlin.Unit.f62964a
            return r15
        L123:
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            java.lang.Object r15 = r3.getValue()
            androidx.lifecycle.u$b r15 = (androidx.lifecycle.AbstractC2922u.b) r15
            androidx.lifecycle.u$b r3 = androidx.lifecycle.AbstractC2922u.b.STARTED
            boolean r15 = r15.a(r3)
            if (r15 == 0) goto L142
            oi.a r2 = (p308oi.a) r2
            java.lang.Object r15 = r2.invoke()
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto L142
            r0 = r1
        L142:
            java.lang.Boolean r15 = java.lang.Boolean.valueOf(r0)
            return r15
        L147:
            android.content.ContentResolver r2 = (android.content.ContentResolver) r2
            Rb.G$a r3 = (Rb.G.a) r3
            r2.unregisterContentObserver(r3)
            kotlin.Unit r15 = kotlin.Unit.f62964a
            return r15
    }
}
