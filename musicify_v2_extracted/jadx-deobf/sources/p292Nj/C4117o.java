package p292Nj;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p436Uj.C6880g;
import p436Uj.C6881h;
import p436Uj.C6898y;

/* JADX INFO: renamed from: Nj.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4117o extends AbstractC4134w0 {

    /* JADX INFO: renamed from: e */
    public final C4111l<?> f13820e;

    public C4117o(C4111l<?> c4111l) {
        this.f13820e = c4111l;
    }

    @Override // p292Nj.AbstractC4134w0
    /* JADX INFO: renamed from: i */
    public final boolean mo6140i() {
        return true;
    }

    @Override // p292Nj.AbstractC4134w0
    /* JADX INFO: renamed from: j */
    public final void mo6141j(Throwable th2) {
        C4136x0 c4136x0M6275h = m6275h();
        C4111l<?> c4111l = this.f13820e;
        Throwable thMo6243p = c4111l.mo6243p(c4136x0M6275h);
        if (c4111l.m6250x()) {
            Continuation<?> continuation = c4111l.f13814d;
            C19981l.m26523e(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            C6880g c6880g = (C6880g) continuation;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C6880g.f23218h;
                Object obj = atomicReferenceFieldUpdater.get(c6880g);
                C6898y c6898y = C6881h.f23224b;
                if (C19981l.m26521c(obj, c6898y)) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(c6880g, c6898y, thMo6243p)) {
                        if (atomicReferenceFieldUpdater.get(c6880g) != c6898y) {
                        }
                    }
                    return;
                } else {
                    if (obj instanceof Throwable) {
                        return;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(c6880g, obj, null)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(c6880g) == obj);
                }
            }
        }
        c4111l.mo6231q(thMo6243p);
        if (c4111l.m6250x()) {
            return;
        }
        c4111l.m6241n();
    }
}
