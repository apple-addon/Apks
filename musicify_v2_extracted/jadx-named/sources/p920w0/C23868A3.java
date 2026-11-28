package p920w0;

import p438V0.C7017y;

/* JADX INFO: renamed from: w0.A3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23868A3 {

    /* JADX INFO: renamed from: a */
    public final long f79710a = C7017y.f23612i;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C23868A3) {
            return C7017y.m9470c(this.f79710a, ((C23868A3) obj).f79710a);
        }
        return false;
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f79710a) * 31;
    }

    public final String toString() {
        return "RippleConfiguration(color=" + ((Object) C7017y.m9476i(this.f79710a)) + ", rippleAlpha=null)";
    }
}
