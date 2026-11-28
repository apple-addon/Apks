package p822q0;

import p438V0.C7017y;

/* JADX INFO: renamed from: q0.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21820p0 {

    /* JADX INFO: renamed from: a */
    public final long f70955a = C7017y.f23612i;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21820p0) {
            return C7017y.m9470c(this.f70955a, ((C21820p0) obj).f70955a);
        }
        return false;
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f70955a) * 31;
    }

    public final String toString() {
        return "RippleConfiguration(color=" + ((Object) C7017y.m9476i(this.f70955a)) + ", rippleAlpha=null)";
    }
}
