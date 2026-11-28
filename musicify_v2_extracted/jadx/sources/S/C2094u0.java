package S;

import kotlin.Metadata;

/* JADX INFO: renamed from: S.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/u0;", "Lo1/Y;", "LS/v0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C2094u0 extends p291o1.Y<C2096v0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC2088r0 f18855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18856b = true;

    public C2094u0(EnumC2088r0 enumC2088r0, p1.G0.a aVar) {
        this.f18855a = enumC2088r0;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        C2096v0 c2096v0 = new C2096v0();
        c2096v0.f18860L = this.f18855a;
        c2096v0.f18861M = this.f18856b;
        return c2096v0;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        C2096v0 c2096v0 = (C2096v0) cVar;
        c2096v0.f18860L = this.f18855a;
        c2096v0.f18861M = this.f18856b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C2094u0 c2094u0 = obj instanceof C2094u0 ? (C2094u0) obj : null;
        return c2094u0 != null && this.f18855a == c2094u0.f18855a && this.f18856b == c2094u0.f18856b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f18856b) + (this.f18855a.hashCode() * 31);
    }
}
