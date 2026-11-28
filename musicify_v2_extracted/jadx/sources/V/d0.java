package V;

import K.O0;
import O.D0;
import W.o0;
import W.r0;
import kotlin.Unit;
import p447w1.C6549d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d0 implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Z f23121a;

    public d0(Z z10) {
        this.f23121a = z10;
    }

    @Override // W.o0
    public final int a() {
        Z z10 = this.f23121a;
        return z10.i().f() + z10.i().d();
    }

    @Override // W.o0
    public final float b() {
        Z z10 = this.f23121a;
        int iG = z10.g();
        int iH = z10.h();
        return z10.d() ? (iG * 500) + iH + 100 : (iG * 500) + iH;
    }

    @Override // W.o0
    public final C6549d c() {
        return new C6549d(-1, -1);
    }

    @Override // W.o0
    public final Object d(int i10, r0.a aVar) {
        L0.u uVar = Z.w;
        Z z10 = this.f23121a;
        z10.getClass();
        Object objA = z10.a(O0.Default, new a0(z10, i10, null), aVar);
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        if (objA != aVar2) {
            objA = Unit.f62964a;
        }
        return objA == aVar2 ? objA : Unit.f62964a;
    }

    @Override // W.o0
    public final int e() {
        Z z10 = this.f23121a;
        return (int) (z10.i().a() == D0.Vertical ? z10.i().c() & 4294967295L : z10.i().c() >> 32);
    }

    @Override // W.o0
    public final float f() {
        Z z10 = this.f23121a;
        return (z10.g() * 500) + z10.h();
    }
}
