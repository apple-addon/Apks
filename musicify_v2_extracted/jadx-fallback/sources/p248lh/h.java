package p248lh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p248lh.g f64513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p248lh.g f64514b;

    public final synchronized void a(p248lh.g r2) {
            r1 = this;
            monitor-enter(r1)
            lh.g r0 = r1.f64514b     // Catch: java.lang.Throwable -> La
            if (r0 == 0) goto Lc
            r0.f64512c = r2     // Catch: java.lang.Throwable -> La
            r1.f64514b = r2     // Catch: java.lang.Throwable -> La
            goto L14
        La:
            r2 = move-exception
            goto L21
        Lc:
            lh.g r0 = r1.f64513a     // Catch: java.lang.Throwable -> La
            if (r0 != 0) goto L19
            r1.f64514b = r2     // Catch: java.lang.Throwable -> La
            r1.f64513a = r2     // Catch: java.lang.Throwable -> La
        L14:
            r1.notifyAll()     // Catch: java.lang.Throwable -> La
            monitor-exit(r1)
            return
        L19:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> La
            java.lang.String r0 = "Head present, but no tail"
            r2.<init>(r0)     // Catch: java.lang.Throwable -> La
            throw r2     // Catch: java.lang.Throwable -> La
        L21:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La
            throw r2
    }

    public final synchronized p248lh.g b() {
            r2 = this;
            monitor-enter(r2)
            lh.g r0 = r2.f64513a     // Catch: java.lang.Throwable -> Lf
            if (r0 == 0) goto L11
            lh.g r1 = r0.f64512c     // Catch: java.lang.Throwable -> Lf
            r2.f64513a = r1     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            r1 = 0
            r2.f64514b = r1     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r0 = move-exception
            goto L13
        L11:
            monitor-exit(r2)
            return r0
        L13:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
