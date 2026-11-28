package Ve;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class t implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ve.u f24209a;

    public t(Ve.u r1) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.f24209a = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r1 = this;
            Ve.u r1 = r1.f24209a
            java.lang.Object r0 = r1.f24211b
            monitor-enter(r0)
            Ve.d r1 = r1.f24212c     // Catch: java.lang.Throwable -> Ld
            if (r1 == 0) goto Lf
            r1.onCanceled()     // Catch: java.lang.Throwable -> Ld
            goto Lf
        Ld:
            r1 = move-exception
            goto L11
        Lf:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            return
        L11:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Ld
            throw r1
    }
}
