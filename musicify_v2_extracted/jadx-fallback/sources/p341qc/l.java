package p341qc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f74219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f74220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f74221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f74222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f74223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f74224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f74225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ mc.O.c f74226h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f74227j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f74228k;
    public final /* synthetic */ boolean l;

    public l(float r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, mc.O.c r5, boolean r6, boolean r7, boolean r8, boolean r9, boolean r10, boolean r11) {
            r0 = this;
            r0.<init>()
            r0.f74219a = r1
            r0.f74220b = r6
            r0.f74221c = r2
            r0.f74222d = r3
            r0.f74223e = r4
            r0.f74224f = r7
            r0.f74225g = r8
            r0.f74226h = r5
            r0.f74227j = r9
            r0.f74228k = r10
            r0.l = r11
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r20, java.lang.Integer r21) {
            r19 = this;
            r0 = r19
            r4 = r20
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            r1 = r21
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r1 & 3
            r2 = 2
            if (r1 != r2) goto L1e
            boolean r1 = r4.j()
            if (r1 != 0) goto L1a
            goto L1e
        L1a:
            r4.I()
            goto L6f
        L1e:
            float r6 = p341qc.s.f74256b
            float r1 = (float) r2
            float r1 = r1 * r6
            float r2 = r0.f74219a
            float r2 = r2 - r1
            X2.s$a r1 = X2.s.a.f25535a
            X2.s r5 = p135g3.B.c(r1)
            r1 = 0
            boolean r3 = r0.f74220b
            if (r3 == 0) goto L32
            float r7 = (float) r1
            goto L33
        L32:
            r7 = r6
        L33:
            if (r3 == 0) goto L38
            float r1 = (float) r1
            r9 = r1
            goto L39
        L38:
            r9 = r6
        L39:
            r8 = 0
            r10 = 4
            X2.s r1 = p135g3.t.d(r5, r6, r7, r8, r9, r10)
            qc.k r7 = new qc.k
            java.lang.String r9 = r0.f74221c
            java.lang.String r10 = r0.f74222d
            boolean r3 = r0.f74228k
            boolean r5 = r0.l
            boolean r13 = r0.f74220b
            java.lang.String r11 = r0.f74223e
            boolean r14 = r0.f74224f
            boolean r15 = r0.f74225g
            mc.O$c r12 = r0.f74226h
            boolean r0 = r0.f74227j
            r16 = r0
            r8 = r2
            r17 = r3
            r18 = r5
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r0 = -82671868(0xfffffffffb128704, float:-7.608138E35)
            r2 = 1
            H0.h r3 = H0.i.c(r0, r2, r7, r4)
            r5 = 3072(0xc00, float:4.305E-42)
            r6 = 2
            r0 = r1
            r1 = 0
            p135g3.y.a(r0, r1, r2, r3, r4, r5, r6)
        L6f:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
