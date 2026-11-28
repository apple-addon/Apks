package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class M implements p308oi.q<S.InterfaceC2052c0, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f19627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f19628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p507z1.X f19629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f19630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f19631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f19632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Sb.O f19633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Integer, kotlin.Unit> f19634h;

    public M(java.lang.String r1, long r2, p507z1.X r4, boolean r5, boolean r6, boolean r7, Sb.O r8, p308oi.l<? super java.lang.Integer, kotlin.Unit> r9) {
            r0 = this;
            r0.<init>()
            r0.f19627a = r1
            r0.f19628b = r2
            r0.f19629c = r4
            r0.f19630d = r5
            r0.f19631e = r6
            r0.f19632f = r7
            r0.f19633g = r8
            r0.f19634h = r9
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.InterfaceC2052c0 r30, p506z0.InterfaceC6988n r31, java.lang.Integer r32) {
            r29 = this;
            r0 = r29
            r1 = r30
            S.c0 r1 = (S.InterfaceC2052c0) r1
            r6 = r31
            z0.n r6 = (p506z0.InterfaceC6988n) r6
            r2 = r32
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$FlowRow"
            kotlin.jvm.internal.l.g(r1, r3)
            r3 = r2 & 6
            if (r3 != 0) goto L25
            boolean r3 = r6.O(r1)
            if (r3 == 0) goto L23
            r3 = 4
            goto L24
        L23:
            r3 = 2
        L24:
            r2 = r2 | r3
        L25:
            r2 = r2 & 19
            r3 = 18
            if (r2 != r3) goto L37
            boolean r2 = r6.j()
            if (r2 != 0) goto L32
            goto L37
        L32:
            r6.I()
            goto Ld6
        L37:
            r2 = -1073206005(0xffffffffc0082d0b, float:-2.1277492)
            r6.P(r2)
            z1.X r3 = r0.f19629c
            O0.i$a r2 = O0.i.a.f14365a
            java.lang.String r4 = r0.f19627a
            if (r4 == 0) goto L4b
            int r4 = r4.length()
            if (r4 != 0) goto L50
        L4b:
            r28 = r2
            r22 = r3
            goto L96
        L50:
            r22 = r3
            O0.i r3 = r1.b(r2)
            r25 = 0
            r26 = 131064(0x1fff8, float:1.8366E-40)
            r4 = r2
            java.lang.String r2 = r0.f19627a
            r7 = r4
            long r4 = r0.f19628b
            r23 = r6
            r8 = r7
            r6 = 0
            r9 = r8
            r8 = 0
            r10 = r9
            r9 = 0
            r11 = r10
            r10 = 0
            r13 = r11
            r11 = 0
            r14 = r13
            r13 = 0
            r15 = r14
            r14 = 0
            r17 = r15
            r15 = 0
            r18 = r17
            r17 = 0
            r19 = r18
            r18 = 0
            r20 = r19
            r19 = 0
            r21 = r20
            r20 = 0
            r24 = r21
            r21 = 0
            r27 = r24
            r24 = 0
            r28 = r27
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r6 = r23
        L96:
            r6.J()
            r2 = -1073198302(0xffffffffc0084b22, float:-2.1295857)
            r6.P(r2)
            boolean r2 = r0.f19630d
            r9 = r28
            if (r2 == 0) goto Lbe
            O0.i r2 = r1.b(r9)
            boolean r3 = r0.f19631e
            if (r3 == 0) goto Lb0
            r3 = 1065353216(0x3f800000, float:1.0)
            goto Lb1
        Lb0:
            r3 = 0
        Lb1:
            O0.i r2 = R6.b.d(r2, r3)
            long r4 = r0.f19628b
            r7 = 0
            r8 = 0
            r3 = r22
            Sb.N.d(r2, r3, r4, r6, r7, r8)
        Lbe:
            r6.J()
            boolean r2 = r0.f19632f
            if (r2 == 0) goto Ld6
            O0.i r2 = r1.b(r9)
            long r4 = r0.f19628b
            r9 = 0
            Sb.O r3 = r0.f19633g
            oi.l<java.lang.Integer, kotlin.Unit> r7 = r0.f19634h
            r8 = r6
            r6 = r22
            Sb.N.b(r2, r3, r4, r6, r7, r8, r9)
        Ld6:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
