package com.apple.android.music.playback.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class PlaybackUtil {
    private PlaybackUtil() {
            r0 = this;
            r0.<init>()
            return
    }

    public static boolean isFileUri(android.net.Uri r1) {
            java.lang.String r1 = r1.getScheme()
            if (r1 == 0) goto L17
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L17
            java.lang.String r0 = "file"
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L15
            goto L17
        L15:
            r1 = 0
            return r1
        L17:
            r1 = 1
            return r1
    }

    public static boolean isReadableFile(android.net.Uri r2) {
            boolean r0 = isFileUri(r2)
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            java.io.File r0 = new java.io.File
            java.lang.String r2 = r2.getPath()
            r0.<init>(r2)
            boolean r2 = r0.exists()
            if (r2 == 0) goto L1f
            boolean r2 = r0.canRead()
            if (r2 == 0) goto L1f
            r2 = 1
            return r2
        L1f:
            return r1
    }

    public static boolean isValidAssetFlavor(java.lang.String r6) {
            r0 = 0
            if (r6 == 0) goto L2f
            boolean r1 = r6.isEmpty()
            if (r1 == 0) goto La
            goto L2f
        La:
            java.lang.String[] r1 = com.apple.android.music.playback.model.MediaAssetFlavorType.AUDIO_FLAVORS_SORTED
            int r2 = r1.length
            r3 = r0
        Le:
            r4 = 1
            if (r3 >= r2) goto L1d
            r5 = r1[r3]
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L1a
            return r4
        L1a:
            int r3 = r3 + 1
            goto Le
        L1d:
            java.lang.String[] r1 = com.apple.android.music.playback.model.MediaAssetFlavorType.VIDEO_FLAVORS_SORTED
            int r2 = r1.length
            r3 = r0
        L21:
            if (r3 >= r2) goto L2f
            r5 = r1[r3]
            boolean r5 = r6.equals(r5)
            if (r5 == 0) goto L2c
            return r4
        L2c:
            int r3 = r3 + 1
            goto L21
        L2f:
            return r0
    }

    public static java.lang.String mediaContainerTypeString(int r1) {
            r0 = 1
            if (r1 == r0) goto L1e
            r0 = 2
            if (r1 == r0) goto L1b
            r0 = 3
            if (r1 == r0) goto L18
            r0 = 4
            if (r1 == r0) goto L15
            r0 = 6
            if (r1 == r0) goto L12
            java.lang.String r1 = "unknown"
            return r1
        L12:
            java.lang.String r1 = "AutoPlay"
            return r1
        L15:
            java.lang.String r1 = "artist"
            return r1
        L18:
            java.lang.String r1 = "radioStation"
            return r1
        L1b:
            java.lang.String r1 = "playlist"
            return r1
        L1e:
            java.lang.String r1 = "album"
            return r1
    }

    public static java.lang.String mediaItemTypeString(int r0) {
            switch(r0) {
                case 1: goto L18;
                case 2: goto L15;
                case 3: goto L12;
                case 4: goto Lf;
                case 5: goto Lc;
                case 6: goto L9;
                case 7: goto L6;
                default: goto L3;
            }
        L3:
            java.lang.String r0 = "unknown"
            return r0
        L6:
            java.lang.String r0 = "trailer"
            return r0
        L9:
            java.lang.String r0 = "uploadedVideo"
            return r0
        Lc:
            java.lang.String r0 = "uploadedAudio"
            return r0
        Lf:
            java.lang.String r0 = "tvEpisode"
            return r0
        L12:
            java.lang.String r0 = "movie"
            return r0
        L15:
            java.lang.String r0 = "musicVideo"
            return r0
        L18:
            java.lang.String r0 = "song"
            return r0
    }
}
