package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class K6 extends p338q8.J6 implements U8.b.a {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final U8.b f70338h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final U8.b f70339i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f70340j0;

    public K6(androidx.databinding.f r14, android.view.View r15) {
            r13 = this;
            r0 = 6
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r14, r15, r0, r1, r1)
            r2 = 1
            r3 = r0[r2]
            r7 = r3
            android.view.View r7 = (android.view.View) r7
            r3 = 3
            r3 = r0[r3]
            r8 = r3
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r3 = 4
            r3 = r0[r3]
            r9 = r3
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r3 = 0
            r3 = r0[r3]
            r10 = r3
            android.widget.RelativeLayout r10 = (android.widget.RelativeLayout) r10
            r3 = 5
            r3 = r0[r3]
            r11 = r3
            com.apple.android.music.common.views.CustomTextView r11 = (com.apple.android.music.common.views.CustomTextView) r11
            r3 = 2
            r0 = r0[r3]
            r12 = r0
            android.widget.LinearLayout r12 = (android.widget.LinearLayout) r12
            r4 = r13
            r5 = r14
            r6 = r15
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            r13 = -1
            r4.f70340j0 = r13
            java.lang.Class<q8.w0> r13 = p338q8.InterfaceC6171w0.class
            r4.k(r13)
            android.view.View r13 = r4.f70254X
            r13.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r13 = r4.f70255Y
            r13.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r13 = r4.f70256Z
            r13.setTag(r1)
            android.widget.RelativeLayout r13 = r4.f70257a0
            r13.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r13 = r4.f70258b0
            r13.setTag(r1)
            android.widget.LinearLayout r13 = r4.f70259c0
            r13.setTag(r1)
            r13 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r13, r4)
            U8.b r13 = new U8.b
            r13.<init>(r4, r3)
            r4.f70338h0 = r13
            U8.b r13 = new U8.b
            r13.<init>(r4, r2)
            r4.f70339i0 = r13
            r4.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L37
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f70340j0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70340j0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f70340j0     // Catch: java.lang.Throwable -> L23
            r0 = 16
            long r4 = r4 | r0
            r2.f70340j0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f70340j0     // Catch: java.lang.Throwable -> L34
            r0 = 32
            long r4 = r4 | r0
            r2.f70340j0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            r0 = 1
            if (r3 == r0) goto L11
            r0 = 2
            if (r3 == r0) goto L7
            goto L1a
        L7:
            com.apple.android.music.common.R0 r3 = r1.f70263g0
            com.apple.android.music.model.CollectionItemView r1 = r1.f70260d0
            if (r3 == 0) goto L1a
            r3.x(r2, r1)
            return
        L11:
            com.apple.android.music.common.R0 r3 = r1.f70263g0
            com.apple.android.music.model.CollectionItemView r1 = r1.f70260d0
            if (r3 == 0) goto L1a
            r3.x(r2, r1)
        L1a:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 336(0x150, float:4.71E-43)
            r1 = 1
            if (r0 != r5) goto Lf
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            r4.setPosition(r5)
            return r1
        Lf:
            r0 = 92
            if (r0 != r5) goto L19
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            r4.o0(r6)
            return r1
        L19:
            r0 = 250(0xfa, float:3.5E-43)
            if (r0 != r5) goto L38
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r5 = r6.booleanValue()
            r4.f70261e0 = r5
            monitor-enter(r4)
            long r5 = r4.f70340j0     // Catch: java.lang.Throwable -> L35
            r2 = 4
            long r5 = r5 | r2
            r4.f70340j0 = r5     // Catch: java.lang.Throwable -> L35
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L35
            r4.notifyPropertyChanged(r0)
            r4.b0()
            return r1
        L35:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L35
            throw r5
        L38:
            r0 = 95
            if (r0 != r5) goto L42
            com.apple.android.music.common.R0 r6 = (com.apple.android.music.common.R0) r6
            r4.p0(r6)
            return r1
        L42:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r26 = this;
            r1 = r26
            monitor-enter(r26)
            long r2 = r1.f70340j0     // Catch: java.lang.Throwable -> L15e
            r4 = 0
            r1.f70340j0 = r4     // Catch: java.lang.Throwable -> L15e
            monitor-exit(r26)     // Catch: java.lang.Throwable -> L15e
            int r0 = r1.f70262f0
            com.apple.android.music.model.CollectionItemView r10 = r1.f70260d0
            boolean r6 = r1.f70261e0
            r7 = 83
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r11 = 81
            r13 = 8
            r14 = 1
            r15 = 0
            r16 = 0
            if (r7 == 0) goto L6e
            long r17 = r2 & r11
            int r7 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r7 == 0) goto L59
            if (r10 == 0) goto L2e
            java.lang.String r17 = r10.getTitle()
        L2b:
            r18 = r4
            goto L31
        L2e:
            r17 = r15
            goto L2b
        L31:
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70255Y
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2132017741(0x7f14024d, float:1.9673769E38)
            r20 = 65
            java.lang.Object[] r8 = new java.lang.Object[]{r17}
            java.lang.String r4 = r4.getString(r5, r8)
            if (r17 != 0) goto L48
            r5 = r14
            goto L4a
        L48:
            r5 = r16
        L4a:
            if (r7 == 0) goto L55
            if (r5 == 0) goto L52
            r7 = 1024(0x400, double:5.06E-321)
        L50:
            long r2 = r2 | r7
            goto L55
        L52:
            r7 = 512(0x200, double:2.53E-321)
            goto L50
        L55:
            if (r5 == 0) goto L5e
            r5 = r13
            goto L60
        L59:
            r18 = r4
            r20 = 65
            r4 = r15
        L5e:
            r5 = r16
        L60:
            long r7 = r2 & r20
            int r7 = (r7 > r18 ? 1 : (r7 == r18 ? 0 : -1))
            if (r7 == 0) goto L6b
            boolean r7 = p338q8.G0.j(r10)
            goto L76
        L6b:
            r7 = r16
            goto L76
        L6e:
            r18 = r4
            r20 = 65
            r4 = r15
            r5 = r16
            r7 = r5
        L76:
            r22 = 101(0x65, double:5.0E-322)
            long r8 = r2 & r22
            int r8 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            r24 = 2048(0x800, double:1.012E-320)
            if (r8 == 0) goto L8a
            if (r8 == 0) goto L8a
            if (r6 == 0) goto L88
            r8 = 4096(0x1000, double:2.0237E-320)
            long r2 = r2 | r8
            goto L8a
        L88:
            long r2 = r2 | r24
        L8a:
            long r8 = r2 & r24
            int r8 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            if (r8 == 0) goto L9a
            if (r10 == 0) goto L96
            java.lang.String r15 = r10.getSecondarySubTitle()
        L96:
            if (r15 != 0) goto L9a
            r8 = r14
            goto L9c
        L9a:
            r8 = r16
        L9c:
            long r24 = r2 & r22
            int r9 = (r24 > r18 ? 1 : (r24 == r18 ? 0 : -1))
            if (r9 == 0) goto Lb5
            if (r6 == 0) goto La5
            goto La6
        La5:
            r14 = r8
        La6:
            if (r9 == 0) goto Lb1
            if (r14 == 0) goto Lae
            r8 = 256(0x100, double:1.265E-321)
        Lac:
            long r2 = r2 | r8
            goto Lb1
        Lae:
            r8 = 128(0x80, double:6.3E-322)
            goto Lac
        Lb1:
            if (r14 == 0) goto Lb5
            r16 = r13
        Lb5:
            r14 = r16
            r8 = 67
            long r8 = r8 & r2
            int r6 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            if (r6 == 0) goto Lc9
            androidx.databinding.f r6 = r1.f30570k
            q8.W2 r6 = r6.p()
            android.view.View r8 = r1.f70254X
            r6.a(r0, r8, r10)
        Lc9:
            long r8 = r2 & r11
            int r0 = (r8 > r18 ? 1 : (r8 == r18 ? 0 : -1))
            if (r0 == 0) goto Le3
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r6 = 4
            if (r0 < r6) goto Ld9
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70255Y
            r0.setContentDescription(r4)
        Ld9:
            android.widget.RelativeLayout r0 = r1.f70257a0
            r0.setVisibility(r5)
            android.widget.LinearLayout r0 = r1.f70259c0
            r0.setVisibility(r5)
        Le3:
            long r4 = r2 & r20
            int r0 = (r4 > r18 ? 1 : (r4 == r18 ? 0 : -1))
            r4 = 2131165498(0x7f07013a, float:1.7945215E38)
            if (r0 == 0) goto L129
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70255Y
            r0.G(r5, r10, r7)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70255Y
            U8.b r5 = r1.f70339i0
            I2.f.b(r0, r5, r7)
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70256Z
            r0.L(r5, r10)
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r6 = r0.p()
            android.widget.RelativeLayout r7 = r1.f70257a0
            android.content.res.Resources r0 = r7.getResources()
            float r8 = r0.getDimension(r4)
            r9 = 0
            r11 = 0
            r6.u(r7, r8, r9, r10, r11)
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70258b0
            r0.l(r5, r10)
        L129:
            long r5 = r2 & r22
            int r0 = (r5 > r18 ? 1 : (r5 == r18 ? 0 : -1))
            if (r0 == 0) goto L134
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70256Z
            r0.setVisibility(r14)
        L134:
            r5 = 64
            long r2 = r2 & r5
            int r0 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            if (r0 == 0) goto L15d
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70258b0
            U8.b r2 = r1.f70338h0
            r0.setOnClickListener(r2)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70258b0
            r0.setVisibility(r13)
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r5 = r0.p()
            android.widget.LinearLayout r6 = r1.f70259c0
            android.content.res.Resources r0 = r6.getResources()
            float r8 = r0.getDimension(r4)
            r10 = 0
            r7 = 0
            r9 = 0
            r5.u(r6, r7, r8, r9, r10)
        L15d:
            return
        L15e:
            r0 = move-exception
            monitor-exit(r26)     // Catch: java.lang.Throwable -> L15e
            throw r0
    }

    @Override // p338q8.J6
    public final void o0(com.apple.android.music.model.CollectionItemView r5) {
            r4 = this;
            r0 = 0
            r4.n0(r0, r5)
            r4.f70260d0 = r5
            monitor-enter(r4)
            long r0 = r4.f70340j0     // Catch: java.lang.Throwable -> L18
            r2 = 1
            long r0 = r0 | r2
            r4.f70340j0 = r0     // Catch: java.lang.Throwable -> L18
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

    @Override // p338q8.J6
    public final void p0(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f70263g0 = r5
            monitor-enter(r4)
            long r0 = r4.f70340j0     // Catch: java.lang.Throwable -> L14
            r2 = 8
            long r0 = r0 | r2
            r4.f70340j0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // p338q8.J6
    public final void setPosition(int r5) {
            r4 = this;
            r4.f70262f0 = r5
            monitor-enter(r4)
            long r0 = r4.f70340j0     // Catch: java.lang.Throwable -> L14
            r2 = 2
            long r0 = r0 | r2
            r4.f70340j0 = r0     // Catch: java.lang.Throwable -> L14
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

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70340j0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70340j0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
