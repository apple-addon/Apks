package p352r2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.Deprecated
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f74664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r2.d.a f74665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f74666c;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        void onCancel();
    }

    public d() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void a(r2.d.a r2) {
            r1 = this;
            monitor-enter(r1)
        L1:
            boolean r0 = r1.f74666c     // Catch: java.lang.Throwable -> Lf
            if (r0 == 0) goto L9
            r1.wait()     // Catch: java.lang.InterruptedException -> L1 java.lang.Throwable -> Lf
            goto L1
        L9:
            r2.d$a r0 = r1.f74665b     // Catch: java.lang.Throwable -> Lf
            if (r0 != r2) goto L11
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            goto L1d
        Lf:
            r2 = move-exception
            goto L1e
        L11:
            r1.f74665b = r2     // Catch: java.lang.Throwable -> Lf
            boolean r0 = r1.f74664a     // Catch: java.lang.Throwable -> Lf
            if (r0 == 0) goto L1c
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            r2.onCancel()
            return
        L1c:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
        L1d:
            return
        L1e:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            throw r2
    }
}
