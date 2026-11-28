package qk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends mk.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qk.f f74582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f74583f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ java.util.List f74584g;

    public l(java.lang.String r1, qk.f r2, int r3, java.util.List r4, boolean r5) {
            r0 = this;
            r0.f74582e = r2
            r0.f74583f = r3
            r0.f74584g = r4
            r2 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // mk.a
    public final long a() {
            r3 = this;
            qk.f r0 = r3.f74582e
            qk.u r0 = r0.l
            r0.getClass()
            qk.f r0 = r3.f74582e     // Catch: java.io.IOException -> L27
            qk.s r0 = r0.f74538Y     // Catch: java.io.IOException -> L27
            int r1 = r3.f74583f     // Catch: java.io.IOException -> L27
            qk.b r2 = qk.b.CANCEL     // Catch: java.io.IOException -> L27
            r0.k(r1, r2)     // Catch: java.io.IOException -> L27
            qk.f r0 = r3.f74582e     // Catch: java.io.IOException -> L27
            monitor-enter(r0)     // Catch: java.io.IOException -> L27
            qk.f r1 = r3.f74582e     // Catch: java.lang.Throwable -> L24
            java.util.LinkedHashSet r1 = r1.f74541a0     // Catch: java.lang.Throwable -> L24
            int r3 = r3.f74583f     // Catch: java.lang.Throwable -> L24
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L24
            r1.remove(r3)     // Catch: java.lang.Throwable -> L24
            monitor-exit(r0)     // Catch: java.io.IOException -> L27
            goto L27
        L24:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.io.IOException -> L27
            throw r3     // Catch: java.io.IOException -> L27
        L27:
            r0 = -1
            return r0
    }
}
