package p568bc;

import p195J3.C2505j;
import p438V0.C7017y;

/* JADX INFO: renamed from: bc.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C9934s {

    /* JADX INFO: renamed from: a */
    public final long f36413a;

    /* JADX INFO: renamed from: b */
    public final long f36414b;

    public C9934s(long j10, long j11) {
        this.f36413a = j10;
        this.f36414b = j11;
    }

    /* JADX INFO: renamed from: a */
    public final long m14197a(boolean z10) {
        return z10 ? this.f36413a : this.f36414b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9934s)) {
            return false;
        }
        C9934s c9934s = (C9934s) obj;
        return C7017y.m9470c(this.f36413a, c9934s.f36413a) && C7017y.m9470c(this.f36414b, c9934s.f36414b);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f36414b) + (Long.hashCode(this.f36413a) * 31);
    }

    public final String toString() {
        return C2505j.m3999e("InteractiveColor(color=", C7017y.m9476i(this.f36413a), ", disabledColor=", C7017y.m9476i(this.f36414b), ")");
    }
}
