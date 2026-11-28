package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y0 extends p338q8.X0 implements U8.b.a {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final android.widget.FrameLayout f71597f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final U8.b f71598g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f71599h0;

    public Y0(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 2
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 1
            r3 = r0[r2]
            com.apple.android.music.common.views.CustomTextButton r3 = (com.apple.android.music.common.views.CustomTextButton) r3
            r5.<init>(r6, r7, r3)
            r3 = -1
            r5.f71599h0 = r3
            com.apple.android.music.common.views.CustomTextButton r6 = r5.f71474X
            r6.setTag(r1)
            r6 = 0
            r6 = r0[r6]
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r5.f71597f0 = r6
            r6.setTag(r1)
            r6 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r6, r5)
            U8.b r6 = new U8.b
            r6.<init>(r5, r2)
            r5.f71598g0 = r6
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
            long r3 = r2.f71599h0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f71599h0 = r3     // Catch: java.lang.Throwable -> L12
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

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            com.apple.android.music.common.R0 r3 = r1.f71476Z
            int r0 = r1.f71477a0
            com.apple.android.music.model.CollectionItemView r1 = r1.f71475Y
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 52
            if (r1 != r6) goto L20
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f71480d0 = r6
            monitor-enter(r5)
            long r6 = r5.f71599h0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f71599h0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 446(0x1be, float:6.25E-43)
            if (r1 != r6) goto L3f
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f71481e0 = r6
            monitor-enter(r5)
            long r6 = r5.f71599h0     // Catch: java.lang.Throwable -> L3c
            r2 = 4
            long r6 = r6 | r2
            r5.f71599h0 = r6     // Catch: java.lang.Throwable -> L3c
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
            r5.f71477a0 = r6
            monitor-enter(r5)
            long r6 = r5.f71599h0     // Catch: java.lang.Throwable -> L5b
            r2 = 8
            long r6 = r6 | r2
            r5.f71599h0 = r6     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L5b:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            throw r6
        L5e:
            r1 = 95
            if (r1 != r6) goto L79
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f71476Z = r7
            monitor-enter(r5)
            long r6 = r5.f71599h0     // Catch: java.lang.Throwable -> L76
            r2 = 16
            long r6 = r6 | r2
            r5.f71599h0 = r6     // Catch: java.lang.Throwable -> L76
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L76:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            throw r6
        L79:
            r1 = 400(0x190, float:5.6E-43)
            if (r1 != r6) goto L98
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f71479c0 = r6
            monitor-enter(r5)
            long r6 = r5.f71599h0     // Catch: java.lang.Throwable -> L95
            r2 = 32
            long r6 = r6 | r2
            r5.f71599h0 = r6     // Catch: java.lang.Throwable -> L95
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L95
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L95:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L95
            throw r6
        L98:
            r1 = 441(0x1b9, float:6.18E-43)
            if (r1 != r6) goto Lb3
            java.lang.String r7 = (java.lang.String) r7
            r5.f71478b0 = r7
            monitor-enter(r5)
            long r6 = r5.f71599h0     // Catch: java.lang.Throwable -> Lb0
            r2 = 64
            long r6 = r6 | r2
            r5.f71599h0 = r6     // Catch: java.lang.Throwable -> Lb0
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lb0
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        Lb0:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lb0
            throw r6
        Lb3:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto Ld2
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f71475Y = r7
            monitor-enter(r5)
            long r6 = r5.f71599h0     // Catch: java.lang.Throwable -> Lcf
            r3 = 1
            long r6 = r6 | r3
            r5.f71599h0 = r6     // Catch: java.lang.Throwable -> Lcf
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lcf
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        Lcf:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lcf
            throw r6
        Ld2:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r22 = this;
            r1 = r22
            monitor-enter(r22)
            long r2 = r1.f71599h0     // Catch: java.lang.Throwable -> Lbe
            r4 = 0
            r1.f71599h0 = r4     // Catch: java.lang.Throwable -> Lbe
            monitor-exit(r22)     // Catch: java.lang.Throwable -> Lbe
            int r0 = r1.f71480d0
            int r6 = r1.f71481e0
            int r7 = r1.f71479c0
            java.lang.String r8 = r1.f71478b0
            com.apple.android.music.model.CollectionItemView r9 = r1.f71475Y
            r10 = 132(0x84, double:6.5E-322)
            long r12 = r2 & r10
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r13 = 1
            r14 = 0
            if (r12 == 0) goto L2f
            if (r6 != 0) goto L22
            r15 = r13
            goto L23
        L22:
            r15 = r14
        L23:
            if (r12 == 0) goto L30
            if (r15 == 0) goto L2c
            r16 = 512(0x200, double:2.53E-321)
        L29:
            long r2 = r2 | r16
            goto L30
        L2c:
            r16 = 256(0x100, double:1.265E-321)
            goto L29
        L2f:
            r15 = r14
        L30:
            r16 = 193(0xc1, double:9.54E-322)
            long r18 = r2 & r16
            int r12 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            r18 = 1024(0x400, double:5.06E-321)
            if (r12 == 0) goto L4b
            if (r8 == 0) goto L3d
            goto L3e
        L3d:
            r13 = r14
        L3e:
            if (r12 == 0) goto L46
            if (r13 == 0) goto L48
            r20 = 2048(0x800, double:1.012E-320)
            long r2 = r2 | r20
        L46:
            r14 = r13
            goto L4b
        L48:
            long r2 = r2 | r18
            goto L46
        L4b:
            long r10 = r10 & r2
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 == 0) goto L62
            if (r15 == 0) goto L60
            android.widget.FrameLayout r6 = r1.f71597f0
            android.content.res.Resources r6 = r6.getResources()
            r11 = 2131166635(0x7f0705ab, float:1.794752E38)
            float r6 = r6.getDimension(r11)
            goto L63
        L60:
            float r6 = (float) r6
            goto L63
        L62:
            r6 = 0
        L63:
            long r11 = r2 & r18
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 0
            if (r11 == 0) goto L71
            if (r9 == 0) goto L71
            java.lang.String r9 = r9.getLabel()
            goto L72
        L71:
            r9 = r12
        L72:
            long r15 = r2 & r16
            int r11 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r11 == 0) goto L7d
            if (r14 == 0) goto L7b
            goto L7c
        L7b:
            r8 = r9
        L7c:
            r12 = r8
        L7d:
            r8 = 128(0x80, double:6.3E-322)
            long r8 = r8 & r2
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r8 == 0) goto L90
            com.apple.android.music.common.views.CustomTextButton r8 = r1.f71474X
            U8.b r9 = r1.f71598g0
            r8.setOnClickListener(r9)
            com.apple.android.music.common.views.CustomTextButton r8 = r1.f71474X
            p338q8.G0.x(r8)
        L90:
            if (r11 == 0) goto L97
            com.apple.android.music.common.views.CustomTextButton r8 = r1.f71474X
            I2.e.a(r8, r12)
        L97:
            r8 = 160(0xa0, double:7.9E-322)
            long r8 = r8 & r2
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r8 == 0) goto La9
            android.widget.FrameLayout r8 = r1.f71597f0
            float r7 = (float) r7
            I2.f.e(r8, r7)
            android.widget.FrameLayout r8 = r1.f71597f0
            I2.f.d(r8, r7)
        La9:
            if (r10 == 0) goto Lb0
            android.widget.FrameLayout r7 = r1.f71597f0
            I2.f.f(r7, r6)
        Lb0:
            r6 = 130(0x82, double:6.4E-322)
            long r2 = r2 & r6
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto Lbd
            android.widget.FrameLayout r1 = r1.f71597f0
            float r0 = (float) r0
            I2.f.c(r1, r0)
        Lbd:
            return
        Lbe:
            r0 = move-exception
            monitor-exit(r22)     // Catch: java.lang.Throwable -> Lbe
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71599h0     // Catch: java.lang.Throwable -> Lc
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
            r2.f71599h0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
