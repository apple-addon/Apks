package p338q8;

/* JADX INFO: renamed from: q8.fe, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5898fe extends p338q8.AbstractC6213y8 implements U8.c.a, U8.b.a {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72374l0 = null;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final android.widget.FrameLayout f72375f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f72376g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final U8.c f72377h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final U8.b f72378i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final U8.b f72379j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f72380k0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5898fe.f72374l0 = r0
            r1 = 2131363376(0x7f0a0630, float:1.834656E38)
            r2 = 7
            r0.put(r1, r2)
            return
    }

    public C5898fe(androidx.databinding.f r14, android.view.View r15) {
            r13 = this;
            android.util.SparseIntArray r0 = p338q8.C5898fe.f72374l0
            r1 = 8
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r14, r15, r1, r2, r0)
            r1 = 3
            r3 = r0[r1]
            r9 = r3
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r3 = 5
            r3 = r0[r3]
            r10 = r3
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r3 = 4
            r3 = r0[r3]
            r11 = r3
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r3 = 7
            r3 = r0[r3]
            android.widget.FrameLayout r3 = (android.widget.FrameLayout) r3
            r3 = 2
            r4 = r0[r3]
            r6 = r4
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            r12 = 1
            r4 = r0[r12]
            r8 = r4
            com.apple.android.music.common.CustomImageView r8 = (com.apple.android.music.common.CustomImageView) r8
            r4 = r13
            r7 = r14
            r5 = r15
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r13 = -1
            r4.f72380k0 = r13
            java.lang.Class<q8.w0> r13 = p338q8.InterfaceC6171w0.class
            r4.k(r13)
            android.view.View r13 = r4.f73940a0
            com.apple.android.music.common.views.CustomTextView r13 = (com.apple.android.music.common.views.CustomTextView) r13
            r13.setTag(r2)
            android.view.View r13 = r4.f73939Z
            com.apple.android.music.common.views.CustomTextView r13 = (com.apple.android.music.common.views.CustomTextView) r13
            r13.setTag(r2)
            android.view.View r13 = r4.f73941b0
            com.apple.android.music.common.views.CustomTextView r13 = (com.apple.android.music.common.views.CustomTextView) r13
            r13.setTag(r2)
            android.view.View r13 = r4.f73942c0
            android.widget.ImageView r13 = (android.widget.ImageView) r13
            r13.setTag(r2)
            android.view.View r13 = r4.f73943d0
            com.apple.android.music.common.CustomImageView r13 = (com.apple.android.music.common.CustomImageView) r13
            r13.setTag(r2)
            r13 = 0
            r13 = r0[r13]
            android.widget.FrameLayout r13 = (android.widget.FrameLayout) r13
            r4.f72375f0 = r13
            r13.setTag(r2)
            r13 = 6
            r13 = r0[r13]
            com.apple.android.music.common.views.CustomTextView r13 = (com.apple.android.music.common.views.CustomTextView) r13
            r4.f72376g0 = r13
            r13.setTag(r2)
            r13 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r13, r4)
            U8.c r13 = new U8.c
            r13.<init>(r4, r3)
            r4.f72377h0 = r13
            U8.b r13 = new U8.b
            r13.<init>(r4, r1)
            r4.f72378i0 = r13
            U8.b r13 = new U8.b
            r13.<init>(r4, r12)
            r4.f72379j0 = r13
            r4.x()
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
            long r4 = r2.f72380k0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f72380k0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 190(0xbe, float:2.66E-43)
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f72380k0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f72380k0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 370(0x172, float:5.18E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f72380k0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f72380k0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L48
            monitor-enter(r2)
            long r4 = r2.f72380k0     // Catch: java.lang.Throwable -> L45
            r0 = 32
            long r4 = r4 | r0
            r2.f72380k0 = r4     // Catch: java.lang.Throwable -> L45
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
            r0 = 1
            if (r3 == r0) goto L11
            r0 = 3
            if (r3 == r0) goto L7
            goto L1c
        L7:
            com.apple.android.music.common.R0 r3 = r1.f73937X
            com.apple.android.music.model.CollectionItemView r1 = r1.f73944e0
            if (r3 == 0) goto L1c
            r3.b(r2, r1)
            return
        L11:
            com.apple.android.music.common.R0 r3 = r1.f73937X
            int r0 = r1.f73938Y
            com.apple.android.music.model.CollectionItemView r1 = r1.f73944e0
            if (r3 == 0) goto L1c
            r3.z(r0, r2, r1)
        L1c:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f73937X
            int r1 = r2.f73938Y
            com.apple.android.music.model.CollectionItemView r2 = r2.f73944e0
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
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L20
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f73938Y = r6
            monitor-enter(r5)
            long r6 = r5.f72380k0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f72380k0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L3f
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f73944e0 = r7
            monitor-enter(r5)
            long r6 = r5.f72380k0     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            long r6 = r6 | r3
            r5.f72380k0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r2 = 95
            if (r2 != r6) goto L5a
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f73937X = r7
            monitor-enter(r5)
            long r6 = r5.f72380k0     // Catch: java.lang.Throwable -> L57
            r3 = 4
            long r6 = r6 | r3
            r5.f72380k0 = r6     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L57:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r6
        L5a:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r35 = this;
            r1 = r35
            monitor-enter(r35)
            long r2 = r1.f72380k0     // Catch: java.lang.Throwable -> L17d
            r4 = 0
            r1.f72380k0 = r4     // Catch: java.lang.Throwable -> L17d
            monitor-exit(r35)     // Catch: java.lang.Throwable -> L17d
            com.apple.android.music.model.CollectionItemView r0 = r1.f73944e0
            r6 = 121(0x79, double:6.0E-322)
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 65
            r9 = 73
            r11 = 97
            r13 = 81
            r15 = 0
            r16 = 0
            r17 = 0
            if (r6 == 0) goto Ld4
            long r18 = r2 & r13
            int r6 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            r18 = 1
            if (r6 == 0) goto L63
            if (r0 == 0) goto L2f
            java.lang.String r19 = r0.getSecondarySubTitle()
            goto L31
        L2f:
            r19 = r15
        L31:
            if (r19 != 0) goto L36
            r20 = r18
            goto L38
        L36:
            r20 = r16
        L38:
            if (r19 == 0) goto L3d
            r21 = r18
            goto L3f
        L3d:
            r21 = r16
        L3f:
            if (r6 == 0) goto L4b
            if (r20 == 0) goto L48
            r22 = 1024(0x400, double:5.06E-321)
        L45:
            long r2 = r2 | r22
            goto L4b
        L48:
            r22 = 512(0x200, double:2.53E-321)
            goto L45
        L4b:
            long r22 = r2 & r13
            int r6 = (r22 > r4 ? 1 : (r22 == r4 ? 0 : -1))
            if (r6 == 0) goto L5b
            if (r21 == 0) goto L58
            r22 = 256(0x100, double:1.265E-321)
        L55:
            long r2 = r2 | r22
            goto L5b
        L58:
            r22 = 128(0x80, double:6.3E-322)
            goto L55
        L5b:
            if (r21 == 0) goto L60
            r6 = r16
            goto L69
        L60:
            r6 = 8
            goto L69
        L63:
            r19 = r15
            r6 = r16
            r20 = r6
        L69:
            long r21 = r2 & r11
            int r21 = (r21 > r4 ? 1 : (r21 == r4 ? 0 : -1))
            if (r21 == 0) goto L76
            if (r0 == 0) goto L76
            java.lang.String r21 = r0.getTitle()
            goto L78
        L76:
            r21 = r15
        L78:
            long r22 = r2 & r9
            int r22 = (r22 > r4 ? 1 : (r22 == r4 ? 0 : -1))
            if (r22 == 0) goto L85
            if (r0 == 0) goto L85
            java.lang.String r22 = r0.getImageUrl()
            goto L87
        L85:
            r22 = r15
        L87:
            long r23 = r2 & r7
            int r23 = (r23 > r4 ? 1 : (r23 == r4 ? 0 : -1))
            if (r23 == 0) goto Lbf
            if (r0 == 0) goto L98
            float r17 = r0.getImageAspectRatio()
            java.lang.String r24 = r0.getSubTitle()
            goto L9a
        L98:
            r24 = r15
        L9a:
            if (r24 != 0) goto L9e
            r16 = r18
        L9e:
            if (r23 == 0) goto La6
            if (r16 == 0) goto Lbc
            r25 = 4096(0x1000, double:2.0237E-320)
        La4:
            long r2 = r2 | r25
        La6:
            r33 = r4
            r5 = r17
            r17 = r33
            r4 = r6
            r6 = r16
            r16 = r20
            r33 = r7
            r7 = r21
            r20 = r33
            r8 = r24
            r24 = r22
            goto Le5
        Lbc:
            r25 = 2048(0x800, double:1.012E-320)
            goto La4
        Lbf:
            r33 = r4
            r5 = r17
            r17 = r33
            r4 = r6
            r6 = r16
            r16 = r20
            r24 = r22
            r33 = r7
            r8 = r15
            r7 = r21
            r20 = r33
            goto Le5
        Ld4:
            r19 = r4
            r5 = r17
            r17 = r19
            r20 = r7
            r7 = r15
            r8 = r7
            r19 = r8
            r24 = r19
            r4 = r16
            r6 = r4
        Le5:
            long r13 = r13 & r2
            int r13 = (r13 > r17 ? 1 : (r13 == r17 ? 0 : -1))
            if (r13 == 0) goto Lf3
            if (r16 == 0) goto Lee
            java.lang.String r19 = ""
        Lee:
            android.text.Spanned r14 = android.text.Html.fromHtml(r19)
            goto Lf4
        Lf3:
            r14 = r15
        Lf4:
            long r19 = r2 & r20
            int r16 = (r19 > r17 ? 1 : (r19 == r17 ? 0 : -1))
            if (r16 == 0) goto L102
            if (r6 == 0) goto Lfe
            java.lang.String r8 = ""
        Lfe:
            android.text.Spanned r15 = android.text.Html.fromHtml(r8)
        L102:
            if (r13 == 0) goto L112
            android.view.View r6 = r1.f73940a0
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            I2.e.a(r6, r14)
            android.view.View r6 = r1.f73940a0
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r6.setVisibility(r4)
        L112:
            if (r16 == 0) goto L12d
            android.view.View r4 = r1.f73939Z
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            I2.e.a(r4, r15)
            android.view.View r4 = r1.f73943d0
            com.apple.android.music.common.CustomImageView r4 = (com.apple.android.music.common.CustomImageView) r4
            r4.setAspectRatio(r5)
            androidx.databinding.f r4 = r1.f30570k
            q8.W2 r4 = r4.p()
            com.apple.android.music.common.views.CustomTextView r5 = r1.f72376g0
            r4.E(r5, r0)
        L12d:
            long r4 = r2 & r11
            int r0 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r0 == 0) goto L13a
            android.view.View r0 = r1.f73941b0
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            I2.e.a(r0, r7)
        L13a:
            r4 = 64
            long r4 = r4 & r2
            int r0 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r0 == 0) goto L158
            android.view.View r0 = r1.f73942c0
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            U8.b r4 = r1.f72378i0
            r0.setOnClickListener(r4)
            android.widget.FrameLayout r0 = r1.f72375f0
            U8.b r4 = r1.f72379j0
            r0.setOnClickListener(r4)
            android.widget.FrameLayout r0 = r1.f72375f0
            U8.c r4 = r1.f72377h0
            r0.setOnLongClickListener(r4)
        L158:
            long r2 = r2 & r9
            int r0 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r0 == 0) goto L17c
            androidx.databinding.f r0 = r1.f30570k
            r22 = r0
            q8.w0 r22 = (p338q8.InterfaceC6171w0) r22
            android.view.View r0 = r1.f73943d0
            r23 = r0
            com.apple.android.music.common.CustomImageView r23 = (com.apple.android.music.common.CustomImageView) r23
            j7.a r26 = p199j7.a.SPECIFIC_RECTANGLE
            r29 = 0
            r30 = 0
            r25 = 0
            r27 = 0
            r28 = 0
            r31 = 0
            r32 = 0
            p338q8.G0.m(r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
        L17c:
            return
        L17d:
            r0 = move-exception
            monitor-exit(r35)     // Catch: java.lang.Throwable -> L17d
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72380k0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 64
            r2.f72380k0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
