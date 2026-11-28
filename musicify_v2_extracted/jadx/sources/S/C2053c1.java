package S;

import p252m1.C5435b;

/* JADX INFO: renamed from: S.c1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2053c1 implements InterfaceC2050b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2053c1 f18727a = new C2053c1();

    @Override // S.InterfaceC2050b1
    public final O0.i a(O0.i iVar, float f10, boolean z10) {
        if (f10 <= 0.0d) {
            T.a.a("invalid weight; must be greater than zero");
        }
        if (f10 > Float.MAX_VALUE) {
            f10 = Float.MAX_VALUE;
        }
        return iVar.d1(new C2100x0(f10, z10));
    }

    @Override // S.InterfaceC2050b1
    public final O0.i b(O0.i iVar) {
        return iVar.d1(new D1(C5435b.f64951a));
    }
}
