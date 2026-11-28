package p506z0;

/* JADX INFO: renamed from: z0.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6969f0 implements p308oi.l<java.lang.Throwable, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.C6972g0 f86025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nj.C1709l f86026b;

    public C6969f0(p506z0.C6972g0 r1, Nj.C1709l r2) {
            r0 = this;
            r0.<init>()
            r0.f86025a = r1
            r0.f86026b = r2
            return
    }

    @Override // p308oi.l
    public final kotlin.Unit invoke(java.lang.Throwable r2) {
            r1 = this;
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            z0.g0 r2 = r1.f86025a
            java.lang.Object r0 = r2.f86028a
            Nj.l r1 = r1.f86026b
            monitor-enter(r0)
            java.util.ArrayList r2 = r2.f86029b     // Catch: java.lang.Throwable -> L12
            r2.remove(r1)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L12:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }
}
