package p384se;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.reflect.Method f75685a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.lang.reflect.Method f75686b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static java.lang.Boolean f75687c;

    static {
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            java.lang.String r1 = "add"
            java.lang.Class r2 = java.lang.Integer.TYPE
            java.lang.Class<android.os.WorkSource> r3 = android.os.WorkSource.class
            android.os.Process.myUid()
            r4 = 0
            java.lang.Class[] r5 = new java.lang.Class[]{r2}     // Catch: java.lang.Exception -> L15
            java.lang.reflect.Method r5 = r3.getMethod(r1, r5)     // Catch: java.lang.Exception -> L15
            goto L16
        L15:
            r5 = r4
        L16:
            p384se.i.f75685a = r5
            java.lang.Class[] r5 = new java.lang.Class[]{r2, r0}     // Catch: java.lang.Exception -> L21
            java.lang.reflect.Method r1 = r3.getMethod(r1, r5)     // Catch: java.lang.Exception -> L21
            goto L22
        L21:
            r1 = r4
        L22:
            p384se.i.f75686b = r1
            r1 = 0
            java.lang.String r5 = "size"
            java.lang.Class[] r6 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L2c
            r3.getMethod(r5, r6)     // Catch: java.lang.Exception -> L2c
        L2c:
            java.lang.String r5 = "get"
            java.lang.Class[] r6 = new java.lang.Class[]{r2}     // Catch: java.lang.Exception -> L35
            r3.getMethod(r5, r6)     // Catch: java.lang.Exception -> L35
        L35:
            java.lang.String r5 = "getName"
            java.lang.Class[] r6 = new java.lang.Class[]{r2}     // Catch: java.lang.Exception -> L3e
            r3.getMethod(r5, r6)     // Catch: java.lang.Exception -> L3e
        L3e:
            java.lang.String r5 = "createWorkChain"
            java.lang.Class[] r6 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L45
            r3.getMethod(r5, r6)     // Catch: java.lang.Exception -> L45
        L45:
            java.lang.String r5 = "android.os.WorkSource$WorkChain"
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch: java.lang.Exception -> L54
            java.lang.String r6 = "addNode"
            java.lang.Class[] r0 = new java.lang.Class[]{r2, r0}     // Catch: java.lang.Exception -> L54
            r5.getMethod(r6, r0)     // Catch: java.lang.Exception -> L54
        L54:
            java.lang.String r0 = "isEmpty"
            java.lang.Class[] r1 = new java.lang.Class[r1]     // Catch: java.lang.Exception -> L60
            java.lang.reflect.Method r0 = r3.getMethod(r0, r1)     // Catch: java.lang.Exception -> L60
            r1 = 1
            r0.setAccessible(r1)     // Catch: java.lang.Exception -> L60
        L60:
            p384se.i.f75687c = r4
            return
    }
}
