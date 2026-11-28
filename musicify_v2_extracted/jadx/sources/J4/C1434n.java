package J4;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: J4.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1434n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8827a;

    public C1434n() {
        this.f8827a = Handler.createAsync(Looper.getMainLooper());
    }

    public void a(Runnable runnable) {
        ((Handler) this.f8827a).removeCallbacks(runnable);
    }

    public void b(Runnable runnable, long j10) {
        ((Handler) this.f8827a).postDelayed(runnable, j10);
    }

    public C1434n(AbstractServiceC1423k3 abstractServiceC1423k3) {
        this.f8827a = abstractServiceC1423k3;
    }
}
