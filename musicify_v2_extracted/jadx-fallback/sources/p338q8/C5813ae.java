package p338q8;

/* JADX INFO: renamed from: q8.ae, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5813ae extends p338q8.AbstractC5935i0 {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f71855c0 = null;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final p338q8.Bd f71856a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public long f71857b0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 2
            r0.<init>(r1)
            p338q8.C5813ae.f71855c0 = r0
            java.lang.String r1 = "small_list_d_upnext_item"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 1
            int[] r2 = new int[]{r2}
            r3 = 2131560262(0x7f0d0746, float:1.8745891E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    public C5813ae(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5813ae.f71855c0
            r1 = 2
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r0, r2)
            r1 = 0
            r1 = r0[r1]
            android.widget.FrameLayout r1 = (android.widget.FrameLayout) r1
            r3 = 2
            r5.<init>(r6, r7, r3)
            r5.f72574X = r1
            r3 = -1
            r5.f71857b0 = r3
            java.lang.Object r6 = r5.f72574X
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r6.setTag(r2)
            r6 = 1
            r6 = r0[r6]
            q8.Bd r6 = (p338q8.Bd) r6
            r5.f71856a0 = r6
            if (r6 == 0) goto L29
            r6.l = r5
        L29:
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L17
            if (r4 == r0) goto L6
            goto L28
        L6:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f71857b0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f71857b0 = r4     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            throw r4
        L17:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L28
            monitor-enter(r3)
            long r4 = r3.f71857b0     // Catch: java.lang.Throwable -> L25
            r1 = 1
            long r4 = r4 | r1
            r3.f71857b0 = r4     // Catch: java.lang.Throwable -> L25
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            return r0
        L25:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            throw r4
        L28:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 0
            r1 = 1
            r2 = 213(0xd5, float:2.98E-43)
            if (r2 != r6) goto L20
            androidx.lifecycle.H r7 = (androidx.lifecycle.H) r7
            r5.m0(r0, r7)
            r5.f72575Y = r7
            monitor-enter(r5)
            long r6 = r5.f71857b0     // Catch: java.lang.Throwable -> L1d
            r3 = 1
            long r6 = r6 | r3
            r5.f71857b0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r2 = 410(0x19a, float:5.75E-43)
            if (r2 != r6) goto L3e
            androidx.lifecycle.H r7 = (androidx.lifecycle.H) r7
            r5.m0(r1, r7)
            r5.f72576Z = r7
            monitor-enter(r5)
            long r6 = r5.f71857b0     // Catch: java.lang.Throwable -> L3b
            r3 = 2
            long r6 = r6 | r3
            r5.f71857b0 = r6     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3b
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L3b:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3b
            throw r6
        L3e:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r13 = this;
            monitor-enter(r13)
            long r0 = r13.f71857b0     // Catch: java.lang.Throwable -> L7f
            r2 = 0
            r13.f71857b0 = r2     // Catch: java.lang.Throwable -> L7f
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L7f
            java.lang.Object r4 = r13.f72575Y
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            java.lang.Object r5 = r13.f72576Z
            androidx.lifecycle.H r5 = (androidx.lifecycle.H) r5
            r6 = 5
            long r8 = r0 & r6
            int r8 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            r9 = 0
            r10 = 0
            if (r8 == 0) goto L49
            if (r4 == 0) goto L23
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            goto L24
        L23:
            r4 = r9
        L24:
            boolean r4 = androidx.databinding.ViewDataBinding.f0(r4)
            if (r8 == 0) goto L33
            if (r4 == 0) goto L30
            r11 = 16
        L2e:
            long r0 = r0 | r11
            goto L33
        L30:
            r11 = 8
            goto L2e
        L33:
            if (r4 == 0) goto L41
            java.lang.Object r4 = r13.f72574X
            android.widget.FrameLayout r4 = (android.widget.FrameLayout) r4
            r8 = 2131099708(0x7f06003c, float:1.7811777E38)
        L3c:
            int r4 = androidx.databinding.ViewDataBinding.p(r4, r8)
            goto L4a
        L41:
            java.lang.Object r4 = r13.f72574X
            android.widget.FrameLayout r4 = (android.widget.FrameLayout) r4
            r8 = 2131100649(0x7f0603e9, float:1.7813685E38)
            goto L3c
        L49:
            r4 = r10
        L4a:
            r11 = 6
            long r11 = r11 & r0
            int r8 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r8 == 0) goto L5e
            if (r5 == 0) goto L5a
            java.lang.Object r5 = r5.getValue()
            r9 = r5
            java.lang.Integer r9 = (java.lang.Integer) r9
        L5a:
            int r10 = androidx.databinding.ViewDataBinding.e0(r9)
        L5e:
            if (r8 == 0) goto L68
            java.lang.Object r5 = r13.f72574X
            android.widget.FrameLayout r5 = (android.widget.FrameLayout) r5
            float r8 = (float) r10
            I2.f.c(r5, r8)
        L68:
            long r0 = r0 & r6
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L79
            java.lang.Object r0 = r13.f72574X
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            android.graphics.drawable.ColorDrawable r1 = new android.graphics.drawable.ColorDrawable
            r1.<init>(r4)
            r0.setBackground(r1)
        L79:
            q8.Bd r13 = r13.f71856a0
            r13.m()
            return
        L7f:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L7f
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71857b0     // Catch: java.lang.Throwable -> Lc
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
            q8.Bd r4 = r4.f71856a0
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
            r0 = 4
            r2.f71857b0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.Bd r0 = r2.f71856a0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
