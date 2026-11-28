package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Ba extends p338q8.Aa {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f69622d0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public long f69623c0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 3
            r0.<init>(r1)
            p338q8.Ba.f69622d0 = r0
            java.lang.String r1 = "stacked_reactions"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 2
            int[] r2 = new int[]{r2}
            r3 = 2131560285(0x7f0d075d, float:1.8745938E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            q8.ie r5 = (p338q8.AbstractC5949ie) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f69623c0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f69623c0 = r3     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            r2 = 1
            return r2
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 355(0x163, float:4.97E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            java.lang.String r4 = (java.lang.String) r4
            r2.o0(r4)
            return r1
        Lb:
            r0 = 356(0x164, float:4.99E-43)
            if (r0 != r3) goto L19
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.p0(r3)
            return r1
        L19:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r13 = this;
            monitor-enter(r13)
            long r0 = r13.f69623c0     // Catch: java.lang.Throwable -> L76
            r2 = 0
            r13.f69623c0 = r2     // Catch: java.lang.Throwable -> L76
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L76
            java.lang.String r4 = r13.f69562a0
            int r5 = r13.f69563b0
            r6 = 10
            long r8 = r0 & r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 0
            if (r8 == 0) goto L2a
            if (r4 != 0) goto L19
            r10 = 1
            goto L1a
        L19:
            r10 = r9
        L1a:
            if (r8 == 0) goto L25
            if (r10 == 0) goto L22
            r11 = 32
        L20:
            long r0 = r0 | r11
            goto L25
        L22:
            r11 = 16
            goto L20
        L25:
            if (r10 == 0) goto L28
            goto L2a
        L28:
            r9 = 8
        L2a:
            r10 = 12
            long r10 = r10 & r0
            int r8 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            long r6 = r6 & r0
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 == 0) goto L3e
            android.widget.ImageView r6 = r13.f69559X
            r6.setVisibility(r9)
            q8.ie r6 = r13.f69561Z
            r6.q0(r4)
        L3e:
            if (r8 == 0) goto L45
            q8.ie r4 = r13.f69561Z
            r4.r0(r5)
        L45:
            r4 = 8
            long r0 = r0 & r4
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L70
            q8.ie r0 = r13.f69561Z
            android.view.View r1 = r13.f30564d
            android.content.Context r1 = r1.getContext()
            r2 = 2131232299(0x7f08062b, float:1.8080703E38)
            android.graphics.drawable.Drawable r1 = Bj.a.f(r1, r2)
            r0.o0(r1)
            q8.ie r0 = r13.f69561Z
            android.view.View r1 = r13.f30564d
            android.content.Context r1 = r1.getContext()
            r2 = 2131232300(0x7f08062c, float:1.8080705E38)
            android.graphics.drawable.Drawable r1 = Bj.a.f(r1, r2)
            r0.p0(r1)
        L70:
            q8.ie r13 = r13.f69561Z
            r13.m()
            return
        L76:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L76
            throw r0
    }

    @Override // p338q8.Aa
    public final void o0(java.lang.String r5) {
            r4 = this;
            r4.f69562a0 = r5
            monitor-enter(r4)
            long r0 = r4.f69623c0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f69623c0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 355(0x163, float:4.97E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Aa
    public final void p0(int r5) {
            r4 = this;
            r4.f69563b0 = r5
            monitor-enter(r4)
            long r0 = r4.f69623c0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f69623c0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 356(0x164, float:4.99E-43)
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
            long r0 = r4.f69623c0     // Catch: java.lang.Throwable -> Lc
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
            q8.ie r4 = r4.f69561Z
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
            r0 = 8
            r2.f69623c0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.ie r0 = r2.f69561Z
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
