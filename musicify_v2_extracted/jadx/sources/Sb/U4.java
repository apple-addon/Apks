package Sb;

import V0.C2558y;
import p268mh.C5525w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class U4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5525w f19858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f19859b;

    public U4(C5525w c5525w, long j10) {
        this.f19858a = c5525w;
        this.f19859b = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U4)) {
            return false;
        }
        U4 u9 = (U4) obj;
        return kotlin.jvm.internal.l.c(this.f19858a, u9.f19858a) && C2558y.c(this.f19859b, u9.f19859b);
    }

    public final int hashCode() {
        int iHashCode = this.f19858a.hashCode() * 31;
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f19859b) + iHashCode;
    }

    public final String toString() {
        return "TooltipGlass(hazeState=" + this.f19858a + ", baseTint=" + C2558y.i(this.f19859b) + ")";
    }
}
