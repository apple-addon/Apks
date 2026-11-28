package p371Re;

import ie.AbstractC19168w;
import ie.C19169x;
import ie.ServiceConnectionC19165t;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Re.n2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5323n2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18245a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f18246b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f18247c;

    public /* synthetic */ RunnableC5323n2(ServiceConnectionC19165t serviceConnectionC19165t, AbstractC19168w abstractC19168w) {
        this.f18246b = serviceConnectionC19165t;
        this.f18247c = abstractC19168w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18245a) {
            case 0:
                synchronized (((AtomicReference) this.f18246b)) {
                    try {
                        try {
                            AtomicReference atomicReference = (AtomicReference) this.f18246b;
                            C5198R0 c5198r0 = ((C5155I1) this.f18247c).f18376a;
                            atomicReference.set(Integer.valueOf(c5198r0.f17823g.m7740m(c5198r0.m7594o().m7642p(), C5153I.f17573b0)));
                            ((AtomicReference) this.f18246b).notify();
                        } catch (Throwable th2) {
                            ((AtomicReference) this.f18246b).notify();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
            default:
                ServiceConnectionC19165t serviceConnectionC19165t = (ServiceConnectionC19165t) this.f18246b;
                int i10 = ((AbstractC19168w) this.f18247c).f61399a;
                synchronized (serviceConnectionC19165t) {
                    AbstractC19168w abstractC19168w = (AbstractC19168w) serviceConnectionC19165t.f61395e.get(i10);
                    if (abstractC19168w != null) {
                        serviceConnectionC19165t.f61395e.remove(i10);
                        abstractC19168w.m25391c(new C19169x("Timed out waiting for response", null));
                        serviceConnectionC19165t.m25387c();
                    }
                    break;
                }
                return;
        }
    }

    public RunnableC5323n2(C5155I1 c5155i1, AtomicReference atomicReference) {
        this.f18246b = atomicReference;
        this.f18247c = c5155i1;
    }
}
