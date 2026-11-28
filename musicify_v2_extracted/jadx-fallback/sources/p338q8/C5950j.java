package p338q8;

/* JADX INFO: renamed from: q8.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5950j extends p338q8.AbstractC5934i implements U8.b.a {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final android.util.SparseIntArray f72665m0 = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final android.widget.RelativeLayout f72666b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.apple.android.music.common.CustomImageView f72667c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final com.apple.android.music.common.views.Monogram f72668d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final android.widget.ImageView f72669e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f72670f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f72671g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final com.apple.android.music.common.views.CustomTextView f72672h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final U8.b f72673i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final U8.b f72674j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final U8.b f72675k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f72676l0;

    static {
            android.util.SparseIntArray r0 = new android.util.SparseIntArray
            r0.<init>()
            p338q8.C5950j.f72665m0 = r0
            r1 = 2131362070(0x7f0a0116, float:1.834391E38)
            r2 = 8
            r0.put(r1, r2)
            r1 = 2131364538(0x7f0a0aba, float:1.8348916E38)
            r2 = 9
            r0.put(r1, r2)
            return
    }

    public C5950j(androidx.databinding.f r6, android.view.View r7) {
            r5 = this;
            android.util.SparseIntArray r0 = p338q8.C5950j.f72665m0
            r1 = 10
            r2 = 0
            java.lang.Object[] r0 = androidx.databinding.ViewDataBinding.C(r6, r7, r1, r2, r0)
            r1 = 8
            r1 = r0[r1]
            android.widget.FrameLayout r1 = (android.widget.FrameLayout) r1
            r1 = 7
            r1 = r0[r1]
            com.apple.android.music.common.CustomImageView r1 = (com.apple.android.music.common.CustomImageView) r1
            r3 = 9
            r3 = r0[r3]
            android.widget.LinearLayout r3 = (android.widget.LinearLayout) r3
            r5.<init>(r6, r7, r1)
            r3 = -1
            r5.f72676l0 = r3
            java.lang.Class<q8.w0> r6 = p338q8.InterfaceC6171w0.class
            r5.k(r6)
            com.apple.android.music.common.CustomImageView r6 = r5.f72570X
            r6.setTag(r2)
            r6 = 0
            r6 = r0[r6]
            android.widget.RelativeLayout r6 = (android.widget.RelativeLayout) r6
            r5.f72666b0 = r6
            r6.setTag(r2)
            r6 = 1
            r1 = r0[r6]
            com.apple.android.music.common.CustomImageView r1 = (com.apple.android.music.common.CustomImageView) r1
            r5.f72667c0 = r1
            r1.setTag(r2)
            r1 = 2
            r3 = r0[r1]
            com.apple.android.music.common.views.Monogram r3 = (com.apple.android.music.common.views.Monogram) r3
            r5.f72668d0 = r3
            r3.setTag(r2)
            r3 = 3
            r4 = r0[r3]
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r5.f72669e0 = r4
            r4.setTag(r2)
            r4 = 4
            r4 = r0[r4]
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            r5.f72670f0 = r4
            r4.setTag(r2)
            r4 = 5
            r4 = r0[r4]
            com.apple.android.music.common.views.CustomTextView r4 = (com.apple.android.music.common.views.CustomTextView) r4
            r5.f72671g0 = r4
            r4.setTag(r2)
            r4 = 6
            r0 = r0[r4]
            com.apple.android.music.common.views.CustomTextView r0 = (com.apple.android.music.common.views.CustomTextView) r0
            r5.f72672h0 = r0
            r0.setTag(r2)
            r0 = 2131362524(0x7f0a02dc, float:1.8344831E38)
            r7.setTag(r0, r5)
            U8.b r7 = new U8.b
            r7.<init>(r5, r3)
            r5.f72673i0 = r7
            U8.b r7 = new U8.b
            r7.<init>(r5, r6)
            r5.f72674j0 = r7
            U8.b r6 = new U8.b
            r6.<init>(r5, r1)
            r5.f72675k0 = r6
            r5.x()
            return
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int r3, int r4, java.lang.Object r5) {
            r2 = this;
            if (r3 == 0) goto L3
            goto L6a
        L3:
            com.apple.android.music.model.CollectionItemView r5 = (com.apple.android.music.model.CollectionItemView) r5
            r3 = 1
            if (r4 != 0) goto L15
            monitor-enter(r2)
            long r4 = r2.f72676l0     // Catch: java.lang.Throwable -> L12
            r0 = 1
            long r4 = r4 | r0
            r2.f72676l0 = r4     // Catch: java.lang.Throwable -> L12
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
            long r4 = r2.f72676l0     // Catch: java.lang.Throwable -> L23
            r0 = 8
            long r4 = r4 | r0
            r2.f72676l0 = r4     // Catch: java.lang.Throwable -> L23
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            return r3
        L23:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L23
            throw r3
        L26:
            r5 = 190(0xbe, float:2.66E-43)
            if (r4 != r5) goto L37
            monitor-enter(r2)
            long r4 = r2.f72676l0     // Catch: java.lang.Throwable -> L34
            r0 = 16
            long r4 = r4 | r0
            r2.f72676l0 = r4     // Catch: java.lang.Throwable -> L34
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            return r3
        L34:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L34
            throw r3
        L37:
            r5 = 191(0xbf, float:2.68E-43)
            if (r4 != r5) goto L48
            monitor-enter(r2)
            long r4 = r2.f72676l0     // Catch: java.lang.Throwable -> L45
            r0 = 32
            long r4 = r4 | r0
            r2.f72676l0 = r4     // Catch: java.lang.Throwable -> L45
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            return r3
        L45:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L45
            throw r3
        L48:
            r5 = 137(0x89, float:1.92E-43)
            if (r4 != r5) goto L59
            monitor-enter(r2)
            long r4 = r2.f72676l0     // Catch: java.lang.Throwable -> L56
            r0 = 64
            long r4 = r4 | r0
            r2.f72676l0 = r4     // Catch: java.lang.Throwable -> L56
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L56
            return r3
        L56:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L56
            throw r3
        L59:
            r5 = 370(0x172, float:5.18E-43)
            if (r4 != r5) goto L6a
            monitor-enter(r2)
            long r4 = r2.f72676l0     // Catch: java.lang.Throwable -> L67
            r0 = 128(0x80, double:6.3E-322)
            long r4 = r4 | r0
            r2.f72676l0 = r4     // Catch: java.lang.Throwable -> L67
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L67
            return r3
        L67:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L67
            throw r3
        L6a:
            r2 = 0
            return r2
    }

    @Override // U8.b.a
    public final void a(android.view.View r2, int r3) {
            r1 = this;
            r0 = 1
            if (r3 == r0) goto L1e
            r0 = 2
            if (r3 == r0) goto L14
            r0 = 3
            if (r3 == r0) goto La
            goto L29
        La:
            com.apple.android.music.common.R0 r3 = r1.f72572Z
            com.apple.android.music.model.CollectionItemView r1 = r1.f72571Y
            if (r3 == 0) goto L29
            r3.x(r2, r1)
            return
        L14:
            com.apple.android.music.common.R0 r3 = r1.f72572Z
            com.apple.android.music.model.CollectionItemView r1 = r1.f72571Y
            if (r3 == 0) goto L29
            r3.b(r2, r1)
            return
        L1e:
            com.apple.android.music.common.R0 r3 = r1.f72572Z
            int r0 = r1.f72573a0
            com.apple.android.music.model.CollectionItemView r1 = r1.f72571Y
            if (r3 == 0) goto L29
            r3.z(r0, r2, r1)
        L29:
            return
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
            r5.f72571Y = r7
            monitor-enter(r5)
            long r6 = r5.f72676l0     // Catch: java.lang.Throwable -> L1d
            r3 = 1
            long r6 = r6 | r3
            r5.f72676l0 = r6     // Catch: java.lang.Throwable -> L1d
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
            r5.f72573a0 = r6
            monitor-enter(r5)
            long r6 = r5.f72676l0     // Catch: java.lang.Throwable -> L3c
            r3 = 2
            long r6 = r6 | r3
            r5.f72676l0 = r6     // Catch: java.lang.Throwable -> L3c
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
            r5.f72572Z = r7
            monitor-enter(r5)
            long r6 = r5.f72676l0     // Catch: java.lang.Throwable -> L57
            r3 = 4
            long r6 = r6 | r3
            r5.f72676l0 = r6     // Catch: java.lang.Throwable -> L57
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
            r41 = this;
            r1 = r41
            monitor-enter(r41)
            long r2 = r1.f72676l0     // Catch: java.lang.Throwable -> L394
            r4 = 0
            r1.f72676l0 = r4     // Catch: java.lang.Throwable -> L394
            monitor-exit(r41)     // Catch: java.lang.Throwable -> L394
            com.apple.android.music.model.CollectionItemView r9 = r1.f72571Y
            r6 = 505(0x1f9, double:2.495E-321)
            long r6 = r6 & r2
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r10 = 16384(0x4000, double:8.095E-320)
            r12 = 305(0x131, double:1.507E-321)
            r14 = 265(0x109, double:1.31E-321)
            r17 = 329(0x149, double:1.625E-321)
            r19 = 385(0x181, double:1.9E-321)
            r21 = 273(0x111, double:1.35E-321)
            r23 = 257(0x101, double:1.27E-321)
            r16 = 0
            r25 = 0
            r26 = 0
            if (r0 == 0) goto L196
            long r27 = r2 & r17
            int r0 = (r27 > r4 ? 1 : (r27 == r4 ? 0 : -1))
            if (r0 == 0) goto L5f
            if (r9 == 0) goto L38
            boolean r0 = r9.isExplicit()
            java.lang.String r27 = r9.getTitle()
            goto L3c
        L38:
            r27 = r16
            r0 = r25
        L3c:
            long r28 = r2 & r14
            int r28 = (r28 > r4 ? 1 : (r28 == r4 ? 0 : -1))
            if (r28 == 0) goto L5a
            r28 = r4
            android.widget.RelativeLayout r4 = r1.f72666b0
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2132019670(0x7f1409d6, float:1.9677681E38)
            java.lang.String r4 = r4.getString(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r27}
            java.lang.String r4 = java.lang.String.format(r4, r5)
            goto L67
        L5a:
            r28 = r4
            r4 = r16
            goto L67
        L5f:
            r28 = r4
            r4 = r16
            r27 = r4
            r0 = r25
        L67:
            long r30 = r2 & r12
            int r5 = (r30 > r28 ? 1 : (r30 == r28 ? 0 : -1))
            if (r5 == 0) goto L97
            if (r9 == 0) goto L78
            java.lang.String r5 = r9.getImageUrl()
            java.lang.String[] r30 = r9.getImageUrls()
            goto L7c
        L78:
            r5 = r16
            r30 = r5
        L7c:
            long r31 = r2 & r21
            int r31 = (r31 > r28 ? 1 : (r31 == r28 ? 0 : -1))
            if (r31 == 0) goto L94
            if (r5 != 0) goto L87
            r32 = 1
            goto L89
        L87:
            r32 = r25
        L89:
            if (r31 == 0) goto L9c
            if (r32 == 0) goto L8f
            long r2 = r2 | r10
            goto L9c
        L8f:
            r33 = 8192(0x2000, double:4.0474E-320)
            long r2 = r2 | r33
            goto L9c
        L94:
            r32 = r25
            goto L9c
        L97:
            r5 = r16
            r30 = r5
            goto L94
        L9c:
            long r33 = r2 & r19
            int r31 = (r33 > r28 ? 1 : (r33 == r28 ? 0 : -1))
            if (r31 == 0) goto Lc0
            if (r9 == 0) goto La9
            java.lang.String r33 = r9.getSecondarySubTitle()
            goto Lab
        La9:
            r33 = r16
        Lab:
            if (r33 != 0) goto Lb0
            r34 = 1
            goto Lb2
        Lb0:
            r34 = r25
        Lb2:
            if (r31 == 0) goto Lc4
            if (r34 == 0) goto Lbc
            r35 = 1048576(0x100000, double:5.180654E-318)
        Lb9:
            long r2 = r2 | r35
            goto Lc4
        Lbc:
            r35 = 524288(0x80000, double:2.590327E-318)
            goto Lb9
        Lc0:
            r33 = r16
            r34 = r25
        Lc4:
            long r35 = r2 & r23
            int r31 = (r35 > r28 ? 1 : (r35 == r28 ? 0 : -1))
            if (r31 == 0) goto L186
            r35 = 1024(0x400, double:5.06E-321)
            android.view.View r6 = r1.f30564d
            android.content.Context r6 = r6.getContext()
            boolean r7 = r6 instanceof android.content.ContextWrapper
            if (r7 == 0) goto Ldc
            android.content.ContextWrapper r6 = (android.content.ContextWrapper) r6
            android.content.Context r6 = r6.getBaseContext()
        Ldc:
            boolean r6 = r6 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            if (r6 == 0) goto Le4
            boolean r6 = r9 instanceof com.apple.android.music.model.TvEpisode
            if (r6 == 0) goto Le7
        Le4:
            r6 = r25
            goto L137
        Le7:
            boolean r6 = r9 instanceof com.apple.android.music.model.Album
            if (r6 != 0) goto Lef
            boolean r7 = r9 instanceof com.apple.android.music.model.Playlist
            if (r7 == 0) goto L130
        Lef:
            java.text.DateFormat r7 = p338q8.G0.f69971a
            if (r6 == 0) goto Lfd
            r6 = r9
            com.apple.android.music.model.Album r6 = (com.apple.android.music.model.Album) r6
            boolean r6 = r6.isHasPrimaryArtist()
            if (r6 == 0) goto Lfd
            goto L128
        Lfd:
            boolean r6 = r9 instanceof com.apple.android.music.model.Playlist
            if (r6 == 0) goto L11f
            r6 = r9
            com.apple.android.music.model.Playlist r6 = (com.apple.android.music.model.Playlist) r6
            java.lang.String r7 = r6.getCuratorUrl()
            if (r7 == 0) goto L11f
            java.lang.String r6 = r6.getPlaylistCuratorType()
            java.lang.String r7 = com.apple.android.music.model.PlaylistCollectionItem.EXTERNAL
            boolean r7 = r7.equals(r6)
            if (r7 != 0) goto L128
            java.lang.String r7 = com.apple.android.music.model.PlaylistCollectionItem.EDITORIAL
            boolean r6 = r7.equals(r6)
            if (r6 == 0) goto L130
            goto L128
        L11f:
            r6 = r9
            com.apple.android.music.model.BaseContentItem r6 = (com.apple.android.music.model.BaseContentItem) r6
            java.lang.String r6 = r6.getSocialProfileId()
            if (r6 == 0) goto L130
        L128:
            com.apple.android.music.model.BaseContentItem r6 = B3.h.i(r9)
            if (r6 == 0) goto Le4
        L12e:
            r6 = 1
            goto L137
        L130:
            com.apple.android.music.model.BaseContentItem r6 = B3.h.i(r9)
            if (r6 == 0) goto Le4
            goto L12e
        L137:
            if (r31 == 0) goto L143
            if (r6 == 0) goto L140
            r37 = 4096(0x1000, double:2.0237E-320)
        L13d:
            long r2 = r2 | r37
            goto L143
        L140:
            r37 = 2048(0x800, double:1.012E-320)
            goto L13d
        L143:
            if (r9 == 0) goto L14e
            int r7 = r9.getContentType()
            float r26 = r9.getImageAspectRatio()
            goto L150
        L14e:
            r7 = r25
        L150:
            if (r6 == 0) goto L15e
            com.apple.android.music.common.views.CustomTextView r8 = r1.f72671g0
            r37 = r10
            r10 = 2131099919(0x7f06010f, float:1.7812205E38)
        L159:
            int r8 = androidx.databinding.ViewDataBinding.p(r8, r10)
            goto L166
        L15e:
            r37 = r10
            com.apple.android.music.common.views.CustomTextView r8 = r1.f72671g0
            r10 = 2131100716(0x7f06042c, float:1.7813821E38)
            goto L159
        L166:
            r10 = 2
            if (r7 != r10) goto L16b
            r10 = 1
            goto L16d
        L16b:
            r10 = r25
        L16d:
            long r39 = r2 & r23
            int r11 = (r39 > r28 ? 1 : (r39 == r28 ? 0 : -1))
            if (r11 == 0) goto L177
            if (r10 == 0) goto L181
            long r2 = r2 | r35
        L177:
            r11 = r8
            r8 = r5
            r5 = r11
            r11 = r26
            r26 = r10
            r10 = r27
            goto L1b1
        L181:
            r39 = 512(0x200, double:2.53E-321)
            long r2 = r2 | r39
            goto L177
        L186:
            r37 = r10
            r35 = 1024(0x400, double:5.06E-321)
            r8 = r5
            r5 = r25
            r6 = r5
            r7 = r6
            r11 = r26
            r10 = r27
            r26 = r7
            goto L1b1
        L196:
            r28 = r4
            r37 = r10
            r35 = 1024(0x400, double:5.06E-321)
            r4 = r16
            r8 = r4
            r10 = r8
            r30 = r10
            r33 = r30
            r0 = r25
            r5 = r0
            r6 = r5
            r7 = r6
            r32 = r7
            r34 = r32
            r11 = r26
            r26 = r34
        L1b1:
            long r35 = r2 & r35
            int r27 = (r35 > r28 ? 1 : (r35 == r28 ? 0 : -1))
            if (r27 == 0) goto L1d4
            if (r9 == 0) goto L1c2
            java.lang.String r27 = r9.getCollectionId()
            r35 = r12
            r12 = r27
            goto L1c6
        L1c2:
            r35 = r12
            r12 = r16
        L1c6:
            java.text.DateFormat r13 = p338q8.G0.f69971a
            if (r12 == 0) goto L1d6
            java.lang.String r13 = "0"
            boolean r12 = r13.equals(r12)
            if (r12 != 0) goto L1d6
            r12 = 1
            goto L1d8
        L1d4:
            r35 = r12
        L1d6:
            r12 = r25
        L1d8:
            long r39 = r2 & r19
            int r13 = (r39 > r28 ? 1 : (r39 == r28 ? 0 : -1))
            if (r13 == 0) goto L1e6
            if (r34 == 0) goto L1e2
            java.lang.String r33 = ""
        L1e2:
            android.text.Spanned r16 = android.text.Html.fromHtml(r33)
        L1e6:
            long r33 = r2 & r37
            int r13 = (r33 > r28 ? 1 : (r33 == r28 ? 0 : -1))
            r33 = r14
            r14 = 37
            if (r13 == 0) goto L1fb
            if (r9 == 0) goto L1f6
            int r7 = r9.getContentType()
        L1f6:
            if (r7 != r14) goto L1fb
            r31 = 1
            goto L1fd
        L1fb:
            r31 = r25
        L1fd:
            long r37 = r2 & r23
            int r7 = (r37 > r28 ? 1 : (r37 == r28 ? 0 : -1))
            if (r7 == 0) goto L21c
            if (r26 == 0) goto L206
            goto L208
        L206:
            r12 = r25
        L208:
            if (r7 == 0) goto L216
            if (r12 == 0) goto L212
            r26 = 65536(0x10000, double:3.2379E-319)
        L20f:
            long r2 = r2 | r26
            goto L216
        L212:
            r26 = 32768(0x8000, double:1.61895E-319)
            goto L20f
        L216:
            if (r12 == 0) goto L219
            goto L21c
        L219:
            r7 = 8
            goto L21e
        L21c:
            r7 = r25
        L21e:
            long r26 = r2 & r21
            int r12 = (r26 > r28 ? 1 : (r26 == r28 ? 0 : -1))
            if (r12 == 0) goto L23d
            if (r32 == 0) goto L227
            goto L229
        L227:
            r31 = r25
        L229:
            if (r12 == 0) goto L237
            if (r31 == 0) goto L233
            r26 = 262144(0x40000, double:1.295163E-318)
        L230:
            long r2 = r2 | r26
            goto L237
        L233:
            r26 = 131072(0x20000, double:6.4758E-319)
            goto L230
        L237:
            if (r31 == 0) goto L23a
            goto L23d
        L23a:
            r12 = 8
            goto L23f
        L23d:
            r12 = r25
        L23f:
            long r23 = r2 & r23
            int r15 = (r23 > r28 ? 1 : (r23 == r28 ? 0 : -1))
            if (r15 == 0) goto L312
            com.apple.android.music.common.CustomImageView r15 = r1.f72570X
            r15.setVisibility(r7)
            android.widget.RelativeLayout r7 = r1.f72666b0
            r7.setEnabled(r6)
            com.apple.android.music.common.CustomImageView r7 = r1.f72667c0
            r7.setAspectRatio(r11)
            androidx.databinding.f r7 = r1.f30570k
            q8.W2 r7 = r7.p()
            android.widget.ImageView r11 = r1.f72669e0
            r7.y(r11, r9)
            com.apple.android.music.common.views.CustomTextView r7 = r1.f72670f0
            p338q8.G0.w(r7, r9)
            com.apple.android.music.common.views.CustomTextView r7 = r1.f72670f0
            p338q8.G0.t(r7, r9)
            com.apple.android.music.common.views.CustomTextView r7 = r1.f72671g0
            r7.setTextColor(r5)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f72671g0
            r5.setEnabled(r6)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f72671g0
            boolean r6 = r9 instanceof com.apple.android.music.model.Show
            if (r6 == 0) goto L281
            r7 = r9
            com.apple.android.music.model.Show r7 = (com.apple.android.music.model.Show) r7
            java.lang.String r7 = r7.getTagline()
            goto L291
        L281:
            boolean r7 = r9 instanceof com.apple.android.music.model.Movie
            if (r7 == 0) goto L28d
            r7 = r9
            com.apple.android.music.model.Movie r7 = (com.apple.android.music.model.Movie) r7
            java.lang.String r7 = r7.getTagline()
            goto L291
        L28d:
            java.lang.String r7 = r9.getSubTitle()
        L291:
            r5.setText(r7)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f72671g0
            if (r6 == 0) goto L2a0
            r6 = r9
            com.apple.android.music.model.Show r6 = (com.apple.android.music.model.Show) r6
            java.lang.String r6 = r6.getTagline()
            goto L2b0
        L2a0:
            boolean r6 = r9 instanceof com.apple.android.music.model.Movie
            if (r6 == 0) goto L2ac
            r6 = r9
            com.apple.android.music.model.Movie r6 = (com.apple.android.music.model.Movie) r6
            java.lang.String r6 = r6.getTagline()
            goto L2b0
        L2ac:
            java.lang.String r6 = r9.getSubTitle()
        L2b0:
            int r7 = r9.getContentType()
            r11 = 33
            r15 = 30
            r13 = 6
            if (r7 == r13) goto L2d6
            if (r7 == r15) goto L2d6
            if (r7 == r11) goto L2d6
            if (r7 == r14) goto L2d6
            switch(r7) {
                case 9: goto L2d6;
                case 10: goto L2d6;
                case 11: goto L2d6;
                case 12: goto L2d6;
                default: goto L2c4;
            }
        L2c4:
            if (r6 == 0) goto L2d0
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L2cd
            goto L2d0
        L2cd:
            r6 = r25
            goto L2d2
        L2d0:
            r6 = 8
        L2d2:
            r5.setVisibility(r6)
            goto L2db
        L2d6:
            r6 = 8
            r5.setVisibility(r6)
        L2db:
            com.apple.android.music.common.views.CustomTextView r5 = r1.f72671g0
            p338q8.G0.t(r5, r9)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f72672h0
            java.lang.String r6 = r9.getSecondarySubTitle()
            int r7 = r9.getContentType()
            r14 = 4
            if (r7 == r14) goto L308
            if (r7 == r13) goto L308
            if (r7 == r15) goto L308
            if (r7 == r11) goto L308
            switch(r7) {
                case 9: goto L308;
                case 10: goto L308;
                case 11: goto L308;
                case 12: goto L308;
                default: goto L2f6;
            }
        L2f6:
            if (r6 == 0) goto L302
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L2ff
            goto L302
        L2ff:
            r6 = r25
            goto L304
        L302:
            r6 = 8
        L304:
            r5.setVisibility(r6)
            goto L30d
        L308:
            r6 = 8
            r5.setVisibility(r6)
        L30d:
            com.apple.android.music.common.views.CustomTextView r5 = r1.f72672h0
            p338q8.G0.t(r5, r9)
        L312:
            r5 = 256(0x100, double:1.265E-321)
            long r5 = r5 & r2
            int r5 = (r5 > r28 ? 1 : (r5 == r28 ? 0 : -1))
            if (r5 == 0) goto L32e
            android.widget.RelativeLayout r5 = r1.f72666b0
            U8.b r6 = r1.f72674j0
            r5.setOnClickListener(r6)
            android.widget.ImageView r5 = r1.f72669e0
            U8.b r6 = r1.f72675k0
            r5.setOnClickListener(r6)
            com.apple.android.music.common.views.CustomTextView r5 = r1.f72671g0
            U8.b r6 = r1.f72673i0
            r5.setOnClickListener(r6)
        L32e:
            long r5 = r2 & r33
            int r5 = (r5 > r28 ? 1 : (r5 == r28 ? 0 : -1))
            if (r5 == 0) goto L348
            int r5 = androidx.databinding.ViewDataBinding.f30553L
            r14 = 4
            if (r5 < r14) goto L33e
            android.widget.RelativeLayout r5 = r1.f72666b0
            r5.setContentDescription(r4)
        L33e:
            com.apple.android.music.common.views.Monogram r4 = r1.f72668d0
            r4.setUserName(r10)
            com.apple.android.music.common.views.CustomTextView r4 = r1.f72670f0
            I2.e.a(r4, r10)
        L348:
            long r4 = r2 & r35
            int r4 = (r4 > r28 ? 1 : (r4 == r28 ? 0 : -1))
            if (r4 == 0) goto L36c
            androidx.databinding.f r4 = r1.f30570k
            r6 = r4
            q8.w0 r6 = (p338q8.InterfaceC6171w0) r6
            com.apple.android.music.common.CustomImageView r7 = r1.f72667c0
            r13 = 0
            r14 = 0
            r27 = r10
            r10 = 0
            r11 = 0
            r15 = 0
            r4 = r16
            r16 = 0
            r23 = r2
            r5 = r4
            r2 = r12
            r4 = r27
            r12 = r30
            p338q8.G0.m(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            goto L372
        L36c:
            r23 = r2
            r4 = r10
            r2 = r12
            r5 = r16
        L372:
            long r6 = r23 & r21
            int r3 = (r6 > r28 ? 1 : (r6 == r28 ? 0 : -1))
            if (r3 == 0) goto L37d
            com.apple.android.music.common.views.Monogram r3 = r1.f72668d0
            r3.setVisibility(r2)
        L37d:
            long r2 = r23 & r17
            int r2 = (r2 > r28 ? 1 : (r2 == r28 ? 0 : -1))
            if (r2 == 0) goto L388
            com.apple.android.music.common.views.CustomTextView r2 = r1.f72670f0
            p338q8.T1.b(r2, r0, r4)
        L388:
            long r2 = r23 & r19
            int r0 = (r2 > r28 ? 1 : (r2 == r28 ? 0 : -1))
            if (r0 == 0) goto L393
            com.apple.android.music.common.views.CustomTextView r0 = r1.f72672h0
            I2.e.a(r0, r5)
        L393:
            return
        L394:
            r0 = move-exception
            monitor-exit(r41)     // Catch: java.lang.Throwable -> L394
            throw r0
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
            r4 = this;
            monitor-enter(r4)
            long r0 = r4.f72676l0     // Catch: java.lang.Throwable -> Lc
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
            r0 = 256(0x100, double:1.265E-321)
            r2.f72676l0 = r0     // Catch: java.lang.Throwable -> La
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            r2.b0()
            return
        La:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> La
            throw r0
    }
}
