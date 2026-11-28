package p212K;

import kotlin.jvm.internal.C19981l;
import p032Ba.C0287J;
import p293O.C4196a1;
import p293O.EnumC4150D0;
import p293O.InterfaceC4208e1;
import p293O.InterfaceC4210f0;
import p295O1.EnumC4300n;
import p335Q.C4710l;
import p477X.C7553p;
import p786o1.AbstractC21012m;
import p786o1.C21004i;
import p786o1.C21008k;
import p786o1.C21011l0;
import p786o1.InterfaceC21002h;
import p786o1.InterfaceC21006j;
import p786o1.InterfaceC21009k0;

/* JADX INFO: renamed from: K.s1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3048s1 extends AbstractC21012m implements InterfaceC21002h, InterfaceC21009k0 {

    /* JADX INFO: renamed from: Q */
    public InterfaceC4208e1 f9898Q;

    /* JADX INFO: renamed from: T */
    public EnumC4150D0 f9899T;

    /* JADX INFO: renamed from: U */
    public boolean f9900U;

    /* JADX INFO: renamed from: V */
    public InterfaceC4210f0 f9901V;

    /* JADX INFO: renamed from: W */
    public C4710l f9902W;

    /* JADX INFO: renamed from: X */
    public C7553p f9903X;

    /* JADX INFO: renamed from: Y */
    public boolean f9904Y;

    /* JADX INFO: renamed from: Z */
    public InterfaceC2987X0 f9905Z;

    /* JADX INFO: renamed from: a0 */
    public C4196a1 f9906a0;

    /* JADX INFO: renamed from: b0 */
    public InterfaceC21006j f9907b0;

    /* JADX INFO: renamed from: c0 */
    public InterfaceC2989Y0 f9908c0;

    /* JADX INFO: renamed from: d0 */
    public InterfaceC2987X0 f9909d0;

    /* JADX INFO: renamed from: e0 */
    public boolean f9910e0;

    @Override // p786o1.InterfaceC21006j
    /* JADX INFO: renamed from: Z */
    public final void mo4873Z() {
        boolean zM4875v2 = m4875v2();
        if (this.f9910e0 != zM4875v2) {
            this.f9910e0 = zM4875v2;
            InterfaceC4208e1 interfaceC4208e1 = this.f9898Q;
            EnumC4150D0 enumC4150D0 = this.f9899T;
            boolean z10 = this.f9904Y;
            m4876w2(z10 ? this.f9909d0 : this.f9905Z, this.f9901V, enumC4150D0, interfaceC4208e1, this.f9902W, this.f9903X, z10, this.f9900U);
        }
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: g2 */
    public final boolean mo4788g2() {
        return false;
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: j2 */
    public final void mo2987j2() {
        this.f9910e0 = m4875v2();
        m4874u2();
        if (this.f9906a0 == null) {
            InterfaceC4208e1 interfaceC4208e1 = this.f9898Q;
            C4196a1 c4196a1 = new C4196a1(this.f9904Y ? this.f9909d0 : this.f9905Z, this.f9901V, this.f9899T, interfaceC4208e1, this.f9902W, this.f9903X, this.f9900U, this.f9910e0);
            m27774r2(c4196a1);
            this.f9906a0 = c4196a1;
        }
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: k2 */
    public final void mo4791k2() {
        InterfaceC21006j interfaceC21006j = this.f9907b0;
        if (interfaceC21006j != null) {
            m27775s2(interfaceC21006j);
        }
    }

    @Override // p786o1.InterfaceC21009k0
    /* JADX INFO: renamed from: u0 */
    public final void mo4796u0() {
        InterfaceC2989Y0 interfaceC2989Y0 = (InterfaceC2989Y0) C21004i.m27763a(this, C2994a1.f9689a);
        if (C19981l.m26521c(interfaceC2989Y0, this.f9908c0)) {
            return;
        }
        this.f9908c0 = interfaceC2989Y0;
        this.f9909d0 = null;
        InterfaceC21006j interfaceC21006j = this.f9907b0;
        if (interfaceC21006j != null) {
            m27775s2(interfaceC21006j);
        }
        this.f9907b0 = null;
        m4874u2();
        C4196a1 c4196a1 = this.f9906a0;
        if (c4196a1 != null) {
            InterfaceC4208e1 interfaceC4208e1 = this.f9898Q;
            EnumC4150D0 enumC4150D0 = this.f9899T;
            c4196a1.m6367M2(this.f9904Y ? this.f9909d0 : this.f9905Z, this.f9901V, enumC4150D0, interfaceC4208e1, this.f9902W, this.f9903X, this.f9900U, this.f9910e0);
        }
    }

    /* JADX INFO: renamed from: u2 */
    public final void m4874u2() {
        InterfaceC21006j interfaceC21006j = this.f9907b0;
        if (interfaceC21006j != null) {
            if (interfaceC21006j.mo6438g().f14548H) {
                return;
            }
            m27774r2(interfaceC21006j);
            return;
        }
        if (this.f9904Y) {
            C21011l0.m27773a(this, new C0287J(this, 2));
        }
        InterfaceC2987X0 interfaceC2987X0 = this.f9904Y ? this.f9909d0 : this.f9905Z;
        if (interfaceC2987X0 != null) {
            InterfaceC21006j interfaceC21006jMo4810g = interfaceC2987X0.mo4810g();
            if (interfaceC21006jMo4810g.mo6438g().f14548H) {
                return;
            }
            m27774r2(interfaceC21006jMo4810g);
            this.f9907b0 = interfaceC21006jMo4810g;
        }
    }

    /* JADX INFO: renamed from: v2 */
    public final boolean m4875v2() {
        EnumC4300n enumC4300n = EnumC4300n.Ltr;
        if (this.f14548H) {
            enumC4300n = C21008k.m27770g(this).f68152c0;
        }
        return enumC4300n != EnumC4300n.Rtl || this.f9899T == EnumC4150D0.Vertical;
    }

    /* JADX INFO: renamed from: w2 */
    public final void m4876w2(InterfaceC2987X0 interfaceC2987X0, InterfaceC4210f0 interfaceC4210f0, EnumC4150D0 enumC4150D0, InterfaceC4208e1 interfaceC4208e1, C4710l c4710l, C7553p c7553p, boolean z10, boolean z11) {
        boolean z12;
        this.f9898Q = interfaceC4208e1;
        this.f9899T = enumC4150D0;
        boolean z13 = true;
        if (this.f9904Y != z10) {
            this.f9904Y = z10;
            z12 = true;
        } else {
            z12 = false;
        }
        if (C19981l.m26521c(this.f9905Z, interfaceC2987X0)) {
            z13 = false;
        } else {
            this.f9905Z = interfaceC2987X0;
        }
        if (z12 || (z13 && !z10)) {
            InterfaceC21006j interfaceC21006j = this.f9907b0;
            if (interfaceC21006j != null) {
                m27775s2(interfaceC21006j);
            }
            this.f9907b0 = null;
            m4874u2();
        }
        this.f9900U = z11;
        this.f9901V = interfaceC4210f0;
        this.f9902W = c4710l;
        this.f9903X = c7553p;
        boolean zM4875v2 = m4875v2();
        this.f9910e0 = zM4875v2;
        C4196a1 c4196a1 = this.f9906a0;
        if (c4196a1 != null) {
            c4196a1.m6367M2(this.f9904Y ? this.f9909d0 : this.f9905Z, interfaceC4210f0, enumC4150D0, interfaceC4208e1, c4710l, c7553p, z11, zM4875v2);
        }
    }
}
