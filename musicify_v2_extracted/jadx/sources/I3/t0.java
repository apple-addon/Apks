package I3;

import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7160a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Looper f7161b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HandlerThread f7162c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7163d = 0;

    public final void a() {
        HandlerThread handlerThread;
        synchronized (this.f7160a) {
            try {
                F3.m.y(this.f7163d > 0);
                int i10 = this.f7163d - 1;
                this.f7163d = i10;
                if (i10 == 0 && (handlerThread = this.f7162c) != null) {
                    handlerThread.quit();
                    this.f7162c = null;
                    this.f7161b = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
