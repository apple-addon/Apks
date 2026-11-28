package Ee;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.security.SecureRandom f3383a = null;

    static {
            java.security.SecureRandom r0 = new java.security.SecureRandom
            r0.<init>()
            Ee.o.f3383a = r0
            return
    }

    public static java.lang.String a() {
            r0 = 16
            byte[] r0 = new byte[r0]
            java.security.SecureRandom r1 = Ee.o.f3383a
            r1.nextBytes(r0)
            r1 = 11
            java.lang.String r0 = android.util.Base64.encodeToString(r0, r1)
            return r0
    }
}
