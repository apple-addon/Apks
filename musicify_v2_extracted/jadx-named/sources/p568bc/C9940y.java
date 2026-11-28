package p568bc;

import p006A6.C0087m;
import p118F9.C1362h;
import p195J3.C2446B;
import p438V0.C7017y;

/* JADX INFO: renamed from: bc.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C9940y {

    /* JADX INFO: renamed from: a */
    public final long f36420a;

    /* JADX INFO: renamed from: b */
    public final long f36421b;

    /* JADX INFO: renamed from: c */
    public final long f36422c;

    public C9940y(long j10, long j11, long j12) {
        this.f36420a = j10;
        this.f36421b = j11;
        this.f36422c = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9940y)) {
            return false;
        }
        C9940y c9940y = (C9940y) obj;
        return C7017y.m9470c(this.f36420a, c9940y.f36420a) && C7017y.m9470c(this.f36421b, c9940y.f36421b) && C7017y.m9470c(this.f36422c, c9940y.f36422c);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f36422c) + C1362h.m2292b(Long.hashCode(this.f36420a) * 31, 31, this.f36421b);
    }

    public final String toString() {
        String strM9476i = C7017y.m9476i(this.f36420a);
        String strM9476i2 = C7017y.m9476i(this.f36421b);
        return C2446B.m3847a(C0087m.m226b("SelectableColor(normal=", strM9476i, ", highlighted=", strM9476i2, ", selected="), C7017y.m9476i(this.f36422c), ")");
    }
}
