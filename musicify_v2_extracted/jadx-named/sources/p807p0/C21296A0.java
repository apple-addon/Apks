package p807p0;

import p134G4.C1521c;
import p438V0.C7017y;

/* JADX INFO: renamed from: p0.A0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21296A0 {

    /* JADX INFO: renamed from: a */
    public final long f69169a;

    /* JADX INFO: renamed from: b */
    public final long f69170b;

    public C21296A0(long j10, long j11) {
        this.f69169a = j10;
        this.f69170b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21296A0)) {
            return false;
        }
        C21296A0 c21296a0 = (C21296A0) obj;
        return C7017y.m9470c(this.f69169a, c21296a0.f69169a) && C7017y.m9470c(this.f69170b, c21296a0.f69170b);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f69170b) + (Long.hashCode(this.f69169a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SelectionColors(selectionHandleColor=");
        C1521c.m2626f(this.f69169a, ", selectionBackgroundColor=", sb2);
        sb2.append((Object) C7017y.m9476i(this.f69170b));
        sb2.append(')');
        return sb2.toString();
    }
}
