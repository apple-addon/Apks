package com.apple.android.music.storeapi.model.content;

import com.apple.android.music.mediaapi.models.internals.Relationship;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p134G4.C1505A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010*\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010+\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010 J\u0010\u0010,\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010 J\u0092\u0001\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u00020\u000f2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0003J\t\u00102\u001a\u00020\rHÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014R\u0015\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u000e\u0010 R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u0010\u0010 ¨\u00064"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/content/AlbumItem;", "Lcom/apple/android/music/storeapi/model/content/ContentItem;", "id", "", "kind", "name", "url", "artwork", "Lcom/apple/android/music/storeapi/model/content/Artwork;", "artistName", "artistUrl", "releaseDate", "trackCount", "", "isCompilation", "", "isSingle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/content/Artwork;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getId", "()Ljava/lang/String;", "getKind", "getName", "getUrl", "getArtwork", "()Lcom/apple/android/music/storeapi/model/content/Artwork;", "getArtistName", "getArtistUrl", "getReleaseDate", "getTrackCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/content/Artwork;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/apple/android/music/storeapi/model/content/AlbumItem;", "equals", "other", "", "hashCode", "toString", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class AlbumItem extends ContentItem {
    private final String artistName;
    private final String artistUrl;
    private final Artwork artwork;
    private final String id;
    private final Boolean isCompilation;
    private final Boolean isSingle;
    private final String kind;
    private final String name;
    private final String releaseDate;
    private final Integer trackCount;
    private final String url;

    public AlbumItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public static /* synthetic */ AlbumItem copy$default(AlbumItem albumItem, String str, String str2, String str3, String str4, Artwork artwork, String str5, String str6, String str7, Integer num, Boolean bool, Boolean bool2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = albumItem.id;
        }
        if ((i10 & 2) != 0) {
            str2 = albumItem.kind;
        }
        if ((i10 & 4) != 0) {
            str3 = albumItem.name;
        }
        if ((i10 & 8) != 0) {
            str4 = albumItem.url;
        }
        if ((i10 & 16) != 0) {
            artwork = albumItem.artwork;
        }
        if ((i10 & 32) != 0) {
            str5 = albumItem.artistName;
        }
        if ((i10 & 64) != 0) {
            str6 = albumItem.artistUrl;
        }
        if ((i10 & 128) != 0) {
            str7 = albumItem.releaseDate;
        }
        if ((i10 & 256) != 0) {
            num = albumItem.trackCount;
        }
        if ((i10 & 512) != 0) {
            bool = albumItem.isCompilation;
        }
        if ((i10 & 1024) != 0) {
            bool2 = albumItem.isSingle;
        }
        Boolean bool3 = bool;
        Boolean bool4 = bool2;
        String str8 = str7;
        Integer num2 = num;
        String str9 = str5;
        String str10 = str6;
        Artwork artwork2 = artwork;
        String str11 = str3;
        return albumItem.copy(str, str2, str11, str4, artwork2, str9, str10, str8, num2, bool3, bool4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getIsCompilation() {
        return this.isCompilation;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getIsSingle() {
        return this.isSingle;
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

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getArtistName() {
        return this.artistName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getArtistUrl() {
        return this.artistUrl;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getReleaseDate() {
        return this.releaseDate;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Integer getTrackCount() {
        return this.trackCount;
    }

    public final AlbumItem copy(String id2, String kind, String name, String url, Artwork artwork, String artistName, String artistUrl, String releaseDate, Integer trackCount, Boolean isCompilation, Boolean isSingle) {
        return new AlbumItem(id2, kind, name, url, artwork, artistName, artistUrl, releaseDate, trackCount, isCompilation, isSingle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlbumItem)) {
            return false;
        }
        AlbumItem albumItem = (AlbumItem) other;
        return C19981l.m26521c(this.id, albumItem.id) && C19981l.m26521c(this.kind, albumItem.kind) && C19981l.m26521c(this.name, albumItem.name) && C19981l.m26521c(this.url, albumItem.url) && C19981l.m26521c(this.artwork, albumItem.artwork) && C19981l.m26521c(this.artistName, albumItem.artistName) && C19981l.m26521c(this.artistUrl, albumItem.artistUrl) && C19981l.m26521c(this.releaseDate, albumItem.releaseDate) && C19981l.m26521c(this.trackCount, albumItem.trackCount) && C19981l.m26521c(this.isCompilation, albumItem.isCompilation) && C19981l.m26521c(this.isSingle, albumItem.isSingle);
    }

    public final String getArtistName() {
        return this.artistName;
    }

    public final String getArtistUrl() {
        return this.artistUrl;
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

    public final String getReleaseDate() {
        return this.releaseDate;
    }

    public final Integer getTrackCount() {
        return this.trackCount;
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
        int iHashCode5 = (iHashCode4 + (artwork == null ? 0 : artwork.hashCode())) * 31;
        String str5 = this.artistName;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.artistUrl;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.releaseDate;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num = this.trackCount;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.isCompilation;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isSingle;
        return iHashCode10 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final Boolean isCompilation() {
        return this.isCompilation;
    }

    public final Boolean isSingle() {
        return this.isSingle;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.kind;
        String str3 = this.name;
        String str4 = this.url;
        Artwork artwork = this.artwork;
        String str5 = this.artistName;
        String str6 = this.artistUrl;
        String str7 = this.releaseDate;
        Integer num = this.trackCount;
        Boolean bool = this.isCompilation;
        Boolean bool2 = this.isSingle;
        StringBuilder sbM226b = C0087m.m226b("AlbumItem(id=", str, ", kind=", str2, ", name=");
        C1505A.m2596c(sbM226b, str3, ", url=", str4, ", artwork=");
        sbM226b.append(artwork);
        sbM226b.append(", artistName=");
        sbM226b.append(str5);
        sbM226b.append(", artistUrl=");
        C1505A.m2596c(sbM226b, str6, ", releaseDate=", str7, ", trackCount=");
        sbM226b.append(num);
        sbM226b.append(", isCompilation=");
        sbM226b.append(bool);
        sbM226b.append(", isSingle=");
        sbM226b.append(bool2);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public /* synthetic */ AlbumItem(String str, String str2, String str3, String str4, Artwork artwork, String str5, String str6, String str7, Integer num, Boolean bool, Boolean bool2, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? Relationship.ALBUM_RELATIONSHIP_KEY : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : artwork, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : str7, (i10 & 256) != 0 ? null : num, (i10 & 512) != 0 ? null : bool, (i10 & 1024) != 0 ? null : bool2);
    }

    public AlbumItem(String str, String str2, String str3, String str4, Artwork artwork, String str5, String str6, String str7, Integer num, Boolean bool, Boolean bool2) {
        super(null);
        this.id = str;
        this.kind = str2;
        this.name = str3;
        this.url = str4;
        this.artwork = artwork;
        this.artistName = str5;
        this.artistUrl = str6;
        this.releaseDate = str7;
        this.trackCount = num;
        this.isCompilation = bool;
        this.isSingle = bool2;
    }
}
