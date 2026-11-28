package S0;

import V0.f0;
import p291o1.C5571k;
import p291o1.C5583s;
import p291o1.H;
import p291o1.InterfaceC5572k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A extends O0.i.c implements p291o1.r, InterfaceC5572k0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public f0 f18905L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p004a1.j f18906M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p004a1.g f18907Q;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || A.class != obj.getClass()) {
            return false;
        }
        A a10 = (A) obj;
        return kotlin.jvm.internal.l.c(this.f18905L, a10.f18905L) && kotlin.jvm.internal.l.c(this.f18906M, a10.f18906M);
    }

    public final int hashCode() {
        return this.f18906M.hashCode() + (this.f18905L.hashCode() * 31);
    }

    @Override // p291o1.r
    public final void i(H h3) {
        p004a1.g gVarA = this.f18907Q;
        if (gVarA == null) {
            gVarA = C5571k.h(this).getGraphicsContext().b().a(this.f18905L, this.f18906M);
            this.f18907Q = gVarA;
        }
        gVarA.g(h3, h3.f66522a.c(), 1.0f, null);
        h3.Z1();
    }

    @Override // p291o1.InterfaceC5572k0
    public final void u0() {
        this.f18907Q = null;
        C5583s.a(this);
    }
}
