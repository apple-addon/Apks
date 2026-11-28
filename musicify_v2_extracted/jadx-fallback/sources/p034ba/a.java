package p034ba;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: ba.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C0423a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f35590a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f35591b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f35592c = null;

        static {
                com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf[] r0 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r2 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Playing     // Catch: java.lang.NoSuchFieldError -> L10
                int r2 = r2.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r0[r2] = r1     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                r2 = 2
                com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r3 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Paused     // Catch: java.lang.NoSuchFieldError -> L19
                int r3 = r3.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r0[r3] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                r3 = 3
                com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r4 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Stopped     // Catch: java.lang.NoSuchFieldError -> L22
                int r4 = r4.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r0[r4] = r3     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                r4 = 4
                com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r5 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Interrupted     // Catch: java.lang.NoSuchFieldError -> L2b
                int r5 = r5.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r0[r5] = r4     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                r5 = 5
                com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r6 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Seeking     // Catch: java.lang.NoSuchFieldError -> L34
                int r6 = r6.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r0[r6] = r5     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                r6 = 6
                com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r7 = com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf.PlaybackStateProtobuf_Unknown     // Catch: java.lang.NoSuchFieldError -> L3d
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r0[r7] = r6     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                p034ba.a.C0423a.f35590a = r0
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf[] r0 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r7 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.RepeatModeProtobuf_Unknown     // Catch: java.lang.NoSuchFieldError -> L4e
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> L4e
                r0[r7] = r1     // Catch: java.lang.NoSuchFieldError -> L4e
            L4e:
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r7 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.RepeatModeProtobuf_None     // Catch: java.lang.NoSuchFieldError -> L56
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> L56
                r0[r7] = r2     // Catch: java.lang.NoSuchFieldError -> L56
            L56:
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r7 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.RepeatModeProtobuf_One     // Catch: java.lang.NoSuchFieldError -> L5e
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5e
                r0[r7] = r3     // Catch: java.lang.NoSuchFieldError -> L5e
            L5e:
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r7 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.RepeatModeProtobuf_All     // Catch: java.lang.NoSuchFieldError -> L66
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> L66
                r0[r7] = r4     // Catch: java.lang.NoSuchFieldError -> L66
            L66:
                p034ba.a.C0423a.f35591b = r0
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf[] r0 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r7 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.ShuffleModeProtobuf_Unknown     // Catch: java.lang.NoSuchFieldError -> L77
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> L77
                r0[r7] = r1     // Catch: java.lang.NoSuchFieldError -> L77
            L77:
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r7 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.ShuffleModeProtobuf_Off     // Catch: java.lang.NoSuchFieldError -> L7f
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> L7f
                r0[r7] = r2     // Catch: java.lang.NoSuchFieldError -> L7f
            L7f:
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r7 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.ShuffleModeProtobuf_Songs     // Catch: java.lang.NoSuchFieldError -> L87
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> L87
                r0[r7] = r3     // Catch: java.lang.NoSuchFieldError -> L87
            L87:
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r7 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.ShuffleModeProtobuf_Albums     // Catch: java.lang.NoSuchFieldError -> L8f
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> L8f
                r0[r7] = r4     // Catch: java.lang.NoSuchFieldError -> L8f
            L8f:
                p034ba.a.C0423a.f35592c = r0
                com.apple.android.music.remoteclient.generated.Item$MediaType[] r0 = com.apple.android.music.remoteclient.generated.Item.MediaType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.remoteclient.generated.Item$MediaType r7 = com.apple.android.music.remoteclient.generated.Item.MediaType.UNKNOWN     // Catch: java.lang.NoSuchFieldError -> La0
                int r7 = r7.ordinal()     // Catch: java.lang.NoSuchFieldError -> La0
                r0[r7] = r1     // Catch: java.lang.NoSuchFieldError -> La0
            La0:
                com.apple.android.music.remoteclient.generated.Item$MediaType r1 = com.apple.android.music.remoteclient.generated.Item.MediaType.SONG     // Catch: java.lang.NoSuchFieldError -> La8
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> La8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> La8
            La8:
                com.apple.android.music.remoteclient.generated.Item$MediaType r1 = com.apple.android.music.remoteclient.generated.Item.MediaType.MUSIC_VIDEO     // Catch: java.lang.NoSuchFieldError -> Lb0
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lb0
                r0[r1] = r3     // Catch: java.lang.NoSuchFieldError -> Lb0
            Lb0:
                com.apple.android.music.remoteclient.generated.Item$MediaType r1 = com.apple.android.music.remoteclient.generated.Item.MediaType.AUDIO_PODCAST     // Catch: java.lang.NoSuchFieldError -> Lb8
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lb8
                r0[r1] = r4     // Catch: java.lang.NoSuchFieldError -> Lb8
            Lb8:
                com.apple.android.music.remoteclient.generated.Item$MediaType r1 = com.apple.android.music.remoteclient.generated.Item.MediaType.AUDIOBOOK     // Catch: java.lang.NoSuchFieldError -> Lc0
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lc0
                r0[r1] = r5     // Catch: java.lang.NoSuchFieldError -> Lc0
            Lc0:
                com.apple.android.music.remoteclient.generated.Item$MediaType r1 = com.apple.android.music.remoteclient.generated.Item.MediaType.MOVIE     // Catch: java.lang.NoSuchFieldError -> Lc8
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lc8
                r0[r1] = r6     // Catch: java.lang.NoSuchFieldError -> Lc8
            Lc8:
                com.apple.android.music.remoteclient.generated.Item$MediaType r1 = com.apple.android.music.remoteclient.generated.Item.MediaType.TV_EPISODE     // Catch: java.lang.NoSuchFieldError -> Ld1
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Ld1
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Ld1
            Ld1:
                com.apple.android.music.remoteclient.generated.Item$MediaType r1 = com.apple.android.music.remoteclient.generated.Item.MediaType.VIDEO_PODCAST     // Catch: java.lang.NoSuchFieldError -> Ldb
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Ldb
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Ldb
            Ldb:
                return
        }
    }

    public static final int a(com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r6) {
            r0 = 1
            r1 = 0
            com.google.protobuf.h r2 = r6.getUserInfoData()     // Catch: java.lang.Exception -> L22
            java.nio.charset.Charset r3 = java.nio.charset.Charset.defaultCharset()     // Catch: java.lang.Exception -> L22
            java.lang.String r2 = r2.B(r3)     // Catch: java.lang.Exception -> L22
            java.util.LinkedHashMap r2 = com.apple.android.music.utils.B0.q(r2)     // Catch: java.lang.Exception -> L22
            r3 = 0
            if (r2 == 0) goto L24
            java.lang.String r4 = "raTy"
            java.lang.Object r4 = r2.get(r4)     // Catch: java.lang.Exception -> L22
            if (r4 != 0) goto L25
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L22
            goto L25
        L22:
            r4 = r1
            goto L54
        L24:
            r4 = r3
        L25:
            boolean r5 = r4 instanceof java.lang.Double     // Catch: java.lang.Exception -> L22
            if (r5 == 0) goto L2c
            java.lang.Double r4 = (java.lang.Double) r4     // Catch: java.lang.Exception -> L22
            goto L2d
        L2c:
            r4 = r3
        L2d:
            if (r4 == 0) goto L35
            double r4 = r4.doubleValue()     // Catch: java.lang.Exception -> L22
            int r4 = (int) r4
            goto L36
        L35:
            r4 = r1
        L36:
            if (r2 == 0) goto L45
            java.lang.String r5 = "raSty"
            java.lang.Object r2 = r2.get(r5)     // Catch: java.lang.Exception -> L54
            if (r2 != 0) goto L46
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L54
            goto L46
        L45:
            r2 = r3
        L46:
            boolean r5 = r2 instanceof java.lang.Double     // Catch: java.lang.Exception -> L54
            if (r5 == 0) goto L4d
            r3 = r2
            java.lang.Double r3 = (java.lang.Double) r3     // Catch: java.lang.Exception -> L54
        L4d:
            if (r3 == 0) goto L54
            double r1 = r3.doubleValue()     // Catch: java.lang.Exception -> L54
            int r1 = (int) r1
        L54:
            r6.getMediaType()
            r6.getRadioStationName()
            r6.getIsAlwaysLive()
            java.lang.String r2 = r6.getRadioStationName()
            java.lang.String r3 = "getRadioStationName(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            int r2 = r2.length()
            if (r2 <= 0) goto L6f
            r6 = 9
            goto L99
        L6f:
            r2 = 4
            if (r4 != r2) goto L77
            if (r1 != r0) goto L77
            r6 = 27
            goto L99
        L77:
            int r6 = r6.getMediaType()
            switch(r6) {
                case 0: goto L93;
                case 1: goto L90;
                case 2: goto L8d;
                case 3: goto L8a;
                case 4: goto L87;
                case 5: goto L84;
                case 6: goto L81;
                default: goto L7e;
            }
        L7e:
            com.apple.android.music.remoteclient.generated.Container$ContainerType r6 = com.apple.android.music.remoteclient.generated.Container.ContainerType.UNKNOWN
            goto L95
        L81:
            com.apple.android.music.remoteclient.generated.Container$ContainerType r6 = com.apple.android.music.remoteclient.generated.Container.ContainerType.UNKNOWN
            goto L95
        L84:
            com.apple.android.music.remoteclient.generated.Container$ContainerType r6 = com.apple.android.music.remoteclient.generated.Container.ContainerType.SEASON
            goto L95
        L87:
            com.apple.android.music.remoteclient.generated.Container$ContainerType r6 = com.apple.android.music.remoteclient.generated.Container.ContainerType.ARTIST
            goto L95
        L8a:
            com.apple.android.music.remoteclient.generated.Container$ContainerType r6 = com.apple.android.music.remoteclient.generated.Container.ContainerType.RADIO_STATION
            goto L95
        L8d:
            com.apple.android.music.remoteclient.generated.Container$ContainerType r6 = com.apple.android.music.remoteclient.generated.Container.ContainerType.PLAYLIST
            goto L95
        L90:
            com.apple.android.music.remoteclient.generated.Container$ContainerType r6 = com.apple.android.music.remoteclient.generated.Container.ContainerType.ALBUM
            goto L95
        L93:
            com.apple.android.music.remoteclient.generated.Container$ContainerType r6 = com.apple.android.music.remoteclient.generated.Container.ContainerType.UNKNOWN
        L95:
            int r6 = r6.ordinal()
        L99:
            return r6
    }

    public static final java.util.ArrayList b(com.apple.android.music.playback.queue.PlaybackQueueManager r6, int r7, int r8, Ba.c0 r9) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "shouldInclude"
            kotlin.jvm.internal.l.g(r9, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        Lf:
            if (r7 >= r8) goto L7e
            com.apple.android.music.playback.model.PlayerQueueItem r1 = r6.getItemAtIndex(r7)
            if (r1 != 0) goto L18
            goto L7b
        L18:
            java.lang.Object r2 = r9.invoke(r1)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L28
            r1.getPlaybackQueueId()
            goto L7b
        L28:
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r1.getItem()
            java.lang.String r2 = r2.getSubscriptionStoreId()
            if (r2 == 0) goto L38
            java.lang.Long r2 = Gj.v.r(r2)
            if (r2 != 0) goto L48
        L38:
            com.apple.android.music.playback.model.PlayerMediaItem r2 = r1.getItem()
            java.lang.String r2 = r2.getPlaybackStoreId()
            if (r2 == 0) goto L47
            java.lang.Long r2 = Gj.v.r(r2)
            goto L48
        L47:
            r2 = 0
        L48:
            if (r2 == 0) goto L7b
            sa.a r3 = new sa.a
            long r4 = r2.longValue()
            com.apple.android.music.playback.model.PlayerMediaItem r1 = r1.getItem()
            int r1 = r1.getType()
            switch(r1) {
                case 0: goto L73;
                case 1: goto L70;
                case 2: goto L6d;
                case 3: goto L6a;
                case 4: goto L67;
                case 5: goto L64;
                case 6: goto L61;
                case 7: goto L5e;
                default: goto L5b;
            }
        L5b:
            com.apple.android.music.remoteclient.generated.Item$MediaType r1 = com.apple.android.music.remoteclient.generated.Item.MediaType.UNKNOWN
            goto L75
        L5e:
            com.apple.android.music.remoteclient.generated.Item$MediaType r1 = com.apple.android.music.remoteclient.generated.Item.MediaType.MUSIC_VIDEO
            goto L75
        L61:
            com.apple.android.music.remoteclient.generated.Item$MediaType r1 = com.apple.android.music.remoteclient.generated.Item.MediaType.MUSIC_VIDEO
            goto L75
        L64:
            com.apple.android.music.remoteclient.generated.Item$MediaType r1 = com.apple.android.music.remoteclient.generated.Item.MediaType.SONG
            goto L75
        L67:
            com.apple.android.music.remoteclient.generated.Item$MediaType r1 = com.apple.android.music.remoteclient.generated.Item.MediaType.TV_EPISODE
            goto L75
        L6a:
            com.apple.android.music.remoteclient.generated.Item$MediaType r1 = com.apple.android.music.remoteclient.generated.Item.MediaType.MOVIE
            goto L75
        L6d:
            com.apple.android.music.remoteclient.generated.Item$MediaType r1 = com.apple.android.music.remoteclient.generated.Item.MediaType.MUSIC_VIDEO
            goto L75
        L70:
            com.apple.android.music.remoteclient.generated.Item$MediaType r1 = com.apple.android.music.remoteclient.generated.Item.MediaType.SONG
            goto L75
        L73:
            com.apple.android.music.remoteclient.generated.Item$MediaType r1 = com.apple.android.music.remoteclient.generated.Item.MediaType.UNKNOWN
        L75:
            r3.<init>(r4, r1)
            r0.add(r3)
        L7b:
            int r7 = r7 + 1
            goto Lf
        L7e:
            return r0
    }

    public static final int c(int r3) {
            int r0 = com.apple.android.music.common.C3494u0.f41785a
            r0 = 3
            if (r3 == r0) goto L1b
            r1 = 4
            if (r3 == r1) goto L19
            r2 = 6
            if (r3 == r2) goto L18
            r1 = 9
            if (r3 == r1) goto L17
            r0 = 27
            if (r3 == r0) goto L15
            r3 = 0
            return r3
        L15:
            r3 = 5
            return r3
        L17:
            return r0
        L18:
            return r1
        L19:
            r3 = 2
            return r3
        L1b:
            r3 = 1
            return r3
    }

    public static final int d(com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            int[] r0 = p034ba.a.C0423a.f35591b
            int r4 = r4.ordinal()
            r4 = r0[r4]
            r0 = 1
            r1 = 0
            if (r4 == r0) goto L1d
            r2 = 2
            if (r4 == r2) goto L1d
            r3 = 3
            if (r4 == r3) goto L1c
            r0 = 4
            if (r4 == r0) goto L1b
            return r1
        L1b:
            return r2
        L1c:
            return r0
        L1d:
            return r1
    }

    public static final int e(com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            int[] r0 = p034ba.a.C0423a.f35592c
            int r3 = r3.ordinal()
            r3 = r0[r3]
            r0 = -1
            r1 = 1
            if (r3 == r1) goto L1b
            r2 = 2
            if (r3 == r2) goto L19
            r2 = 3
            if (r3 == r2) goto L18
            return r0
        L18:
            return r1
        L19:
            r3 = 0
            return r3
        L1b:
            return r0
    }

    public static final int f(com.apple.android.music.remoteclient.generated.PlaybackStateProtobuf r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            int[] r0 = p034ba.a.C0423a.f35590a
            int r1 = r1.ordinal()
            r1 = r0[r1]
            r0 = 0
            switch(r1) {
                case 1: goto L17;
                case 2: goto L15;
                case 3: goto L14;
                case 4: goto L14;
                case 5: goto L14;
                case 6: goto L12;
                default: goto L11;
            }
        L11:
            return r0
        L12:
            r1 = 3
            return r1
        L14:
            return r0
        L15:
            r1 = 2
            return r1
        L17:
            r1 = 1
            return r1
    }
}
