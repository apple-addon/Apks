package N4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ N4.v.a f12909a;

    public u(N4.v.a r1) {
            r0 = this;
            r0.<init>()
            r0.f12909a = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            N4.v$a r4 = r4.f12909a
            android.util.SparseArray<N4.m$c> r4 = r4.f12925h
            int r0 = r4.size()
            r1 = 0
        L9:
            if (r1 >= r0) goto L18
            java.lang.Object r2 = r4.valueAt(r1)
            N4.m$c r2 = (N4.m.c) r2
            r3 = 0
            r2.a(r3)
            int r1 = r1 + 1
            goto L9
        L18:
            r4.clear()
            return
    }
}
