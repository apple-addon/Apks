package K2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V<T> extends K2.M<T> implements K2.r0<T> {
    @Override // K2.r0
    public final java.lang.Object c(java.lang.Object r5, p150gi.c r6) {
            r4 = this;
            boolean r0 = r6 instanceof K2.U
            if (r0 == 0) goto L13
            r0 = r6
            K2.U r0 = (K2.U) r0
            int r1 = r0.f9968e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9968e = r1
            goto L18
        L13:
            K2.U r0 = new K2.U
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f9966c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f9968e
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.io.FileOutputStream r4 = r0.f9965b
            java.io.FileOutputStream r5 = r0.f9964a
            p020ai.r.b(r6)     // Catch: java.lang.Throwable -> L2b
            goto L5d
        L2b:
            r4 = move-exception
            goto L71
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            p020ai.r.b(r6)
            java.util.concurrent.atomic.AtomicBoolean r6 = r4.f9936c
            boolean r6 = r6.get()
            if (r6 != 0) goto L77
            java.io.FileOutputStream r6 = new java.io.FileOutputStream
            java.io.File r2 = r4.f9934a
            r6.<init>(r2)
            K2.d0<T> r4 = r4.f9935b     // Catch: java.lang.Throwable -> L6f
            K2.o0 r2 = new K2.o0     // Catch: java.lang.Throwable -> L6f
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L6f
            r0.f9964a = r6     // Catch: java.lang.Throwable -> L6f
            r0.f9965b = r6     // Catch: java.lang.Throwable -> L6f
            r0.f9968e = r3     // Catch: java.lang.Throwable -> L6f
            kotlin.Unit r4 = r4.a(r5, r2)     // Catch: java.lang.Throwable -> L6f
            if (r4 != r1) goto L5b
            return r1
        L5b:
            r4 = r6
            r5 = r4
        L5d:
            java.io.FileDescriptor r4 = r4.getFD()     // Catch: java.lang.Throwable -> L2b
            r4.sync()     // Catch: java.lang.Throwable -> L2b
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2b
            r4 = 0
            Bd.c.g(r5, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L6d:
            r5 = r6
            goto L71
        L6f:
            r4 = move-exception
            goto L6d
        L71:
            throw r4     // Catch: java.lang.Throwable -> L72
        L72:
            r6 = move-exception
            Bd.c.g(r5, r4)
            throw r6
        L77:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "This scope has already been closed."
            r4.<init>(r5)
            throw r4
    }
}
