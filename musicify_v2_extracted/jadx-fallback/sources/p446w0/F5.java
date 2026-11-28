package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F5 implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0.i.a f78172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6510u5 f78173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p213k0.e f78174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f78175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0.d.b f78176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Q.k f78177f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w0.J5.b f78178g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ H0.h f78179h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ S.T0 f78180j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p507z1.X f78181k;
    public final /* synthetic */ p024b0.T0 l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ K.p1 f78182x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ V0.f0 f78183y;

    public F5(O0.i.a r1, p446w0.C6510u5 r2, p213k0.e r3, boolean r4, k0.d.b r5, Q.k r6, w0.J5.b r7, H0.h r8, S.T0 r9, p507z1.X r10, p024b0.T0 r11, K.p1 r12, V0.f0 r13) {
            r0 = this;
            r0.<init>()
            r0.f78172a = r1
            r0.f78173b = r2
            r0.f78174c = r3
            r0.f78175d = r4
            r0.f78176e = r5
            r0.f78177f = r6
            r0.f78178g = r7
            r0.f78179h = r8
            r0.f78180j = r9
            r0.f78181k = r10
            r0.l = r11
            r0.f78182x = r12
            r0.f78183y = r13
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r22, java.lang.Integer r23) {
            r21 = this;
            r0 = r21
            r10 = r22
            z0.n r10 = (p506z0.InterfaceC6988n) r10
            r1 = r23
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
            boolean r1 = r10.s(r1, r2)
            if (r1 == 0) goto L79
            r1 = 2132018184(0x7f140408, float:1.9674667E38)
            B3.h.l(r10, r1)
            float r1 = p466x0.G0.f82511a
            w0.B5 r1 = p446w0.B5.f78004a
            float r1 = p446w0.B5.f78006c
            float r2 = p446w0.B5.f78005b
            O0.i$a r3 = r0.f78172a
            O0.i r1 = S.C2062f1.a(r3, r1, r2)
            V0.i0 r7 = new V0.i0
            w0.u5 r14 = r0.f78173b
            long r2 = r14.f79844i
            r7.<init>(r2)
            w0.S3 r11 = new w0.S3
            V0.f0 r15 = r0.f78183y
            boolean r12 = r0.f78175d
            Q.k r13 = r0.f78177f
            r16 = 1
            r11.<init>(r12, r13, r14, r15, r16)
            r16 = r12
            r2 = -2009308227(0xffffffff883c63bd, float:-5.6691434E-34)
            H0.h r20 = H0.i.c(r2, r4, r11, r10)
            w0.A5 r8 = new w0.A5
            k0.e r12 = r0.f78174c
            k0.d$b r5 = r0.f78176e
            r19 = r14
            w0.J5$b r14 = r0.f78178g
            H0.h r15 = r0.f78179h
            S.T0 r2 = r0.f78180j
            r18 = r2
            r11 = r8
            r17 = r13
            r13 = r5
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            z1.X r3 = r0.f78181k
            b0.T0 r4 = r0.l
            Q.k r6 = r0.f78177f
            boolean r2 = r0.f78175d
            K.p1 r9 = r0.f78182x
            r11 = 0
            r0 = r12
            r5 = r13
            p024b0.J.d(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            goto L7c
        L79:
            r10.I()
        L7c:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
