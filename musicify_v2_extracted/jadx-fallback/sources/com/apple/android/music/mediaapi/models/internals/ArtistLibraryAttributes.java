package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000fR\u0011\u0010\u001a\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "artist", "Lcom/apple/android/music/model/ArtistCollectionItem;", "<init>", "(Lcom/apple/android/music/model/ArtistCollectionItem;)V", "shareUrl", "", "kotlin.jvm.PlatformType", "getShareUrl", "()Ljava/lang/String;", "Ljava/lang/String;", "latestItemDateAdded", "", "getLatestItemDateAdded", "()J", "latestItemDatePlayed", "getLatestItemDatePlayed", "itemPlayCount", "getItemPlayCount", "itemCount", "", "getItemCount", "()I", "latestItemDateDownloaded", "getLatestItemDateDownloaded", "libraryItemCount", "getLibraryItemCount", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ArtistLibraryAttributes extends com.apple.android.music.mediaapi.models.internals.LibraryAttributes {
    private final int itemCount;
    private final long itemPlayCount;
    private final long latestItemDateAdded;
    private final long latestItemDateDownloaded;
    private final long latestItemDatePlayed;
    private final int libraryItemCount;
    private final java.lang.String shareUrl;

    public ArtistLibraryAttributes(com.apple.android.music.model.ArtistCollectionItem r22) {
            r21 = this;
            java.lang.String r0 = "artist"
            r1 = r22
            kotlin.jvm.internal.l.g(r1, r0)
            long r1 = r22.getPersistentId()
            java.lang.String r3 = r22.getCloudId()
            boolean r5 = r22.isInLibrary()
            boolean r6 = r22.isDownloaded()
            long r7 = r22.getFileSize()
            int r9 = r22.getLikeState()
            int r10 = r22.getPinAction()
            java.lang.String r11 = r22.getArtworkToken()
            java.util.Map r12 = r22.getAllArtworkTokens()
            java.lang.String r0 = "getAllArtworkTokens(...)"
            kotlin.jvm.internal.l.f(r12, r0)
            r19 = 31744(0x7c00, float:4.4483E-41)
            r20 = 0
            r4 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r0 = r21
            r0.<init>(r1, r3, r4, r5, r6, r7, r9, r10, r11, r12, r13, r14, r15, r16, r17, r19, r20)
            java.lang.String r1 = r22.getUrl()
            r0.shareUrl = r1
            java.util.Date r1 = r22.getLatestItemDateAdded()
            r2 = 0
            if (r1 == 0) goto L54
            long r4 = r1.getTime()
            goto L55
        L54:
            r4 = r2
        L55:
            r0.latestItemDateAdded = r4
            java.util.Date r1 = r22.getLatestItemDatePlayed()
            if (r1 == 0) goto L62
            long r4 = r1.getTime()
            goto L63
        L62:
            r4 = r2
        L63:
            r0.latestItemDatePlayed = r4
            long r4 = r22.getItemPlayCount()
            r0.itemPlayCount = r4
            int r1 = r22.getItemCount()
            r0.itemCount = r1
            java.util.Date r1 = r22.getLatestItemDateDownloaded()
            if (r1 == 0) goto L7b
            long r2 = r1.getTime()
        L7b:
            r0.latestItemDateDownloaded = r2
            int r1 = r22.getLibraryItemCount()
            r0.libraryItemCount = r1
            return
    }

    public final int getItemCount() {
            r0 = this;
            int r0 = r0.itemCount
            return r0
    }

    public final long getItemPlayCount() {
            r2 = this;
            long r0 = r2.itemPlayCount
            return r0
    }

    public final long getLatestItemDateAdded() {
            r2 = this;
            long r0 = r2.latestItemDateAdded
            return r0
    }

    public final long getLatestItemDateDownloaded() {
            r2 = this;
            long r0 = r2.latestItemDateDownloaded
            return r0
    }

    public final long getLatestItemDatePlayed() {
            r2 = this;
            long r0 = r2.latestItemDatePlayed
            return r0
    }

    public final int getLibraryItemCount() {
            r0 = this;
            int r0 = r0.libraryItemCount
            return r0
    }

    public final java.lang.String getShareUrl() {
            r0 = this;
            java.lang.String r0 = r0.shareUrl
            return r0
    }
}
