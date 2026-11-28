package p753lh;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: renamed from: lh.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class HandlerC20393e extends Handler {

    /* JADX INFO: renamed from: a */
    public final C20396h f66150a;

    /* JADX INFO: renamed from: b */
    public final int f66151b;

    /* JADX INFO: renamed from: c */
    public final C20390b f66152c;

    /* JADX INFO: renamed from: d */
    public boolean f66153d;

    public HandlerC20393e(C20390b c20390b, Looper looper) {
        super(looper);
        this.f66152c = c20390b;
        this.f66151b = 10;
        this.f66150a = new C20396h();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            do {
                C20395g c20395gM26876b = this.f66150a.m26876b();
                if (c20395gM26876b == null) {
                    synchronized (this) {
                        c20395gM26876b = this.f66150a.m26876b();
                        if (c20395gM26876b == null) {
                            this.f66153d = false;
                            return;
                        }
                    }
                }
                this.f66152c.m26864c(c20395gM26876b);
            } while (SystemClock.uptimeMillis() - jUptimeMillis < this.f66151b);
            if (!sendMessage(obtainMessage())) {
                throw new C20392d("Could not send handler message");
            }
            this.f66153d = true;
        } catch (Throwable th2) {
            this.f66153d = false;
            throw th2;
        }
    }
}
