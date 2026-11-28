package com.apple.android.music.playback.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p118F9.C1364j;
import p134G4.C1505A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jy\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0016R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011¨\u0006*"}, m26487d2 = {"Lcom/apple/android/music/playback/model/PlayerRadioStation;", "Ljava/io/Serializable;", "id", "", "title", "url", "imageUrl", "stationProviderName", "isExplicit", "", "isMediaKindVideo", "hasWidevineEncryption", "isLiveRadio", "streamingRadioSubType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitle", "getUrl", "getImageUrl", "getStationProviderName", "()Z", "getHasWidevineEncryption", "getStreamingRadioSubType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "", "hashCode", "", "toString", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class PlayerRadioStation implements Serializable {
    private final boolean hasWidevineEncryption;
    private final String id;
    private final String imageUrl;
    private final boolean isExplicit;
    private final boolean isLiveRadio;
    private final boolean isMediaKindVideo;
    private final String stationProviderName;
    private final String streamingRadioSubType;
    private final String title;
    private final String url;

    public PlayerRadioStation(String str, String str2, String str3, String str4, String str5, boolean z10, boolean z11, boolean z12, boolean z13, String str6) {
        this.id = str;
        this.title = str2;
        this.url = str3;
        this.imageUrl = str4;
        this.stationProviderName = str5;
        this.isExplicit = z10;
        this.isMediaKindVideo = z11;
        this.hasWidevineEncryption = z12;
        this.isLiveRadio = z13;
        this.streamingRadioSubType = str6;
    }

    public static /* synthetic */ PlayerRadioStation copy$default(PlayerRadioStation playerRadioStation, String str, String str2, String str3, String str4, String str5, boolean z10, boolean z11, boolean z12, boolean z13, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = playerRadioStation.id;
        }
        if ((i10 & 2) != 0) {
            str2 = playerRadioStation.title;
        }
        if ((i10 & 4) != 0) {
            str3 = playerRadioStation.url;
        }
        if ((i10 & 8) != 0) {
            str4 = playerRadioStation.imageUrl;
        }
        if ((i10 & 16) != 0) {
            str5 = playerRadioStation.stationProviderName;
        }
        if ((i10 & 32) != 0) {
            z10 = playerRadioStation.isExplicit;
        }
        if ((i10 & 64) != 0) {
            z11 = playerRadioStation.isMediaKindVideo;
        }
        if ((i10 & 128) != 0) {
            z12 = playerRadioStation.hasWidevineEncryption;
        }
        if ((i10 & 256) != 0) {
            z13 = playerRadioStation.isLiveRadio;
        }
        if ((i10 & 512) != 0) {
            str6 = playerRadioStation.streamingRadioSubType;
        }
        boolean z14 = z13;
        String str7 = str6;
        boolean z15 = z11;
        boolean z16 = z12;
        String str8 = str5;
        boolean z17 = z10;
        return playerRadioStation.copy(str, str2, str3, str4, str8, z17, z15, z16, z14, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getStreamingRadioSubType() {
        return this.streamingRadioSubType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getStationProviderName() {
        return this.stationProviderName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsExplicit() {
        return this.isExplicit;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsMediaKindVideo() {
        return this.isMediaKindVideo;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getHasWidevineEncryption() {
        return this.hasWidevineEncryption;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsLiveRadio() {
        return this.isLiveRadio;
    }

    public final PlayerRadioStation copy(String id2, String title, String url, String imageUrl, String stationProviderName, boolean isExplicit, boolean isMediaKindVideo, boolean hasWidevineEncryption, boolean isLiveRadio, String streamingRadioSubType) {
        return new PlayerRadioStation(id2, title, url, imageUrl, stationProviderName, isExplicit, isMediaKindVideo, hasWidevineEncryption, isLiveRadio, streamingRadioSubType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayerRadioStation)) {
            return false;
        }
        PlayerRadioStation playerRadioStation = (PlayerRadioStation) other;
        return C19981l.m26521c(this.id, playerRadioStation.id) && C19981l.m26521c(this.title, playerRadioStation.title) && C19981l.m26521c(this.url, playerRadioStation.url) && C19981l.m26521c(this.imageUrl, playerRadioStation.imageUrl) && C19981l.m26521c(this.stationProviderName, playerRadioStation.stationProviderName) && this.isExplicit == playerRadioStation.isExplicit && this.isMediaKindVideo == playerRadioStation.isMediaKindVideo && this.hasWidevineEncryption == playerRadioStation.hasWidevineEncryption && this.isLiveRadio == playerRadioStation.isLiveRadio && C19981l.m26521c(this.streamingRadioSubType, playerRadioStation.streamingRadioSubType);
    }

    public final boolean getHasWidevineEncryption() {
        return this.hasWidevineEncryption;
    }

    public final String getId() {
        return this.id;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getStationProviderName() {
        return this.stationProviderName;
    }

    public final String getStreamingRadioSubType() {
        return this.streamingRadioSubType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.url;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.imageUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.stationProviderName;
        int iM2296b = C1364j.m2296b(C1364j.m2296b(C1364j.m2296b(C1364j.m2296b((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.isExplicit), 31, this.isMediaKindVideo), 31, this.hasWidevineEncryption), 31, this.isLiveRadio);
        String str6 = this.streamingRadioSubType;
        return iM2296b + (str6 != null ? str6.hashCode() : 0);
    }

    public final boolean isExplicit() {
        return this.isExplicit;
    }

    public final boolean isLiveRadio() {
        return this.isLiveRadio;
    }

    public final boolean isMediaKindVideo() {
        return this.isMediaKindVideo;
    }

    public String toString() {
        String str = this.id;
        String str2 = this.title;
        String str3 = this.url;
        String str4 = this.imageUrl;
        String str5 = this.stationProviderName;
        boolean z10 = this.isExplicit;
        boolean z11 = this.isMediaKindVideo;
        boolean z12 = this.hasWidevineEncryption;
        boolean z13 = this.isLiveRadio;
        String str6 = this.streamingRadioSubType;
        StringBuilder sbM226b = C0087m.m226b("PlayerRadioStation(id=", str, ", title=", str2, ", url=");
        C1505A.m2596c(sbM226b, str3, ", imageUrl=", str4, ", stationProviderName=");
        sbM226b.append(str5);
        sbM226b.append(", isExplicit=");
        sbM226b.append(z10);
        sbM226b.append(", isMediaKindVideo=");
        sbM226b.append(z11);
        sbM226b.append(", hasWidevineEncryption=");
        sbM226b.append(z12);
        sbM226b.append(", isLiveRadio=");
        sbM226b.append(z13);
        sbM226b.append(", streamingRadioSubType=");
        sbM226b.append(str6);
        sbM226b.append(")");
        return sbM226b.toString();
    }
}
