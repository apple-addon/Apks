package Re;

/* JADX INFO: renamed from: Re.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1990v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile com.google.android.gms.internal.measurement.HandlerC4623j0 f18152d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Re.InterfaceC1997w1 f18153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Re.RunnableC2010z f18154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile long f18155c;

    public AbstractC1990v(Re.InterfaceC1997w1 r2) {
            r1 = this;
            r1.<init>()
            p283ne.C5538m.h(r2)
            r1.f18153a = r2
            Re.z r0 = new Re.z
            r0.<init>(r1, r2)
            r1.f18154b = r0
            return
    }

    public final void a() {
            r2 = this;
            r0 = 0
            r2.f18155c = r0
            android.os.Handler r0 = r2.d()
            Re.z r2 = r2.f18154b
            r0.removeCallbacks(r2)
            return
    }

    public final void b(long r3) {
            r2 = this;
            r2.a()
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 < 0) goto L32
            Re.w1 r0 = r2.f18153a
            se.a r0 = r0.b()
            long r0 = r0.a()
            r2.f18155c = r0
            android.os.Handler r0 = r2.d()
            Re.z r1 = r2.f18154b
            boolean r0 = r0.postDelayed(r1, r3)
            if (r0 != 0) goto L32
            Re.w1 r2 = r2.f18153a
            Re.m0 r2 = r2.j()
            Re.o0 r2 = r2.f17991f
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.String r4 = "Failed to schedule delayed post. time"
            r2.a(r3, r4)
        L32:
            return
    }

    public abstract void c();

    public final android.os.Handler d() {
            r2 = this;
            com.google.android.gms.internal.measurement.j0 r0 = Re.AbstractC1990v.f18152d
            if (r0 == 0) goto L7
            com.google.android.gms.internal.measurement.j0 r2 = Re.AbstractC1990v.f18152d
            return r2
        L7:
            java.lang.Class<Re.v> r0 = Re.AbstractC1990v.class
            monitor-enter(r0)
            com.google.android.gms.internal.measurement.j0 r1 = Re.AbstractC1990v.f18152d     // Catch: java.lang.Throwable -> L20
            if (r1 != 0) goto L22
            com.google.android.gms.internal.measurement.j0 r1 = new com.google.android.gms.internal.measurement.j0     // Catch: java.lang.Throwable -> L20
            Re.w1 r2 = r2.f18153a     // Catch: java.lang.Throwable -> L20
            android.content.Context r2 = r2.a()     // Catch: java.lang.Throwable -> L20
            android.os.Looper r2 = r2.getMainLooper()     // Catch: java.lang.Throwable -> L20
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L20
            Re.AbstractC1990v.f18152d = r1     // Catch: java.lang.Throwable -> L20
            goto L22
        L20:
            r2 = move-exception
            goto L26
        L22:
            com.google.android.gms.internal.measurement.j0 r2 = Re.AbstractC1990v.f18152d     // Catch: java.lang.Throwable -> L20
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L20
            return r2
        L26:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L20
            throw r2
    }
}
