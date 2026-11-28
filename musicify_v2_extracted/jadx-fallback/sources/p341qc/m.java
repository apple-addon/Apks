package p341qc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f74229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f74230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f74231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f74232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f74233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f74234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f74235g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ mc.O.c f74236h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f74237j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f74238k;
    public final /* synthetic */ boolean l;

    public m(float r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, mc.O.c r5, boolean r6, boolean r7, boolean r8, boolean r9, boolean r10, boolean r11) {
            r0 = this;
            r0.<init>()
            r0.f74229a = r1
            r0.f74230b = r6
            r0.f74231c = r2
            r0.f74232d = r3
            r0.f74233e = r4
            r0.f74234f = r7
            r0.f74235g = r8
            r0.f74236h = r5
            r0.f74237j = r9
            r0.f74238k = r10
            r0.l = r11
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r17, java.lang.Integer r18) {
            r16 = this;
            r0 = r16
            r3 = r17
            z0.n r3 = (p506z0.InterfaceC6988n) r3
            r1 = r18
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r1 & 3
            r2 = 2
            if (r1 != r2) goto L1e
            boolean r1 = r3.j()
            if (r1 != 0) goto L1a
            goto L1e
        L1a:
            r3.I()
            goto L5b
        L1e:
            X2.s$a r1 = X2.s.a.f25535a
            X2.s r1 = p135g3.B.c(r1)
            float r2 = r0.f74229a
            X2.s r1 = p135g3.B.d(r1, r2)
            float r2 = p341qc.s.f74255a
            X2.s r1 = Z2.H.a(r1, r2)
            qc.l r4 = new qc.l
            java.lang.String r6 = r0.f74231c
            java.lang.String r7 = r0.f74232d
            boolean r14 = r0.f74238k
            boolean r15 = r0.l
            float r5 = r0.f74229a
            boolean r10 = r0.f74230b
            java.lang.String r8 = r0.f74233e
            boolean r11 = r0.f74234f
            boolean r12 = r0.f74235g
            mc.O$c r9 = r0.f74236h
            boolean r13 = r0.f74237j
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r0 = -1954465816(0xffffffff8b8137e8, float:-4.977311E-32)
            r2 = 1
            H0.h r2 = H0.i.c(r0, r2, r4, r3)
            r0 = r1
            r1 = 0
            r4 = 384(0x180, float:5.38E-43)
            r5 = 2
            p135g3.f.a(r0, r1, r2, r3, r4, r5)
        L5b:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
