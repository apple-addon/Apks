package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f1 {

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Dh.g<com.apple.android.mediaservices.utils.b<com.apple.android.music.model.CollectionItemView>, com.apple.android.music.model.CollectionItemView> {
        @Override // Dh.g
        /* JADX INFO: renamed from: apply */
        public final com.apple.android.music.model.CollectionItemView mo3apply(com.apple.android.mediaservices.utils.b<com.apple.android.music.model.CollectionItemView> r1) throws java.lang.Throwable {
                r0 = this;
                com.apple.android.mediaservices.utils.b r1 = (com.apple.android.mediaservices.utils.b) r1
                java.lang.Object r0 = r1.a()
                com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements Dh.h<com.apple.android.mediaservices.utils.b<com.apple.android.music.model.CollectionItemView>> {
        @Override // Dh.h
        public final boolean test(com.apple.android.mediaservices.utils.b<com.apple.android.music.model.CollectionItemView> r1) throws java.lang.Throwable {
                r0 = this;
                com.apple.android.mediaservices.utils.b r1 = (com.apple.android.mediaservices.utils.b) r1
                boolean r0 = r1.b()
                r0 = r0 ^ 1
                return r0
        }
    }

    public static boolean a(com.apple.android.music.common.activity.PlayerActivity r7) {
            android.view.View r0 = r7.y0()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L12
            android.view.View r0 = r7.y0()
            boolean r0 = r0.getFitsSystemWindows()
            r0 = r0 ^ r1
            goto L13
        L12:
            r0 = r2
        L13:
            android.util.TypedValue r3 = new android.util.TypedValue
            r3.<init>()
            android.content.res.Resources$Theme r4 = r7.getTheme()
            r5 = 16843856(0x1010450, float:2.3696652E-38)
            boolean r4 = r4.resolveAttribute(r5, r3, r1)
            if (r4 == 0) goto L32
            java.lang.CharSequence r4 = r3.coerceToString()
            java.lang.String r4 = r4.toString()
            boolean r4 = java.lang.Boolean.parseBoolean(r4)
            goto L33
        L32:
            r4 = r1
        L33:
            android.content.res.Resources$Theme r5 = r7.getTheme()
            r6 = 16843759(0x10103ef, float:2.369638E-38)
            boolean r5 = r5.resolveAttribute(r6, r3, r1)
            if (r5 == 0) goto L4d
            java.lang.CharSequence r3 = r3.coerceToString()
            java.lang.String r3 = r3.toString()
            boolean r3 = java.lang.Boolean.parseBoolean(r3)
            goto L4e
        L4d:
            r3 = r2
        L4e:
            if (r3 != 0) goto L64
            android.view.Window r7 = r7.getWindow()
            android.view.View r7 = r7.getDecorView()
            int r7 = r7.getSystemUiVisibility()
            r3 = 1024(0x400, float:1.435E-42)
            r7 = r7 & r3
            if (r7 != r3) goto L63
            r3 = r1
            goto L64
        L63:
            r3 = r2
        L64:
            if (r0 == 0) goto L6b
            if (r3 == 0) goto L6b
            if (r4 == 0) goto L6b
            return r1
        L6b:
            return r2
    }

    public static int b(int r0, boolean r1) {
            if (r1 != 0) goto L4
            r0 = 2
            return r0
        L4:
            r1 = 3
            if (r0 != r1) goto L9
            r0 = 1
            return r0
        L9:
            r0 = 0
            return r0
    }

    public static z3.F.b c(int... r7) {
            android.util.SparseBooleanArray r0 = new android.util.SparseBooleanArray
            r0.<init>()
            int r1 = r7.length
            r2 = 0
            r3 = r2
        L8:
            r4 = 1
            if (r3 >= r1) goto L18
            r5 = r7[r3]
            r6 = 0
            r6 = r6 ^ r4
            F3.m.y(r6)
            r0.append(r5, r4)
            int r3 = r3 + 1
            goto L8
        L18:
            z3.F$b r7 = new z3.F$b
            r1 = r2 ^ 1
            F3.m.y(r1)
            z3.q r1 = new z3.q
            r1.<init>(r0)
            r7.<init>(r1)
            return r7
    }

    public static com.apple.android.music.model.PlaybackItem d(p509z3.y r9, com.apple.android.music.model.PlaybackItem r10, Dh.e<com.apple.android.music.model.CollectionItemView> r11) {
            android.os.Bundle r0 = r9.f87167J
            r1 = 0
            if (r0 == 0) goto L15
            java.lang.String r3 = "com.apple.android.music.playback.metadata.METADATA_KEY_MEDIA_ID"
            java.lang.String r0 = r0.getString(r3)
            android.os.Bundle r3 = r9.f87167J
            java.lang.String r4 = "com.apple.android.music.playback.metadata.PERSISTENT_ID"
            long r3 = r3.getLong(r4)
            goto L17
        L15:
            r0 = 0
            r3 = r1
        L17:
            r5 = 1
            r6 = 0
            if (r10 == 0) goto L36
            if (r0 == 0) goto L27
            java.lang.String r7 = r10.getId()
            boolean r7 = r0.equals(r7)
            if (r7 == 0) goto L36
        L27:
            int r7 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r7 == 0) goto L34
            long r7 = r10.getPersistentId()
            int r10 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r10 == 0) goto L34
            goto L36
        L34:
            r10 = r6
            goto L37
        L36:
            r10 = r5
        L37:
            com.apple.android.music.model.PlaybackItem r9 = com.apple.android.music.player.P.b(r9)
            if (r10 == 0) goto L75
            r10 = r9
            com.apple.android.music.model.BaseContentItem r10 = (com.apple.android.music.model.BaseContentItem) r10
            if (r0 != 0) goto L47
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L47
            goto L48
        L47:
            r5 = r6
        L48:
            r10.setStrictLibraryInstance(r5)
            zh.m r10 = F9.o.x(r10)
            zh.l r0 = p502yh.a.a()
            Mh.m r10 = r10.i(r0)
            com.apple.android.music.player.f1$b r0 = new com.apple.android.music.player.f1$b
            r0.<init>()
            Jh.e r1 = new Jh.e
            r1.<init>(r10, r0)
            com.apple.android.music.player.f1$a r10 = new com.apple.android.music.player.f1$a
            r10.<init>()
            Jh.g r0 = new Jh.g
            r0.<init>(r1, r10)
            H.a r10 = new H.a
            r1 = 8
            r10.<init>(r1)
            r0.a(r11, r10)
        L75:
            return r9
    }

    public static void e(android.view.View... r5) {
            if (r5 == 0) goto L13
            int r0 = r5.length
            if (r0 <= 0) goto L13
            int r0 = r5.length
            r1 = 0
            r2 = r1
        L8:
            if (r2 >= r0) goto L13
            r3 = r5[r2]
            r4 = 0
            r3.setLayerType(r1, r4)
            int r2 = r2 + 1
            goto L8
        L13:
            return
    }

    public static android.os.Bundle f(android.view.View r8) {
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = com.apple.android.music.utils.G.f51118p
            r2 = 0
            r0.putBoolean(r1, r2)
            int r1 = r8.getWidth()
            int r3 = r8.getHeight()
            android.graphics.Bitmap$Config r4 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r1 = android.graphics.Bitmap.createBitmap(r1, r3, r4)
            android.graphics.Canvas r3 = new android.graphics.Canvas
            r3.<init>(r1)
            int r4 = r8.getLeft()
            int r5 = r8.getTop()
            int r6 = r8.getRight()
            int r7 = r8.getBottom()
            r8.layout(r4, r5, r6, r7)
            r8.draw(r3)
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream
            r3.<init>()
            android.graphics.Bitmap$CompressFormat r4 = android.graphics.Bitmap.CompressFormat.PNG
            r5 = 100
            r1.compress(r4, r5, r3)
            java.lang.String r4 = com.apple.android.music.utils.G.f51123u
            byte[] r3 = r3.toByteArray()
            r0.putByteArray(r4, r3)
            r1.recycle()
            r1 = 2
            int[] r1 = new int[r1]
            r8.getLocationOnScreen(r1)
            r2 = r1[r2]
            r3 = 1
            r1 = r1[r3]
            java.lang.String r3 = com.apple.android.music.utils.G.f51119q
            r0.putInt(r3, r2)
            java.lang.String r2 = com.apple.android.music.utils.G.f51120r
            r0.putInt(r2, r1)
            java.lang.String r1 = com.apple.android.music.utils.G.f51121s
            int r2 = r8.getWidth()
            r0.putInt(r1, r2)
            java.lang.String r1 = com.apple.android.music.utils.G.f51122t
            int r8 = r8.getHeight()
            r0.putInt(r1, r8)
            return r0
    }

    public static void g(androidx.fragment.app.ActivityC2871t r2, com.apple.android.music.player.fragment.PlayerMainFragment.l r3) {
            if (r2 == 0) goto L26
            android.view.Window r2 = r2.getWindow()
            android.view.View r2 = r2.getDecorView()
            int r0 = r2.getSystemUiVisibility()
            com.apple.android.music.player.fragment.PlayerMainFragment$l r1 = com.apple.android.music.player.fragment.PlayerMainFragment.l.LYRICS
            if (r3 != r1) goto L1c
            r3 = r0 & 2
            if (r3 != 0) goto L26
            r3 = r0 | 4098(0x1002, float:5.743E-42)
            r2.setSystemUiVisibility(r3)
            return
        L1c:
            r3 = r0 & 2
            r1 = 2
            if (r3 != r1) goto L26
            r3 = r0 & (-4099(0xffffffffffffeffd, float:NaN))
            r2.setSystemUiVisibility(r3)
        L26:
            return
    }

    public static boolean h(com.apple.android.music.model.PlaybackItem r4, com.apple.android.music.model.PlaybackItem r5) {
            if (r5 == 0) goto L14d
            int r0 = r4.getContentType()
            int r1 = r5.getContentType()
            if (r0 != r1) goto L14d
            java.lang.String r0 = r4.getId()
            if (r0 == 0) goto L20
            java.lang.String r0 = r4.getId()
            java.lang.String r1 = r5.getId()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L14d
        L20:
            long r0 = r4.getQueueId()
            long r2 = r5.getQueueId()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L14d
            long r0 = r4.getPersistentId()
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L42
            long r0 = r4.getPersistentId()
            long r2 = r5.getPersistentId()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L14d
        L42:
            java.lang.String r0 = r4.getTitle()
            if (r0 == 0) goto L56
            java.lang.String r0 = r4.getTitle()
            java.lang.String r1 = r5.getTitle()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L14d
        L56:
            java.lang.String r0 = r4.getArtistName()
            if (r0 == 0) goto L6a
            java.lang.String r0 = r4.getArtistName()
            java.lang.String r1 = r5.getArtistName()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L14d
        L6a:
            java.lang.String r0 = r4.getUrl()
            if (r0 == 0) goto L7e
            java.lang.String r0 = r4.getUrl()
            java.lang.String r1 = r5.getUrl()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L14d
        L7e:
            java.lang.String r0 = r4.getImageUrl()
            if (r0 == 0) goto L92
            java.lang.String r0 = r4.getImageUrl()
            java.lang.String r1 = r5.getImageUrl()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L14d
        L92:
            java.lang.String r0 = r4.getCollectionId()
            if (r0 == 0) goto La6
            java.lang.String r0 = r4.getCollectionId()
            java.lang.String r1 = r5.getCollectionId()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L14d
        La6:
            java.lang.String r0 = r4.getCollectionName()
            if (r0 == 0) goto Lba
            java.lang.String r0 = r4.getCollectionName()
            java.lang.String r1 = r5.getCollectionName()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L14d
        Lba:
            boolean r0 = r4.isExplicit()
            boolean r1 = r5.isExplicit()
            if (r0 != r1) goto L14d
            int r0 = r4.getRadioLikeState()
            int r1 = r5.getRadioLikeState()
            if (r0 != r1) goto L14d
            boolean r0 = r4.isLiveRadio()
            boolean r1 = r5.isLiveRadio()
            if (r0 != r1) goto L14d
            long r0 = r4.getPlaybackDuration()
            long r2 = r5.getPlaybackDuration()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L14d
            boolean r0 = r4.hasLyrics()
            boolean r1 = r5.hasLyrics()
            if (r0 != r1) goto L14d
            boolean r0 = r4.hasCustomLyrics()
            boolean r1 = r5.hasCustomLyrics()
            if (r0 != r1) goto L14d
            java.lang.String r0 = r4.customLyrics()
            if (r0 == 0) goto L10c
            java.lang.String r0 = r4.customLyrics()
            java.lang.String r1 = r5.customLyrics()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L14d
        L10c:
            java.lang.String r0 = r4.getStationProviderName()
            if (r0 == 0) goto L120
            java.lang.String r0 = r4.getStationProviderName()
            java.lang.String r1 = r5.getStationProviderName()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L14d
        L120:
            int r0 = r4.getLikeState()
            int r1 = r5.getLikeState()
            if (r0 != r1) goto L14d
            boolean r0 = r4.isFromCollaborativeContainer()
            boolean r1 = r5.isFromCollaborativeContainer()
            if (r0 != r1) goto L14d
            int r0 = r4.containerCollaboratorStatus()
            int r1 = r5.containerCollaboratorStatus()
            if (r0 != r1) goto L14d
            long r0 = r4.reactionCount()
            long r4 = r5.reactionCount()
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 == 0) goto L14b
            goto L14d
        L14b:
            r4 = 0
            return r4
        L14d:
            r4 = 1
            return r4
    }

    public static boolean i(com.apple.android.music.model.PlaybackItem r1) {
            if (r1 == 0) goto L1b
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.h()
            if (r0 == 0) goto L1b
            boolean r0 = r1.hasLyrics()
            if (r0 != 0) goto L19
            boolean r1 = r1.hasCustomLyrics()
            if (r1 == 0) goto L1b
        L19:
            r1 = 1
            return r1
        L1b:
            r1 = 0
            return r1
    }

    public static void j(p509z3.F r4, com.apple.android.music.player.Y0 r5) {
            r0 = 7
            boolean r0 = r4.h(r0)
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L13
            r0 = 6
            boolean r0 = r4.h(r0)
            if (r0 == 0) goto L11
            goto L13
        L11:
            r0 = r1
            goto L14
        L13:
            r0 = r2
        L14:
            r5.f46308e = r0
            r0 = 158(0x9e, float:2.21E-43)
            r5.notifyPropertyChanged(r0)
            int r0 = r4.Z()
            int r0 = r0 + r2
            z3.M r3 = r4.getCurrentTimeline()
            int r3 = r3.o()
            if (r0 < r3) goto L33
            int r0 = r4.getRepeatMode()
            if (r0 == 0) goto L31
            goto L33
        L31:
            r0 = r1
            goto L34
        L33:
            r0 = r2
        L34:
            r5.f46309f = r0
            r0 = 156(0x9c, float:2.19E-43)
            r5.notifyPropertyChanged(r0)
            r0 = 11
            boolean r0 = r4.h(r0)
            if (r0 == 0) goto L4c
            r0 = 12
            boolean r0 = r4.h(r0)
            if (r0 == 0) goto L4c
            r1 = r2
        L4c:
            r5.f46311h = r1
            r0 = 375(0x177, float:5.25E-43)
            r5.notifyPropertyChanged(r0)
            r0 = 14
            boolean r0 = r4.h(r0)
            r5.l = r0
            r0 = 398(0x18e, float:5.58E-43)
            r5.notifyPropertyChanged(r0)
            r0 = 15
            boolean r4 = r4.h(r0)
            r5.f46315y = r4
            r4 = 360(0x168, float:5.04E-43)
            r5.notifyPropertyChanged(r4)
            r5.notifyChange()
            return
    }

    public static void k(android.view.View... r5) {
            android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.ADD
            if (r5 == 0) goto L22
            int r1 = r5.length
            if (r1 <= 0) goto L22
            android.graphics.Paint r1 = new android.graphics.Paint
            r2 = 7
            r1.<init>(r2)
            android.graphics.PorterDuffXfermode r2 = new android.graphics.PorterDuffXfermode
            r2.<init>(r0)
            r1.setXfermode(r2)
            int r0 = r5.length
            r2 = 0
        L17:
            if (r2 >= r0) goto L22
            r3 = r5[r2]
            r4 = 2
            r3.setLayerType(r4, r1)
            int r2 = r2 + 1
            goto L17
        L22:
            return
    }

    public static boolean l(com.apple.android.music.player.Y0 r3, com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoNative r4, com.apple.android.music.model.CollectionItemView r5) {
            r0 = 0
            r1 = 1
            if (r3 == 0) goto La
            boolean r3 = r3.f46304a
            if (r3 == 0) goto La
            r3 = r1
            goto Lb
        La:
            r3 = r0
        Lb:
            if (r4 == 0) goto L17
            Dk.a r4 = r4.getAvailableTiming()
            Dk.a r2 = Dk.a.None
            if (r4 != r2) goto L17
            r4 = r1
            goto L18
        L17:
            r4 = r0
        L18:
            if (r5 == 0) goto L2a
            boolean r2 = r5 instanceof com.apple.android.music.model.RadioStation
            if (r2 == 0) goto L2a
            com.apple.android.music.model.RadioStation r5 = (com.apple.android.music.model.RadioStation) r5
            com.apple.android.music.model.RadioStation$StreamType r5 = r5.getStreamType()
            com.apple.android.music.model.RadioStation$StreamType r2 = com.apple.android.music.model.RadioStation.StreamType.HLS
            if (r5 != r2) goto L2a
            r5 = r1
            goto L2b
        L2a:
            r5 = r0
        L2b:
            if (r3 != 0) goto L33
            if (r4 != 0) goto L33
            if (r5 == 0) goto L32
            goto L33
        L32:
            return r0
        L33:
            return r1
    }
}
