package p444vh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.concurrent.atomic.AtomicBoolean f77883a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f77884b = false;

    static {
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            p444vh.b.f77883a = r0
            java.lang.String r0 = "org.bouncycastle.jce.provider.BouncyCastleProvider"
            p444vh.a.a(r0)     // Catch: p444vh.d -> Le
            r1 = 1
        Le:
            p444vh.b.f77884b = r1
            a()
            return
    }

    public static void a() {
            boolean r0 = p444vh.b.f77884b
            if (r0 == 0) goto L37
            java.util.concurrent.atomic.AtomicBoolean r0 = p444vh.b.f77883a
            boolean r1 = r0.get()
            if (r1 == 0) goto Ld
            goto L37
        Ld:
            java.lang.String r1 = "org.bouncycastle.jce.provider.BouncyCastleProvider"
            java.lang.Class r1 = p444vh.a.a(r1)     // Catch: p444vh.d -> L37
            java.security.Provider[] r2 = java.security.Security.getProviders()     // Catch: p444vh.d -> L37
            int r3 = r2.length     // Catch: p444vh.d -> L37
            r4 = 0
        L19:
            r5 = 1
            if (r4 >= r3) goto L2b
            r6 = r2[r4]     // Catch: p444vh.d -> L37
            boolean r6 = r1.isInstance(r6)     // Catch: p444vh.d -> L37
            if (r6 == 0) goto L28
            r0.set(r5)     // Catch: p444vh.d -> L37
            return
        L28:
            int r4 = r4 + 1
            goto L19
        L2b:
            java.lang.Object r1 = p444vh.a.b(r1)     // Catch: p444vh.d -> L37
            java.security.Provider r1 = (java.security.Provider) r1     // Catch: p444vh.d -> L37
            java.security.Security.addProvider(r1)     // Catch: p444vh.d -> L37
            r0.set(r5)     // Catch: p444vh.d -> L37
        L37:
            return
    }
}
