package p378s7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements p308oi.q<p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, ? extends kotlin.Unit>, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f75383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f75384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q.k f75385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H0.h f75386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6510u5 f75387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f75388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f75389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.String, kotlin.Unit> f75390h;

    public k(java.lang.String r1, boolean r2, Q.k r3, H0.h r4, p446w0.C6510u5 r5, int r6, long r7, p308oi.l r9) {
            r0 = this;
            r0.<init>()
            r0.f75383a = r1
            r0.f75384b = r2
            r0.f75385c = r3
            r0.f75386d = r4
            r0.f75387e = r5
            r0.f75388f = r6
            r0.f75389g = r7
            r0.f75390h = r9
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, ? extends kotlin.Unit> r24, p506z0.InterfaceC6988n r25, java.lang.Integer r26) {
            r23 = this;
            r0 = r23
            r2 = r24
            oi.p r2 = (p308oi.p) r2
            r1 = r25
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r3 = r26
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "innerText"
            kotlin.jvm.internal.l.g(r2, r4)
            r4 = r3 & 6
            if (r4 != 0) goto L25
            boolean r4 = r1.C(r2)
            if (r4 == 0) goto L23
            r4 = 4
            goto L24
        L23:
            r4 = 2
        L24:
            r3 = r3 | r4
        L25:
            r4 = r3 & 19
            r5 = 18
            if (r4 != r5) goto L36
            boolean r4 = r1.j()
            if (r4 != 0) goto L32
            goto L36
        L32:
            r1.I()
            goto L9d
        L36:
            w0.B5 r4 = p446w0.B5.f78004a
            A.c r5 = E1.Z.a.f3106a
            r6 = 0
            float r6 = (float) r6
            float r7 = p378s7.n.f75403a
            S.T0 r15 = new S.T0
            r15.<init>(r6, r7, r6, r7)
            s7.i r6 = new s7.i
            int r7 = r0.f75388f
            long r8 = r0.f75389g
            r6.<init>(r7, r8)
            r7 = -283272516(0xffffffffef1d9abc, float:-4.877621E28)
            r8 = 1
            H0.h r10 = H0.i.c(r7, r8, r6, r1)
            s7.j r16 = new s7.j
            oi.l<java.lang.String, kotlin.Unit> r6 = r0.f75390h
            long r11 = r0.f75389g
            java.lang.String r7 = r0.f75383a
            boolean r9 = r0.f75384b
            r19 = r6
            r17 = r7
            r18 = r9
            r20 = r11
            r16.<init>(r17, r18, r19, r20)
            r6 = r16
            r7 = 1133608970(0x4391800a, float:291.0003)
            H0.h r11 = H0.i.c(r7, r8, r6, r1)
            int r3 = r3 << 3
            r3 = r3 & 112(0x70, float:1.57E-43)
            r6 = 805527936(0x30036180, float:4.779608E-10)
            r18 = r3 | r6
            w0.u5 r14 = r0.f75387e
            H0.h r9 = r0.f75386d
            r19 = 100663302(0x6000006, float:2.4074142E-35)
            r20 = 161984(0x278c0, float:2.26988E-40)
            r17 = r1
            java.lang.String r1 = r0.f75383a
            r3 = 1
            r6 = r4
            boolean r4 = r0.f75384b
            Q.k r0 = r0.f75385c
            r7 = 0
            r8 = 0
            r12 = 0
            r13 = 0
            r16 = 0
            r22 = r6
            r6 = r0
            r0 = r22
            r0.b(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
        L9d:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
