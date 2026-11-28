package p389Sb;

import p195J3.C2505j;
import p438V0.C7017y;

/* JADX INFO: renamed from: Sb.U3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5965U3 {

    /* JADX INFO: renamed from: a */
    public final long f20111a;

    /* JADX INFO: renamed from: b */
    public final long f20112b;

    public C5965U3(long j10, long j11) {
        this.f20111a = j10;
        this.f20112b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5965U3)) {
            return false;
        }
        C5965U3 c5965u3 = (C5965U3) obj;
        return C7017y.m9470c(this.f20111a, c5965u3.f20111a) && C7017y.m9470c(this.f20112b, c5965u3.f20112b);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f20112b) + (Long.hashCode(this.f20111a) * 31);
    }

    public final String toString() {
        return C2505j.m3999e("StandardShelfColors(label=", C7017y.m9476i(this.f20111a), ", secondaryLabel=", C7017y.m9476i(this.f20112b), ")");
    }
}
