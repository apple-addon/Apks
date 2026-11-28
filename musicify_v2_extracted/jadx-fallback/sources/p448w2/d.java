package p448w2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d<T> extends p448w2.c<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Object f80198c;

    public d(int r1) {
            r0 = this;
            r0.<init>(r1)
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.f80198c = r1
            return
    }

    @Override // p448w2.c
    public final T a() {
            r1 = this;
            java.lang.Object r0 = r1.f80198c
            monitor-enter(r0)
            java.lang.Object r1 = super.a()     // Catch: java.lang.Throwable -> L9
            monitor-exit(r0)
            return r1
        L9:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    @Override // p448w2.c
    public final boolean b(T r2) {
            r1 = this;
            java.lang.String r0 = "instance"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r0 = r1.f80198c
            monitor-enter(r0)
            boolean r1 = super.b(r2)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)
            return r1
        Le:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }
}
