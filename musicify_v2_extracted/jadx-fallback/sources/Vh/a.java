package Vh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static void a(java.lang.Throwable r3) {
            if (r3 != 0) goto L9
            java.lang.String r3 = "onError called with a null Throwable."
            java.lang.NullPointerException r3 = Rh.f.a(r3)
            goto L40
        L9:
            boolean r0 = r3 instanceof Bh.d
            if (r0 == 0) goto Le
            goto L40
        Le:
            boolean r0 = r3 instanceof Bh.c
            if (r0 == 0) goto L13
            goto L40
        L13:
            boolean r0 = r3 instanceof Bh.f
            if (r0 == 0) goto L18
            goto L40
        L18:
            boolean r0 = r3 instanceof java.lang.IllegalStateException
            if (r0 == 0) goto L1d
            goto L40
        L1d:
            boolean r0 = r3 instanceof java.lang.NullPointerException
            if (r0 == 0) goto L22
            goto L40
        L22:
            boolean r0 = r3 instanceof java.lang.IllegalArgumentException
            if (r0 == 0) goto L27
            goto L40
        L27:
            boolean r0 = r3 instanceof Bh.a
            if (r0 == 0) goto L2c
            goto L40
        L2c:
            Bh.g r0 = new Bh.g
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "The exception could not be delivered to the consumer because it has already canceled/disposed the flow or the exception has nowhere to go to begin with. Further reading: https://github.com/ReactiveX/RxJava/wiki/What's-different-in-2.0#error-handling | "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r3)
            r3 = r0
        L40:
            r3.printStackTrace()
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r1 = r0.getUncaughtExceptionHandler()
            r1.uncaughtException(r0, r3)
            return
    }
}
