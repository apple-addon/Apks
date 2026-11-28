package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ \u0010\u000b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001b\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;", "", "assets", "", "Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;", "<init>", "([Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;)V", "getAssets", "()[Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;", "[Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;", "component1", "copy", "([Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;)Lcom/apple/android/music/mediaapi/models/internals/PlayAssetResult;", "equals", "", "other", "hashCode", "", "toString", "", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayAssetResult {
    private final com.apple.android.music.mediaapi.models.internals.PlayAsset[] assets;

    public PlayAssetResult() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public PlayAssetResult(com.apple.android.music.mediaapi.models.internals.PlayAsset[] r1) {
            r0 = this;
            r0.<init>()
            r0.assets = r1
            return
    }

    public /* synthetic */ PlayAssetResult(com.apple.android.music.mediaapi.models.internals.PlayAsset[] r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L5
            r1 = 0
        L5:
            r0.<init>(r1)
            return
    }

    public static /* synthetic */ com.apple.android.music.mediaapi.models.internals.PlayAssetResult copy$default(com.apple.android.music.mediaapi.models.internals.PlayAssetResult r0, com.apple.android.music.mediaapi.models.internals.PlayAsset[] r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            com.apple.android.music.mediaapi.models.internals.PlayAsset[] r1 = r0.assets
        L6:
            com.apple.android.music.mediaapi.models.internals.PlayAssetResult r0 = r0.copy(r1)
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.PlayAsset[] component1() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.PlayAsset[] r0 = r0.assets
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.PlayAssetResult copy(com.apple.android.music.mediaapi.models.internals.PlayAsset[] r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.PlayAssetResult r0 = new com.apple.android.music.mediaapi.models.internals.PlayAssetResult
            r0.<init>(r1)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.apple.android.music.mediaapi.models.internals.PlayAssetResult
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.mediaapi.models.internals.PlayAssetResult r4 = (com.apple.android.music.mediaapi.models.internals.PlayAssetResult) r4
            com.apple.android.music.mediaapi.models.internals.PlayAsset[] r3 = r3.assets
            com.apple.android.music.mediaapi.models.internals.PlayAsset[] r4 = r4.assets
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.PlayAsset[] getAssets() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.PlayAsset[] r0 = r0.assets
            return r0
    }

    public int hashCode() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.PlayAsset[] r0 = r0.assets
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = java.util.Arrays.hashCode(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            com.apple.android.music.mediaapi.models.internals.PlayAsset[] r2 = r2.assets
            java.lang.String r2 = java.util.Arrays.toString(r2)
            java.lang.String r0 = "PlayAssetResult(assets="
            java.lang.String r1 = ")"
            java.lang.String r2 = F9.j.c(r0, r2, r1)
            return r2
    }
}
