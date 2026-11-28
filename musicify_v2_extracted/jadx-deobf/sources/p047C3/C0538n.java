package p047C3;

import android.os.SystemClock;

/* JADX INFO: renamed from: C3.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0538n {

    /* JADX INFO: renamed from: a */
    public final C0503Q f1783a;

    /* JADX INFO: renamed from: b */
    public boolean f1784b;

    public C0538n() {
        this(InterfaceC0530j.f1762a);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m1035a() throws InterruptedException {
        while (!this.f1784b) {
            this.f1783a.getClass();
            wait();
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m1036b() {
        boolean z10 = false;
        while (!this.f1784b) {
            try {
                this.f1783a.getClass();
                wait();
            } catch (InterruptedException unused) {
                z10 = true;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized boolean m1037c(long j10) {
        try {
            if (j10 <= 0) {
                return this.f1784b;
            }
            this.f1783a.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j11 = j10 + jElapsedRealtime;
            if (j11 < jElapsedRealtime) {
                m1036b();
            } else {
                boolean z10 = false;
                while (!this.f1784b && jElapsedRealtime < j11) {
                    try {
                        this.f1783a.getClass();
                        wait(j11 - jElapsedRealtime);
                    } catch (InterruptedException unused) {
                        z10 = true;
                    }
                    this.f1783a.getClass();
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                }
                if (z10) {
                    Thread.currentThread().interrupt();
                }
            }
            return this.f1784b;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized boolean m1038d() {
        if (this.f1784b) {
            return false;
        }
        this.f1784b = true;
        notifyAll();
        return true;
    }

    public C0538n(C0503Q c0503q) {
        this.f1783a = c0503q;
    }
}
