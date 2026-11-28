package com.apple.android.music.playback.player.text;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class MediaPlayerCaptionStyleCompat {
    public static final com.apple.android.music.playback.player.text.MediaPlayerCaptionStyleCompat DEFAULT = null;
    public static final int EDGE_TYPE_DEPRESSED = 4;
    public static final int EDGE_TYPE_DROP_SHADOW = 2;
    public static final int EDGE_TYPE_OUTLINE = 1;
    public static final int EDGE_TYPE_RAISED = 3;
    private com.google.android.exoplayer2.text.CaptionStyleCompat captionStyleCompat;

    static {
            com.apple.android.music.playback.player.text.MediaPlayerCaptionStyleCompat r0 = new com.apple.android.music.playback.player.text.MediaPlayerCaptionStyleCompat
            com.google.android.exoplayer2.text.CaptionStyleCompat r1 = com.google.android.exoplayer2.text.CaptionStyleCompat.DEFAULT
            r0.<init>(r1)
            com.apple.android.music.playback.player.text.MediaPlayerCaptionStyleCompat.DEFAULT = r0
            return
    }

    private MediaPlayerCaptionStyleCompat(com.google.android.exoplayer2.text.CaptionStyleCompat r1) {
            r0 = this;
            r0.<init>()
            r0.captionStyleCompat = r1
            return
    }

    public static com.apple.android.music.playback.player.text.MediaPlayerCaptionStyleCompat createFromCaptionStyle(android.view.accessibility.CaptioningManager.CaptionStyle r1) {
            com.google.android.exoplayer2.text.CaptionStyleCompat r1 = com.google.android.exoplayer2.text.CaptionStyleCompat.createFromCaptionStyle(r1)
            com.apple.android.music.playback.player.text.MediaPlayerCaptionStyleCompat r0 = new com.apple.android.music.playback.player.text.MediaPlayerCaptionStyleCompat
            r0.<init>(r1)
            return r0
    }

    public int getBackGroundColor() {
            r0 = this;
            com.google.android.exoplayer2.text.CaptionStyleCompat r0 = r0.captionStyleCompat
            int r0 = r0.backgroundColor
            return r0
    }

    public int getEdgeColor() {
            r0 = this;
            com.google.android.exoplayer2.text.CaptionStyleCompat r0 = r0.captionStyleCompat
            int r0 = r0.edgeColor
            return r0
    }

    public int getEdgeType() {
            r0 = this;
            com.google.android.exoplayer2.text.CaptionStyleCompat r0 = r0.captionStyleCompat
            int r0 = r0.edgeType
            return r0
    }

    public int getForegroundColor() {
            r0 = this;
            com.google.android.exoplayer2.text.CaptionStyleCompat r0 = r0.captionStyleCompat
            int r0 = r0.foregroundColor
            return r0
    }

    public android.graphics.Typeface getTypeface() {
            r0 = this;
            com.google.android.exoplayer2.text.CaptionStyleCompat r0 = r0.captionStyleCompat
            android.graphics.Typeface r0 = r0.typeface
            return r0
    }

    public int getWindowColor() {
            r0 = this;
            com.google.android.exoplayer2.text.CaptionStyleCompat r0 = r0.captionStyleCompat
            int r0 = r0.windowColor
            return r0
    }
}
