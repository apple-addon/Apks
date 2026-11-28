package Z;

import kotlin.Metadata;
import kotlin.Unit;
import p291o1.C5571k;
import p291o1.Y;
import p447w1.C6557l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LZ/e;", "Lo1/Y;", "LZ/i;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class e extends Y<i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q.k f27474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f27475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f27476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C6557l f27477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p308oi.l<Boolean, Unit> f27478f;

    public e() {
        throw null;
    }

    public e(boolean z10, Q.k kVar, boolean z11, boolean z12, C6557l c6557l, p308oi.l lVar) {
        this.f27473a = z10;
        this.f27474b = kVar;
        this.f27475c = z11;
        this.f27476d = z12;
        this.f27477e = c6557l;
        this.f27478f = lVar;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        return new i(this.f27473a, this.f27474b, this.f27475c, this.f27476d, this.f27477e, this.f27478f);
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        i iVar = (i) cVar;
        boolean z10 = iVar.f27486p0;
        boolean z11 = this.f27473a;
        if (z10 != z11) {
            iVar.f27486p0 = z11;
            C5571k.g(iVar).Q();
        }
        iVar.f27487q0 = this.f27478f;
        iVar.F2(this.f27474b, null, this.f27475c, this.f27476d, null, this.f27477e, iVar.f27488r0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f27473a == eVar.f27473a && kotlin.jvm.internal.l.c(this.f27474b, eVar.f27474b) && this.f27475c == eVar.f27475c && this.f27476d == eVar.f27476d && kotlin.jvm.internal.l.c(this.f27477e, eVar.f27477e) && this.f27478f == eVar.f27478f;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f27473a) * 31;
        Q.k kVar = this.f27474b;
        int iB = F9.j.b(F9.j.b((iHashCode + (kVar != null ? kVar.hashCode() : 0)) * 961, 31, this.f27475c), 31, this.f27476d);
        C6557l c6557l = this.f27477e;
        return this.f27478f.hashCode() + ((iB + (c6557l != null ? Integer.hashCode(c6557l.f80145a) : 0)) * 31);
    }
}
