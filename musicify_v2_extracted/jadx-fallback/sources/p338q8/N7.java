package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N7 extends p338q8.M7 implements U8.b.a, U8.c.a {

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final android.util.SparseIntArray f70649k0 = null;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final androidx.constraintlayout.widget.ConstraintLayout f70650g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final U8.b f70651h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final U8.c f70652i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f70653j0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.N7.f70649k0 = r0
            r1 = 2131364607(0x7f0a0aff, float:1.8349056E38)
            r2 = 7
            r0.put(r1, r2)
            r1 = 2131362144(0x7f0a0160, float:1.834406E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131363420(0x7f0a065c, float:1.8346648E38)
            r2 = 9
            r0.put(r1, r2)
            r1 = 2131363460(0x7f0a0684, float:1.834673E38)
            r2 = 10
            r0.put(r1, r2)
            return
    }

    public N7(androidx.databinding.f r14, android.view.View r15) {
            r13 = this;
            android.util.SparseIntArray r0 = p338q8.N7.f70649k0
            r1 = 11
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r14, r15, r1, r2, r0)
            r1 = 8
            r1 = r0[r1]
            androidx.constraintlayout.widget.Guideline r1 = (androidx.constraintlayout.widget.Guideline) r1
            r1 = 2
            r3 = r0[r1]
            r9 = r3
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r3 = 4
            r3 = r0[r3]
            r10 = r3
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r3 = 6
            r3 = r0[r3]
            r6 = r3
            android.view.View r6 = (android.view.View) r6
            r3 = 9
            r3 = r0[r3]
            android.widget.Space r3 = (android.widget.Space) r3
            r3 = 10
            r3 = r0[r3]
            android.widget.Space r3 = (android.widget.Space) r3
            r3 = 1
            r4 = r0[r3]
            r8 = r4
            com.apple.android.music.common.CustomImageView r8 = (com.apple.android.music.common.CustomImageView) r8
            r4 = 5
            r4 = r0[r4]
            r11 = r4
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r4 = 3
            r4 = r0[r4]
            r12 = r4
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r4 = 7
            r4 = r0[r4]
            androidx.constraintlayout.widget.Guideline r4 = (androidx.constraintlayout.widget.Guideline) r4
            r4 = r13
            r7 = r14
            r5 = r15
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            r13 = -1
            r4.f70653j0 = r13
            java.lang.Class<q8.w0> r13 = p338q8.InterfaceC6171w0.class
            r4.k(r13)
            com.apple.android.music.common.views.CustomTextView r13 = r4.f70527Y
            r13.setTag(r2)
            android.view.View r13 = r4.f70531c0
            com.apple.android.music.common.views.CustomTextView r13 = (com.apple.android.music.common.views.CustomTextView) r13
            r13.setTag(r2)
            android.view.View r13 = r4.f70534f0
            r13.setTag(r2)
            com.apple.android.music.common.CustomImageView r13 = r4.f70526X
            r13.setTag(r2)
            r13 = 0
            r13 = r0[r13]
            androidx.constraintlayout.widget.ConstraintLayout r13 = (androidx.constraintlayout.widget.ConstraintLayout) r13
            r4.f70650g0 = r13
            r13.setTag(r2)
            android.view.View r13 = r4.f70532d0
            com.apple.android.music.common.views.CustomTextView r13 = (com.apple.android.music.common.views.CustomTextView) r13
            r13.setTag(r2)
            android.view.View r13 = r4.f70533e0
            com.apple.android.music.common.views.CustomTextView r13 = (com.apple.android.music.common.views.CustomTextView) r13
            r13.setTag(r2)
            r13 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r13, r4)
            U8.b r13 = new U8.b
            r13.<init>(r4, r3)
            r4.f70651h0 = r13
            U8.c r13 = new U8.c
            r13.<init>(r4, r1)
            r4.f70652i0 = r13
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
            long r4 = r2.f70653j0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70653j0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f70653j0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f70653j0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 441(0x1b9, float:6.18E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f70653j0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f70653j0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r5 = 137(0x89, float:1.92E-43)
            if (r4 != r5) goto L48
            monitor-enter(r2)
            long r4 = r2.f70653j0     // Catch: java.lang.Throwable -> L45
            r0 = 32
            long r4 = r4 | r0
            r2.f70653j0 = r4     // Catch: java.lang.Throwable -> L45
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
            com.apple.android.music.common.R0 r3 = r1.f70529a0
            int r0 = r1.f70530b0
            com.apple.android.music.model.CollectionItemView r1 = r1.f70528Z
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f70529a0
            int r1 = r2.f70530b0
            com.apple.android.music.model.CollectionItemView r2 = r2.f70528Z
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
            r5.f70530b0 = r6
            monitor-enter(r5)
            long r6 = r5.f70653j0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f70653j0 = r6     // Catch: java.lang.Throwable -> L1d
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
            r5.f70528Z = r7
            monitor-enter(r5)
            long r6 = r5.f70653j0     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            long r6 = r6 | r3
            r5.f70653j0 = r6     // Catch: java.lang.Throwable -> L3c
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
            r5.f70529a0 = r7
            monitor-enter(r5)
            long r6 = r5.f70653j0     // Catch: java.lang.Throwable -> L57
            r3 = 4
            long r6 = r6 | r3
            r5.f70653j0 = r6     // Catch: java.lang.Throwable -> L57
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
            r27 = this;
            r1 = r27
            monitor-enter(r27)
            long r2 = r1.f70653j0     // Catch: java.lang.Throwable -> L195
            r4 = 0
            r1.f70653j0 = r4     // Catch: java.lang.Throwable -> L195
            monitor-exit(r27)     // Catch: java.lang.Throwable -> L195
            int r0 = r1.f70530b0
            com.apple.android.music.model.CollectionItemView r9 = r1.f70528Z
            r6 = 66
            long r10 = r2 & r6
            int r8 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            r10 = 1
            r11 = 0
            if (r8 == 0) goto L2d
            if (r0 != 0) goto L1c
            r0 = r10
            goto L1d
        L1c:
            r0 = r11
        L1d:
            if (r8 == 0) goto L28
            if (r0 == 0) goto L25
            r12 = 256(0x100, double:1.265E-321)
        L23:
            long r2 = r2 | r12
            goto L28
        L25:
            r12 = 128(0x80, double:6.3E-322)
            goto L23
        L28:
            if (r0 == 0) goto L2d
            r0 = 8
            goto L2e
        L2d:
            r0 = r11
        L2e:
            r12 = 121(0x79, double:6.0E-322)
            long r12 = r12 & r2
            int r8 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r12 = 73
            r17 = 113(0x71, double:5.6E-322)
            r14 = 65
            r16 = 0
            if (r8 == 0) goto Ld7
            long r19 = r2 & r14
            int r8 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            r19 = r4
            if (r8 == 0) goto L94
            android.view.View r4 = r1.f30564d
            android.content.Context r4 = r4.getContext()
            int r4 = p338q8.H7.N(r4, r9)
            android.view.View r5 = r1.f30564d
            android.content.Context r5 = r5.getContext()
            java.lang.String r5 = p338q8.H7.M(r5, r9)
            r21 = r6
            android.view.View r6 = r1.f30564d
            r6.getContext()
            java.lang.String r6 = p338q8.H7.O(r9)
            android.view.View r7 = r1.f30564d
            r7.getContext()
            int r7 = p338q8.H7.L(r9)
            if (r5 != 0) goto L72
            r23 = r10
            goto L74
        L72:
            r23 = r11
        L74:
            if (r6 != 0) goto L77
            goto L78
        L77:
            r10 = r11
        L78:
            if (r8 == 0) goto L84
            if (r23 == 0) goto L81
            r24 = 4096(0x1000, double:2.0237E-320)
        L7e:
            long r2 = r2 | r24
            goto L84
        L81:
            r24 = 2048(0x800, double:1.012E-320)
            goto L7e
        L84:
            long r24 = r2 & r14
            int r8 = (r24 > r19 ? 1 : (r24 == r19 ? 0 : -1))
            if (r8 == 0) goto L9e
            if (r10 == 0) goto L91
            r24 = 1024(0x400, double:5.06E-321)
        L8e:
            long r2 = r2 | r24
            goto L9e
        L91:
            r24 = 512(0x200, double:2.53E-321)
            goto L8e
        L94:
            r21 = r6
            r4 = r11
            r7 = r4
            r10 = r7
            r23 = r10
            r5 = r16
            r6 = r5
        L9e:
            long r24 = r2 & r17
            int r8 = (r24 > r19 ? 1 : (r24 == r19 ? 0 : -1))
            if (r8 == 0) goto Laf
            if (r9 == 0) goto Laf
            boolean r11 = r9.isExplicit()
            java.lang.String r8 = r9.getTitle()
            goto Lb1
        Laf:
            r8 = r16
        Lb1:
            long r24 = r2 & r12
            int r24 = (r24 > r19 ? 1 : (r24 == r19 ? 0 : -1))
            if (r24 == 0) goto Lc9
            if (r9 == 0) goto Lc9
            java.lang.String r24 = r9.getImageUrl()
            r26 = r7
            r7 = r4
            r4 = r8
            r8 = r26
            r26 = r11
            r11 = r10
            r10 = r26
            goto Le6
        Lc9:
            r24 = r7
            r7 = r4
            r4 = r8
            r8 = r24
            r24 = r11
            r11 = r10
            r10 = r24
            r24 = r16
            goto Le6
        Ld7:
            r19 = r4
            r21 = r6
            r7 = r11
            r8 = r7
            r10 = r8
            r23 = r10
            r4 = r16
            r5 = r4
            r6 = r5
            r24 = r6
        Le6:
            long r14 = r14 & r2
            int r14 = (r14 > r19 ? 1 : (r14 == r19 ? 0 : -1))
            if (r14 == 0) goto Lfe
            if (r11 == 0) goto Lef
            java.lang.String r6 = ""
        Lef:
            if (r23 == 0) goto Lf3
            java.lang.String r5 = ""
        Lf3:
            android.text.Spanned r16 = android.text.Html.fromHtml(r6)
            android.text.Spanned r5 = android.text.Html.fromHtml(r5)
            r6 = r16
            goto L101
        Lfe:
            r5 = r16
            r6 = r5
        L101:
            if (r14 == 0) goto L13a
            com.apple.android.music.common.views.CustomTextView r11 = r1.f70527Y
            I2.e.a(r11, r5)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70527Y
            r5.setVisibility(r7)
            android.view.View r5 = r1.f70531c0
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            I2.e.a(r5, r6)
            android.view.View r5 = r1.f70531c0
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            r5.setVisibility(r8)
            androidx.databinding.f r5 = r1.f30570k
            q8.W2 r5 = r5.p()
            androidx.databinding.f r6 = r1.f30570k
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            android.view.View r6 = r1.f70532d0
            com.apple.android.music.common.views.CustomTextView r6 = (com.apple.android.music.common.views.CustomTextView) r6
            r5.J(r6, r9)
            android.view.View r5 = r1.f70533e0
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            p338q8.G0.w(r5, r9)
            android.view.View r5 = r1.f70533e0
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            p338q8.G0.t(r5, r9)
        L13a:
            long r5 = r2 & r21
            int r5 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r5 == 0) goto L145
            android.view.View r5 = r1.f70534f0
            r5.setVisibility(r0)
        L145:
            long r5 = r2 & r12
            int r0 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r0 == 0) goto L163
            androidx.databinding.f r0 = r1.f30570k
            r6 = r0
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f70526X
            r11 = r10
            j7.a r10 = p199j7.a.SPECIFIC_RECTANGLE
            r13 = 0
            r14 = 0
            r0 = r11
            r11 = 0
            r12 = 0
            r15 = 0
            r16 = 0
            r8 = r24
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L164
        L163:
            r0 = r10
        L164:
            r5 = 64
            long r5 = r5 & r2
            int r5 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r5 == 0) goto L179
            androidx.constraintlayout.widget.ConstraintLayout r5 = r1.f70650g0
            U8.b r6 = r1.f70651h0
            r5.setOnClickListener(r6)
            androidx.constraintlayout.widget.ConstraintLayout r5 = r1.f70650g0
            U8.c r6 = r1.f70652i0
            r5.setOnLongClickListener(r6)
        L179:
            r5 = 81
            long r5 = r5 & r2
            int r5 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r5 == 0) goto L187
            android.view.View r5 = r1.f70533e0
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            I2.e.a(r5, r4)
        L187:
            long r2 = r2 & r17
            int r2 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r2 == 0) goto L194
            android.view.View r1 = r1.f70533e0
            com.apple.android.music.common.views.CustomTextView r1 = (com.apple.android.music.common.views.CustomTextView) r1
            p338q8.T1.b(r1, r0, r4)
        L194:
            return
        L195:
            r0 = move-exception
            monitor-exit(r27)     // Catch: java.lang.Throwable -> L195
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70653j0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70653j0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
