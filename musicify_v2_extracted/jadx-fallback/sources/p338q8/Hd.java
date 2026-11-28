package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Hd extends p338q8.F7 implements U8.c.a, U8.b.a {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final U8.c f70119g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final U8.b f70120h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final U8.b f70121i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public long f70122j0;

    public Hd(androidx.databinding.f r13, android.view.View r14) {
            r12 = this;
            r0 = 4
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r13, r14, r0, r1, r1)
            r2 = 1
            r3 = r0[r2]
            r7 = r3
            android.view.View r7 = (android.view.View) r7
            r3 = 2
            r4 = r0[r3]
            r8 = r4
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            r11 = 3
            r4 = r0[r11]
            r9 = r4
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r4 = 0
            r0 = r0[r4]
            r10 = r0
            android.widget.FrameLayout r10 = (android.widget.FrameLayout) r10
            r4 = r12
            r5 = r13
            r6 = r14
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r12 = -1
            r4.f70122j0 = r12
            java.lang.Class<q8.w0> r12 = p338q8.InterfaceC6171w0.class
            r4.k(r12)
            android.view.View r12 = r4.f69924X
            r12.setTag(r1)
            android.widget.ImageView r12 = r4.f69925Y
            r12.setTag(r1)
            android.view.View r12 = r4.f69931e0
            com.apple.android.music.common.views.CustomTextView r12 = (com.apple.android.music.common.views.CustomTextView) r12
            r12.setTag(r1)
            android.view.View r12 = r4.f69932f0
            android.widget.FrameLayout r12 = (android.widget.FrameLayout) r12
            r12.setTag(r1)
            r12 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r12, r4)
            U8.c r12 = new U8.c
            r12.<init>(r4, r11)
            r4.f70119g0 = r12
            U8.b r12 = new U8.b
            r12.<init>(r4, r2)
            r4.f70120h0 = r12
            U8.b r12 = new U8.b
            r12.<init>(r4, r3)
            r4.f70121i0 = r12
            r4.x()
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
            long r4 = r2.f70122j0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70122j0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f70122j0     // Catch: java.lang.Throwable -> L23
            r0 = 32
            long r4 = r4 | r0
            r2.f70122j0 = r4     // Catch: java.lang.Throwable -> L23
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
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            r0 = 1
            if (r3 == r0) goto L13
            r0 = 2
            if (r3 == r0) goto L7
            goto L1e
        L7:
            com.apple.android.music.common.R0 r3 = r1.f69927a0
            int r0 = r1.f69928b0
            com.apple.android.music.model.CollectionItemView r1 = r1.f69926Z
            if (r3 == 0) goto L1e
            r3.z(r0, r2, r1)
            return
        L13:
            com.apple.android.music.common.R0 r3 = r1.f69927a0
            int r0 = r1.f69928b0
            com.apple.android.music.model.CollectionItemView r1 = r1.f69926Z
            if (r3 == 0) goto L1e
            r3.z(r0, r2, r1)
        L1e:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f69927a0
            int r1 = r2.f69928b0
            com.apple.android.music.model.CollectionItemView r2 = r2.f69926Z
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
            r5.f69929c0 = r6
            monitor-enter(r5)
            long r6 = r5.f70122j0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f70122j0 = r6     // Catch: java.lang.Throwable -> L1d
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
            r5.f69928b0 = r6
            monitor-enter(r5)
            long r6 = r5.f70122j0     // Catch: java.lang.Throwable -> L3c
            r2 = 4
            long r6 = r6 | r2
            r5.f70122j0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r1 = 95
            if (r1 != r6) goto L5a
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f69927a0 = r7
            monitor-enter(r5)
            long r6 = r5.f70122j0     // Catch: java.lang.Throwable -> L57
            r2 = 8
            long r6 = r6 | r2
            r5.f70122j0 = r6     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            r5.notifyPropertyChanged(r1)
            r5.b0()
            return r0
        L57:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r6
        L5a:
            r1 = 0
            r2 = 92
            if (r2 != r6) goto L79
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r1, r7)
            r5.f69926Z = r7
            monitor-enter(r5)
            long r6 = r5.f70122j0     // Catch: java.lang.Throwable -> L76
            r3 = 1
            long r6 = r6 | r3
            r5.f70122j0 = r6     // Catch: java.lang.Throwable -> L76
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L76:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L76
            throw r6
        L79:
            r2 = 175(0xaf, float:2.45E-43)
            if (r2 != r6) goto L98
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f69930d0 = r6
            monitor-enter(r5)
            long r6 = r5.f70122j0     // Catch: java.lang.Throwable -> L95
            r3 = 16
            long r6 = r6 | r3
            r5.f70122j0 = r6     // Catch: java.lang.Throwable -> L95
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L95
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L95:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L95
            throw r6
        L98:
            return r1
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r24 = this;
            r1 = r24
            monitor-enter(r24)
            long r2 = r1.f70122j0     // Catch: java.lang.Throwable -> Le6
            r4 = 0
            r1.f70122j0 = r4     // Catch: java.lang.Throwable -> Le6
            monitor-exit(r24)     // Catch: java.lang.Throwable -> Le6
            boolean r0 = r1.f69929c0
            int r6 = r1.f69928b0
            com.apple.android.music.model.CollectionItemView r7 = r1.f69926Z
            int r8 = r1.f69930d0
            r9 = 66
            long r11 = r2 & r9
            int r11 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            r12 = 8
            r13 = 0
            if (r11 == 0) goto L2d
            if (r11 == 0) goto L28
            if (r0 == 0) goto L25
            r14 = 1024(0x400, double:5.06E-321)
        L23:
            long r2 = r2 | r14
            goto L28
        L25:
            r14 = 512(0x200, double:2.53E-321)
            goto L23
        L28:
            if (r0 == 0) goto L2b
            goto L2d
        L2b:
            r0 = r12
            goto L2e
        L2d:
            r0 = r13
        L2e:
            r14 = 84
            long r16 = r2 & r14
            int r11 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r11 == 0) goto L4a
            if (r6 != r8) goto L3a
            r6 = 1
            goto L3b
        L3a:
            r6 = r13
        L3b:
            if (r11 == 0) goto L47
            if (r6 == 0) goto L44
            r16 = 256(0x100, double:1.265E-321)
        L41:
            long r2 = r2 | r16
            goto L47
        L44:
            r16 = 128(0x80, double:6.3E-322)
            goto L41
        L47:
            if (r6 == 0) goto L4a
            goto L4b
        L4a:
            r12 = r13
        L4b:
            r16 = 97
            long r16 = r2 & r16
            int r6 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            r16 = 65
            r8 = 0
            if (r6 == 0) goto L71
            if (r7 == 0) goto L5c
            java.lang.String r8 = r7.getTitle()
        L5c:
            long r18 = r2 & r16
            int r7 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            if (r7 == 0) goto L71
            android.view.View r7 = r1.f30564d
            android.content.Context r7 = r7.getContext()
            int r11 = p338q8.I8.f70159b
            r11 = 2131099919(0x7f06010f, float:1.7812205E38)
            int r13 = r7.getColor(r11)
        L71:
            long r14 = r14 & r2
            int r7 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r7 == 0) goto L7b
            android.view.View r7 = r1.f69924X
            r7.setVisibility(r12)
        L7b:
            r11 = 64
            long r11 = r11 & r2
            int r7 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r7 == 0) goto Lc5
            android.widget.ImageView r7 = r1.f69925Y
            U8.b r11 = r1.f70120h0
            r7.setOnClickListener(r11)
            android.view.View r7 = r1.f69931e0
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            U8.b r11 = r1.f70121i0
            r7.setOnClickListener(r11)
            android.view.View r7 = r1.f69931e0
            com.apple.android.music.common.views.CustomTextView r7 = (com.apple.android.music.common.views.CustomTextView) r7
            U8.c r11 = r1.f70119g0
            r7.setOnLongClickListener(r11)
            androidx.databinding.f r7 = r1.f30570k
            q8.W2 r18 = r7.p()
            android.view.View r7 = r1.f69932f0
            r19 = r7
            android.widget.FrameLayout r19 = (android.widget.FrameLayout) r19
            android.content.res.Resources r7 = r19.getResources()
            r11 = 2131165498(0x7f07013a, float:1.7945215E38)
            float r20 = r7.getDimension(r11)
            android.view.View r7 = r1.f69932f0
            android.widget.FrameLayout r7 = (android.widget.FrameLayout) r7
            android.content.res.Resources r7 = r7.getResources()
            float r21 = r7.getDimension(r11)
            r22 = 0
            r23 = 0
            r18.u(r19, r20, r21, r22, r23)
        Lc5:
            long r9 = r9 & r2
            int r7 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r7 == 0) goto Lcf
            android.widget.ImageView r7 = r1.f69925Y
            r7.setVisibility(r0)
        Lcf:
            if (r6 == 0) goto Ld8
            android.view.View r0 = r1.f69931e0
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            I2.e.a(r0, r8)
        Ld8:
            long r2 = r2 & r16
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto Le5
            android.view.View r0 = r1.f69931e0
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r0.setTextColor(r13)
        Le5:
            return
        Le6:
            r0 = move-exception
            monitor-exit(r24)     // Catch: java.lang.Throwable -> Le6
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70122j0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70122j0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
