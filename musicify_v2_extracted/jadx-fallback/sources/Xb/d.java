package Xb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements p308oi.q<java.lang.String, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p507z1.X f26218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O0.i f26219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f26220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ K1.h f26221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f26222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f26223f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.util.Map<java.lang.String, p024b0.L0> f26224g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f26225h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f26226j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f26227k;
    public final /* synthetic */ p506z0.InterfaceC7000t0 l;

    public d(p507z1.X r1, O0.i r2, long r3, K1.h r5, int r6, int r7, java.util.Map r8, boolean r9, long r10, boolean r12, p506z0.InterfaceC7000t0 r13) {
            r0 = this;
            r0.<init>()
            r0.f26218a = r1
            r0.f26219b = r2
            r0.f26220c = r3
            r0.f26221d = r5
            r0.f26222e = r6
            r0.f26223f = r7
            r0.f26224g = r8
            r0.f26225h = r9
            r0.f26226j = r10
            r0.f26227k = r12
            r0.l = r13
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(java.lang.String r55, p506z0.InterfaceC6988n r56, java.lang.Integer r57) {
            r54 = this;
            r0 = r54
            r1 = r55
            java.lang.String r1 = (java.lang.String) r1
            r2 = r56
            z0.n r2 = (p506z0.InterfaceC6988n) r2
            r3 = r57
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "displayText"
            kotlin.jvm.internal.l.g(r1, r4)
            r4 = r3 & 6
            r5 = 2
            if (r4 != 0) goto L26
            boolean r4 = r2.O(r1)
            if (r4 == 0) goto L24
            r4 = 4
            goto L25
        L24:
            r4 = r5
        L25:
            r3 = r3 | r4
        L26:
            r3 = r3 & 19
            r4 = 18
            if (r3 != r4) goto L38
            boolean r3 = r2.j()
            if (r3 != 0) goto L33
            goto L38
        L33:
            r2.I()
            goto L1fb
        L38:
            z0.E1 r3 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r3 = r2.y(r3)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r4 = "fonts/NotoSansSymbols.otf"
            android.graphics.Typeface r3 = com.apple.android.music.utils.b1.a(r3, r4)
            z0.t0 r4 = r0.l
            z1.c$b r6 = new z1.c$b
            r6.<init>()
            r6.c(r1)
            z1.X r7 = r0.f26218a
            java.lang.String r1 = " "
            boolean r10 = r0.f26225h
            boolean r11 = r0.f26227k
            if (r10 == 0) goto L14f
            z1.L r12 = r7.f86331a
            D1.n r13 = r12.f86284d
            long r14 = r12.f86282b
            O1.q.g(r14)
            r55 = 1095216660480(0xff00000000, double:5.41108926696E-312)
            long r8 = r14 & r55
            float r12 = O1.p.c(r14)
            float r14 = (float) r5
            float r12 = r12 / r14
            long r16 = O1.q.p(r8, r12)
            kotlin.jvm.internal.l.d(r3)
            D1.s r21 = D1.b.b(r3)
            z1.L r8 = r7.f86331a
            r9 = r6
            long r5 = r8.f86288h
            r19 = r13
            z1.L r13 = new z1.L
            r31 = 0
            r32 = 65300(0xff14, float:9.1505E-41)
            r12 = r14
            long r14 = r0.f26226j
            r18 = 0
            r20 = 0
            r53 = r3
            java.lang.String r3 = r8.f86287g
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r30 = 0
            r22 = r3
            r23 = r5
            r13.<init>(r14, r16, r18, r19, r20, r21, r22, r23, r25, r26, r27, r28, r30, r31, r32)
            r34 = r14
            int r3 = r9.h(r13)
            r9.c(r1)     // Catch: java.lang.Throwable -> L14a
            kotlin.Unit r5 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L14a
            r9.f(r3)
            D1.s r41 = D1.b.b(r53)
            z1.L r33 = new z1.L
            r51 = 0
            r52 = 65300(0xff14, float:9.1505E-41)
            long r5 = r8.f86282b
            r38 = 0
            D1.n r3 = r8.f86284d
            r40 = 0
            java.lang.String r13 = r8.f86287g
            long r14 = r8.f86288h
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r50 = 0
            r39 = r3
            r36 = r5
            r42 = r13
            r43 = r14
            r33.<init>(r34, r36, r38, r39, r40, r41, r42, r43, r45, r46, r47, r48, r50, r51, r52)
            r3 = r33
            int r3 = r9.h(r3)
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> L145
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Throwable -> L145
            java.lang.CharSequence r4 = Gj.A.k0(r4)     // Catch: java.lang.Throwable -> L145
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L145
            r9.c(r4)     // Catch: java.lang.Throwable -> L145
            r9.f(r3)
            if (r11 == 0) goto L155
            long r3 = r8.f86282b
            O1.q.g(r3)
            long r5 = r3 & r55
            float r3 = O1.p.c(r3)
            float r3 = r3 / r12
            long r36 = O1.q.p(r5, r3)
            D1.s r41 = D1.b.b(r53)
            z1.L r33 = new z1.L
            r51 = 0
            r52 = 65300(0xff14, float:9.1505E-41)
            r38 = 0
            D1.n r3 = r8.f86284d
            r40 = 0
            java.lang.String r4 = r8.f86287g
            long r5 = r8.f86288h
            r45 = 0
            r46 = 0
            r47 = 0
            r48 = 0
            r50 = 0
            r39 = r3
            r42 = r4
            r43 = r5
            r33.<init>(r34, r36, r38, r39, r40, r41, r42, r43, r45, r46, r47, r48, r50, r51, r52)
            r3 = r33
            int r3 = r9.h(r3)
            r9.c(r1)     // Catch: java.lang.Throwable -> L140
            r9.f(r3)
            goto L155
        L140:
            r0 = move-exception
            r9.f(r3)
            throw r0
        L145:
            r0 = move-exception
            r9.f(r3)
            throw r0
        L14a:
            r0 = move-exception
            r9.f(r3)
            throw r0
        L14f:
            r9 = r6
            r55 = 1095216660480(0xff00000000, double:5.41108926696E-312)
        L155:
            if (r11 == 0) goto L1a5
            if (r10 != 0) goto L1a0
            z1.L r10 = new z1.L
            z1.L r3 = r7.f86331a
            long r3 = r3.f86282b
            O1.q.g(r3)
            long r5 = r3 & r55
            float r3 = O1.p.c(r3)
            r4 = 2
            float r4 = (float) r4
            float r3 = r3 / r4
            long r13 = O1.q.p(r5, r3)
            r28 = 0
            r29 = 65533(0xfffd, float:9.1831E-41)
            r11 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r27 = 0
            r10.<init>(r11, r13, r15, r16, r17, r18, r19, r20, r22, r23, r24, r25, r27, r28, r29)
            int r3 = r9.h(r10)
            r9.c(r1)     // Catch: java.lang.Throwable -> L19b
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L19b
            r9.f(r3)
            goto L1a0
        L19b:
            r0 = move-exception
            r9.f(r3)
            throw r0
        L1a0:
            java.lang.String r1 = "favorite_star_id"
            p024b0.M0.a(r9, r1)
        L1a5:
            z1.c r1 = r9.i()
            m1.o r3 = com.apple.android.music.utils.ExtensionsKt.f51081a
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.l.g(r7, r3)
            r3 = 2079209243(0x7bee371b, float:2.4737686E36)
            r2.P(r3)
            r21 = 0
            r22 = 0
            r8 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r20 = 0
            r23 = 16711679(0xfeffff, float:2.341805E-38)
            z1.X r19 = p507z1.X.a(r7, r8, r10, r12, r13, r14, r16, r17, r18, r20, r21, r22, r23)
            r2.J()
            r22 = 0
            r23 = 146424(0x23bf8, float:2.05184E-40)
            O0.i r3 = r0.f26219b
            long r4 = r0.f26220c
            r8 = 0
            K1.h r10 = r0.f26221d
            r11 = 0
            r13 = 0
            r14 = 0
            int r15 = r0.f26222e
            int r6 = r0.f26223f
            java.util.Map<java.lang.String, b0.L0> r0 = r0.f26224g
            r18 = 0
            r21 = 0
            r17 = r0
            r20 = r2
            r16 = r6
            r6 = 0
            r2 = r1
            p446w0.S5.c(r2, r3, r4, r6, r8, r10, r11, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
        L1fb:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
