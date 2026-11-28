package K;

import kotlin.Metadata;

/* JADX INFO: renamed from: K.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LK/h0;", "Lo1/Y;", "LK/l0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C1537h0 extends p291o1.Y<C1545l0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q.k f9694a;

    public C1537h0(Q.k kVar) {
        this.f9694a = kVar;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        return new C1545l0(this.f9694a, (Ck.j0) null, 6);
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        ((C1545l0) cVar).w2(this.f9694a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1537h0) {
            return kotlin.jvm.internal.l.c(this.f9694a, ((C1537h0) obj).f9694a);
        }
        return false;
    }

    public final int hashCode() {
        Q.k kVar = this.f9694a;
        if (kVar != null) {
            return kVar.hashCode();
        }
        return 0;
    }
}
