package Hd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@javax.inject.Singleton
public final class y {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile Hd.n f6301e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qd.a f6302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qd.a f6303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Md.e f6304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Nd.l f6305d;

    @javax.inject.Inject
    public y(Qd.a r1, Qd.a r2, Md.e r3, Nd.l r4, Nd.o r5) {
            r0 = this;
            r0.<init>()
            r0.f6302a = r1
            r0.f6303b = r2
            r0.f6304c = r3
            r0.f6305d = r4
            r5.getClass()
            Nd.n r0 = new Nd.n
            r0.<init>(r5)
            java.util.concurrent.Executor r1 = r5.f13425a
            r1.execute(r0)
            return
    }

    public static Hd.y a() {
            Hd.n r0 = Hd.y.f6301e
            if (r0 == 0) goto Ld
            Zh.a<Hd.y> r0 = r0.f6285f
            java.lang.Object r0 = r0.get()
            Hd.y r0 = (Hd.y) r0
            return r0
        Ld:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Not initialized!"
            r0.<init>(r1)
            throw r0
    }

    public static void b(android.content.Context r2) {
            Hd.n r0 = Hd.y.f6301e
            if (r0 != 0) goto L22
            java.lang.Class<Hd.y> r0 = Hd.y.class
            monitor-enter(r0)
            Hd.n r1 = Hd.y.f6301e     // Catch: java.lang.Throwable -> L1c
            if (r1 != 0) goto L1e
            Hd.m r1 = new Hd.m     // Catch: java.lang.Throwable -> L1c
            r1.<init>()     // Catch: java.lang.Throwable -> L1c
            r2.getClass()     // Catch: java.lang.Throwable -> L1c
            r1.f6279a = r2     // Catch: java.lang.Throwable -> L1c
            Hd.n r2 = r1.a()     // Catch: java.lang.Throwable -> L1c
            Hd.y.f6301e = r2     // Catch: java.lang.Throwable -> L1c
            goto L1e
        L1c:
            r2 = move-exception
            goto L20
        L1e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            return
        L20:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1c
            throw r2
        L22:
            return
    }

    public final Hd.v c(Fd.a r7) {
            r6 = this;
            Hd.v r0 = new Hd.v
            if (r7 == 0) goto Lb
            java.util.Set<Ed.c> r1 = Fd.a.f4374d
            java.util.Set r1 = java.util.Collections.unmodifiableSet(r1)
            goto L16
        Lb:
            Ed.c r1 = new Ed.c
            java.lang.String r2 = "proto"
            r1.<init>(r2)
            java.util.Set r1 = java.util.Collections.singleton(r1)
        L16:
            Hd.l$a r2 = Hd.u.a()
            r7.getClass()
            java.lang.String r3 = "cct"
            r2.f6276a = r3
            java.lang.String r3 = r7.f4377a
            java.lang.String r7 = r7.f4378b
            if (r7 != 0) goto L2b
            if (r3 != 0) goto L2b
            r7 = 0
            goto L41
        L2b:
            if (r7 != 0) goto L2f
            java.lang.String r7 = ""
        L2f:
            java.lang.String r4 = "1$"
            java.lang.String r5 = "\\"
            java.lang.String r7 = J4.C1480w1.d(r4, r3, r5, r7)
            java.lang.String r3 = "UTF-8"
            java.nio.charset.Charset r3 = java.nio.charset.Charset.forName(r3)
            byte[] r7 = r7.getBytes(r3)
        L41:
            r2.f6277b = r7
            Hd.l r7 = r2.a()
            r0.<init>(r1, r7, r6)
            return r0
    }
}
