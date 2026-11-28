package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u000e\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0001¨\u0006\b"}, d2 = {"flavorToString", "", "flavor", "Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;", "flavorToNameString", "stringToFlavor", "nameStringToFlavor", "name", "SV_MediaApi_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AssetTokenFlavorKt {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor[] r0 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.PROVISIONAL_UPLOAD_VIDEO     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.SD480P_VIDEO     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.HD720P_VIDEO     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.SD_VIDEO     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.SD_VIDEO_WITH_PLUS_AUDIO     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.HD1080P_VIDEO     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.HQ     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.LW     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.SLW     // Catch: java.lang.NoSuchFieldError -> L5a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.LWHQ     // Catch: java.lang.NoSuchFieldError -> L64
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L64
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L64
            L64:
                com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.HLS     // Catch: java.lang.NoSuchFieldError -> L6e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6e
                r2 = 11
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L6e
            L6e:
                com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.UNKNOWN     // Catch: java.lang.NoSuchFieldError -> L78
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L78
                r2 = 12
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L78
            L78:
                com.apple.android.music.mediaapi.models.internals.AssetTokenFlavorKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public static final java.lang.String flavorToNameString(com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1) {
            java.lang.String r0 = "flavor"
            kotlin.jvm.internal.l.g(r1, r0)
            int[] r0 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavorKt.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r0[r1]
            switch(r1) {
                case 1: goto L37;
                case 2: goto L34;
                case 3: goto L31;
                case 4: goto L2e;
                case 5: goto L2b;
                case 6: goto L28;
                case 7: goto L25;
                case 8: goto L22;
                case 9: goto L1f;
                case 10: goto L1c;
                case 11: goto L19;
                case 12: goto L16;
                default: goto L10;
            }
        L10:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L16:
            java.lang.String r1 = "UNKNOWN"
            return r1
        L19:
            java.lang.String r1 = "HLS"
            return r1
        L1c:
            java.lang.String r1 = "LWHQ"
            return r1
        L1f:
            java.lang.String r1 = "SLW"
            return r1
        L22:
            java.lang.String r1 = "LW"
            return r1
        L25:
            java.lang.String r1 = "HQ"
            return r1
        L28:
            java.lang.String r1 = "HD1080P_VIDEO"
            return r1
        L2b:
            java.lang.String r1 = "SD_VIDEO_WITH_PLUS_AUDIO"
            return r1
        L2e:
            java.lang.String r1 = "SD_VIDEO"
            return r1
        L31:
            java.lang.String r1 = "HD720P_VIDEO"
            return r1
        L34:
            java.lang.String r1 = "SD480P_VIDEO"
            return r1
        L37:
            java.lang.String r1 = "PROVISIONAL_UPLOAD_VIDEO"
            return r1
    }

    public static final java.lang.String flavorToString(com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1) {
            java.lang.String r0 = "flavor"
            kotlin.jvm.internal.l.g(r1, r0)
            int[] r0 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavorKt.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r0[r1]
            switch(r1) {
                case 1: goto L37;
                case 2: goto L34;
                case 3: goto L31;
                case 4: goto L2e;
                case 5: goto L2b;
                case 6: goto L28;
                case 7: goto L25;
                case 8: goto L22;
                case 9: goto L1f;
                case 10: goto L1c;
                case 11: goto L19;
                case 12: goto L16;
                default: goto L10;
            }
        L10:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L16:
            java.lang.String r1 = "unknown"
            return r1
        L19:
            java.lang.String r1 = "enhancedHls"
            return r1
        L1c:
            java.lang.String r1 = "lightweightPlus"
            return r1
        L1f:
            java.lang.String r1 = "superLightweight"
            return r1
        L22:
            java.lang.String r1 = "lightweight"
            return r1
        L25:
            java.lang.String r1 = "plus"
            return r1
        L28:
            java.lang.String r1 = "1080pHdVideo"
            return r1
        L2b:
            java.lang.String r1 = "sdVideoWithPlusAudio"
            return r1
        L2e:
            java.lang.String r1 = "sdVideo"
            return r1
        L31:
            java.lang.String r1 = "720pHdVideo"
            return r1
        L34:
            java.lang.String r1 = "sd480pVideo"
            return r1
        L37:
            java.lang.String r1 = "provisionalUploadVideo"
            return r1
    }

    public static final com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor nameStringToFlavor(java.lang.String r1) {
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.hashCode()
            switch(r0) {
                case -2051873799: goto L88;
                case -1033844463: goto L7c;
                case -788502701: goto L70;
                case 2313: goto L64;
                case 2443: goto L58;
                case 71631: goto L4c;
                case 82206: goto L40;
                case 2350036: goto L34;
                case 421505688: goto L28;
                case 1646512365: goto L1b;
                case 2092741340: goto Le;
                default: goto Lc;
            }
        Lc:
            goto L90
        Le:
            java.lang.String r0 = "PROVISIONAL_UPLOAD_VIDEO"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L18
            goto L90
        L18:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.PROVISIONAL_UPLOAD_VIDEO
            return r1
        L1b:
            java.lang.String r0 = "SD_VIDEO"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L25
            goto L90
        L25:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.SD_VIDEO
            return r1
        L28:
            java.lang.String r0 = "SD_VIDEO_WITH_PLUS_AUDIO"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L31
            goto L90
        L31:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.SD_VIDEO_WITH_PLUS_AUDIO
            return r1
        L34:
            java.lang.String r0 = "LWHQ"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L3d
            goto L90
        L3d:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.LWHQ
            return r1
        L40:
            java.lang.String r0 = "SLW"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L49
            goto L90
        L49:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.SLW
            return r1
        L4c:
            java.lang.String r0 = "HLS"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L55
            goto L90
        L55:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.HLS
            return r1
        L58:
            java.lang.String r0 = "LW"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L61
            goto L90
        L61:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.LW
            return r1
        L64:
            java.lang.String r0 = "HQ"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L6d
            goto L90
        L6d:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.HQ
            return r1
        L70:
            java.lang.String r0 = "HD720P_VIDEO"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L79
            goto L90
        L79:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.HD720P_VIDEO
            return r1
        L7c:
            java.lang.String r0 = "SD480P_VIDEO"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L85
            goto L90
        L85:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.SD480P_VIDEO
            return r1
        L88:
            java.lang.String r0 = "HD1080P_VIDEO"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L93
        L90:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.UNKNOWN
            return r1
        L93:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.HD1080P_VIDEO
            return r1
    }

    public static final com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor stringToFlavor(java.lang.String r1) {
            java.lang.String r0 = "flavor"
            kotlin.jvm.internal.l.g(r1, r0)
            int r0 = r1.hashCode()
            switch(r0) {
                case -2094703100: goto L88;
                case -1549940570: goto L7c;
                case -1497247986: goto L70;
                case -1216131943: goto L64;
                case -1003644472: goto L58;
                case -942728045: goto L4c;
                case -708059162: goto L40;
                case 3444122: goto L34;
                case 203632556: goto L28;
                case 1471396634: goto L1b;
                case 1929273514: goto Le;
                default: goto Lc;
            }
        Lc:
            goto L90
        Le:
            java.lang.String r0 = "sdVideo"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L18
            goto L90
        L18:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.SD_VIDEO
            return r1
        L1b:
            java.lang.String r0 = "provisionalUploadVideo"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L25
            goto L90
        L25:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.PROVISIONAL_UPLOAD_VIDEO
            return r1
        L28:
            java.lang.String r0 = "sdVideoWithPlusAudio"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L31
            goto L90
        L31:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.SD_VIDEO_WITH_PLUS_AUDIO
            return r1
        L34:
            java.lang.String r0 = "plus"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L3d
            goto L90
        L3d:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.HQ
            return r1
        L40:
            java.lang.String r0 = "sd480pVideo"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L49
            goto L90
        L49:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.SD480P_VIDEO
            return r1
        L4c:
            java.lang.String r0 = "superLightweight"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L55
            goto L90
        L55:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.SLW
            return r1
        L58:
            java.lang.String r0 = "lightweightPlus"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L61
            goto L90
        L61:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.LWHQ
            return r1
        L64:
            java.lang.String r0 = "enhancedHls"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L6d
            goto L90
        L6d:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.HLS
            return r1
        L70:
            java.lang.String r0 = "lightweight"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L79
            goto L90
        L79:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.LW
            return r1
        L7c:
            java.lang.String r0 = "1080pHdVideo"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L85
            goto L90
        L85:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.HD1080P_VIDEO
            return r1
        L88:
            java.lang.String r0 = "720pHdVideo"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L93
        L90:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.UNKNOWN
            return r1
        L93:
            com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor r1 = com.apple.android.music.mediaapi.models.internals.AssetTokenFlavor.HD720P_VIDEO
            return r1
    }
}
