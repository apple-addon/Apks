package p268Mf;

import java.util.Set;
import p118F9.C1364j;
import p372Rf.C5416o;

/* JADX INFO: renamed from: Mf.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3742v extends InterfaceC3722b.d {

    /* JADX INFO: renamed from: a */
    public final C5416o f12676a;

    @Override // p268Mf.InterfaceC3722b.d
    /* JADX INFO: renamed from: a */
    public final String mo5740a() {
        return null;
    }

    @Override // p268Mf.InterfaceC3722b.d
    /* JADX INFO: renamed from: b */
    public final Set<Integer> mo5741b() {
        return this.f12676a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InterfaceC3722b.d)) {
            return false;
        }
        InterfaceC3722b.d dVar = (InterfaceC3722b.d) obj;
        return dVar.mo5740a() == null && this.f12676a.equals(dVar.mo5741b());
    }

    public final int hashCode() {
        int i10 = 1000003 * 1000003;
        this.f12676a.getClass();
        return i10;
    }

    public final String toString() {
        return C1364j.m2297c("StandardIntegrityTokenRequest{requestHash=null, verdictOptOut=", this.f12676a.toString(), "}");
    }
}
