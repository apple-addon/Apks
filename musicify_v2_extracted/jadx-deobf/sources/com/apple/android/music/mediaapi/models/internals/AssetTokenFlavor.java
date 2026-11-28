package com.apple.android.music.mediaapi.models.internals;

import com.apple.android.music.playback.model.MediaAssetFlavorType;
import com.apple.android.music.playback.model.PlaybackSource;
import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/AssetTokenFlavor;", "", "title", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "PROVISIONAL_UPLOAD_VIDEO", "SD480P_VIDEO", "HD720P_VIDEO", "SD_VIDEO", "SD_VIDEO_WITH_PLUS_AUDIO", "HD1080P_VIDEO", MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HIGH_BITRATE, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_LOW_BITRATE, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_ULTRA_LOW_BITRATE, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HIGH_BITRATE_LIGHTWEIGHT, MediaAssetFlavorType.FLAVOR_TYPE_AUDIO_HLS, "UNKNOWN", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public enum AssetTokenFlavor {
    PROVISIONAL_UPLOAD_VIDEO("provisionalUploadVideo"),
    SD480P_VIDEO("sd480pVideo"),
    HD720P_VIDEO("720pHdVideo"),
    SD_VIDEO("sdVideo"),
    SD_VIDEO_WITH_PLUS_AUDIO("sdVideoWithPlusAudio"),
    HD1080P_VIDEO("1080pHdVideo"),
    HQ("plus"),
    LW("lightweight"),
    SLW("superLight"),
    LWHQ("lightweightPlus"),
    HLS("enhancedHls"),
    UNKNOWN(PlaybackSource.UNKNOWN);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
    private final String title;

    AssetTokenFlavor(String str) {
        this.title = str;
    }

    public static InterfaceC18961a<AssetTokenFlavor> getEntries() {
        return $ENTRIES;
    }

    public final String getTitle() {
        return this.title;
    }
}
