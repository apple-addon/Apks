package p195j3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E extends java.util.concurrent.CancellationException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f60008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f60009b;

    public E(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1)
            r0.f60008a = r1
            r0.f60009b = r2
            return
    }

    @Override // java.lang.Throwable
    public final java.lang.Throwable fillInStackTrace() {
            r0 = this;
            return r0
    }

    @Override // java.lang.Throwable
    public final java.lang.String getMessage() {
            r0 = this;
            java.lang.String r0 = r0.f60008a
            return r0
    }

    @Override // java.lang.Throwable
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TimeoutCancellationException("
            r0.<init>(r1)
            java.lang.String r1 = r2.f60008a
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            int r2 = r2.f60009b
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
