package p233l0;

import F9.j;
import K.C1545l0;
import Nj.C1699g;
import Nj.J0;
import O0.i;
import Q.k;
import Qj.i0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p024b0.C2991b1;
import p031b7.C3063a;
import p173i1.O;
import p251m0.q;
import p291o1.C5571k;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Ll0/T0;", "Lo1/Y;", "Ll0/b1;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class T0 extends Y<b1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m1 f63108a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l1 f63109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f63110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2991b1 f63111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f63112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p024b0.T0 f63113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f63114g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k f63115h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f63116j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i0<Unit> f63117k;

    public T0(m1 m1Var, l1 l1Var, q qVar, C2991b1 c2991b1, boolean z10, p024b0.T0 t9, boolean z11, k kVar, boolean z12, i0 i0Var) {
        this.f63108a = m1Var;
        this.f63109b = l1Var;
        this.f63110c = qVar;
        this.f63111d = c2991b1;
        this.f63112e = z10;
        this.f63113f = t9;
        this.f63114g = z11;
        this.f63115h = kVar;
        this.f63116j = z12;
        this.f63117k = i0Var;
    }

    @Override // p291o1.Y
    public final i.c a() {
        return new b1(this.f63108a, this.f63109b, this.f63110c, this.f63111d, this.f63112e, this.f63113f, this.f63114g, this.f63115h, this.f63116j, this.f63117k);
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        J0 j10;
        b1 b1Var = (b1) cVar;
        boolean z10 = b1Var.f63157W;
        m1 m1Var = b1Var.f63153Q;
        p024b0.T0 t9 = b1Var.f63158X;
        q qVar = b1Var.f63155U;
        k kVar = b1Var.f63160Z;
        boolean z11 = b1Var.f63161a0;
        i0<Unit> i0Var = b1Var.f63162b0;
        m1 m1Var2 = this.f63108a;
        b1Var.f63153Q = m1Var2;
        b1Var.f63154T = this.f63109b;
        q qVar2 = this.f63110c;
        b1Var.f63155U = qVar2;
        b1Var.f63156V = this.f63111d;
        boolean z12 = this.f63112e;
        b1Var.f63157W = z12;
        p024b0.T0 t10 = this.f63113f;
        b1Var.f63158X = t10;
        b1Var.f63159Y = this.f63114g;
        k kVar2 = this.f63115h;
        b1Var.f63160Z = kVar2;
        boolean z13 = this.f63116j;
        b1Var.f63161a0 = z13;
        i0<Unit> i0Var2 = this.f63117k;
        b1Var.f63162b0 = i0Var2;
        if (z12 != z10 || !l.c(m1Var2, m1Var) || !l.c(t10, t9) || !l.c(i0Var2, i0Var)) {
            if (z12 && (b1Var.w2() || b1Var.f63171k0 != null)) {
                b1Var.y2(false);
            } else if (!z12) {
                b1Var.u2();
            }
        }
        if (z12 != z10 || z12 != z10 || t10.a() != t9.a() || z13 != z11) {
            C5571k.g(b1Var).Q();
        }
        boolean zC = l.c(qVar2, qVar);
        O o10 = b1Var.f63164d0;
        if (!zC) {
            o10.M0();
            if (b1Var.f14366H) {
                qVar2.f64752n = b1Var.f63172l0;
                if (b1Var.w2() && (j10 = b1Var.f63168h0) != null) {
                    j10.a(null);
                    b1Var.f63168h0 = C1699g.c(b1Var.f2(), null, null, new f1(qVar2, null), 3);
                }
            }
            qVar2.f64751m = new C3063a(b1Var, 6);
        }
        boolean zC2 = l.c(kVar2, kVar);
        C1545l0 c1545l0 = b1Var.f63163c0;
        if (!zC2) {
            o10.M0();
            if (c1545l0.f14366H) {
                c1545l0.w2(kVar2);
            }
        }
        if (z12 != z10) {
            if (!z12) {
                b1Var.s2(c1545l0);
            } else {
                b1Var.r2(c1545l0);
                c1545l0.w2(kVar2);
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T0)) {
            return false;
        }
        T0 t9 = (T0) obj;
        return l.c(this.f63108a, t9.f63108a) && l.c(this.f63109b, t9.f63109b) && l.c(this.f63110c, t9.f63110c) && l.c(this.f63111d, t9.f63111d) && this.f63112e == t9.f63112e && l.c(this.f63113f, t9.f63113f) && this.f63114g == t9.f63114g && l.c(this.f63115h, t9.f63115h) && this.f63116j == t9.f63116j && l.c(this.f63117k, t9.f63117k);
    }

    public final int hashCode() {
        int iHashCode = (this.f63110c.hashCode() + ((this.f63109b.hashCode() + (this.f63108a.hashCode() * 31)) * 31)) * 31;
        C2991b1 c2991b1 = this.f63111d;
        int iB = j.b((this.f63115h.hashCode() + j.b((this.f63113f.hashCode() + j.b(j.b((iHashCode + (c2991b1 == null ? 0 : c2991b1.hashCode())) * 31, 31, this.f63112e), 31, false)) * 961, 31, this.f63114g)) * 31, 31, this.f63116j);
        i0<Unit> i0Var = this.f63117k;
        return iB + (i0Var != null ? i0Var.hashCode() : 0);
    }

    public final String toString() {
        return "TextFieldDecoratorModifier(textFieldState=" + this.f63108a + ", textLayoutState=" + this.f63109b + ", textFieldSelectionState=" + this.f63110c + ", filter=" + this.f63111d + ", enabled=" + this.f63112e + ", readOnly=false, keyboardOptions=" + this.f63113f + ", keyboardActionHandler=null, singleLine=" + this.f63114g + ", interactionSource=" + this.f63115h + ", isPassword=" + this.f63116j + ", stylusHandwritingTrigger=" + this.f63117k + ')';
    }
}
