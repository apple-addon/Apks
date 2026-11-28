package W;

import kotlin.Metadata;
import p291o1.C5571k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LW/q0;", "Lo1/Y;", "LW/r0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class q0 extends p291o1.Y<r0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p445vi.m f24563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o0 f24564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O.D0 f24565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f24566d;

    public q0(p445vi.m mVar, o0 o0Var, O.D0 d10, boolean z10) {
        this.f24563a = mVar;
        this.f24564b = o0Var;
        this.f24565c = d10;
        this.f24566d = z10;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        return new r0(this.f24563a, this.f24564b, this.f24565c, this.f24566d);
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        r0 r0Var = (r0) cVar;
        r0Var.f24568L = this.f24563a;
        r0Var.f24569M = this.f24564b;
        O.D0 d10 = r0Var.f24570Q;
        O.D0 d11 = this.f24565c;
        if (d10 != d11) {
            r0Var.f24570Q = d11;
            C5571k.g(r0Var).Q();
        }
        boolean z10 = r0Var.f24571T;
        boolean z11 = this.f24566d;
        if (z10 == z11) {
            return;
        }
        r0Var.f24571T = z11;
        r0Var.r2();
        C5571k.g(r0Var).Q();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) obj;
        return this.f24563a == q0Var.f24563a && kotlin.jvm.internal.l.c(this.f24564b, q0Var.f24564b) && this.f24565c == q0Var.f24565c && this.f24566d == q0Var.f24566d;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + F9.j.b((this.f24565c.hashCode() + ((this.f24564b.hashCode() + (this.f24563a.hashCode() * 31)) * 31)) * 31, 31, this.f24566d);
    }
}
