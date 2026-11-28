package p392t2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements java.util.concurrent.Callable<t2.k.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f75840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f75841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p392t2.f f75842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f75843d;

    public g(java.lang.String r1, android.content.Context r2, p392t2.f r3, int r4) {
            r0 = this;
            r0.<init>()
            r0.f75840a = r1
            r0.f75841b = r2
            r0.f75842c = r3
            r0.f75843d = r4
            return
    }

    @Override // java.util.concurrent.Callable
    public final t2.k.a call() throws java.lang.Exception {
            r3 = this;
            t2.f r0 = r3.f75842c
            java.util.List r0 = java.util.List.of(r0)
            java.lang.String r1 = r3.f75840a
            android.content.Context r2 = r3.f75841b
            int r3 = r3.f75843d
            t2.k$a r3 = p392t2.k.b(r3, r2, r1, r0)
            return r3
    }
}
