package p290o0;

import F7.C1124c;
import p252m1.A;
import p311p0.C5617a0;
import p311p0.E;
import p311p0.InterfaceC5634q;
import p311p0.Z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l implements InterfaceC5634q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1124c f66382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Z f66383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f66384c;

    public l(C1124c c1124c, Z z10, long j10) {
        this.f66382a = c1124c;
        this.f66383b = z10;
        this.f66384c = j10;
    }

    @Override // p311p0.InterfaceC5634q
    public final void a() {
        this.f66383b.i();
    }

    @Override // p311p0.InterfaceC5634q
    public final boolean b(long j10) {
        A a10 = (A) this.f66382a.invoke();
        if (a10 == null) {
            return true;
        }
        if (!a10.b()) {
            return false;
        }
        Z z10 = this.f66383b;
        if (!C5617a0.a(z10, this.f66384c)) {
            return false;
        }
        z10.h();
        return true;
    }

    @Override // p311p0.InterfaceC5634q
    public final boolean c(long j10, E e10, int i10) {
        A a10 = (A) this.f66382a.invoke();
        if (a10 == null || !a10.b()) {
            return false;
        }
        Z z10 = this.f66383b;
        z10.b();
        return C5617a0.a(z10, this.f66384c);
    }

    @Override // p311p0.InterfaceC5634q
    public final boolean d(long j10, E e10) {
        A a10 = (A) this.f66382a.invoke();
        if (a10 == null) {
            return true;
        }
        if (!a10.b()) {
            return false;
        }
        Z z10 = this.f66383b;
        if (!C5617a0.a(z10, this.f66384c)) {
            return false;
        }
        z10.h();
        return true;
    }

    @Override // p311p0.InterfaceC5634q
    public final boolean e(long j10) {
        A a10 = (A) this.f66382a.invoke();
        if (a10 == null || !a10.b()) {
            return false;
        }
        Z z10 = this.f66383b;
        z10.h();
        return C5617a0.a(z10, this.f66384c);
    }
}
