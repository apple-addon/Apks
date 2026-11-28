package p208jg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jg.r.a f61243a = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends java.lang.ThreadLocal<java.security.SecureRandom> {
        @Override // java.lang.ThreadLocal
        public final java.security.SecureRandom initialValue() {
                r0 = this;
                java.security.SecureRandom r0 = new java.security.SecureRandom
                r0.<init>()
                r0.nextLong()
                return r0
        }
    }

    static {
            jg.r$a r0 = new jg.r$a
            r0.<init>()
            p208jg.r.f61243a = r0
            return
    }

    public static byte[] a(int r1) {
            byte[] r1 = new byte[r1]
            jg.r$a r0 = p208jg.r.f61243a
            java.lang.Object r0 = r0.get()
            java.security.SecureRandom r0 = (java.security.SecureRandom) r0
            r0.nextBytes(r1)
            return r1
    }
}
