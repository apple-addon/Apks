package com.google.android.exoplayer2.text;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class CaptionStyleCompat {
    public static final com.google.android.exoplayer2.text.CaptionStyleCompat DEFAULT = null;
    public static final int EDGE_TYPE_DEPRESSED = 4;
    public static final int EDGE_TYPE_DROP_SHADOW = 2;
    public static final int EDGE_TYPE_NONE = 0;
    public static final int EDGE_TYPE_OUTLINE = 1;
    public static final int EDGE_TYPE_RAISED = 3;
    public static final int USE_TRACK_COLOR_SETTINGS = 1;
    public final int backgroundColor;
    public final int edgeColor;
    public final int edgeType;
    public final int foregroundColor;
    public final android.graphics.Typeface typeface;
    public final int windowColor;

    /* JADX INFO: compiled from: MusicApp */
    @java.lang.annotation.Documented
    @java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
    public @interface EdgeType {
    }

    static {
            com.google.android.exoplayer2.text.CaptionStyleCompat r0 = new com.google.android.exoplayer2.text.CaptionStyleCompat
            r5 = -1
            r6 = 0
            r1 = -1
            r2 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r3 = 0
            r4 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            com.google.android.exoplayer2.text.CaptionStyleCompat.DEFAULT = r0
            return
    }

    public CaptionStyleCompat(int r1, int r2, int r3, int r4, int r5, android.graphics.Typeface r6) {
            r0 = this;
            r0.<init>()
            r0.foregroundColor = r1
            r0.backgroundColor = r2
            r0.windowColor = r3
            r0.edgeType = r4
            r0.edgeColor = r5
            r0.typeface = r6
            return
    }

    @android.annotation.TargetApi(19)
    public static com.google.android.exoplayer2.text.CaptionStyleCompat createFromCaptionStyle(android.view.accessibility.CaptioningManager.CaptionStyle r2) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 21
            if (r0 < r1) goto Lb
            com.google.android.exoplayer2.text.CaptionStyleCompat r2 = createFromCaptionStyleV21(r2)
            return r2
        Lb:
            com.google.android.exoplayer2.text.CaptionStyleCompat r2 = createFromCaptionStyleV19(r2)
            return r2
    }

    @android.annotation.TargetApi(19)
    private static com.google.android.exoplayer2.text.CaptionStyleCompat createFromCaptionStyleV19(android.view.accessibility.CaptioningManager.CaptionStyle r7) {
            com.google.android.exoplayer2.text.CaptionStyleCompat r0 = new com.google.android.exoplayer2.text.CaptionStyleCompat
            int r1 = r7.foregroundColor
            int r2 = r7.backgroundColor
            int r4 = r7.edgeType
            int r5 = r7.edgeColor
            android.graphics.Typeface r6 = r7.getTypeface()
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    @android.annotation.TargetApi(21)
    private static com.google.android.exoplayer2.text.CaptionStyleCompat createFromCaptionStyleV21(android.view.accessibility.CaptioningManager.CaptionStyle r7) {
            com.google.android.exoplayer2.text.CaptionStyleCompat r0 = new com.google.android.exoplayer2.text.CaptionStyleCompat
            boolean r1 = r7.hasForegroundColor()
            if (r1 == 0) goto Lb
            int r1 = r7.foregroundColor
            goto Lf
        Lb:
            com.google.android.exoplayer2.text.CaptionStyleCompat r1 = com.google.android.exoplayer2.text.CaptionStyleCompat.DEFAULT
            int r1 = r1.foregroundColor
        Lf:
            boolean r2 = r7.hasBackgroundColor()
            if (r2 == 0) goto L18
            int r2 = r7.backgroundColor
            goto L1c
        L18:
            com.google.android.exoplayer2.text.CaptionStyleCompat r2 = com.google.android.exoplayer2.text.CaptionStyleCompat.DEFAULT
            int r2 = r2.backgroundColor
        L1c:
            boolean r3 = r7.hasWindowColor()
            if (r3 == 0) goto L25
            int r3 = r7.windowColor
            goto L29
        L25:
            com.google.android.exoplayer2.text.CaptionStyleCompat r3 = com.google.android.exoplayer2.text.CaptionStyleCompat.DEFAULT
            int r3 = r3.windowColor
        L29:
            boolean r4 = r7.hasEdgeType()
            if (r4 == 0) goto L32
            int r4 = r7.edgeType
            goto L36
        L32:
            com.google.android.exoplayer2.text.CaptionStyleCompat r4 = com.google.android.exoplayer2.text.CaptionStyleCompat.DEFAULT
            int r4 = r4.edgeType
        L36:
            boolean r5 = r7.hasEdgeColor()
            if (r5 == 0) goto L3f
            int r5 = r7.edgeColor
            goto L43
        L3f:
            com.google.android.exoplayer2.text.CaptionStyleCompat r5 = com.google.android.exoplayer2.text.CaptionStyleCompat.DEFAULT
            int r5 = r5.edgeColor
        L43:
            android.graphics.Typeface r6 = r7.getTypeface()
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }
}
