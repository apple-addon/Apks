package p389Sb;

import p006A6.C0087m;
import p118F9.C1362h;
import p195J3.C2446B;
import p438V0.C7017y;

/* JADX INFO: renamed from: Sb.g4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6056g4 {

    /* JADX INFO: renamed from: a */
    public final long f20435a;

    /* JADX INFO: renamed from: b */
    public final long f20436b;

    /* JADX INFO: renamed from: c */
    public final long f20437c;

    public C6056g4(long j10, long j11, long j12) {
        this.f20435a = j10;
        this.f20436b = j11;
        this.f20437c = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6056g4)) {
            return false;
        }
        C6056g4 c6056g4 = (C6056g4) obj;
        return C7017y.m9470c(this.f20435a, c6056g4.f20435a) && C7017y.m9470c(this.f20436b, c6056g4.f20436b) && C7017y.m9470c(this.f20437c, c6056g4.f20437c);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f20437c) + C1362h.m2292b(Long.hashCode(this.f20435a) * 31, 31, this.f20436b);
    }

    public final String toString() {
        String strM9476i = C7017y.m9476i(this.f20435a);
        String strM9476i2 = C7017y.m9476i(this.f20436b);
        return C2446B.m3847a(C0087m.m226b("SubscriptionUpsellColors(tintColor=", strM9476i, ", backgroundColor=", strM9476i2, ", platterColor="), C7017y.m9476i(this.f20437c), ")");
    }
}
