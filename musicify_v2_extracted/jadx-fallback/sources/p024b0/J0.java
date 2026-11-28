package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f34267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34270e;

    public /* synthetic */ J0(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4, int r5) {
            r0 = this;
            r0.f34266a = r5
            r0.f34268c = r1
            r0.f34269d = r2
            r0.f34270e = r3
            r0.f34267b = r4
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            int r0 = r8.f34266a
            switch(r0) {
                case 0: goto L3c;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r8.f34268c
            z0.M r0 = (p506z0.M) r0
            if (r9 == r0) goto L34
            boolean r0 = r9 instanceof M0.w
            if (r0 == 0) goto L31
            java.lang.Object r0 = r8.f34269d
            H0.j r0 = (H0.j) r0
            int r0 = r0.f5946a
            int r1 = r8.f34267b
            int r0 = r0 - r1
            java.lang.Object r8 = r8.f34270e
            F.G r8 = (F.G) r8
            int r1 = r8.a(r9)
            if (r1 < 0) goto L27
            int[] r2 = r8.f3522c
            r1 = r2[r1]
            goto L2a
        L27:
            r1 = 2147483647(0x7fffffff, float:NaN)
        L2a:
            int r0 = java.lang.Math.min(r0, r1)
            r8.h(r0, r9)
        L31:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "A derived state calculation cannot read itself"
            r8.<init>(r9)
            throw r8
        L3c:
            r0 = r9
            m1.y0$a r0 = (m1.y0.a) r0
            java.lang.Object r9 = r8.f34268c
            b0.K0 r9 = (p024b0.K0) r9
            oi.a<b0.O1> r1 = r9.f34283d
            java.lang.Object r1 = r1.invoke()
            b0.O1 r1 = (p024b0.O1) r1
            if (r1 == 0) goto L51
            z1.Q r1 = r1.f34333a
        L4f:
            r3 = r1
            goto L53
        L51:
            r1 = 0
            goto L4f
        L53:
            java.lang.Object r1 = r8.f34269d
            m1.d0 r1 = (p252m1.InterfaceC5440d0) r1
            O1.n r1 = r1.getLayoutDirection()
            O1.n r2 = O1.n.Rtl
            r6 = 0
            if (r1 != r2) goto L63
            r1 = 1
            r4 = r1
            goto L64
        L63:
            r4 = r6
        L64:
            java.lang.Object r1 = r8.f34270e
            r7 = r1
            m1.y0 r7 = (p252m1.y0) r7
            int r5 = r7.f65019a
            E1.Y r2 = r9.f34282c
            int r1 = r9.f34281b
            U0.d r1 = p024b0.H1.a(r0, r1, r2, r3, r4, r5)
            O.D0 r2 = O.D0.Horizontal
            int r3 = r7.f65019a
            b0.J1 r9 = r9.f34280a
            int r8 = r8.f34267b
            r9.a(r2, r1, r8, r3)
            z0.z0 r8 = r9.f34272a
            float r8 = r8.a()
            float r8 = -r8
            int r8 = java.lang.Math.round(r8)
            m1.y0.a.k(r0, r7, r8, r6)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
