package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/GenreLibraryAttributes;", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "genre", "Lcom/apple/android/music/model/Genre;", "<init>", "(Lcom/apple/android/music/model/Genre;)V", "shareUrl", "", "kotlin.jvm.PlatformType", "getShareUrl", "()Ljava/lang/String;", "Ljava/lang/String;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GenreLibraryAttributes extends com.apple.android.music.mediaapi.models.internals.LibraryAttributes {
    private final java.lang.String shareUrl;

    public GenreLibraryAttributes(com.apple.android.music.model.Genre r24) {
            r23 = this;
            java.lang.String r0 = "genre"
            r1 = r24
            kotlin.jvm.internal.l.g(r1, r0)
            long r3 = r1.getPersistentId()
            boolean r7 = r1.isInLibrary()
            boolean r8 = r1.isDownloaded()
            long r9 = r1.getFileSize()
            int r11 = r1.getLikeState()
            java.lang.String r13 = r1.getArtworkToken()
            java.util.Map r14 = r1.getAllArtworkTokens()
            java.lang.String r0 = "getAllArtworkTokens(...)"
            kotlin.jvm.internal.l.f(r14, r0)
            r18 = 0
            r19 = 0
            r5 = 0
            r6 = 0
            r12 = -1
            r15 = 0
            r16 = 0
            r17 = 0
            r21 = 31744(0x7c00, float:4.4483E-41)
            r22 = 0
            r2 = r23
            r2.<init>(r3, r5, r6, r7, r8, r9, r11, r12, r13, r14, r15, r16, r17, r18, r19, r21, r22)
            java.lang.String r0 = r1.getUrl()
            r2.shareUrl = r0
            return
    }

    public final java.lang.String getShareUrl() {
            r0 = this;
            java.lang.String r0 = r0.shareUrl
            return r0
    }
}
