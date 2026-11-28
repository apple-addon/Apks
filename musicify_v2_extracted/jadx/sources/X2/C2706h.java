package X2;

import H.C1151a;
import S.z1;

/* JADX INFO: renamed from: X2.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2706h implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f25513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f25514b;

    public C2706h(s sVar, s sVar2) {
        this.f25513a = sVar;
        this.f25514b = sVar2;
    }

    @Override // X2.s
    public final boolean a(p308oi.l<? super s.b, Boolean> lVar) {
        return this.f25513a.a(lVar) || this.f25514b.a(lVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X2.s
    public final <R> R b(R r10, p308oi.p<? super R, ? super s.b, ? extends R> pVar) {
        return (R) this.f25514b.b(this.f25513a.b(r10, pVar), pVar);
    }

    @Override // X2.s
    public final boolean c(z1 z1Var) {
        return this.f25513a.c(z1Var) && this.f25514b.c(z1Var);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2706h)) {
            return false;
        }
        C2706h c2706h = (C2706h) obj;
        return kotlin.jvm.internal.l.c(this.f25513a, c2706h.f25513a) && kotlin.jvm.internal.l.c(this.f25514b, c2706h.f25514b);
    }

    public final int hashCode() {
        return (this.f25514b.hashCode() * 31) + this.f25513a.hashCode();
    }

    public final String toString() {
        return C1151a.f(new StringBuilder("["), (String) b("", new Rj.v(1)), ']');
    }
}
