package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class V6 extends p338q8.U6 implements U8.b.a {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final android.widget.LinearLayout f71336e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.b f71337f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f71338g0;

    public V6(androidx.databinding.f r11, android.view.View r12) {
            r10 = this;
            r0 = 5
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r11, r12, r0, r1, r1)
            r2 = 4
            r2 = r0[r2]
            r6 = r2
            android.view.View r6 = (android.view.View) r6
            r2 = 3
            r2 = r0[r2]
            r7 = r2
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            r2 = 2
            r2 = r0[r2]
            r8 = r2
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r2 = 0
            r2 = r0[r2]
            r9 = r2
            android.widget.LinearLayout r9 = (android.widget.LinearLayout) r9
            r3 = r10
            r4 = r11
            r5 = r12
            r3.<init>(r4, r5, r6, r7, r8, r9)
            r10 = -1
            r3.f71338g0 = r10
            java.lang.Class<q8.w0> r10 = p338q8.InterfaceC6171w0.class
            r3.k(r10)
            android.view.View r10 = r3.f71236X
            r10.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r10 = r3.f71237Y
            r10.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r10 = r3.f71238Z
            r10.setTag(r1)
            android.widget.LinearLayout r10 = r3.f71239a0
            r10.setTag(r1)
            r10 = 1
            r11 = r0[r10]
            android.widget.LinearLayout r11 = (android.widget.LinearLayout) r11
            r3.f71336e0 = r11
            r11.setTag(r1)
            r11 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r11, r3)
            U8.b r11 = new U8.b
            r11.<init>(r3, r10)
            r3.f71337f0 = r11
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L26
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f71338g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f71338g0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f71338g0     // Catch: java.lang.Throwable -> L23
            r0 = 16
            long r4 = r4 | r0
            r2.f71338g0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r1, int r2) {
            r0 = this;
            com.apple.android.music.common.R0 r2 = r0.f71241c0
            com.apple.android.music.model.CollectionItemView r0 = r0.f71240b0
            if (r2 == 0) goto L9
            r2.x(r1, r0)
        L9:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r5) goto L20
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.f71242d0 = r5
            monitor-enter(r4)
            long r5 = r4.f71338g0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r5 = r5 | r2
            r4.f71338g0 = r5     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1d:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1d
            throw r5
        L20:
            r1 = 92
            if (r1 != r5) goto L2a
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            r4.o0(r6)
            return r0
        L2a:
            r1 = 250(0xfa, float:3.5E-43)
            if (r1 != r5) goto L34
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.getClass()
            return r0
        L34:
            r1 = 95
            if (r1 != r5) goto L3e
            com.apple.android.music.common.R0 r6 = (com.apple.android.music.common.R0) r6
            r4.p0(r6)
            return r0
        L3e:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r20 = this;
            r1 = r20
            monitor-enter(r20)
            long r2 = r1.f71338g0     // Catch: java.lang.Throwable -> Le7
            r4 = 0
            r1.f71338g0 = r4     // Catch: java.lang.Throwable -> Le7
            monitor-exit(r20)     // Catch: java.lang.Throwable -> Le7
            int r11 = r1.f71242d0
            com.apple.android.music.model.CollectionItemView r0 = r1.f71240b0
            r6 = 49
            long r8 = r2 & r6
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r9 = 0
            r12 = 33
            r10 = 0
            if (r8 == 0) goto L82
            long r14 = r2 & r12
            int r8 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r14 = 8
            if (r8 == 0) goto L4a
            int r15 = p338q8.I8.f70159b
            if (r0 == 0) goto L2e
            java.lang.String r15 = r0.getSubTitle()
            if (r15 != 0) goto L2e
            r15 = r14
            goto L2f
        L2e:
            r15 = r9
        L2f:
            if (r0 == 0) goto L36
            boolean r16 = r0.isDividerVisible()
            goto L38
        L36:
            r16 = r9
        L38:
            if (r8 == 0) goto L44
            if (r16 == 0) goto L41
            r17 = 128(0x80, double:6.3E-322)
        L3e:
            long r2 = r2 | r17
            goto L44
        L41:
            r17 = 64
            goto L3e
        L44:
            if (r16 == 0) goto L48
            r8 = r9
            goto L4c
        L48:
            r8 = r14
            goto L4c
        L4a:
            r8 = r9
            r15 = r8
        L4c:
            if (r0 == 0) goto L52
            java.lang.String r10 = r0.getTitle()
        L52:
            com.apple.android.music.common.views.CustomTextView r0 = r1.f71238Z
            android.content.res.Resources r0 = r0.getResources()
            r16 = r4
            r4 = 2132017741(0x7f14024d, float:1.9673769E38)
            java.lang.Object[] r5 = new java.lang.Object[]{r10}
            java.lang.String r0 = r0.getString(r4, r5)
            if (r10 != 0) goto L69
            r4 = 1
            goto L6a
        L69:
            r4 = r9
        L6a:
            long r18 = r2 & r6
            int r5 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r5 == 0) goto L7a
            if (r4 == 0) goto L77
            r18 = 512(0x200, double:2.53E-321)
        L74:
            long r2 = r2 | r18
            goto L7a
        L77:
            r18 = 256(0x100, double:1.265E-321)
            goto L74
        L7a:
            if (r4 == 0) goto L7d
            r9 = r14
        L7d:
            r4 = r10
            r10 = r0
            r0 = r9
            r9 = r8
            goto L87
        L82:
            r16 = r4
            r0 = r9
            r15 = r0
            r4 = r10
        L87:
            long r12 = r12 & r2
            int r5 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r5 == 0) goto L96
            android.view.View r5 = r1.f71236X
            r5.setVisibility(r9)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f71237Y
            r5.setVisibility(r15)
        L96:
            r8 = 32
            long r8 = r8 & r2
            int r5 = (r8 > r16 ? 1 : (r8 == r16 ? 0 : -1))
            if (r5 == 0) goto La4
            com.apple.android.music.common.views.CustomTextView r5 = r1.f71237Y
            U8.b r8 = r1.f71337f0
            r5.setOnClickListener(r8)
        La4:
            long r5 = r2 & r6
            int r5 = (r5 > r16 ? 1 : (r5 == r16 ? 0 : -1))
            if (r5 == 0) goto Lbe
            int r5 = androidx.databinding.ViewDataBinding.f30553L
            r6 = 4
            if (r5 < r6) goto Lb4
            com.apple.android.music.common.views.CustomTextView r5 = r1.f71238Z
            r5.setContentDescription(r10)
        Lb4:
            com.apple.android.music.common.views.CustomTextView r5 = r1.f71238Z
            I2.e.a(r5, r4)
            android.widget.LinearLayout r4 = r1.f71336e0
            r4.setVisibility(r0)
        Lbe:
            r4 = 34
            long r2 = r2 & r4
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 == 0) goto Le6
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r6 = r0.p()
            android.widget.LinearLayout r7 = r1.f71239a0
            android.content.res.Resources r0 = r7.getResources()
            r2 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r8 = r0.getDimension(r2)
            android.widget.LinearLayout r0 = r1.f71239a0
            android.content.res.Resources r0 = r0.getResources()
            float r9 = r0.getDimension(r2)
            r10 = 0
            r6.u(r7, r8, r9, r10, r11)
        Le6:
            return
        Le7:
            r0 = move-exception
            monitor-exit(r20)     // Catch: java.lang.Throwable -> Le7
            throw r0
    }

    @Override // p338q8.U6
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f71240b0 = r5
            monitor-enter(r4)
            long r0 = r4.f71338g0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f71338g0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.U6
    public final void p0(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f71241c0 = r5
            monitor-enter(r4)
            long r0 = r4.f71338g0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f71338g0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f71338g0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 32
            r2.f71338g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
