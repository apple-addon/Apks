package p338q8;

/* JADX INFO: renamed from: q8.uf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6152uf extends p338q8.AbstractC6135tf {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73664h0 = null;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final android.widget.FrameLayout f73665e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final p338q8.R9 f73666f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f73667g0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 2
            r0.<init>(r1)
            p338q8.C6152uf.f73664h0 = r0
            java.lang.String r1 = "medium_list_item"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 1
            int[] r2 = new int[]{r2}
            r3 = 2131559488(0x7f0d0440, float:1.8744321E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    public C6152uf(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C6152uf.f73664h0
            r1 = 2
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r0, r2)
            r1 = 1
            r5.<init>(r6, r7, r1)
            r3 = -1
            r5.f73667g0 = r3
            r6 = 0
            r6 = r0[r6]
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r5.f73665e0 = r6
            r6.setTag(r2)
            r6 = r0[r1]
            q8.R9 r6 = (p338q8.R9) r6
            r5.f73666f0 = r6
            if (r6 == 0) goto L24
            r6.l = r5
        L24:
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L15
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r3 = r2.f73667g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f73667g0 = r3     // Catch: java.lang.Throwable -> L12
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
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 219(0xdb, float:3.07E-43)
            if (r1 != r6) goto L20
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f73588a0 = r6
            monitor-enter(r5)
            long r6 = r5.f73667g0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f73667g0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 13
            if (r1 != r6) goto L3f
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f73589b0 = r6
            monitor-enter(r5)
            long r6 = r5.f73667g0     // Catch: java.lang.Throwable -> L3c
            r2 = 4
            long r6 = r6 | r2
            r5.f73667g0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L5e
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f73587Z = r6
            monitor-enter(r5)
            long r6 = r5.f73667g0     // Catch: java.lang.Throwable -> L5b
            r2 = 8
            long r6 = r6 | r2
            r5.f73667g0 = r6     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L5b:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            throw r6
        L5e:
            r1 = 37
            if (r1 != r6) goto L68
            java.lang.Integer r7 = (java.lang.Integer) r7
            r7.getClass()
            return r0
        L68:
            r1 = 95
            if (r1 != r6) goto L83
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f73586Y = r7
            monitor-enter(r5)
            long r6 = r5.f73667g0     // Catch: java.lang.Throwable -> L80
            r2 = 32
            long r6 = r6 | r2
            r5.f73667g0 = r6     // Catch: java.lang.Throwable -> L80
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L80
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L80:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L80
            throw r6
        L83:
            r1 = 45
            if (r1 != r6) goto L9e
            q8.w0 r7 = (p338q8.InterfaceC6171w0) r7
            r5.f73590c0 = r7
            monitor-enter(r5)
            long r6 = r5.f73667g0     // Catch: java.lang.Throwable -> L9b
            r2 = 64
            long r6 = r6 | r2
            r5.f73667g0 = r6     // Catch: java.lang.Throwable -> L9b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L9b
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L9b:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L9b
            throw r6
        L9e:
            r1 = 233(0xe9, float:3.27E-43)
            if (r1 != r6) goto Lbd
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f73591d0 = r6
            monitor-enter(r5)
            long r6 = r5.f73667g0     // Catch: java.lang.Throwable -> Lba
            r2 = 128(0x80, double:6.3E-322)
            long r6 = r6 | r2
            r5.f73667g0 = r6     // Catch: java.lang.Throwable -> Lba
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lba
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        Lba:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lba
            throw r6
        Lbd:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto Ldc
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f73585X = r7
            monitor-enter(r5)
            long r6 = r5.f73667g0     // Catch: java.lang.Throwable -> Ld9
            r3 = 1
            long r6 = r6 | r3
            r5.f73667g0 = r6     // Catch: java.lang.Throwable -> Ld9
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Ld9
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        Ld9:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Ld9
            throw r6
        Ldc:
            r5 = 280(0x118, float:3.92E-43)
            if (r5 != r6) goto Le6
            java.lang.Integer r7 = (java.lang.Integer) r7
            r7.getClass()
            return r0
        Le6:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r21 = this;
            r1 = r21
            monitor-enter(r21)
            long r2 = r1.f73667g0     // Catch: java.lang.Throwable -> La0
            r4 = 0
            r1.f73667g0 = r4     // Catch: java.lang.Throwable -> La0
            monitor-exit(r21)     // Catch: java.lang.Throwable -> La0
            boolean r0 = r1.f73588a0
            boolean r6 = r1.f73589b0
            int r7 = r1.f73587Z
            com.apple.android.music.common.R0 r8 = r1.f73586Y
            q8.w0 r9 = r1.f73590c0
            boolean r10 = r1.f73591d0
            com.apple.android.music.model.CollectionItemView r11 = r1.f73585X
            r12 = 514(0x202, double:2.54E-321)
            long r12 = r12 & r2
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r13 = 516(0x204, double:2.55E-321)
            long r13 = r13 & r2
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 520(0x208, double:2.57E-321)
            long r14 = r14 & r2
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r15 = 544(0x220, double:2.69E-321)
            long r15 = r15 & r2
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r16 = 576(0x240, double:2.846E-321)
            long r16 = r2 & r16
            int r16 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            r17 = 640(0x280, double:3.16E-321)
            long r17 = r2 & r17
            int r17 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            r18 = 513(0x201, double:2.535E-321)
            long r18 = r2 & r18
            int r18 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            r19 = 512(0x200, double:2.53E-321)
            long r2 = r2 & r19
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L69
            android.widget.FrameLayout r2 = r1.f73665e0
            r3 = 2131100656(0x7f0603f0, float:1.78137E38)
            int r3 = androidx.databinding.ViewDataBinding.p(r2, r3)
            android.graphics.drawable.ColorDrawable r4 = new android.graphics.drawable.ColorDrawable
            r4.<init>(r3)
            r2.setBackground(r4)
            q8.R9 r2 = r1.f73666f0
            android.view.View r3 = r1.f30564d
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131165414(0x7f0700e6, float:1.7945044E38)
            float r3 = r3.getDimension(r4)
            r2.u0(r3)
        L69:
            if (r13 == 0) goto L70
            q8.R9 r2 = r1.f73666f0
            r2.o0(r6)
        L70:
            if (r16 == 0) goto L77
            q8.R9 r2 = r1.f73666f0
            r2.p0(r9)
        L77:
            if (r18 == 0) goto L7e
            q8.R9 r2 = r1.f73666f0
            r2.q0(r11)
        L7e:
            if (r15 == 0) goto L85
            q8.R9 r2 = r1.f73666f0
            r2.r0(r8)
        L85:
            if (r12 == 0) goto L8c
            q8.R9 r2 = r1.f73666f0
            r2.s0(r0)
        L8c:
            if (r17 == 0) goto L93
            q8.R9 r0 = r1.f73666f0
            r0.t0(r10)
        L93:
            if (r14 == 0) goto L9a
            q8.R9 r0 = r1.f73666f0
            r0.setPosition(r7)
        L9a:
            q8.R9 r0 = r1.f73666f0
            r0.m()
            return
        La0:
            r0 = move-exception
            monitor-exit(r21)     // Catch: java.lang.Throwable -> La0
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73667g0     // Catch: java.lang.Throwable -> Lc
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
            q8.R9 r4 = r4.f73666f0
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
            r0 = 512(0x200, double:2.53E-321)
            r2.f73667g0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.R9 r0 = r2.f73666f0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
