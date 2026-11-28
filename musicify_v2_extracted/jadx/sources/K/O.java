package K;

import kotlin.Metadata;
import kotlin.Unit;
import p447w1.C6557l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LK/O;", "Lo1/Y;", "LK/V;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class O extends p291o1.Y<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q.k f9510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I0 f9511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f9514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C6557l f9515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p308oi.a<Unit> f9516g;

    public O() {
        throw null;
    }

    public O(Q.k kVar, I0 i10, boolean z10, boolean z11, String str, C6557l c6557l, p308oi.a aVar) {
        this.f9510a = kVar;
        this.f9511b = i10;
        this.f9512c = z10;
        this.f9513d = z11;
        this.f9514e = str;
        this.f9515f = c6557l;
        this.f9516g = aVar;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        return new V(this.f9510a, this.f9511b, this.f9512c, this.f9513d, this.f9514e, this.f9515f, this.f9516g);
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        ((V) cVar).F2(this.f9510a, this.f9511b, this.f9512c, this.f9513d, this.f9514e, this.f9515f, this.f9516g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || O.class != obj.getClass()) {
            return false;
        }
        O o10 = (O) obj;
        return kotlin.jvm.internal.l.c(this.f9510a, o10.f9510a) && kotlin.jvm.internal.l.c(this.f9511b, o10.f9511b) && this.f9512c == o10.f9512c && this.f9513d == o10.f9513d && kotlin.jvm.internal.l.c(this.f9514e, o10.f9514e) && kotlin.jvm.internal.l.c(this.f9515f, o10.f9515f) && this.f9516g == o10.f9516g;
    }

    public final int hashCode() {
        Q.k kVar = this.f9510a;
        int iHashCode = (kVar != null ? kVar.hashCode() : 0) * 31;
        I0 i10 = this.f9511b;
        int iB = F9.j.b(F9.j.b((iHashCode + (i10 != null ? i10.hashCode() : 0)) * 31, 31, this.f9512c), 31, this.f9513d);
        String str = this.f9514e;
        int iHashCode2 = (iB + (str != null ? str.hashCode() : 0)) * 31;
        C6557l c6557l = this.f9515f;
        return this.f9516g.hashCode() + ((iHashCode2 + (c6557l != null ? Integer.hashCode(c6557l.f80145a) : 0)) * 31);
    }
}
