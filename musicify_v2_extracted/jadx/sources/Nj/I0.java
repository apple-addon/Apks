package Nj;

import Re.I1;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13568a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f13570c;

    public I0(I1 i10, AtomicReference atomicReference) {
        this.f13569b = atomicReference;
        this.f13570c = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13568a) {
            case 0:
                ((C1709l) this.f13570c).C((C1706j0) this.f13569b, Unit.f62964a);
                return;
            default:
                synchronized (((AtomicReference) this.f13569b)) {
                    try {
                        try {
                            AtomicReference atomicReference = (AtomicReference) this.f13569b;
                            Re.R0 r10 = ((I1) this.f13570c).f18141a;
                            atomicReference.set(Double.valueOf(r10.f17595g.h(r10.o().p(), Re.I.f17355c0)));
                            ((AtomicReference) this.f13569b).notify();
                        } catch (Throwable th2) {
                            ((AtomicReference) this.f13569b).notify();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
        }
    }

    public I0(C1706j0 c1706j0, C1709l c1709l) {
        this.f13569b = c1706j0;
        this.f13570c = c1709l;
    }
}
