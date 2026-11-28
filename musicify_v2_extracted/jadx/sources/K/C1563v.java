package K;

import V0.AbstractC2555v;
import V0.C2558y;
import kotlin.Metadata;
import p291o1.C5571k;
import p291o1.C5583s;

/* JADX INFO: renamed from: K.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LK/v;", "Lo1/Y;", "LK/y;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C1563v extends p291o1.Y<C1569y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC2555v f9813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f9814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final V0.f0 f9815d;

    public C1563v() {
        throw null;
    }

    public C1563v(long j10, V0.S s10, V0.f0 f0Var, p1.G0.a aVar, int i10) {
        j10 = (i10 & 1) != 0 ? C2558y.f23311i : j10;
        s10 = (i10 & 2) != 0 ? null : s10;
        this.f9812a = j10;
        this.f9813b = s10;
        this.f9814c = 1.0f;
        this.f9815d = f0Var;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        C1569y c1569y = new C1569y();
        c1569y.f9837L = this.f9812a;
        c1569y.f9838M = this.f9813b;
        c1569y.f9839Q = this.f9814c;
        c1569y.f9840T = this.f9815d;
        c1569y.f9841U = 9205357640488583168L;
        return c1569y;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        C1569y c1569y = (C1569y) cVar;
        c1569y.f9837L = this.f9812a;
        c1569y.f9838M = this.f9813b;
        c1569y.f9839Q = this.f9814c;
        V0.f0 f0Var = c1569y.f9840T;
        V0.f0 f0Var2 = this.f9815d;
        if (!kotlin.jvm.internal.l.c(f0Var, f0Var2)) {
            c1569y.f9840T = f0Var2;
            C5571k.g(c1569y).Q();
        }
        C5583s.a(c1569y);
    }

    public final boolean equals(Object obj) {
        C1563v c1563v = obj instanceof C1563v ? (C1563v) obj : null;
        return c1563v != null && C2558y.c(this.f9812a, c1563v.f9812a) && kotlin.jvm.internal.l.c(this.f9813b, c1563v.f9813b) && this.f9814c == c1563v.f9814c && kotlin.jvm.internal.l.c(this.f9815d, c1563v.f9815d);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        int iHashCode = Long.hashCode(this.f9812a) * 31;
        AbstractC2555v abstractC2555v = this.f9813b;
        return this.f9815d.hashCode() + F9.g.b(this.f9814c, (iHashCode + (abstractC2555v != null ? abstractC2555v.hashCode() : 0)) * 31, 31);
    }
}
