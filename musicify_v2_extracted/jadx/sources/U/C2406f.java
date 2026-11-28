package U;

import K.O0;
import O.D0;
import W.o0;
import W.r0;
import kotlin.Unit;
import p447w1.C6549d;

/* JADX INFO: renamed from: U.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2406f implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.M f21659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L f21660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f21661c;

    public C2406f(L l, boolean z10) {
        this.f21660b = l;
        this.f21661c = z10;
        this.f21659a = C4.f.f(new Fj.m(l, 3));
    }

    @Override // W.o0
    public final int a() {
        L l = this.f21660b;
        return l.j().f() + l.j().d();
    }

    @Override // W.o0
    public final float b() {
        L l = this.f21660b;
        int iH = l.h();
        int i10 = l.i();
        return l.d() ? (iH * 500) + i10 + 100 : (iH * 500) + i10;
    }

    @Override // W.o0
    public final C6549d c() {
        p506z0.M m10 = this.f21659a;
        return this.f21661c ? new C6549d(((Number) m10.getValue()).intValue(), 1) : new C6549d(1, ((Number) m10.getValue()).intValue());
    }

    @Override // W.o0
    public final Object d(int i10, r0.a aVar) {
        L0.u uVar = L.f21602x;
        L l = this.f21660b;
        l.getClass();
        Object objA = l.a(O0.Default, new M(l, i10, 0, null), aVar);
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        if (objA != aVar2) {
            objA = Unit.f62964a;
        }
        return objA == aVar2 ? objA : Unit.f62964a;
    }

    @Override // W.o0
    public final int e() {
        L l = this.f21660b;
        return (int) (l.j().a() == D0.Vertical ? l.j().c() & 4294967295L : l.j().c() >> 32);
    }

    @Override // W.o0
    public final float f() {
        L l = this.f21660b;
        return (l.h() * 500) + l.i();
    }
}
