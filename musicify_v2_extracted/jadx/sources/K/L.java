package K;

import J3.C1358q;
import kotlin.Metadata;
import p291o1.C5571k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LK/L;", "Lo1/Y;", "LK/K;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class L extends p291o1.Y<K> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V0.i0 f9480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final V0.f0 f9481c;

    public L(float f10, V0.i0 i0Var, V0.f0 f0Var) {
        this.f9479a = f10;
        this.f9480b = i0Var;
        this.f9481c = f0Var;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        return new K(this.f9479a, this.f9480b, this.f9481c);
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        K k10 = (K) cVar;
        float f10 = k10.f9473T;
        float f11 = this.f9479a;
        boolean zE = O1.f.e(f10, f11);
        S0.c cVar2 = k10.f9476W;
        if (!zE) {
            k10.f9473T = f11;
            cVar2.W0();
        }
        V0.i0 i0Var = k10.f9474U;
        V0.i0 i0Var2 = this.f9480b;
        if (!kotlin.jvm.internal.l.c(i0Var, i0Var2)) {
            k10.f9474U = i0Var2;
            cVar2.W0();
        }
        V0.f0 f0Var = k10.f9475V;
        V0.f0 f0Var2 = this.f9481c;
        if (kotlin.jvm.internal.l.c(f0Var, f0Var2)) {
            return;
        }
        k10.f9475V = f0Var2;
        cVar2.W0();
        C5571k.g(k10).Q();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l = (L) obj;
        return O1.f.e(this.f9479a, l.f9479a) && kotlin.jvm.internal.l.c(this.f9480b, l.f9480b) && kotlin.jvm.internal.l.c(this.f9481c, l.f9481c);
    }

    public final int hashCode() {
        return this.f9481c.hashCode() + ((this.f9480b.hashCode() + (Float.hashCode(this.f9479a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BorderModifierNodeElement(width=");
        C1358q.e(this.f9479a, ", brush=", sb2);
        sb2.append(this.f9480b);
        sb2.append(", shape=");
        sb2.append(this.f9481c);
        sb2.append(')');
        return sb2.toString();
    }
}
