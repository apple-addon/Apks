package com.apple.android.music.mediaapi.models.internals;

import com.apple.android.music.playback.model.GetTracksResponseConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ \u0010\u000b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001b\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;", "", GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS, "", "Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;", "<init>", "([Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;)V", "getAssets", "()[Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;", "[Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;", "component1", "copy", "([Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;)Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;", "equals", "", "other", "hashCode", "", "toString", "", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class PlayAssetResult {
    private final PlayAsset[] assets;

    /* JADX WARN: Multi-variable type inference failed */
    public PlayAssetResult() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PlayAssetResult copy$default(PlayAssetResult playAssetResult, PlayAsset[] playAssetArr, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            playAssetArr = playAssetResult.assets;
        }
        return playAssetResult.copy(playAssetArr);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlayAsset[] getAssets() {
        return this.assets;
    }

    public final PlayAssetResult copy(PlayAsset[] assets) {
        return new PlayAssetResult(assets);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PlayAssetResult) && C19981l.m26521c(this.assets, ((PlayAssetResult) other).assets);
    }

    public final PlayAsset[] getAssets() {
        return this.assets;
    }

    public int hashCode() {
        PlayAsset[] playAssetArr = this.assets;
        if (playAssetArr == null) {
            return 0;
        }
        return Arrays.hashCode(playAssetArr);
    }

    public String toString() {
        return C1364j.m2297c("PlayAssetResult(assets=", Arrays.toString(this.assets), ")");
    }

    public PlayAssetResult(PlayAsset[] playAssetArr) {
        this.assets = playAssetArr;
    }

    public /* synthetic */ PlayAssetResult(PlayAsset[] playAssetArr, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : playAssetArr);
    }
}
