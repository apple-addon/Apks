package com.apple.android.music.playback.player.fastplayback;

import com.apple.android.music.playback.util.PlayerConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p118F9.C1365k;
import p195J3.C2448C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0013\u001a\u00020\u0014J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, m26487d2 = {"Lcom/apple/android/music/playback/player/fastplayback/FastPlaybackData;", "", "assetUrl", "", "miniSinf", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getAssetUrl", "()Ljava/lang/String;", "setAssetUrl", "(Ljava/lang/String;)V", "getMiniSinf", "setMiniSinf", "getSize", "()J", "setSize", "(J)V", "isValid", "", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class FastPlaybackData {
    private String assetUrl;
    private String miniSinf;
    private long size;

    public FastPlaybackData() {
        this(null, null, 0L, 7, null);
    }

    public static /* synthetic */ FastPlaybackData copy$default(FastPlaybackData fastPlaybackData, String str, String str2, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = fastPlaybackData.assetUrl;
        }
        if ((i10 & 2) != 0) {
            str2 = fastPlaybackData.miniSinf;
        }
        if ((i10 & 4) != 0) {
            j10 = fastPlaybackData.size;
        }
        return fastPlaybackData.copy(str, str2, j10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAssetUrl() {
        return this.assetUrl;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMiniSinf() {
        return this.miniSinf;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    public final FastPlaybackData copy(String assetUrl, String miniSinf, long size) {
        C19981l.m26525g(assetUrl, "assetUrl");
        C19981l.m26525g(miniSinf, "miniSinf");
        return new FastPlaybackData(assetUrl, miniSinf, size);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FastPlaybackData)) {
            return false;
        }
        FastPlaybackData fastPlaybackData = (FastPlaybackData) other;
        return C19981l.m26521c(this.assetUrl, fastPlaybackData.assetUrl) && C19981l.m26521c(this.miniSinf, fastPlaybackData.miniSinf) && this.size == fastPlaybackData.size;
    }

    public final String getAssetUrl() {
        return this.assetUrl;
    }

    public final String getMiniSinf() {
        return this.miniSinf;
    }

    public final long getSize() {
        return this.size;
    }

    public int hashCode() {
        return Long.hashCode(this.size) + C2448C.m3853a(this.assetUrl.hashCode() * 31, 31, this.miniSinf);
    }

    public final boolean isValid() {
        return this.assetUrl.length() > 0 && this.miniSinf.length() > 0;
    }

    public final void setAssetUrl(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.assetUrl = str;
    }

    public final void setMiniSinf(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.miniSinf = str;
    }

    public final void setSize(long j10) {
        this.size = j10;
    }

    public String toString() {
        return C1365k.m2298b(this.size, ")", C0087m.m226b("FastPlaybackData(assetUrl=", this.assetUrl, ", miniSinf=", this.miniSinf, ", size="));
    }

    public FastPlaybackData(String assetUrl, String miniSinf, long j10) {
        C19981l.m26525g(assetUrl, "assetUrl");
        C19981l.m26525g(miniSinf, "miniSinf");
        this.assetUrl = assetUrl;
        this.miniSinf = miniSinf;
        this.size = j10;
    }

    public /* synthetic */ FastPlaybackData(String str, String str2, long j10, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? new String() : str, (i10 & 2) != 0 ? new String() : str2, (i10 & 4) != 0 ? -1L : j10);
    }
}
