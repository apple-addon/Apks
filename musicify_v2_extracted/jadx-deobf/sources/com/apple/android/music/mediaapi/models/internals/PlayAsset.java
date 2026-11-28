package com.apple.android.music.mediaapi.models.internals;

import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;", "", "keyServerUrl", "", "url", "fairPlayKeyCertificateUrl", "bitRate", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getKeyServerUrl", "()Ljava/lang/String;", "getUrl", "getFairPlayKeyCertificateUrl", "getBitRate", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/apple/android/music/mediaapi/models/internals/PlayAsset;", "equals", "", "other", "hashCode", "toString", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class PlayAsset {
    private final Integer bitRate;
    private final String fairPlayKeyCertificateUrl;
    private final String keyServerUrl;
    private final String url;

    public PlayAsset() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ PlayAsset copy$default(PlayAsset playAsset, String str, String str2, String str3, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = playAsset.keyServerUrl;
        }
        if ((i10 & 2) != 0) {
            str2 = playAsset.url;
        }
        if ((i10 & 4) != 0) {
            str3 = playAsset.fairPlayKeyCertificateUrl;
        }
        if ((i10 & 8) != 0) {
            num = playAsset.bitRate;
        }
        return playAsset.copy(str, str2, str3, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKeyServerUrl() {
        return this.keyServerUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFairPlayKeyCertificateUrl() {
        return this.fairPlayKeyCertificateUrl;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getBitRate() {
        return this.bitRate;
    }

    public final PlayAsset copy(String keyServerUrl, String url, String fairPlayKeyCertificateUrl, Integer bitRate) {
        return new PlayAsset(keyServerUrl, url, fairPlayKeyCertificateUrl, bitRate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayAsset)) {
            return false;
        }
        PlayAsset playAsset = (PlayAsset) other;
        return C19981l.m26521c(this.keyServerUrl, playAsset.keyServerUrl) && C19981l.m26521c(this.url, playAsset.url) && C19981l.m26521c(this.fairPlayKeyCertificateUrl, playAsset.fairPlayKeyCertificateUrl) && C19981l.m26521c(this.bitRate, playAsset.bitRate);
    }

    public final Integer getBitRate() {
        return this.bitRate;
    }

    public final String getFairPlayKeyCertificateUrl() {
        return this.fairPlayKeyCertificateUrl;
    }

    public final String getKeyServerUrl() {
        return this.keyServerUrl;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.keyServerUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.url;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.fairPlayKeyCertificateUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.bitRate;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        String str = this.keyServerUrl;
        String str2 = this.url;
        String str3 = this.fairPlayKeyCertificateUrl;
        Integer num = this.bitRate;
        StringBuilder sbM226b = C0087m.m226b("PlayAsset(keyServerUrl=", str, ", url=", str2, ", fairPlayKeyCertificateUrl=");
        sbM226b.append(str3);
        sbM226b.append(", bitRate=");
        sbM226b.append(num);
        sbM226b.append(")");
        return sbM226b.toString();
    }

    public PlayAsset(String str, String str2, String str3, Integer num) {
        this.keyServerUrl = str;
        this.url = str2;
        this.fairPlayKeyCertificateUrl = str3;
        this.bitRate = num;
    }

    public /* synthetic */ PlayAsset(String str, String str2, String str3, Integer num, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : num);
    }
}
