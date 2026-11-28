package com.apple.android.music.playback.util;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class MetadataUtil {
    private static final int ARTWORK_URL_GROUP_CROP_TYPE = 3;
    private static final int ARTWORK_URL_GROUP_FORMAT = 4;
    private static final int ARTWORK_URL_GROUP_HEIGHT = 2;
    private static final int ARTWORK_URL_GROUP_WIDTH = 1;
    private static final java.util.regex.Pattern ARTWORK_URL_PATTERN = null;
    private static final java.lang.String DEFAULT_ARTWORK_CROP_TYPE = "bb";
    private static final java.lang.String DEFAULT_ARTWORK_FORMAT = "jpg";

    static {
            java.lang.String r0 = "(\\{w\\})|(\\{h\\})|(\\{c\\})|(\\{f\\})"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.util.MetadataUtil.ARTWORK_URL_PATTERN = r0
            return
    }

    public MetadataUtil() {
            r0 = this;
            r0.<init>()
            return
    }

    public static long itemDurationUs(com.apple.android.music.playback.model.PlayerMediaItem r6) {
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r6 != 0) goto L8
            return r0
        L8:
            long r2 = r6.getDuration()
            r4 = -1
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 != 0) goto L13
            return r0
        L13:
            r0 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r0
            return r2
    }

    public static java.lang.String replaceArtworkUrlDimensions(java.lang.String r5, int r6, int r7, java.lang.String r8) {
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            r0.<init>()
            java.util.regex.Pattern r1 = com.apple.android.music.playback.util.MetadataUtil.ARTWORK_URL_PATTERN
            java.util.regex.Matcher r5 = r1.matcher(r5)
            int r1 = r5.groupCount()
        Lf:
            boolean r2 = r5.find()
            if (r2 == 0) goto L4d
            r2 = 1
            r3 = r2
        L17:
            if (r3 > r1) goto Lf
            java.lang.String r4 = r5.group(r3)
            if (r4 == 0) goto L4a
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L4a
            if (r3 == r2) goto L43
            r4 = 2
            if (r3 == r4) goto L3b
            r4 = 3
            if (r3 == r4) goto L37
            r4 = 4
            if (r3 == r4) goto L31
            goto L4a
        L31:
            java.lang.String r4 = "jpg"
            r5.appendReplacement(r0, r4)
            goto L4a
        L37:
            r5.appendReplacement(r0, r8)
            goto L4a
        L3b:
            java.lang.String r4 = java.lang.Integer.toString(r7)
            r5.appendReplacement(r0, r4)
            goto L4a
        L43:
            java.lang.String r4 = java.lang.Integer.toString(r6)
            r5.appendReplacement(r0, r4)
        L4a:
            int r3 = r3 + 1
            goto L17
        L4d:
            r5.appendTail(r0)
            java.lang.String r5 = r0.toString()
            return r5
    }
}
