package p259M6;

import com.apple.android.music.model.AudioCapability;
import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p118F9.C1365k;
import p195J3.C2448C;

/* JADX INFO: renamed from: M6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3648a {

    /* JADX INFO: renamed from: a */
    public final C3651d f12450a;

    /* JADX INFO: renamed from: b */
    public final String f12451b;

    /* JADX INFO: renamed from: c */
    public final long f12452c;

    /* JADX INFO: renamed from: d */
    public final long f12453d;

    /* JADX INFO: renamed from: e */
    public final AudioCapability f12454e;

    /* JADX INFO: renamed from: f */
    public final EnumC3649b f12455f;

    /* JADX INFO: renamed from: g */
    public final long f12456g;

    public C3648a(C3651d c3651d, String filePath, long j10, long j11, AudioCapability audioCapability, EnumC3649b assetInfoType, long j12, int i10) {
        filePath = (i10 & 2) != 0 ? "" : filePath;
        j10 = (i10 & 4) != 0 ? 0L : j10;
        j11 = (i10 & 8) != 0 ? 0L : j11;
        audioCapability = (i10 & 16) != 0 ? AudioCapability.Undefined : audioCapability;
        assetInfoType = (i10 & 32) != 0 ? EnumC3649b.ASSET : assetInfoType;
        j12 = (i10 & 64) != 0 ? 0L : j12;
        C19981l.m26525g(filePath, "filePath");
        C19981l.m26525g(audioCapability, "audioCapability");
        C19981l.m26525g(assetInfoType, "assetInfoType");
        this.f12450a = c3651d;
        this.f12451b = filePath;
        this.f12452c = j10;
        this.f12453d = j11;
        this.f12454e = audioCapability;
        this.f12455f = assetInfoType;
        this.f12456g = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3648a)) {
            return false;
        }
        C3648a c3648a = (C3648a) obj;
        return C19981l.m26521c(this.f12450a, c3648a.f12450a) && C19981l.m26521c(this.f12451b, c3648a.f12451b) && this.f12452c == c3648a.f12452c && this.f12453d == c3648a.f12453d && this.f12454e == c3648a.f12454e && this.f12455f == c3648a.f12455f && this.f12456g == c3648a.f12456g;
    }

    public final int hashCode() {
        return Long.hashCode(this.f12456g) + ((this.f12455f.hashCode() + ((this.f12454e.hashCode() + C1362h.m2292b(C1362h.m2292b(C2448C.m3853a(this.f12450a.hashCode() * 31, 31, this.f12451b), 31, this.f12452c), 31, this.f12453d)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DownloadedAssetInfo(itemInfo=");
        sb2.append(this.f12450a);
        sb2.append(", filePath=");
        sb2.append(this.f12451b);
        sb2.append(", fileSizeInKB=");
        sb2.append(this.f12452c);
        sb2.append(", containerPersistentId=");
        sb2.append(this.f12453d);
        sb2.append(", audioCapability=");
        sb2.append(this.f12454e);
        sb2.append(", assetInfoType=");
        sb2.append(this.f12455f);
        sb2.append(", expirationDate=");
        return C1365k.m2298b(this.f12456g, ")", sb2);
    }
}
