package p290o0;

import D1.f;
import R.d;
import V0.C;
import java.util.List;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5472u;
import p252m1.Z;
import p291o1.AbstractC5558d0;
import p291o1.AbstractC5575m;
import p291o1.B;
import p291o1.H;
import p291o1.InterfaceC5584t;
import p291o1.L;
import p291o1.r;
import p308oi.l;
import p507z1.C7015c;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends AbstractC5575m implements B, r, InterfaceC5584t {

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public i f66368Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final o f66369T;

    public h() {
        throw null;
    }

    public h(C7015c c7015c, X x10, f.a aVar, l lVar, int i10, boolean z10, int i11, int i12, List list, l lVar2, i iVar, C c10) {
        this.f66368Q = iVar;
        o oVar = new o(c7015c, x10, aVar, lVar, i10, z10, i11, i12, list, lVar2, iVar, c10, null);
        r2(oVar);
        this.f66369T = oVar;
        if (this.f66368Q != null) {
            return;
        }
        d.b("Do not use SelectionCapableStaticTextModifier unless selectionController != null");
        throw new p020ai.h();
    }

    @Override // O0.i.c
    public final boolean g2() {
        return false;
    }

    @Override // p291o1.B
    public final int h(L l, InterfaceC5472u interfaceC5472u, int i10) {
        return this.f66369T.h(l, interfaceC5472u, i10);
    }

    @Override // p291o1.r
    public final void i(H h3) throws Throwable {
        this.f66369T.i(h3);
    }

    @Override // p291o1.B
    public final int k(L l, InterfaceC5472u interfaceC5472u, int i10) {
        return this.f66369T.k(l, interfaceC5472u, i10);
    }

    @Override // p291o1.InterfaceC5584t
    public final void m(AbstractC5558d0 abstractC5558d0) {
        i iVar = this.f66368Q;
        if (iVar != null) {
            iVar.f66373d = m.a(iVar.f66373d, abstractC5558d0, null, 2);
            iVar.f66371b.f();
        }
    }

    @Override // p291o1.B
    public final int n(L l, InterfaceC5472u interfaceC5472u, int i10) {
        return this.f66369T.n(l, interfaceC5472u, i10);
    }

    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, Z z10, long j10) {
        return this.f66369T.o(interfaceC5440d0, z10, j10);
    }

    @Override // p291o1.B
    public final int s(L l, InterfaceC5472u interfaceC5472u, int i10) {
        return this.f66369T.s(l, interfaceC5472u, i10);
    }
}
