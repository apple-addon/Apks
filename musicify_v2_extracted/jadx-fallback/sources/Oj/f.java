package Oj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f15195a = 0;
    private static volatile android.view.Choreographer choreographer;

    static {
            Oj.d r0 = new Oj.d     // Catch: java.lang.Throwable -> Le
            android.os.Looper r1 = android.os.Looper.getMainLooper()     // Catch: java.lang.Throwable -> Le
            android.os.Handler r1 = a(r1)     // Catch: java.lang.Throwable -> Le
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Le
            goto L13
        Le:
            r0 = move-exception
            ai.q$a r0 = p020ai.r.a(r0)
        L13:
            boolean r1 = r0 instanceof ai.q.a
            if (r1 == 0) goto L18
            r0 = 0
        L18:
            Oj.e r0 = (Oj.e) r0
            return
    }

    public static final android.os.Handler a(android.os.Looper r3) {
            java.lang.Class<android.os.Looper> r0 = android.os.Looper.class
            java.lang.Class[] r0 = new java.lang.Class[]{r0}
            java.lang.Class<android.os.Handler> r1 = android.os.Handler.class
            java.lang.String r2 = "createAsync"
            java.lang.reflect.Method r0 = r1.getDeclaredMethod(r2, r0)
            r1 = 0
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.Object r3 = r0.invoke(r1, r3)
            java.lang.String r0 = "null cannot be cast to non-null type android.os.Handler"
            kotlin.jvm.internal.l.e(r3, r0)
            android.os.Handler r3 = (android.os.Handler) r3
            return r3
    }
}
