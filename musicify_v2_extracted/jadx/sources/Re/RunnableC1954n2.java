package Re;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Re.n2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1954n2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18011a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18013c;

    public /* synthetic */ RunnableC1954n2(p186ie.t tVar, p186ie.w wVar) {
        this.f18012b = tVar;
        this.f18013c = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18011a) {
            case 0:
                synchronized (((AtomicReference) this.f18012b)) {
                    try {
                        try {
                            AtomicReference atomicReference = (AtomicReference) this.f18012b;
                            R0 r10 = ((I1) this.f18013c).f18141a;
                            atomicReference.set(Integer.valueOf(r10.f17595g.m(r10.o().p(), I.f17352b0)));
                            ((AtomicReference) this.f18012b).notify();
                        } catch (Throwable th2) {
                            ((AtomicReference) this.f18012b).notify();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
            default:
                p186ie.t tVar = (p186ie.t) this.f18012b;
                int i10 = ((p186ie.w) this.f18013c).f59831a;
                synchronized (tVar) {
                    p186ie.w wVar = (p186ie.w) tVar.f59827e.get(i10);
                    if (wVar != null) {
                        tVar.f59827e.remove(i10);
                        wVar.c(new p186ie.x("Timed out waiting for response", null));
                        tVar.c();
                    }
                    break;
                }
                return;
        }
    }

    public RunnableC1954n2(I1 i10, AtomicReference atomicReference) {
        this.f18012b = atomicReference;
        this.f18013c = i10;
    }
}
