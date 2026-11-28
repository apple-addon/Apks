package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Od extends p338q8.Nd implements U8.b.a, U8.c.a {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70760m0 = null;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final android.widget.FrameLayout f70761h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70762i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final U8.b f70763j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final U8.c f70764k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f70765l0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.Od.f70760m0 = r0
            r1 = 2131363575(0x7f0a06f7, float:1.8346963E38)
            r2 = 1
            r0.put(r1, r2)
            r1 = 2131362572(0x7f0a030c, float:1.8344928E38)
            r2 = 4
            r0.put(r1, r2)
            r1 = 2131364549(0x7f0a0ac5, float:1.8348938E38)
            r2 = 5
            r0.put(r1, r2)
            return
    }

    public Od(androidx.databinding.f r10, android.view.View r11) {
            r9 = this;
            android.util.SparseIntArray r0 = p338q8.Od.f70760m0
            r1 = 6
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r10, r11, r1, r2, r0)
            r1 = 4
            r1 = r0[r1]
            r6 = r1
            android.view.View r6 = (android.view.View) r6
            androidx.databinding.p r7 = new androidx.databinding.p
            r1 = 1
            r3 = r0[r1]
            android.view.ViewStub r3 = (android.view.ViewStub) r3
            r7.<init>(r3)
            r3 = 3
            r3 = r0[r3]
            r8 = r3
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r3 = 5
            r3 = r0[r3]
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            r3 = r9
            r4 = r10
            r5 = r11
            r3.<init>(r4, r5, r6, r7, r8)
            r9 = -1
            r3.f70765l0 = r9
            java.lang.Class<q8.w0> r9 = p338q8.InterfaceC6171w0.class
            r3.k(r9)
            androidx.databinding.p r9 = r3.f70664Y
            r9.f30598e = r3
            com.apple.android.music.common.views.CustomTextView r9 = r3.f70665Z
            r9.setTag(r2)
            r9 = 0
            r9 = r0[r9]
            android.widget.FrameLayout r9 = (android.widget.FrameLayout) r9
            r3.f70761h0 = r9
            r9.setTag(r2)
            r9 = 2
            r10 = r0[r9]
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r3.f70762i0 = r10
            r10.setTag(r2)
            r10 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r10, r3)
            U8.b r10 = new U8.b
            r10.<init>(r3, r9)
            r3.f70763j0 = r10
            U8.c r9 = new U8.c
            r9.<init>(r3, r1)
            r3.f70764k0 = r9
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L48
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f70765l0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70765l0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f70765l0     // Catch: java.lang.Throwable -> L23
            r0 = 128(0x80, double:6.3E-322)
            long r4 = r4 | r0
            r2.f70765l0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 137(0x89, float:1.92E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f70765l0     // Catch: java.lang.Throwable -> L34
            r0 = 256(0x100, double:1.265E-321)
            long r4 = r4 | r0
            r2.f70765l0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r5 = 370(0x172, float:5.18E-43)
            if (r4 != r5) goto L48
            monitor-enter(r2)
            long r4 = r2.f70765l0     // Catch: java.lang.Throwable -> L45
            r0 = 512(0x200, double:2.53E-321)
            long r4 = r4 | r0
            r2.f70765l0 = r4     // Catch: java.lang.Throwable -> L45
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            return r3
        L45:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            throw r3
        L48:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            com.apple.android.music.common.R0 r3 = r1.f70667b0
            int r0 = r1.f70668c0
            com.apple.android.music.model.CollectionItemView r1 = r1.f70666a0
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f70667b0
            int r1 = r2.f70668c0
            com.apple.android.music.model.CollectionItemView r2 = r2.f70666a0
            if (r0 == 0) goto Ld
            boolean r2 = r0.s(r1, r3, r2)
            return r2
        Ld:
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
            r5.f70670e0 = r6
            monitor-enter(r5)
            long r6 = r5.f70765l0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f70765l0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L3f
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f70668c0 = r6
            monitor-enter(r5)
            long r6 = r5.f70765l0     // Catch: java.lang.Throwable -> L3c
            r2 = 4
            long r6 = r6 | r2
            r5.f70765l0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r1 = 45
            if (r1 != r6) goto L48
            q8.w0 r7 = (p338q8.InterfaceC6171w0) r7
            r5.f70671f0 = r7
            return r0
        L48:
            r1 = 233(0xe9, float:3.27E-43)
            if (r1 != r6) goto L67
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f70669d0 = r6
            monitor-enter(r5)
            long r6 = r5.f70765l0     // Catch: java.lang.Throwable -> L64
            r2 = 16
            long r6 = r6 | r2
            r5.f70765l0 = r6     // Catch: java.lang.Throwable -> L64
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L64
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L64:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L64
            throw r6
        L67:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L86
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f70666a0 = r7
            monitor-enter(r5)
            long r6 = r5.f70765l0     // Catch: java.lang.Throwable -> L83
            r3 = 1
            long r6 = r6 | r3
            r5.f70765l0 = r6     // Catch: java.lang.Throwable -> L83
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L83
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L83:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L83
            throw r6
        L86:
            r2 = 206(0xce, float:2.89E-43)
            if (r2 != r6) goto La5
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f70672g0 = r6
            monitor-enter(r5)
            long r6 = r5.f70765l0     // Catch: java.lang.Throwable -> La2
            r3 = 32
            long r6 = r6 | r3
            r5.f70765l0 = r6     // Catch: java.lang.Throwable -> La2
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La2
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        La2:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> La2
            throw r6
        La5:
            r2 = 95
            if (r2 != r6) goto Lc0
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f70667b0 = r7
            monitor-enter(r5)
            long r6 = r5.f70765l0     // Catch: java.lang.Throwable -> Lbd
            r3 = 64
            long r6 = r6 | r3
            r5.f70765l0 = r6     // Catch: java.lang.Throwable -> Lbd
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lbd
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        Lbd:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> Lbd
            throw r6
        Lc0:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r33 = this;
            r1 = r33
            monitor-enter(r33)
            long r2 = r1.f70765l0     // Catch: java.lang.Throwable -> L1c9
            r4 = 0
            r1.f70765l0 = r4     // Catch: java.lang.Throwable -> L1c9
            monitor-exit(r33)     // Catch: java.lang.Throwable -> L1c9
            boolean r0 = r1.f70670e0
            int r6 = r1.f70668c0
            boolean r7 = r1.f70669d0
            com.apple.android.music.model.CollectionItemView r8 = r1.f70666a0
            boolean r9 = r1.f70672g0
            com.apple.android.music.common.R0 r10 = r1.f70667b0
            r11 = 1026(0x402, double:5.07E-321)
            long r13 = r2 & r11
            int r13 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            r14 = 0
            if (r13 == 0) goto L30
            if (r13 == 0) goto L2a
            if (r0 == 0) goto L27
            r15 = 4096(0x1000, double:2.0237E-320)
        L25:
            long r2 = r2 | r15
            goto L2a
        L27:
            r15 = 2048(0x800, double:1.012E-320)
            goto L25
        L2a:
            if (r0 == 0) goto L2d
            goto L30
        L2d:
            r13 = 8
            goto L31
        L30:
            r13 = r14
        L31:
            r15 = 1028(0x404, double:5.08E-321)
            long r15 = r15 & r2
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r16 = 1040(0x410, double:5.14E-321)
            long r16 = r2 & r16
            int r16 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            r17 = 1921(0x781, double:9.49E-321)
            long r17 = r2 & r17
            int r17 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            r18 = 1409(0x581, double:6.96E-321)
            r20 = 1537(0x601, double:7.594E-321)
            r22 = 1025(0x401, double:5.064E-321)
            r24 = 0
            if (r17 == 0) goto L9c
            long r25 = r2 & r22
            int r17 = (r25 > r4 ? 1 : (r25 == r4 ? 0 : -1))
            if (r17 == 0) goto L67
            int r17 = p338q8.I8.I(r8)
            r25 = r4
            android.view.View r4 = r1.f30564d
            android.content.Context r4 = r4.getContext()
            android.graphics.drawable.Drawable r4 = p338q8.I8.H(r4, r8)
            boolean r5 = p338q8.I8.J(r8)
            goto L6e
        L67:
            r25 = r4
            r5 = r14
            r17 = r5
            r4 = r24
        L6e:
            long r27 = r2 & r20
            int r27 = (r27 > r25 ? 1 : (r27 == r25 ? 0 : -1))
            if (r27 == 0) goto L7b
            if (r8 == 0) goto L7b
            java.lang.String r27 = r8.getSecondarySubTitle()
            goto L7d
        L7b:
            r27 = r24
        L7d:
            long r28 = r2 & r18
            int r28 = (r28 > r25 ? 1 : (r28 == r25 ? 0 : -1))
            if (r28 == 0) goto L8d
            if (r8 == 0) goto L8d
            boolean r14 = r8.isExplicit()
            java.lang.String r24 = r8.getTitle()
        L8d:
            r31 = r11
            r12 = r27
            r27 = r31
            r11 = r4
            r4 = r14
            r14 = r17
            r17 = r0
            r0 = r24
            goto La8
        L9c:
            r25 = r4
            r17 = r0
            r27 = r11
            r4 = r14
            r5 = r4
            r0 = r24
            r11 = r0
            r12 = r11
        La8:
            r29 = 1056(0x420, double:5.217E-321)
            long r29 = r2 & r29
            int r24 = (r29 > r25 ? 1 : (r29 == r25 ? 0 : -1))
            r29 = 1088(0x440, double:5.375E-321)
            long r29 = r2 & r29
            int r29 = (r29 > r25 ? 1 : (r29 == r25 ? 0 : -1))
            long r22 = r2 & r22
            int r22 = (r22 > r25 ? 1 : (r22 == r25 ? 0 : -1))
            if (r22 == 0) goto Lf4
            r22 = r2
            androidx.databinding.p r2 = r1.f70664Y
            boolean r2 = r2.a()
            if (r2 == 0) goto Lcd
            androidx.databinding.p r2 = r1.f70664Y
            androidx.databinding.ViewDataBinding r2 = r2.f30595b
            r3 = 75
            r2.j0(r3, r8)
        Lcd:
            android.widget.FrameLayout r2 = r1.f70761h0
            r2.setForeground(r11)
            android.widget.FrameLayout r2 = r1.f70761h0
            U8.b r3 = r1.f70763j0
            I2.f.b(r2, r3, r5)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70762i0
            r2.setMaxLines(r14)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70762i0
            p338q8.G0.w(r2, r8)
            q8.w0 r2 = r1.f70671f0
            q8.W2 r2 = r2.p()
            com.apple.android.music.common.views.CustomTextView r3 = r1.f70762i0
            r2.s(r3, r8)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70762i0
            p338q8.G0.t(r2, r8)
            goto Lf6
        Lf4:
            r22 = r2
        Lf6:
            if (r29 == 0) goto L109
            androidx.databinding.p r2 = r1.f70664Y
            boolean r2 = r2.a()
            if (r2 == 0) goto L109
            androidx.databinding.p r2 = r1.f70664Y
            androidx.databinding.ViewDataBinding r2 = r2.f30595b
            r3 = 95
            r2.j0(r3, r10)
        L109:
            long r2 = r22 & r27
            int r2 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r2 == 0) goto L148
            androidx.databinding.p r2 = r1.f70664Y
            boolean r2 = r2.a()
            if (r2 == 0) goto L124
            androidx.databinding.p r2 = r1.f70664Y
            androidx.databinding.ViewDataBinding r2 = r2.f30595b
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r17)
            r5 = 219(0xdb, float:3.07E-43)
            r2.j0(r5, r3)
        L124:
            androidx.databinding.p r2 = r1.f70664Y
            boolean r2 = r2.a()
            if (r2 == 0) goto L139
            androidx.databinding.p r2 = r1.f70664Y
            androidx.databinding.ViewDataBinding r2 = r2.f30595b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r13)
            r5 = 77
            r2.j0(r5, r3)
        L139:
            androidx.databinding.p r2 = r1.f70664Y
            boolean r2 = r2.a()
            if (r2 != 0) goto L148
            androidx.databinding.p r2 = r1.f70664Y
            android.view.ViewStub r2 = r2.f30594a
            r2.setVisibility(r13)
        L148:
            if (r15 == 0) goto L15f
            androidx.databinding.p r2 = r1.f70664Y
            boolean r2 = r2.a()
            if (r2 == 0) goto L15f
            androidx.databinding.p r2 = r1.f70664Y
            androidx.databinding.ViewDataBinding r2 = r2.f30595b
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            r5 = 76
            r2.j0(r5, r3)
        L15f:
            if (r24 == 0) goto L176
            androidx.databinding.p r2 = r1.f70664Y
            boolean r2 = r2.a()
            if (r2 == 0) goto L176
            androidx.databinding.p r2 = r1.f70664Y
            androidx.databinding.ViewDataBinding r2 = r2.f30595b
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r9)
            r5 = 206(0xce, float:2.89E-43)
            r2.j0(r5, r3)
        L176:
            if (r16 == 0) goto L18d
            androidx.databinding.p r2 = r1.f70664Y
            boolean r2 = r2.a()
            if (r2 == 0) goto L18d
            androidx.databinding.p r2 = r1.f70664Y
            androidx.databinding.ViewDataBinding r2 = r2.f30595b
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r7)
            r5 = 233(0xe9, float:3.27E-43)
            r2.j0(r5, r3)
        L18d:
            long r2 = r22 & r20
            int r2 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r2 == 0) goto L198
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70665Z
            I2.e.a(r2, r12)
        L198:
            r2 = 1024(0x400, double:5.06E-321)
            long r2 = r22 & r2
            int r2 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r2 == 0) goto L1a7
            android.widget.FrameLayout r2 = r1.f70761h0
            U8.c r3 = r1.f70764k0
            r2.setOnLongClickListener(r3)
        L1a7:
            r2 = 1153(0x481, double:5.697E-321)
            long r2 = r22 & r2
            int r2 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r2 == 0) goto L1b4
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70762i0
            I2.e.a(r2, r0)
        L1b4:
            long r2 = r22 & r18
            int r2 = (r2 > r25 ? 1 : (r2 == r25 ? 0 : -1))
            if (r2 == 0) goto L1bf
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70762i0
            p338q8.T1.b(r2, r4, r0)
        L1bf:
            androidx.databinding.p r0 = r1.f70664Y
            androidx.databinding.ViewDataBinding r0 = r0.f30595b
            if (r0 == 0) goto L1c8
            r0.m()
        L1c8:
            return
        L1c9:
            r0 = move-exception
            monitor-exit(r33)     // Catch: java.lang.Throwable -> L1c9
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70765l0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 1024(0x400, double:5.06E-321)
            r2.f70765l0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
