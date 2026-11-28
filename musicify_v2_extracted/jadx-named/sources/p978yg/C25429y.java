package p978yg;

import java.util.List;

/* JADX INFO: renamed from: yg.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25429y extends AbstractC25403F.e.d.f {

    /* JADX INFO: renamed from: a */
    public final List<AbstractC25403F.e.d.AbstractC26302e> f87526a;

    public C25429y() {
        throw null;
    }

    public C25429y(List list) {
        this.f87526a = list;
    }

    @Override // p978yg.AbstractC25403F.e.d.f
    /* JADX INFO: renamed from: a */
    public final List<AbstractC25403F.e.d.AbstractC26302e> mo31554a() {
        return this.f87526a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC25403F.e.d.f) {
            return this.f87526a.equals(((AbstractC25403F.e.d.f) obj).mo31554a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f87526a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f87526a + "}";
    }
}
