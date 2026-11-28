package p003a0;

import O1.c;
import O1.n;
import U0.f;
import V0.C2545k;
import V0.C2547m;
import V0.U;
import V0.f0;
import Va.t;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f28633a;

    public d(t tVar) {
        this.f28633a = tVar;
    }

    @Override // V0.f0
    public final U a(long j10, n nVar, c cVar) {
        C2545k c2545kA = C2547m.a();
        this.f28633a.invoke(c2545kA, new f(j10), nVar);
        c2545kA.close();
        return new U.a(c2545kA);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        d dVar = obj instanceof d ? (d) obj : null;
        return (dVar != null ? dVar.f28633a : null) == this.f28633a;
    }

    public final int hashCode() {
        return this.f28633a.hashCode();
    }
}
