package p311p0;

import E1.L;
import I3.C1283d;
import U0.c;
import kotlin.jvm.internal.l;
import p024b0.F0;
import p024b0.InterfaceC3024m1;
import p024b0.O1;
import p024b0.U0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n0 implements InterfaceC3024m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f67643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f67644b;

    public n0(p0 p0Var, boolean z10) {
        this.f67643a = p0Var;
        this.f67644b = z10;
    }

    @Override // p024b0.InterfaceC3024m1
    public final void a() {
        p0 p0Var = this.f67643a;
        p0Var.f67675s.setValue(null);
        p0Var.f67676t.setValue(null);
        p0Var.t(true);
    }

    @Override // p024b0.InterfaceC3024m1
    public final void b() {
        O1 o1D;
        boolean z10 = this.f67644b;
        F0 f10 = z10 ? F0.SelectionStart : F0.SelectionEnd;
        p0 p0Var = this.f67643a;
        p0Var.f67675s.setValue(f10);
        long jA = S.a(p0Var.l(z10));
        U0 u9 = p0Var.f67661d;
        if (u9 == null || (o1D = u9.d()) == null) {
            return;
        }
        long jE = o1D.e(jA);
        p0Var.f67672p = jE;
        p0Var.f67676t.setValue(new c(jE));
        p0Var.f67674r = 0L;
        p0Var.f67677u = -1;
        U0 u10 = p0Var.f67661d;
        if (u10 != null) {
            u10.f34405q.setValue(Boolean.TRUE);
        }
        p0Var.t(false);
    }

    @Override // p024b0.InterfaceC3024m1
    public final void d() {
        p0 p0Var = this.f67643a;
        p0Var.f67675s.setValue(null);
        p0Var.f67676t.setValue(null);
        p0Var.t(true);
    }

    @Override // p024b0.InterfaceC3024m1
    public final void e(long j10) {
        p0 p0Var = this.f67643a;
        long jF = c.f(p0Var.f67674r, j10);
        p0Var.f67674r = jF;
        p0Var.f67676t.setValue(new c(c.f(p0Var.f67672p, jF)));
        L lN = p0Var.n();
        c cVarI = p0Var.i();
        l.d(cVarI);
        C1283d c1283d = E.a.f67507e;
        p0.c(p0Var, lN, cVarI.f21743a, false, this.f67644b, c1283d, true);
        p0Var.t(false);
    }

    @Override // p024b0.InterfaceC3024m1
    public final void onCancel() {
    }

    @Override // p024b0.InterfaceC3024m1
    public final void c(long j10, E e10) {
    }
}
