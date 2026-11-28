package p338q8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Kd extends p338q8.Jd implements U8.b.a, U8.c.a {

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final U8.b f70378i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final U8.c f70379j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public long f70380k0;

    public Kd(androidx.databinding.f r15, android.view.View r16) {
            r14 = this;
            r2 = r16
            r0 = 8
            r11 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r15, r2, r0, r11, r11)
            r1 = 6
            r1 = r0[r1]
            r3 = r1
            android.widget.ImageView r3 = (android.widget.ImageView) r3
            r1 = 5
            r1 = r0[r1]
            r4 = r1
            com.apple.android.music.common.views.TintableImageView r4 = (com.apple.android.music.common.views.TintableImageView) r4
            r1 = 7
            r1 = r0[r1]
            r5 = r1
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            r1 = 0
            r1 = r0[r1]
            r6 = r1
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r12 = 1
            r1 = r0[r12]
            r7 = r1
            com.apple.android.music.common.views.TintableImageView r7 = (com.apple.android.music.common.views.TintableImageView) r7
            r1 = 4
            r1 = r0[r1]
            r8 = r1
            com.apple.android.music.common.views.CustomTextView r8 = (com.apple.android.music.common.views.CustomTextView) r8
            r13 = 2
            r1 = r0[r13]
            r9 = r1
            com.apple.android.music.common.views.CustomTextView r9 = (com.apple.android.music.common.views.CustomTextView) r9
            r1 = 3
            r0 = r0[r1]
            r10 = r0
            com.apple.android.music.common.views.CustomTextView r10 = (com.apple.android.music.common.views.CustomTextView) r10
            r0 = r14
            r1 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r3 = -1
            r14.f70380k0 = r3
            java.lang.Class<q8.w0> r15 = p338q8.InterfaceC6171w0.class
            r14.k(r15)
            android.widget.ImageView r15 = r14.f70289X
            r15.setTag(r11)
            com.apple.android.music.common.views.TintableImageView r15 = r14.f70290Y
            r15.setTag(r11)
            android.widget.ImageView r15 = r14.f70291Z
            r15.setTag(r11)
            android.widget.LinearLayout r15 = r14.f70292a0
            r15.setTag(r11)
            com.apple.android.music.common.views.TintableImageView r15 = r14.f70293b0
            r15.setTag(r11)
            com.apple.android.music.common.views.CustomTextView r15 = r14.f70294c0
            r15.setTag(r11)
            com.apple.android.music.common.views.CustomTextView r15 = r14.f70295d0
            r15.setTag(r11)
            com.apple.android.music.common.views.CustomTextView r15 = r14.f70296e0
            r15.setTag(r11)
            r15 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r2.setTag(r15, r14)
            U8.b r15 = new U8.b
            r15.<init>(r14, r12)
            r14.f70378i0 = r15
            U8.c r15 = new U8.c
            r15.<init>(r14, r13)
            r14.f70379j0 = r15
            r14.x()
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
            long r4 = r2.f70380k0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f70380k0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f70380k0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f70380k0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 423(0x1a7, float:5.93E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f70380k0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f70380k0 = r4     // Catch: java.lang.Throwable -> L34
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
            com.apple.android.music.common.R0 r3 = r1.f70298g0
            int r0 = r1.f70299h0
            com.apple.android.music.model.CollectionItemView r1 = r1.f70297f0
            if (r3 == 0) goto Lb
            r3.z(r0, r2, r1)
        Lb:
            return
    }

    @Override // U8.c.a
    public final boolean c(android.view.View r3) {
            r2 = this;
            com.apple.android.music.common.R0 r0 = r2.f70298g0
            int r1 = r2.f70299h0
            com.apple.android.music.model.CollectionItemView r2 = r2.f70297f0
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
            r5.f70299h0 = r6
            monitor-enter(r5)
            long r6 = r5.f70380k0     // Catch: java.lang.Throwable -> L1d
            r2 = 2
            long r6 = r6 | r2
            r5.f70380k0 = r6     // Catch: java.lang.Throwable -> L1d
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
            r5.f70297f0 = r7
            monitor-enter(r5)
            long r6 = r5.f70380k0     // Catch: java.lang.Throwable -> L3c
            r3 = 1
            long r6 = r6 | r3
            r5.f70380k0 = r6     // Catch: java.lang.Throwable -> L3c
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
            r5.f70298g0 = r7
            monitor-enter(r5)
            long r6 = r5.f70380k0     // Catch: java.lang.Throwable -> L57
            r3 = 4
            long r6 = r6 | r3
            r5.f70380k0 = r6     // Catch: java.lang.Throwable -> L57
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
            r32 = this;
            r1 = r32
            monitor-enter(r32)
            long r2 = r1.f70380k0     // Catch: java.lang.Throwable -> L234
            r4 = 0
            r1.f70380k0 = r4     // Catch: java.lang.Throwable -> L234
            monitor-exit(r32)     // Catch: java.lang.Throwable -> L234
            com.apple.android.music.model.CollectionItemView r0 = r1.f70297f0
            r6 = 57
            long r6 = r6 & r2
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r7 = 0
            r8 = 41
            r10 = 33
            r12 = 49
            if (r6 == 0) goto L147
            long r15 = r2 & r12
            int r6 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            r15 = 8
            r16 = 1
            if (r6 == 0) goto L5d
            if (r0 == 0) goto L2b
            java.lang.String r17 = r0.getSubTitle()
            goto L2d
        L2b:
            r17 = 0
        L2d:
            if (r17 == 0) goto L32
            r18 = r16
            goto L34
        L32:
            r18 = r7
        L34:
            if (r17 != 0) goto L39
            r19 = r16
            goto L3b
        L39:
            r19 = r7
        L3b:
            if (r6 == 0) goto L47
            if (r18 == 0) goto L44
            r20 = 512(0x200, double:2.53E-321)
        L41:
            long r2 = r2 | r20
            goto L47
        L44:
            r20 = 256(0x100, double:1.265E-321)
            goto L41
        L47:
            long r20 = r2 & r12
            int r6 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r6 == 0) goto L57
            if (r19 == 0) goto L54
            r20 = 2048(0x800, double:1.012E-320)
        L51:
            long r2 = r2 | r20
            goto L57
        L54:
            r20 = 1024(0x400, double:5.06E-321)
            goto L51
        L57:
            if (r18 == 0) goto L5b
            r6 = r7
            goto L62
        L5b:
            r6 = r15
            goto L62
        L5d:
            r6 = r7
            r19 = r6
            r17 = 0
        L62:
            long r20 = r2 & r10
            int r18 = (r20 > r4 ? 1 : (r20 == r4 ? 0 : -1))
            if (r18 == 0) goto Lf5
            int r20 = p338q8.I8.f70159b
            r20 = r4
            boolean r4 = r0 instanceof com.apple.android.music.model.CommonHeaderCollectionItem
            if (r4 == 0) goto L7b
            r5 = r0
            com.apple.android.music.model.CommonHeaderCollectionItem r5 = (com.apple.android.music.model.CommonHeaderCollectionItem) r5
            boolean r5 = r5.isShowChevronIcon()
            if (r5 == 0) goto L7b
            r5 = r7
            goto L7c
        L7b:
            r5 = r15
        L7c:
            if (r4 == 0) goto L8c
            r22 = r0
            com.apple.android.music.model.CommonHeaderCollectionItem r22 = (com.apple.android.music.model.CommonHeaderCollectionItem) r22
            boolean r22 = r22.isSubMenuExpanded()
            if (r22 == 0) goto L8c
            r22 = 2131231532(0x7f08032c, float:1.8079148E38)
            goto L8f
        L8c:
            r22 = 2131231533(0x7f08032d, float:1.807915E38)
        L8f:
            if (r4 == 0) goto L9e
            r23 = r0
            com.apple.android.music.model.CommonHeaderCollectionItem r23 = (com.apple.android.music.model.CommonHeaderCollectionItem) r23
            boolean r23 = r23.isShowCheckMark()
            if (r23 == 0) goto L9e
            r23 = r7
            goto La0
        L9e:
            r23 = r15
        La0:
            if (r4 == 0) goto Laf
            r24 = r0
            com.apple.android.music.model.CommonHeaderCollectionItem r24 = (com.apple.android.music.model.CommonHeaderCollectionItem) r24
            boolean r24 = r24.isShowArrowUpForward()
            if (r24 == 0) goto Laf
            r24 = r7
            goto Lb1
        Laf:
            r24 = r15
        Lb1:
            if (r4 == 0) goto Lbb
            r4 = r0
            com.apple.android.music.model.CommonHeaderCollectionItem r4 = (com.apple.android.music.model.CommonHeaderCollectionItem) r4
            java.lang.String r4 = r4.getSubmenuItemSubTitle()
            goto Lbc
        Lbb:
            r4 = 0
        Lbc:
            if (r0 == 0) goto Lc3
            android.graphics.drawable.Drawable r25 = r0.getIconDrawable()
            goto Lc5
        Lc3:
            r25 = 0
        Lc5:
            if (r4 != 0) goto Lca
            r26 = r16
            goto Lcc
        Lca:
            r26 = r7
        Lcc:
            if (r4 == 0) goto Lcf
            goto Ld1
        Lcf:
            r16 = r7
        Ld1:
            if (r18 == 0) goto Ldd
            if (r26 == 0) goto Lda
            r27 = 8192(0x2000, double:4.0474E-320)
        Ld7:
            long r2 = r2 | r27
            goto Ldd
        Lda:
            r27 = 4096(0x1000, double:2.0237E-320)
            goto Ld7
        Ldd:
            long r27 = r2 & r10
            int r18 = (r27 > r20 ? 1 : (r27 == r20 ? 0 : -1))
            if (r18 == 0) goto Led
            if (r16 == 0) goto Lea
            r27 = 128(0x80, double:6.3E-322)
        Le7:
            long r2 = r2 | r27
            goto Led
        Lea:
            r27 = 64
            goto Le7
        Led:
            if (r16 == 0) goto Lf0
            goto Lf1
        Lf0:
            r7 = r15
        Lf1:
            r15 = r7
            r7 = r26
            goto L102
        Lf5:
            r20 = r4
            r5 = r7
            r15 = r5
            r22 = r15
            r23 = r22
            r24 = r23
            r4 = 0
            r25 = 0
        L102:
            long r26 = r2 & r8
            int r16 = (r26 > r20 ? 1 : (r26 == r20 ? 0 : -1))
            if (r16 == 0) goto L12c
            if (r0 == 0) goto L12c
            java.lang.String r16 = r0.getTitle()
            r14 = r25
            r29 = r15
            r15 = r5
            r5 = r7
            r7 = r19
            r18 = r10
            r10 = r23
            r11 = r6
            r6 = r24
            r30 = r8
            r9 = r29
            r8 = r22
            r22 = r12
            r12 = r16
            r13 = r17
        L129:
            r16 = r30
            goto L15a
        L12c:
            r14 = r25
            r29 = r15
            r15 = r5
            r5 = r7
            r7 = r19
            r18 = r10
            r10 = r23
            r11 = r6
            r6 = r24
            r30 = r8
            r9 = r29
            r8 = r22
            r22 = r12
            r13 = r17
            r12 = 0
            goto L129
        L147:
            r20 = r4
            r5 = r7
            r6 = r5
            r15 = r6
            r16 = r8
            r18 = r10
            r22 = r12
            r4 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r8 = r15
            r9 = r8
            r10 = r9
            r11 = r10
        L15a:
            long r22 = r2 & r22
            int r22 = (r22 > r20 ? 1 : (r22 == r20 ? 0 : -1))
            if (r22 == 0) goto L169
            if (r7 == 0) goto L164
            java.lang.String r13 = ""
        L164:
            android.text.Spanned r7 = android.text.Html.fromHtml(r13)
            goto L16a
        L169:
            r7 = 0
        L16a:
            long r18 = r2 & r18
            int r13 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
            if (r13 == 0) goto L179
            if (r5 == 0) goto L174
            java.lang.String r4 = ""
        L174:
            android.text.Spanned r4 = android.text.Html.fromHtml(r4)
            goto L17a
        L179:
            r4 = 0
        L17a:
            if (r13 == 0) goto L207
            android.widget.ImageView r5 = r1.f70289X
            r5.setVisibility(r6)
            com.apple.android.music.common.views.TintableImageView r5 = r1.f70290Y
            r5.setVisibility(r10)
            android.widget.ImageView r5 = r1.f70291Z
            java.text.DateFormat r6 = p338q8.G0.f69971a
            r5.setImageResource(r8)
            android.widget.ImageView r5 = r1.f70291Z
            r5.setVisibility(r15)
            androidx.databinding.f r5 = r1.f30570k
            r5.p()
            com.apple.android.music.common.views.TintableImageView r5 = r1.f70293b0
            r5.setImageDrawable(r14)
            androidx.databinding.f r5 = r1.f30570k
            r5.p()
            com.apple.android.music.common.views.TintableImageView r5 = r1.f70293b0
            boolean r6 = r0 instanceof com.apple.android.music.model.CommonHeaderCollectionItem
            if (r6 == 0) goto L1c3
            r6 = r0
            com.apple.android.music.model.CommonHeaderCollectionItem r6 = (com.apple.android.music.model.CommonHeaderCollectionItem) r6
            boolean r6 = r6.isEnabled()
            if (r6 != 0) goto L1ed
            android.content.Context r6 = r5.getContext()
            android.content.res.Resources r6 = r6.getResources()
            r8 = 2131100658(0x7f0603f2, float:1.7813704E38)
            int r6 = r6.getColor(r8)
            r5.setTintColor(r6)
            goto L1ed
        L1c3:
            int r6 = r0.getContentType()
            if (r6 != 0) goto L1ed
            r5.getClass()
            r6 = -16842919(0xfffffffffefeff59, float:-1.6947488E38)
            int[] r6 = new int[]{r6}
            r8 = 16842919(0x10100a7, float:2.3694026E-38)
            int[] r8 = new int[]{r8}
            int[][] r6 = new int[][]{r6, r8}
            r8 = 16777215(0xffffff, float:2.3509886E-38)
            int[] r8 = new int[]{r8, r8}
            android.content.res.ColorStateList r10 = new android.content.res.ColorStateList
            r10.<init>(r6, r8)
            r5.setColorFilter(r10)
        L1ed:
            androidx.databinding.f r5 = r1.f30570k
            r5.p()
            androidx.databinding.f r5 = r1.f30570k
            q8.W2 r5 = r5.p()
            com.apple.android.music.common.views.CustomTextView r6 = r1.f70295d0
            r5.s(r6, r0)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70296e0
            I2.e.a(r0, r4)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70296e0
            r0.setVisibility(r9)
        L207:
            r4 = 32
            long r4 = r4 & r2
            int r0 = (r4 > r20 ? 1 : (r4 == r20 ? 0 : -1))
            if (r0 == 0) goto L21c
            android.widget.LinearLayout r0 = r1.f70292a0
            U8.b r4 = r1.f70378i0
            r0.setOnClickListener(r4)
            android.widget.LinearLayout r0 = r1.f70292a0
            U8.c r4 = r1.f70379j0
            r0.setOnLongClickListener(r4)
        L21c:
            if (r22 == 0) goto L228
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70294c0
            I2.e.a(r0, r7)
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70294c0
            r0.setVisibility(r11)
        L228:
            long r2 = r2 & r16
            int r0 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
            if (r0 == 0) goto L233
            com.apple.android.music.common.views.CustomTextView r0 = r1.f70295d0
            I2.e.a(r0, r12)
        L233:
            return
        L234:
            r0 = move-exception
            monitor-exit(r32)     // Catch: java.lang.Throwable -> L234
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f70380k0     // Catch: java.lang.Throwable -> Lc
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
            r2.f70380k0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
