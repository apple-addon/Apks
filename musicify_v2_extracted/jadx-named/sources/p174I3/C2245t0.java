package p174I3;

import android.os.HandlerThread;
import android.os.Looper;
import p112F3.C1255m;

/* JADX INFO: renamed from: I3.t0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2245t0 {

    /* JADX INFO: renamed from: a */
    public final Object f7233a = new Object();

    /* JADX INFO: renamed from: b */
    public Looper f7234b = null;

    /* JADX INFO: renamed from: c */
    public HandlerThread f7235c = null;

    /* JADX INFO: renamed from: d */
    public int f7236d = 0;

    /* JADX INFO: renamed from: a */
    public final void m3615a() {
        HandlerThread handlerThread;
        synchronized (this.f7233a) {
            try {
                C1255m.m2211y(this.f7236d > 0);
                int i10 = this.f7236d - 1;
                this.f7236d = i10;
                if (i10 == 0 && (handlerThread = this.f7235c) != null) {
                    handlerThread.quit();
                    this.f7235c = null;
                    this.f7234b = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
