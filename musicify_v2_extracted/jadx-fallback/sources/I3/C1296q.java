package I3;

/* JADX INFO: renamed from: I3.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1296q implements Tf.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f7122a;

    public /* synthetic */ C1296q(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.f7122a = r1
            return
    }

    @Override // Tf.r
    public final java.lang.Object get() {
            r6 = this;
            android.content.Context r6 = r6.f7122a
            Uf.l0 r0 = V3.g.f23387p
            java.lang.Class<V3.g> r0 = V3.g.class
            monitor-enter(r0)
            V3.g r1 = V3.g.f23393v     // Catch: java.lang.Throwable -> L8c
            if (r1 != 0) goto L8e
            if (r6 != 0) goto Lf
            r6 = 0
            goto L13
        Lf:
            android.content.Context r6 = r6.getApplicationContext()     // Catch: java.lang.Throwable -> L8c
        L13:
            java.util.HashMap r1 = new java.util.HashMap     // Catch: java.lang.Throwable -> L8c
            r2 = 8
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L8c
            r2 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L8c
            r3 = 1000000(0xf4240, double:4.940656E-318)
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L8c
            r1.put(r2, r3)     // Catch: java.lang.Throwable -> L8c
            r2 = 2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L8c
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            java.lang.Long r5 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L8c
            r1.put(r2, r5)     // Catch: java.lang.Throwable -> L8c
            r2 = 3
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L8c
            java.lang.Long r5 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L8c
            r1.put(r2, r5)     // Catch: java.lang.Throwable -> L8c
            r2 = 4
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L8c
            java.lang.Long r5 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L8c
            r1.put(r2, r5)     // Catch: java.lang.Throwable -> L8c
            r2 = 5
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L8c
            java.lang.Long r5 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L8c
            r1.put(r2, r5)     // Catch: java.lang.Throwable -> L8c
            r2 = 10
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L8c
            java.lang.Long r5 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L8c
            r1.put(r2, r5)     // Catch: java.lang.Throwable -> L8c
            r2 = 9
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L8c
            java.lang.Long r5 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L8c
            r1.put(r2, r5)     // Catch: java.lang.Throwable -> L8c
            r2 = 7
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L8c
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L8c
            r1.put(r2, r3)     // Catch: java.lang.Throwable -> L8c
            V3.g r2 = new V3.g     // Catch: java.lang.Throwable -> L8c
            r2.<init>(r6, r1)     // Catch: java.lang.Throwable -> L8c
            V3.g.f23393v = r2     // Catch: java.lang.Throwable -> L8c
            goto L8e
        L8c:
            r6 = move-exception
            goto L92
        L8e:
            V3.g r6 = V3.g.f23393v     // Catch: java.lang.Throwable -> L8c
            monitor-exit(r0)
            return r6
        L92:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L8c
            throw r6
    }
}
