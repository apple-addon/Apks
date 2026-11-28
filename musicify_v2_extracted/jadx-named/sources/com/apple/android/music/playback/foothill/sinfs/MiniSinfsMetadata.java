package com.apple.android.music.playback.foothill.sinfs;

import com.apple.android.music.playback.util.PlayerConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p000A.C0004e;
import p170I.C2084W;
import p195J3.C2446B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/android/music/playback/foothill/sinfs/MiniSinfsMetadata;", "", "version", "", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "fetchUrl", "", "<init>", "(IILjava/lang/String;)V", "getVersion", "()I", "getSize", "getFetchUrl", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class MiniSinfsMetadata {
    private final String fetchUrl;
    private final int size;
    private final int version;

    public MiniSinfsMetadata() {
        this(0, 0, null, 7, null);
    }

    public static /* synthetic */ MiniSinfsMetadata copy$default(MiniSinfsMetadata miniSinfsMetadata, int i10, int i11, String str, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = miniSinfsMetadata.version;
        }
        if ((i12 & 2) != 0) {
            i11 = miniSinfsMetadata.size;
        }
        if ((i12 & 4) != 0) {
            str = miniSinfsMetadata.fetchUrl;
        }
        return miniSinfsMetadata.copy(i10, i11, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFetchUrl() {
        return this.fetchUrl;
    }

    public final MiniSinfsMetadata copy(int version, int size, String fetchUrl) {
        C19981l.m26525g(fetchUrl, "fetchUrl");
        return new MiniSinfsMetadata(version, size, fetchUrl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MiniSinfsMetadata)) {
            return false;
        }
        MiniSinfsMetadata miniSinfsMetadata = (MiniSinfsMetadata) other;
        return this.version == miniSinfsMetadata.version && this.size == miniSinfsMetadata.size && C19981l.m26521c(this.fetchUrl, miniSinfsMetadata.fetchUrl);
    }

    public final String getFetchUrl() {
        return this.fetchUrl;
    }

    public final int getSize() {
        return this.size;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.fetchUrl.hashCode() + C2084W.m3470a(this.size, Integer.hashCode(this.version) * 31, 31);
    }

    public String toString() {
        int i10 = this.version;
        int i11 = this.size;
        return C2446B.m3847a(C0004e.m31d("MiniSinfsMetadata(version=", i10, ", size=", i11, ", fetchUrl="), this.fetchUrl, ")");
    }

    public MiniSinfsMetadata(int i10, int i11, String fetchUrl) {
        C19981l.m26525g(fetchUrl, "fetchUrl");
        this.version = i10;
        this.size = i11;
        this.fetchUrl = fetchUrl;
    }

    public /* synthetic */ MiniSinfsMetadata(int i10, int i11, String str, int i12, C19976g c19976g) {
        this((i12 & 1) != 0 ? -1 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? new String() : str);
    }
}
