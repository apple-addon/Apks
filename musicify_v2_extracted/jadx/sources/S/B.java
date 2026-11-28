package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B f18549a = new B();

    @Override // S.A
    public final O0.i a(float f10, boolean z10) {
        if (f10 <= 0.0d) {
            T.a.a("invalid weight; must be greater than zero");
        }
        if (f10 > Float.MAX_VALUE) {
            f10 = Float.MAX_VALUE;
        }
        return new C2100x0(f10, z10);
    }

    @Override // S.A
    public final O0.i b(O0.i iVar, O0.e.a aVar) {
        return iVar.d1(new C2058e0(aVar));
    }
}
