package p449Vb;

import p006A6.C0087m;
import p118F9.C1362h;
import p174I3.C2212d;
import p438V0.C7017y;

/* JADX INFO: renamed from: Vb.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7101I {

    /* JADX INFO: renamed from: a */
    public final long f24093a;

    /* JADX INFO: renamed from: b */
    public final long f24094b;

    /* JADX INFO: renamed from: c */
    public final long f24095c;

    /* JADX INFO: renamed from: d */
    public final long f24096d;

    public C7101I(long j10, long j11, long j12, long j13) {
        this.f24093a = j10;
        this.f24094b = j11;
        this.f24095c = j12;
        this.f24096d = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7101I)) {
            return false;
        }
        C7101I c7101i = (C7101I) obj;
        return C7017y.m9470c(this.f24093a, c7101i.f24093a) && C7017y.m9470c(this.f24094b, c7101i.f24094b) && C7017y.m9470c(this.f24095c, c7101i.f24095c) && C7017y.m9470c(this.f24096d, c7101i.f24096d);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f24096d) + C1362h.m2292b(C1362h.m2292b(Long.hashCode(this.f24093a) * 31, 31, this.f24094b), 31, this.f24095c);
    }

    public final String toString() {
        String strM9476i = C7017y.m9476i(this.f24093a);
        String strM9476i2 = C7017y.m9476i(this.f24094b);
        return C2212d.m3578e(C0087m.m226b("LockupColors(label=", strM9476i, ", secondaryLabel=", strM9476i2, ", explicitBadge="), C7017y.m9476i(this.f24095c), ", favoriteBadge=", C7017y.m9476i(this.f24096d), ")");
    }
}
