package N5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f13110a = 0;

    static {
            java.lang.String r0 = "WorkerWrapper"
            java.lang.String r0 = M5.r.b(r0)
            java.lang.String r1 = "tagWithPrefix(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            return
    }

    public static final java.lang.Object a(Zf.q r2, androidx.work.c r3, p150gi.i r4) {
            boolean r0 = r2.isDone()     // Catch: java.util.concurrent.ExecutionException -> L32
            if (r0 == 0) goto Lb
            java.lang.Object r2 = b(r2)     // Catch: java.util.concurrent.ExecutionException -> L32
            return r2
        Lb:
            Nj.l r0 = new Nj.l
            kotlin.coroutines.Continuation r4 = com.apple.android.music.library3.W.c(r4)
            r1 = 1
            r0.<init>(r1, r4)
            r0.s()
            N5.x r4 = new N5.x
            r1 = 0
            r4.<init>(r2, r0, r1)
            M5.h r1 = M5.EnumC1648h.INSTANCE
            r2.o(r4, r1)
            N5.o0 r4 = new N5.o0
            r4.<init>(r3, r2)
            r0.u(r4)
            java.lang.Object r2 = r0.r()
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            return r2
        L32:
            r2 = move-exception
            java.lang.Throwable r2 = r2.getCause()
            kotlin.jvm.internal.l.d(r2)
            throw r2
    }

    public static final <V> V b(java.util.concurrent.Future<V> r1) {
            r0 = 0
        L1:
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Throwable -> Lf java.lang.InterruptedException -> L1a
            if (r0 == 0) goto Le
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        Le:
            return r1
        Lf:
            r1 = move-exception
            if (r0 == 0) goto L19
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L19:
            throw r1
        L1a:
            r0 = 1
            goto L1
    }
}
