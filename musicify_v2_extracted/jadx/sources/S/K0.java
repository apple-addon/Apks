package S;

import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/K0;", "Lo1/Y;", "LS/Q0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class K0 extends p291o1.Y<Q0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f18604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f18605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f18606c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f18607d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f18608e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p308oi.l<p312p1.I0, Unit> f18609f;

    public K0() {
        throw null;
    }

    public K0(float f10, float f11, float f12, float f13, p308oi.l lVar) {
        this.f18604a = f10;
        this.f18605b = f11;
        this.f18606c = f12;
        this.f18607d = f13;
        boolean z10 = true;
        this.f18608e = true;
        this.f18609f = lVar;
        boolean z11 = (f10 >= 0.0f || Float.isNaN(f10)) & (f11 >= 0.0f || Float.isNaN(f11)) & (f12 >= 0.0f || Float.isNaN(f12));
        if (f13 < 0.0f && !Float.isNaN(f13)) {
            z10 = false;
        }
        if (!z11 || !z10) {
            T.a.a("Padding must be non-negative");
        }
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        Q0 q2 = new Q0();
        q2.f18654L = this.f18604a;
        q2.f18655M = this.f18605b;
        q2.f18656Q = this.f18606c;
        q2.f18657T = this.f18607d;
        q2.f18658U = this.f18608e;
        return q2;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        Q0 q2 = (Q0) cVar;
        q2.f18654L = this.f18604a;
        q2.f18655M = this.f18605b;
        q2.f18656Q = this.f18606c;
        q2.f18657T = this.f18607d;
        q2.f18658U = this.f18608e;
    }

    public final boolean equals(Object obj) {
        K0 k10 = obj instanceof K0 ? (K0) obj : null;
        return k10 != null && O1.f.e(this.f18604a, k10.f18604a) && O1.f.e(this.f18605b, k10.f18605b) && O1.f.e(this.f18606c, k10.f18606c) && O1.f.e(this.f18607d, k10.f18607d) && this.f18608e == k10.f18608e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f18608e) + F9.g.b(this.f18607d, F9.g.b(this.f18606c, F9.g.b(this.f18605b, Float.hashCode(this.f18604a) * 31, 31), 31), 31);
    }
}
