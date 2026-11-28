package p411u1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.B<android.util.TypedValue> f76396a;

    public d() {
            r1 = this;
            r1.<init>()
            F.B r0 = new F.B
            r0.<init>()
            r1.f76396a = r0
            return
    }

    public final void a() {
            r1 = this;
            monitor-enter(r1)
            F.B<android.util.TypedValue> r0 = r1.f76396a     // Catch: java.lang.Throwable -> La
            r0.c()     // Catch: java.lang.Throwable -> La
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> La
            monitor-exit(r1)
            return
        La:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
    }
}
