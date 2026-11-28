package p446w0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J4 implements p308oi.l<p133g1.b, java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f78305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<java.lang.Float, kotlin.Unit> f78306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p425ui.b<java.lang.Float> f78307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f78308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f78309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f78310f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<kotlin.Unit> f78311g;

    public J4(boolean r1, p308oi.l<? super java.lang.Float, kotlin.Unit> r2, p425ui.b<java.lang.Float> r3, int r4, boolean r5, float r6, p308oi.a<kotlin.Unit> r7) {
            r0 = this;
            r0.<init>()
            r0.f78305a = r1
            r0.f78306b = r2
            r0.f78307c = r3
            r0.f78308d = r4
            r0.f78309e = r5
            r0.f78310f = r6
            r0.f78311g = r7
            return
    }

    @Override // p308oi.l
    public final java.lang.Boolean invoke(p133g1.b r12) {
            r11 = this;
            g1.b r12 = (p133g1.b) r12
            android.view.KeyEvent r12 = r12.f58485a
            boolean r0 = r11.f78305a
            if (r0 != 0) goto Lb
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            return r11
        Lb:
            oi.l<java.lang.Float, kotlin.Unit> r0 = r11.f78306b
            if (r0 != 0) goto L12
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            return r11
        L12:
            int r1 = p133g1.c.j(r12)
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 != r2) goto L10b
            ui.b<java.lang.Float> r1 = r11.f78307c
            java.lang.Comparable r2 = r1.f()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            java.lang.Comparable r5 = r1.e()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            float r2 = r2 - r5
            float r2 = java.lang.Math.abs(r2)
            int r5 = r11.f78308d
            if (r5 <= 0) goto L3c
            int r5 = r5 + r4
            goto L3e
        L3c:
            r5 = 100
        L3e:
            float r6 = (float) r5
            float r2 = r2 / r6
            boolean r6 = r11.f78309e
            if (r6 == 0) goto L46
            r6 = -1
            goto L47
        L46:
            r6 = r4
        L47:
            int r12 = r12.getKeyCode()
            long r7 = E1.M.b(r12)
            long r9 = p133g1.a.f58464d
            boolean r12 = p133g1.a.a(r7, r9)
            float r11 = r11.f78310f
            if (r12 == 0) goto L6a
            float r12 = (float) r6
            float r12 = r12 * r2
            float r12 = r12 + r11
            java.lang.Float r11 = java.lang.Float.valueOf(r12)
            java.lang.Comparable r11 = p425ui.j.k(r11, r1)
            r0.invoke(r11)
        L67:
            r3 = r4
            goto L15e
        L6a:
            long r9 = p133g1.a.f58465e
            boolean r12 = p133g1.a.a(r7, r9)
            if (r12 == 0) goto L81
            float r12 = (float) r6
            float r12 = r12 * r2
            float r11 = r11 - r12
            java.lang.Float r11 = java.lang.Float.valueOf(r11)
            java.lang.Comparable r11 = p425ui.j.k(r11, r1)
            r0.invoke(r11)
            goto L67
        L81:
            long r9 = p133g1.a.f58467g
            boolean r12 = p133g1.a.a(r7, r9)
            if (r12 == 0) goto L98
            float r12 = (float) r6
            float r12 = r12 * r2
            float r12 = r12 + r11
            java.lang.Float r11 = java.lang.Float.valueOf(r12)
            java.lang.Comparable r11 = p425ui.j.k(r11, r1)
            r0.invoke(r11)
            goto L67
        L98:
            long r9 = p133g1.a.f58466f
            boolean r12 = p133g1.a.a(r7, r9)
            if (r12 == 0) goto Laf
            float r12 = (float) r6
            float r12 = r12 * r2
            float r11 = r11 - r12
            java.lang.Float r11 = java.lang.Float.valueOf(r11)
            java.lang.Comparable r11 = p425ui.j.k(r11, r1)
            r0.invoke(r11)
            goto L67
        Laf:
            long r9 = p133g1.a.f58481v
            boolean r12 = p133g1.a.a(r7, r9)
            if (r12 == 0) goto Lbf
            java.lang.Comparable r11 = r1.e()
            r0.invoke(r11)
            goto L67
        Lbf:
            long r9 = p133g1.a.w
            boolean r12 = p133g1.a.a(r7, r9)
            if (r12 == 0) goto Lcf
            java.lang.Comparable r11 = r1.f()
            r0.invoke(r11)
            goto L67
        Lcf:
            long r9 = p133g1.a.f58457C
            boolean r12 = p133g1.a.a(r7, r9)
            r6 = 10
            if (r12 == 0) goto Lee
            int r5 = r5 / r6
            int r12 = p425ui.j.h(r5, r4, r6)
            float r12 = (float) r12
            float r12 = r12 * r2
            float r11 = r11 - r12
            java.lang.Float r11 = java.lang.Float.valueOf(r11)
            java.lang.Comparable r11 = p425ui.j.k(r11, r1)
            r0.invoke(r11)
            goto L67
        Lee:
            long r9 = p133g1.a.f58458D
            boolean r12 = p133g1.a.a(r7, r9)
            if (r12 == 0) goto L15e
            int r5 = r5 / r6
            int r12 = p425ui.j.h(r5, r4, r6)
            float r12 = (float) r12
            float r12 = r12 * r2
            float r12 = r12 + r11
            java.lang.Float r11 = java.lang.Float.valueOf(r12)
            java.lang.Comparable r11 = p425ui.j.k(r11, r1)
            r0.invoke(r11)
            goto L67
        L10b:
            if (r1 != r4) goto L15e
            int r12 = r12.getKeyCode()
            long r0 = E1.M.b(r12)
            long r5 = p133g1.a.f58464d
            boolean r12 = p133g1.a.a(r0, r5)
            if (r12 != 0) goto L155
            long r5 = p133g1.a.f58465e
            boolean r12 = p133g1.a.a(r0, r5)
            if (r12 != 0) goto L155
            long r5 = p133g1.a.f58467g
            boolean r12 = p133g1.a.a(r0, r5)
            if (r12 != 0) goto L155
            long r5 = p133g1.a.f58466f
            boolean r12 = p133g1.a.a(r0, r5)
            if (r12 != 0) goto L155
            long r5 = p133g1.a.f58481v
            boolean r12 = p133g1.a.a(r0, r5)
            if (r12 != 0) goto L155
            long r5 = p133g1.a.w
            boolean r12 = p133g1.a.a(r0, r5)
            if (r12 != 0) goto L155
            long r5 = p133g1.a.f58457C
            boolean r12 = p133g1.a.a(r0, r5)
            if (r12 != 0) goto L155
            long r5 = p133g1.a.f58458D
            boolean r12 = p133g1.a.a(r0, r5)
            if (r12 == 0) goto L15e
        L155:
            oi.a<kotlin.Unit> r11 = r11.f78311g
            if (r11 == 0) goto L67
            r11.invoke()
            goto L67
        L15e:
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r3)
            return r11
    }
}
