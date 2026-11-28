package com.apple.android.music.storeapi.model.content;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p134G4.C1505A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0016Jb\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\n\u0010\u0016¨\u0006'"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/content/RadioStationItem;", "Lcom/apple/android/music/storeapi/model/content/ContentItem;", "id", "", "kind", "name", "url", "artwork", "Lcom/apple/android/music/storeapi/model/content/Artwork;", "stationType", "isLive", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/content/Artwork;Ljava/lang/String;Ljava/lang/Boolean;)V", "getId", "()Ljava/lang/String;", "getKind", "getName", "getUrl", "getArtwork", "()Lcom/apple/android/music/storeapi/model/content/Artwork;", "getStationType", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/storeapi/model/content/Artwork;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/apple/android/music/storeapi/model/content/RadioStationItem;", "equals", "other", "", "hashCode", "", "toString", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class RadioStationItem extends ContentItem {
    private final Artwork artwork;
    private final String id;
    private final Boolean isLive;
    private final String kind;
    private final String name;
    private final String stationType;
    private final String url;

    public RadioStationItem() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ RadioStationItem copy$default(RadioStationItem radioStationItem, String str, String str2, String str3, String str4, Artwork artwork, String str5, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = radioStationItem.id;
        }
        if ((i10 & 2) != 0) {
            str2 = radioStationItem.kind;
        }
        if ((i10 & 4) != 0) {
            str3 = radioStationItem.name;
        }
        if ((i10 & 8) != 0) {
            str4 = radioStationItem.url;
        }
        if ((i10 & 16) != 0) {
            artwork = radioStationItem.artwork;
        }
        if ((i10 & 32) != 0) {
            str5 = radioStationItem.stationType;
        }
        if ((i10 & 64) != 0) {
            bool = radioStationItem.isLive;
        }
        String str6 = str5;
        Boolean bool2 = bool;
        Artwork artwork2 = artwork;
        String str7 = str3;
        return radioStationItem.copy(str, str2, str7, str4, artwork2, str6, bool2);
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

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStationType() {
        return this.stationType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsLive() {
        return this.isLive;
    }

    public final RadioStationItem copy(String id2, String kind, String name, String url, Artwork artwork, String stationType, Boolean isLive) {
        return new RadioStationItem(id2, kind, name, url, artwork, stationType, isLive);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RadioStationItem)) {
            return false;
        }
        RadioStationItem radioStationItem = (RadioStationItem) other;
        return C19981l.m26521c(this.id, radioStationItem.id) && C19981l.m26521c(this.kind, radioStationItem.kind) && C19981l.m26521c(this.name, radioStationItem.name) && C19981l.m26521c(this.url, radioStationItem.url) && C19981l.m26521c(this.artwork, radioStationItem.artwork) && C19981l.m26521c(this.stationType, radioStationItem.stationType) && C19981l.m26521c(this.isLive, radioStationItem.isLive);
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

    public final String getStationType() {
        return this.stationType;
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
        String str5 = this.stationType;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.isLive;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isLive() {
        return this.isLive;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.kind;
        String str3 = this.name;
        String str4 = this.url;
        Artwork artwork = this.artwork;
        String str5 = this.stationType;
        Boolean bool = this.isLive;
        StringBuilder sbM226b = C0087m.m226b("RadioStationItem(id=", str, ", kind=", str2, ", name=");
        C1505A.m2596c(sbM226b, str3, ", url=", str4, ", artwork=");
        sbM226b.append(artwork);
        sbM226b.append(", stationType=");
        sbM226b.append(str5);
        sbM226b.append(", isLive=");
        sbM226b.append(bool);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public /* synthetic */ RadioStationItem(String str, String str2, String str3, String str4, Artwork artwork, String str5, Boolean bool, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? "radioStation" : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? null : artwork, (i10 & 32) != 0 ? null : str5, (i10 & 64) != 0 ? null : bool);
    }

    public RadioStationItem(String str, String str2, String str3, String str4, Artwork artwork, String str5, Boolean bool) {
        super(null);
        this.id = str;
        this.kind = str2;
        this.name = str3;
        this.url = str4;
        this.artwork = artwork;
        this.stationType = str5;
        this.isLive = bool;
    }
}
