package p292Nj;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import p371Re.C5153I;
import p371Re.C5155I1;
import p371Re.C5198R0;

/* JADX INFO: renamed from: Nj.I0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC4057I0 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13742a = 0;

    /* JADX INFO: renamed from: b */
    public final Object f13743b;

    /* JADX INFO: renamed from: c */
    public final Object f13744c;

    public RunnableC4057I0(C5155I1 c5155i1, AtomicReference atomicReference) {
        this.f13743b = atomicReference;
        this.f13744c = c5155i1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f13742a) {
            case 0:
                ((C4111l) this.f13744c).m6236C((C4108j0) this.f13743b, Unit.f64582a);
                return;
            default:
                synchronized (((AtomicReference) this.f13743b)) {
                    try {
                        try {
                            AtomicReference atomicReference = (AtomicReference) this.f13743b;
                            C5198R0 c5198r0 = ((C5155I1) this.f13744c).f18376a;
                            atomicReference.set(Double.valueOf(c5198r0.f17823g.m7737h(c5198r0.m7594o().m7642p(), C5153I.f17576c0)));
                            ((AtomicReference) this.f13743b).notify();
                        } catch (Throwable th2) {
                            ((AtomicReference) this.f13743b).notify();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
        }
    }

    public RunnableC4057I0(C4108j0 c4108j0, C4111l c4111l) {
        this.f13743b = c4108j0;
        this.f13744c = c4111l;
    }
}
