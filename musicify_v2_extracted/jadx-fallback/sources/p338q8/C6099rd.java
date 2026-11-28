package p338q8;

/* JADX INFO: renamed from: q8.rd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6099rd extends p338q8.AbstractC6083qd {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f73388i0 = null;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final p338q8.AbstractC5897fd f73389g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public long f73390h0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 2
            r0.<init>(r1)
            p338q8.C6099rd.f73388i0 = r0
            java.lang.String r1 = "small_list_d_item"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 1
            int[] r2 = new int[]{r2}
            r3 = 2131560253(0x7f0d073d, float:1.8745873E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    public C6099rd(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C6099rd.f73388i0
            r1 = 2
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r0, r2)
            r1 = 1
            r5.<init>(r6, r7, r1)
            r3 = -1
            r5.f73390h0 = r3
            r6 = r0[r1]
            q8.fd r6 = (p338q8.AbstractC5897fd) r6
            r5.f73389g0 = r6
            if (r6 == 0) goto L1a
            r6.l = r5
        L1a:
            r6 = 0
            r6 = r0[r6]
            android.widget.FrameLayout r6 = (android.widget.FrameLayout) r6
            r6.setTag(r2)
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
            long r3 = r2.f73390h0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r3 = r3 | r0
            r2.f73390h0 = r3     // Catch: java.lang.Throwable -> L12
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
            r5.f73309b0 = r6
            monitor-enter(r5)
            long r6 = r5.f73390h0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f73390h0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 254(0xfe, float:3.56E-43)
            if (r1 != r6) goto L3f
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f73312e0 = r6
            monitor-enter(r5)
            long r6 = r5.f73390h0     // Catch: java.lang.Throwable -> L3c
            r2 = 4
            long r6 = r6 | r2
            r5.f73390h0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r1 = 13
            if (r1 != r6) goto L5e
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f73310c0 = r6
            monitor-enter(r5)
            long r6 = r5.f73390h0     // Catch: java.lang.Throwable -> L5b
            r2 = 8
            long r6 = r6 | r2
            r5.f73390h0 = r6     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L5b:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            throw r6
        L5e:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L7d
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f73307Z = r6
            monitor-enter(r5)
            long r6 = r5.f73390h0     // Catch: java.lang.Throwable -> L7a
            r2 = 16
            long r6 = r6 | r2
            r5.f73390h0 = r6     // Catch: java.lang.Throwable -> L7a
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7a
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L7a:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7a
            throw r6
        L7d:
            r1 = 37
            if (r1 != r6) goto L87
            java.lang.Integer r7 = (java.lang.Integer) r7
            r7.getClass()
            return r0
        L87:
            r1 = 95
            if (r1 != r6) goto La2
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f73306Y = r7
            monitor-enter(r5)
            long r6 = r5.f73390h0     // Catch: java.lang.Throwable -> L9f
            r2 = 64
            long r6 = r6 | r2
            r5.f73390h0 = r6     // Catch: java.lang.Throwable -> L9f
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L9f
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L9f:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L9f
            throw r6
        La2:
            r1 = 45
            if (r1 != r6) goto Lbd
            q8.w0 r7 = (p338q8.InterfaceC6171w0) r7
            r5.f73311d0 = r7
            monitor-enter(r5)
            long r6 = r5.f73390h0     // Catch: java.lang.Throwable -> Lba
            r2 = 128(0x80, double:6.3E-322)
            long r6 = r6 | r2
            r5.f73390h0 = r6     // Catch: java.lang.Throwable -> Lba
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lba
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        Lba:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lba
            throw r6
        Lbd:
            r1 = 233(0xe9, float:3.27E-43)
            if (r1 != r6) goto Ldc
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f73308a0 = r6
            monitor-enter(r5)
            long r6 = r5.f73390h0     // Catch: java.lang.Throwable -> Ld9
            r2 = 256(0x100, double:1.265E-321)
            long r6 = r6 | r2
            r5.f73390h0 = r6     // Catch: java.lang.Throwable -> Ld9
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Ld9
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        Ld9:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Ld9
            throw r6
        Ldc:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto Lfb
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f73305X = r7
            monitor-enter(r5)
            long r6 = r5.f73390h0     // Catch: java.lang.Throwable -> Lf8
            r3 = 1
            long r6 = r6 | r3
            r5.f73390h0 = r6     // Catch: java.lang.Throwable -> Lf8
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lf8
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        Lf8:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lf8
            throw r6
        Lfb:
            r2 = 206(0xce, float:2.89E-43)
            if (r2 != r6) goto L11a
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f73313f0 = r6
            monitor-enter(r5)
            long r6 = r5.f73390h0     // Catch: java.lang.Throwable -> L117
            r3 = 512(0x200, double:2.53E-321)
            long r6 = r6 | r3
            r5.f73390h0 = r6     // Catch: java.lang.Throwable -> L117
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L117
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L117:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L117
            throw r6
        L11a:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r25 = this;
            r1 = r25
            monitor-enter(r25)
            long r2 = r1.f73390h0     // Catch: java.lang.Throwable -> Lbe
            r4 = 0
            r1.f73390h0 = r4     // Catch: java.lang.Throwable -> Lbe
            monitor-exit(r25)     // Catch: java.lang.Throwable -> Lbe
            boolean r0 = r1.f73309b0
            boolean r6 = r1.f73312e0
            boolean r7 = r1.f73310c0
            int r8 = r1.f73307Z
            com.apple.android.music.common.R0 r9 = r1.f73306Y
            q8.w0 r10 = r1.f73311d0
            boolean r11 = r1.f73308a0
            com.apple.android.music.model.CollectionItemView r12 = r1.f73305X
            boolean r13 = r1.f73313f0
            r14 = 1026(0x402, double:5.07E-321)
            long r14 = r14 & r2
            int r14 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r15 = 1028(0x404, double:5.08E-321)
            long r15 = r15 & r2
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r16 = 1032(0x408, double:5.1E-321)
            long r16 = r2 & r16
            int r16 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            r17 = 1040(0x410, double:5.14E-321)
            long r17 = r2 & r17
            int r17 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            r18 = 1088(0x440, double:5.375E-321)
            long r18 = r2 & r18
            int r18 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            r19 = 1152(0x480, double:5.69E-321)
            long r19 = r2 & r19
            int r19 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            r20 = 1280(0x500, double:6.324E-321)
            long r20 = r2 & r20
            int r20 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            r21 = 1025(0x401, double:5.064E-321)
            long r21 = r2 & r21
            int r21 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            r22 = 1536(0x600, double:7.59E-321)
            long r22 = r2 & r22
            int r22 = (r22 > r4 ? 1 : (r22 == r4 ? 0 : -1))
            r23 = r4
            if (r16 == 0) goto L59
            q8.fd r4 = r1.f73389g0
            r4.o0(r7)
        L59:
            r4 = 1024(0x400, double:5.06E-321)
            long r2 = r2 & r4
            int r2 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
            if (r2 == 0) goto L80
            q8.fd r2 = r1.f73389g0
            android.view.View r3 = r1.f30564d
            r4 = 2131099698(0x7f060032, float:1.7811757E38)
            int r3 = androidx.databinding.ViewDataBinding.p(r3, r4)
            r2.p0(r3)
            q8.fd r2 = r1.f73389g0
            android.view.View r3 = r1.f30564d
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2131166147(0x7f0703c3, float:1.7946531E38)
            float r3 = r3.getDimension(r4)
            r2.t0(r3)
        L80:
            if (r19 == 0) goto L87
            q8.fd r2 = r1.f73389g0
            r2.q0(r10)
        L87:
            if (r21 == 0) goto L8e
            q8.fd r2 = r1.f73389g0
            r2.r0(r12)
        L8e:
            if (r18 == 0) goto L95
            q8.fd r2 = r1.f73389g0
            r2.s0(r9)
        L95:
            if (r14 == 0) goto L9c
            q8.fd r2 = r1.f73389g0
            r2.v0(r0)
        L9c:
            if (r20 == 0) goto La3
            q8.fd r0 = r1.f73389g0
            r0.w0(r11)
        La3:
            if (r22 == 0) goto Laa
            q8.fd r0 = r1.f73389g0
            r0.u0(r13)
        Laa:
            if (r15 == 0) goto Lb1
            q8.fd r0 = r1.f73389g0
            r0.x0(r6)
        Lb1:
            if (r17 == 0) goto Lb8
            q8.fd r0 = r1.f73389g0
            r0.setPosition(r8)
        Lb8:
            q8.fd r0 = r1.f73389g0
            r0.m()
            return
        Lbe:
            r0 = move-exception
            monitor-exit(r25)     // Catch: java.lang.Throwable -> Lbe
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f73390h0     // Catch: java.lang.Throwable -> Lc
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
            q8.fd r4 = r4.f73389g0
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
            r0 = 1024(0x400, double:5.06E-321)
            r2.f73390h0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.fd r0 = r2.f73389g0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
