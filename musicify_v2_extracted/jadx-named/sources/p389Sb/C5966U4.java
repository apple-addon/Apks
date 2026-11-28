package p389Sb;

import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p438V0.C7017y;

/* JADX INFO: renamed from: Sb.U4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5966U4 {

    /* JADX INFO: renamed from: a */
    public final C20704w f20113a;

    /* JADX INFO: renamed from: b */
    public final long f20114b;

    public C5966U4(C20704w c20704w, long j10) {
        this.f20113a = c20704w;
        this.f20114b = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5966U4)) {
            return false;
        }
        C5966U4 c5966u4 = (C5966U4) obj;
        return C19981l.m26521c(this.f20113a, c5966u4.f20113a) && C7017y.m9470c(this.f20114b, c5966u4.f20114b);
    }

    public final int hashCode() {
        int iHashCode = this.f20113a.hashCode() * 31;
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f20114b) + iHashCode;
    }

    public final String toString() {
        return "TooltipGlass(hazeState=" + this.f20113a + ", baseTint=" + C7017y.m9476i(this.f20114b) + ")";
    }
}
