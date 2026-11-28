package p446w0;

/* JADX INFO: renamed from: w0.f3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6404f3 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final /* synthetic */ V0.f0 f79133H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0.i f79134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6510u5 f79135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f79136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.String, kotlin.Unit> f79137d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f79138e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p507z1.X f79139f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p024b0.T0 f79140g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p024b0.S0 f79141h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f79142j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f79143k;
    public final /* synthetic */ A.c l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ Q.k f79144x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ H0.h f79145y;

    public C6404f3(O0.i r1, p446w0.C6510u5 r2, java.lang.String r3, p308oi.l r4, boolean r5, p507z1.X r6, p024b0.T0 r7, p024b0.S0 r8, int r9, int r10, A.c r11, Q.k r12, H0.h r13, V0.f0 r14) {
            r0 = this;
            r0.<init>()
            r0.f79134a = r1
            r0.f79135b = r2
            r0.f79136c = r3
            r0.f79137d = r4
            r0.f79138e = r5
            r0.f79139f = r6
            r0.f79140g = r7
            r0.f79141h = r8
            r0.f79142j = r9
            r0.f79143k = r10
            r0.l = r11
            r0.f79144x = r12
            r0.f79145y = r13
            r0.f79133H = r14
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r20, java.lang.Integer r21) {
            r19 = this;
            r0 = r19
            r15 = r20
            z0.n r15 = (p506z0.InterfaceC6988n) r15
            r1 = r21
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r2 = r1 & 3
            r3 = 2
            r4 = 1
            if (r2 == r3) goto L16
            r2 = r4
            goto L17
        L16:
            r2 = 0
        L17:
            r1 = r1 & r4
            boolean r1 = r15.s(r1, r2)
            if (r1 == 0) goto L80
            r1 = -903106918(0xffffffffca2bae9a, float:-2812838.5)
            r15.P(r1)
            r15.J()
            O0.i$a r1 = O0.i.a.f14365a
            O0.i r2 = r0.f79134a
            O0.i r1 = r2.d1(r1)
            r2 = 2132018184(0x7f140408, float:1.9674667E38)
            B3.h.l(r15, r2)
            float r2 = p466x0.G0.f82511a
            float r2 = p446w0.Y2.f78797c
            float r3 = p446w0.Y2.f78796b
            O0.i r2 = S.C2062f1.a(r1, r2, r3)
            V0.i0 r13 = new V0.i0
            w0.u5 r11 = r0.f79135b
            long r5 = r11.f79844i
            r13.<init>(r5)
            w0.e3 r5 = new w0.e3
            V0.f0 r12 = r0.f79133H
            java.lang.String r6 = r0.f79136c
            boolean r3 = r0.f79138e
            A.c r8 = r0.l
            Q.k r9 = r0.f79144x
            H0.h r10 = r0.f79145y
            r7 = r3
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            r1 = -1189274459(0xffffffffb91d1ca5, float:-1.4983358E-4)
            H0.h r14 = H0.i.c(r1, r4, r5, r15)
            z1.X r4 = r0.f79139f
            r17 = 196608(0x30000, float:2.75506E-40)
            r18 = 4096(0x1000, float:5.74E-42)
            oi.l<java.lang.String, kotlin.Unit> r1 = r0.f79137d
            b0.T0 r5 = r0.f79140g
            r7 = r6
            b0.S0 r6 = r0.f79141h
            r10 = r7
            r7 = 0
            r11 = r10
            r10 = r8
            int r8 = r0.f79142j
            int r0 = r0.f79143k
            r12 = r9
            r9 = r0
            r0 = r11
            r11 = 0
            r16 = 0
            p024b0.J.b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            goto L83
        L80:
            r15.I()
        L83:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
