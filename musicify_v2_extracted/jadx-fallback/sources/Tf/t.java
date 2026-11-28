package Tf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Object f21515a = null;

    static {
            r0 = 0
            r1 = 0
            java.lang.String r2 = "sun.misc.SharedSecrets"
            java.lang.Class r2 = java.lang.Class.forName(r2, r0, r1)     // Catch: java.lang.Throwable -> L17 java.lang.ThreadDeath -> L56
            java.lang.String r3 = "getJavaLangAccess"
            java.lang.Class[] r4 = new java.lang.Class[r0]     // Catch: java.lang.Throwable -> L17 java.lang.ThreadDeath -> L56
            java.lang.reflect.Method r2 = r2.getMethod(r3, r4)     // Catch: java.lang.Throwable -> L17 java.lang.ThreadDeath -> L56
            java.lang.Object[] r3 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L17 java.lang.ThreadDeath -> L56
            java.lang.Object r2 = r2.invoke(r1, r3)     // Catch: java.lang.Throwable -> L17 java.lang.ThreadDeath -> L56
            goto L18
        L17:
            r2 = r1
        L18:
            Tf.t.f21515a = r2
            java.lang.String r3 = "sun.misc.JavaLangAccess"
            java.lang.Class<java.lang.Throwable> r4 = java.lang.Throwable.class
            if (r2 != 0) goto L21
            goto L30
        L21:
            java.lang.Class r5 = java.lang.Integer.TYPE
            java.lang.Class[] r5 = new java.lang.Class[]{r4, r5}
            java.lang.String r6 = "getStackTraceElement"
            java.lang.Class r7 = java.lang.Class.forName(r3, r0, r1)     // Catch: java.lang.Throwable -> L30 java.lang.ThreadDeath -> L54
            r7.getMethod(r6, r5)     // Catch: java.lang.Throwable -> L30 java.lang.ThreadDeath -> L54
        L30:
            if (r2 != 0) goto L33
            goto L53
        L33:
            java.lang.String r5 = "getStackTraceDepth"
            java.lang.Class[] r4 = new java.lang.Class[]{r4}     // Catch: java.lang.Throwable -> L53
            java.lang.Class r0 = java.lang.Class.forName(r3, r0, r1)     // Catch: java.lang.Throwable -> L41 java.lang.ThreadDeath -> L51
            java.lang.reflect.Method r1 = r0.getMethod(r5, r4)     // Catch: java.lang.Throwable -> L41 java.lang.ThreadDeath -> L51
        L41:
            if (r1 != 0) goto L44
            goto L53
        L44:
            java.lang.Throwable r0 = new java.lang.Throwable     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L53 java.lang.Throwable -> L53
            r0.<init>()     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L53 java.lang.Throwable -> L53
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L53 java.lang.Throwable -> L53
            r1.invoke(r2, r0)     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L53 java.lang.Throwable -> L53
            goto L53
        L51:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L53 java.lang.Throwable -> L53 java.lang.Throwable -> L53
        L53:
            return
        L54:
            r0 = move-exception
            throw r0
        L56:
            r0 = move-exception
            throw r0
    }
}
