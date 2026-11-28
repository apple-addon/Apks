package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f40455a = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40456a = null;

        static {
                q8.G0$c[] r0 = q8.G0.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.common.G.a.f40456a = r0
                q8.G0$c r1 = q8.G0.c.SOCIAL_PROFILE     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.apple.android.music.common.G.a.f40456a     // Catch: java.lang.NoSuchFieldError -> L1d
                q8.G0$c r1 = q8.G0.c.MULTIPLY_SHOWCASE     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                return
        }
    }

    public static p015ad.h a(com.apple.android.music.common.InterfaceC3450b r8, int r9, q8.G0.c r10, com.apple.android.music.model.CollectionItemView r11, java.lang.String r12) {
            ad.h r0 = new ad.h
            r0.<init>()
            android.content.Context r1 = r8.getContext()
            android.content.res.Resources$Theme r1 = r1.getTheme()
            r0.B(r1)
            if (r9 == 0) goto L25
            android.content.Context r8 = r8.getContext()
            android.content.res.Resources$Theme r8 = r8.getTheme()
            android.graphics.drawable.Drawable r8 = r8.getDrawable(r9)
            ad.a r8 = r0.j(r8)
            r0 = r8
            ad.h r0 = (p015ad.h) r0
        L25:
            r8 = 1
            if (r10 == 0) goto L57
            int[] r9 = com.apple.android.music.common.G.a.f40456a
            int r10 = r10.ordinal()
            r9 = r9[r10]
            if (r9 == r8) goto L47
            r10 = 2
            if (r9 == r10) goto L36
            goto L57
        L36:
            com.apple.android.music.utils.s0 r9 = new com.apple.android.music.utils.s0
            boolean r10 = com.apple.android.music.utils.f1.f()
            r9.<init>(r10)
            ad.a r9 = r0.D(r9)
            r0 = r9
            ad.h r0 = (p015ad.h) r0
            goto L57
        L47:
            com.apple.android.music.utils.k0 r9 = new com.apple.android.music.utils.k0
            boolean r10 = com.apple.android.music.utils.f1.f()
            r9.<init>(r10)
            ad.a r9 = r0.D(r9)
            r0 = r9
            ad.h r0 = (p015ad.h) r0
        L57:
            com.apple.android.music.playback.preferences.MediaPlaybackPreferences r9 = com.apple.android.music.playback.preferences.MediaPlaybackPreferences.getInstance()
            com.apple.android.music.AppleMusicApplication r10 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r10 = com.apple.android.music.AppleMusicApplication.a.a()
            boolean r9 = r9.getUseCellularData(r10)
            if (r9 != 0) goto Lb3
            gc.d r9 = p144gc.d.d()
            android.content.Context r10 = com.apple.android.music.AppleMusicApplication.a.a()
            r9.getClass()
            long r1 = android.os.SystemClock.elapsedRealtime()
            java.util.concurrent.atomic.AtomicReference<gc.d$c> r9 = r9.f58715f
            java.lang.Object r3 = r9.get()
            gc.d$c r3 = (gc.d.c) r3
            if (r3 == 0) goto L8d
            long r4 = r3.f58718b
            long r4 = r1 - r4
            r6 = 1000(0x3e8, double:4.94E-321)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 >= 0) goto L8d
            boolean r9 = r3.f58717a
            goto L9a
        L8d:
            boolean r10 = p144gc.d.e(r10)
            gc.d$c r3 = new gc.d$c
            r3.<init>(r1, r10)
            r9.set(r3)
            r9 = r10
        L9a:
            if (r9 == 0) goto Lb3
            java.io.File r9 = p179i7.a.f59678a
            if (r12 == 0) goto La9
            java.lang.String r9 = "https:"
            boolean r9 = r12.contains(r9)
            if (r9 == 0) goto La9
            goto Laa
        La9:
            r8 = 0
        Laa:
            if (r8 == 0) goto Lb3
            ad.a r8 = r0.o()
            r0 = r8
            ad.h r0 = (p015ad.h) r0
        Lb3:
            boolean r8 = r11 instanceof com.apple.android.music.model.PlaylistCollectionItem
            if (r8 == 0) goto Ldc
            r8 = r11
            com.apple.android.music.model.PlaylistCollectionItem r8 = (com.apple.android.music.model.PlaylistCollectionItem) r8
            boolean r9 = r8.isOwner()
            if (r9 == 0) goto Ldc
            boolean r8 = r8.isHasCloudArtwork()
            if (r8 == 0) goto Ldc
            dd.d r8 = new dd.d
            i7.j r9 = p179i7.j.INSTANCE
            long r10 = r11.getPersistentId()
            java.lang.String r9 = r9.r(r10)
            r8.<init>(r9)
            ad.a r8 = r0.z(r8)
            ad.h r8 = (p015ad.h) r8
            return r8
        Ldc:
            return r0
    }

    public static p199j7.a b(int r1) {
            r0 = 2
            if (r1 == r0) goto L21
            r0 = 4
            if (r1 == r0) goto L1e
            r0 = 6
            if (r1 == r0) goto L1e
            r0 = 9
            if (r1 == r0) goto L1e
            r0 = 14
            if (r1 == r0) goto L21
            r0 = 27
            if (r1 == r0) goto L21
            r0 = 30
            if (r1 == r0) goto L1b
            r1 = 0
            return r1
        L1b:
            j7.a r1 = p199j7.a.SPECIFIC_RECTANGLE
            return r1
        L1e:
            j7.a r1 = p199j7.a.SQUARE_CENTER_CROP
            return r1
        L21:
            j7.a r1 = p199j7.a.BOUNDED_BOX
            return r1
    }

    public static Mh.l c(M6.d r3, java.lang.String r4) {
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            r1 = 0
            if (r0 == 0) goto L30
            com.apple.android.medialibrary.library.MediaLibrary r0 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r0 = (com.apple.android.medialibrary.library.a) r0
            boolean r0 = r0.isReady()
            if (r0 == 0) goto L30
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>(r1)
            com.apple.android.medialibrary.library.MediaLibrary r1 = com.apple.android.medialibrary.library.a.d0()
            java.util.List r2 = java.util.Collections.singletonList(r3)
            com.apple.android.medialibrary.library.a r1 = (com.apple.android.medialibrary.library.a) r1
            zh.m r1 = r1.q(r2)
            com.apple.android.music.common.F r2 = new com.apple.android.music.common.F
            r2.<init>(r3, r0, r4)
            Mh.l r3 = r1.h(r2)
            return r3
        L30:
            C3.C0993k.e()
            return r1
    }

    public static boolean d(com.apple.android.music.model.CollectionItemView r3) {
            boolean r0 = r3 instanceof com.apple.android.music.model.PlaylistCollectionItem
            java.lang.String r1 = "error url"
            if (r0 == 0) goto Lf
            java.lang.String r3 = r3.getImageUrl()
            boolean r3 = r1.equals(r3)
            return r3
        Lf:
            r0 = 1
            if (r3 == 0) goto L1d
            java.lang.String r2 = r3.getImageUrl()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L1d
            return r0
        L1d:
            if (r3 == 0) goto L28
            int r3 = r3.getContentType()
            r1 = 43
            if (r3 != r1) goto L28
            return r0
        L28:
            r3 = 0
            return r3
    }

    public static void e(com.apple.android.music.common.InterfaceC3450b r5, java.lang.String[] r6, com.apple.android.music.model.CollectionItemView r7, int r8, q8.G0.c r9) {
            r5.setPlaceholderId(r8)
            r0 = 0
            if (r9 == 0) goto Lb
            ad.h r8 = a(r5, r8, r9, r7, r0)
            goto L16
        Lb:
            ad.h r9 = new ad.h
            r9.<init>()
            ad.a r8 = r9.i(r8)
            ad.h r8 = (p015ad.h) r8
        L16:
            if (r7 == 0) goto L22
            boolean r9 = r7.isFolder()
            if (r9 == 0) goto L22
            r5.e()
            return
        L22:
            if (r6 == 0) goto L2b
            int r9 = r6.length
            if (r9 <= 0) goto L2b
            r5.g(r8, r6)
            return
        L2b:
            if (r7 == 0) goto L6f
            long r1 = r7.getPersistentId()
            r3 = 0
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 == 0) goto L6f
            java.lang.String[] r6 = r7.getImageUrls()
            if (r6 == 0) goto L4c
            java.lang.String[] r6 = r7.getImageUrls()
            int r6 = r6.length
            if (r6 <= 0) goto L4c
            java.lang.String[] r6 = r7.getImageUrls()
            r5.g(r8, r6)
            return
        L4c:
            java.lang.String r6 = r7.getImageUrl()
            if (r6 == 0) goto L64
            java.lang.String r6 = r7.getImageUrl()
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L64
            java.lang.String r6 = r7.getImageUrl()
            r5.h(r8, r0, r6)
            return
        L64:
            com.apple.android.music.common.N r5 = com.apple.android.music.common.N.INSTANCE
            r5.getClass()
            com.apple.android.music.model.ArtworkVariantType r6 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            r5.y(r7, r6)
            return
        L6f:
            r5.e()
            return
    }

    public static void f(p338q8.InterfaceC6171w0 r17, com.apple.android.music.common.InterfaceC3450b r18, java.lang.String r19, com.apple.android.music.model.CollectionItemView r20, int r21, p199j7.a r22, q8.G0.c r23, com.apple.android.music.model.ArtworkVariantType r24) {
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = 0
            r6 = 1
            android.content.Context r7 = r1.getContext()
            if (r24 != 0) goto L15
            com.apple.android.music.model.ArtworkVariantType r8 = com.apple.android.music.model.ArtworkVariantType.DEFAULT
            goto L17
        L15:
            r8 = r24
        L17:
            boolean r9 = d(r3)
            if (r9 != 0) goto L2a
            if (r3 != 0) goto L28
            java.lang.String r9 = "error url"
            boolean r9 = r9.equals(r2)
            if (r9 == 0) goto L28
            goto L2a
        L28:
            r9 = r5
            goto L2b
        L2a:
            r9 = r6
        L2b:
            if (r4 == 0) goto L30
            r1.setPlaceholderId(r4)
        L30:
            r10 = 0
            if (r3 == 0) goto L38
            java.lang.String r11 = r3.getImageUrlCacheKey()
            goto L39
        L38:
            r11 = r10
        L39:
            if (r2 == 0) goto L47
            if (r11 == 0) goto L47
            i7.j r12 = p179i7.j.INSTANCE     // Catch: java.io.IOException -> L47
            java.lang.String r11 = r12.q(r11)     // Catch: java.io.IOException -> L47
            if (r11 != 0) goto L47
            r11 = r6
            goto L48
        L47:
            r11 = r5
        L48:
            if (r9 == 0) goto L60
            r0 = r1
            android.view.View r0 = (android.view.View) r0
            r0.setClipToOutline(r6)
            android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.FIT_XY
            r1.setScaleType(r0)
            if (r4 == 0) goto L158
            android.graphics.drawable.Drawable r0 = r7.getDrawable(r4)
            r1.setImageDrawable(r0)
            goto L158
        L60:
            r9 = 2131099694(0x7f06002e, float:1.7811748E38)
            r12 = -1
            if (r2 == 0) goto Lbe
            boolean r13 = r2.isEmpty()
            if (r13 != 0) goto Lbe
            if (r11 != 0) goto Lbe
            if (r22 != 0) goto L82
            if (r3 == 0) goto L82
            if (r0 == 0) goto L79
            j7.a r0 = r0.k(r3)
            goto L84
        L79:
            int r0 = r3.getContentType()
            j7.a r0 = b(r0)
            goto L84
        L82:
            r0 = r22
        L84:
            if (r3 == 0) goto La2
            java.lang.String r5 = r3.getArtworkBGColor()
            if (r5 == 0) goto La2
            java.lang.String r5 = r3.getArtworkBGColor()
            int r6 = com.apple.android.music.utils.F.o(r5)
            if (r6 != r12) goto L9f
            int r5 = r7.getColor(r9)
            long r5 = (long) r5
            java.lang.String r5 = com.apple.android.music.utils.F.j(r5)
        L9f:
            r1.setBackgroundColor(r5)
        La2:
            r5 = r23
            ad.h r4 = a(r1, r4, r5, r3, r2)
            if (r3 == 0) goto Lb9
            java.lang.String r5 = r3.getImageUrlCacheKey()
            if (r5 == 0) goto Lb9
            java.lang.String r3 = r3.getImageUrlCacheKey()
            r1.f(r4, r0, r2, r3)
            goto L158
        Lb9:
            r1.h(r4, r0, r2)
            goto L158
        Lbe:
            if (r3 == 0) goto Ld6
            long r13 = r3.getPersistentId()
            r15 = 0
            int r0 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r0 == 0) goto Ld6
            if (r11 == 0) goto Lcf
            r3.setImageUrl(r10, r8)
        Lcf:
            com.apple.android.music.common.N r0 = com.apple.android.music.common.N.INSTANCE
            r0.y(r3, r8)
            goto L158
        Ld6:
            if (r3 == 0) goto Led
            boolean r0 = r3.isInLibrary()
            if (r0 != 0) goto Led
            android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.FIT_XY
            r1.setScaleType(r0)
            if (r4 == 0) goto L158
            android.graphics.drawable.Drawable r0 = r7.getDrawable(r4)
            r1.setImageDrawable(r0)
            goto L158
        Led:
            boolean r0 = r1 instanceof com.apple.android.music.common.CustomImageView
            if (r0 == 0) goto L14a
            r0 = r1
            com.apple.android.music.common.CustomImageView r0 = (com.apple.android.music.common.CustomImageView) r0
            float r2 = r0.getRoundedCornerRadius()
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L14a
            int r1 = r0.getBackgroundColor()
            if (r1 != r12) goto L10f
            int r1 = r7.getColor(r9)
            long r1 = (long) r1
            java.lang.String r1 = com.apple.android.music.utils.F.j(r1)
            r0.setBackgroundColor(r1)
        L10f:
            if (r4 != 0) goto L112
            goto L158
        L112:
            com.bumptech.glide.l r1 = com.bumptech.glide.c.d(r7)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            com.bumptech.glide.k r1 = r1.r(r2)
            ad.h r2 = new ad.h
            r2.<init>()
            Rc.r r3 = new Rc.r
            r3.<init>()
            Rc.z r4 = new Rc.z
            float r7 = r0.getRoundedCornerRadius()
            int r7 = (int) r7
            r4.<init>(r7)
            r7 = 2
            Ic.m[] r7 = new Ic.m[r7]
            r7[r5] = r3
            r7[r6] = r4
            Ic.g r3 = new Ic.g
            r3.<init>(r7)
            ad.a r2 = r2.E(r3, r6)
            com.bumptech.glide.k r1 = r1.J(r2)
            r1.O(r0)
            goto L158
        L14a:
            if (r4 == 0) goto L158
            android.graphics.drawable.Drawable r0 = r7.getDrawable(r4)
            android.widget.ImageView$ScaleType r2 = android.widget.ImageView.ScaleType.FIT_XY
            r1.setScaleType(r2)
            r1.setImageDrawable(r0)
        L158:
            return
    }
}
