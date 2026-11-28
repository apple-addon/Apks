package N5;

/* JADX INFO: renamed from: N5.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1669u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f13120a = 0;

    static {
            java.lang.String r0 = "Schedulers"
            M5.r.b(r0)
            return
    }

    public static void a(U5.A r2, C4.f r3, java.util.List r4) {
            int r0 = r4.size()
            if (r0 <= 0) goto L23
            r3.getClass()
            long r0 = java.lang.System.currentTimeMillis()
            java.util.Iterator r3 = r4.iterator()
        L11:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L23
            java.lang.Object r4 = r3.next()
            U5.z r4 = (U5.z) r4
            java.lang.String r4 = r4.f22169a
            r2.c(r0, r4)
            goto L11
        L23:
            return
    }

    public static void b(androidx.work.a r3, androidx.work.impl.WorkDatabase r4, java.util.List<N5.r> r5) {
            if (r5 == 0) goto L8f
            int r0 = r5.size()
            if (r0 != 0) goto La
            goto L8f
        La:
            U5.A r0 = r4.g()
            r4.beginTransaction()
            java.util.List r1 = r0.y()     // Catch: java.lang.Throwable -> L8a
            C4.f r2 = r3.f34053d     // Catch: java.lang.Throwable -> L8a
            a(r0, r2, r1)     // Catch: java.lang.Throwable -> L8a
            int r2 = r3.f34060k     // Catch: java.lang.Throwable -> L8a
            java.util.List r2 = r0.s(r2)     // Catch: java.lang.Throwable -> L8a
            C4.f r3 = r3.f34053d     // Catch: java.lang.Throwable -> L8a
            a(r0, r3, r2)     // Catch: java.lang.Throwable -> L8a
            r2.addAll(r1)     // Catch: java.lang.Throwable -> L8a
            java.util.List r3 = r0.p()     // Catch: java.lang.Throwable -> L8a
            r4.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L8a
            r4.endTransaction()
            int r4 = r2.size()
            if (r4 <= 0) goto L5e
            int r4 = r2.size()
            U5.z[] r4 = new U5.z[r4]
            java.lang.Object[] r4 = r2.toArray(r4)
            U5.z[] r4 = (U5.z[]) r4
            java.util.Iterator r0 = r5.iterator()
        L48:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L5e
            java.lang.Object r1 = r0.next()
            N5.r r1 = (N5.r) r1
            boolean r2 = r1.e()
            if (r2 == 0) goto L48
            r1.b(r4)
            goto L48
        L5e:
            int r4 = r3.size()
            if (r4 <= 0) goto L8f
            int r4 = r3.size()
            U5.z[] r4 = new U5.z[r4]
            java.lang.Object[] r3 = r3.toArray(r4)
            U5.z[] r3 = (U5.z[]) r3
            java.util.Iterator r4 = r5.iterator()
        L74:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L8f
            java.lang.Object r5 = r4.next()
            N5.r r5 = (N5.r) r5
            boolean r0 = r5.e()
            if (r0 != 0) goto L74
            r5.b(r3)
            goto L74
        L8a:
            r3 = move-exception
            r4.endTransaction()
            throw r3
        L8f:
            return
    }
}
