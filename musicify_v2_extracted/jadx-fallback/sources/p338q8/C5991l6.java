package p338q8;

/* JADX INFO: renamed from: q8.l6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5991l6 extends p338q8.I2 {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final androidx.databinding.ViewDataBinding.f f72859e0 = null;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final p338q8.AbstractC6008m6 f72860c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f72861d0;

    static {
            androidx.databinding.ViewDataBinding$f r0 = new androidx.databinding.ViewDataBinding$f
            r1 = 4
            r0.<init>(r1)
            p338q8.C5991l6.f72859e0 = r0
            java.lang.String r1 = "header_page_b_common"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r2 = 3
            int[] r2 = new int[]{r2}
            r3 = 2131559340(0x7f0d03ac, float:1.8744021E38)
            int[] r3 = new int[]{r3}
            r4 = 0
            r0.a(r4, r1, r2, r3)
            return
    }

    public C5991l6(androidx.databinding.f r10, android.view.View r11) {
            r9 = this;
            androidx.databinding.ViewDataBinding$f r0 = p338q8.C5991l6.f72859e0
            r1 = 4
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r10, r11, r1, r0, r2)
            r1 = 0
            r1 = r0[r1]
            r6 = r1
            android.widget.LinearLayout r6 = (android.widget.LinearLayout) r6
            r1 = 2
            r1 = r0[r1]
            r7 = r1
            com.apple.android.music.common.CustomImageView r7 = (com.apple.android.music.common.CustomImageView) r7
            r1 = 1
            r1 = r0[r1]
            r8 = r1
            com.apple.android.music.common.CustomImageView r8 = (com.apple.android.music.common.CustomImageView) r8
            r3 = r9
            r4 = r10
            r5 = r11
            r3.<init>(r4, r5, r6, r7, r8)
            r9 = -1
            r3.f72861d0 = r9
            android.view.View r9 = r3.f70142Z
            android.widget.LinearLayout r9 = (android.widget.LinearLayout) r9
            r9.setTag(r2)
            java.lang.Object r9 = r3.f70143a0
            com.apple.android.music.common.CustomImageView r9 = (com.apple.android.music.common.CustomImageView) r9
            r9.setTag(r2)
            android.view.View r9 = r3.f70140X
            com.apple.android.music.common.CustomImageView r9 = (com.apple.android.music.common.CustomImageView) r9
            r9.setTag(r2)
            r9 = 3
            r9 = r0[r9]
            q8.m6 r9 = (p338q8.AbstractC6008m6) r9
            r3.f72860c0 = r9
            if (r9 == 0) goto L44
            r9.l = r3
        L44:
            r9 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r5.setTag(r9, r3)
            r3.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r4, int r5, java.lang.Object r6) {
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L28
            if (r4 == r0) goto L6
            goto L39
        L6:
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            if (r5 != 0) goto L17
            monitor-enter(r3)
            long r4 = r3.f72861d0     // Catch: java.lang.Throwable -> L14
            r1 = 2
            long r4 = r4 | r1
            r3.f72861d0 = r4     // Catch: java.lang.Throwable -> L14
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            return r0
        L14:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L14
            throw r4
        L17:
            r4 = 190(0xbe, float:2.66E-43)
            if (r5 != r4) goto L39
            monitor-enter(r3)
            long r4 = r3.f72861d0     // Catch: java.lang.Throwable -> L25
            r1 = 8
            long r4 = r4 | r1
            r3.f72861d0 = r4     // Catch: java.lang.Throwable -> L25
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            return r0
        L25:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L25
            throw r4
        L28:
            com.apple.android.music.model.Editor r6 = (com.apple.android.music.model.Editor) r6
            if (r5 != 0) goto L39
            monitor-enter(r3)
            long r4 = r3.f72861d0     // Catch: java.lang.Throwable -> L36
            r1 = 1
            long r4 = r4 | r1
            r3.f72861d0 = r4     // Catch: java.lang.Throwable -> L36
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L36
            return r0
        L36:
            r4 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L36
            throw r4
        L39:
            r3 = 0
            return r3
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int r5, java.lang.Object r6) {
            r4 = this;
            r0 = 1
            r1 = 92
            if (r1 != r5) goto L1f
            com.apple.android.music.model.CollectionItemView r6 = (com.apple.android.music.model.CollectionItemView) r6
            r4.n0(r0, r6)
            r4.f70141Y = r6
            monitor-enter(r4)
            long r5 = r4.f72861d0     // Catch: java.lang.Throwable -> L1c
            r2 = 2
            long r5 = r5 | r2
            r4.f72861d0 = r5     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1c
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L1c:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1c
            throw r5
        L1f:
            r1 = 95
            if (r1 != r5) goto L3a
            com.apple.android.music.common.r r6 = (com.apple.android.music.common.r) r6
            r4.f70144b0 = r6
            monitor-enter(r4)
            long r5 = r4.f72861d0     // Catch: java.lang.Throwable -> L37
            r2 = 4
            long r5 = r5 | r2
            r4.f72861d0 = r5     // Catch: java.lang.Throwable -> L37
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L37
            r4.notifyPropertyChanged(r1)
            r4.b0()
            return r0
        L37:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L37
            throw r5
        L3a:
            r4 = 0
            return r4
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
            r40 = this;
            r1 = r40
            r0 = 1
            monitor-enter(r40)
            long r2 = r1.f72861d0     // Catch: java.lang.Throwable -> L1e4
            r4 = 0
            r1.f72861d0 = r4     // Catch: java.lang.Throwable -> L1e4
            monitor-exit(r40)     // Catch: java.lang.Throwable -> L1e4
            java.io.Serializable r6 = r1.f70141Y
            r10 = r6
            com.apple.android.music.model.CollectionItemView r10 = (com.apple.android.music.model.CollectionItemView) r10
            java.lang.Object r6 = r1.f70144b0
            com.apple.android.music.common.r r6 = (com.apple.android.music.common.r) r6
            r7 = 27
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r11 = 11
            r12 = 12
            r13 = 18
            r15 = 512(0x200, double:2.53E-321)
            r17 = 8
            r18 = 19
            r20 = 0
            r21 = r4
            r4 = 0
            if (r7 == 0) goto Lb6
            long r23 = r2 & r18
            int r5 = (r23 > r21 ? 1 : (r23 == r21 ? 0 : -1))
            if (r5 == 0) goto L41
            boolean r7 = r10 instanceof com.apple.android.music.model.Editor
            r23 = r7 ^ 1
            if (r5 == 0) goto L43
            if (r7 != 0) goto L3f
            r24 = 1024(0x400, double:5.06E-321)
            long r2 = r2 | r24
            goto L43
        L3f:
            long r2 = r2 | r15
            goto L43
        L41:
            r23 = r4
        L43:
            long r24 = r2 & r13
            int r5 = (r24 > r21 ? 1 : (r24 == r21 ? 0 : -1))
            if (r5 == 0) goto L9b
            java.text.DateFormat r7 = p338q8.G0.f69971a
            int r7 = r10.getContentType()
            r24 = 26
            r8 = 10
            if (r7 == r8) goto L6a
            int r7 = r10.getContentType()
            if (r7 == r12) goto L6a
            int r7 = r10.getContentType()
            r8 = 6
            if (r7 == r8) goto L6a
            int r7 = r10.getContentType()
            if (r7 == r11) goto L6a
            r7 = r0
            goto L6b
        L6a:
            r7 = r4
        L6b:
            java.lang.String r8 = r10.getTitle()
            if (r8 != 0) goto L74
            r8 = r17
            goto L75
        L74:
            r8 = r4
        L75:
            java.lang.String r9 = "bannerUber"
            r26 = r13
            java.lang.String r13 = "subscriptionCover"
            java.lang.String[] r9 = new java.lang.String[]{r9, r13}
            java.lang.String r9 = r10.getImageUrlWithEditorialType(r9)
            if (r9 != 0) goto L87
            r13 = r0
            goto L88
        L87:
            r13 = r4
        L88:
            if (r5 == 0) goto L94
            if (r13 == 0) goto L91
            r28 = 4096(0x1000, double:2.0237E-320)
        L8e:
            long r2 = r2 | r28
            goto L94
        L91:
            r28 = 2048(0x800, double:1.012E-320)
            goto L8e
        L94:
            if (r13 == 0) goto L99
            r5 = r17
            goto La4
        L99:
            r5 = r4
            goto La4
        L9b:
            r26 = r13
            r24 = 26
            r5 = r4
            r7 = r5
            r8 = r7
            r9 = r20
        La4:
            long r13 = r2 & r24
            int r13 = (r13 > r21 ? 1 : (r13 == r21 ? 0 : -1))
            if (r13 == 0) goto Lb3
            if (r10 == 0) goto Lb3
            java.lang.String r13 = r10.getImageUrl()
            r30 = r13
            goto Lc3
        Lb3:
            r30 = r20
            goto Lc3
        Lb6:
            r26 = r13
            r24 = 26
            r5 = r4
            r7 = r5
            r8 = r7
            r23 = r8
            r9 = r20
            r30 = r9
        Lc3:
            long r13 = r2 & r15
            int r13 = (r13 > r21 ? 1 : (r13 == r21 ? 0 : -1))
            if (r13 == 0) goto Le2
            if (r10 == 0) goto Lcf
            r13 = r10
            com.apple.android.music.model.Editor r13 = (com.apple.android.music.model.Editor) r13
            goto Ld1
        Lcf:
            r13 = r20
        Ld1:
            r1.n0(r4, r13)
            if (r13 == 0) goto Lda
            com.apple.android.music.model.Editor$BrandType r20 = r13.getBrandType()
        Lda:
            r13 = r20
            com.apple.android.music.model.Editor$BrandType r14 = com.apple.android.music.model.Editor.BrandType.SHOW
            if (r13 == r14) goto Le2
            r13 = r0
            goto Le3
        Le2:
            r13 = r4
        Le3:
            long r14 = r2 & r18
            int r14 = (r14 > r21 ? 1 : (r14 == r21 ? 0 : -1))
            r15 = 16384(0x4000, double:8.095E-320)
            if (r14 == 0) goto Lf9
            if (r23 == 0) goto Lee
            r13 = r0
        Lee:
            if (r14 == 0) goto Lfa
            if (r13 == 0) goto Lf4
            long r2 = r2 | r15
            goto Lfa
        Lf4:
            r28 = 8192(0x2000, double:4.0474E-320)
            long r2 = r2 | r28
            goto Lfa
        Lf9:
            r13 = r4
        Lfa:
            long r28 = r2 & r15
            int r14 = (r28 > r21 ? 1 : (r28 == r21 ? 0 : -1))
            r28 = 32
            if (r14 == 0) goto L11b
            if (r10 == 0) goto L10a
            int r20 = r10.getContentType()
            r4 = r20
        L10a:
            if (r4 != r11) goto L10e
            r11 = r0
            goto L10f
        L10e:
            r11 = 0
        L10f:
            if (r14 == 0) goto L11d
            if (r11 == 0) goto L118
            r31 = 64
            long r2 = r2 | r31
            goto L11d
        L118:
            long r2 = r2 | r28
            goto L11d
        L11b:
            r4 = 0
            r11 = 0
        L11d:
            long r28 = r2 & r28
            int r14 = (r28 > r21 ? 1 : (r28 == r21 ? 0 : -1))
            if (r14 == 0) goto L127
            if (r4 != r12) goto L127
            r4 = r0
            goto L128
        L127:
            r4 = 0
        L128:
            long r14 = r2 & r15
            int r12 = (r14 > r21 ? 1 : (r14 == r21 ? 0 : -1))
            if (r12 == 0) goto L132
            if (r11 == 0) goto L133
            r4 = r0
            goto L133
        L132:
            r4 = 0
        L133:
            long r11 = r2 & r18
            int r11 = (r11 > r21 ? 1 : (r11 == r21 ? 0 : -1))
            if (r11 == 0) goto L14f
            if (r13 == 0) goto L13c
            goto L13d
        L13c:
            r4 = 0
        L13d:
            if (r11 == 0) goto L148
            if (r4 == 0) goto L145
            r11 = 256(0x100, double:1.265E-321)
        L143:
            long r2 = r2 | r11
            goto L148
        L145:
            r11 = 128(0x80, double:6.3E-322)
            goto L143
        L148:
            if (r4 == 0) goto L14c
            r17 = 0
        L14c:
            r4 = r17
            goto L150
        L14f:
            r4 = 0
        L150:
            long r11 = r2 & r18
            int r11 = (r11 > r21 ? 1 : (r11 == r21 ? 0 : -1))
            if (r11 == 0) goto L15d
            java.lang.Object r11 = r1.f70143a0
            com.apple.android.music.common.CustomImageView r11 = (com.apple.android.music.common.CustomImageView) r11
            r11.setVisibility(r4)
        L15d:
            long r11 = r2 & r24
            int r4 = (r11 > r21 ? 1 : (r11 == r21 ? 0 : -1))
            if (r4 == 0) goto L182
            androidx.databinding.f r4 = r1.f30570k
            r28 = r4
            q8.w0 r28 = (p338q8.InterfaceC6171w0) r28
            java.lang.Object r4 = r1.f70143a0
            r29 = r4
            com.apple.android.music.common.CustomImageView r29 = (com.apple.android.music.common.CustomImageView) r29
            j7.a r32 = p199j7.a.SPECIFIC_RECTANGLE
            com.apple.android.music.i0 r33 = com.apple.android.music.EnumC3607i0.CIRCLE
            r35 = 0
            r36 = 0
            r31 = 0
            r34 = 0
            r37 = 0
            r38 = 0
            p338q8.G0.m(r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38)
        L182:
            r11 = 16
            long r11 = r11 & r2
            int r4 = (r11 > r21 ? 1 : (r11 == r21 ? 0 : -1))
            if (r4 == 0) goto L195
            android.view.View r4 = r1.f70140X
            com.apple.android.music.common.CustomImageView r4 = (com.apple.android.music.common.CustomImageView) r4
            r4.setGradientMask(r0)
            q8.m6 r4 = r1.f72860c0
            r4.q0(r0)
        L195:
            long r11 = r2 & r26
            int r0 = (r11 > r21 ? 1 : (r11 == r21 ? 0 : -1))
            if (r0 == 0) goto L1d2
            android.view.View r0 = r1.f70140X
            com.apple.android.music.common.CustomImageView r0 = (com.apple.android.music.common.CustomImageView) r0
            r0.setVisibility(r5)
            androidx.databinding.f r0 = r1.f30570k
            q8.w0 r0 = (p338q8.InterfaceC6171w0) r0
            android.view.View r4 = r1.f70140X
            com.apple.android.music.common.CustomImageView r4 = (com.apple.android.music.common.CustomImageView) r4
            j7.a r11 = p199j7.a.SPECIFIC_RECTANGLE
            r14 = 0
            r15 = 0
            r12 = 0
            r13 = 0
            r16 = 0
            r17 = 0
            r39 = r7
            r7 = r0
            r0 = r39
            r39 = r8
            r8 = r4
            r4 = r39
            p338q8.G0.m(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            q8.m6 r5 = r1.f72860c0
            android.view.View r5 = r5.f30564d
            r5.setVisibility(r4)
            q8.m6 r4 = r1.f72860c0
            r4.o0(r10)
            q8.m6 r4 = r1.f72860c0
            r4.r0(r0)
        L1d2:
            r4 = 20
            long r2 = r2 & r4
            int r0 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            if (r0 == 0) goto L1de
            q8.m6 r0 = r1.f72860c0
            r0.p0(r6)
        L1de:
            q8.m6 r0 = r1.f72860c0
            r0.m()
            return
        L1e4:
            r0 = move-exception
            monitor-exit(r40)     // Catch: java.lang.Throwable -> L1e4
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72861d0     // Catch: java.lang.Throwable -> Lc
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto Le
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            return r1
        Lc:
            r0 = move-exception
            goto L1a
        Le:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            q8.m6 r4 = r4.f72860c0
            boolean r4 = r4.v()
            if (r4 == 0) goto L18
            return r1
        L18:
            r4 = 0
            return r4
        L1a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Lc
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
            r2 = this;
            monitor-enter(r2)
            r0 = 16
            r2.f72861d0 = r0     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            q8.m6 r0 = r2.f72860c0
            r0.x()
            r2.b0()
            return
        Lf:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
