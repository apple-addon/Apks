package qk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends mk.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qk.f f74578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f74579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ wk.C6716f f74580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f74581h;

    public k(java.lang.String r1, qk.f r2, int r3, wk.C6716f r4, int r5, boolean r6) {
            r0 = this;
            r0.f74578e = r2
            r0.f74579f = r3
            r0.f74580g = r4
            r0.f74581h = r5
            r2 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // mk.a
    public final long a() {
            r4 = this;
            qk.f r0 = r4.f74578e     // Catch: java.io.IOException -> L2f
            qk.u r0 = r0.l     // Catch: java.io.IOException -> L2f
            wk.f r1 = r4.f74580g     // Catch: java.io.IOException -> L2f
            int r2 = r4.f74581h     // Catch: java.io.IOException -> L2f
            r0.getClass()     // Catch: java.io.IOException -> L2f
            long r2 = (long) r2     // Catch: java.io.IOException -> L2f
            r1.C(r2)     // Catch: java.io.IOException -> L2f
            qk.f r0 = r4.f74578e     // Catch: java.io.IOException -> L2f
            qk.s r0 = r0.f74538Y     // Catch: java.io.IOException -> L2f
            int r1 = r4.f74579f     // Catch: java.io.IOException -> L2f
            qk.b r2 = qk.b.CANCEL     // Catch: java.io.IOException -> L2f
            r0.k(r1, r2)     // Catch: java.io.IOException -> L2f
            qk.f r0 = r4.f74578e     // Catch: java.io.IOException -> L2f
            monitor-enter(r0)     // Catch: java.io.IOException -> L2f
            qk.f r1 = r4.f74578e     // Catch: java.lang.Throwable -> L2c
            java.util.LinkedHashSet r1 = r1.f74541a0     // Catch: java.lang.Throwable -> L2c
            int r4 = r4.f74579f     // Catch: java.lang.Throwable -> L2c
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L2c
            r1.remove(r4)     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r0)     // Catch: java.io.IOException -> L2f
            goto L2f
        L2c:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.io.IOException -> L2f
            throw r4     // Catch: java.io.IOException -> L2f
        L2f:
            r0 = -1
            return r0
    }
}
