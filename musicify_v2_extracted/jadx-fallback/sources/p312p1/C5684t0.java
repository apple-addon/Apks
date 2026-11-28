package p312p1;

/* JADX INFO: renamed from: p1.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5684t0 extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f68036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p218k5.c f68037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f68038c;

    public C5684t0(boolean r1, p218k5.c r2, java.lang.String r3) {
            r0 = this;
            r0.f68036a = r1
            r0.f68037b = r2
            r0.f68038c = r3
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final kotlin.Unit invoke() {
            r2 = this;
            boolean r0 = r2.f68036a
            if (r0 == 0) goto L1a
            k5.c r0 = r2.f68037b
            java.lang.String r2 = r2.f68038c
            m5.b r0 = r0.f61874a
            Re.M r1 = r0.f65099c
            monitor-enter(r1)
            java.util.LinkedHashMap r0 = r0.f65100d     // Catch: java.lang.Throwable -> L17
            java.lang.Object r2 = r0.remove(r2)     // Catch: java.lang.Throwable -> L17
            k5.c$b r2 = (k5.c.b) r2     // Catch: java.lang.Throwable -> L17
            monitor-exit(r1)
            goto L1a
        L17:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        L1a:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
