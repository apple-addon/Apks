package C3;

import android.os.SystemClock;

/* JADX INFO: renamed from: C3.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0996n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q f1789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1790b;

    public C0996n() {
        this(InterfaceC0992j.f1768a);
    }

    public final synchronized void a() throws InterruptedException {
        while (!this.f1790b) {
            this.f1789a.getClass();
            wait();
        }
    }

    public final synchronized void b() {
        boolean z10 = false;
        while (!this.f1790b) {
            try {
                this.f1789a.getClass();
                wait();
            } catch (InterruptedException unused) {
                z10 = true;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    public final synchronized boolean c(long j10) {
        try {
            if (j10 <= 0) {
                return this.f1790b;
            }
            this.f1789a.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j11 = j10 + jElapsedRealtime;
            if (j11 < jElapsedRealtime) {
                b();
            } else {
                boolean z10 = false;
                while (!this.f1790b && jElapsedRealtime < j11) {
                    try {
                        this.f1789a.getClass();
                        wait(j11 - jElapsedRealtime);
                    } catch (InterruptedException unused) {
                        z10 = true;
                    }
                    this.f1789a.getClass();
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                }
                if (z10) {
                    Thread.currentThread().interrupt();
                }
            }
            return this.f1790b;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized boolean d() {
        if (this.f1790b) {
            return false;
        }
        this.f1790b = true;
        notifyAll();
        return true;
    }

    public C0996n(Q q2) {
        this.f1789a = q2;
    }
}
