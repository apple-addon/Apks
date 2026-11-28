package p311p0;

import E1.B;
import Nj.C1727u0;
import U0.c;
import kotlin.jvm.internal.l;
import p024b0.F0;
import p024b0.InterfaceC3024m1;
import p024b0.O1;
import p024b0.U0;
import p069d1.a;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l0 implements InterfaceC3024m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f67637a;

    public l0(p0 p0Var) {
        this.f67637a = p0Var;
    }

    @Override // p024b0.InterfaceC3024m1
    public final void a() {
        p0 p0Var = this.f67637a;
        p0Var.f67675s.setValue(null);
        p0Var.f67676t.setValue(null);
    }

    @Override // p024b0.InterfaceC3024m1
    public final void c(long j10, E e10) {
        O1 o1D;
        p0 p0Var = this.f67637a;
        long jA = S.a(p0Var.l(true));
        U0 u9 = p0Var.f67661d;
        if (u9 == null || (o1D = u9.d()) == null) {
            return;
        }
        long jE = o1D.e(jA);
        p0Var.f67672p = jE;
        p0Var.f67676t.setValue(new c(jE));
        p0Var.f67674r = 0L;
        p0Var.f67675s.setValue(F0.Cursor);
        p0Var.t(false);
    }

    @Override // p024b0.InterfaceC3024m1
    public final void d() {
        p0 p0Var = this.f67637a;
        p0Var.f67675s.setValue(null);
        p0Var.f67676t.setValue(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p024b0.InterfaceC3024m1
    public final void e(long j10) {
        O1 o1D;
        a aVar;
        p0 p0Var = this.f67637a;
        p0Var.f67674r = c.f(p0Var.f67674r, j10);
        U0 u9 = p0Var.f67661d;
        if (u9 == null || (o1D = u9.d()) == null) {
            return;
        }
        p0Var.f67676t.setValue(new c(c.f(p0Var.f67672p, p0Var.f67674r)));
        B b10 = p0Var.f67659b;
        c cVarI = p0Var.i();
        l.d(cVarI);
        int iA = b10.a(o1D.b(cVarI.f21743a, true));
        long jD = C1727u0.d(iA, iA);
        if (W.c(jD, p0Var.n().f3072b)) {
            return;
        }
        U0 u10 = p0Var.f67661d;
        if ((u10 == null || ((Boolean) u10.f34405q.getValue()).booleanValue()) && (aVar = p0Var.l) != null) {
            aVar.a(9);
        }
        p0Var.f67660c.invoke(p0.e(p0Var.n().f3071a, jD));
        p0Var.f67679x = new W(jD);
    }

    @Override // p024b0.InterfaceC3024m1
    public final void b() {
    }

    @Override // p024b0.InterfaceC3024m1
    public final void onCancel() {
    }
}
