package p103ed;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements p103ed.g<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile java.lang.Object f57230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p103ed.g f57231b;

    public f(p103ed.g r1) {
            r0 = this;
            r0.<init>()
            r0.f57231b = r1
            return
    }

    @Override // p103ed.g
    public final java.lang.Object get() {
            r2 = this;
            java.lang.Object r0 = r2.f57230a
            if (r0 != 0) goto L1d
            monitor-enter(r2)
            java.lang.Object r0 = r2.f57230a     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            ed.g r0 = r2.f57231b     // Catch: java.lang.Throwable -> L17
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L17
            java.lang.String r1 = "Argument must not be null"
            P0.o.h(r0, r1)     // Catch: java.lang.Throwable -> L17
            r2.f57230a = r0     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r0 = move-exception
            goto L1b
        L19:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            goto L1d
        L1b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            throw r0
        L1d:
            java.lang.Object r2 = r2.f57230a
            return r2
    }
}
