package com.apple.android.music.storeapi.model.content;

import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.mediaservices.amskit.AMSException;
import com.google.android.exoplayer2.C16311C;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p134G4.C1505A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010\"J\u0010\u00101\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0002\u0010$J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u009e\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u00020\u00112\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u00020\u000fHÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\n\n\u0002\u0010%\u001a\u0004\b\u0010\u0010$R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0016¨\u0006:"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/content/PlaylistItem;", "Lcom/apple/android/music/storeapi/model/content/ContentItem;", "id", "", "kind", "name", "url", "artwork", "Lcom/apple/android/music/storeapi/model/content/Artwork;", "curatorName", "playlistType", AMSException.ErrorDescription, "Lcom/apple/android/music/storeapi/model/content/Description;", "lastModifiedDate", "trackCount", "", "isChart", "", "libraryPlaylistId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/content/Artwork;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/content/Description;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getKind", "getName", "getUrl", "getArtwork", "()Lcom/apple/android/music/storeapi/model/content/Artwork;", "getCuratorName", "getPlaylistType", "getDescription", "()Lcom/apple/android/music/storeapi/model/content/Description;", "getLastModifiedDate", "getTrackCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLibraryPlaylistId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/content/Artwork;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/content/Description;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/content/PlaylistItem;", "equals", "other", "", "hashCode", "toString", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class PlaylistItem extends ContentItem {
    private final Artwork artwork;
    private final String curatorName;
    private final Description description;
    private final String id;
    private final Boolean isChart;
    private final String kind;
    private final String lastModifiedDate;
    private final String libraryPlaylistId;
    private final String name;
    private final String playlistType;
    private final Integer trackCount;
    private final String url;

    public PlaylistItem() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public static /* synthetic */ PlaylistItem copy$default(PlaylistItem playlistItem, String str, String str2, String str3, String str4, Artwork artwork, String str5, String str6, Description description, String str7, Integer num, Boolean bool, String str8, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = playlistItem.id;
        }
        if ((i10 & 2) != 0) {
            str2 = playlistItem.kind;
        }
        if ((i10 & 4) != 0) {
            str3 = playlistItem.name;
        }
        if ((i10 & 8) != 0) {
            str4 = playlistItem.url;
        }
        if ((i10 & 16) != 0) {
            artwork = playlistItem.artwork;
        }
        if ((i10 & 32) != 0) {
            str5 = playlistItem.curatorName;
        }
        if ((i10 & 64) != 0) {
            str6 = playlistItem.playlistType;
        }
        if ((i10 & 128) != 0) {
            description = playlistItem.description;
        }
        if ((i10 & 256) != 0) {
            str7 = playlistItem.lastModifiedDate;
        }
        if ((i10 & 512) != 0) {
            num = playlistItem.trackCount;
        }
        if ((i10 & 1024) != 0) {
            bool = playlistItem.isChart;
        }
        if ((i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            str8 = playlistItem.libraryPlaylistId;
        }
        Boolean bool2 = bool;
        String str9 = str8;
        String str10 = str7;
        Integer num2 = num;
        String str11 = str6;
        Description description2 = description;
        Artwork artwork2 = artwork;
        String str12 = str5;
        return playlistItem.copy(str, str2, str3, str4, artwork2, str12, str11, description2, str10, num2, bool2, str9);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getTrackCount() {
        return this.trackCount;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getIsChart() {
        return this.isChart;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLibraryPlaylistId() {
        return this.libraryPlaylistId;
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
    public final String getCuratorName() {
        return this.curatorName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPlaylistType() {
        return this.playlistType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Description getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public final PlaylistItem copy(String id2, String kind, String name, String url, Artwork artwork, String curatorName, String playlistType, Description description, String lastModifiedDate, Integer trackCount, Boolean isChart, String libraryPlaylistId) {
        return new PlaylistItem(id2, kind, name, url, artwork, curatorName, playlistType, description, lastModifiedDate, trackCount, isChart, libraryPlaylistId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaylistItem)) {
            return false;
        }
        PlaylistItem playlistItem = (PlaylistItem) other;
        return C19981l.m26521c(this.id, playlistItem.id) && C19981l.m26521c(this.kind, playlistItem.kind) && C19981l.m26521c(this.name, playlistItem.name) && C19981l.m26521c(this.url, playlistItem.url) && C19981l.m26521c(this.artwork, playlistItem.artwork) && C19981l.m26521c(this.curatorName, playlistItem.curatorName) && C19981l.m26521c(this.playlistType, playlistItem.playlistType) && C19981l.m26521c(this.description, playlistItem.description) && C19981l.m26521c(this.lastModifiedDate, playlistItem.lastModifiedDate) && C19981l.m26521c(this.trackCount, playlistItem.trackCount) && C19981l.m26521c(this.isChart, playlistItem.isChart) && C19981l.m26521c(this.libraryPlaylistId, playlistItem.libraryPlaylistId);
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public Artwork getArtwork() {
        return this.artwork;
    }

    public final String getCuratorName() {
        return this.curatorName;
    }

    public final Description getDescription() {
        return this.description;
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public String getId() {
        return this.id;
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public String getKind() {
        return this.kind;
    }

    public final String getLastModifiedDate() {
        return this.lastModifiedDate;
    }

    public final String getLibraryPlaylistId() {
        return this.libraryPlaylistId;
    }

    @Override // com.apple.android.music.storeapi.model.content.ContentItem
    public String getName() {
        return this.name;
    }

    public final String getPlaylistType() {
        return this.playlistType;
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
        String str5 = this.curatorName;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.playlistType;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Description description = this.description;
        int iHashCode8 = (iHashCode7 + (description == null ? 0 : description.hashCode())) * 31;
        String str7 = this.lastModifiedDate;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num = this.trackCount;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.isChart;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str8 = this.libraryPlaylistId;
        return iHashCode11 + (str8 != null ? str8.hashCode() : 0);
    }

    public final Boolean isChart() {
        return this.isChart;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.kind;
        String str3 = this.name;
        String str4 = this.url;
        Artwork artwork = this.artwork;
        String str5 = this.curatorName;
        String str6 = this.playlistType;
        Description description = this.description;
        String str7 = this.lastModifiedDate;
        Integer num = this.trackCount;
        Boolean bool = this.isChart;
        String str8 = this.libraryPlaylistId;
        StringBuilder sbM226b = C0087m.m226b("PlaylistItem(id=", str, ", kind=", str2, ", name=");
        C1505A.m2596c(sbM226b, str3, ", url=", str4, ", artwork=");
        sbM226b.append(artwork);
        sbM226b.append(", curatorName=");
        sbM226b.append(str5);
        sbM226b.append(", playlistType=");
        sbM226b.append(str6);
        sbM226b.append(", description=");
        sbM226b.append(description);
        sbM226b.append(", lastModifiedDate=");
        sbM226b.append(str7);
        sbM226b.append(", trackCount=");
        sbM226b.append(num);
        sbM226b.append(", isChart=");
        sbM226b.append(bool);
        sbM226b.append(", libraryPlaylistId=");
        sbM226b.append(str8);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public /* synthetic */ PlaylistItem(String str, String str2, String str3, String str4, Artwork artwork, String str5, String str6, Description description, String str7, Integer num, Boolean bool, String str8, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? Relationship.PLAYLIST_RELATIONSHIP_KEY : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : artwork, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : str6, (i10 & 128) != 0 ? null : description, (i10 & 256) != 0 ? null : str7, (i10 & 512) != 0 ? null : num, (i10 & 1024) != 0 ? null : bool, (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? null : str8);
    }

    public PlaylistItem(String str, String str2, String str3, String str4, Artwork artwork, String str5, String str6, Description description, String str7, Integer num, Boolean bool, String str8) {
        super(null);
        this.id = str;
        this.kind = str2;
        this.name = str3;
        this.url = str4;
        this.artwork = artwork;
        this.curatorName = str5;
        this.playlistType = str6;
        this.description = description;
        this.lastModifiedDate = str7;
        this.trackCount = num;
        this.isChart = bool;
        this.libraryPlaylistId = str8;
    }
}
