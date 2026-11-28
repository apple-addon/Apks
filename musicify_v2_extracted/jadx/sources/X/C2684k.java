package X;

import K.O0;
import O.D0;
import W.o0;
import W.r0;
import kotlin.Unit;
import p447w1.C6549d;

/* JADX INFO: renamed from: X.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2684k implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2677d f25313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f25314b;

    public C2684k(C2677d c2677d, boolean z10) {
        this.f25313a = c2677d;
        this.f25314b = z10;
    }

    @Override // W.o0
    public final int a() {
        C2677d c2677d = this.f25313a;
        return c2677d.n().f() + c2677d.n().d();
    }

    @Override // W.o0
    public final float b() {
        C2677d c2677d = this.f25313a;
        return X.a(c2677d.n(), c2677d.o());
    }

    @Override // W.o0
    public final C6549d c() {
        boolean z10 = this.f25314b;
        C2677d c2677d = this.f25313a;
        return z10 ? new C6549d(c2677d.o(), 1) : new C6549d(1, c2677d.o());
    }

    @Override // W.o0
    public final Object d(int i10, r0.a aVar) {
        C2677d c2677d = this.f25313a;
        c2677d.getClass();
        Object objA = c2677d.a(O0.Default, new V(c2677d, i10, null), aVar);
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        if (objA != aVar2) {
            objA = Unit.f62964a;
        }
        return objA == aVar2 ? objA : Unit.f62964a;
    }

    @Override // W.o0
    public final int e() {
        C2677d c2677d = this.f25313a;
        return (int) (c2677d.n().a() == D0.Vertical ? c2677d.n().c() & 4294967295L : c2677d.n().c() >> 32);
    }

    @Override // W.o0
    public final float f() {
        return J2.a.c(this.f25313a);
    }
}
