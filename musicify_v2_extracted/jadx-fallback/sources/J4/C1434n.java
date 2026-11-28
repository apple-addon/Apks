package J4;

/* JADX INFO: renamed from: J4.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1434n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f8827a;

    public C1434n() {
            r1 = this;
            r1.<init>()
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            android.os.Handler r0 = android.os.Handler.createAsync(r0)
            r1.f8827a = r0
            return
    }

    public C1434n(J4.AbstractServiceC1423k3 r1) {
            r0 = this;
            r0.<init>()
            r0.f8827a = r1
            return
    }

    public void a(java.lang.Runnable r1) {
            r0 = this;
            java.lang.Object r0 = r0.f8827a
            android.os.Handler r0 = (android.os.Handler) r0
            r0.removeCallbacks(r1)
            return
    }

    public void b(java.lang.Runnable r1, long r2) {
            r0 = this;
            java.lang.Object r0 = r0.f8827a
            android.os.Handler r0 = (android.os.Handler) r0
            r0.postDelayed(r1, r2)
            return
    }
}
