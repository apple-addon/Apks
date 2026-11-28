package H0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements p506z0.InterfaceC6961c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Set<p506z0.InterfaceC6961c1> f5947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B0.c<p506z0.C6964d1> f5948b;

    public k(java.util.Set<p506z0.InterfaceC6961c1> r3) {
            r2 = this;
            r2.<init>()
            r2.f5947a = r3
            B0.c r3 = new B0.c
            r0 = 16
            z0.d1[] r0 = new p506z0.C6964d1[r0]
            r1 = 0
            r3.<init>(r1, r0)
            r2.f5948b = r3
            return
    }

    @Override // p506z0.InterfaceC6961c1
    public final void d() {
            r5 = this;
            B0.c<z0.d1> r0 = r5.f5948b
            T[] r1 = r0.f755a
            int r0 = r0.f757c
            r2 = 0
        L7:
            if (r2 >= r0) goto L1a
            r3 = r1[r2]
            z0.d1 r3 = (p506z0.C6964d1) r3
            z0.c1 r3 = r3.f86007a
            java.util.Set<z0.c1> r4 = r5.f5947a
            r4.remove(r3)
            r3.d()
            int r2 = r2 + 1
            goto L7
        L1a:
            return
    }

    @Override // p506z0.InterfaceC6961c1
    public final void e() {
            r0 = this;
            return
    }

    @Override // p506z0.InterfaceC6961c1
    public final void f() {
            r0 = this;
            return
    }
}
