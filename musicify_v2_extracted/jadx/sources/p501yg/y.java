package p501yg;

import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends F.e.d.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<F.e.d.AbstractC0906e> f85625a;

    public y() {
        throw null;
    }

    public y(List list) {
        this.f85625a = list;
    }

    @Override // yg.F.e.d.f
    public final List<F.e.d.AbstractC0906e> a() {
        return this.f85625a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.e.d.f) {
            return this.f85625a.equals(((F.e.d.f) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f85625a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f85625a + "}";
    }
}
