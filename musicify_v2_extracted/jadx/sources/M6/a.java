package M6;

import F9.h;
import F9.k;
import J3.C;
import com.apple.android.music.model.AudioCapability;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f12298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f12299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f12300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f12301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AudioCapability f12302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f12303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f12304g;

    public a(d dVar, String filePath, long j10, long j11, AudioCapability audioCapability, b assetInfoType, long j12, int i10) {
        filePath = (i10 & 2) != 0 ? "" : filePath;
        j10 = (i10 & 4) != 0 ? 0L : j10;
        j11 = (i10 & 8) != 0 ? 0L : j11;
        audioCapability = (i10 & 16) != 0 ? AudioCapability.Undefined : audioCapability;
        assetInfoType = (i10 & 32) != 0 ? b.ASSET : assetInfoType;
        j12 = (i10 & 64) != 0 ? 0L : j12;
        l.g(filePath, "filePath");
        l.g(audioCapability, "audioCapability");
        l.g(assetInfoType, "assetInfoType");
        this.f12298a = dVar;
        this.f12299b = filePath;
        this.f12300c = j10;
        this.f12301d = j11;
        this.f12302e = audioCapability;
        this.f12303f = assetInfoType;
        this.f12304g = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.c(this.f12298a, aVar.f12298a) && l.c(this.f12299b, aVar.f12299b) && this.f12300c == aVar.f12300c && this.f12301d == aVar.f12301d && this.f12302e == aVar.f12302e && this.f12303f == aVar.f12303f && this.f12304g == aVar.f12304g;
    }

    public final int hashCode() {
        return Long.hashCode(this.f12304g) + ((this.f12303f.hashCode() + ((this.f12302e.hashCode() + h.b(h.b(C.a(this.f12298a.hashCode() * 31, 31, this.f12299b), 31, this.f12300c), 31, this.f12301d)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DownloadedAssetInfo(itemInfo=");
        sb2.append(this.f12298a);
        sb2.append(", filePath=");
        sb2.append(this.f12299b);
        sb2.append(", fileSizeInKB=");
        sb2.append(this.f12300c);
        sb2.append(", containerPersistentId=");
        sb2.append(this.f12301d);
        sb2.append(", audioCapability=");
        sb2.append(this.f12302e);
        sb2.append(", assetInfoType=");
        sb2.append(this.f12303f);
        sb2.append(", expirationDate=");
        return k.b(this.f12304g, ")", sb2);
    }
}
