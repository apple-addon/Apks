package p392t2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements java.util.concurrent.Callable<t2.k.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.String f75845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.content.Context f75846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.List f75847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f75848d;

    public i(int r1, android.content.Context r2, java.lang.String r3, java.util.List r4) {
            r0 = this;
            r0.<init>()
            r0.f75845a = r3
            r0.f75846b = r2
            r0.f75847c = r4
            r0.f75848d = r1
            return
    }

    @Override // java.util.concurrent.Callable
    public final t2.k.a call() throws java.lang.Exception {
            r3 = this;
            java.lang.String r0 = r3.f75845a     // Catch: java.lang.Throwable -> Ld
            android.content.Context r1 = r3.f75846b     // Catch: java.lang.Throwable -> Ld
            java.util.List r2 = r3.f75847c     // Catch: java.lang.Throwable -> Ld
            int r3 = r3.f75848d     // Catch: java.lang.Throwable -> Ld
            t2.k$a r3 = p392t2.k.b(r3, r1, r0, r2)     // Catch: java.lang.Throwable -> Ld
            return r3
        Ld:
            t2.k$a r3 = new t2.k$a
            r0 = -3
            r3.<init>(r0)
            return r3
    }
}
