package p446w0;

import F9.g;
import F9.j;
import J3.C1358q;
import Nj.C1699g;
import Nj.J0;
import O0.i;
import O1.f;
import Q.k;
import V0.f0;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p291o1.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lw0/S1;", "Lo1/Y;", "Lw0/T1;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class S1 extends Y<T1> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f78565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f78566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f78567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C6510u5 f78568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f0 f78569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f78570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f78571g;

    public S1(boolean z10, boolean z11, k kVar, C6510u5 c6510u5, f0 f0Var, float f10, float f11) {
        this.f78565a = z10;
        this.f78566b = z11;
        this.f78567c = kVar;
        this.f78568d = c6510u5;
        this.f78569e = f0Var;
        this.f78570f = f10;
        this.f78571g = f11;
    }

    @Override // p291o1.Y
    public final i.c a() {
        return new T1(this.f78565a, this.f78566b, this.f78567c, this.f78568d, this.f78569e, this.f78570f, this.f78571g);
    }

    @Override // p291o1.Y
    public final void c(i.c cVar) {
        boolean z10;
        T1 t9 = (T1) cVar;
        boolean z11 = t9.f78587Q;
        boolean z12 = this.f78565a;
        boolean z13 = true;
        if (z11 != z12) {
            t9.f78587Q = z12;
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z14 = t9.f78588T;
        boolean z15 = this.f78566b;
        if (z14 != z15) {
            t9.f78588T = z15;
            z10 = true;
        }
        k kVar = t9.f78589U;
        k kVar2 = this.f78567c;
        if (kVar != kVar2) {
            t9.f78589U = kVar2;
            J0 j10 = t9.f78593Y;
            if (j10 != null) {
                j10.a(null);
            }
            t9.f78593Y = C1699g.c(t9.f2(), null, null, new V1(t9, null), 3);
        }
        C6510u5 c6510u5 = t9.f78594Z;
        C6510u5 c6510u6 = this.f78568d;
        if (!l.c(c6510u5, c6510u6)) {
            t9.f78594Z = c6510u6;
            z10 = true;
        }
        f0 f0Var = t9.f78596b0;
        f0 f0Var2 = this.f78569e;
        if (!l.c(f0Var, f0Var2)) {
            if (!l.c(t9.f78596b0, f0Var2)) {
                t9.f78596b0 = f0Var2;
                t9.f78598d0.W0();
            }
            z10 = true;
        }
        float f10 = t9.f78590V;
        float f11 = this.f78570f;
        if (!f.e(f10, f11)) {
            t9.f78590V = f11;
            z10 = true;
        }
        float f12 = t9.f78591W;
        float f13 = this.f78571g;
        if (f.e(f12, f13)) {
            z13 = z10;
        } else {
            t9.f78591W = f13;
        }
        if (z13) {
            t9.v2();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S1)) {
            return false;
        }
        S1 s10 = (S1) obj;
        return this.f78565a == s10.f78565a && this.f78566b == s10.f78566b && l.c(this.f78567c, s10.f78567c) && l.c(this.f78568d, s10.f78568d) && l.c(this.f78569e, s10.f78569e) && f.e(this.f78570f, s10.f78570f) && f.e(this.f78571g, s10.f78571g);
    }

    public final int hashCode() {
        int iHashCode = (this.f78567c.hashCode() + j.b(Boolean.hashCode(this.f78565a) * 31, 31, this.f78566b)) * 31;
        C6510u5 c6510u5 = this.f78568d;
        int iHashCode2 = (iHashCode + (c6510u5 == null ? 0 : c6510u5.hashCode())) * 31;
        f0 f0Var = this.f78569e;
        return Float.hashCode(this.f78571g) + g.b(this.f78570f, (iHashCode2 + (f0Var != null ? f0Var.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IndicatorLineElement(enabled=");
        sb2.append(this.f78565a);
        sb2.append(", isError=");
        sb2.append(this.f78566b);
        sb2.append(", interactionSource=");
        sb2.append(this.f78567c);
        sb2.append(", colors=");
        sb2.append(this.f78568d);
        sb2.append(", textFieldShape=");
        sb2.append(this.f78569e);
        sb2.append(", focusedIndicatorLineThickness=");
        C1358q.e(this.f78570f, ", unfocusedIndicatorLineThickness=", sb2);
        sb2.append((Object) f.g(this.f78571g));
        sb2.append(')');
        return sb2.toString();
    }
}
