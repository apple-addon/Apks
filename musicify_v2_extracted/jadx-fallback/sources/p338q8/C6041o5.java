package p338q8;

/* JADX INFO: renamed from: q8.o5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6041o5 extends p338q8.AbstractC6007m5 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73110d0 = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final p338q8.Vf f73111a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final android.widget.FrameLayout f73112b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f73113c0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 4
            r0.<init>(r1)
            p338q8.C6041o5.f73110d0 = r0
            java.lang.String r1 = "view_loader_include"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 3
            int[] r2 = new int[]{r2}
            r3 = 2131560360(0x7f0d07a8, float:1.874609E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    public C6041o5(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C6041o5.f73110d0
            r1 = 4
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r0, r2)
            r1 = 0
            r1 = r0[r1]
            android.view.View r1 = (android.view.View) r1
            r3 = 1
            r3 = r0[r3]
            androidx.recyclerview.widget.RecyclerView r3 = (androidx.recyclerview.widget.RecyclerView) r3
            r5.<init>(r6, r7, r1, r3)
            r3 = -1
            r5.f73113c0 = r3
            android.view.View r6 = r5.f72944X
            r6.setTag(r2)
            r6 = 3
            r6 = r0[r6]
            q8.Vf r6 = (p338q8.Vf) r6
            r5.f73111a0 = r6
            if (r6 == 0) goto L29
            r6.l = r5
        L29:
            r6 = 2
            r6 = r0[r6]
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r5.f73112b0 = r6
            r6.setTag(r2)
            androidx.recyclerview.widget.RecyclerView r6 = r5.f72945Y
            r6.setTag(r2)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r2, java.lang.Object r3) {
            r1 = this;
            r0 = 181(0xb5, float:2.54E-43)
            if (r0 != r2) goto Lb
            java.lang.Float r3 = (java.lang.Float) r3
            r1.o0(r3)
            r1 = 1
            return r1
        Lb:
            r1 = 0
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r12 = this;
            monitor-enter(r12)
            long r0 = r12.f73113c0     // Catch: java.lang.Throwable -> La0
            r2 = 0
            r12.f73113c0 = r2     // Catch: java.lang.Throwable -> La0
            monitor-exit(r12)     // Catch: java.lang.Throwable -> La0
            java.lang.Float r4 = r12.f72946Z
            r5 = 3
            long r7 = r0 & r5
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            r8 = 0
            r9 = 0
            if (r7 == 0) goto L28
            if (r4 != 0) goto L17
            r8 = 1
        L17:
            if (r7 == 0) goto L22
            if (r8 == 0) goto L1f
            r10 = 680(0x2a8, double:3.36E-321)
        L1d:
            long r0 = r0 | r10
            goto L22
        L1f:
            r10 = 340(0x154, double:1.68E-321)
            goto L1d
        L22:
            if (r8 == 0) goto L25
            goto L28
        L25:
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L29
        L28:
            r7 = r9
        L29:
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L78
            if (r8 == 0) goto L31
            goto L35
        L31:
            float r9 = r4.floatValue()
        L35:
            r1 = 2131165588(0x7f070194, float:1.7945397E38)
            if (r8 == 0) goto L53
            androidx.recyclerview.widget.RecyclerView r2 = r12.f72945Y
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131166586(0x7f07057a, float:1.7947422E38)
            float r2 = r2.getDimension(r3)
            androidx.recyclerview.widget.RecyclerView r3 = r12.f72945Y
            android.content.res.Resources r3 = r3.getResources()
            float r3 = r3.getDimension(r1)
            float r2 = r2 - r3
            goto L57
        L53:
            float r2 = r4.floatValue()
        L57:
            if (r8 == 0) goto L73
            androidx.recyclerview.widget.RecyclerView r3 = r12.f72945Y
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131166587(0x7f07057b, float:1.7947424E38)
            float r3 = r3.getDimension(r4)
            androidx.recyclerview.widget.RecyclerView r4 = r12.f72945Y
            android.content.res.Resources r4 = r4.getResources()
            float r1 = r4.getDimension(r1)
            float r3 = r3 - r1
            r1 = r3
            goto L7a
        L73:
            float r1 = r4.floatValue()
            goto L7a
        L78:
            r1 = r9
            r2 = r1
        L7a:
            if (r0 == 0) goto L9a
            android.widget.FrameLayout r0 = r12.f73112b0
            p338q8.I8.z(r0, r9)
            android.widget.FrameLayout r0 = r12.f73112b0
            p338q8.I8.y(r0, r9)
            android.widget.FrameLayout r0 = r12.f73112b0
            p338q8.G0.p(r0, r7)
            androidx.recyclerview.widget.RecyclerView r0 = r12.f72945Y
            p338q8.G0.z(r0, r1)
            androidx.recyclerview.widget.RecyclerView r0 = r12.f72945Y
            p338q8.G0.y(r0, r2)
            androidx.recyclerview.widget.RecyclerView r0 = r12.f72945Y
            p338q8.G0.p(r0, r7)
        L9a:
            q8.Vf r12 = r12.f73111a0
            r12.m()
            return
        La0:
            r0 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Throwable -> La0
            throw r0
    }

    @Override // p338q8.AbstractC6007m5
    public final void o0(java.lang.Float r5) {
            r4 = this;
            r4.f72946Z = r5
            monitor-enter(r4)
            long r0 = r4.f73113c0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f73113c0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 181(0xb5, float:2.54E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73113c0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L1a
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.Vf r4 = r4.f73111a0
            boolean r4 = r4.v()
            if (r4 == 0) goto L18
            return r1
        L18:
            r4 = 0
            return r4
        L1a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 2
            r2.f73113c0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.Vf r0 = r2.f73111a0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
