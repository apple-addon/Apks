package M5;

/* JADX INFO: renamed from: M5.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1644d {
    public static final java.util.concurrent.ExecutorService a(boolean r2) {
            M5.b r0 = new M5.b
            r0.<init>(r2)
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
            int r2 = r2.availableProcessors()
            int r2 = r2 + (-1)
            r1 = 4
            int r2 = java.lang.Math.min(r2, r1)
            r1 = 2
            int r2 = java.lang.Math.max(r1, r2)
            java.util.concurrent.ExecutorService r2 = java.util.concurrent.Executors.newFixedThreadPool(r2, r0)
            java.lang.String r0 = "newFixedThreadPool(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            return r2
    }
}
