package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K implements Ve.InterfaceC2602e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f6400b;

    public K(java.io.InputStream r3) {
            r2 = this;
            r0 = 2
            r2.f6399a = r0
            r2.<init>()
            hk.n r0 = new hk.n
            java.nio.charset.Charset r1 = Gj.C1150b.f5517b
            r0.<init>(r3, r1)
            r2.f6400b = r0
            return
    }

    public /* synthetic */ K(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6399a = r2
            r0.f6400b = r1
            r0.<init>()
            return
    }

    public void a() {
            r4 = this;
            java.lang.Object r4 = r4.f6400b
            hk.n r4 = (hk.C5032n) r4
            r4.getClass()
            hk.h r0 = hk.C5026h.f59351c
            java.nio.ByteBuffer r4 = r4.f59362c
            byte[] r4 = r4.array()
            java.lang.String r1 = "array(...)"
            kotlin.jvm.internal.l.f(r4, r1)
            r0.getClass()
            monitor-enter(r0)
            int r1 = r0.f59353b     // Catch: java.lang.Throwable -> L2c
            int r2 = r4.length     // Catch: java.lang.Throwable -> L2c
            int r2 = r2 + r1
            int r3 = hk.C5025g.f59350a     // Catch: java.lang.Throwable -> L2c
            if (r2 >= r3) goto L2e
            int r2 = r4.length     // Catch: java.lang.Throwable -> L2c
            int r2 = r2 / 2
            int r1 = r1 + r2
            r0.f59353b = r1     // Catch: java.lang.Throwable -> L2c
            bi.l<byte[]> r1 = r0.f59352a     // Catch: java.lang.Throwable -> L2c
            r1.addLast(r4)     // Catch: java.lang.Throwable -> L2c
            goto L2e
        L2c:
            r4 = move-exception
            goto L32
        L2e:
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r0)
            return
        L32:
            monitor-exit(r0)
            throw r4
    }

    @Override // Ve.InterfaceC2602e
    public void b(Ve.k r2) {
            r1 = this;
            int r0 = r1.f6399a
            switch(r0) {
                case 1: goto Ld;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r1.f6400b
            java.util.concurrent.CountDownLatch r1 = (java.util.concurrent.CountDownLatch) r1
            r1.countDown()
            return
        Ld:
            java.lang.Object r1 = r1.f6400b
            ce.V r1 = (p060ce.V) r1
            ce.e r1 = r1.f37216f
            java.lang.String r0 = "launchApplication"
            r1.o(r0, r2)
            return
    }
}
