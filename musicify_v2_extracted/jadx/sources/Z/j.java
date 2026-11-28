package Z;

import K.I0;
import kotlin.Metadata;
import kotlin.Unit;
import p291o1.C5571k;
import p291o1.Y;
import p447w1.C6557l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LZ/j;", "Lo1/Y;", "LZ/l;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class j extends Y<l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p487y1.a f27489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q.k f27490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I0 f27491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f27492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C6557l f27493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p308oi.a<Unit> f27494f;

    public j() {
        throw null;
    }

    public j(p487y1.a aVar, Q.k kVar, I0 i10, boolean z10, C6557l c6557l, p308oi.a aVar2) {
        this.f27489a = aVar;
        this.f27490b = kVar;
        this.f27491c = i10;
        this.f27492d = z10;
        this.f27493e = c6557l;
        this.f27494f = aVar2;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        l lVar = new l(this.f27490b, this.f27491c, false, this.f27492d, null, this.f27493e, this.f27494f);
        lVar.f27497p0 = this.f27489a;
        return lVar;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        l lVar = (l) cVar;
        p487y1.a aVar = lVar.f27497p0;
        p487y1.a aVar2 = this.f27489a;
        if (aVar != aVar2) {
            lVar.f27497p0 = aVar2;
            C5571k.g(lVar).Q();
        }
        lVar.F2(this.f27490b, this.f27491c, false, this.f27492d, null, this.f27493e, this.f27494f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        return this.f27489a == jVar.f27489a && kotlin.jvm.internal.l.c(this.f27490b, jVar.f27490b) && kotlin.jvm.internal.l.c(this.f27491c, jVar.f27491c) && this.f27492d == jVar.f27492d && kotlin.jvm.internal.l.c(this.f27493e, jVar.f27493e) && this.f27494f == jVar.f27494f;
    }

    public final int hashCode() {
        int iHashCode = this.f27489a.hashCode() * 31;
        Q.k kVar = this.f27490b;
        int iHashCode2 = (iHashCode + (kVar != null ? kVar.hashCode() : 0)) * 31;
        I0 i10 = this.f27491c;
        int iB = F9.j.b(F9.j.b((iHashCode2 + (i10 != null ? i10.hashCode() : 0)) * 31, 31, false), 31, this.f27492d);
        C6557l c6557l = this.f27493e;
        return this.f27494f.hashCode() + ((iB + (c6557l != null ? Integer.hashCode(c6557l.f80145a) : 0)) * 31);
    }
}
