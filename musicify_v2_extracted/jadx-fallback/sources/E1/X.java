package E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p020ai.InterfaceC2824d
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E1.N f3102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E1.E f3103b;

    public X(E1.N r1, E1.E r2) {
            r0 = this;
            r0.<init>()
            r0.f3102a = r1
            r0.f3103b = r2
            return
    }

    public final void a(E1.L r2, E1.L r3) {
            r1 = this;
            E1.N r0 = r1.f3102a
            java.util.concurrent.atomic.AtomicReference<E1.X> r0 = r0.f3076b
            java.lang.Object r0 = r0.get()
            E1.X r0 = (E1.X) r0
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L15
            E1.E r1 = r1.f3103b
            r1.d(r2, r3)
        L15:
            return
    }
}
