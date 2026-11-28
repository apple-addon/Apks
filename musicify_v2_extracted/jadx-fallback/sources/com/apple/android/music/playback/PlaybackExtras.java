package com.apple.android.music.playback;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007J%\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H\u0007¢\u0006\u0002\u0010\u001aJ\u001f\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0002\u0010\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/playback/PlaybackExtras;", "", "<init>", "()V", "PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_DEPTH", "", "PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_RATE", "PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_SAMPLE_RATE", "PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODEC_MIME_TYPE", "PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODECS", "PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CHANNEL_COUNT", "PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_TYPE", "PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_ID", "PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_LANGUAGE_TAG", "PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_ROLE_FLAGS", "putPlaybackFormat", "", "bundle", "Landroid/os/Bundle;", "format", "Lcom/apple/android/music/playback/player/PlaybackFormat;", "readPlaybackFormat", "putAvailableTracks", "tracks", "", "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;", "(Landroid/os/Bundle;[Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V", "readAvailableTracks", "(Landroid/os/Bundle;)[Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlaybackExtras {
    public static final int $stable = 0;
    public static final com.apple.android.music.playback.PlaybackExtras INSTANCE = null;
    public static final java.lang.String PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_ID = "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_ID";
    public static final java.lang.String PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_LANGUAGE_TAG = "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_LANGUAGE_TAG";
    public static final java.lang.String PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_ROLE_FLAGS = "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_ROLE_FLAGS";
    public static final java.lang.String PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_TYPE = "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_TYPE";
    public static final java.lang.String PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_DEPTH = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_DEPTH";
    public static final java.lang.String PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_RATE = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_RATE";
    public static final java.lang.String PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CHANNEL_COUNT = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CHANNEL_COUNT";
    public static final java.lang.String PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODECS = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODECS";
    public static final java.lang.String PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODEC_MIME_TYPE = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODEC_MIME_TYPE";
    public static final java.lang.String PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_SAMPLE_RATE = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_SAMPLE_RATE";

    static {
            com.apple.android.music.playback.PlaybackExtras r0 = new com.apple.android.music.playback.PlaybackExtras
            r0.<init>()
            com.apple.android.music.playback.PlaybackExtras.INSTANCE = r0
            return
    }

    private PlaybackExtras() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final void putAvailableTracks(android.os.Bundle r5, com.apple.android.music.playback.model.MediaPlayerTrackInfo[] r6) {
            java.lang.String r0 = "bundle"
            kotlin.jvm.internal.l.g(r5, r0)
            if (r6 != 0) goto L8
            return
        L8:
            int r0 = r6.length
            int[] r1 = new int[r0]
            r2 = 0
            r3 = r2
        Ld:
            if (r3 >= r0) goto L1a
            r4 = r6[r3]
            int r4 = r4.getType()
            r1[r3] = r4
            int r3 = r3 + 1
            goto Ld
        L1a:
            java.lang.String r0 = "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_TYPE"
            r5.putIntArray(r0, r1)
            int r0 = r6.length
            int[] r1 = new int[r0]
            r3 = r2
        L23:
            if (r3 >= r0) goto L30
            r4 = r6[r3]
            int r4 = r4.getId()
            r1[r3] = r4
            int r3 = r3 + 1
            goto L23
        L30:
            java.lang.String r0 = "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_ID"
            r5.putIntArray(r0, r1)
            int r0 = r6.length
            java.lang.String[] r1 = new java.lang.String[r0]
            r3 = r2
        L39:
            if (r3 >= r0) goto L46
            r4 = r6[r3]
            java.lang.String r4 = r4.getLanguageTag()
            r1[r3] = r4
            int r3 = r3 + 1
            goto L39
        L46:
            java.lang.String r0 = "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_LANGUAGE_TAG"
            r5.putStringArray(r0, r1)
            int r0 = r6.length
            int[] r1 = new int[r0]
        L4e:
            if (r2 >= r0) goto L5b
            r3 = r6[r2]
            int r3 = r3.getRoleFlags()
            r1[r2] = r3
            int r2 = r2 + 1
            goto L4e
        L5b:
            java.lang.String r6 = "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_ROLE_FLAGS"
            r5.putIntArray(r6, r1)
            return
    }

    public static final void putPlaybackFormat(android.os.Bundle r2, com.apple.android.music.playback.player.PlaybackFormat r3) {
            java.lang.String r0 = "bundle"
            kotlin.jvm.internal.l.g(r2, r0)
            if (r3 != 0) goto L8
            return
        L8:
            java.lang.String r0 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_DEPTH"
            int r1 = r3.getBitDepth()
            r2.putInt(r0, r1)
            java.lang.String r0 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_RATE"
            int r1 = r3.getBitRate()
            r2.putInt(r0, r1)
            java.lang.String r0 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_SAMPLE_RATE"
            int r1 = r3.getSampleRate()
            r2.putInt(r0, r1)
            java.lang.String r0 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODEC_MIME_TYPE"
            java.lang.String r1 = r3.getCodecMimeType()
            r2.putString(r0, r1)
            java.lang.String r0 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODECS"
            java.lang.String r1 = r3.getCodecs()
            r2.putString(r0, r1)
            java.lang.String r0 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CHANNEL_COUNT"
            int r3 = r3.getChannelCount()
            r2.putInt(r0, r3)
            return
    }

    public static final com.apple.android.music.playback.model.MediaPlayerTrackInfo[] readAvailableTracks(android.os.Bundle r11) {
            r0 = 0
            if (r11 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_TYPE"
            int[] r1 = r11.getIntArray(r1)
            if (r1 != 0) goto Ld
            return r0
        Ld:
            java.lang.String r2 = "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_ID"
            int[] r2 = r11.getIntArray(r2)
            if (r2 != 0) goto L16
            return r0
        L16:
            java.lang.String r3 = "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_LANGUAGE_TAG"
            java.lang.String[] r3 = r11.getStringArray(r3)
            if (r3 != 0) goto L1f
            return r0
        L1f:
            java.lang.String r4 = "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_ROLE_FLAGS"
            int[] r11 = r11.getIntArray(r4)
            if (r11 != 0) goto L28
            return r0
        L28:
            int r4 = r1.length
            int r5 = r2.length
            if (r5 != r4) goto L4a
            int r5 = r3.length
            if (r5 != r4) goto L4a
            int r5 = r11.length
            if (r5 == r4) goto L33
            goto L4a
        L33:
            com.apple.android.music.playback.model.MediaPlayerTrackInfo[] r0 = new com.apple.android.music.playback.model.MediaPlayerTrackInfo[r4]
            r5 = 0
        L36:
            if (r5 >= r4) goto L4a
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r6 = new com.apple.android.music.playback.model.MediaPlayerTrackInfo
            r7 = r1[r5]
            r8 = r2[r5]
            r9 = r3[r5]
            r10 = r11[r5]
            r6.<init>(r7, r8, r9, r10)
            r0[r5] = r6
            int r5 = r5 + 1
            goto L36
        L4a:
            return r0
    }

    public static final com.apple.android.music.playback.player.PlaybackFormat readPlaybackFormat(android.os.Bundle r3) {
            if (r3 == 0) goto L52
            java.lang.String r0 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODEC_MIME_TYPE"
            boolean r1 = r3.containsKey(r0)
            if (r1 != 0) goto Lb
            goto L52
        Lb:
            com.apple.android.music.playback.player.PlaybackFormat$Builder r1 = new com.apple.android.music.playback.player.PlaybackFormat$Builder
            r1.<init>()
            java.lang.String r2 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_DEPTH"
            int r2 = r3.getInt(r2)
            r1.bitDepth(r2)
            java.lang.String r2 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_RATE"
            int r2 = r3.getInt(r2)
            r1.bitRate(r2)
            java.lang.String r2 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_SAMPLE_RATE"
            int r2 = r3.getInt(r2)
            r1.sampleRate(r2)
            java.lang.String r0 = r3.getString(r0)
            java.lang.String r2 = ""
            if (r0 != 0) goto L34
            r0 = r2
        L34:
            r1.codecMimeType(r0)
            java.lang.String r0 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODECS"
            java.lang.String r0 = r3.getString(r0)
            if (r0 != 0) goto L40
            goto L41
        L40:
            r2 = r0
        L41:
            r1.codecs(r2)
            java.lang.String r0 = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CHANNEL_COUNT"
            int r3 = r3.getInt(r0)
            r1.channelCount(r3)
            com.apple.android.music.playback.player.PlaybackFormat r3 = r1.build()
            return r3
        L52:
            r3 = 0
            return r3
    }
}
