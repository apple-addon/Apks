package p312p1;

/* JADX INFO: renamed from: p1.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5677p0 implements p312p1.InterfaceC5645a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E1.N f68007a;

    public C5677p0(E1.N r1) {
            r0 = this;
            r0.<init>()
            r0.f68007a = r1
            return
    }

    @Override // p312p1.InterfaceC5645a1
    public final void a() {
            r1 = this;
            E1.N r1 = r1.f68007a
            java.util.concurrent.atomic.AtomicReference<E1.X> r0 = r1.f3076b
            java.lang.Object r0 = r0.get()
            E1.X r0 = (E1.X) r0
            if (r0 == 0) goto L11
            E1.E r1 = r1.f3075a
            r1.f()
        L11:
            return
    }

    @Override // p312p1.InterfaceC5645a1
    public final void b() {
            r0 = this;
            E1.N r0 = r0.f68007a
            E1.E r0 = r0.f3075a
            r0.e()
            return
    }
}
