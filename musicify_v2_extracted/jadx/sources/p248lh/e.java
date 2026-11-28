package p248lh;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f64504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f64505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f64506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f64507d;

    public e(b bVar, Looper looper) {
        super(looper);
        this.f64506c = bVar;
        this.f64505b = 10;
        this.f64504a = new h();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                g gVarB = this.f64504a.b();
                if (gVarB == null) {
                    synchronized (this) {
                        gVarB = this.f64504a.b();
                        if (gVarB == null) {
                            this.f64507d = false;
                            return;
                        }
                    }
                }
                this.f64506c.c(gVarB);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.f64505b);
            if (!sendMessage(obtainMessage())) {
                throw new d("Could not send handler message");
            }
            this.f64507d = true;
        } catch (Throwable th2) {
            this.f64507d = false;
            throw th2;
        }
    }
}
