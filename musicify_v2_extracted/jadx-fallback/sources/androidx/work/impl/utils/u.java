package androidx.work.impl.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V5.c f34128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T5.a f34129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final U5.A f34130c;

    static {
            java.lang.String r0 = "WMFgUpdater"
            M5.r.b(r0)
            return
    }

    @android.annotation.SuppressLint({"LambdaLast"})
    public u(androidx.work.impl.WorkDatabase r1, T5.a r2, V5.c r3) {
            r0 = this;
            r0.<init>()
            r0.f34129b = r2
            r0.f34128a = r3
            U5.A r1 = r1.g()
            r0.f34130c = r1
            return
    }

    public final T1.c.d a(android.content.Context r3, java.util.UUID r4, M5.k r5) {
            r2 = this;
            V5.c r0 = r2.f34128a
            androidx.work.impl.utils.t r1 = new androidx.work.impl.utils.t
            r1.<init>(r2, r4, r5, r3)
            java.lang.String r2 = "setForegroundAsync"
            androidx.work.impl.utils.m r3 = r0.f23499a
            T1.c$d r2 = M5.q.a(r3, r2, r1)
            return r2
    }
}
