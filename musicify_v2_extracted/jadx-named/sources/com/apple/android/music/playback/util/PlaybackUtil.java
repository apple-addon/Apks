package com.apple.android.music.playback.util;

import android.net.Uri;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.model.PlaybackSource;
import java.io.File;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class PlaybackUtil {
    private PlaybackUtil() {
    }

    public static boolean isFileUri(Uri uri) {
        String scheme = uri.getScheme();
        return scheme == null || scheme.isEmpty() || "file".equals(scheme);
    }

    public static boolean isReadableFile(Uri uri) {
        if (!isFileUri(uri)) {
            return false;
        }
        File file = new File(uri.getPath());
        return file.exists() && file.canRead();
    }

    public static boolean isValidAssetFlavor(String str) {
        if (str != null && !str.isEmpty()) {
            for (String str2 : MediaAssetFlavorType.AUDIO_FLAVORS_SORTED) {
                if (str.equals(str2)) {
                    return true;
                }
            }
            for (String str3 : MediaAssetFlavorType.VIDEO_FLAVORS_SORTED) {
                if (str.equals(str3)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String mediaContainerTypeString(int i10) {
        if (i10 == 1) {
            return Relationship.ALBUM_RELATIONSHIP_KEY;
        }
        if (i10 == 2) {
            return Relationship.PLAYLIST_RELATIONSHIP_KEY;
        }
        if (i10 == 3) {
            return "radioStation";
        }
        if (i10 != 4) {
            return i10 != 6 ? PlaybackSource.UNKNOWN : "AutoPlay";
        }
        return "artist";
    }

    public static String mediaItemTypeString(int i10) {
        switch (i10) {
            case 1:
                return Relationship.SONG_RELATIONSHIP_KEY;
            case 2:
                return "musicVideo";
            case 3:
                return "movie";
            case 4:
                return "tvEpisode";
            case 5:
                return "uploadedAudio";
            case 6:
                return "uploadedVideo";
            case 7:
                return "trailer";
            default:
                return PlaybackSource.UNKNOWN;
        }
    }
}
