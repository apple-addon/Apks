package p233l0;

import J3.C;
import O0.i;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p024b0.T0;
import p291o1.Y;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Ll0/j1;", "Lo1/Y;", "Ll0/k1;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class j1 extends Y<k1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1 f63302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m1 f63303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final X f63304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f63305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final T0 f63306e;

    public j1(l1 l1Var, m1 m1Var, X x10, boolean z10, T0 t9) {
        this.f63302a = l1Var;
        this.f63303b = m1Var;
        this.f63304c = x10;
        this.f63305d = z10;
        this.f63306e = t9;
    }

    @Override // p291o1.Y
    public final i.c a() {
        return new k1(this.f63302a, this.f63303b, this.f63304c, this.f63305d, this.f63306e);
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        k1 k1Var = (k1) cVar;
        l1 l1Var = k1Var.f63310Q;
        l1 l1Var2 = this.f63302a;
        k1Var.f63310Q = l1Var2;
        l1Var2.getClass();
        boolean z10 = this.f63305d;
        k1Var.f63311T = z10;
        boolean z11 = !z10;
        i1 i1Var = l1Var2.f63316a;
        i1Var.getClass();
        i1Var.f63273a.setValue(new i1.c(this.f63303b, this.f63304c, z10, z11, this.f63306e.f34372c == 4));
        if (l.c(l1Var, l1Var2)) {
            return;
        }
        k1Var.f63312U.r2(l1Var2.f63322g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return this.f63305d == j1Var.f63305d && l.c(this.f63302a, j1Var.f63302a) && l.c(this.f63303b, j1Var.f63303b) && l.c(this.f63304c, j1Var.f63304c) && l.c(this.f63306e, j1Var.f63306e);
    }

    public final int hashCode() {
        return this.f63306e.hashCode() + C.c((this.f63303b.hashCode() + ((this.f63302a.hashCode() + (Boolean.hashCode(this.f63305d) * 31)) * 31)) * 31, 961, this.f63304c);
    }
}
