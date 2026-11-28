package M5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class H implements T1.c.InterfaceC0208c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.Executor f12247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f12248b;

    public /* synthetic */ H(java.util.concurrent.Executor r1, p308oi.a r2) {
            r0 = this;
            r0.<init>()
            r0.f12247a = r1
            r0.f12248b = r2
            return
    }

    @Override // T1.c.InterfaceC0208c
    public final java.lang.Object g(T1.c.a r5) {
            r4 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            M5.I r1 = new M5.I
            r2 = 0
            r1.<init>(r0, r2)
            M5.h r2 = M5.EnumC1648h.INSTANCE
            T1.f<java.lang.Void> r3 = r5.f20783c
            if (r3 == 0) goto L15
            r3.o(r1, r2)
        L15:
            J4.W1 r1 = new J4.W1
            oi.a r2 = r4.f12248b
            r3 = 1
            r1.<init>(r0, r5, r2, r3)
            java.util.concurrent.Executor r4 = r4.f12247a
            r4.execute(r1)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
