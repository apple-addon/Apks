package com.apple.android.music.storeapi.model.content;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p134G4.C1505A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001f"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/content/UnknownContentItem;", "Lcom/apple/android/music/storeapi/model/content/ContentItem;", "id", "", "kind", "name", "url", "artwork", "Lcom/apple/android/music/storeapi/model/content/Artwork;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/content/Artwork;)V", "getId", "()Ljava/lang/String;", "getKind", "getName", "getUrl", "getArtwork", "()Lcom/apple/android/music/storeapi/model/content/Artwork;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class UnknownContentItem extends ContentItem {
    private final Artwork artwork;
    private final String id;
    private final String kind;
    private final String name;
    private final String url;

    public UnknownContentItem() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ UnknownContentItem copy$default(UnknownContentItem unknownContentItem, String str, String str2, String str3, String str4, Artwork artwork, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = unknownContentItem.id;
        }
        if ((i10 & 2) != 0) {
            str2 = unknownContentItem.kind;
        }
        if ((i10 & 4) != 0) {
            str3 = unknownContentItem.name;
        }
        if ((i10 & 8) != 0) {
            str4 = unknownContentItem.url;
        }
        if ((i10 & 16) != 0) {
            artwork = unknownContentItem.artwork;
        }
        Artwork artwork2 = artwork;
        String str5 = str3;
        return unknownContentItem.copy(str, str2, str5, str4, artwork2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Artwork getArtwork() {
        return this.artwork;
    }

    public final UnknownContentItem copy(String id2, String kind, String name, String url, Artwork artwork) {
        return new UnknownContentItem(id2, kind, name, url, artwork);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnknownContentItem)) {
            return false;
        }
        UnknownContentItem unknownContentItem = (UnknownContentItem) other;
        return C19981l.m26521c(this.id, unknownContentItem.id) && C19981l.m26521c(this.kind, unknownContentItem.kind) && C19981l.m26521c(this.name, unknownContentItem.name) && C19981l.m26521c(this.url, unknownContentItem.url) && C19981l.m26521c(this.artwork, unknownContentItem.artwork);
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public Artwork getArtwork() {
        return this.artwork;
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public String getId() {
        return this.id;
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public String getKind() {
        return this.kind;
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public String getName() {
        return this.name;
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.kind;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.name;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.url;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Artwork artwork = this.artwork;
        return iHashCode4 + (artwork != null ? artwork.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        String str2 = this.kind;
        String str3 = this.name;
        String str4 = this.url;
        Artwork artwork = this.artwork;
        StringBuilder sbM226b = C0087m.m226b("UnknownContentItem(id=", str, ", kind=", str2, ", name=");
        C1505A.m2596c(sbM226b, str3, ", url=", str4, ", artwork=");
        sbM226b.append(artwork);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public /* synthetic */ UnknownContentItem(String str, String str2, String str3, String str4, Artwork artwork, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : artwork);
    }

    public UnknownContentItem(String str, String str2, String str3, String str4, Artwork artwork) {
        super(null);
        this.id = str;
        this.kind = str2;
        this.name = str3;
        this.url = str4;
        this.artwork = artwork;
    }
}
