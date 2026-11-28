package p291o1;

import F.G;
import O0.i;
import kotlin.jvm.internal.l;
import p234l1.a;

/* JADX INFO: renamed from: o1.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5575m extends i.c {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final int f66781L = C5566h0.e(this);

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public i.c f66782M;

    @Override // O0.i.c
    public final void h2() {
        super.h2();
        for (i.c cVar = this.f66782M; cVar != null; cVar = cVar.f14372f) {
            cVar.q2(this.f14374h);
            if (!cVar.f14366H) {
                cVar.h2();
            }
        }
    }

    @Override // O0.i.c
    public final void i2() {
        for (i.c cVar = this.f66782M; cVar != null; cVar = cVar.f14372f) {
            cVar.i2();
        }
        super.i2();
    }

    @Override // O0.i.c
    public final void m2() {
        super.m2();
        for (i.c cVar = this.f66782M; cVar != null; cVar = cVar.f14372f) {
            cVar.m2();
        }
    }

    @Override // O0.i.c
    public final void n2() {
        for (i.c cVar = this.f66782M; cVar != null; cVar = cVar.f14372f) {
            cVar.n2();
        }
        super.n2();
    }

    @Override // O0.i.c
    public final void o2() {
        super.o2();
        for (i.c cVar = this.f66782M; cVar != null; cVar = cVar.f14372f) {
            cVar.o2();
        }
    }

    @Override // O0.i.c
    public final void p2(i.c cVar) {
        this.f14367a = cVar;
        for (i.c cVar2 = this.f66782M; cVar2 != null; cVar2 = cVar2.f14372f) {
            cVar2.p2(cVar);
        }
    }

    @Override // O0.i.c
    public final void q2(AbstractC5558d0 abstractC5558d0) {
        this.f14374h = abstractC5558d0;
        for (i.c cVar = this.f66782M; cVar != null; cVar = cVar.f14372f) {
            cVar.q2(abstractC5558d0);
        }
    }

    public final <T extends InterfaceC5569j> T r2(T t9) {
        i.c cVarG = t9.g();
        if (cVarG != t9) {
            i.c cVar = t9 instanceof i.c ? (i.c) t9 : null;
            i.c cVar2 = cVar != null ? cVar.f14371e : null;
            if (cVarG != this.f14367a || !l.c(cVar2, this)) {
                throw new IllegalStateException("Cannot delegate to an already delegated node");
            }
        } else {
            if (cVarG.f14366H) {
                a.b("Cannot delegate to an already attached node");
            }
            cVarG.p2(this.f14367a);
            int i10 = this.f14369c;
            int iF = C5566h0.f(cVarG);
            cVarG.f14369c = iF;
            int i11 = this.f14369c;
            int i12 = iF & 2;
            if (i12 != 0 && (i11 & 2) != 0 && !(this instanceof B)) {
                a.b("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + cVarG);
            }
            cVarG.f14372f = this.f66782M;
            this.f66782M = cVarG;
            cVarG.f14371e = this;
            t2(iF | this.f14369c, false);
            if (this.f14366H) {
                if (i12 == 0 || (i10 & 2) != 0) {
                    q2(this.f14374h);
                } else {
                    C5554b0 c5554b0 = C5571k.g(this).f66494i0;
                    this.f14367a.q2(null);
                    c5554b0.g();
                }
                cVarG.h2();
                cVarG.n2();
                if (!cVarG.f14366H) {
                    a.b("autoInvalidateInsertedNode called on unattached node");
                }
                C5566h0.a(cVarG, -1, 1);
            }
        }
        return t9;
    }

    public final void s2(InterfaceC5569j interfaceC5569j) {
        i.c cVar = null;
        for (i.c cVar2 = this.f66782M; cVar2 != null; cVar2 = cVar2.f14372f) {
            if (cVar2 == interfaceC5569j) {
                boolean z10 = cVar2.f14366H;
                if (z10) {
                    G<Object> g10 = C5566h0.f66780a;
                    if (!z10) {
                        a.b("autoInvalidateRemovedNode called on unattached node");
                    }
                    C5566h0.a(cVar2, -1, 2);
                    cVar2.o2();
                    cVar2.i2();
                }
                cVar2.p2(cVar2);
                cVar2.f14370d = 0;
                if (cVar == null) {
                    this.f66782M = cVar2.f14372f;
                } else {
                    cVar.f14372f = cVar2.f14372f;
                }
                cVar2.f14372f = null;
                cVar2.f14371e = null;
                int i10 = this.f14369c;
                int iF = C5566h0.f(this);
                t2(iF, true);
                if (this.f14366H && (i10 & 2) != 0 && (iF & 2) == 0) {
                    C5554b0 c5554b0 = C5571k.g(this).f66494i0;
                    this.f14367a.q2(null);
                    c5554b0.g();
                    return;
                }
                return;
            }
            cVar = cVar2;
        }
        throw new IllegalStateException(("Could not find delegate: " + interfaceC5569j).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r2v2, types: [O0.i$c] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final void t2(int i10, boolean z10) {
        i.c cVar;
        int i11 = this.f14369c;
        this.f14369c = i10;
        if (i11 != i10) {
            i.c cVar2 = this.f14367a;
            if (cVar2 == this) {
                this.f14370d = i10;
            }
            boolean z11 = this.f14366H;
            ?? r10 = this;
            if (z11) {
                while (r10 != 0) {
                    i10 |= r10.f14369c;
                    r10.f14369c = i10;
                    if (r10 == cVar2) {
                        break;
                    } else {
                        r10 = r10.f14371e;
                    }
                }
                if (z10 && r10 == cVar2) {
                    i10 = C5566h0.f(cVar2);
                    cVar2.f14369c = i10;
                }
                int i12 = i10 | ((r10 == 0 || (cVar = r10.f14372f) == null) ? 0 : cVar.f14370d);
                for (?? r11 = r10; r11 != 0; r11 = r11.f14371e) {
                    i12 |= r11.f14369c;
                    r11.f14370d = i12;
                }
            }
        }
    }
}
