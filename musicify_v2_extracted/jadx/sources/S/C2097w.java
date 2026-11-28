package S;

/* JADX INFO: renamed from: S.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2097w implements InterfaceC2095v, InterfaceC2084p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p252m1.N0 f18864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f18865b;

    public C2097w(p252m1.N0 n10, long j10) {
        this.f18864a = n10;
        this.f18865b = j10;
    }

    @Override // S.InterfaceC2084p
    public final O0.i a(O0.i iVar, O0.e eVar) {
        return iVar.d1(new C2066h(eVar, false, p312p1.G0.f67799a));
    }

    @Override // S.InterfaceC2095v
    public final long c() {
        return this.f18865b;
    }

    @Override // S.InterfaceC2095v
    public final float d() {
        long j10 = this.f18865b;
        if (!O1.a.d(j10)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.f18864a.q1(O1.a.h(j10));
    }

    @Override // S.InterfaceC2095v
    public final float e() {
        long j10 = this.f18865b;
        if (!O1.a.c(j10)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.f18864a.q1(O1.a.g(j10));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2097w)) {
            return false;
        }
        C2097w c2097w = (C2097w) obj;
        return kotlin.jvm.internal.l.c(this.f18864a, c2097w.f18864a) && O1.a.b(this.f18865b, c2097w.f18865b);
    }

    public final int hashCode() {
        return Long.hashCode(this.f18865b) + (this.f18864a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.f18864a + ", constraints=" + ((Object) O1.a.k(this.f18865b)) + ')';
    }
}
