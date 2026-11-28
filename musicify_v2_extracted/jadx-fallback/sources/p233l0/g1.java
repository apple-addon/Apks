package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g1 implements R0.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ K.P f63230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p233l0.W0 f63231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p033b9.C3087a f63232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Vb.B f63233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Fj.n f63234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ D0.b f63235f;

    public g1(K.P r1, p233l0.W0 r2, p033b9.C3087a r3, Vb.B r4, Fj.n r5, D0.b r6) {
            r0 = this;
            r0.<init>()
            r0.f63230a = r1
            r0.f63231b = r2
            r0.f63232c = r3
            r0.f63233d = r4
            r0.f63234e = r5
            r0.f63235f = r6
            return
    }

    @Override // R0.k
    public final void A0(R0.d r7) {
            r6 = this;
            Vb.B r6 = r6.f63233d
            android.view.DragEvent r7 = r7.f16291a
            float r0 = r7.getX()
            float r7 = r7.getY()
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r0
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            long r2 = (long) r7
            r7 = 32
            long r0 = r0 << r7
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            long r0 = r0 | r2
            java.lang.Object r6 = r6.f23712b
            l0.b1 r6 = (p233l0.b1) r6
            l0.l1 r7 = r6.f63154T
            m1.A r7 = r7.b()
            if (r7 == 0) goto L36
            boolean r2 = r7.b()
            if (r2 == 0) goto L36
            long r0 = r7.i(r0)
        L36:
            l0.l1 r7 = r6.f63154T
            r2 = 1
            int r7 = r7.d(r0, r2)
            if (r7 < 0) goto L48
            l0.m1 r2 = r6.f63153Q
            long r3 = Nj.C1727u0.d(r7, r7)
            r2.j(r3)
        L48:
            m0.q r6 = r6.f63155U
            b0.F0 r7 = p024b0.F0.Cursor
            r6.z(r7, r0)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return
    }

    @Override // R0.k
    public final void B0(R0.d r1) {
            r0 = this;
            D0.b r0 = r0.f63235f
            r0.invoke(r1)
            return
    }

    @Override // R0.k
    public final boolean Q(R0.d r7) {
            r6 = this;
            K.P r0 = r6.f63230a
            r0.invoke(r7)
            android.view.DragEvent r7 = r7.f16291a
            android.content.ClipData r0 = r7.getClipData()
            p1.j0 r1 = new p1.j0
            r1.<init>(r0)
            r7.getClipDescription()
            l0.W0 r6 = r6.f63231b
            java.lang.Object r6 = r6.f63123b
            l0.b1 r6 = (p233l0.b1) r6
            r6.v2()
            m0.q r7 = r6.f63155U
            r7.d()
            android.content.ClipData r7 = r1.f67942a
            int r7 = r7.getItemCount()
            r0 = 0
            r2 = r0
            r3 = r2
        L2a:
            r4 = 1
            android.content.ClipData r5 = r1.f67942a
            if (r2 >= r7) goto L42
            if (r3 != 0) goto L3e
            android.content.ClipData$Item r3 = r5.getItemAt(r2)
            java.lang.CharSequence r3 = r3.getText()
            if (r3 == 0) goto L3c
            goto L3e
        L3c:
            r3 = r0
            goto L3f
        L3e:
            r3 = r4
        L3f:
            int r2 = r2 + 1
            goto L2a
        L42:
            if (r3 == 0) goto L72
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            int r1 = r5.getItemCount()
            r2 = r0
        L4e:
            if (r0 >= r1) goto L68
            android.content.ClipData$Item r3 = r5.getItemAt(r0)
            java.lang.CharSequence r3 = r3.getText()
            if (r3 == 0) goto L65
            if (r2 == 0) goto L61
            java.lang.String r2 = "\n"
            r7.append(r2)
        L61:
            r7.append(r3)
            r2 = r4
        L65:
            int r0 = r0 + 1
            goto L4e
        L68:
            java.lang.String r7 = r7.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.l.f(r7, r0)
            goto L73
        L72:
            r7 = 0
        L73:
            M.a r0 = M.c.a(r6)
            r1 = 0
            if (r0 != 0) goto L86
            if (r7 == 0) goto L84
            l0.m1 r6 = r6.f63153Q
            r0 = 14
            r2 = 0
            p233l0.m1.h(r6, r7, r1, r2, r0)
        L84:
            r6 = 1
            return r6
        L86:
            r0.a()
            throw r1
    }

    @Override // R0.k
    public final void i1(R0.d r1) {
            r0 = this;
            return
    }

    @Override // R0.k
    public final void t1(R0.d r1) {
            r0 = this;
            Fj.n r0 = r0.f63234e
            r0.invoke(r1)
            return
    }

    @Override // R0.k
    public final void z1(R0.d r1) {
            r0 = this;
            b9.a r0 = r0.f63232c
            r0.invoke(r1)
            return
    }
}
