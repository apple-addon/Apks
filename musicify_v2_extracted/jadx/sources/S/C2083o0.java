package S;

import kotlin.Metadata;

/* JADX INFO: renamed from: S.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"LS/o0;", "Lo1/Y;", "LS/p0;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class C2083o0 extends p291o1.Y<C2085p0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnumC2088r0 f18828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18829b = true;

    public C2083o0(EnumC2088r0 enumC2088r0, p1.G0.a aVar) {
        this.f18828a = enumC2088r0;
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        C2085p0 c2085p0 = new C2085p0();
        c2085p0.f18832L = this.f18828a;
        c2085p0.f18833M = this.f18829b;
        return c2085p0;
    }

    @Override // p291o1.Y
    public final void c(O0.i.c cVar) {
        C2085p0 c2085p0 = (C2085p0) cVar;
        c2085p0.f18832L = this.f18828a;
        c2085p0.f18833M = this.f18829b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C2083o0 c2083o0 = obj instanceof C2083o0 ? (C2083o0) obj : null;
        return c2083o0 != null && this.f18828a == c2083o0.f18828a && this.f18829b == c2083o0.f18829b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f18829b) + (this.f18828a.hashCode() * 31);
    }
}
