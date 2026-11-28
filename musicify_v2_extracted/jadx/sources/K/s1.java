package K;

import O.C1738a1;
import O.InterfaceC1749f0;
import X.C2689p;
import p291o1.AbstractC5575m;
import p291o1.C5567i;
import p291o1.C5571k;
import p291o1.C5574l0;
import p291o1.InterfaceC5565h;
import p291o1.InterfaceC5569j;
import p291o1.InterfaceC5572k0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s1 extends AbstractC5575m implements InterfaceC5565h, InterfaceC5572k0 {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public O.e1 f9786Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public O.D0 f9787T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f9788U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public InterfaceC1749f0 f9789V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public Q.l f9790W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public C2689p f9791X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f9792Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public X0 f9793Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public C1738a1 f9794a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public InterfaceC5569j f9795b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Y0 f9796c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public X0 f9797d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f9798e0;

    @Override // p291o1.InterfaceC5569j
    public final void Z() {
        boolean zV2 = v2();
        if (this.f9798e0 != zV2) {
            this.f9798e0 = zV2;
            O.e1 e1Var = this.f9786Q;
            O.D0 d10 = this.f9787T;
            boolean z10 = this.f9792Y;
            w2(z10 ? this.f9797d0 : this.f9793Z, this.f9789V, d10, e1Var, this.f9790W, this.f9791X, z10, this.f9788U);
        }
    }

    @Override // O0.i.c
    public final boolean g2() {
        return false;
    }

    @Override // O0.i.c
    public final void j2() {
        this.f9798e0 = v2();
        u2();
        if (this.f9794a0 == null) {
            O.e1 e1Var = this.f9786Q;
            C1738a1 c1738a1 = new C1738a1(this.f9792Y ? this.f9797d0 : this.f9793Z, this.f9789V, this.f9787T, e1Var, this.f9790W, this.f9791X, this.f9788U, this.f9798e0);
            r2(c1738a1);
            this.f9794a0 = c1738a1;
        }
    }

    @Override // O0.i.c
    public final void k2() {
        InterfaceC5569j interfaceC5569j = this.f9795b0;
        if (interfaceC5569j != null) {
            s2(interfaceC5569j);
        }
    }

    @Override // p291o1.InterfaceC5572k0
    public final void u0() {
        Y0 y10 = (Y0) C5567i.a(this, a1.f9577a);
        if (kotlin.jvm.internal.l.c(y10, this.f9796c0)) {
            return;
        }
        this.f9796c0 = y10;
        this.f9797d0 = null;
        InterfaceC5569j interfaceC5569j = this.f9795b0;
        if (interfaceC5569j != null) {
            s2(interfaceC5569j);
        }
        this.f9795b0 = null;
        u2();
        C1738a1 c1738a1 = this.f9794a0;
        if (c1738a1 != null) {
            O.e1 e1Var = this.f9786Q;
            O.D0 d10 = this.f9787T;
            c1738a1.M2(this.f9792Y ? this.f9797d0 : this.f9793Z, this.f9789V, d10, e1Var, this.f9790W, this.f9791X, this.f9788U, this.f9798e0);
        }
    }

    public final void u2() {
        InterfaceC5569j interfaceC5569j = this.f9795b0;
        if (interfaceC5569j != null) {
            if (interfaceC5569j.g().f14366H) {
                return;
            }
            r2(interfaceC5569j);
            return;
        }
        if (this.f9792Y) {
            C5574l0.a(this, new Ba.J(this, 2));
        }
        X0 x10 = this.f9792Y ? this.f9797d0 : this.f9793Z;
        if (x10 != null) {
            InterfaceC5569j interfaceC5569jG = x10.g();
            if (interfaceC5569jG.g().f14366H) {
                return;
            }
            r2(interfaceC5569jG);
            this.f9795b0 = interfaceC5569jG;
        }
    }

    public final boolean v2() {
        O1.n nVar = O1.n.Ltr;
        if (this.f14366H) {
            nVar = C5571k.g(this).f66483c0;
        }
        return nVar != O1.n.Rtl || this.f9787T == O.D0.Vertical;
    }

    public final void w2(X0 x10, InterfaceC1749f0 interfaceC1749f0, O.D0 d10, O.e1 e1Var, Q.l lVar, C2689p c2689p, boolean z10, boolean z11) {
        boolean z12;
        this.f9786Q = e1Var;
        this.f9787T = d10;
        boolean z13 = true;
        if (this.f9792Y != z10) {
            this.f9792Y = z10;
            z12 = true;
        } else {
            z12 = false;
        }
        if (kotlin.jvm.internal.l.c(this.f9793Z, x10)) {
            z13 = false;
        } else {
            this.f9793Z = x10;
        }
        if (z12 || (z13 && !z10)) {
            InterfaceC5569j interfaceC5569j = this.f9795b0;
            if (interfaceC5569j != null) {
                s2(interfaceC5569j);
            }
            this.f9795b0 = null;
            u2();
        }
        this.f9788U = z11;
        this.f9789V = interfaceC1749f0;
        this.f9790W = lVar;
        this.f9791X = c2689p;
        boolean zV2 = v2();
        this.f9798e0 = zV2;
        C1738a1 c1738a1 = this.f9794a0;
        if (c1738a1 != null) {
            c1738a1.M2(this.f9792Y ? this.f9797d0 : this.f9793Z, interfaceC1749f0, d10, e1Var, lVar, c2689p, z11, zV2);
        }
    }
}
