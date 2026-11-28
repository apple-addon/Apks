package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class R5 extends p338q8.AbstractC5817b1 implements U8.b.a, U8.c.a {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final android.widget.LinearLayout f70991a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f70992b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70993c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f70994d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final U8.b f70995e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final U8.c f70996f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public long f70997g0;

    public R5(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            r0 = 4
            r1 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r0, r1, r1)
            r2 = 1
            r5.<init>(r6, r7, r2)
            r3 = -1
            r5.f70997g0 = r3
            r6 = 0
            r6 = r0[r6]
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r5.f70991a0 = r6
            r6.setTag(r1)
            r6 = r0[r2]
            com.apple.android.music.common.CustomImageView r6 = (com.apple.android.music.common.CustomImageView) r6
            r5.f70992b0 = r6
            r6.setTag(r1)
            r6 = 2
            r3 = r0[r6]
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r5.f70993c0 = r3
            r3.setTag(r1)
            r3 = 3
            r0 = r0[r3]
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r5.f70994d0 = r0
            r0.setTag(r1)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r0, r5)
            U8.b r7 = new U8.b
            r7.<init>(r5, r2)
            r5.f70995e0 = r7
            U8.c r7 = new U8.c
            r7.<init>(r5, r6)
            r5.f70996f0 = r7
            r5.x()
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
            long r4 = r2.f70997g0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70997g0 = r4     // Catch: java.lang.Throwable -> L12
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            return r3
        L12:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L12
            throw r3
        L15:
            r5 = 68
            if (r4 != r5) goto L26
            monitor-enter(r2)
            long r4 = r2.f70997g0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f70997g0 = r4     // Catch: java.lang.Throwable -> L23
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
            long r4 = r2.f70997g0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f70997g0 = r4     // Catch: java.lang.Throwable -> L34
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
            r0 = 1
            r1 = 336(0x150, float:4.71E-43)
            if (r1 != r6) goto L20
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r6 = r7.intValue()
            r5.f71886Z = r6
            monitor-enter(r5)
            long r6 = r5.f70997g0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f70997g0 = r6     // Catch: java.lang.Throwable -> L1d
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
            r5.f71884X = r7
            monitor-enter(r5)
            long r6 = r5.f70997g0     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            long r6 = r6 | r3
            r5.f70997g0 = r6     // Catch: java.lang.Throwable -> L3c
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
            r5.f71885Y = r7
            monitor-enter(r5)
            long r6 = r5.f70997g0     // Catch: java.lang.Throwable -> L57
            r3 = 4
            long r6 = r6 | r3
            r5.f70997g0 = r6     // Catch: java.lang.Throwable -> L57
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
            r22 = this;
            r1 = r22
            monitor-enter(r22)
            long r2 = r1.f70997g0     // Catch: java.lang.Throwable -> L110
            r4 = 0
            r1.f70997g0 = r4     // Catch: java.lang.Throwable -> L110
            monitor-exit(r22)     // Catch: java.lang.Throwable -> L110
            com.apple.android.music.model.CollectionItemView r9 = r1.f71884X
            r6 = 57
            long r6 = r6 & r2
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r6 = 33
            r10 = 49
            r12 = 41
            r8 = 0
            r14 = 0
            if (r0 == 0) goto L9e
            long r15 = r2 & r10
            int r0 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r15 = 1
            if (r0 == 0) goto L3e
            if (r9 == 0) goto L29
            java.lang.String r16 = r9.getSecondarySubTitle()
            goto L2b
        L29:
            r16 = r8
        L2b:
            if (r16 != 0) goto L30
            r17 = r15
            goto L32
        L30:
            r17 = r14
        L32:
            if (r0 == 0) goto L42
            if (r17 == 0) goto L3b
            r18 = 2048(0x800, double:1.012E-320)
        L38:
            long r2 = r2 | r18
            goto L42
        L3b:
            r18 = 1024(0x400, double:5.06E-321)
            goto L38
        L3e:
            r16 = r8
            r17 = r14
        L42:
            long r18 = r2 & r12
            int r0 = (r18 > r4 ? 1 : (r18 == r4 ? 0 : -1))
            if (r0 == 0) goto L80
            if (r9 == 0) goto L4f
            java.lang.String r18 = r9.getCaption()
            goto L51
        L4f:
            r18 = r8
        L51:
            if (r18 == 0) goto L56
            r19 = r15
            goto L58
        L56:
            r19 = r14
        L58:
            if (r18 != 0) goto L5b
            goto L5c
        L5b:
            r15 = r14
        L5c:
            if (r0 == 0) goto L68
            if (r19 == 0) goto L65
            r20 = 512(0x200, double:2.53E-321)
        L62:
            long r2 = r2 | r20
            goto L68
        L65:
            r20 = 256(0x100, double:1.265E-321)
            goto L62
        L68:
            long r20 = r2 & r12
            int r0 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r0 == 0) goto L78
            if (r15 == 0) goto L75
            r20 = 128(0x80, double:6.3E-322)
        L72:
            long r2 = r2 | r20
            goto L78
        L75:
            r20 = 64
            goto L72
        L78:
            if (r19 == 0) goto L7b
            goto L7d
        L7b:
            r14 = 8
        L7d:
            r0 = r14
            r14 = r15
            goto L83
        L80:
            r18 = r8
            r0 = r14
        L83:
            long r19 = r2 & r6
            int r15 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r15 == 0) goto L9a
            if (r9 == 0) goto L9a
            java.lang.String r15 = "subscriptionHero"
            r19 = r4
            java.lang.String r4 = "subscriptionCover"
            java.lang.String[] r4 = new java.lang.String[]{r15, r4}
            java.lang.String r4 = r9.getImageUrlWithEditorialType(r4)
            goto La8
        L9a:
            r19 = r4
            r4 = r8
            goto La8
        L9e:
            r19 = r4
            r4 = r8
            r16 = r4
            r18 = r16
            r0 = r14
            r17 = r0
        La8:
            long r12 = r12 & r2
            int r5 = (r12 > r19 ? 1 : (r12 == r19 ? 0 : -1))
            if (r5 == 0) goto Lb6
            if (r14 == 0) goto Lb1
            java.lang.String r18 = ""
        Lb1:
            android.text.Spanned r12 = android.text.Html.fromHtml(r18)
            goto Lb7
        Lb6:
            r12 = r8
        Lb7:
            long r10 = r10 & r2
            int r18 = (r10 > r19 ? 1 : (r10 == r19 ? 0 : -1))
            if (r18 == 0) goto Lc4
            if (r17 == 0) goto Lc0
            java.lang.String r16 = ""
        Lc0:
            android.text.Spanned r8 = android.text.Html.fromHtml(r16)
        Lc4:
            r10 = 32
            long r10 = r10 & r2
            int r10 = (r10 > r19 ? 1 : (r10 == r19 ? 0 : -1))
            if (r10 == 0) goto Ld9
            android.widget.LinearLayout r10 = r1.f70991a0
            U8.b r11 = r1.f70995e0
            r10.setOnClickListener(r11)
            android.widget.LinearLayout r10 = r1.f70991a0
            U8.c r11 = r1.f70996f0
            r10.setOnLongClickListener(r11)
        Ld9:
            long r2 = r2 & r6
            int r2 = (r2 > r19 ? 1 : (r2 == r19 ? 0 : -1))
            if (r2 == 0) goto Lfa
            com.apple.android.music.common.CustomImageView r2 = r1.f70992b0
            r2.setBadgeContentItem(r9)
            androidx.databinding.f r2 = r1.f30570k
            r6 = r2
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f70992b0
            j7.a r10 = p199j7.a.SPECIFIC_RECTANGLE
            r13 = 0
            r14 = 0
            r11 = 0
            r2 = r12
            r12 = 0
            r15 = 0
            r16 = 0
            r3 = r8
            r8 = r4
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto Lfc
        Lfa:
            r3 = r8
            r2 = r12
        Lfc:
            if (r5 == 0) goto L108
            com.apple.android.music.common.views.CustomTextView r4 = r1.f70993c0
            I2.e.a(r4, r2)
            com.apple.android.music.common.views.CustomTextView r2 = r1.f70993c0
            r2.setVisibility(r0)
        L108:
            if (r18 == 0) goto L10f
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70994d0
            I2.e.a(r0, r3)
        L10f:
            return
        L110:
            r0 = move-exception
            monitor-exit(r22)     // Catch: java.lang.Throwable -> L110
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70997g0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70997g0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
