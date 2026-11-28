package K;

import kotlin.Metadata;

/* JADX INFO: renamed from: K.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LK/r0;", "Lo1/Y;", "LK/v0;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C1556r0 extends p291o1.Y<C1564v0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q.k f9785a;

    public C1556r0(Q.k kVar) {
        this.f9785a = kVar;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        C1564v0 c1564v0 = new C1564v0();
        c1564v0.f9816L = this.f9785a;
        return c1564v0;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        C1564v0 c1564v0 = (C1564v0) cVar;
        Q.k kVar = c1564v0.f9816L;
        Q.k kVar2 = this.f9785a;
        if (kotlin.jvm.internal.l.c(kVar, kVar2)) {
            return;
        }
        c1564v0.t2();
        c1564v0.f9816L = kVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1556r0) && kotlin.jvm.internal.l.c(((C1556r0) obj).f9785a, this.f9785a);
    }

    public final int hashCode() {
        return this.f9785a.hashCode() * 31;
    }
}
