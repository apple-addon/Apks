package H;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q0 f5792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c1 f5793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final X f5794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V0 f5795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<Object, Object> f5797f;

    public f1() {
        this((Q0) null, (c1) null, (X) null, (V0) null, (LinkedHashMap) null, 127);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        return kotlin.jvm.internal.l.c(this.f5792a, f1Var.f5792a) && kotlin.jvm.internal.l.c(this.f5793b, f1Var.f5793b) && kotlin.jvm.internal.l.c(this.f5794c, f1Var.f5794c) && kotlin.jvm.internal.l.c(this.f5795d, f1Var.f5795d) && this.f5796e == f1Var.f5796e && kotlin.jvm.internal.l.c(this.f5797f, f1Var.f5797f);
    }

    public final int hashCode() {
        Q0 q2 = this.f5792a;
        int iHashCode = (q2 == null ? 0 : q2.hashCode()) * 31;
        c1 c1Var = this.f5793b;
        int iHashCode2 = (iHashCode + (c1Var == null ? 0 : c1Var.hashCode())) * 31;
        X x10 = this.f5794c;
        int iHashCode3 = (iHashCode2 + (x10 == null ? 0 : x10.hashCode())) * 31;
        V0 v9 = this.f5795d;
        return this.f5797f.hashCode() + F9.j.b((iHashCode3 + (v9 != null ? v9.hashCode() : 0)) * 961, 31, this.f5796e);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.f5792a + ", slide=" + this.f5793b + ", changeSize=" + this.f5794c + ", scale=" + this.f5795d + ", veil=null, hold=" + this.f5796e + ", effectsMap=" + this.f5797f + ')';
    }

    public f1(Q0 q2, c1 c1Var, X x10, V0 v9, boolean z10, Map map) {
        this.f5792a = q2;
        this.f5793b = c1Var;
        this.f5794c = x10;
        this.f5795d = v9;
        this.f5796e = z10;
        this.f5797f = map;
    }

    public /* synthetic */ f1(Q0 q2, c1 c1Var, X x10, V0 v9, LinkedHashMap linkedHashMap, int i10) {
        this((i10 & 1) != 0 ? null : q2, (i10 & 2) != 0 ? null : c1Var, (i10 & 4) != 0 ? null : x10, (i10 & 8) != 0 ? null : v9, (i10 & 32) == 0, (i10 & 64) != 0 ? p042bi.y.f36259a : linkedHashMap);
    }
}
