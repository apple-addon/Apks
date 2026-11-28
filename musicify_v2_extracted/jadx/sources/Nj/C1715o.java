package Nj;

import Uj.C2508g;
import Uj.C2509h;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Nj.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1715o extends AbstractC1731w0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C1709l<?> f13646e;

    public C1715o(C1709l<?> c1709l) {
        this.f13646e = c1709l;
    }

    @Override // Nj.AbstractC1731w0
    public final boolean i() {
        return true;
    }

    @Override // Nj.AbstractC1731w0
    public final void j(Throwable th2) {
        C1733x0 c1733x0H = h();
        C1709l<?> c1709l = this.f13646e;
        Throwable thP = c1709l.p(c1733x0H);
        if (c1709l.x()) {
            Continuation<?> continuation = c1709l.f13640d;
            kotlin.jvm.internal.l.e(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            C2508g c2508g = (C2508g) continuation;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C2508g.f22926h;
                Object obj = atomicReferenceFieldUpdater.get(c2508g);
                Uj.y yVar = C2509h.f22932b;
                if (kotlin.jvm.internal.l.c(obj, yVar)) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(c2508g, yVar, thP)) {
                        if (atomicReferenceFieldUpdater.get(c2508g) != yVar) {
                        }
                    }
                    return;
                } else {
                    if (obj instanceof Throwable) {
                        return;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(c2508g, obj, null)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(c2508g) == obj);
                }
            }
        }
        c1709l.q(thP);
        if (c1709l.x()) {
            return;
        }
        c1709l.n();
    }
}
