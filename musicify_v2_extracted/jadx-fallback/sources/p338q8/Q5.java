package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Q5 extends p338q8.AbstractC6069q implements U8.b.a, U8.c.a {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f70879e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final com.apple.android.music.common.PageHeaderActionButton f70880f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final U8.b f70881g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final U8.b f70882h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final U8.c f70883i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f70884j0;

    public Q5(androidx.databinding.f r12, android.view.View r13) {
            r11 = this;
            r0 = 6
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r12, r13, r0, r1, r1)
            r2 = 0
            r2 = r0[r2]
            r6 = r2
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r2 = 2
            r3 = r0[r2]
            r7 = r3
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r3 = 4
            r3 = r0[r3]
            r8 = r3
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r10 = 3
            r3 = r0[r10]
            r9 = r3
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r3 = r11
            r4 = r12
            r5 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r11 = -1
            r3.f70884j0 = r11
            java.lang.Class<q8.w0> r11 = p338q8.InterfaceC6171w0.class
            r3.k(r11)
            android.view.View r11 = r3.f73226X
            android.widget.LinearLayout r11 = (android.widget.LinearLayout) r11
            r11.setTag(r1)
            android.view.View r11 = r3.f73229a0
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r11.setTag(r1)
            r11 = 1
            r12 = r0[r11]
            com.apple.android.music.common.CustomImageView r12 = (com.apple.android.music.common.CustomImageView) r12
            r3.f70879e0 = r12
            r12.setTag(r1)
            r12 = 5
            r12 = r0[r12]
            com.apple.android.music.common.PageHeaderActionButton r12 = (com.apple.android.music.common.PageHeaderActionButton) r12
            r3.f70880f0 = r12
            r12.setTag(r1)
            android.view.View r12 = r3.f73230b0
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r12.setTag(r1)
            android.view.View r12 = r3.f73231c0
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r12.setTag(r1)
            r12 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r12, r3)
            U8.b r12 = new U8.b
            r12.<init>(r3, r2)
            r3.f70881g0 = r12
            U8.b r12 = new U8.b
            r12.<init>(r3, r10)
            r3.f70882h0 = r12
            U8.c r12 = new U8.c
            r12.<init>(r3, r11)
            r3.f70883i0 = r12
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
            long r4 = r2.f70884j0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70884j0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f70884j0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f70884j0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f70884j0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f70884j0 = r4     // Catch: java.lang.Throwable -> L34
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
            long r4 = r2.f70884j0     // Catch: java.lang.Throwable -> L45
            r0 = 32
            long r4 = r4 | r0
            r2.f70884j0 = r4     // Catch: java.lang.Throwable -> L45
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
            r0 = 2
            if (r3 == r0) goto L15
            r0 = 3
            if (r3 == r0) goto L7
            goto L23
        L7:
            java.lang.Object r3 = r1.f73228Z
            com.apple.android.music.common.R0 r3 = (com.apple.android.music.common.R0) r3
            java.io.Serializable r1 = r1.f73227Y
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            if (r3 == 0) goto L23
            r3.t(r2, r1)
            return
        L15:
            java.lang.Object r3 = r1.f73228Z
            com.apple.android.music.common.R0 r3 = (com.apple.android.music.common.R0) r3
            java.io.Serializable r1 = r1.f73227Y
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            if (r3 == 0) goto L23
            r0 = 0
            r3.z(r0, r2, r1)
        L23:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            java.lang.Object r0 = r2.f73228Z
            com.apple.android.music.common.R0 r0 = (com.apple.android.music.common.R0) r0
            java.io.Serializable r2 = r2.f73227Y
            com.apple.android.music.model.CollectionItemView r2 = (com.apple.android.music.model.CollectionItemView) r2
            r1 = 0
            if (r0 == 0) goto L10
            boolean r2 = r0.s(r1, r3, r2)
            return r2
        L10:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 45
            if (r1 != r6) goto L1c
            q8.w0 r7 = (p338q8.InterfaceC6171w0) r7
            r5.f73232d0 = r7
            monitor-enter(r5)
            long r6 = r5.f70884j0     // Catch: java.lang.Throwable -> L19
            r2 = 2
            long r6 = r6 | r2
            r5.f70884j0 = r6     // Catch: java.lang.Throwable -> L19
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L19
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L19:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L19
            throw r6
        L1c:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L3b
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f73227Y = r7
            monitor-enter(r5)
            long r6 = r5.f70884j0     // Catch: java.lang.Throwable -> L38
            r3 = 1
            long r6 = r6 | r3
            r5.f70884j0 = r6     // Catch: java.lang.Throwable -> L38
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L38:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L38
            throw r6
        L3b:
            r2 = 95
            if (r2 != r6) goto L56
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f73228Z = r7
            monitor-enter(r5)
            long r6 = r5.f70884j0     // Catch: java.lang.Throwable -> L53
            r3 = 4
            long r6 = r6 | r3
            r5.f70884j0 = r6     // Catch: java.lang.Throwable -> L53
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L53
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L53:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L53
            throw r6
        L56:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r24 = this;
            r1 = r24
            monitor-enter(r24)
            long r2 = r1.f70884j0     // Catch: java.lang.Throwable -> L13d
            r4 = 0
            r1.f70884j0 = r4     // Catch: java.lang.Throwable -> L13d
            monitor-exit(r24)     // Catch: java.lang.Throwable -> L13d
            java.lang.Object r0 = r1.f73232d0
            r8 = r0
            q8.w0 r8 = (p338q8.InterfaceC6171w0) r8
            java.io.Serializable r0 = r1.f73227Y
            r7 = r0
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r9 = 123(0x7b, double:6.1E-322)
            long r9 = r9 & r2
            int r0 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            r9 = 73
            r11 = 65
            r20 = 113(0x71, double:5.6E-322)
            r6 = 0
            r13 = 0
            r14 = 0
            if (r0 == 0) goto L80
            long r15 = r2 & r20
            int r0 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r0 == 0) goto L35
            if (r7 == 0) goto L35
            boolean r0 = r7.isExplicit()
            java.lang.String r15 = r7.getTitle()
            goto L37
        L35:
            r0 = r6
            r15 = r13
        L37:
            long r16 = r2 & r11
            int r16 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r16 == 0) goto L43
            if (r7 == 0) goto L43
            float r14 = r7.getImageAspectRatio()
        L43:
            long r16 = r2 & r9
            int r16 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r16 == 0) goto L7a
            if (r7 == 0) goto L58
            java.lang.String r17 = r7.getImageUrl()
            int r18 = r7.getContentType()
            r22 = r4
            r4 = r18
            goto L5d
        L58:
            r22 = r4
            r4 = r6
            r17 = r13
        L5d:
            r5 = 12
            if (r4 != r5) goto L63
            r4 = 1
            goto L64
        L63:
            r4 = r6
        L64:
            if (r16 == 0) goto L70
            if (r4 == 0) goto L6d
            r18 = 256(0x100, double:1.265E-321)
        L6a:
            long r2 = r2 | r18
            goto L70
        L6d:
            r18 = 128(0x80, double:6.3E-322)
            goto L6a
        L70:
            if (r4 == 0) goto L74
            com.apple.android.music.i0 r13 = com.apple.android.music.EnumC3607i0.SQUARE
        L74:
            r5 = r14
            r4 = r15
            r14 = r13
            r13 = r17
            goto L86
        L7a:
            r22 = r4
            r5 = r14
            r4 = r15
            r14 = r13
            goto L86
        L80:
            r22 = r4
            r0 = r6
            r4 = r13
            r5 = r14
            r14 = r4
        L86:
            r15 = 64
            long r15 = r15 & r2
            int r15 = (r15 > r22 ? 1 : (r15 == r22 ? 0 : -1))
            if (r15 == 0) goto La9
            android.view.View r15 = r1.f73226X
            android.widget.LinearLayout r15 = (android.widget.LinearLayout) r15
            r16 = r9
            U8.c r9 = r1.f70883i0
            r15.setOnLongClickListener(r9)
            android.view.View r9 = r1.f73226X
            android.widget.LinearLayout r9 = (android.widget.LinearLayout) r9
            U8.b r10 = r1.f70881g0
            r9.setOnClickListener(r10)
            com.apple.android.music.common.PageHeaderActionButton r9 = r1.f70880f0
            U8.b r10 = r1.f70882h0
            r9.setOnClickListener(r10)
            goto Lab
        La9:
            r16 = r9
        Lab:
            long r9 = r2 & r11
            int r9 = (r9 > r22 ? 1 : (r9 == r22 ? 0 : -1))
            if (r9 == 0) goto Lf0
            java.lang.Object r9 = r1.f73232d0
            q8.w0 r9 = (p338q8.InterfaceC6171w0) r9
            q8.W2 r9 = r9.p()
            android.view.View r10 = r1.f73229a0
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r9.L(r10, r7)
            com.apple.android.music.common.CustomImageView r9 = r1.f70879e0
            r9.setAspectRatio(r5)
            android.view.View r5 = r1.f73230b0
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            p338q8.G0.t(r5, r7)
            java.lang.Object r5 = r1.f73232d0
            q8.w0 r5 = (p338q8.InterfaceC6171w0) r5
            r5.p()
            java.lang.Object r5 = r1.f73232d0
            q8.w0 r5 = (p338q8.InterfaceC6171w0) r5
            q8.W2 r5 = r5.p()
            android.view.View r9 = r1.f73230b0
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r5.d(r9, r7, r6)
            android.view.View r5 = r1.f73231c0
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            p338q8.G0.w(r5, r7)
            android.view.View r5 = r1.f73231c0
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            p338q8.G0.t(r5, r7)
        Lf0:
            long r5 = r2 & r16
            int r5 = (r5 > r22 ? 1 : (r5 == r22 ? 0 : -1))
            if (r5 == 0) goto L10c
            java.lang.Object r5 = r1.f73232d0
            r9 = r5
            q8.w0 r9 = (p338q8.InterfaceC6171w0) r9
            com.apple.android.music.common.CustomImageView r10 = r1.f70879e0
            r16 = 0
            r17 = 0
            r11 = r13
            r13 = 0
            r15 = 0
            r18 = 0
            r19 = 0
            r12 = r7
            p338q8.G0.m(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
        L10c:
            r5 = 67
            long r5 = r5 & r2
            int r5 = (r5 > r22 ? 1 : (r5 == r22 ? 0 : -1))
            if (r5 == 0) goto L121
            com.apple.android.music.common.PageHeaderActionButton r6 = r1.f70880f0
            r13 = 0
            r14 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r15 = 0
            r16 = 0
            com.apple.android.music.common.AbstractC3407a.a(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L121:
            r5 = 81
            long r5 = r5 & r2
            int r5 = (r5 > r22 ? 1 : (r5 == r22 ? 0 : -1))
            if (r5 == 0) goto L12f
            android.view.View r5 = r1.f73231c0
            com.apple.android.music.common.views.CustomTextView r5 = (com.apple.android.music.common.views.CustomTextView) r5
            I2.e.a(r5, r4)
        L12f:
            long r2 = r2 & r20
            int r2 = (r2 > r22 ? 1 : (r2 == r22 ? 0 : -1))
            if (r2 == 0) goto L13c
            android.view.View r1 = r1.f73231c0
            com.apple.android.music.common.views.CustomTextView r1 = (com.apple.android.music.common.views.CustomTextView) r1
            p338q8.T1.b(r1, r0, r4)
        L13c:
            return
        L13d:
            r0 = move-exception
            monitor-exit(r24)     // Catch: java.lang.Throwable -> L13d
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70884j0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70884j0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
