package p312p1;

import E1.N;

/* JADX INFO: renamed from: p1.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5677p0 implements InterfaceC5645a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f68007a;

    public C5677p0(N n10) {
        this.f68007a = n10;
    }

    @Override // p312p1.InterfaceC5645a1
    public final void a() {
        N n10 = this.f68007a;
        if (n10.f3076b.get() != null) {
            n10.f3075a.f();
        }
    }

    @Override // p312p1.InterfaceC5645a1
    public final void b() {
        this.f68007a.f3075a.e();
    }
}
