package Ak;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f690c;

    public u(Ak.t r2, java.lang.Throwable r3) {
            r1 = this;
            r0 = 0
            r1.f688a = r0
            r1.<init>()
            r1.f689b = r2
            r1.f690c = r3
            return
    }

    public u(Ve.A r2, Ve.k r3) {
            r1 = this;
            r0 = 1
            r1.f688a = r0
            r1.<init>()
            r1.f689b = r3
            java.util.Objects.requireNonNull(r2)
            r1.f690c = r2
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f688a
            switch(r0) {
                case 0: goto L52;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f690c
            Ve.A r0 = (Ve.A) r0
            Ve.j r1 = r0.f24173b     // Catch: java.lang.Exception -> L30 Ve.i -> L32 java.util.concurrent.CancellationException -> L38
            java.lang.Object r2 = r2.f689b     // Catch: java.lang.Exception -> L30 Ve.i -> L32 java.util.concurrent.CancellationException -> L38
            Ve.k r2 = (Ve.k) r2     // Catch: java.lang.Exception -> L30 Ve.i -> L32 java.util.concurrent.CancellationException -> L38
            java.lang.Object r2 = r2.k()     // Catch: java.lang.Exception -> L30 Ve.i -> L32 java.util.concurrent.CancellationException -> L38
            Ve.k r2 = r1.a(r2)     // Catch: java.lang.Exception -> L30 Ve.i -> L32 java.util.concurrent.CancellationException -> L38
            if (r2 != 0) goto L24
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r1 = "Continuation returned null"
            r2.<init>(r1)
            r0.onFailure(r2)
            goto L51
        L24:
            Ve.D r1 = Ve.m.f24189b
            r2.g(r1, r0)
            r2.e(r1, r0)
            r2.a(r1, r0)
            goto L51
        L30:
            r2 = move-exception
            goto L34
        L32:
            r2 = move-exception
            goto L3c
        L34:
            r0.onFailure(r2)
            goto L51
        L38:
            r0.onCanceled()
            goto L51
        L3c:
            java.lang.Throwable r1 = r2.getCause()
            boolean r1 = r1 instanceof java.lang.Exception
            if (r1 == 0) goto L4e
            java.lang.Throwable r2 = r2.getCause()
            java.lang.Exception r2 = (java.lang.Exception) r2
            r0.onFailure(r2)
            goto L51
        L4e:
            r0.onFailure(r2)
        L51:
            return
        L52:
            java.lang.Object r0 = r2.f689b
            Ak.t r0 = (Ak.t) r0
            kotlin.coroutines.Continuation r0 = com.apple.android.music.library3.W.c(r0)
            java.lang.Object r2 = r2.f690c
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            ai.q$a r2 = p020ai.r.a(r2)
            r0.resumeWith(r2)
            return
    }
}
