package p371Re;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Re.e2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5269e2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f18047a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5155I1 f18048b;

    public RunnableC5269e2(C5155I1 c5155i1, AtomicReference atomicReference) {
        this.f18047a = atomicReference;
        this.f18048b = c5155i1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f18047a) {
            try {
                try {
                    AtomicReference atomicReference = this.f18047a;
                    C5198R0 c5198r0 = this.f18048b.f18376a;
                    C5296j c5296j = c5198r0.f17823g;
                    String strM7642p = c5198r0.m7594o().m7642p();
                    c5296j.getClass();
                    atomicReference.set(c5296j.m7743p(strM7642p, C5153I.f17567Z));
                    this.f18047a.notify();
                } catch (Throwable th2) {
                    this.f18047a.notify();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
