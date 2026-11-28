package O;

/* JADX INFO: renamed from: O.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1783x implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14308d;

    public /* synthetic */ C1783x(O.C1781w r1, O.B1 r2, Nj.InterfaceC1721r0 r3, O.B0 r4) {
            r0 = this;
            r2 = 0
            r0.f14305a = r2
            r0.<init>()
            r0.f14306b = r1
            r0.f14307c = r3
            r0.f14308d = r4
            return
    }

    public /* synthetic */ C1783x(p311p0.InterfaceC5634q r2, p311p0.E r3, kotlin.jvm.internal.B r4) {
            r1 = this;
            r0 = 1
            r1.f14305a = r0
            r1.<init>()
            r1.f14306b = r2
            r1.f14307c = r3
            r1.f14308d = r4
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            int r0 = r5.f14305a
            switch(r0) {
                case 0: goto L24;
                default: goto L5;
            }
        L5:
            i1.x r6 = (p173i1.x) r6
            long r0 = r6.f59533c
            java.lang.Object r2 = r5.f14307c
            p0.E r2 = (p311p0.E) r2
            java.lang.Object r3 = r5.f14306b
            p0.q r3 = (p311p0.InterfaceC5634q) r3
            boolean r0 = r3.d(r0, r2)
            if (r0 == 0) goto L21
            r6.a()
            java.lang.Object r5 = r5.f14308d
            kotlin.jvm.internal.B r5 = (kotlin.jvm.internal.B) r5
            r6 = 1
            r5.f62965a = r6
        L21:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L24:
            java.lang.Float r6 = (java.lang.Float) r6
            float r6 = r6.floatValue()
            java.lang.Object r0 = r5.f14306b
            O.w r0 = (O.C1781w) r0
            boolean r1 = r0.f14278Q
            if (r1 == 0) goto L35
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L37
        L35:
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
        L37:
            float r2 = r1 * r6
            O.m1 r0 = r0.f14277M
            long r2 = r0.h(r2)
            long r2 = r0.e(r2)
            java.lang.Object r4 = r5.f14308d
            O.B0 r4 = (O.B0) r4
            long r2 = r4.a(r2)
            long r2 = r0.e(r2)
            float r0 = r0.g(r2)
            float r0 = r0 * r1
            float r1 = java.lang.Math.abs(r0)
            float r2 = java.lang.Math.abs(r6)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L82
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Scroll animation cancelled because scroll was not consumed ("
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = " < "
            r1.append(r0)
            r1.append(r6)
            r6 = 41
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            java.lang.Object r5 = r5.f14307c
            Nj.r0 r5 = (Nj.InterfaceC1721r0) r5
            Nj.C1727u0.f(r5, r6)
        L82:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
