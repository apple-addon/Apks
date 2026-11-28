package p040bg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.concurrent.CopyOnWriteArrayList<p040bg.i> f36134a = null;

    static {
            java.util.concurrent.CopyOnWriteArrayList r0 = new java.util.concurrent.CopyOnWriteArrayList
            r0.<init>()
            p040bg.j.f36134a = r0
            return
    }

    public static p040bg.i a(java.lang.String r3) throws java.security.GeneralSecurityException {
            java.util.concurrent.CopyOnWriteArrayList<bg.i> r0 = p040bg.j.f36134a
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L19
            java.lang.Object r1 = r0.next()
            bg.i r1 = (p040bg.i) r1
            boolean r2 = r1.a(r3)
            if (r2 == 0) goto L6
            return r1
        L19:
            java.security.GeneralSecurityException r0 = new java.security.GeneralSecurityException
            java.lang.String r1 = "No KMS client does support: "
            java.lang.String r3 = A.b.e(r1, r3)
            r0.<init>(r3)
            throw r0
    }
}
