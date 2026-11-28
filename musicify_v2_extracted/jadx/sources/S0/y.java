package S0;

import V0.f0;
import p291o1.C5571k;
import p291o1.C5583s;
import p291o1.H;
import p291o1.InterfaceC5572k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y extends O0.i.c implements p291o1.r, InterfaceC5572k0 {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public f0 f18963L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public p004a1.j f18964M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public p004a1.d f18965Q;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return kotlin.jvm.internal.l.c(this.f18963L, yVar.f18963L) && kotlin.jvm.internal.l.c(this.f18964M, yVar.f18964M);
    }

    public final int hashCode() {
        return this.f18964M.hashCode() + (this.f18963L.hashCode() * 31);
    }

    @Override // p291o1.r
    public final void i(H h3) {
        p004a1.d dVarC = this.f18965Q;
        if (dVarC == null) {
            dVarC = C5571k.h(this).getGraphicsContext().b().c(this.f18963L, this.f18964M);
            this.f18965Q = dVarC;
        }
        dVarC.g(h3, h3.f66522a.c(), 1.0f, null);
        h3.Z1();
    }

    @Override // p291o1.InterfaceC5572k0
    public final void u0() {
        this.f18965Q = null;
        C5583s.a(this);
    }
}
