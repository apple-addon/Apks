package p338q8;

/* JADX INFO: renamed from: q8.t8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6128t8 extends p338q8.AbstractC6111s8 {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73556q0 = null;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final android.util.SparseIntArray f73557r0 = null;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long f73558p0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 15
            r0.<init>(r1)
            p338q8.C6128t8.f73556q0 = r0
            java.lang.String r1 = "content_layout_library_section"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 8
            int[] r2 = new int[]{r2}
            r3 = 2131558885(0x7f0d01e5, float:1.8743098E38)
            int[] r3 = new int[]{r3}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            java.lang.String r1 = "library_details_search_bar"
            java.lang.String[] r1 = new java.lang.String[]{r1, r1}
            r2 = 6
            r3 = 7
            int[] r2 = new int[]{r2, r3}
            r3 = 2131559414(0x7f0d03f6, float:1.8744171E38)
            int[] r3 = new int[]{r3, r3}
            r4 = 3
            r0.a(r4, r1, r2, r3)
            java.lang.String r1 = "bubble_tip_standard"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 9
            int[] r2 = new int[]{r2}
            r3 = 2131558738(0x7f0d0152, float:1.87428E38)
            int[] r3 = new int[]{r3}
            r4 = 5
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C6128t8.f73557r0 = r0
            r1 = 2131362804(0x7f0a03f4, float:1.8345399E38)
            r2 = 10
            r0.put(r1, r2)
            r1 = 2131362134(0x7f0a0156, float:1.834404E38)
            r2 = 11
            r0.put(r1, r2)
            r1 = 2131362001(0x7f0a00d1, float:1.834377E38)
            r2 = 12
            r0.put(r1, r2)
            r1 = 2131363526(0x7f0a06c6, float:1.8346863E38)
            r2 = 13
            r0.put(r1, r2)
            r1 = 2131364598(0x7f0a0af6, float:1.8349038E38)
            r2 = 14
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L3f
            if (r4 == r0) goto L2e
            r1 = 2
            if (r4 == r1) goto L1d
            r1 = 3
            if (r4 == r1) goto Lc
            goto L50
        Lc:
            q8.u8 r6 = (p338q8.AbstractC6145u8) r6
            if (r5 != 0) goto L50
            monitor-enter(r3)
            long r4 = r3.f73558p0     // Catch: java.lang.Throwable -> L1a
            r1 = 8
            long r4 = r4 | r1
            r3.f73558p0 = r4     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1a
            return r0
        L1a:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1a
            throw r4
        L1d:
            q8.u8 r6 = (p338q8.AbstractC6145u8) r6
            if (r5 != 0) goto L50
            monitor-enter(r3)
            long r4 = r3.f73558p0     // Catch: java.lang.Throwable -> L2b
            r1 = 4
            long r4 = r4 | r1
            r3.f73558p0 = r4     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2b
            return r0
        L2b:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2b
            throw r4
        L2e:
            q8.T0 r6 = (p338q8.T0) r6
            if (r5 != 0) goto L50
            monitor-enter(r3)
            long r4 = r3.f73558p0     // Catch: java.lang.Throwable -> L3c
            r1 = 2
            long r4 = r4 | r1
            r3.f73558p0 = r4     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3c
            return r0
        L3c:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L3c
            throw r4
        L3f:
            q8.A2 r6 = (p338q8.A2) r6
            if (r5 != 0) goto L50
            monitor-enter(r3)
            long r4 = r3.f73558p0     // Catch: java.lang.Throwable -> L4d
            r1 = 1
            long r4 = r4 | r1
            r3.f73558p0 = r4     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4d
            return r0
        L4d:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L4d
            throw r4
        L50:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 27
            r1 = 1
            if (r0 != r3) goto Lf
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.q0(r3)
            return r1
        Lf:
            r0 = 292(0x124, float:4.09E-43)
            if (r0 != r3) goto L1d
            java.lang.Float r4 = (java.lang.Float) r4
            float r3 = r4.floatValue()
            r2.s0(r3)
            return r1
        L1d:
            r0 = 310(0x136, float:4.34E-43)
            if (r0 != r3) goto L2b
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r3 = r4.booleanValue()
            r2.t0(r3)
            return r1
        L2b:
            r0 = 83
            if (r0 != r3) goto L39
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.r0(r3)
            return r1
        L39:
            r0 = 23
            if (r0 != r3) goto L43
            java.lang.String r4 = (java.lang.String) r4
            r2.p0(r4)
            return r1
        L43:
            r0 = 22
            if (r0 != r3) goto L51
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r3 = r4.intValue()
            r2.o0(r3)
            return r1
        L51:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r23 = this;
            r1 = r23
            monitor-enter(r23)
            long r2 = r1.f73558p0     // Catch: java.lang.Throwable -> L13d
            r4 = 0
            r1.f73558p0 = r4     // Catch: java.lang.Throwable -> L13d
            monitor-exit(r23)     // Catch: java.lang.Throwable -> L13d
            int r0 = r1.f73450k0
            float r6 = r1.f73454o0
            boolean r7 = r1.f73453n0
            int r8 = r1.f73452m0
            java.lang.String r11 = r1.f73449j0
            int r9 = r1.f73451l0
            r12 = 1040(0x410, double:5.14E-321)
            long r12 = r12 & r2
            int r10 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r12 = 1056(0x420, double:5.217E-321)
            long r12 = r12 & r2
            int r20 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r12 = 1088(0x440, double:5.375E-321)
            long r12 = r12 & r2
            int r21 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r12 = 1152(0x480, double:5.69E-321)
            long r12 = r12 & r2
            int r22 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r12 = 1792(0x700, double:8.854E-321)
            long r12 = r12 & r2
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r10 == 0) goto L3b
            com.apple.android.music.common.CustomImageView r10 = r1.f73438Y
            android.graphics.drawable.ColorDrawable r13 = new android.graphics.drawable.ColorDrawable
            r13.<init>(r0)
            r10.setBackground(r13)
        L3b:
            if (r12 == 0) goto L57
            androidx.databinding.f r0 = r1.f30570k
            q8.w0 r0 = (p338q8.InterfaceC6171w0) r0
            com.apple.android.music.common.CustomImageView r10 = r1.f73438Y
            j7.a r13 = p199j7.a.SPECIFIC_RECTANGLE
            com.apple.android.music.i0 r14 = com.apple.android.music.EnumC3607i0.CIRCLE
            java.lang.Integer r16 = java.lang.Integer.valueOf(r9)
            r15 = 0
            r17 = 0
            r12 = 0
            r18 = 0
            r19 = 0
            r9 = r0
            p338q8.G0.m(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
        L57:
            if (r21 == 0) goto L5e
            q8.A2 r0 = r1.f73443d0
            r0.o0(r7)
        L5e:
            r9 = 1024(0x400, double:5.06E-321)
            long r2 = r2 & r9
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L108
            q8.T0 r0 = r1.f73446g0
            android.view.View r2 = r1.f30564d
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r2 = r2.getDimension(r3)
            r0.o0(r2)
            q8.T0 r0 = r1.f73446g0
            r2 = 1
            r0.t0(r2)
            q8.T0 r0 = r1.f73446g0
            android.view.View r2 = r1.f30564d
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131166696(0x7f0705e8, float:1.7947645E38)
            float r2 = r2.getDimension(r3)
            r0.v0(r2)
            q8.T0 r0 = r1.f73446g0
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.u0(r2)
            q8.T0 r0 = r1.f73446g0
            r2 = 0
            r0.A0(r2)
            q8.T0 r0 = r1.f73446g0
            android.view.View r2 = r1.f30564d
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131166713(0x7f0705f9, float:1.794768E38)
            float r2 = r2.getDimension(r3)
            r0.s0(r2)
            q8.T0 r0 = r1.f73446g0
            android.view.View r2 = r1.f30564d
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2131166712(0x7f0705f8, float:1.7947677E38)
            float r2 = r2.getDimension(r3)
            r0.p0(r2)
            q8.T0 r0 = r1.f73446g0
            android.view.View r2 = r1.f30564d
            android.content.Context r2 = r2.getContext()
            r3 = 2131231973(0x7f0804e5, float:1.8080042E38)
            android.graphics.drawable.Drawable r2 = Bj.a.f(r2, r3)
            r0.q0(r2)
            q8.T0 r0 = r1.f73446g0
            android.view.View r2 = r1.f30564d
            r3 = 2131100658(0x7f0603f2, float:1.7813704E38)
            int r2 = androidx.databinding.ViewDataBinding.p(r2, r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.r0(r2)
            q8.T0 r0 = r1.f73446g0
            android.view.View r2 = r1.f30564d
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2132020024(0x7f140b38, float:1.96784E38)
            java.lang.String r2 = r2.getString(r3)
            r0.setTitle(r2)
            q8.T0 r0 = r1.f73446g0
            android.view.View r2 = r1.f30564d
            android.content.res.Resources r2 = r2.getResources()
            r3 = 2132020023(0x7f140b37, float:1.9678397E38)
            java.lang.String r2 = r2.getString(r3)
            r0.w0(r2)
        L108:
            if (r20 == 0) goto L114
            com.google.android.material.appbar.CollapsingToolbarLayout r0 = r1.f73447h0
            java.text.DateFormat r2 = p338q8.G0.f69971a
            if (r0 == 0) goto L114
            int r2 = (int) r6
            r0.setMinimumHeight(r2)
        L114:
            if (r22 == 0) goto L128
            androidx.databinding.f r0 = r1.f30570k
            r0.p()
            com.google.android.material.appbar.CollapsingToolbarLayout r0 = r1.f73447h0
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            com.google.android.material.appbar.AppBarLayout$e r2 = (com.google.android.material.appbar.AppBarLayout.e) r2
            r2.f54257a = r8
            r0.setLayoutParams(r2)
        L128:
            q8.u8 r0 = r1.f73439Z
            r0.m()
            q8.u8 r0 = r1.f73445f0
            r0.m()
            q8.A2 r0 = r1.f73443d0
            r0.m()
            q8.T0 r0 = r1.f73446g0
            r0.m()
            return
        L13d:
            r0 = move-exception
            monitor-exit(r23)     // Catch: java.lang.Throwable -> L13d
            throw r0
    }

    @Override // p338q8.AbstractC6111s8
    public final void o0(int r5) {
            r4 = this;
            r4.f73451l0 = r5
            monitor-enter(r4)
            long r0 = r4.f73558p0     // Catch: java.lang.Throwable -> L14
            r2 = 512(0x200, double:2.53E-321)
            long r0 = r0 | r2
            r4.f73558p0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 22
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6111s8
    public final void p0(java.lang.String r5) {
            r4 = this;
            r4.f73449j0 = r5
            monitor-enter(r4)
            long r0 = r4.f73558p0     // Catch: java.lang.Throwable -> L14
            r2 = 256(0x100, double:1.265E-321)
            long r0 = r0 | r2
            r4.f73558p0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 23
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6111s8
    public final void q0(int r5) {
            r4 = this;
            r4.f73450k0 = r5
            monitor-enter(r4)
            long r0 = r4.f73558p0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f73558p0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 27
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6111s8
    public final void r0(int r5) {
            r4 = this;
            r4.f73452m0 = r5
            monitor-enter(r4)
            long r0 = r4.f73558p0     // Catch: java.lang.Throwable -> L14
            r2 = 128(0x80, double:6.3E-322)
            long r0 = r0 | r2
            r4.f73558p0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 83
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6111s8
    public final void s0(float r5) {
            r4 = this;
            r4.f73454o0 = r5
            monitor-enter(r4)
            long r0 = r4.f73558p0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f73558p0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 292(0x124, float:4.09E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6111s8
    public final void t0(boolean r5) {
            r4 = this;
            r4.f73453n0 = r5
            monitor-enter(r4)
            long r0 = r4.f73558p0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f73558p0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 310(0x136, float:4.34E-43)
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
            long r0 = r4.f73558p0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L35
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.u8 r0 = r4.f73439Z
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.u8 r0 = r4.f73445f0
            boolean r0 = r0.v()
            if (r0 == 0) goto L21
            return r1
        L21:
            q8.A2 r0 = r4.f73443d0
            boolean r0 = r0.v()
            if (r0 == 0) goto L2a
            return r1
        L2a:
            q8.T0 r4 = r4.f73446g0
            boolean r4 = r4.v()
            if (r4 == 0) goto L33
            return r1
        L33:
            r4 = 0
            return r4
        L35:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 1024(0x400, double:5.06E-321)
            r2.f73558p0 = r0     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1e
            q8.u8 r0 = r2.f73439Z
            r0.x()
            q8.u8 r0 = r2.f73445f0
            r0.x()
            q8.A2 r0 = r2.f73443d0
            r0.x()
            q8.T0 r0 = r2.f73446g0
            r0.x()
            r2.b0()
            return
        L1e:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1e
            throw r0
    }
}
