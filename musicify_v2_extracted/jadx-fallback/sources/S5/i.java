package S5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V5.c f19128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.Context f19129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f19130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.LinkedHashSet<Q5.a<T>> f19131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public T f19132e;

    public i(android.content.Context r1, V5.c r2) {
            r0 = this;
            r0.<init>()
            r0.f19128a = r2
            android.content.Context r1 = r1.getApplicationContext()
            java.lang.String r2 = "getApplicationContext(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.f19129b = r1
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.f19130c = r1
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            r0.f19131d = r1
            return
    }

    public abstract T a();

    public final void b(T r5) {
            r4 = this;
            java.lang.Object r0 = r4.f19130c
            monitor-enter(r0)
            T r1 = r4.f19132e     // Catch: java.lang.Throwable -> L28
            if (r1 == 0) goto Lf
            boolean r1 = r1.equals(r5)     // Catch: java.lang.Throwable -> L28
            if (r1 == 0) goto Lf
            monitor-exit(r0)
            return
        Lf:
            r4.f19132e = r5     // Catch: java.lang.Throwable -> L28
            java.util.LinkedHashSet<Q5.a<T>> r5 = r4.f19131d     // Catch: java.lang.Throwable -> L28
            java.util.List r5 = p042bi.v.M0(r5)     // Catch: java.lang.Throwable -> L28
            V5.c r1 = r4.f19128a     // Catch: java.lang.Throwable -> L28
            V5.c$a r1 = r1.f23502d     // Catch: java.lang.Throwable -> L28
            S5.h r2 = new S5.h     // Catch: java.lang.Throwable -> L28
            r3 = 0
            r2.<init>(r5, r3, r4)     // Catch: java.lang.Throwable -> L28
            r1.execute(r2)     // Catch: java.lang.Throwable -> L28
            kotlin.Unit r4 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L28
            monitor-exit(r0)
            return
        L28:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
    }

    public abstract void c();

    public abstract void d();
}
