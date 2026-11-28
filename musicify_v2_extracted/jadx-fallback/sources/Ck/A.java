package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class A implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2198d;

    public /* synthetic */ A(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f2195a = r4
            r0.f2196b = r1
            r0.f2197c = r2
            r0.f2198d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r11) {
            r10 = this;
            int r0 = r10.f2195a
            switch(r0) {
                case 0: goto L53;
                default: goto L5;
            }
        L5:
            S0.f r11 = (S0.f) r11
            java.lang.String r0 = "$this$drawWithCache"
            kotlin.jvm.internal.l.g(r11, r0)
            S0.b r0 = r11.f18920a
            long r0 = r0.c()
            r2 = 32
            long r0 = r0 >> r2
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            int r0 = p347qi.a.b(r0)
            S0.b r1 = r11.f18920a
            long r3 = r1.c()
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            int r1 = (int) r3
            float r1 = java.lang.Float.intBitsToFloat(r1)
            int r1 = p347qi.a.b(r1)
            long r3 = (long) r0
            long r2 = r3 << r2
            long r0 = (long) r1
            long r0 = r0 & r5
            long r6 = r2 | r0
            la.R0 r4 = new la.R0
            java.lang.Object r0 = r10.f2197c
            r8 = r0
            oi.a r8 = (p308oi.a) r8
            java.lang.Object r0 = r10.f2198d
            r9 = r0
            Y0.e r9 = (Y0.e) r9
            java.lang.Object r10 = r10.f2196b
            r5 = r10
            Y0.e r5 = (Y0.e) r5
            r4.<init>(r5, r6, r8, r9)
            lh.f r10 = r11.d(r4)
            return r10
        L53:
            Ck.l r11 = (Ck.InterfaceC1027l) r11
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r11, r0)
            long r0 = r11.d()
            r2 = 32
            long r3 = r0 >> r2
            int r3 = (int) r3
            float r3 = (float) r3
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            int r0 = (int) r0
            float r0 = (float) r0
            int r1 = java.lang.Float.floatToRawIntBits(r3)
            long r6 = (long) r1
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r0
            long r2 = r6 << r2
            long r0 = r0 & r4
            long r0 = r0 | r2
            long r2 = r11.a()
            long r2 = O1.m.c(r2)
            U0.d r0 = L0.a.e(r0, r2)
            java.lang.Object r1 = r10.f2196b
            Ck.K r1 = (Ck.K) r1
            oi.p<U0.d, U0.d, java.lang.Boolean> r2 = r1.f2226i
            java.lang.Object r3 = r10.f2197c
            U0.d r3 = (U0.d) r3
            java.lang.Object r0 = r2.invoke(r3, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lba
            java.util.HashSet<java.lang.Object> r0 = r1.f2234r
            java.lang.Object r1 = r11.getKey()
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto Lba
            java.lang.Object r10 = r10.f2198d
            oi.l r10 = (p308oi.l) r10
            java.lang.Object r10 = r10.invoke(r11)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto Lba
            r10 = 1
            goto Lbb
        Lba:
            r10 = 0
        Lbb:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            return r10
    }
}
