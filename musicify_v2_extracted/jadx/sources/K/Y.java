package K;

import kotlin.Metadata;
import kotlin.Unit;
import p291o1.C5571k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LK/Y;", "Lo1/Y;", "LK/Z;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class Y extends p291o1.Y<Z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q.k f9559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I0 f9560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p308oi.a<Unit> f9563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p308oi.a<Unit> f9564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f9565g;

    public Y() {
        throw null;
    }

    public Y(Q.k kVar, I0 i10, boolean z10, boolean z11, p308oi.a aVar, p308oi.a aVar2) {
        this.f9559a = kVar;
        this.f9560b = i10;
        this.f9561c = z10;
        this.f9562d = z11;
        this.f9563e = aVar;
        this.f9564f = aVar2;
        this.f9565g = true;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        return new Z(this.f9563e, this.f9564f, this.f9565g, this.f9559a, this.f9560b, this.f9561c, this.f9562d);
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        p173i1.O o10;
        Z z10 = (Z) cVar;
        z10.f9567p0 = this.f9565g;
        boolean z11 = false;
        boolean z12 = z10.f9566o0 == null;
        p308oi.a<Unit> aVar = this.f9564f;
        if (z12 != (aVar == null)) {
            z10.x2();
            C5571k.g(z10).Q();
            z11 = true;
        }
        z10.f9566o0 = aVar;
        boolean z13 = z10.f9588X;
        boolean z14 = this.f9562d;
        boolean z15 = z13 != z14 ? true : z11;
        z10.F2(this.f9559a, this.f9560b, this.f9561c, z14, null, null, this.f9563e);
        if (!z15 || (o10 = z10.f9592b0) == null) {
            return;
        }
        o10.M0();
        Unit unit = Unit.f62964a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Y.class != obj.getClass()) {
            return false;
        }
        Y y10 = (Y) obj;
        return kotlin.jvm.internal.l.c(this.f9559a, y10.f9559a) && kotlin.jvm.internal.l.c(this.f9560b, y10.f9560b) && this.f9561c == y10.f9561c && this.f9562d == y10.f9562d && this.f9563e == y10.f9563e && this.f9564f == y10.f9564f && this.f9565g == y10.f9565g;
    }

    public final int hashCode() {
        Q.k kVar = this.f9559a;
        int iHashCode = (kVar != null ? kVar.hashCode() : 0) * 31;
        I0 i10 = this.f9560b;
        int iHashCode2 = (this.f9563e.hashCode() + F9.j.b(F9.j.b((iHashCode + (i10 != null ? i10.hashCode() : 0)) * 31, 31, this.f9561c), 29791, this.f9562d)) * 961;
        p308oi.a<Unit> aVar = this.f9564f;
        return Boolean.hashCode(this.f9565g) + ((iHashCode2 + (aVar != null ? aVar.hashCode() : 0)) * 961);
    }
}
