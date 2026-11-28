package com.apple.android.music.mediaapi.models.internals;

import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.ArtworkVariantsInfo;
import com.apple.android.music.model.Genre;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/GenreLibraryAttributes;", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "genre", "Lcom/apple/android/music/model/Genre;", "<init>", "(Lcom/apple/android/music/model/Genre;)V", "shareUrl", "", "kotlin.jvm.PlatformType", "getShareUrl", "()Ljava/lang/String;", "Ljava/lang/String;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GenreLibraryAttributes extends LibraryAttributes {
    private final String shareUrl;

    /* JADX WARN: Illegal instructions before constructor call */
    public GenreLibraryAttributes(Genre genre) {
        C19981l.m26525g(genre, "genre");
        long persistentId = genre.getPersistentId();
        boolean zIsInLibrary = genre.isInLibrary();
        boolean zIsDownloaded = genre.isDownloaded();
        long fileSize = genre.getFileSize();
        int likeState = genre.getLikeState();
        String artworkToken = genre.getArtworkToken();
        Map<ArtworkVariantType, String> allArtworkTokens = genre.getAllArtworkTokens();
        C19981l.m26524f(allArtworkTokens, "getAllArtworkTokens(...)");
        super(persistentId, (String) null, (String) null, zIsInLibrary, zIsDownloaded, fileSize, likeState, -1, artworkToken, (Map) allArtworkTokens, (ArtworkVariantsInfo) null, false, false, 0, 0.0d, 31744, (C19976g) null);
        this.shareUrl = genre.getUrl();
    }

    public final String getShareUrl() {
        return this.shareUrl;
    }
}
