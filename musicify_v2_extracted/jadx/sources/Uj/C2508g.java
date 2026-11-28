package Uj;

import Nj.AbstractC1696e0;
import Nj.C1726u;
import Nj.K;
import Nj.N0;
import Nj.W;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Uj.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2508g<T> extends W<T> implements p150gi.d, Continuation<T> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f22926h = AtomicReferenceFieldUpdater.newUpdater(C2508g.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Nj.C f22927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p150gi.c f22928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f22929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f22930g;

    public C2508g(Nj.C c10, p150gi.c cVar) {
        super(-1);
        this.f22927d = c10;
        this.f22928e = cVar;
        this.f22929f = C2509h.f22931a;
        this.f22930g = C.b(cVar.getContext());
    }

    @Override // p150gi.d
    public final p150gi.d getCallerFrame() {
        p150gi.c cVar = this.f22928e;
        if (cVar != null) {
            return cVar;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final p108ei.e getContext() {
        return this.f22928e.getContext();
    }

    @Override // Nj.W
    public final Object j() {
        Object obj = this.f22929f;
        this.f22929f = C2509h.f22931a;
        return obj;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thA = p020ai.q.a(obj);
        Object c1726u = thA == null ? obj : new C1726u(thA, false);
        p150gi.c cVar = this.f22928e;
        p108ei.e context = cVar.getContext();
        Nj.C c10 = this.f22927d;
        if (C2509h.c(c10, context)) {
            this.f22929f = c1726u;
            this.f13592c = 0;
            C2509h.b(c10, cVar.getContext(), this);
            return;
        }
        AbstractC1696e0 abstractC1696e0A = N0.a();
        if (abstractC1696e0A.f13617b >= 4294967296L) {
            this.f22929f = c1726u;
            this.f13592c = 0;
            abstractC1696e0A.A0(this);
            return;
        }
        abstractC1696e0A.D0(true);
        try {
            p108ei.e context2 = cVar.getContext();
            Object objC = C.c(context2, this.f22930g);
            try {
                cVar.resumeWith(obj);
                Unit unit = Unit.f62964a;
                C.a(context2, objC);
                while (abstractC1696e0A.M0()) {
                }
            } catch (Throwable th2) {
                C.a(context2, objC);
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                i(th3);
            } finally {
                abstractC1696e0A.z0(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f22927d + ", " + K.l(this.f22928e) + ']';
    }

    @Override // Nj.W
    public final Continuation<T> b() {
        return this;
    }
}
