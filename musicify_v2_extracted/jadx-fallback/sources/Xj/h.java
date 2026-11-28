package Xj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends Xj.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.Runnable f26487c;

    public h(java.lang.Runnable r1, long r2, boolean r4) {
            r0 = this;
            r0.<init>(r2, r4)
            r0.f26487c = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r0 = this;
            java.lang.Runnable r0 = r0.f26487c
            r0.run()
            return
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Task["
            r0.<init>(r1)
            java.lang.Runnable r1 = r4.f26487c
            java.lang.Class r2 = r1.getClass()
            java.lang.String r2 = r2.getSimpleName()
            r0.append(r2)
            r2 = 64
            r0.append(r2)
            java.lang.String r1 = Nj.K.e(r1)
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            long r2 = r4.f26485a
            r0.append(r2)
            r0.append(r1)
            boolean r4 = r4.f26486b
            if (r4 == 0) goto L34
            java.lang.String r4 = "Blocking"
            goto L36
        L34:
            java.lang.String r4 = "Non-blocking"
        L36:
            r1 = 93
            java.lang.String r4 = H.C1151a.f(r0, r4, r1)
            return r4
    }
}
