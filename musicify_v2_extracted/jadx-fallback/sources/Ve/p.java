package Ve;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f24200c;

    public p(Ve.q r2, Ve.k r3) {
            r1 = this;
            r0 = 0
            r1.f24198a = r0
            r1.<init>()
            r1.f24199b = r3
            java.util.Objects.requireNonNull(r2)
            r1.f24200c = r2
            return
    }

    public p(p308oi.l r2, com.apple.android.music.common.views.CustomTextView r3) {
            r1 = this;
            r0 = 1
            r1.f24198a = r0
            r1.<init>()
            r1.f24199b = r2
            r1.f24200c = r3
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f24198a
            switch(r0) {
                case 0: goto L11;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f24199b
            oi.l r0 = (p308oi.l) r0
            java.lang.Object r2 = r2.f24200c
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r0.invoke(r2)
            return
        L11:
            java.lang.Object r0 = r2.f24199b
            Ve.k r0 = (Ve.k) r0
            boolean r1 = r0.m()
            java.lang.Object r2 = r2.f24200c
            Ve.q r2 = (Ve.q) r2
            if (r1 == 0) goto L25
            Ve.F r2 = r2.f24203c
            r2.u()
            goto L54
        L25:
            Ve.b r1 = r2.f24202b     // Catch: java.lang.Exception -> L31 Ve.i -> L33
            java.lang.Object r0 = r1.c(r0)     // Catch: java.lang.Exception -> L31 Ve.i -> L33
            Ve.F r2 = r2.f24203c
            r2.r(r0)
            goto L54
        L31:
            r0 = move-exception
            goto L35
        L33:
            r0 = move-exception
            goto L3b
        L35:
            Ve.F r2 = r2.f24203c
            r2.t(r0)
            goto L54
        L3b:
            java.lang.Throwable r1 = r0.getCause()
            boolean r1 = r1 instanceof java.lang.Exception
            if (r1 == 0) goto L4f
            java.lang.Throwable r0 = r0.getCause()
            java.lang.Exception r0 = (java.lang.Exception) r0
            Ve.F r2 = r2.f24203c
            r2.t(r0)
            goto L54
        L4f:
            Ve.F r2 = r2.f24203c
            r2.t(r0)
        L54:
            return
    }
}
