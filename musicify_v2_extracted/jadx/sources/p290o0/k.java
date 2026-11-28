package p290o0;

import F7.C1124c;
import U0.c;
import p024b0.InterfaceC3024m1;
import p252m1.A;
import p311p0.C5617a0;
import p311p0.E;
import p311p0.Z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements InterfaceC3024m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f66377a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f66378b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1124c f66379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Z f66380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f66381e;

    public k(C1124c c1124c, Z z10, long j10) {
        this.f66379c = c1124c;
        this.f66380d = z10;
        this.f66381e = j10;
    }

    @Override // p024b0.InterfaceC3024m1
    public final void a() {
        long j10 = this.f66381e;
        Z z10 = this.f66380d;
        if (C5617a0.a(z10, j10)) {
            z10.i();
        }
    }

    @Override // p024b0.InterfaceC3024m1
    public final void c(long j10, E e10) {
        A a10 = (A) this.f66379c.invoke();
        Z z10 = this.f66380d;
        if (a10 != null) {
            if (!a10.b()) {
                return;
            }
            z10.b();
            this.f66377a = j10;
        }
        if (C5617a0.a(z10, this.f66381e)) {
            this.f66378b = 0L;
        }
    }

    @Override // p024b0.InterfaceC3024m1
    public final void e(long j10) {
        A a10 = (A) this.f66379c.invoke();
        if (a10 == null || !a10.b()) {
            return;
        }
        Z z10 = this.f66380d;
        if (C5617a0.a(z10, this.f66381e)) {
            long jF = c.f(this.f66378b, j10);
            this.f66378b = jF;
            long jF2 = c.f(this.f66377a, jF);
            if (z10.h()) {
                this.f66377a = jF2;
                this.f66378b = 0L;
            }
        }
    }

    @Override // p024b0.InterfaceC3024m1
    public final void onCancel() {
        long j10 = this.f66381e;
        Z z10 = this.f66380d;
        if (C5617a0.a(z10, j10)) {
            z10.i();
        }
    }

    @Override // p024b0.InterfaceC3024m1
    public final void b() {
    }

    @Override // p024b0.InterfaceC3024m1
    public final void d() {
    }
}
