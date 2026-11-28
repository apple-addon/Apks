package p196J4;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: J4.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2746n {

    /* JADX INFO: renamed from: a */
    public final Object f8931a;

    public C2746n() {
        this.f8931a = Handler.createAsync(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: a */
    public void m4519a(Runnable runnable) {
        ((Handler) this.f8931a).removeCallbacks(runnable);
    }

    /* JADX INFO: renamed from: b */
    public void m4520b(Runnable runnable, long j10) {
        ((Handler) this.f8931a).postDelayed(runnable, j10);
    }

    public C2746n(AbstractServiceC2732k3 abstractServiceC2732k3) {
        this.f8931a = abstractServiceC2732k3;
    }
}
