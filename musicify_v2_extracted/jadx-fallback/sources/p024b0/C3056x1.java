package p024b0;

/* JADX INFO: renamed from: b0.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3056x1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34756a;

    public /* synthetic */ C3056x1(int r1) {
            r0 = this;
            r0.f34756a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r2 = 0
            r3 = 0
            int r11 = r11.f34756a
            switch(r11) {
                case 0: goto Lf2;
                case 1: goto Leb;
                case 2: goto Le4;
                case 3: goto Lb8;
                case 4: goto L50;
                default: goto Lc;
            }
        Lc:
            java.lang.String r11 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"
            kotlin.jvm.internal.l.e(r12, r11)
            java.util.List r12 = (java.util.List) r12
            java.util.ArrayList r11 = new java.util.ArrayList
            int r0 = r12.size()
            r11.<init>(r0)
            r0 = r12
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
        L23:
            if (r3 >= r0) goto L4a
            java.lang.Object r1 = r12.get(r3)
            L0.u r4 = p507z1.H.f86242B
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            boolean r5 = kotlin.jvm.internal.l.c(r1, r5)
            if (r5 == 0) goto L35
        L33:
            r1 = r2
            goto L41
        L35:
            if (r1 == 0) goto L33
            java.lang.Object r4 = r4.f11357b
            oi.l r4 = (p308oi.l) r4
            java.lang.Object r1 = r4.invoke(r1)
            G1.b r1 = (G1.b) r1
        L41:
            kotlin.jvm.internal.l.d(r1)
            r11.add(r1)
            int r3 = r3 + 1
            goto L23
        L4a:
            G1.c r12 = new G1.c
            r12.<init>(r11)
            return r12
        L50:
            r0 = r12
            X0.c r0 = (X0.c) r0
            java.lang.String r11 = "$this$onDrawWithContent"
            kotlin.jvm.internal.l.g(r0, r11)
            r0.Z1()
            r11 = 0
            java.lang.Float r11 = java.lang.Float.valueOf(r11)
            long r1 = V0.C2558y.f23307e
            V0.y r12 = new V0.y
            r12.<init>(r1)
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r11, r12)
            r11 = 1056964608(0x3f000000, float:0.5)
            java.lang.Float r11 = java.lang.Float.valueOf(r11)
            r12 = 1063675494(0x3f666666, float:0.9)
            long r4 = V0.C2558y.b(r1, r12)
            V0.y r12 = new V0.y
            r12.<init>(r4)
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r11, r12)
            r11 = 1065353216(0x3f800000, float:1.0)
            java.lang.Float r11 = java.lang.Float.valueOf(r11)
            r12 = 1058642330(0x3f19999a, float:0.6)
            long r1 = V0.C2558y.b(r1, r12)
            V0.y r12 = new V0.y
            r12.<init>(r1)
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r11, r12)
            kotlin.Pair[] r5 = new kotlin.Pair[]{r3, r4, r1}
            r6 = 0
            r10 = 14
            r8 = 0
            V0.S r1 = V0.AbstractC2555v.a.d(r5, r6, r8, r10)
            r7 = 0
            r10 = 62
            r2 = 0
            r4 = 0
            r6 = 0
            r8 = 0
            r9 = 6
            X0.e.J1(r0, r1, r2, r4, r6, r7, r8, r9, r10)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Lb8:
            U0.c r12 = (U0.c) r12
            long r2 = r12.f21743a
            r4 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r4 = r4 & r2
            r6 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r11 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r11 == 0) goto Le1
            I.p r11 = new I.p
            r4 = 32
            long r2 = r2 >> r4
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            long r3 = r12.f21743a
            long r0 = r0 & r3
            int r12 = (int) r0
            float r12 = java.lang.Float.intBitsToFloat(r12)
            r11.<init>(r2, r12)
            goto Le3
        Le1:
            I.p r11 = p311p0.X.f67568a
        Le3:
            return r11
        Le4:
            com.apple.mediaservices.amskit.bindings.Session r12 = (com.apple.mediaservices.amskit.bindings.Session) r12
            com.apple.mediaservices.amskit.bindings.IMetricsIdentifierProvider r11 = com.apple.mediaservices.amskit.AMSKit.l(r12)
            return r11
        Leb:
            gk.g r12 = (gk.g) r12
            kotlin.Unit r11 = com.apple.android.music.mli.MLIViewModel.f(r12)
            return r11
        Lf2:
            p0.g0 r12 = (p311p0.g0) r12
            z1.c r11 = r12.f67633g
            java.lang.String r11 = r11.f86347b
            long r4 = r12.f67632f
            int r6 = p507z1.W.f86328c
            long r4 = r4 & r0
            int r4 = (int) r4
            r5 = -1
            if (r4 > 0) goto L103
        L101:
            r11 = r5
            goto L122
        L103:
            androidx.emoji2.text.c r6 = Fi.i.i()
            if (r6 != 0) goto L111
            if (r4 > 0) goto L10c
            goto L101
        L10c:
            int r11 = java.lang.Character.offsetByCodePoints(r11, r4, r5)
            goto L122
        L111:
            int r7 = r4 + (-1)
            int r6 = r6.b(r7, r11)
            if (r6 >= 0) goto L121
            if (r4 > 0) goto L11c
            goto L101
        L11c:
            int r11 = java.lang.Character.offsetByCodePoints(r11, r4, r5)
            goto L122
        L121:
            r11 = r6
        L122:
            if (r11 != r5) goto L125
            goto L12f
        L125:
            E1.h r2 = new E1.h
            long r4 = r12.f67632f
            long r0 = r0 & r4
            int r12 = (int) r0
            int r12 = r12 - r11
            r2.<init>(r12, r3)
        L12f:
            return r2
    }
}
