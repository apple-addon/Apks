package Z;

import K.I0;
import kotlin.Metadata;
import kotlin.Unit;
import p291o1.C5571k;
import p291o1.Y;
import p447w1.C6557l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LZ/a;", "Lo1/Y;", "LZ/d;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class a extends Y<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q.k f27461b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I0 f27462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f27463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f27464e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C6557l f27465f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p308oi.a<Unit> f27466g;

    public a() {
        throw null;
    }

    public a(boolean z10, Q.k kVar, I0 i10, boolean z11, boolean z12, C6557l c6557l, p308oi.a aVar) {
        this.f27460a = z10;
        this.f27461b = kVar;
        this.f27462c = i10;
        this.f27463d = z11;
        this.f27464e = z12;
        this.f27465f = c6557l;
        this.f27466g = aVar;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        d dVar = new d(this.f27461b, this.f27462c, this.f27463d, this.f27464e, null, this.f27465f, this.f27466g);
        dVar.f27472p0 = this.f27460a;
        return dVar;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        d dVar = (d) cVar;
        boolean z10 = dVar.f27472p0;
        boolean z11 = this.f27460a;
        if (z10 != z11) {
            dVar.f27472p0 = z11;
            C5571k.g(dVar).Q();
        }
        dVar.F2(this.f27461b, this.f27462c, this.f27463d, this.f27464e, null, this.f27465f, this.f27466g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f27460a == aVar.f27460a && kotlin.jvm.internal.l.c(this.f27461b, aVar.f27461b) && kotlin.jvm.internal.l.c(this.f27462c, aVar.f27462c) && this.f27463d == aVar.f27463d && this.f27464e == aVar.f27464e && kotlin.jvm.internal.l.c(this.f27465f, aVar.f27465f) && this.f27466g == aVar.f27466g;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f27460a) * 31;
        Q.k kVar = this.f27461b;
        int iHashCode2 = (iHashCode + (kVar != null ? kVar.hashCode() : 0)) * 31;
        I0 i10 = this.f27462c;
        int iB = F9.j.b(F9.j.b((iHashCode2 + (i10 != null ? i10.hashCode() : 0)) * 31, 31, this.f27463d), 31, this.f27464e);
        C6557l c6557l = this.f27465f;
        return this.f27466g.hashCode() + ((iB + (c6557l != null ? Integer.hashCode(c6557l.f80145a) : 0)) * 31);
    }
}
