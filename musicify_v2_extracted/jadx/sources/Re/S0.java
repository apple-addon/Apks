package Re;

import android.os.Process;
import java.util.AbstractQueue;
import java.util.concurrent.BlockingQueue;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class S0 extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f17622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractQueue f17623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17624c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ O0 f17625d;

    /* JADX WARN: Multi-variable type inference failed */
    public S0(O0 o10, String str, BlockingQueue<P0<?>> blockingQueue) {
        this.f17625d = o10;
        C5538m.h(blockingQueue);
        this.f17622a = new Object();
        this.f17623b = (AbstractQueue) blockingQueue;
        setName(str);
    }

    public final void a(InterruptedException interruptedException) {
        C1947m0 c1947m0J = this.f17625d.j();
        c1947m0J.f17994j.a(interruptedException, A.c.d(getName(), " was interrupted"));
    }

    public final void b() {
        synchronized (this.f17625d.f17496j) {
            try {
                if (!this.f17624c) {
                    this.f17625d.f17497k.release();
                    this.f17625d.f17496j.notifyAll();
                    O0 o10 = this.f17625d;
                    if (this == o10.f17490c) {
                        o10.f17490c = null;
                    } else if (this == o10.f17491d) {
                        o10.f17491d = null;
                    } else {
                        o10.j().f17991f.b("Current scheduler thread is neither worker nor network");
                    }
                    this.f17624c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z10 = false;
        while (!z10) {
            try {
                this.f17625d.f17497k.acquire();
                z10 = true;
            } catch (InterruptedException e10) {
                a(e10);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                P0 p8 = (P0) this.f17623b.poll();
                if (p8 != null) {
                    Process.setThreadPriority(p8.f17552b ? threadPriority : 10);
                    p8.run();
                } else {
                    synchronized (this.f17622a) {
                        if (this.f17623b.peek() == null) {
                            this.f17625d.getClass();
                            try {
                                this.f17622a.wait(30000L);
                            } catch (InterruptedException e11) {
                                a(e11);
                            }
                        }
                    }
                    synchronized (this.f17625d.f17496j) {
                        if (this.f17623b.peek() == null) {
                            b();
                            b();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            b();
            throw th2;
        }
    }
}
