package Sb;

/* JADX INFO: renamed from: Sb.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2166c implements p308oi.q<S.InterfaceC2095v, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final /* synthetic */ Sb.U4 f20056H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final /* synthetic */ O1.n f20057L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f20058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f20059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ O1.c f20060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f20061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f20062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f20063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ U0.d f20064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f20065h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f20066j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float f20067k;
    public final /* synthetic */ V0.C2558y l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ O1.h f20068x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ p003a0.g f20069y;

    public C2166c(float r1, float r2, O1.c r3, p308oi.a r4, java.lang.String r5, java.lang.String r6, U0.d r7, float r8, float r9, float r10, V0.C2558y r11, O1.h r12, p003a0.g r13, Sb.U4 r14, O1.n r15) {
            r0 = this;
            r0.<init>()
            r0.f20058a = r1
            r0.f20059b = r2
            r0.f20060c = r3
            r0.f20061d = r4
            r0.f20062e = r5
            r0.f20063f = r6
            r0.f20064g = r7
            r0.f20065h = r8
            r0.f20066j = r9
            r0.f20067k = r10
            r0.l = r11
            r0.f20068x = r12
            r0.f20069y = r13
            r0.f20056H = r14
            r0.f20057L = r15
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.InterfaceC2095v r21, p506z0.InterfaceC6988n r22, java.lang.Integer r23) {
            r20 = this;
            r0 = r20
            r1 = r21
            S.v r1 = (S.InterfaceC2095v) r1
            r13 = r22
            z0.n r13 = (p506z0.InterfaceC6988n) r13
            r2 = r23
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$BoxWithConstraints"
            kotlin.jvm.internal.l.g(r1, r3)
            r3 = r2 & 6
            r4 = 2
            if (r3 != 0) goto L26
            boolean r3 = r13.O(r1)
            if (r3 == 0) goto L24
            r3 = 4
            goto L25
        L24:
            r3 = r4
        L25:
            r2 = r2 | r3
        L26:
            r2 = r2 & 19
            r3 = 18
            if (r2 != r3) goto L38
            boolean r2 = r13.j()
            if (r2 != 0) goto L33
            goto L38
        L33:
            r13.I()
            goto Ldc
        L38:
            float r2 = r1.d()
            float r3 = r0.f20058a
            float r2 = r2 * r3
            float r3 = (float) r4
            float r4 = r0.f20059b
            float r3 = r3 * r4
            float r3 = r2 - r3
            O1.n r5 = O1.n.Ltr
            O1.n r6 = r0.f20057L
            O1.c r7 = r0.f20060c
            if (r6 != r5) goto L58
            float r5 = r1.d()
            float r5 = r5 - r2
            float r5 = r5 + r4
            float r2 = r7.A1(r5)
            goto L5c
        L58:
            float r2 = r7.A1(r4)
        L5c:
            O0.i$a r4 = O0.i.a.f14365a
            O0.e r5 = O0.c.a.f14341c
            O0.i r1 = r1.a(r4, r5)
            r4 = -270440553(0xffffffffefe16797, float:-1.3951872E29)
            r13.P(r4)
            U0.d r4 = r0.f20064g
            boolean r5 = r13.O(r4)
            float r6 = r0.f20065h
            boolean r7 = r13.d(r6)
            r5 = r5 | r7
            java.lang.Object r7 = r13.A()
            if (r5 != 0) goto L81
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r7 != r5) goto L89
        L81:
            Sb.b r7 = new Sb.b
            r7.<init>(r4, r6)
            r13.t(r7)
        L89:
            oi.l r7 = (p308oi.l) r7
            r13.J()
            O0.i r14 = S.D0.a(r1, r7)
            r16 = 0
            r19 = 11
            r15 = 0
            float r1 = r0.f20059b
            r18 = 0
            r17 = r1
            O0.i r1 = S.O0.j(r14, r15, r16, r17, r18, r19)
            O0.i r6 = S.C2062f1.s(r1, r3)
            Sb.Q r7 = new Sb.Q
            long r3 = r4.d()
            r1 = 32
            long r3 = r3 >> r1
            int r1 = (int) r3
            float r1 = java.lang.Float.intBitsToFloat(r1)
            float r1 = r1 - r2
            float r2 = r0.f20066j
            float r3 = r0.f20067k
            r7.<init>(r1, r2, r3)
            r1 = 13
            r3 = 0
            S.T0 r8 = S.O0.b(r3, r2, r3, r3, r1)
            r1 = 2131231988(0x7f0804f4, float:1.8080073E38)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            a0.g r11 = r0.f20069y
            r15 = 0
            oi.a<kotlin.Unit> r2 = r0.f20061d
            java.lang.String r3 = r0.f20062e
            java.lang.String r4 = r0.f20063f
            V0.y r9 = r0.l
            O1.h r10 = r0.f20068x
            Sb.U4 r12 = r0.f20056H
            r14 = 0
            Sb.D0.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
        Ldc:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
