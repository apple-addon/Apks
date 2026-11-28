package la;

import p118F9.C1364j;
import p438V0.C7017y;

/* JADX INFO: renamed from: la.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20280r0 {

    /* JADX INFO: renamed from: a */
    public final long f65782a;

    /* JADX INFO: renamed from: b */
    public final long f65783b;

    /* JADX INFO: renamed from: c */
    public final long f65784c;

    /* JADX INFO: renamed from: d */
    public final float f65785d = C20155F1.f65174e;

    public C20280r0(long j10) {
        this.f65782a = j10;
        this.f65783b = C7017y.m9469b(j10, 0.12f);
        this.f65784c = C7017y.m9469b(j10, 0.16f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C20280r0) && C7017y.m9470c(this.f65782a, ((C20280r0) obj).f65782a);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f65782a);
    }

    public final String toString() {
        return C1364j.m2297c("ArtistHeaderBadgeStyle(tintColor=", C7017y.m9476i(this.f65782a), ")");
    }
}
