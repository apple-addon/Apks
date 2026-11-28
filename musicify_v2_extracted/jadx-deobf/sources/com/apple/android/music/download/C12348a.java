package com.apple.android.music.download;

import android.content.Context;
import com.apple.android.music.model.AssetExtension;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.apple.android.music.playback.model.MediaAssetFlavorType;
import java.io.File;
import p603dc.C18088c;
import p712ja.C19383J;

/* JADX INFO: renamed from: com.apple.android.music.download.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12348a {
    /* JADX INFO: renamed from: a */
    public static File m16285a(Context context, PlaybackItem playbackItem) {
        File fileM16286b = m16286b(context);
        if (fileM16286b == null) {
            return null;
        }
        String id2 = playbackItem.getId();
        int playbackEndpointType = playbackItem.getPlaybackEndpointType();
        String str = "m4a";
        if (playbackEndpointType != 1 && playbackEndpointType != 2) {
            str = AssetExtension.SUBSCRIPTION;
        }
        String str2 = id2 + "_HQ." + str;
        fileM16286b.toString();
        return new File(fileM16286b, str2);
    }

    /* JADX INFO: renamed from: b */
    public static File m16286b(Context context) {
        String strM25689e;
        File file = (C19383J.m25687c() != EnumC12368g.SDCARD || (strM25689e = C19383J.m25689e()) == null) ? null : new File(strM25689e);
        if (file == null) {
            file = new File(context.getNoBackupFilesDir(), GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS);
        }
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    /* JADX INFO: renamed from: c */
    public static boolean m16287c(Context context, PlaybackItem playbackItem, boolean z10, String str) {
        boolean zDelete;
        boolean z11 = true;
        try {
            String strOfflineLyricsFilePath = playbackItem.offlineLyricsFilePath();
            if (strOfflineLyricsFilePath == null || strOfflineLyricsFilePath.isEmpty()) {
                zDelete = true;
            } else {
                File file = new File(strOfflineLyricsFilePath);
                if (file.exists()) {
                    zDelete = file.delete();
                } else {
                    zDelete = true;
                }
            }
            try {
                File fileM16285a = m16285a(context, playbackItem);
                if (fileM16285a != null && fileM16285a.exists()) {
                    zDelete = fileM16285a.delete();
                }
                File fileM16286b = m16286b(context);
                File file2 = fileM16286b == null ? null : new File(fileM16286b, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS.toLowerCase() + File.separator + playbackItem.getId());
                if (file2 != null && file2.exists()) {
                    File[] fileArrListFiles = file2.listFiles();
                    if (fileArrListFiles != null) {
                        for (File file3 : fileArrListFiles) {
                            if (file3 != null) {
                                file3.delete();
                            }
                        }
                    }
                    zDelete = file2.delete();
                }
                if (zDelete) {
                    return zDelete;
                }
                C18088c.m24076c(new Throwable("Error deleting offline files final hlsAssetDir " + file2 + " assetFile " + fileM16285a + " reason: " + str + " singleItem: " + z10));
                return true;
            } catch (Exception e10) {
                e = e10;
                z11 = zDelete;
                C18088c.m24076c(new Throwable("Exception deleting offline files " + e.getMessage() + " reason: " + str + " singleItem: " + z10));
                return z11;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }
}
