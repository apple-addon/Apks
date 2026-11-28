package p338q8;

/* JADX INFO: renamed from: q8.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5969k1 extends p338q8.AbstractC5952j1 implements U8.b.a {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final U8.b f72765g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f72766h0;

    public C5969k1(androidx.databinding.f r7, android.view.View r8) {
            r6 = this;
            r0 = 2
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r7, r8, r0, r1, r1)
            r2 = 0
            r2 = r0[r2]
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
            r3 = 1
            r0 = r0[r3]
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r6.<init>(r7, r8, r2, r0)
            r4 = -1
            r6.f72766h0 = r4
            android.widget.FrameLayout r7 = r6.f72680X
            r7.setTag(r1)
            android.widget.ImageView r7 = r6.f72681Y
            r7.setTag(r1)
            r7 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r8.setTag(r7, r6)
            U8.b r7 = new U8.b
            r7.<init>(r6, r3)
            r6.f72765g0 = r7
            r6.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // U8.b.a
    public final void a(android.view.View r1, int r2) {
            r0 = this;
            com.apple.android.music.common.R0 r0 = r0.f72687e0
            if (r0 == 0) goto L7
            r0.h(r1)
        L7:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r3, java.lang.Object r4) {
            r2 = this;
            r0 = 1
            if (r0 != r3) goto L9
            java.lang.String r4 = (java.lang.String) r4
            r2.o0(r4)
            return r0
        L9:
            r1 = 57
            if (r1 != r3) goto L13
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r2.p0(r4)
            return r0
        L13:
            r1 = 364(0x16c, float:5.1E-43)
            if (r1 != r3) goto L1d
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r2.u0(r4)
            return r0
        L1d:
            r1 = 95
            if (r1 != r3) goto L27
            com.apple.android.music.common.R0 r4 = (com.apple.android.music.common.R0) r4
            r2.s0(r4)
            return r0
        L27:
            r1 = 58
            if (r1 != r3) goto L31
            android.graphics.drawable.Drawable r4 = (android.graphics.drawable.Drawable) r4
            r2.q0(r4)
            return r0
        L31:
            r1 = 211(0xd3, float:2.96E-43)
            if (r1 != r3) goto L3b
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            r2.t0(r4)
            return r0
        L3b:
            r1 = 61
            if (r1 != r3) goto L45
            com.apple.android.music.collection.mediaapi.viewmodel.a r4 = (com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a) r4
            r2.r0(r4)
            return r0
        L45:
            r2 = 0
            return r2
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r25 = this;
            r1 = r25
            monitor-enter(r25)
            long r2 = r1.f72766h0     // Catch: java.lang.Throwable -> L1c0
            r4 = 0
            r1.f72766h0 = r4     // Catch: java.lang.Throwable -> L1c0
            monitor-exit(r25)     // Catch: java.lang.Throwable -> L1c0
            java.lang.String r6 = r1.f72685c0
            java.lang.Boolean r7 = r1.f72688f0
            java.lang.Boolean r8 = r1.f72684b0
            android.graphics.drawable.Drawable r9 = r1.f72682Z
            java.lang.Boolean r10 = r1.f72686d0
            com.apple.android.music.collection.mediaapi.viewmodel.a r11 = r1.f72683a0
            r12 = 130(0x82, double:6.4E-322)
            long r14 = r2 & r12
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r15 = 1
            r16 = 0
            if (r14 == 0) goto L34
            if (r7 != 0) goto L26
            r17 = r15
            goto L28
        L26:
            r17 = r16
        L28:
            if (r14 == 0) goto L36
            if (r17 == 0) goto L31
            r18 = 2048(0x800, double:1.012E-320)
        L2e:
            long r2 = r2 | r18
            goto L36
        L31:
            r18 = 1024(0x400, double:5.06E-321)
            goto L2e
        L34:
            r17 = r16
        L36:
            r18 = 132(0x84, double:6.5E-322)
            long r20 = r2 & r18
            int r14 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r14 == 0) goto L5e
            boolean r8 = androidx.databinding.ViewDataBinding.f0(r8)
            if (r14 == 0) goto L4e
            if (r8 == 0) goto L4b
            r20 = 512(0x200, double:2.53E-321)
        L48:
            long r2 = r2 | r20
            goto L4e
        L4b:
            r20 = 256(0x100, double:1.265E-321)
            goto L48
        L4e:
            if (r8 == 0) goto L5e
            android.widget.ImageView r8 = r1.f72681Y
            android.content.res.Resources r8 = r8.getResources()
            r14 = 2131427459(0x7f0b0083, float:1.8476535E38)
            int r8 = r8.getInteger(r14)
            goto L60
        L5e:
            r8 = r16
        L60:
            r20 = 144(0x90, double:7.1E-322)
            long r20 = r2 & r20
            int r14 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            r20 = 224(0xe0, double:1.107E-321)
            long r20 = r2 & r20
            int r20 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            long r12 = r12 & r2
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r12 == 0) goto L7a
            if (r17 == 0) goto L75
            r7 = r15
            goto L7c
        L75:
            boolean r7 = r7.booleanValue()
            goto L7c
        L7a:
            r7 = r16
        L7c:
            r21 = 160(0xa0, double:7.9E-322)
            long r21 = r2 & r21
            int r13 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r13 == 0) goto Ld4
            android.widget.FrameLayout r13 = r1.f72680X
            android.view.animation.PathInterpolator r17 = p338q8.T1.f71163a
            r21 = r4
            java.lang.String r4 = "view"
            kotlin.jvm.internal.l.g(r13, r4)
            if (r10 == 0) goto L95
            boolean r16 = r10.booleanValue()
        L95:
            m7.f$b r4 = m7.f.b.a.a(r16)
            float r5 = (float) r15
            android.content.res.Resources r16 = r13.getResources()
            android.util.DisplayMetrics r0 = r16.getDisplayMetrics()
            float r0 = r0.density
            float r5 = r5 * r0
            int r0 = (int) r5
            android.graphics.drawable.GradientDrawable r5 = new android.graphics.drawable.GradientDrawable
            r5.<init>()
            r5.setShape(r15)
            int r15 = r4.f65151a
            r5.setColor(r15)
            r23 = r2
            android.graphics.PorterDuff$Mode r2 = r4.f65153c
            r5.setTintMode(r2)
            int r3 = r4.f65152b
            r5.setStroke(r0, r3)
            android.graphics.PorterDuffColorFilter r0 = new android.graphics.PorterDuffColorFilter
            r0.<init>(r15, r2)
            r5.setColorFilter(r0)
            r13.setBackground(r5)
            r0 = 1
            r13.setClipToOutline(r0)
            android.view.ViewOutlineProvider r0 = android.view.ViewOutlineProvider.BACKGROUND
            r13.setOutlineProvider(r0)
            goto Ld8
        Ld4:
            r23 = r2
            r21 = r4
        Ld8:
            if (r12 == 0) goto Ldf
            android.widget.FrameLayout r0 = r1.f72680X
            r0.setEnabled(r7)
        Ldf:
            r2 = 129(0x81, double:6.37E-322)
            long r2 = r23 & r2
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            r2 = 4
            if (r0 == 0) goto Lf1
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            if (r0 < r2) goto Lf1
            android.widget.FrameLayout r0 = r1.f72680X
            r0.setContentDescription(r6)
        Lf1:
            r3 = 128(0x80, double:6.3E-322)
            long r3 = r23 & r3
            int r0 = (r3 > r21 ? 1 : (r3 == r21 ? 0 : -1))
            if (r0 == 0) goto L100
            android.widget.FrameLayout r0 = r1.f72680X
            U8.b r3 = r1.f72765g0
            r0.setOnClickListener(r3)
        L100:
            if (r14 == 0) goto L107
            android.widget.ImageView r0 = r1.f72681Y
            r0.setImageDrawable(r9)
        L107:
            long r3 = r23 & r18
            int r0 = (r3 > r21 ? 1 : (r3 == r21 ? 0 : -1))
            if (r0 == 0) goto L117
            android.widget.ImageView r0 = r1.f72681Y
            java.text.DateFormat r3 = p338q8.G0.f69971a
            if (r0 == 0) goto L117
            float r3 = (float) r8
            r0.setRotationY(r3)
        L117:
            if (r20 == 0) goto L1bf
            android.widget.ImageView r0 = r1.f72681Y
            android.view.animation.PathInterpolator r1 = p338q8.T1.f71163a
            java.lang.String r1 = "view"
            kotlin.jvm.internal.l.g(r0, r1)
            if (r11 != 0) goto L126
            goto L1bf
        L126:
            int[] r1 = q8.T1.a.f71164a
            int r3 = r11.ordinal()
            r1 = r1[r3]
            r3 = 1
            if (r1 == r3) goto L152
            r3 = 2
            if (r1 == r3) goto L14e
            r3 = 3
            if (r1 == r3) goto L14a
            if (r1 == r2) goto L146
            r2 = 5
            if (r1 != r2) goto L140
            r1 = 2131231794(0x7f080432, float:1.807968E38)
            goto L155
        L140:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L146:
            r1 = 2131231960(0x7f0804d8, float:1.8080016E38)
            goto L155
        L14a:
            r1 = 2131232234(0x7f0805ea, float:1.8080571E38)
            goto L155
        L14e:
            r1 = 2131232233(0x7f0805e9, float:1.808057E38)
            goto L155
        L152:
            r1 = 2131232232(0x7f0805e8, float:1.8080567E38)
        L155:
            r0.setImageResource(r1)
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.l.c(r10, r1)
            if (r1 == 0) goto L16c
            android.content.Context r1 = r0.getContext()
            r2 = 2131099738(0x7f06005a, float:1.7811838E38)
            android.content.res.ColorStateList r1 = p235l2.a.b(r1, r2)
            goto L18b
        L16c:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r1 = kotlin.jvm.internal.l.c(r10, r1)
            if (r1 == 0) goto L180
            android.content.Context r1 = r0.getContext()
            r2 = 2131099737(0x7f060059, float:1.7811836E38)
            android.content.res.ColorStateList r1 = p235l2.a.b(r1, r2)
            goto L18b
        L180:
            android.content.Context r1 = r0.getContext()
            r2 = 2131099736(0x7f060058, float:1.7811834E38)
            android.content.res.ColorStateList r1 = p235l2.a.b(r1, r2)
        L18b:
            r0.setImageTintList(r1)
            com.apple.android.music.collection.mediaapi.viewmodel.a r1 = com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a.DOWNLOADING
            if (r11 != r1) goto L19c
            com.apple.android.music.common.views.P r1 = new com.apple.android.music.common.views.P
            r3 = 2
            r1.<init>(r0, r3)
            r0.post(r1)
            return
        L19c:
            android.graphics.drawable.Drawable r0 = r0.getDrawable()
            boolean r1 = r0 instanceof android.graphics.drawable.AnimatedVectorDrawable
            if (r1 == 0) goto L1b0
            android.graphics.drawable.AnimatedVectorDrawable r0 = (android.graphics.drawable.AnimatedVectorDrawable) r0
            boolean r1 = r0.isRunning()
            if (r1 == 0) goto L1bf
            r0.stop()
            return
        L1b0:
            boolean r1 = r0 instanceof p451w5.d
            if (r1 == 0) goto L1bf
            w5.d r0 = (p451w5.d) r0
            boolean r1 = r0.isRunning()
            if (r1 == 0) goto L1bf
            r0.stop()
        L1bf:
            return
        L1c0:
            r0 = move-exception
            monitor-exit(r25)     // Catch: java.lang.Throwable -> L1c0
            throw r0
    }

    @Override // p338q8.AbstractC5952j1
    public final void o0(java.lang.String r5) {
            r4 = this;
            r4.f72685c0 = r5
            monitor-enter(r4)
            long r0 = r4.f72766h0     // Catch: java.lang.Throwable -> L13
            r2 = 1
            long r0 = r0 | r2
            r4.f72766h0 = r0     // Catch: java.lang.Throwable -> L13
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L13
            r5 = 1
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L13:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L13
            throw r5
    }

    @Override // p338q8.AbstractC5952j1
    public final void p0(java.lang.Boolean r5) {
            r4 = this;
            r4.f72688f0 = r5
            monitor-enter(r4)
            long r0 = r4.f72766h0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f72766h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 57
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5952j1
    public final void q0(android.graphics.drawable.Drawable r5) {
            r4 = this;
            r4.f72682Z = r5
            monitor-enter(r4)
            long r0 = r4.f72766h0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f72766h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 58
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5952j1
    public final void r0(com.apple.android.music.collection.mediaapi.viewmodel.EnumC3347a r5) {
            r4 = this;
            r4.f72683a0 = r5
            monitor-enter(r4)
            long r0 = r4.f72766h0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f72766h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 61
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5952j1
    public final void s0(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f72687e0 = r5
            monitor-enter(r4)
            long r0 = r4.f72766h0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f72766h0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.AbstractC5952j1
    public final void t0(java.lang.Boolean r5) {
            r4 = this;
            r4.f72686d0 = r5
            monitor-enter(r4)
            long r0 = r4.f72766h0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f72766h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 211(0xd3, float:2.96E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC5952j1
    public final void u0(java.lang.Boolean r5) {
            r4 = this;
            r4.f72684b0 = r5
            monitor-enter(r4)
            long r0 = r4.f72766h0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f72766h0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 364(0x16c, float:5.1E-43)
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
            long r0 = r4.f72766h0     // Catch: java.lang.Throwable -> Lc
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
            r2.f72766h0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
