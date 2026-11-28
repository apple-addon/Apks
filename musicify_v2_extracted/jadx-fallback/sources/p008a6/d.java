package p008a6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f28815b;

    public /* synthetic */ d(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f28814a = r2
            r0.f28815b = r1
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r0 = r2.f28814a
            switch(r0) {
                case 0: goto L1b;
                default: goto L5;
            }
        L5:
            java.util.concurrent.atomic.AtomicBoolean r3 = p312p1.C5694y0.f68059b
            r0 = 0
            r1 = 1
            boolean r3 = r3.compareAndSet(r0, r1)
            if (r3 == 0) goto L18
            java.lang.Object r2 = r2.f28815b
            Pj.c r2 = (Pj.c) r2
            kotlin.Unit r3 = kotlin.Unit.f62964a
            r2.e(r3)
        L18:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1b:
            java.io.IOException r3 = (java.io.IOException) r3
            java.lang.Object r2 = r2.f28815b
            a6.b r2 = (p008a6.b) r2
            r3 = 1
            r2.l = r3
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
