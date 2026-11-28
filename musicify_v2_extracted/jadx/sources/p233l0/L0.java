package p233l0;

import F9.j;
import K.p1;
import Nj.InterfaceC1721r0;
import Nj.J0;
import O.D0;
import O0.i;
import V0.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p153h0.o;
import p153h0.p;
import p251m0.q;
import p291o1.C5571k;
import p291o1.Y;
import p311p0.InterfaceC5635s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Ll0/L0;", "Lo1/Y;", "Ll0/P0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class L0 extends Y<P0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f63057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f63058b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l1 f63059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m1 f63060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q f63061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i0 f63062f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f63063g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p1 f63064h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final D0 f63065j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p153h0.q f63066k;
    public final InterfaceC5635s l;

    public L0(boolean z10, boolean z11, l1 l1Var, m1 m1Var, q qVar, i0 i0Var, boolean z12, p1 p1Var, D0 d10, p153h0.q qVar2, InterfaceC5635s interfaceC5635s) {
        this.f63057a = z10;
        this.f63058b = z11;
        this.f63059c = l1Var;
        this.f63060d = m1Var;
        this.f63061e = qVar;
        this.f63062f = i0Var;
        this.f63063g = z12;
        this.f63064h = p1Var;
        this.f63065j = d10;
        this.f63066k = qVar2;
        this.l = interfaceC5635s;
    }

    @Override // p291o1.Y
    public final i.c a() {
        return new P0(this.f63057a, this.f63058b, this.f63059c, this.f63060d, this.f63061e, this.f63062f, this.f63063g, this.f63064h, this.f63065j, this.f63066k, this.l);
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        InterfaceC1721r0 andSet;
        P0 p8 = (P0) cVar;
        boolean zU2 = p8.u2();
        boolean z10 = p8.f63076Q;
        m1 m1Var = p8.f63079V;
        l1 l1Var = p8.f63078U;
        q qVar = p8.f63080W;
        p1 p1Var = p8.f63083Z;
        boolean z11 = this.f63057a;
        p8.f63076Q = z11;
        boolean z12 = this.f63058b;
        p8.f63077T = z12;
        l1 l1Var2 = this.f63059c;
        p8.f63078U = l1Var2;
        m1 m1Var2 = this.f63060d;
        p8.f63079V = m1Var2;
        q qVar2 = this.f63061e;
        p8.f63080W = qVar2;
        p8.f63081X = this.f63062f;
        p8.f63082Y = this.f63063g;
        p1 p1Var2 = this.f63064h;
        p8.f63083Z = p1Var2;
        p8.f63084a0 = this.f63065j;
        p153h0.q qVar3 = this.f63066k;
        p8.f63085b0 = qVar3;
        p8.f63086c0 = this.l;
        p8.f63093j0.u2(m1Var2, qVar2, l1Var2, z11 || z12);
        o oVar = p8.f63094k0;
        oVar.f58998Q.f59005a = null;
        oVar.f58998Q = qVar3;
        qVar3.f59005a = oVar;
        qVar3.f59006b = oVar.f14366H ? p.Attached : p.Detached;
        if (!p8.u2()) {
            J0 j10 = p8.f63088e0;
            if (j10 != null) {
                j10.a(null);
            }
            p8.f63088e0 = null;
            D d10 = p8.f63087d0;
            if (d10 != null && (andSet = d10.f63024b.getAndSet(null)) != null) {
                andSet.a(null);
            }
        } else if (!z10 || !l.c(m1Var, m1Var2) || !zU2) {
            p8.v2();
        }
        if (l.c(m1Var, m1Var2) && l.c(l1Var, l1Var2) && l.c(qVar, qVar2) && l.c(p1Var, p1Var2)) {
            return;
        }
        C5571k.g(p8).P();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L0)) {
            return false;
        }
        L0 l10 = (L0) obj;
        return this.f63057a == l10.f63057a && this.f63058b == l10.f63058b && l.c(this.f63059c, l10.f63059c) && l.c(this.f63060d, l10.f63060d) && l.c(this.f63061e, l10.f63061e) && l.c(this.f63062f, l10.f63062f) && this.f63063g == l10.f63063g && l.c(this.f63064h, l10.f63064h) && this.f63065j == l10.f63065j && l.c(this.f63066k, l10.f63066k) && l.c(this.l, l10.l);
    }

    public final int hashCode() {
        int iHashCode = (this.f63066k.hashCode() + ((this.f63065j.hashCode() + ((this.f63064h.hashCode() + j.b((this.f63062f.hashCode() + ((this.f63061e.hashCode() + ((this.f63060d.hashCode() + ((this.f63059c.hashCode() + j.b(Boolean.hashCode(this.f63057a) * 31, 31, this.f63058b)) * 31)) * 31)) * 31)) * 31, 31, this.f63063g)) * 31)) * 31)) * 31;
        InterfaceC5635s interfaceC5635s = this.l;
        return iHashCode + (interfaceC5635s == null ? 0 : interfaceC5635s.hashCode());
    }

    public final String toString() {
        return "TextFieldCoreModifier(isFocused=" + this.f63057a + ", isDragHovered=" + this.f63058b + ", textLayoutState=" + this.f63059c + ", textFieldState=" + this.f63060d + ", textFieldSelectionState=" + this.f63061e + ", cursorBrush=" + this.f63062f + ", writeable=" + this.f63063g + ", scrollState=" + this.f63064h + ", orientation=" + this.f63065j + ", toolbarRequester=" + this.f63066k + ", platformSelectionBehaviors=" + this.l + ')';
    }
}
