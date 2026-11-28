package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Cd extends p338q8.Bd implements U8.d.a {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final android.util.SparseIntArray f69728l0 = null;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final U8.d f69729j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f69730k0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Cd.f69728l0 = r0
            r1 = 2131362128(0x7f0a0150, float:1.8344028E38)
            r2 = 5
            r0.put(r1, r2)
            return
    }

    public Cd(androidx.databinding.f r12, android.view.View r13) {
            r11 = this;
            android.util.SparseIntArray r0 = p338q8.Cd.f69728l0
            r1 = 6
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r12, r13, r1, r2, r0)
            r1 = 5
            r1 = r0[r1]
            androidx.constraintlayout.widget.Barrier r1 = (androidx.constraintlayout.widget.Barrier) r1
            r1 = 1
            r1 = r0[r1]
            r6 = r1
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            r1 = 4
            r1 = r0[r1]
            r7 = r1
            android.widget.ImageView r7 = (android.widget.ImageView) r7
            r1 = 3
            r1 = r0[r1]
            r8 = r1
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r1 = 2
            r1 = r0[r1]
            r9 = r1
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r1 = 0
            r0 = r0[r1]
            r10 = r0
            androidx.constraintlayout.widget.ConstraintLayout r10 = (androidx.constraintlayout.widget.ConstraintLayout) r10
            r3 = r11
            r4 = r12
            r5 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r11 = -1
            r3.f69730k0 = r11
            com.apple.android.music.common.CustomImageView r11 = r3.f69663X
            r11.setTag(r2)
            android.widget.ImageView r11 = r3.f69664Y
            r11.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r11 = r3.f69665Z
            r11.setTag(r2)
            com.apple.android.music.common.views.CustomTextView r11 = r3.f69666a0
            r11.setTag(r2)
            androidx.constraintlayout.widget.ConstraintLayout r11 = r3.f69667b0
            r11.setTag(r2)
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r11, r3)
            U8.d r11 = new U8.d
            r11.<init>(r3)
            r3.f69729j0 = r11
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // U8.d.a
    public final boolean h(android.view.View r2, android.view.MotionEvent r3) {
            r1 = this;
            com.apple.android.music.player.e1 r1 = r1.f69669d0
            if (r1 == 0) goto L22
            androidx.recyclerview.widget.p r0 = r1.f46402W
            if (r0 != 0) goto L9
            goto L22
        L9:
            int r3 = r3.getActionMasked()
            if (r3 != 0) goto L22
            androidx.recyclerview.widget.p r3 = r1.f46402W
            androidx.recyclerview.widget.RecyclerView r1 = r1.f46400U
            android.view.View r2 = r1.F(r2)
            if (r2 != 0) goto L1b
            r1 = 0
            goto L1f
        L1b:
            androidx.recyclerview.widget.RecyclerView$D r1 = r1.N(r2)
        L1f:
            r3.t(r1)
        L22:
            r1 = 0
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 121(0x79, float:1.7E-43)
            r1 = 1
            if (r0 != r5) goto Lf
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.setEditable(r5)
            return r1
        Lf:
            r0 = 223(0xdf, float:3.12E-43)
            if (r0 != r5) goto L1d
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.p0(r5)
            return r1
        L1d:
            r0 = 350(0x15e, float:4.9E-43)
            if (r0 != r5) goto L27
            z3.w r6 = (p509z3.C7059w) r6
            r4.q0(r6)
            return r1
        L27:
            r0 = 43
            if (r0 != r5) goto L2e
            java.lang.String r6 = (java.lang.String) r6
            return r1
        L2e:
            r0 = 342(0x156, float:4.79E-43)
            if (r0 != r5) goto L35
            java.lang.String r6 = (java.lang.String) r6
            return r1
        L35:
            r0 = 213(0xd5, float:2.98E-43)
            if (r0 != r5) goto L54
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f69673h0 = r5
            monitor-enter(r4)
            long r5 = r4.f69730k0     // Catch: java.lang.Throwable -> L51
            r2 = 32
            long r5 = r5 | r2
            r4.f69730k0 = r5     // Catch: java.lang.Throwable -> L51
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L51
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L51:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L51
            throw r5
        L54:
            r0 = 26
            if (r0 != r5) goto L5e
            java.lang.String r6 = (java.lang.String) r6
            r4.setArtworkBGColor(r6)
            return r1
        L5e:
            r0 = 95
            if (r0 != r5) goto L68
            com.apple.android.music.player.e1 r6 = (com.apple.android.music.player.e1) r6
            r4.o0(r6)
            return r1
        L68:
            r0 = 29
            if (r0 != r5) goto L72
            java.lang.String r6 = (java.lang.String) r6
            r4.setArtworkUrl(r6)
            return r1
        L72:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r29 = this;
            r1 = r29
            monitor-enter(r29)
            long r2 = r1.f69730k0     // Catch: java.lang.Throwable -> L14e
            r4 = 0
            r1.f69730k0 = r4     // Catch: java.lang.Throwable -> L14e
            monitor-exit(r29)     // Catch: java.lang.Throwable -> L14e
            boolean r0 = r1.f69670e0
            boolean r6 = r1.f69674i0
            z3.w r7 = r1.f69668c0
            boolean r8 = r1.f69673h0
            java.lang.String r9 = r1.f69672g0
            java.lang.String r12 = r1.f69671f0
            r21 = 513(0x201, double:2.535E-321)
            long r10 = r2 & r21
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r13 = 0
            if (r10 == 0) goto L2f
            if (r10 == 0) goto L2a
            if (r0 == 0) goto L27
            r14 = 2048(0x800, double:1.012E-320)
        L25:
            long r2 = r2 | r14
            goto L2a
        L27:
            r14 = 1024(0x400, double:5.06E-321)
            goto L25
        L2a:
            if (r0 == 0) goto L2d
            goto L2f
        L2d:
            r0 = 4
            goto L30
        L2f:
            r0 = r13
        L30:
            r23 = 518(0x206, double:2.56E-321)
            long r14 = r2 & r23
            int r10 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r14 = 516(0x204, double:2.55E-321)
            r16 = 0
            r17 = 0
            if (r10 == 0) goto La0
            if (r7 == 0) goto L43
            z3.y r10 = r7.f86992d
            goto L45
        L43:
            r10 = r16
        L45:
            r25 = r4
            if (r10 == 0) goto L4c
            java.lang.CharSequence r4 = r10.f87169a
            goto L4e
        L4c:
            r4 = r16
        L4e:
            long r18 = r2 & r14
            int r5 = (r18 > r25 ? 1 : (r18 == r25 ? 0 : -1))
            r18 = r14
            if (r5 == 0) goto L68
            android.widget.ImageView r14 = r1.f69664Y
            android.content.res.Resources r14 = r14.getResources()
            r15 = 2132017722(0x7f14023a, float:1.967373E38)
            java.lang.Object[] r11 = new java.lang.Object[]{r4}
            java.lang.String r11 = r14.getString(r15, r11)
            goto L6a
        L68:
            r11 = r16
        L6a:
            if (r5 == 0) goto L72
            if (r10 == 0) goto L72
            java.lang.CharSequence r10 = r10.f87170b
            r16 = r10
        L72:
            if (r5 == 0) goto L9b
            int r5 = p338q8.I8.f70159b
            if (r7 == 0) goto L85
            z3.y r5 = r7.f86992d
            android.os.Bundle r5 = r5.f87167J
            if (r5 == 0) goto L85
            java.lang.String r7 = "com.apple.android.music.playback.metadata.MEDIA_ITEM_TYPE"
            int r5 = r5.getInt(r7, r13)
            goto L86
        L85:
            r5 = r13
        L86:
            r7 = 2
            if (r5 == r7) goto L97
            r7 = 3
            if (r5 == r7) goto L97
            r7 = 4
            if (r5 == r7) goto L97
            r7 = 6
            if (r5 == r7) goto L97
            r5 = 1065353216(0x3f800000, float:1.0)
        L94:
            r17 = r5
            goto L9b
        L97:
            r5 = 1071877689(0x3fe38e39, float:1.7777778)
            goto L94
        L9b:
            r5 = r16
        L9d:
            r7 = r17
            goto La9
        La0:
            r25 = r4
            r18 = r14
            r4 = r16
            r5 = r4
            r11 = r5
            goto L9d
        La9:
            r27 = 544(0x220, double:2.69E-321)
            long r14 = r2 & r27
            int r10 = (r14 > r25 ? 1 : (r14 == r25 ? 0 : -1))
            if (r10 == 0) goto Lcf
            if (r10 == 0) goto Lbc
            if (r8 == 0) goto Lb9
            r13 = 8192(0x2000, double:4.0474E-320)
        Lb7:
            long r2 = r2 | r13
            goto Lbc
        Lb9:
            r13 = 4096(0x1000, double:2.0237E-320)
            goto Lb7
        Lbc:
            if (r8 == 0) goto Lc9
            androidx.constraintlayout.widget.ConstraintLayout r8 = r1.f69667b0
            r10 = 2131099708(0x7f06003c, float:1.7811777E38)
        Lc3:
            int r8 = androidx.databinding.ViewDataBinding.p(r8, r10)
            r13 = r8
            goto Lcf
        Lc9:
            androidx.constraintlayout.widget.ConstraintLayout r8 = r1.f69667b0
            r10 = 2131100649(0x7f0603e9, float:1.7813685E38)
            goto Lc3
        Lcf:
            r8 = r13
            r13 = 576(0x240, double:2.846E-321)
            long r13 = r13 & r2
            int r10 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
            r13 = 768(0x300, double:3.794E-321)
            long r13 = r13 & r2
            int r13 = (r13 > r25 ? 1 : (r13 == r25 ? 0 : -1))
            long r14 = r2 & r18
            int r14 = (r14 > r25 ? 1 : (r14 == r25 ? 0 : -1))
            if (r14 == 0) goto Lf9
            com.apple.android.music.common.CustomImageView r14 = r1.f69663X
            r14.setAspectRatio(r7)
            com.apple.android.music.common.views.CustomTextView r7 = r1.f69665Z
            I2.e.a(r7, r5)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f69666a0
            I2.e.a(r5, r4)
            int r5 = androidx.databinding.ViewDataBinding.f30553L
            r7 = 4
            if (r5 < r7) goto Lf9
            android.widget.ImageView r5 = r1.f69664Y
            r5.setContentDescription(r11)
        Lf9:
            if (r10 == 0) goto L100
            com.apple.android.music.common.CustomImageView r5 = r1.f69663X
            r5.setBackgroundColor(r9)
        L100:
            if (r13 == 0) goto L119
            androidx.databinding.f r5 = r1.f30570k
            r10 = r5
            q8.w0 r10 = (p338q8.InterfaceC6171w0) r10
            com.apple.android.music.common.CustomImageView r11 = r1.f69663X
            r17 = 0
            r18 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r19 = 0
            r20 = 0
            p338q8.G0.m(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
        L119:
            long r9 = r2 & r21
            int r5 = (r9 > r25 ? 1 : (r9 == r25 ? 0 : -1))
            if (r5 == 0) goto L124
            android.widget.ImageView r5 = r1.f69664Y
            r5.setVisibility(r0)
        L124:
            r9 = 512(0x200, double:2.53E-321)
            long r9 = r9 & r2
            int r0 = (r9 > r25 ? 1 : (r9 == r25 ? 0 : -1))
            if (r0 == 0) goto L132
            android.widget.ImageView r0 = r1.f69664Y
            U8.d r5 = r1.f69729j0
            r0.setOnTouchListener(r5)
        L132:
            long r9 = r2 & r23
            int r0 = (r9 > r25 ? 1 : (r9 == r25 ? 0 : -1))
            if (r0 == 0) goto L13d
            com.apple.android.music.common.views.CustomTextView r0 = r1.f69666a0
            p338q8.T1.b(r0, r6, r4)
        L13d:
            long r2 = r2 & r27
            int r0 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r0 == 0) goto L14d
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.f69667b0
            android.graphics.drawable.ColorDrawable r1 = new android.graphics.drawable.ColorDrawable
            r1.<init>(r8)
            r0.setBackground(r1)
        L14d:
            return
        L14e:
            r0 = move-exception
            monitor-exit(r29)     // Catch: java.lang.Throwable -> L14e
            throw r0
    }

    @Override // p338q8.Bd
    public final void o0(com.apple.android.music.player.e1 r5) {
            r4 = this;
            r4.f69669d0 = r5
            monitor-enter(r4)
            long r0 = r4.f69730k0     // Catch: java.lang.Throwable -> L14
            r2 = 128(0x80, double:6.3E-322)
            long r0 = r0 | r2
            r4.f69730k0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 95
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Bd
    public final void p0(boolean r5) {
            r4 = this;
            r4.f69674i0 = r5
            monitor-enter(r4)
            long r0 = r4.f69730k0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f69730k0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 223(0xdf, float:3.12E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Bd
    public final void q0(p509z3.C7059w r5) {
            r4 = this;
            r4.f69668c0 = r5
            monitor-enter(r4)
            long r0 = r4.f69730k0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f69730k0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 350(0x15e, float:4.9E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Bd
    public final void setArtworkBGColor(java.lang.String r5) {
            r4 = this;
            r4.f69672g0 = r5
            monitor-enter(r4)
            long r0 = r4.f69730k0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f69730k0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 26
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Bd
    public final void setArtworkUrl(java.lang.String r5) {
            r4 = this;
            r4.f69671f0 = r5
            monitor-enter(r4)
            long r0 = r4.f69730k0     // Catch: java.lang.Throwable -> L14
            r2 = 256(0x100, double:1.265E-321)
            long r0 = r0 | r2
            r4.f69730k0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 29
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.Bd
    public final void setEditable(boolean r5) {
            r4 = this;
            r4.f69670e0 = r5
            monitor-enter(r4)
            long r0 = r4.f69730k0     // Catch: java.lang.Throwable -> L14
            r2 = 1
            long r0 = r0 | r2
            r4.f69730k0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 121(0x79, float:1.7E-43)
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
            long r0 = r4.f69730k0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 512(0x200, double:2.53E-321)
            r2.f69730k0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
