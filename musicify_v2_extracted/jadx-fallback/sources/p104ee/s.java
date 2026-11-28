package p104ee;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p146ge.C4993b f57311a = null;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "MediaSessionUtils"
            r0.<init>(r2, r1)
            p104ee.s.f57311a = r0
            return
    }

    public static java.util.List a(p082de.L r2) {
            java.util.ArrayList r2 = r2.e()     // Catch: android.os.RemoteException -> L5
            return r2
        L5:
            java.lang.Class<de.L> r2 = p082de.L.class
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r0 = "getNotificationActions"
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r2}
            ge.b r0 = p104ee.s.f57311a
            java.lang.String r1 = "Unable to call %s on %s."
            r0.c(r1, r2)
            r2 = 0
            return r2
    }
}
