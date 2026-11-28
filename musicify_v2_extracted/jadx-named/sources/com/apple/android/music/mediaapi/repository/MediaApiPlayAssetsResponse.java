package com.apple.android.music.mediaapi.repository;

import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.internals.PlayAssetResult;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/repository/MediaApiPlayAssetsResponse;", "", "results", "Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;", "error", "Lcom/apple/android/music/mediaapi/models/Error;", "<init>", "(Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;Lcom/apple/android/music/mediaapi/models/Error;)V", "getResults", "()Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;", "setResults", "(Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;)V", "getError", "()Lcom/apple/android/music/mediaapi/models/Error;", "setError", "(Lcom/apple/android/music/mediaapi/models/Error;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class MediaApiPlayAssetsResponse {
    private Error error;
    private PlayAssetResult results;

    /* JADX WARN: Multi-variable type inference failed */
    public MediaApiPlayAssetsResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ MediaApiPlayAssetsResponse copy$default(MediaApiPlayAssetsResponse mediaApiPlayAssetsResponse, PlayAssetResult playAssetResult, Error error, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            playAssetResult = mediaApiPlayAssetsResponse.results;
        }
        if ((i10 & 2) != 0) {
            error = mediaApiPlayAssetsResponse.error;
        }
        return mediaApiPlayAssetsResponse.copy(playAssetResult, error);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlayAssetResult getResults() {
        return this.results;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Error getError() {
        return this.error;
    }

    public final MediaApiPlayAssetsResponse copy(PlayAssetResult results, Error error) {
        return new MediaApiPlayAssetsResponse(results, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MediaApiPlayAssetsResponse)) {
            return false;
        }
        MediaApiPlayAssetsResponse mediaApiPlayAssetsResponse = (MediaApiPlayAssetsResponse) other;
        return C19981l.m26521c(this.results, mediaApiPlayAssetsResponse.results) && C19981l.m26521c(this.error, mediaApiPlayAssetsResponse.error);
    }

    public final Error getError() {
        return this.error;
    }

    public final PlayAssetResult getResults() {
        return this.results;
    }

    public int hashCode() {
        PlayAssetResult playAssetResult = this.results;
        int iHashCode = (playAssetResult == null ? 0 : playAssetResult.hashCode()) * 31;
        Error error = this.error;
        return iHashCode + (error != null ? error.hashCode() : 0);
    }

    public final void setError(Error error) {
        this.error = error;
    }

    public final void setResults(PlayAssetResult playAssetResult) {
        this.results = playAssetResult;
    }

    public String toString() {
        return "MediaApiPlayAssetsResponse(results=" + this.results + ", error=" + this.error + ")";
    }

    public MediaApiPlayAssetsResponse(PlayAssetResult playAssetResult, Error error) {
        this.results = playAssetResult;
        this.error = error;
    }

    public /* synthetic */ MediaApiPlayAssetsResponse(PlayAssetResult playAssetResult, Error error, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : playAssetResult, (i10 & 2) != 0 ? null : error);
    }
}
