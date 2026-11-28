package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class O5 extends p338q8.AbstractC5817b1 implements U8.b.a, U8.c.a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final android.widget.LinearLayout f70717a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f70718b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.apple.android.music.common.views.Monogram f70719c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final android.widget.ImageView f70720d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final android.widget.ImageView f70721e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70722f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70723g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70724h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final U8.b f70725i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final U8.c f70726j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f70727k0;

    public O5(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 8
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 1
            r5.<init>(r6, r7, r2)
            r3 = -1
            r5.f70727k0 = r3
            java.lang.Class<q8.w0> r6 = p338q8.InterfaceC6171w0.class
            r5.k(r6)
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r5.f70717a0 = r6
            r6.setTag(r1)
            r6 = r0[r2]
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            r5.f70718b0 = r6
            r6.setTag(r1)
            r6 = 2
            r3 = r0[r6]
            com.apple.android.music.common.views.Monogram r3 = (com.apple.android.music.common.views.Monogram) r3
            r5.f70719c0 = r3
            r3.setTag(r1)
            r3 = 3
            r3 = r0[r3]
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            r5.f70720d0 = r3
            r3.setTag(r1)
            r3 = 4
            r3 = r0[r3]
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            r5.f70721e0 = r3
            r3.setTag(r1)
            r3 = 5
            r3 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r5.f70722f0 = r3
            r3.setTag(r1)
            r3 = 6
            r3 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r5.f70723g0 = r3
            r3.setTag(r1)
            r3 = 7
            r0 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r5.f70724h0 = r0
            r0.setTag(r1)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r0, r5)
            U8.b r7 = new U8.b
            r7.<init>(r5, r2)
            r5.f70725i0 = r7
            U8.c r7 = new U8.c
            r7.<init>(r5, r6)
            r5.f70726j0 = r7
            r5.x()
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
            long r4 = r2.f70727k0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70727k0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f70727k0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f70727k0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f70727k0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f70727k0 = r4     // Catch: java.lang.Throwable -> L34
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
            long r4 = r2.f70727k0     // Catch: java.lang.Throwable -> L45
            r0 = 32
            long r4 = r4 | r0
            r2.f70727k0 = r4     // Catch: java.lang.Throwable -> L45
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
            com.apple.android.music.common.R0 r3 = r1.f71885Y
            int r0 = r1.f71886Z
            com.apple.android.music.model.CollectionItemView r1 = r1.f71884X
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f71885Y
            int r1 = r2.f71886Z
            com.apple.android.music.model.CollectionItemView r2 = r2.f71884X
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
            r0 = 0
            r1 = 1
            r2 = 92
            if (r2 != r6) goto L20
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            r5.n0(r0, r7)
            r5.f71884X = r7
            monitor-enter(r5)
            long r6 = r5.f70727k0     // Catch: java.lang.Throwable -> L1d
            r3 = 1
            long r6 = r6 | r3
            r5.f70727k0 = r6     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L1d:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1d
            throw r6
        L20:
            r2 = 336(0x150, float:4.71E-43)
            if (r2 != r6) goto L3f
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f71886Z = r6
            monitor-enter(r5)
            long r6 = r5.f70727k0     // Catch: java.lang.Throwable -> L3c
            r3 = 2
            long r6 = r6 | r3
            r5.f70727k0 = r6     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L3c:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L3c
            throw r6
        L3f:
            r2 = 95
            if (r2 != r6) goto L5a
            com.apple.android.music.common.R0 r7 = (com.apple.android.music.common.R0) r7
            r5.f71885Y = r7
            monitor-enter(r5)
            long r6 = r5.f70727k0     // Catch: java.lang.Throwable -> L57
            r3 = 4
            long r6 = r6 | r3
            r5.f70727k0 = r6     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            r5.notifyPropertyChanged(r2)
            r5.b0()
            return r1
        L57:
            r6 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r6
        L5a:
            return r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r40 = this;
            r1 = r40
            monitor-enter(r40)
            long r2 = r1.f70727k0     // Catch: java.lang.Throwable -> L266
            r4 = 0
            r1.f70727k0 = r4     // Catch: java.lang.Throwable -> L266
            monitor-exit(r40)     // Catch: java.lang.Throwable -> L266
            com.apple.android.music.model.CollectionItemView r9 = r1.f71884X
            int r0 = r1.f71886Z
            r6 = 123(0x7b, double:6.1E-322)
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r17 = 113(0x71, double:5.6E-322)
            r11 = 0
            r12 = 73
            r14 = 65
            r16 = 1
            r19 = r4
            r5 = 0
            if (r6 == 0) goto L157
            long r21 = r2 & r14
            int r6 = (r21 > r19 ? 1 : (r21 == r19 ? 0 : -1))
            r21 = 2
            if (r6 == 0) goto L8c
            boolean r22 = p338q8.G0.G(r9)
            int r23 = p338q8.G0.e(r9)
            if (r6 == 0) goto L3f
            if (r22 == 0) goto L3b
            r24 = 1048576(0x100000, double:5.180654E-318)
        L38:
            long r2 = r2 | r24
            goto L3f
        L3b:
            r24 = 524288(0x80000, double:2.590327E-318)
            goto L38
        L3f:
            if (r9 == 0) goto L4e
            boolean r5 = r9.isHiddenOnSocialProfile()
            int r6 = r9.getPosition()
            float r24 = r9.getImageAspectRatio()
            goto L52
        L4e:
            r24 = r5
            r5 = 0
            r6 = 0
        L52:
            long r25 = r2 & r14
            int r25 = (r25 > r19 ? 1 : (r25 == r19 ? 0 : -1))
            if (r25 == 0) goto L62
            if (r5 == 0) goto L5f
            r25 = 1024(0x400, double:5.06E-321)
        L5c:
            long r2 = r2 | r25
            goto L62
        L5f:
            r25 = 512(0x200, double:2.53E-321)
            goto L5c
        L62:
            if (r22 == 0) goto L67
            r22 = 0
            goto L69
        L67:
            r22 = 8
        L69:
            if (r5 == 0) goto L6d
            r5 = 0
            goto L6e
        L6d:
            r5 = 4
        L6e:
            if (r6 <= 0) goto L73
            r6 = r16
            goto L74
        L73:
            r6 = 0
        L74:
            long r25 = r2 & r14
            int r25 = (r25 > r19 ? 1 : (r25 == r19 ? 0 : -1))
            if (r25 == 0) goto L84
            if (r6 == 0) goto L81
            r25 = 256(0x100, double:1.265E-321)
        L7e:
            long r2 = r2 | r25
            goto L84
        L81:
            r25 = 128(0x80, double:6.3E-322)
            goto L7e
        L84:
            if (r6 == 0) goto L89
            r6 = r16
            goto L94
        L89:
            r6 = r21
            goto L94
        L8c:
            r24 = r5
            r5 = 0
            r6 = 0
            r22 = 0
            r23 = 0
        L94:
            long r25 = r2 & r17
            int r25 = (r25 > r19 ? 1 : (r25 == r19 ? 0 : -1))
            if (r25 == 0) goto Lae
            if (r9 == 0) goto La5
            boolean r25 = r9.isExplicit()
            java.lang.String r26 = r9.getTitle()
            goto La9
        La5:
            r26 = r11
            r25 = 0
        La9:
            boolean r27 = com.apple.android.music.collection.mediaapi.controller.b.p(r9)
            goto Lb4
        Lae:
            r26 = r11
            r25 = 0
            r27 = 0
        Lb4:
            long r28 = r2 & r12
            int r28 = (r28 > r19 ? 1 : (r28 == r19 ? 0 : -1))
            if (r28 == 0) goto L13f
            if (r9 == 0) goto Lca
            java.lang.String r11 = r9.getImageUrl()
            int r28 = r9.getContentType()
            r7 = r28
        Lc6:
            r28 = 32768(0x8000, double:1.61895E-319)
            goto Lcc
        Lca:
            r7 = 0
            goto Lc6
        Lcc:
            com.apple.android.music.i0 r8 = com.apple.android.music.EnumC3607i0.e(r9)
            long r30 = r2 & r14
            int r30 = (r30 > r19 ? 1 : (r30 == r19 ? 0 : -1))
            if (r30 == 0) goto L10f
            r10 = 11
            if (r7 != r10) goto Ldf
            r10 = r16
        Ldc:
            r32 = r12
            goto Le1
        Ldf:
            r10 = 0
            goto Ldc
        Le1:
            r12 = 6
            if (r7 != r12) goto Le7
            r12 = r16
            goto Le8
        Le7:
            r12 = 0
        Le8:
            if (r30 == 0) goto Lf4
            if (r10 == 0) goto Lf1
            r34 = 16384(0x4000, double:8.095E-320)
        Lee:
            long r2 = r2 | r34
            goto Lf4
        Lf1:
            r34 = 8192(0x2000, double:4.0474E-320)
            goto Lee
        Lf4:
            long r34 = r2 & r14
            int r13 = (r34 > r19 ? 1 : (r34 == r19 ? 0 : -1))
            if (r13 == 0) goto L106
            if (r12 == 0) goto L102
            r34 = 262144(0x40000, double:1.295163E-318)
        Lff:
            long r2 = r2 | r34
            goto L106
        L102:
            r34 = 131072(0x20000, double:6.4758E-319)
            goto Lff
        L106:
            if (r10 == 0) goto L10b
            r10 = r21
            goto L10c
        L10b:
            r10 = 0
        L10c:
            if (r12 == 0) goto L112
            goto L114
        L10f:
            r32 = r12
            r10 = 0
        L112:
            r21 = 0
        L114:
            r12 = 37
            if (r7 == r12) goto L11b
            r7 = r16
            goto L11c
        L11b:
            r7 = 0
        L11c:
            long r12 = r2 & r32
            int r12 = (r12 > r19 ? 1 : (r12 == r19 ? 0 : -1))
            if (r12 == 0) goto L128
            if (r7 == 0) goto L13c
            r12 = 65536(0x10000, double:3.2379E-319)
            long r2 = r2 | r12
        L128:
            r12 = r8
            r13 = r21
            r36 = r25
            r37 = r27
            r8 = r7
            r7 = r6
            r6 = r24
            r38 = r14
            r14 = r22
            r21 = r38
            r15 = r23
            goto L16d
        L13c:
            long r2 = r2 | r28
            goto L128
        L13f:
            r32 = r12
            r28 = 32768(0x8000, double:1.61895E-319)
            r7 = r14
            r14 = r22
            r21 = r7
            r7 = r6
            r12 = r11
            r15 = r23
            r6 = r24
            r36 = r25
            r37 = r27
            r8 = 0
            r10 = 0
            r13 = 0
            goto L16d
        L157:
            r32 = r12
            r28 = 32768(0x8000, double:1.61895E-319)
            r6 = r5
            r12 = r11
            r26 = r12
            r21 = r14
            r5 = 0
            r7 = 0
            r8 = 0
            r10 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r36 = 0
            r37 = 0
        L16d:
            long r23 = r2 & r28
            int r23 = (r23 > r19 ? 1 : (r23 == r19 ? 0 : -1))
            if (r23 == 0) goto L178
            if (r11 == 0) goto L178
            r23 = r16
            goto L17a
        L178:
            r23 = 0
        L17a:
            long r24 = r2 & r32
            int r24 = (r24 > r19 ? 1 : (r24 == r19 ? 0 : -1))
            if (r24 == 0) goto L196
            if (r8 == 0) goto L183
            goto L185
        L183:
            r16 = r23
        L185:
            if (r24 == 0) goto L191
            if (r16 == 0) goto L18e
            r23 = 4096(0x1000, double:2.0237E-320)
        L18b:
            long r2 = r2 | r23
            goto L191
        L18e:
            r23 = 2048(0x800, double:1.012E-320)
            goto L18b
        L191:
            if (r16 == 0) goto L196
            r31 = 8
            goto L198
        L196:
            r31 = 0
        L198:
            r23 = 64
            long r23 = r2 & r23
            int r8 = (r23 > r19 ? 1 : (r23 == r19 ? 0 : -1))
            if (r8 == 0) goto L1ae
            android.widget.LinearLayout r8 = r1.f70717a0
            U8.b r4 = r1.f70725i0
            r8.setOnClickListener(r4)
            android.widget.LinearLayout r4 = r1.f70717a0
            U8.c r8 = r1.f70726j0
            r4.setOnLongClickListener(r8)
        L1ae:
            long r21 = r2 & r21
            int r4 = (r21 > r19 ? 1 : (r21 == r19 ? 0 : -1))
            if (r4 == 0) goto L20e
            com.apple.android.music.common.CustomImageView r4 = r1.f70718b0
            r4.setAspectRatio(r6)
            com.apple.android.music.common.CustomImageView r4 = r1.f70718b0
            r4.setBadgeContentItem(r9)
            android.widget.ImageView r4 = r1.f70720d0
            r4.setVisibility(r5)
            android.widget.ImageView r4 = r1.f70721e0
            java.text.DateFormat r5 = p338q8.G0.f69971a
            r4.setImageResource(r15)
            android.widget.ImageView r4 = r1.f70721e0
            r4.setVisibility(r14)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70722f0
            r4.setMaxLines(r7)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70722f0
            r4.setMinLines(r10)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70722f0
            p338q8.G0.t(r4, r9)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70722f0
            p338q8.G0.w(r4, r9)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70722f0
            p338q8.G0.D(r4, r9)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70723g0
            r4.setMinLines(r13)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70723g0
            p338q8.G0.D(r4, r9)
            androidx.databinding.f r4 = r1.f30570k
            q8.W2 r4 = r4.p()
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70723g0
            r6 = 0
            r4.d(r5, r9, r6)
            androidx.databinding.f r4 = r1.f30570k
            q8.W2 r4 = r4.p()
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70724h0
            r4.E(r5, r9)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70724h0
            p338q8.G0.D(r4, r9)
        L20e:
            long r4 = r2 & r32
            int r4 = (r4 > r19 ? 1 : (r4 == r19 ? 0 : -1))
            if (r4 == 0) goto L231
            androidx.databinding.f r4 = r1.f30570k
            r6 = r4
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f70718b0
            r13 = 0
            r14 = 0
            r10 = 0
            r8 = r11
            r11 = r12
            r12 = 0
            r15 = 0
            r16 = 0
            r4 = r26
            r5 = r31
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            com.apple.android.music.common.views.Monogram r6 = r1.f70719c0
            r6.setVisibility(r5)
            goto L233
        L231:
            r4 = r26
        L233:
            r5 = 81
            long r5 = r5 & r2
            int r5 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r5 == 0) goto L244
            com.apple.android.music.common.views.Monogram r5 = r1.f70719c0
            r5.setUserName(r4)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70722f0
            I2.e.a(r5, r4)
        L244:
            long r5 = r2 & r17
            int r5 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r5 == 0) goto L253
            com.apple.android.music.common.views.CustomTextView r5 = r1.f70722f0
            r6 = r36
            r7 = r37
            p338q8.T1.a(r5, r6, r7, r4)
        L253:
            r4 = 67
            long r2 = r2 & r4
            int r2 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r2 == 0) goto L265
            androidx.databinding.f r2 = r1.f30570k
            q8.W2 r2 = r2.p()
            com.apple.android.music.common.views.CustomTextView r1 = r1.f70723g0
            r2.a(r0, r1, r9)
        L265:
            return
        L266:
            r0 = move-exception
            monitor-exit(r40)     // Catch: java.lang.Throwable -> L266
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70727k0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70727k0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
