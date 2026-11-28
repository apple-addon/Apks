package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T extends p338q8.S {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71142q0 = null;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f71143p0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.T.f71142q0 = r0
            r1 = 2131363878(0x7f0a0826, float:1.8347577E38)
            r2 = 3
            r0.put(r1, r2)
            r1 = 2131364604(0x7f0a0afc, float:1.834905E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131362559(0x7f0a02ff, float:1.8344902E38)
            r2 = 5
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L67
            if (r4 == r0) goto L56
            r1 = 2
            if (r4 == r1) goto L45
            r1 = 3
            if (r4 == r1) goto L34
            r1 = 4
            if (r4 == r1) goto L23
            r1 = 5
            if (r4 == r1) goto L12
            goto L78
        L12:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L78
            monitor-enter(r3)
            long r4 = r3.f71143p0     // Catch: java.lang.Throwable -> L20
            r1 = 32
            long r4 = r4 | r1
            r3.f71143p0 = r4     // Catch: java.lang.Throwable -> L20
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L20
            return r0
        L20:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L20
            throw r4
        L23:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L78
            monitor-enter(r3)
            long r4 = r3.f71143p0     // Catch: java.lang.Throwable -> L31
            r1 = 16
            long r4 = r4 | r1
            r3.f71143p0 = r4     // Catch: java.lang.Throwable -> L31
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L31
            return r0
        L31:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L31
            throw r4
        L34:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L78
            monitor-enter(r3)
            long r4 = r3.f71143p0     // Catch: java.lang.Throwable -> L42
            r1 = 8
            long r4 = r4 | r1
            r3.f71143p0 = r4     // Catch: java.lang.Throwable -> L42
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L42
            return r0
        L42:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L42
            throw r4
        L45:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L78
            monitor-enter(r3)
            long r4 = r3.f71143p0     // Catch: java.lang.Throwable -> L53
            r1 = 4
            long r4 = r4 | r1
            r3.f71143p0 = r4     // Catch: java.lang.Throwable -> L53
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L53
            return r0
        L53:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L53
            throw r4
        L56:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L78
            monitor-enter(r3)
            long r4 = r3.f71143p0     // Catch: java.lang.Throwable -> L64
            r1 = 2
            long r4 = r4 | r1
            r3.f71143p0 = r4     // Catch: java.lang.Throwable -> L64
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L64
            return r0
        L64:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L64
            throw r4
        L67:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L78
            monitor-enter(r3)
            long r4 = r3.f71143p0     // Catch: java.lang.Throwable -> L75
            r1 = 1
            long r4 = r4 | r1
            r3.f71143p0 = r4     // Catch: java.lang.Throwable -> L75
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L75
            return r0
        L75:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L75
            throw r4
        L78:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 4
            r1 = 1
            if (r0 != r3) goto La
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.p0(r4)
            return r1
        La:
            r0 = 6
            if (r0 != r3) goto L13
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.r0(r4)
            return r1
        L13:
            r0 = 5
            if (r0 != r3) goto L1c
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.q0(r4)
            return r1
        L1c:
            r0 = 145(0x91, float:2.03E-43)
            if (r0 != r3) goto L25
            oi.l r4 = (p308oi.l) r4
            r2.f71064o0 = r4
            return r1
        L25:
            r0 = 297(0x129, float:4.16E-43)
            if (r0 != r3) goto L2e
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.f71059j0 = r4
            return r1
        L2e:
            r0 = 418(0x1a2, float:5.86E-43)
            if (r0 != r3) goto L38
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.u0(r4)
            return r1
        L38:
            r0 = 3
            if (r0 != r3) goto L41
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.o0(r4)
            return r1
        L41:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r19 = this;
            r1 = r19
            monitor-enter(r19)
            long r2 = r1.f71143p0     // Catch: java.lang.Throwable -> Lae
            r4 = 0
            r1.f71143p0 = r4     // Catch: java.lang.Throwable -> Lae
            monitor-exit(r19)     // Catch: java.lang.Throwable -> Lae
            androidx.lifecycle.H<java.lang.String> r0 = r1.f71062m0
            androidx.lifecycle.H<java.lang.Float> r6 = r1.f71060k0
            androidx.lifecycle.H<java.lang.Integer> r7 = r1.f71061l0
            androidx.lifecycle.H<java.lang.Integer> r8 = r1.f71058i0
            androidx.lifecycle.H<java.lang.Float> r9 = r1.f71063n0
            r10 = 129(0x81, double:6.37E-322)
            long r10 = r10 & r2
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r11 = 0
            if (r10 == 0) goto L25
            if (r0 == 0) goto L25
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            goto L26
        L25:
            r0 = r11
        L26:
            r12 = 130(0x82, double:6.4E-322)
            long r12 = r12 & r2
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r13 = 0
            if (r12 == 0) goto L3d
            if (r6 == 0) goto L37
            java.lang.Object r6 = r6.getValue()
            java.lang.Float r6 = (java.lang.Float) r6
            goto L38
        L37:
            r6 = r11
        L38:
            float r6 = androidx.databinding.ViewDataBinding.c0(r6)
            goto L3e
        L3d:
            r6 = r13
        L3e:
            r14 = 132(0x84, double:6.5E-322)
            long r14 = r14 & r2
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r15 = 0
            if (r14 == 0) goto L55
            if (r7 == 0) goto L4f
            java.lang.Object r7 = r7.getValue()
            java.lang.Integer r7 = (java.lang.Integer) r7
            goto L50
        L4f:
            r7 = r11
        L50:
            int r7 = androidx.databinding.ViewDataBinding.e0(r7)
            goto L56
        L55:
            r7 = r15
        L56:
            r16 = 144(0x90, double:7.1E-322)
            long r16 = r2 & r16
            int r16 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r16 == 0) goto L6d
            if (r8 == 0) goto L67
            java.lang.Object r8 = r8.getValue()
            java.lang.Integer r8 = (java.lang.Integer) r8
            goto L68
        L67:
            r8 = r11
        L68:
            int r8 = androidx.databinding.ViewDataBinding.e0(r8)
            goto L6e
        L6d:
            r8 = r15
        L6e:
            r17 = 160(0xa0, double:7.9E-322)
            long r2 = r2 & r17
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L83
            if (r9 == 0) goto L7f
            java.lang.Object r3 = r9.getValue()
            r11 = r3
            java.lang.Float r11 = (java.lang.Float) r11
        L7f:
            float r13 = androidx.databinding.ViewDataBinding.c0(r11)
        L83:
            if (r2 == 0) goto L8a
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71054e0
            r2.setTextSize(r15, r13)
        L8a:
            if (r12 == 0) goto L97
            int r2 = androidx.databinding.ViewDataBinding.f30553L
            r3 = 11
            if (r2 < r3) goto L97
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71054e0
            r2.setTranslationY(r6)
        L97:
            if (r10 == 0) goto L9e
            com.apple.android.music.common.views.CustomTextView r2 = r1.f71054e0
            I2.e.a(r2, r0)
        L9e:
            if (r14 == 0) goto La5
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71054e0
            r0.setTextColor(r7)
        La5:
            if (r16 == 0) goto Lad
            androidx.appcompat.widget.Toolbar r0 = r1.f71055f0
            float r1 = (float) r8
            I2.f.f(r0, r1)
        Lad:
            return
        Lae:
            r0 = move-exception
            monitor-exit(r19)     // Catch: java.lang.Throwable -> Lae
            throw r0
    }

    @Override // p338q8.S
    public final void o0(androidx.lifecycle.H<java.lang.Float> r5) {
            r4 = this;
            r0 = 5
            r4.m0(r0, r5)
            r4.f71063n0 = r5
            monitor-enter(r4)
            long r0 = r4.f71143p0     // Catch: java.lang.Throwable -> L17
            r2 = 32
            long r0 = r0 | r2
            r4.f71143p0 = r0     // Catch: java.lang.Throwable -> L17
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L17
            r5 = 3
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L17:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L17
            throw r5
    }

    @Override // p338q8.S
    public final void p0(androidx.lifecycle.H<java.lang.String> r5) {
            r4 = this;
            r0 = 0
            r4.m0(r0, r5)
            r4.f71062m0 = r5
            monitor-enter(r4)
            long r0 = r4.f71143p0     // Catch: java.lang.Throwable -> L17
            r2 = 1
            long r0 = r0 | r2
            r4.f71143p0 = r0     // Catch: java.lang.Throwable -> L17
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L17
            r5 = 4
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L17:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L17
            throw r5
    }

    @Override // p338q8.S
    public final void q0(androidx.lifecycle.H<java.lang.Integer> r5) {
            r4 = this;
            r0 = 2
            r4.m0(r0, r5)
            r4.f71061l0 = r5
            monitor-enter(r4)
            long r0 = r4.f71143p0     // Catch: java.lang.Throwable -> L17
            r2 = 4
            long r0 = r0 | r2
            r4.f71143p0 = r0     // Catch: java.lang.Throwable -> L17
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L17
            r5 = 5
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L17:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L17
            throw r5
    }

    @Override // p338q8.S
    public final void r0(androidx.lifecycle.H<java.lang.Float> r5) {
            r4 = this;
            r0 = 1
            r4.m0(r0, r5)
            r4.f71060k0 = r5
            monitor-enter(r4)
            long r0 = r4.f71143p0     // Catch: java.lang.Throwable -> L17
            r2 = 2
            long r0 = r0 | r2
            r4.f71143p0 = r0     // Catch: java.lang.Throwable -> L17
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L17
            r5 = 6
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L17:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L17
            throw r5
    }

    @Override // p338q8.S
    public final void s0(p308oi.l<android.view.View, kotlin.Unit> r1) {
            r0 = this;
            r0.f71064o0 = r1
            return
    }

    @Override // p338q8.S
    public final void t0(androidx.lifecycle.H<java.lang.Integer> r1) {
            r0 = this;
            r0.f71059j0 = r1
            return
    }

    @Override // p338q8.S
    public final void u0(androidx.lifecycle.H<java.lang.Integer> r5) {
            r4 = this;
            r0 = 4
            r4.m0(r0, r5)
            r4.f71058i0 = r5
            monitor-enter(r4)
            long r0 = r4.f71143p0     // Catch: java.lang.Throwable -> L18
            r2 = 16
            long r0 = r0 | r2
            r4.f71143p0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 418(0x1a2, float:5.86E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71143p0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Le
            r0 = 1
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r0
        Lc:
            r0 = move-exception
            goto L11
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            r4 = 0
            return r4
        L11:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 128(0x80, double:6.3E-322)
            r2.f71143p0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
