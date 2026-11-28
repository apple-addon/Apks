package p338q8;

/* JADX INFO: renamed from: q8.od, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6049od extends p338q8.AbstractC6032nd implements U8.b.a {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final U8.b f73152l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f73153m0;

    public C6049od(androidx.databinding.f r12, android.view.View r13) {
            r11 = this;
            r0 = 4
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r12, r13, r0, r1, r1)
            r2 = 1
            r3 = r0[r2]
            r7 = r3
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r3 = 3
            r3 = r0[r3]
            r8 = r3
            com.apple.android.music.common.views.TintableImageView r8 = (com.apple.android.music.common.views.TintableImageView) r8
            r3 = 2
            r3 = r0[r3]
            r10 = r3
            com.apple.android.music.common.TrackActionButton r10 = (com.apple.android.music.common.TrackActionButton) r10
            r9 = 0
            r4 = r11
            r5 = r12
            r6 = r13
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r11 = -1
            r4.f73153m0 = r11
            java.lang.Class<q8.w0> r11 = p338q8.InterfaceC6171w0.class
            r4.k(r11)
            com.apple.android.music.common.views.CustomTextView r11 = r4.f73072X
            r11.setTag(r1)
            com.apple.android.music.common.views.TintableImageView r11 = r4.f73073Y
            r11.setTag(r1)
            com.apple.android.music.common.TrackActionButton r11 = r4.f73075a0
            r11.setTag(r1)
            r11 = 0
            r11 = r0[r11]
            android.widget.LinearLayout r11 = (android.widget.LinearLayout) r11
            r11.setTag(r1)
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r11, r4)
            U8.b r11 = new U8.b
            r11.<init>(r4, r2)
            r4.f73152l0 = r11
            r4.x()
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
            long r3 = r2.f73153m0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f73153m0 = r3     // Catch: java.lang.Throwable -> L12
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
            com.apple.android.music.common.R0 r3 = r1.f73077c0
            int r0 = r1.f73078d0
            com.apple.android.music.model.CollectionItemView r1 = r1.f73076b0
            if (r3 == 0) goto Lb
            r3.s(r0, r2, r1)
        Lb:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 219(0xdb, float:3.07E-43)
            r1 = 1
            if (r0 != r5) goto Lf
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.t0(r5)
            return r1
        Lf:
            r0 = 254(0xfe, float:3.56E-43)
            if (r0 != r5) goto L1d
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.v0(r5)
            return r1
        L1d:
            r0 = 13
            if (r0 != r5) goto L2b
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.o0(r5)
            return r1
        L2b:
            r0 = 336(0x150, float:4.71E-43)
            if (r0 != r5) goto L39
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.setPosition(r5)
            return r1
        L39:
            r0 = 45
            if (r0 != r5) goto L43
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            r4.p0(r6)
            return r1
        L43:
            r0 = 233(0xe9, float:3.27E-43)
            if (r0 != r5) goto L51
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.u0(r5)
            return r1
        L51:
            r0 = 92
            if (r0 != r5) goto L5b
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            r4.q0(r6)
            return r1
        L5b:
            r0 = 206(0xce, float:2.89E-43)
            if (r0 != r5) goto L69
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.s0(r5)
            return r1
        L69:
            r0 = 259(0x103, float:3.63E-43)
            if (r0 != r5) goto L73
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.getClass()
            return r1
        L73:
            r0 = 196(0xc4, float:2.75E-43)
            if (r0 != r5) goto L92
            java.lang.Float r6 = (java.lang.Float) r6
            float r5 = r6.floatValue()
            r4.f73083i0 = r5
            monitor-enter(r4)
            long r5 = r4.f73153m0     // Catch: java.lang.Throwable -> L8f
            r2 = 512(0x200, double:2.53E-321)
            long r5 = r5 | r2
            r4.f73153m0 = r5     // Catch: java.lang.Throwable -> L8f
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8f
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L8f:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L8f
            throw r5
        L92:
            r0 = 95
            if (r0 != r5) goto L9c
            com.apple.android.music.common.R0 r6 = (com.apple.android.music.common.R0) r6
            r4.r0(r6)
            return r1
        L9c:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r31 = this;
            r1 = r31
            monitor-enter(r31)
            long r2 = r1.f73153m0     // Catch: java.lang.Throwable -> Lfb
            r4 = 0
            r1.f73153m0 = r4     // Catch: java.lang.Throwable -> Lfb
            monitor-exit(r31)     // Catch: java.lang.Throwable -> Lfb
            boolean r10 = r1.f73080f0
            boolean r14 = r1.f73084j0
            boolean r11 = r1.f73081g0
            int r13 = r1.f73078d0
            q8.w0 r8 = r1.f73082h0
            boolean r12 = r1.f73079e0
            com.apple.android.music.model.CollectionItemView r7 = r1.f73076b0
            boolean r0 = r1.f73085k0
            float r6 = r1.f73083i0
            com.apple.android.music.common.R0 r9 = r1.f73077c0
            r15 = 3327(0xcff, double:1.644E-320)
            long r17 = r2 & r15
            int r17 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            r18 = 2049(0x801, double:1.0123E-320)
            r20 = 2056(0x808, double:1.016E-320)
            r22 = r4
            r4 = 1
            if (r17 == 0) goto L82
            long r24 = r2 & r20
            int r17 = (r24 > r22 ? 1 : (r24 == r22 ? 0 : -1))
            if (r17 == 0) goto L3d
            if (r11 == 0) goto L3a
            r24 = 8192(0x2000, double:4.0474E-320)
        L37:
            long r2 = r2 | r24
            goto L3d
        L3a:
            r24 = 4096(0x1000, double:2.0237E-320)
            goto L37
        L3d:
            long r24 = r2 & r20
            int r17 = (r24 > r22 ? 1 : (r24 == r22 ? 0 : -1))
            r24 = 8
            if (r17 == 0) goto L4a
            if (r11 == 0) goto L4a
            r17 = r24
            goto L4c
        L4a:
            r17 = 0
        L4c:
            long r25 = r2 & r18
            int r25 = (r25 > r22 ? 1 : (r25 == r22 ? 0 : -1))
            if (r25 == 0) goto L7c
            if (r7 == 0) goto L5b
            int r26 = r7.getContentType()
            r5 = r26
            goto L5c
        L5b:
            r5 = 0
        L5c:
            if (r5 != r4) goto L60
            r5 = r4
            goto L61
        L60:
            r5 = 0
        L61:
            if (r25 == 0) goto L6f
            if (r5 == 0) goto L6b
            r27 = 131072(0x20000, double:6.4758E-319)
        L68:
            long r2 = r2 | r27
            goto L6f
        L6b:
            r27 = 65536(0x10000, double:3.2379E-319)
            goto L68
        L6f:
            if (r5 == 0) goto L73
            r24 = 0
        L73:
            r29 = r15
            r15 = r24
            r24 = r29
            r5 = r17
            goto L86
        L7c:
            r24 = r15
            r5 = r17
        L80:
            r15 = 0
            goto L86
        L82:
            r24 = r15
            r5 = 0
            goto L80
        L86:
            r16 = 2560(0xa00, double:1.265E-320)
            long r27 = r2 & r16
            int r27 = (r27 > r22 ? 1 : (r27 == r22 ? 0 : -1))
            if (r27 == 0) goto La9
            r28 = 0
            int r6 = (r6 > r28 ? 1 : (r6 == r28 ? 0 : -1))
            if (r6 != 0) goto L97
            r26 = r4
            goto L99
        L97:
            r26 = 0
        L99:
            if (r27 == 0) goto La6
            if (r26 == 0) goto La3
            r27 = 32768(0x8000, double:1.61895E-319)
        La0:
            long r2 = r2 | r27
            goto La6
        La3:
            r27 = 16384(0x4000, double:8.095E-320)
            goto La0
        La6:
            r6 = r26 ^ 1
            goto Laa
        La9:
            r6 = 0
        Laa:
            long r18 = r2 & r18
            int r18 = (r18 > r22 ? 1 : (r18 == r22 ? 0 : -1))
            if (r18 == 0) goto Lc4
            com.apple.android.music.common.views.CustomTextView r4 = r1.f73072X
            r4.setVisibility(r15)
            q8.w0 r4 = r1.f73082h0
            q8.W2 r4 = r4.p()
            com.apple.android.music.common.views.CustomTextView r15 = r1.f73072X
            r19 = r0
            r0 = 1
            r4.i(r15, r7, r0)
            goto Lc6
        Lc4:
            r19 = r0
        Lc6:
            r26 = 2048(0x800, double:1.012E-320)
            long r26 = r2 & r26
            int r0 = (r26 > r22 ? 1 : (r26 == r22 ? 0 : -1))
            if (r0 == 0) goto Ld5
            com.apple.android.music.common.views.TintableImageView r0 = r1.f73073Y
            U8.b r4 = r1.f73152l0
            r0.setOnClickListener(r4)
        Ld5:
            long r20 = r2 & r20
            int r0 = (r20 > r22 ? 1 : (r20 == r22 ? 0 : -1))
            if (r0 == 0) goto Le0
            com.apple.android.music.common.views.TintableImageView r0 = r1.f73073Y
            r0.setVisibility(r5)
        Le0:
            long r4 = r2 & r16
            int r0 = (r4 > r22 ? 1 : (r4 == r22 ? 0 : -1))
            if (r0 == 0) goto Lec
            com.apple.android.music.common.TrackActionButton r0 = r1.f73075a0
            float r4 = (float) r6
            p338q8.G0.y(r0, r4)
        Lec:
            long r2 = r2 & r24
            int r0 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r0 == 0) goto Lfa
            com.apple.android.music.common.TrackActionButton r6 = r1.f73075a0
            r15 = 1
            r16 = r19
            com.apple.android.music.common.AbstractC3407a.a(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        Lfa:
            return
        Lfb:
            r0 = move-exception
            monitor-exit(r31)     // Catch: java.lang.Throwable -> Lfb
            throw r0
    }

    @Override // p338q8.AbstractC6032nd
    public final void o0(boolean r5) {
            r4 = this;
            r4.f73081g0 = r5
            monitor-enter(r4)
            long r0 = r4.f73153m0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f73153m0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 13
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6032nd
    public final void p0(p338q8.InterfaceC6171w0 r5) {
            r4 = this;
            r4.f73082h0 = r5
            monitor-enter(r4)
            long r0 = r4.f73153m0     // Catch: java.lang.Throwable -> L14
            r2 = 32
            long r0 = r0 | r2
            r4.f73153m0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 45
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6032nd
    public final void q0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f73076b0 = r5
            monitor-enter(r4)
            long r0 = r4.f73153m0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f73153m0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.AbstractC6032nd
    public final void r0(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f73077c0 = r5
            monitor-enter(r4)
            long r0 = r4.f73153m0     // Catch: java.lang.Throwable -> L14
            r2 = 1024(0x400, double:5.06E-321)
            long r0 = r0 | r2
            r4.f73153m0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.AbstractC6032nd
    public final void s0(boolean r5) {
            r4 = this;
            r4.f73085k0 = r5
            monitor-enter(r4)
            long r0 = r4.f73153m0     // Catch: java.lang.Throwable -> L14
            r2 = 128(0x80, double:6.3E-322)
            long r0 = r0 | r2
            r4.f73153m0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 206(0xce, float:2.89E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6032nd
    public final void setPosition(int r5) {
            r4 = this;
            r4.f73078d0 = r5
            monitor-enter(r4)
            long r0 = r4.f73153m0     // Catch: java.lang.Throwable -> L14
            r2 = 16
            long r0 = r0 | r2
            r4.f73153m0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 336(0x150, float:4.71E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6032nd
    public final void t0(boolean r5) {
            r4 = this;
            r4.f73080f0 = r5
            monitor-enter(r4)
            long r0 = r4.f73153m0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f73153m0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 219(0xdb, float:3.07E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // p338q8.AbstractC6032nd
    public final void u0(boolean r5) {
            r4 = this;
            r4.f73079e0 = r5
            monitor-enter(r4)
            long r0 = r4.f73153m0     // Catch: java.lang.Throwable -> L14
            r2 = 64
            long r0 = r0 | r2
            r4.f73153m0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 233(0xe9, float:3.27E-43)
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
            long r0 = r4.f73153m0     // Catch: java.lang.Throwable -> Lc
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

    @Override // p338q8.AbstractC6032nd
    public final void v0(boolean r5) {
            r4 = this;
            r4.f73084j0 = r5
            monitor-enter(r4)
            long r0 = r4.f73153m0     // Catch: java.lang.Throwable -> L14
            r2 = 4
            long r0 = r0 | r2
            r4.f73153m0 = r0     // Catch: java.lang.Throwable -> L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            r5 = 254(0xfe, float:3.56E-43)
            r4.notifyPropertyChanged(r5)
            r4.b0()
            return
        L14:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L14
            throw r5
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 2048(0x800, double:1.012E-320)
            r2.f73153m0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
