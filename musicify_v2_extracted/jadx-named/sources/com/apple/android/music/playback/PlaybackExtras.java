package com.apple.android.music.playback;

import android.os.Bundle;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import com.apple.android.music.playback.player.PlaybackFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0007J\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007J%\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018H\u0007¢\u0006\u0002\u0010\u001aJ\u001f\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0002\u0010\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/android/music/playback/PlaybackExtras;", "", "<init>", "()V", "PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_DEPTH", "", "PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_RATE", "PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_SAMPLE_RATE", "PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODEC_MIME_TYPE", "PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODECS", "PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CHANNEL_COUNT", "PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_TYPE", "PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_ID", "PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_LANGUAGE_TAG", "PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_ROLE_FLAGS", "putPlaybackFormat", "", "bundle", "Landroid/os/Bundle;", "format", "Lcom/apple/android/music/playback/player/PlaybackFormat;", "readPlaybackFormat", "putAvailableTracks", "tracks", "", "Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;", "(Landroid/os/Bundle;[Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;)V", "readAvailableTracks", "(Landroid/os/Bundle;)[Lcom/apple/android/music/playback/model/MediaPlayerTrackInfo;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PlaybackExtras {
    public static final int $stable = 0;
    public static final PlaybackExtras INSTANCE = new PlaybackExtras();
    public static final String PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_ID = "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_ID";
    public static final String PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_LANGUAGE_TAG = "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_LANGUAGE_TAG";
    public static final String PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_ROLE_FLAGS = "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_ROLE_FLAGS";
    public static final String PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_TYPE = "com.apple.android.music.playback.playbackstate.EXTRA_AVAILABLE_TRACKS_TYPE";
    public static final String PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_DEPTH = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_DEPTH";
    public static final String PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_RATE = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_RATE";
    public static final String PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CHANNEL_COUNT = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CHANNEL_COUNT";
    public static final String PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODECS = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODECS";
    public static final String PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODEC_MIME_TYPE = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODEC_MIME_TYPE";
    public static final String PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_SAMPLE_RATE = "com.apple.android.music.playback.playbackstate.PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_SAMPLE_RATE";

    private PlaybackExtras() {
    }

    public static final void putAvailableTracks(Bundle bundle, MediaPlayerTrackInfo[] tracks) {
        C19981l.m26525g(bundle, "bundle");
        if (tracks == null) {
            return;
        }
        int length = tracks.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = tracks[i10].getType();
        }
        bundle.putIntArray(PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_TYPE, iArr);
        int length2 = tracks.length;
        int[] iArr2 = new int[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            iArr2[i11] = tracks[i11].getId();
        }
        bundle.putIntArray(PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_ID, iArr2);
        int length3 = tracks.length;
        String[] strArr = new String[length3];
        for (int i12 = 0; i12 < length3; i12++) {
            strArr[i12] = tracks[i12].getLanguageTag();
        }
        bundle.putStringArray(PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_LANGUAGE_TAG, strArr);
        int length4 = tracks.length;
        int[] iArr3 = new int[length4];
        for (int i13 = 0; i13 < length4; i13++) {
            iArr3[i13] = tracks[i13].getRoleFlags();
        }
        bundle.putIntArray(PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_ROLE_FLAGS, iArr3);
    }

    public static final void putPlaybackFormat(Bundle bundle, PlaybackFormat format) {
        C19981l.m26525g(bundle, "bundle");
        if (format == null) {
            return;
        }
        bundle.putInt(PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_DEPTH, format.getBitDepth());
        bundle.putInt(PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_RATE, format.getBitRate());
        bundle.putInt(PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_SAMPLE_RATE, format.getSampleRate());
        bundle.putString(PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODEC_MIME_TYPE, format.getCodecMimeType());
        bundle.putString(PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODECS, format.getCodecs());
        bundle.putInt(PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CHANNEL_COUNT, format.getChannelCount());
    }

    public static final MediaPlayerTrackInfo[] readAvailableTracks(Bundle bundle) {
        int[] intArray;
        int[] intArray2;
        String[] stringArray;
        int[] intArray3;
        MediaPlayerTrackInfo[] mediaPlayerTrackInfoArr = null;
        if (bundle == null || (intArray = bundle.getIntArray(PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_TYPE)) == null || (intArray2 = bundle.getIntArray(PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_ID)) == null || (stringArray = bundle.getStringArray(PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_LANGUAGE_TAG)) == null || (intArray3 = bundle.getIntArray(PLAYBACK_STATE_EXTRA_AVAILABLE_TRACKS_ROLE_FLAGS)) == null) {
            return null;
        }
        int length = intArray.length;
        if (intArray2.length == length && stringArray.length == length && intArray3.length == length) {
            mediaPlayerTrackInfoArr = new MediaPlayerTrackInfo[length];
            for (int i10 = 0; i10 < length; i10++) {
                mediaPlayerTrackInfoArr[i10] = new MediaPlayerTrackInfo(intArray[i10], intArray2[i10], stringArray[i10], intArray3[i10]);
            }
        }
        return mediaPlayerTrackInfoArr;
    }

    public static final PlaybackFormat readPlaybackFormat(Bundle bundle) {
        if (bundle == null || !bundle.containsKey(PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODEC_MIME_TYPE)) {
            return null;
        }
        PlaybackFormat.Builder builder = new PlaybackFormat.Builder();
        builder.bitDepth(bundle.getInt(PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_DEPTH));
        builder.bitRate(bundle.getInt(PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_BIT_RATE));
        builder.sampleRate(bundle.getInt(PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_SAMPLE_RATE));
        String string = bundle.getString(PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODEC_MIME_TYPE);
        if (string == null) {
            string = "";
        }
        builder.codecMimeType(string);
        String string2 = bundle.getString(PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CODECS);
        builder.codecs(string2 != null ? string2 : "");
        builder.channelCount(bundle.getInt(PLAYBACK_STATE_EXTRA_PLAYBACK_FORMAT_CHANNEL_COUNT));
        return builder.build();
    }
}
