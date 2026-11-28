package p371Re;

import android.os.Process;
import java.util.AbstractQueue;
import java.util.concurrent.BlockingQueue;
import ne.C20856m;
import p000A.C0002c;

/* JADX INFO: renamed from: Re.S0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5203S0 extends Thread {

    /* JADX INFO: renamed from: a */
    public final Object f17851a;

    /* JADX INFO: renamed from: b */
    public final AbstractQueue f17852b;

    /* JADX INFO: renamed from: c */
    public boolean f17853c = false;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5184O0 f17854d;

    /* JADX WARN: Multi-variable type inference failed */
    public C5203S0(C5184O0 c5184o0, String str, BlockingQueue<C5189P0<?>> blockingQueue) {
        this.f17854d = c5184o0;
        C20856m.m27427h(blockingQueue);
        this.f17851a = new Object();
        this.f17852b = (AbstractQueue) blockingQueue;
        setName(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m7601a(InterruptedException interruptedException) {
        C5315m0 c5315m0Mo7589j = this.f17854d.mo7589j();
        c5315m0Mo7589j.f18227j.m7867a(interruptedException, C0002c.m10d(getName(), " was interrupted"));
    }

    /* JADX INFO: renamed from: b */
    public final void m7602b() {
        synchronized (this.f17854d.f17722j) {
            try {
                if (!this.f17853c) {
                    this.f17854d.f17723k.release();
                    this.f17854d.f17722j.notifyAll();
                    C5184O0 c5184o0 = this.f17854d;
                    if (this == c5184o0.f17716c) {
                        c5184o0.f17716c = null;
                    } else if (this == c5184o0.f17717d) {
                        c5184o0.f17717d = null;
                    } else {
                        c5184o0.mo7589j().f18224f.m7868b("Current scheduler thread is neither worker nor network");
                    }
                    this.f17853c = true;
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
                this.f17854d.f17723k.acquire();
                z10 = true;
            } catch (InterruptedException e10) {
                m7601a(e10);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                C5189P0 c5189p0 = (C5189P0) this.f17852b.poll();
                if (c5189p0 != null) {
                    Process.setThreadPriority(c5189p0.f17780b ? threadPriority : 10);
                    c5189p0.run();
                } else {
                    synchronized (this.f17851a) {
                        if (this.f17852b.peek() == null) {
                            this.f17854d.getClass();
                            try {
                                this.f17851a.wait(30000L);
                            } catch (InterruptedException e11) {
                                m7601a(e11);
                            }
                        }
                    }
                    synchronized (this.f17854d.f17722j) {
                        if (this.f17852b.peek() == null) {
                            m7602b();
                            m7602b();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            m7602b();
            throw th2;
        }
    }
}
