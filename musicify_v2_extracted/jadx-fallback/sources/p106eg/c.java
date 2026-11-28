package p106eg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f57332a = 0;

    static {
            r0 = 0
            r1 = 1
            eg.a r2 = new eg.a
            java.lang.Class<bg.c> r3 = p040bg.c.class
            r2.<init>(r3)
            bg.f$b[] r4 = new bg.f.b[r1]
            r4[r0] = r2
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r5 = r4[r0]
            java.lang.Class<PrimitiveT> r6 = r5.f36131a
            boolean r6 = r2.containsKey(r6)
            java.lang.Class<PrimitiveT> r7 = r5.f36131a
            if (r6 != 0) goto L4d
            r2.put(r7, r5)
            r4 = r4[r0]
            java.lang.Class<PrimitiveT> r4 = r4.f36131a
            java.util.Collections.unmodifiableMap(r2)
            int r2 = p187ig.J.CONFIG_NAME_FIELD_NUMBER
            eg.b r2 = new eg.b     // Catch: java.security.GeneralSecurityException -> L46
            eg.a r4 = new eg.a     // Catch: java.security.GeneralSecurityException -> L46
            r4.<init>(r3)     // Catch: java.security.GeneralSecurityException -> L46
            bg.f$b[] r3 = new bg.f.b[r1]     // Catch: java.security.GeneralSecurityException -> L46
            r3[r0] = r4     // Catch: java.security.GeneralSecurityException -> L46
            java.lang.Class<ig.p> r0 = p187ig.p.class
            r2.<init>(r0, r3)     // Catch: java.security.GeneralSecurityException -> L46
            p040bg.p.f(r2, r1)     // Catch: java.security.GeneralSecurityException -> L46
            eg.d r0 = new eg.d     // Catch: java.security.GeneralSecurityException -> L46
            r0.<init>()     // Catch: java.security.GeneralSecurityException -> L46
            p040bg.p.g(r0)     // Catch: java.security.GeneralSecurityException -> L46
            return
        L46:
            r0 = move-exception
            java.lang.ExceptionInInitializerError r1 = new java.lang.ExceptionInInitializerError
            r1.<init>(r0)
            throw r1
        L4d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "KeyTypeManager constructed with duplicate factories for primitive "
            r1.<init>(r2)
            java.lang.String r1 = H.C1151a.d(r7, r1)
            r0.<init>(r1)
            throw r0
    }
}
