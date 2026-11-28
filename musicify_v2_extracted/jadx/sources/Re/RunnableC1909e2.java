package Re;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Re.e2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1909e2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f17816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I1 f17817b;

    public RunnableC1909e2(I1 i10, AtomicReference atomicReference) {
        this.f17816a = atomicReference;
        this.f17817b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f17816a) {
            try {
                try {
                    AtomicReference atomicReference = this.f17816a;
                    R0 r10 = this.f17817b.f18141a;
                    C1931j c1931j = r10.f17595g;
                    String strP = r10.o().p();
                    c1931j.getClass();
                    atomicReference.set(c1931j.p(strP, I.f17346Z));
                    this.f17816a.notify();
                } catch (Throwable th2) {
                    this.f17816a.notify();
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
