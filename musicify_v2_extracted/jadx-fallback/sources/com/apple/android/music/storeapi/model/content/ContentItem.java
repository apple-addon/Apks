package com.apple.android.music.storeapi.model.content;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u0004\u0018\u00010\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u0005\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/storeapi/model/content/ContentItem;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "kind", "getKind", "name", "getName", "url", "getUrl", "artwork", "Lcom/apple/android/music/storeapi/model/content/Artwork;", "getArtwork", "()Lcom/apple/android/music/storeapi/model/content/Artwork;", "Lcom/apple/android/music/storeapi/model/content/AlbumItem;", "Lcom/apple/android/music/storeapi/model/content/PlaylistItem;", "Lcom/apple/android/music/storeapi/model/content/RadioStationItem;", "Lcom/apple/android/music/storeapi/model/content/SocialProfileItem;", "Lcom/apple/android/music/storeapi/model/content/UnknownContentItem;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ContentItem {
    private ContentItem() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ ContentItem(kotlin.jvm.internal.C5263g r1) {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract com.apple.android.music.storeapi.model.content.Artwork getArtwork();

    public abstract java.lang.String getId();

    public abstract java.lang.String getKind();

    public abstract java.lang.String getName();

    public abstract java.lang.String getUrl();
}
