package p436Uj;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p129G.C1477b;
import p195J3.C2533x;
import p292Nj.AbstractC4044C;
import p292Nj.C4048E;
import p292Nj.C4064M;
import p292Nj.C4111l;
import p292Nj.InterfaceC4070P;
import p292Nj.InterfaceC4090a0;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Uj.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6883j extends AbstractC4044C implements InterfaceC4070P {

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f23225h = AtomicIntegerFieldUpdater.newUpdater(C6883j.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4070P f23226b;

    /* JADX INFO: renamed from: c */
    public final AbstractC4044C f23227c;

    /* JADX INFO: renamed from: d */
    public final int f23228d;

    /* JADX INFO: renamed from: e */
    public final String f23229e;

    /* JADX INFO: renamed from: f */
    public final C6887n<Runnable> f23230f;

    /* JADX INFO: renamed from: g */
    public final Object f23231g;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX INFO: renamed from: Uj.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public Runnable f23232a;

        public a(Runnable runnable) {
            this.f23232a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10 = 0;
            while (true) {
                try {
                    this.f23232a.run();
                } catch (Throwable th2) {
                    C4048E.m6138a(C18311f.f58862a, th2);
                }
                try {
                    Runnable runnableM9254z0 = C6883j.this.m9254z0();
                    if (runnableM9254z0 == null) {
                        return;
                    }
                    this.f23232a = runnableM9254z0;
                    i10++;
                    if (i10 >= 16) {
                        C6883j c6883j = C6883j.this;
                        if (C6881h.m9251c(c6883j.f23227c, c6883j)) {
                            C6883j c6883j2 = C6883j.this;
                            C6881h.m9250b(c6883j2.f23227c, c6883j2, this);
                            return;
                        }
                    }
                } catch (Throwable th3) {
                    C6883j c6883j3 = C6883j.this;
                    synchronized (c6883j3.f23231g) {
                        C6883j.f23225h.decrementAndGet(c6883j3);
                        throw th3;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C6883j(AbstractC4044C abstractC4044C, int i10, String str) {
        InterfaceC4070P interfaceC4070P = abstractC4044C instanceof InterfaceC4070P ? (InterfaceC4070P) abstractC4044C : null;
        this.f23226b = interfaceC4070P == null ? C4064M.f13747a : interfaceC4070P;
        this.f23227c = abstractC4044C;
        this.f23228d = i10;
        this.f23229e = str;
        this.f23230f = new C6887n<>();
        this.f23231g = new Object();
    }

    /* JADX INFO: renamed from: A0 */
    public final boolean m9253A0() {
        synchronized (this.f23231g) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f23225h;
            if (atomicIntegerFieldUpdater.get(this) >= this.f23228d) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: c0 */
    public final void mo6124c0(InterfaceC18310e interfaceC18310e, Runnable runnable) {
        Runnable runnableM9254z0;
        this.f23230f.m9260a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f23225h;
        if (atomicIntegerFieldUpdater.get(this) >= this.f23228d || !m9253A0() || (runnableM9254z0 = m9254z0()) == null) {
            return;
        }
        try {
            C6881h.m9250b(this.f23227c, this, new a(runnableM9254z0));
        } catch (Throwable th2) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th2;
        }
    }

    @Override // p292Nj.InterfaceC4070P
    /* JADX INFO: renamed from: h */
    public final InterfaceC4090a0 mo6167h(long j10, Runnable runnable, InterfaceC18310e interfaceC18310e) {
        return this.f23226b.mo6167h(j10, runnable, interfaceC18310e);
    }

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: l0 */
    public final void mo6125l0(InterfaceC18310e interfaceC18310e, Runnable runnable) {
        Runnable runnableM9254z0;
        this.f23230f.m9260a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f23225h;
        if (atomicIntegerFieldUpdater.get(this) >= this.f23228d || !m9253A0() || (runnableM9254z0 = m9254z0()) == null) {
            return;
        }
        try {
            this.f23227c.mo6125l0(this, new a(runnableM9254z0));
        } catch (Throwable th2) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th2;
        }
    }

    @Override // p292Nj.InterfaceC4070P
    /* JADX INFO: renamed from: n */
    public final void mo6173n(long j10, C4111l c4111l) {
        this.f23226b.mo6173n(j10, c4111l);
    }

    @Override // p292Nj.AbstractC4044C
    public final String toString() {
        String str = this.f23229e;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f23227c);
        sb2.append(".limitedParallelism(");
        return C2533x.m4043d(sb2, this.f23228d, ')');
    }

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: v0 */
    public final AbstractC4044C mo6127v0(int i10, String str) {
        C1477b.m2532f(i10);
        return i10 >= this.f23228d ? this : super.mo6127v0(i10, null);
    }

    /* JADX INFO: renamed from: z0 */
    public final Runnable m9254z0() {
        while (true) {
            Runnable runnableM9263d = this.f23230f.m9263d();
            if (runnableM9263d != null) {
                return runnableM9263d;
            }
            synchronized (this.f23231g) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f23225h;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f23230f.m9262c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }
}
