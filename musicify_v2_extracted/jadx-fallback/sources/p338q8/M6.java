package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class M6 extends p338q8.L6 implements U8.b.a {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final U8.b f70524h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public long f70525i0;

    public M6(androidx.databinding.f r13, android.view.View r14) {
            r12 = this;
            r0 = 5
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r13, r14, r0, r1, r1)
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
            r3 = 2
            r0 = r0[r3]
            r11 = r0
            android.widget.LinearLayout r11 = (android.widget.LinearLayout) r11
            r4 = r12
            r5 = r13
            r6 = r14
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r12 = -1
            r4.f70525i0 = r12
            java.lang.Class<q8.w0> r12 = p338q8.InterfaceC6171w0.class
            r4.k(r12)
            android.view.View r12 = r4.f70423X
            r12.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r12 = r4.f70424Y
            r12.setTag(r1)
            com.apple.android.music.common.views.CustomTextView r12 = r4.f70425Z
            r12.setTag(r1)
            android.widget.RelativeLayout r12 = r4.f70426a0
            r12.setTag(r1)
            android.widget.LinearLayout r12 = r4.f70427b0
            r12.setTag(r1)
            r12 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r6.setTag(r12, r4)
            U8.b r12 = new U8.b
            r12.<init>(r4, r2)
            r4.f70524h0 = r12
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
            long r4 = r2.f70525i0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70525i0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f70525i0     // Catch: java.lang.Throwable -> L23
            r0 = 32
            long r4 = r4 | r0
            r2.f70525i0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f70525i0     // Catch: java.lang.Throwable -> L34
            r0 = 64
            long r4 = r4 | r0
            r2.f70525i0 = r4     // Catch: java.lang.Throwable -> L34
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
    public final void a(android.view.View r1, int r2) {
            r0 = this;
            com.apple.android.music.common.R0 r2 = r0.f70431f0
            com.apple.android.music.model.CollectionItemView r0 = r0.f70428c0
            if (r2 == 0) goto L9
            r2.x(r1, r0)
        L9:
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r6, java.lang.Object r7) {
            r5 = this;
            r0 = 1
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L20
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f70430e0 = r6
            monitor-enter(r5)
            long r6 = r5.f70525i0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f70525i0 = r6     // Catch: java.lang.Throwable -> L1d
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
            r5.f70428c0 = r7
            monitor-enter(r5)
            long r6 = r5.f70525i0     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            long r6 = r6 | r3
            r5.f70525i0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r2 = 250(0xfa, float:3.5E-43)
            if (r2 != r6) goto L5e
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r6 = r7.booleanValue()
            r5.f70429d0 = r6
            monitor-enter(r5)
            long r6 = r5.f70525i0     // Catch: java.lang.Throwable -> L5b
            r3 = 4
            long r6 = r6 | r3
            r5.f70525i0 = r6     // Catch: java.lang.Throwable -> L5b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r0
        L5b:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L5b
            throw r6
        L5e:
            r2 = 95
            if (r2 != r6) goto L79
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f70431f0 = r7
            monitor-enter(r5)
            long r6 = r5.f70525i0     // Catch: java.lang.Throwable -> L76
            r3 = 8
            long r6 = r6 | r3
            r5.f70525i0 = r6     // Catch: java.lang.Throwable -> L76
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
            r5.f70432g0 = r6
            monitor-enter(r5)
            long r6 = r5.f70525i0     // Catch: java.lang.Throwable -> L95
            r3 = 16
            long r6 = r6 | r3
            r5.f70525i0 = r6     // Catch: java.lang.Throwable -> L95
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
            r30 = this;
            r1 = r30
            monitor-enter(r30)
            long r2 = r1.f70525i0     // Catch: java.lang.Throwable -> L17a
            r4 = 0
            r1.f70525i0 = r4     // Catch: java.lang.Throwable -> L17a
            monitor-exit(r30)     // Catch: java.lang.Throwable -> L17a
            int r0 = r1.f70430e0
            com.apple.android.music.model.CollectionItemView r9 = r1.f70428c0
            boolean r6 = r1.f70429d0
            int r7 = r1.f70432g0
            r10 = 146(0x92, double:7.2E-322)
            long r12 = r2 & r10
            int r8 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            r12 = 8
            r13 = 1
            r14 = 0
            if (r8 == 0) goto L32
            if (r0 != r7) goto L22
            r0 = r13
            goto L23
        L22:
            r0 = r14
        L23:
            if (r8 == 0) goto L2e
            if (r0 == 0) goto L2b
            r7 = 512(0x200, double:2.53E-321)
        L29:
            long r2 = r2 | r7
            goto L2e
        L2b:
            r7 = 256(0x100, double:1.265E-321)
            goto L29
        L2e:
            if (r0 == 0) goto L32
            r0 = r12
            goto L33
        L32:
            r0 = r14
        L33:
            r17 = 161(0xa1, double:7.95E-322)
            long r7 = r2 & r17
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r15 = 129(0x81, double:6.37E-322)
            if (r7 == 0) goto L7d
            long r19 = r2 & r15
            int r19 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r19 == 0) goto L48
            boolean r19 = p338q8.G0.j(r9)
            goto L4a
        L48:
            r19 = r14
        L4a:
            if (r9 == 0) goto L53
            java.lang.String r20 = r9.getTitle()
        L50:
            r21 = r4
            goto L56
        L53:
            r20 = 0
            goto L50
        L56:
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70424Y
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2132017741(0x7f14024d, float:1.9673769E38)
            java.lang.Object[] r8 = new java.lang.Object[]{r20}
            java.lang.String r4 = r4.getString(r5, r8)
            if (r20 != 0) goto L6b
            r5 = r13
            goto L6c
        L6b:
            r5 = r14
        L6c:
            if (r7 == 0) goto L77
            if (r5 == 0) goto L74
            r7 = 8192(0x2000, double:4.0474E-320)
        L72:
            long r2 = r2 | r7
            goto L77
        L74:
            r7 = 4096(0x1000, double:2.0237E-320)
            goto L72
        L77:
            if (r5 == 0) goto L7b
            r5 = r12
            goto L83
        L7b:
            r5 = r14
            goto L83
        L7d:
            r21 = r4
            r5 = r14
            r19 = r5
            r4 = 0
        L83:
            r23 = 197(0xc5, double:9.73E-322)
            long r7 = r2 & r23
            int r7 = (r7 > r21 ? 1 : (r7 == r21 ? 0 : -1))
            r25 = 16384(0x4000, double:8.095E-320)
            if (r7 == 0) goto L98
            if (r7 == 0) goto L98
            if (r6 == 0) goto L96
            r7 = 32768(0x8000, double:1.61895E-319)
            long r2 = r2 | r7
            goto L98
        L96:
            long r2 = r2 | r25
        L98:
            long r7 = r2 & r25
            int r7 = (r7 > r21 ? 1 : (r7 == r21 ? 0 : -1))
            if (r7 == 0) goto Laa
            if (r9 == 0) goto La5
            java.lang.String r8 = r9.getSecondarySubTitle()
            goto La6
        La5:
            r8 = 0
        La6:
            if (r8 != 0) goto Laa
            r7 = r13
            goto Lab
        Laa:
            r7 = r14
        Lab:
            long r25 = r2 & r23
            int r8 = (r25 > r21 ? 1 : (r25 == r21 ? 0 : -1))
            if (r8 == 0) goto Lc5
            if (r6 == 0) goto Lb4
            goto Lb5
        Lb4:
            r13 = r7
        Lb5:
            if (r8 == 0) goto Lc0
            if (r13 == 0) goto Lbd
            r6 = 2048(0x800, double:1.012E-320)
        Lbb:
            long r2 = r2 | r6
            goto Lc0
        Lbd:
            r6 = 1024(0x400, double:5.06E-321)
            goto Lbb
        Lc0:
            if (r13 == 0) goto Lc3
            goto Lc4
        Lc3:
            r12 = r14
        Lc4:
            r14 = r12
        Lc5:
            long r6 = r2 & r10
            int r6 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r6 == 0) goto Ld0
            android.view.View r6 = r1.f70423X
            r6.setVisibility(r0)
        Ld0:
            long r6 = r2 & r15
            int r0 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            r6 = 2131165498(0x7f07013a, float:1.7945215E38)
            if (r0 == 0) goto L132
            androidx.databinding.f r0 = r1.f30570k
            q8.w0 r0 = (p338q8.InterfaceC6171w0) r0
            android.view.View r7 = r1.f70423X
            r13 = 0
            r12 = r14
            r14 = 0
            r8 = 0
            r10 = 0
            r11 = 0
            r15 = r12
            r12 = 0
            r16 = r15
            r15 = 0
            r20 = r16
            r16 = 0
            r27 = r6
            r6 = r0
            r0 = r19
            r28 = r2
            r3 = r27
            r2 = r20
            r19 = r28
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            androidx.databinding.f r6 = r1.f30570k
            q8.W2 r6 = r6.p()
            com.apple.android.music.common.views.CustomTextView r7 = r1.f70424Y
            r6.G(r7, r9, r0)
            com.apple.android.music.common.views.CustomTextView r6 = r1.f70424Y
            U8.b r7 = r1.f70524h0
            I2.f.b(r6, r7, r0)
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r0 = r0.p()
            com.apple.android.music.common.views.CustomTextView r6 = r1.f70425Z
            r0.L(r6, r9)
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r6 = r0.p()
            android.widget.RelativeLayout r7 = r1.f70426a0
            android.content.res.Resources r0 = r7.getResources()
            float r8 = r0.getDimension(r3)
            r10 = r9
            r9 = 0
            r11 = 0
            r6.u(r7, r8, r9, r10, r11)
            goto L136
        L132:
            r19 = r2
            r3 = r6
            r2 = r14
        L136:
            long r6 = r19 & r17
            int r0 = (r6 > r21 ? 1 : (r6 == r21 ? 0 : -1))
            if (r0 == 0) goto L150
            int r0 = androidx.databinding.ViewDataBinding.f30553L
            r6 = 4
            if (r0 < r6) goto L146
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70424Y
            r0.setContentDescription(r4)
        L146:
            android.widget.RelativeLayout r0 = r1.f70426a0
            r0.setVisibility(r5)
            android.widget.LinearLayout r0 = r1.f70427b0
            r0.setVisibility(r5)
        L150:
            long r4 = r19 & r23
            int r0 = (r4 > r21 ? 1 : (r4 == r21 ? 0 : -1))
            if (r0 == 0) goto L15b
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70425Z
            r0.setVisibility(r2)
        L15b:
            r4 = 128(0x80, double:6.3E-322)
            long r4 = r19 & r4
            int r0 = (r4 > r21 ? 1 : (r4 == r21 ? 0 : -1))
            if (r0 == 0) goto L179
            androidx.databinding.f r0 = r1.f30570k
            q8.W2 r4 = r0.p()
            android.widget.LinearLayout r5 = r1.f70427b0
            android.content.res.Resources r0 = r5.getResources()
            float r7 = r0.getDimension(r3)
            r9 = 0
            r6 = 0
            r8 = 0
            r4.u(r5, r6, r7, r8, r9)
        L179:
            return
        L17a:
            r0 = move-exception
            monitor-exit(r30)     // Catch: java.lang.Throwable -> L17a
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70525i0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70525i0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
