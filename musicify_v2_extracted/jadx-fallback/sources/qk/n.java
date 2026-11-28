package qk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends mk.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qk.f f74588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f74589f;

    public n(java.lang.String r1, qk.f r2, int r3, qk.b r4) {
            r0 = this;
            r0.f74588e = r2
            r0.f74589f = r3
            r2 = 1
            r0.<init>(r1, r2)
            return
    }

    @Override // mk.a
    public final long a() {
            r2 = this;
            qk.f r0 = r2.f74588e
            qk.u r0 = r0.l
            r0.getClass()
            qk.f r0 = r2.f74588e
            monitor-enter(r0)
            qk.f r1 = r2.f74588e     // Catch: java.lang.Throwable -> L1d
            java.util.LinkedHashSet r1 = r1.f74541a0     // Catch: java.lang.Throwable -> L1d
            int r2 = r2.f74589f     // Catch: java.lang.Throwable -> L1d
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L1d
            r1.remove(r2)     // Catch: java.lang.Throwable -> L1d
            kotlin.Unit r2 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r0)
            r0 = -1
            return r0
        L1d:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
    }
}
