package p927w7;

import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;

/* JADX INFO: renamed from: w7.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24379q0 {

    /* JADX INFO: renamed from: a */
    public final String f82374a;

    /* JADX INFO: renamed from: b */
    public final String f82375b;

    /* JADX INFO: renamed from: c */
    public final String f82376c;

    public C24379q0(String str, String str2, String str3) {
        this.f82374a = str;
        this.f82375b = str2;
        this.f82376c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C24379q0)) {
            return false;
        }
        C24379q0 c24379q0 = (C24379q0) obj;
        return C19981l.m26521c(this.f82374a, c24379q0.f82374a) && C19981l.m26521c(this.f82375b, c24379q0.f82375b) && C19981l.m26521c(this.f82376c, c24379q0.f82376c);
    }

    public final int hashCode() {
        String str = this.f82374a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f82375b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f82376c;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TrackInfo(artworkId=");
        sb2.append(this.f82374a);
        sb2.append(", artworkUrl=");
        sb2.append(this.f82375b);
        sb2.append(", artworkColor=");
        return C2446B.m3847a(sb2, this.f82376c, ")");
    }
}
