package p786o1;

import kotlin.jvm.internal.C19981l;
import p108F.C1180G;
import p294O0.InterfaceC4280i;
import p741l1.C20115a;

/* JADX INFO: renamed from: o1.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC21012m extends InterfaceC4280i.c {

    /* JADX INFO: renamed from: L */
    public final int f68455L = C21003h0.m27760e(this);

    /* JADX INFO: renamed from: M */
    public InterfaceC4280i.c f68456M;

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: h2 */
    public final void mo6439h2() {
        super.mo6439h2();
        for (InterfaceC4280i.c cVar = this.f68456M; cVar != null; cVar = cVar.f14554f) {
            cVar.mo6445q2(this.f14556h);
            if (!cVar.f14548H) {
                cVar.mo6439h2();
            }
        }
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: i2 */
    public final void mo6440i2() {
        for (InterfaceC4280i.c cVar = this.f68456M; cVar != null; cVar = cVar.f14554f) {
            cVar.mo6440i2();
        }
        super.mo6440i2();
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: m2 */
    public final void mo6441m2() {
        super.mo6441m2();
        for (InterfaceC4280i.c cVar = this.f68456M; cVar != null; cVar = cVar.f14554f) {
            cVar.mo6441m2();
        }
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: n2 */
    public final void mo6442n2() {
        for (InterfaceC4280i.c cVar = this.f68456M; cVar != null; cVar = cVar.f14554f) {
            cVar.mo6442n2();
        }
        super.mo6442n2();
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: o2 */
    public final void mo6443o2() {
        super.mo6443o2();
        for (InterfaceC4280i.c cVar = this.f68456M; cVar != null; cVar = cVar.f14554f) {
            cVar.mo6443o2();
        }
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: p2 */
    public final void mo6444p2(InterfaceC4280i.c cVar) {
        this.f14549a = cVar;
        for (InterfaceC4280i.c cVar2 = this.f68456M; cVar2 != null; cVar2 = cVar2.f14554f) {
            cVar2.mo6444p2(cVar);
        }
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: q2 */
    public final void mo6445q2(AbstractC20995d0 abstractC20995d0) {
        this.f14556h = abstractC20995d0;
        for (InterfaceC4280i.c cVar = this.f68456M; cVar != null; cVar = cVar.f14554f) {
            cVar.mo6445q2(abstractC20995d0);
        }
    }

    /* JADX INFO: renamed from: r2 */
    public final <T extends InterfaceC21006j> T m27774r2(T t9) {
        InterfaceC4280i.c cVarMo6438g = t9.mo6438g();
        if (cVarMo6438g != t9) {
            InterfaceC4280i.c cVar = t9 instanceof InterfaceC4280i.c ? (InterfaceC4280i.c) t9 : null;
            InterfaceC4280i.c cVar2 = cVar != null ? cVar.f14553e : null;
            if (cVarMo6438g != this.f14549a || !C19981l.m26521c(cVar2, this)) {
                throw new IllegalStateException("Cannot delegate to an already delegated node");
            }
        } else {
            if (cVarMo6438g.f14548H) {
                C20115a.m26657b("Cannot delegate to an already attached node");
            }
            cVarMo6438g.mo6444p2(this.f14549a);
            int i10 = this.f14551c;
            int iM27761f = C21003h0.m27761f(cVarMo6438g);
            cVarMo6438g.f14551c = iM27761f;
            int i11 = this.f14551c;
            int i12 = iM27761f & 2;
            if (i12 != 0 && (i11 & 2) != 0 && !(this instanceof InterfaceC20950B)) {
                C20115a.m26657b("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + cVarMo6438g);
            }
            cVarMo6438g.f14554f = this.f68456M;
            this.f68456M = cVarMo6438g;
            cVarMo6438g.f14553e = this;
            m27776t2(iM27761f | this.f14551c, false);
            if (this.f14548H) {
                if (i12 == 0 || (i10 & 2) != 0) {
                    mo6445q2(this.f14556h);
                } else {
                    C20991b0 c20991b0 = C21008k.m27770g(this).f68163i0;
                    this.f14549a.mo6445q2(null);
                    c20991b0.m27711g();
                }
                cVarMo6438g.mo6439h2();
                cVarMo6438g.mo6442n2();
                if (!cVarMo6438g.f14548H) {
                    C20115a.m26657b("autoInvalidateInsertedNode called on unattached node");
                }
                C21003h0.m27756a(cVarMo6438g, -1, 1);
            }
        }
        return t9;
    }

    /* JADX INFO: renamed from: s2 */
    public final void m27775s2(InterfaceC21006j interfaceC21006j) {
        InterfaceC4280i.c cVar = null;
        for (InterfaceC4280i.c cVar2 = this.f68456M; cVar2 != null; cVar2 = cVar2.f14554f) {
            if (cVar2 == interfaceC21006j) {
                boolean z10 = cVar2.f14548H;
                if (z10) {
                    C1180G<Object> c1180g = C21003h0.f68454a;
                    if (!z10) {
                        C20115a.m26657b("autoInvalidateRemovedNode called on unattached node");
                    }
                    C21003h0.m27756a(cVar2, -1, 2);
                    cVar2.mo6443o2();
                    cVar2.mo6440i2();
                }
                cVar2.mo6444p2(cVar2);
                cVar2.f14552d = 0;
                if (cVar == null) {
                    this.f68456M = cVar2.f14554f;
                } else {
                    cVar.f14554f = cVar2.f14554f;
                }
                cVar2.f14554f = null;
                cVar2.f14553e = null;
                int i10 = this.f14551c;
                int iM27761f = C21003h0.m27761f(this);
                m27776t2(iM27761f, true);
                if (this.f14548H && (i10 & 2) != 0 && (iM27761f & 2) == 0) {
                    C20991b0 c20991b0 = C21008k.m27770g(this).f68163i0;
                    this.f14549a.mo6445q2(null);
                    c20991b0.m27711g();
                    return;
                }
                return;
            }
            cVar = cVar2;
        }
        throw new IllegalStateException(("Could not find delegate: " + interfaceC21006j).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r2v2, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX INFO: renamed from: t2 */
    public final void m27776t2(int i10, boolean z10) {
        InterfaceC4280i.c cVar;
        int i11 = this.f14551c;
        this.f14551c = i10;
        if (i11 != i10) {
            InterfaceC4280i.c cVar2 = this.f14549a;
            if (cVar2 == this) {
                this.f14552d = i10;
            }
            boolean z11 = this.f14548H;
            ?? r10 = this;
            if (z11) {
                while (r10 != 0) {
                    i10 |= r10.f14551c;
                    r10.f14551c = i10;
                    if (r10 == cVar2) {
                        break;
                    } else {
                        r10 = r10.f14553e;
                    }
                }
                if (z10 && r10 == cVar2) {
                    i10 = C21003h0.m27761f(cVar2);
                    cVar2.f14551c = i10;
                }
                int i12 = i10 | ((r10 == 0 || (cVar = r10.f14554f) == null) ? 0 : cVar.f14552d);
                for (?? r11 = r10; r11 != 0; r11 = r11.f14553e) {
                    i12 |= r11.f14551c;
                    r11.f14552d = i12;
                }
            }
        }
    }
}
