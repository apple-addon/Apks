package Ve;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class r implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ve.k f24204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ve.s f24205b;

    public r(Ve.s r1, Ve.k r2) {
            r0 = this;
            r0.<init>()
            r0.f24204a = r2
            java.util.Objects.requireNonNull(r1)
            r0.f24205b = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            Ve.s r0 = r2.f24205b
            Ve.b r1 = r0.f24207b     // Catch: java.lang.Exception -> L25 Ve.i -> L27
            Ve.k r2 = r2.f24204a     // Catch: java.lang.Exception -> L25 Ve.i -> L27
            java.lang.Object r2 = r1.c(r2)     // Catch: java.lang.Exception -> L25 Ve.i -> L27
            Ve.k r2 = (Ve.k) r2     // Catch: java.lang.Exception -> L25 Ve.i -> L27
            if (r2 != 0) goto L19
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r1 = "Continuation returned null"
            r2.<init>(r1)
            r0.onFailure(r2)
            return
        L19:
            Ve.D r1 = Ve.m.f24189b
            r2.g(r1, r0)
            r2.e(r1, r0)
            r2.a(r1, r0)
            return
        L25:
            r2 = move-exception
            goto L29
        L27:
            r2 = move-exception
            goto L2f
        L29:
            Ve.F r0 = r0.f24208c
            r0.t(r2)
            return
        L2f:
            java.lang.Throwable r1 = r2.getCause()
            boolean r1 = r1 instanceof java.lang.Exception
            if (r1 == 0) goto L43
            java.lang.Throwable r2 = r2.getCause()
            java.lang.Exception r2 = (java.lang.Exception) r2
            Ve.F r0 = r0.f24208c
            r0.t(r2)
            return
        L43:
            Ve.F r0 = r0.f24208c
            r0.t(r2)
            return
    }
}
