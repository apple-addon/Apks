package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jy\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0016R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011¨\u0006*"}, d2 = {"Lcom/apple/android/music/playback/model/PlayerRadioStation;", "Ljava/io/Serializable;", "id", "", "title", "url", "imageUrl", "stationProviderName", "isExplicit", "", "isMediaKindVideo", "hasWidevineEncryption", "isLiveRadio", "streamingRadioSubType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getTitle", "getUrl", "getImageUrl", "getStationProviderName", "()Z", "getHasWidevineEncryption", "getStreamingRadioSubType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "", "hashCode", "", "toString", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayerRadioStation implements java.io.Serializable {
    private final boolean hasWidevineEncryption;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final java.lang.String f45706id;
    private final java.lang.String imageUrl;
    private final boolean isExplicit;
    private final boolean isLiveRadio;
    private final boolean isMediaKindVideo;
    private final java.lang.String stationProviderName;
    private final java.lang.String streamingRadioSubType;
    private final java.lang.String title;
    private final java.lang.String url;

    public PlayerRadioStation(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, boolean r6, boolean r7, boolean r8, boolean r9, java.lang.String r10) {
            r0 = this;
            r0.<init>()
            r0.f45706id = r1
            r0.title = r2
            r0.url = r3
            r0.imageUrl = r4
            r0.stationProviderName = r5
            r0.isExplicit = r6
            r0.isMediaKindVideo = r7
            r0.hasWidevineEncryption = r8
            r0.isLiveRadio = r9
            r0.streamingRadioSubType = r10
            return
    }

    public static /* synthetic */ com.apple.android.music.playback.model.PlayerRadioStation copy$default(com.apple.android.music.playback.model.PlayerRadioStation r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, boolean r6, boolean r7, boolean r8, boolean r9, java.lang.String r10, int r11, java.lang.Object r12) {
            r12 = r11 & 1
            if (r12 == 0) goto L6
            java.lang.String r1 = r0.f45706id
        L6:
            r12 = r11 & 2
            if (r12 == 0) goto Lc
            java.lang.String r2 = r0.title
        Lc:
            r12 = r11 & 4
            if (r12 == 0) goto L12
            java.lang.String r3 = r0.url
        L12:
            r12 = r11 & 8
            if (r12 == 0) goto L18
            java.lang.String r4 = r0.imageUrl
        L18:
            r12 = r11 & 16
            if (r12 == 0) goto L1e
            java.lang.String r5 = r0.stationProviderName
        L1e:
            r12 = r11 & 32
            if (r12 == 0) goto L24
            boolean r6 = r0.isExplicit
        L24:
            r12 = r11 & 64
            if (r12 == 0) goto L2a
            boolean r7 = r0.isMediaKindVideo
        L2a:
            r12 = r11 & 128(0x80, float:1.8E-43)
            if (r12 == 0) goto L30
            boolean r8 = r0.hasWidevineEncryption
        L30:
            r12 = r11 & 256(0x100, float:3.59E-43)
            if (r12 == 0) goto L36
            boolean r9 = r0.isLiveRadio
        L36:
            r11 = r11 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L3c
            java.lang.String r10 = r0.streamingRadioSubType
        L3c:
            r11 = r9
            r12 = r10
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            r2 = r0
            com.apple.android.music.playback.model.PlayerRadioStation r0 = r2.copy(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.f45706id
            return r0
    }

    public final java.lang.String component10() {
            r0 = this;
            java.lang.String r0 = r0.streamingRadioSubType
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.imageUrl
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.stationProviderName
            return r0
    }

    public final boolean component6() {
            r0 = this;
            boolean r0 = r0.isExplicit
            return r0
    }

    public final boolean component7() {
            r0 = this;
            boolean r0 = r0.isMediaKindVideo
            return r0
    }

    public final boolean component8() {
            r0 = this;
            boolean r0 = r0.hasWidevineEncryption
            return r0
    }

    public final boolean component9() {
            r0 = this;
            boolean r0 = r0.isLiveRadio
            return r0
    }

    public final com.apple.android.music.playback.model.PlayerRadioStation copy(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, boolean r6, boolean r7, boolean r8, boolean r9, java.lang.String r10) {
            r0 = this;
            com.apple.android.music.playback.model.PlayerRadioStation r0 = new com.apple.android.music.playback.model.PlayerRadioStation
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.playback.model.PlayerRadioStation
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.playback.model.PlayerRadioStation r5 = (com.apple.android.music.playback.model.PlayerRadioStation) r5
            java.lang.String r1 = r4.f45706id
            java.lang.String r3 = r5.f45706id
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.title
            java.lang.String r3 = r5.title
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.url
            java.lang.String r3 = r5.url
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.imageUrl
            java.lang.String r3 = r5.imageUrl
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.String r1 = r4.stationProviderName
            java.lang.String r3 = r5.stationProviderName
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            boolean r1 = r4.isExplicit
            boolean r3 = r5.isExplicit
            if (r1 == r3) goto L4a
            return r2
        L4a:
            boolean r1 = r4.isMediaKindVideo
            boolean r3 = r5.isMediaKindVideo
            if (r1 == r3) goto L51
            return r2
        L51:
            boolean r1 = r4.hasWidevineEncryption
            boolean r3 = r5.hasWidevineEncryption
            if (r1 == r3) goto L58
            return r2
        L58:
            boolean r1 = r4.isLiveRadio
            boolean r3 = r5.isLiveRadio
            if (r1 == r3) goto L5f
            return r2
        L5f:
            java.lang.String r4 = r4.streamingRadioSubType
            java.lang.String r5 = r5.streamingRadioSubType
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L6a
            return r2
        L6a:
            return r0
    }

    public final boolean getHasWidevineEncryption() {
            r0 = this;
            boolean r0 = r0.hasWidevineEncryption
            return r0
    }

    public final java.lang.String getId() {
            r0 = this;
            java.lang.String r0 = r0.f45706id
            return r0
    }

    public final java.lang.String getImageUrl() {
            r0 = this;
            java.lang.String r0 = r0.imageUrl
            return r0
    }

    public final java.lang.String getStationProviderName() {
            r0 = this;
            java.lang.String r0 = r0.stationProviderName
            return r0
    }

    public final java.lang.String getStreamingRadioSubType() {
            r0 = this;
            java.lang.String r0 = r0.streamingRadioSubType
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public final java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f45706id
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            r2 = 31
            int r0 = r0 * r2
            java.lang.String r3 = r4.title
            if (r3 != 0) goto L14
            r3 = r1
            goto L18
        L14:
            int r3 = r3.hashCode()
        L18:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r3 = r4.url
            if (r3 != 0) goto L20
            r3 = r1
            goto L24
        L20:
            int r3 = r3.hashCode()
        L24:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r3 = r4.imageUrl
            if (r3 != 0) goto L2c
            r3 = r1
            goto L30
        L2c:
            int r3 = r3.hashCode()
        L30:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r3 = r4.stationProviderName
            if (r3 != 0) goto L38
            r3 = r1
            goto L3c
        L38:
            int r3 = r3.hashCode()
        L3c:
            int r0 = r0 + r3
            int r0 = r0 * r2
            boolean r3 = r4.isExplicit
            int r0 = F9.j.b(r0, r2, r3)
            boolean r3 = r4.isMediaKindVideo
            int r0 = F9.j.b(r0, r2, r3)
            boolean r3 = r4.hasWidevineEncryption
            int r0 = F9.j.b(r0, r2, r3)
            boolean r3 = r4.isLiveRadio
            int r0 = F9.j.b(r0, r2, r3)
            java.lang.String r4 = r4.streamingRadioSubType
            if (r4 != 0) goto L5b
            goto L5f
        L5b:
            int r1 = r4.hashCode()
        L5f:
            int r0 = r0 + r1
            return r0
    }

    public final boolean isExplicit() {
            r0 = this;
            boolean r0 = r0.isExplicit
            return r0
    }

    public final boolean isLiveRadio() {
            r0 = this;
            boolean r0 = r0.isLiveRadio
            return r0
    }

    public final boolean isMediaKindVideo() {
            r0 = this;
            boolean r0 = r0.isMediaKindVideo
            return r0
    }

    public java.lang.String toString() {
            r12 = this;
            java.lang.String r0 = r12.f45706id
            java.lang.String r1 = r12.title
            java.lang.String r2 = r12.url
            java.lang.String r3 = r12.imageUrl
            java.lang.String r4 = r12.stationProviderName
            boolean r5 = r12.isExplicit
            boolean r6 = r12.isMediaKindVideo
            boolean r7 = r12.hasWidevineEncryption
            boolean r8 = r12.isLiveRadio
            java.lang.String r12 = r12.streamingRadioSubType
            java.lang.String r9 = "PlayerRadioStation(id="
            java.lang.String r10 = ", title="
            java.lang.String r11 = ", url="
            java.lang.StringBuilder r0 = A6.m.b(r9, r0, r10, r1, r11)
            java.lang.String r1 = ", imageUrl="
            java.lang.String r9 = ", stationProviderName="
            G4.A.c(r0, r2, r1, r3, r9)
            r0.append(r4)
            java.lang.String r1 = ", isExplicit="
            r0.append(r1)
            r0.append(r5)
            java.lang.String r1 = ", isMediaKindVideo="
            r0.append(r1)
            r0.append(r6)
            java.lang.String r1 = ", hasWidevineEncryption="
            r0.append(r1)
            r0.append(r7)
            java.lang.String r1 = ", isLiveRadio="
            r0.append(r1)
            r0.append(r8)
            java.lang.String r1 = ", streamingRadioSubType="
            r0.append(r1)
            r0.append(r12)
            java.lang.String r12 = ")"
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            return r12
    }
}
