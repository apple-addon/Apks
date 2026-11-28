package Mf;

import java.util.Set;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends b.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rf.o f12523a;

    @Override // Mf.b.d
    public final String a() {
        return null;
    }

    @Override // Mf.b.d
    public final Set<Integer> b() {
        return this.f12523a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b.d)) {
            return false;
        }
        b.d dVar = (b.d) obj;
        return dVar.a() == null && this.f12523a.equals(dVar.b());
    }

    public final int hashCode() {
        int i10 = 1000003 * 1000003;
        this.f12523a.getClass();
        return i10;
    }

    public final String toString() {
        return F9.j.c("StandardIntegrityTokenRequest{requestHash=null, verdictOptOut=", this.f12523a.toString(), "}");
    }
}
