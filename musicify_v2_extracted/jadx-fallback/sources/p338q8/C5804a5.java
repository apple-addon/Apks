package p338q8;

/* JADX INFO: renamed from: q8.a5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5804a5 extends p338q8.Z4 {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f71819o0 = null;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final android.util.SparseIntArray f71820p0 = null;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f71821n0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 11
            r0.<init>(r1)
            p338q8.C5804a5.f71819o0 = r0
            java.lang.String r1 = "mini_player"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 8
            int[] r2 = new int[]{r2}
            r3 = 2131559491(0x7f0d0443, float:1.8744328E38)
            int[] r3 = new int[]{r3}
            r4 = 1
            r0.a(r4, r1, r2, r3)
            java.lang.String r1 = "view_motion_container"
            java.lang.String[] r1 = new java.lang.String[]{r1, r1}
            r2 = 6
            r3 = 7
            int[] r2 = new int[]{r2, r3}
            r3 = 2131560362(0x7f0d07aa, float:1.8746094E38)
            int[] r3 = new int[]{r3, r3}
            r4 = 3
            r0.a(r4, r1, r2, r3)
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5804a5.f71820p0 = r0
            r1 = 2131362100(0x7f0a0134, float:1.8343971E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131363644(0x7f0a073c, float:1.8347103E38)
            r2 = 10
            r0.put(r1, r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            switch(r4) {
                case 0: goto L7d;
                case 1: goto L6c;
                case 2: goto L5b;
                case 3: goto L4a;
                case 4: goto L39;
                case 5: goto L28;
                case 6: goto L17;
                case 7: goto L6;
                default: goto L4;
            }
        L4:
            goto L8e
        L6:
            q8.V9 r6 = (p338q8.V9) r6
            if (r5 != 0) goto L8e
            monitor-enter(r3)
            long r4 = r3.f71821n0     // Catch: java.lang.Throwable -> L14
            r1 = 128(0x80, double:6.3E-322)
            long r4 = r4 | r1
            r3.f71821n0 = r4     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            throw r4
        L17:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L8e
            monitor-enter(r3)
            long r4 = r3.f71821n0     // Catch: java.lang.Throwable -> L25
            r1 = 64
            long r4 = r4 | r1
            r3.f71821n0 = r4     // Catch: java.lang.Throwable -> L25
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            return r0
        L25:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            throw r4
        L28:
            androidx.lifecycle.H r6 = (androidx.lifecycle.H) r6
            if (r5 != 0) goto L8e
            monitor-enter(r3)
            long r4 = r3.f71821n0     // Catch: java.lang.Throwable -> L36
            r1 = 32
            long r4 = r4 | r1
            r3.f71821n0 = r4     // Catch: java.lang.Throwable -> L36
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L36
            return r0
        L36:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L36
            throw r4
        L39:
            q8.Xf r6 = (p338q8.Xf) r6
            if (r5 != 0) goto L8e
            monitor-enter(r3)
            long r4 = r3.f71821n0     // Catch: java.lang.Throwable -> L47
            r1 = 16
            long r4 = r4 | r1
            r3.f71821n0 = r4     // Catch: java.lang.Throwable -> L47
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L47
            return r0
        L47:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L47
            throw r4
        L4a:
            com.apple.android.music.model.PlaybackItem r6 = (com.apple.android.music.model.PlaybackItem) r6
            if (r5 != 0) goto L8e
            monitor-enter(r3)
            long r4 = r3.f71821n0     // Catch: java.lang.Throwable -> L58
            r1 = 8
            long r4 = r4 | r1
            r3.f71821n0 = r4     // Catch: java.lang.Throwable -> L58
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L58
            return r0
        L58:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L58
            throw r4
        L5b:
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            if (r5 != 0) goto L8e
            monitor-enter(r3)
            long r4 = r3.f71821n0     // Catch: java.lang.Throwable -> L69
            r1 = 4
            long r4 = r4 | r1
            r3.f71821n0 = r4     // Catch: java.lang.Throwable -> L69
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L69
            return r0
        L69:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L69
            throw r4
        L6c:
            com.apple.android.music.player.Y0 r6 = (com.apple.android.music.player.Y0) r6
            if (r5 != 0) goto L8e
            monitor-enter(r3)
            long r4 = r3.f71821n0     // Catch: java.lang.Throwable -> L7a
            r1 = 2
            long r4 = r4 | r1
            r3.f71821n0 = r4     // Catch: java.lang.Throwable -> L7a
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L7a
            return r0
        L7a:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L7a
            throw r4
        L7d:
            q8.Xf r6 = (p338q8.Xf) r6
            if (r5 != 0) goto L8e
            monitor-enter(r3)
            long r4 = r3.f71821n0     // Catch: java.lang.Throwable -> L8b
            r1 = 1
            long r4 = r4 | r1
            r3.f71821n0 = r4     // Catch: java.lang.Throwable -> L8b
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L8b
            return r0
        L8b:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L8b
            throw r4
        L8e:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void g0(androidx.lifecycle.C r2) {
            r1 = this;
            super.g0(r2)
            q8.Xf r0 = r1.f71691b0
            r0.g0(r2)
            q8.Xf r0 = r1.f71692c0
            r0.g0(r2)
            q8.V9 r1 = r1.f71690a0
            r1.g0(r2)
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 330(0x14a, float:4.62E-43)
            r1 = 1
            if (r0 != r3) goto Lb
            com.apple.android.music.player.Y0 r4 = (com.apple.android.music.player.Y0) r4
            r2.s0(r4)
            return r1
        Lb:
            r0 = 91
            if (r0 != r3) goto L15
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            r2.o0(r4)
            return r1
        L15:
            r0 = 92
            if (r0 != r3) goto L1f
            com.apple.android.music.model.PlaybackItem r4 = (com.apple.android.music.model.PlaybackItem) r4
            r2.p0(r4)
            return r1
        L1f:
            r0 = 297(0x129, float:4.16E-43)
            if (r0 != r3) goto L29
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.r0(r4)
            return r1
        L29:
            r0 = 418(0x1a2, float:5.86E-43)
            if (r0 != r3) goto L33
            androidx.lifecycle.H r4 = (androidx.lifecycle.H) r4
            r2.t0(r4)
            return r1
        L33:
            r0 = 95
            if (r0 != r3) goto L3d
            com.apple.android.music.player.e1 r4 = (com.apple.android.music.player.e1) r4
            r2.q0(r4)
            return r1
        L3d:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r25 = this;
            r1 = r25
            monitor-enter(r25)
            long r2 = r1.f71821n0     // Catch: java.lang.Throwable -> L168
            r4 = 0
            r1.f71821n0 = r4     // Catch: java.lang.Throwable -> L168
            monitor-exit(r25)     // Catch: java.lang.Throwable -> L168
            com.apple.android.music.player.Y0 r0 = r1.f71702m0
            com.apple.android.music.model.CollectionItemView r6 = r1.f71701l0
            com.apple.android.music.model.PlaybackItem r7 = r1.f71700k0
            androidx.lifecycle.H<java.lang.Integer> r8 = r1.f71698i0
            androidx.lifecycle.H<java.lang.Integer> r9 = r1.f71697h0
            com.apple.android.music.player.e1 r10 = r1.f71699j0
            r11 = 544(0x220, double:2.69E-321)
            long r13 = r2 & r11
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 2
            r15 = 0
            r16 = 8192(0x2000, double:4.0474E-320)
            r18 = 0
            if (r13 == 0) goto L5a
            if (r13 == 0) goto L48
            android.view.View r13 = r1.f30564d
            android.content.Context r13 = r13.getContext()
            com.apple.android.music.utils.i1 r19 = com.apple.android.music.utils.i1.f51301b
            r19 = r4
            java.lang.String r4 = "context"
            kotlin.jvm.internal.l.g(r13, r4)
            android.content.ContentResolver r4 = r13.getContentResolver()
            java.lang.String r5 = "navigation_mode"
            int r4 = android.provider.Settings.Secure.getInt(r4, r5, r15)
            if (r4 != r14) goto L45
            r4 = 4096(0x1000, double:2.0237E-320)
            long r2 = r2 | r4
            goto L4a
        L45:
            long r2 = r2 | r16
            goto L4a
        L48:
            r19 = r4
        L4a:
            if (r8 == 0) goto L53
            java.lang.Object r4 = r8.getValue()
            java.lang.Integer r4 = (java.lang.Integer) r4
            goto L55
        L53:
            r4 = r18
        L55:
            int r5 = androidx.databinding.ViewDataBinding.e0(r4)
            goto L5f
        L5a:
            r19 = r4
            r5 = r15
            r4 = r18
        L5f:
            r21 = 576(0x240, double:2.846E-321)
            long r23 = r2 & r21
            int r8 = (r23 > r19 ? 1 : (r23 == r19 ? 0 : -1))
            if (r8 == 0) goto L85
            if (r9 == 0) goto L71
            java.lang.Object r8 = r9.getValue()
            r18 = r8
            java.lang.Integer r18 = (java.lang.Integer) r18
        L71:
            int r8 = androidx.databinding.ViewDataBinding.e0(r18)
            androidx.constraintlayout.widget.Guideline r9 = r1.f71689Z
            android.content.res.Resources r9 = r9.getResources()
            r13 = 2131165404(0x7f0700dc, float:1.7945024E38)
            float r9 = r9.getDimension(r13)
            int r9 = (int) r9
            int r9 = r9 + r8
            goto L87
        L85:
            r8 = r15
            r9 = r8
        L87:
            long r16 = r2 & r16
            int r13 = (r16 > r19 ? 1 : (r16 == r19 ? 0 : -1))
            r16 = 1
            if (r13 == 0) goto L94
            if (r4 == 0) goto L94
            r4 = r16
            goto L95
        L94:
            r4 = r15
        L95:
            long r17 = r2 & r11
            int r13 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            r17 = 32768(0x8000, double:1.61895E-319)
            r23 = r11
            if (r13 == 0) goto Lc5
            android.view.View r11 = r1.f30564d
            android.content.Context r11 = r11.getContext()
            com.apple.android.music.utils.i1 r12 = com.apple.android.music.utils.i1.f51301b
            java.lang.String r12 = "context"
            kotlin.jvm.internal.l.g(r11, r12)
            android.content.ContentResolver r11 = r11.getContentResolver()
            java.lang.String r12 = "navigation_mode"
            int r11 = android.provider.Settings.Secure.getInt(r11, r12, r15)
            if (r11 != r14) goto Lba
            r4 = r15
        Lba:
            if (r13 == 0) goto Lc6
            if (r4 == 0) goto Lc1
            long r2 = r2 | r17
            goto Lc6
        Lc1:
            r11 = 16384(0x4000, double:8.095E-320)
            long r2 = r2 | r11
            goto Lc6
        Lc5:
            r4 = r15
        Lc6:
            long r11 = r2 & r17
            int r11 = (r11 > r19 ? 1 : (r11 == r19 ? 0 : -1))
            if (r11 == 0) goto Lcf
            if (r5 <= 0) goto Lcf
            goto Ld1
        Lcf:
            r16 = r15
        Ld1:
            long r11 = r2 & r23
            int r11 = (r11 > r19 ? 1 : (r11 == r19 ? 0 : -1))
            if (r11 == 0) goto Leb
            if (r4 == 0) goto Lda
            goto Ldc
        Lda:
            r16 = r15
        Ldc:
            if (r11 == 0) goto Le7
            if (r16 == 0) goto Le4
            r11 = 2048(0x800, double:1.012E-320)
        Le2:
            long r2 = r2 | r11
            goto Le7
        Le4:
            r11 = 1024(0x400, double:5.06E-321)
            goto Le2
        Le7:
            if (r16 == 0) goto Lea
            goto Leb
        Lea:
            r15 = 4
        Leb:
            long r11 = r2 & r21
            int r4 = (r11 > r19 ? 1 : (r11 == r19 ? 0 : -1))
            r11 = 0
            if (r4 == 0) goto L117
            androidx.constraintlayout.widget.Guideline r4 = r1.f71689Z
            android.view.animation.PathInterpolator r12 = p338q8.T1.f71163a
            java.lang.String r12 = "view"
            kotlin.jvm.internal.l.g(r4, r12)
            android.view.ViewGroup$LayoutParams r12 = r4.getLayoutParams()
            if (r12 == 0) goto L10f
            androidx.constraintlayout.widget.ConstraintLayout$b r12 = (androidx.constraintlayout.widget.ConstraintLayout.b) r12
            r12.f30222a = r9
            r4.setLayoutParams(r12)
            android.widget.FrameLayout r4 = r1.f71695f0
            float r8 = (float) r8
            p338q8.G0.B(r4, r8, r11)
            goto L117
        L10f:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams"
            r0.<init>(r1)
            throw r0
        L117:
            r8 = 768(0x300, double:3.794E-321)
            long r8 = r8 & r2
            int r4 = (r8 > r19 ? 1 : (r8 == r19 ? 0 : -1))
            if (r4 == 0) goto L123
            q8.V9 r4 = r1.f71690a0
            r4.q0(r10)
        L123:
            r8 = 520(0x208, double:2.57E-321)
            long r8 = r8 & r2
            int r4 = (r8 > r19 ? 1 : (r8 == r19 ? 0 : -1))
            if (r4 == 0) goto L12f
            q8.V9 r4 = r1.f71690a0
            r4.p0(r7)
        L12f:
            r7 = 516(0x204, double:2.55E-321)
            long r7 = r7 & r2
            int r4 = (r7 > r19 ? 1 : (r7 == r19 ? 0 : -1))
            if (r4 == 0) goto L13b
            q8.V9 r4 = r1.f71690a0
            r4.o0(r6)
        L13b:
            r6 = 514(0x202, double:2.54E-321)
            long r6 = r6 & r2
            int r4 = (r6 > r19 ? 1 : (r6 == r19 ? 0 : -1))
            if (r4 == 0) goto L147
            q8.V9 r4 = r1.f71690a0
            r4.u0(r0)
        L147:
            long r2 = r2 & r23
            int r0 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r0 == 0) goto L158
            android.view.View r0 = r1.f71694e0
            r0.setVisibility(r15)
            android.widget.FrameLayout r0 = r1.f71695f0
            float r2 = (float) r5
            p338q8.G0.A(r0, r11, r2)
        L158:
            q8.Xf r0 = r1.f71691b0
            r0.m()
            q8.Xf r0 = r1.f71692c0
            r0.m()
            q8.V9 r0 = r1.f71690a0
            r0.m()
            return
        L168:
            r0 = move-exception
            monitor-exit(r25)     // Catch: java.lang.Throwable -> L168
            throw r0
    }

    @Override // p338q8.Z4
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 2
            r4.n0(r0, r5)
            r4.f71701l0 = r5
            monitor-enter(r4)
            long r0 = r4.f71821n0     // Catch: java.lang.Throwable -> L18
            r2 = 4
            long r0 = r0 | r2
            r4.f71821n0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 91
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // p338q8.Z4
    public final void p0(com.apple.android.music.model.PlaybackItem r5) {
            r4 = this;
            r0 = 3
            r4.n0(r0, r5)
            r4.f71700k0 = r5
            monitor-enter(r4)
            long r0 = r4.f71821n0     // Catch: java.lang.Throwable -> L18
            r2 = 8
            long r0 = r0 | r2
            r4.f71821n0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 92
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // p338q8.Z4
    public final void q0(com.apple.android.music.player.e1 r5) {
            r4 = this;
            r4.f71699j0 = r5
            monitor-enter(r4)
            long r0 = r4.f71821n0     // Catch: java.lang.Throwable -> L14
            r2 = 256(0x100, double:1.265E-321)
            long r0 = r0 | r2
            r4.f71821n0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.Z4
    public final void r0(androidx.lifecycle.H<java.lang.Integer> r5) {
            r4 = this;
            r0 = 5
            r4.m0(r0, r5)
            r4.f71698i0 = r5
            monitor-enter(r4)
            long r0 = r4.f71821n0     // Catch: java.lang.Throwable -> L18
            r2 = 32
            long r0 = r0 | r2
            r4.f71821n0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 297(0x129, float:4.16E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // p338q8.Z4
    public final void s0(com.apple.android.music.player.Y0 r5) {
            r4 = this;
            r0 = 1
            r4.n0(r0, r5)
            r4.f71702m0 = r5
            monitor-enter(r4)
            long r0 = r4.f71821n0     // Catch: java.lang.Throwable -> L18
            r2 = 2
            long r0 = r0 | r2
            r4.f71821n0 = r0     // Catch: java.lang.Throwable -> L18
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            r5 = 330(0x14a, float:4.62E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L18:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L18
            throw r5
    }

    @Override // p338q8.Z4
    public final void t0(androidx.lifecycle.H<java.lang.Integer> r5) {
            r4 = this;
            r0 = 6
            r4.m0(r0, r5)
            r4.f71697h0 = r5
            monitor-enter(r4)
            long r0 = r4.f71821n0     // Catch: java.lang.Throwable -> L18
            r2 = 64
            long r0 = r0 | r2
            r4.f71821n0 = r0     // Catch: java.lang.Throwable -> L18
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
            long r0 = r4.f71821n0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L2c
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.Xf r0 = r4.f71691b0
            boolean r0 = r0.v()
            if (r0 == 0) goto L18
            return r1
        L18:
            q8.Xf r0 = r4.f71692c0
            boolean r0 = r0.v()
            if (r0 == 0) goto L21
            return r1
        L21:
            q8.V9 r4 = r4.f71690a0
            boolean r4 = r4.v()
            if (r4 == 0) goto L2a
            return r1
        L2a:
            r4 = 0
            return r4
        L2c:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 512(0x200, double:2.53E-321)
            r2.f71821n0 = r0     // Catch: java.lang.Throwable -> L19
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            q8.Xf r0 = r2.f71691b0
            r0.x()
            q8.Xf r0 = r2.f71692c0
            r0.x()
            q8.V9 r0 = r2.f71690a0
            r0.x()
            r2.b0()
            return
        L19:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L19
            throw r0
    }
}
