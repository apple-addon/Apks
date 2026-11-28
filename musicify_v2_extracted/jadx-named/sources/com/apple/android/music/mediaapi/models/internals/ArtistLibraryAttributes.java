package com.apple.android.music.mediaapi.models.internals;

import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.ArtworkVariantsInfo;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000fR\u0011\u0010\u001a\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/ArtistLibraryAttributes;", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "artist", "Lcom/apple/android/music/model/ArtistCollectionItem;", "<init>", "(Lcom/apple/android/music/model/ArtistCollectionItem;)V", "shareUrl", "", "kotlin.jvm.PlatformType", "getShareUrl", "()Ljava/lang/String;", "Ljava/lang/String;", "latestItemDateAdded", "", "getLatestItemDateAdded", "()J", "latestItemDatePlayed", "getLatestItemDatePlayed", "itemPlayCount", "getItemPlayCount", "itemCount", "", "getItemCount", "()I", "latestItemDateDownloaded", "getLatestItemDateDownloaded", "libraryItemCount", "getLibraryItemCount", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ArtistLibraryAttributes extends LibraryAttributes {
    private final int itemCount;
    private final long itemPlayCount;
    private final long latestItemDateAdded;
    private final long latestItemDateDownloaded;
    private final long latestItemDatePlayed;
    private final int libraryItemCount;
    private final String shareUrl;

    /* JADX WARN: Illegal instructions before constructor call */
    public ArtistLibraryAttributes(ArtistCollectionItem artist) {
        C19981l.m26525g(artist, "artist");
        long persistentId = artist.getPersistentId();
        String cloudId = artist.getCloudId();
        boolean zIsInLibrary = artist.isInLibrary();
        boolean zIsDownloaded = artist.isDownloaded();
        long fileSize = artist.getFileSize();
        int likeState = artist.getLikeState();
        int pinAction = artist.getPinAction();
        String artworkToken = artist.getArtworkToken();
        Map<ArtworkVariantType, String> allArtworkTokens = artist.getAllArtworkTokens();
        C19981l.m26524f(allArtworkTokens, "getAllArtworkTokens(...)");
        super(persistentId, cloudId, (String) null, zIsInLibrary, zIsDownloaded, fileSize, likeState, pinAction, artworkToken, (Map) allArtworkTokens, (ArtworkVariantsInfo) null, false, false, 0, 0.0d, 31744, (C19976g) null);
        this.shareUrl = artist.getUrl();
        Date latestItemDateAdded = artist.getLatestItemDateAdded();
        this.latestItemDateAdded = latestItemDateAdded != null ? latestItemDateAdded.getTime() : 0L;
        Date latestItemDatePlayed = artist.getLatestItemDatePlayed();
        this.latestItemDatePlayed = latestItemDatePlayed != null ? latestItemDatePlayed.getTime() : 0L;
        this.itemPlayCount = artist.getItemPlayCount();
        this.itemCount = artist.getItemCount();
        Date latestItemDateDownloaded = artist.getLatestItemDateDownloaded();
        this.latestItemDateDownloaded = latestItemDateDownloaded != null ? latestItemDateDownloaded.getTime() : 0L;
        this.libraryItemCount = artist.getLibraryItemCount();
    }

    public final int getItemCount() {
        return this.itemCount;
    }

    public final long getItemPlayCount() {
        return this.itemPlayCount;
    }

    public final long getLatestItemDateAdded() {
        return this.latestItemDateAdded;
    }

    public final long getLatestItemDateDownloaded() {
        return this.latestItemDateDownloaded;
    }

    public final long getLatestItemDatePlayed() {
        return this.latestItemDatePlayed;
    }

    public final int getLibraryItemCount() {
        return this.libraryItemCount;
    }

    public final String getShareUrl() {
        return this.shareUrl;
    }
}
