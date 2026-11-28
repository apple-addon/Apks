package Nj;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class U0<T> extends Uj.u<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ThreadLocal<Pair<p108ei.e, Object>> f13589e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public U0(Continuation continuation, p108ei.e eVar) {
        V0 v9 = V0.f13591a;
        super(continuation, eVar.get(v9) == null ? eVar.plus(v9) : eVar);
        this.f13589e = new ThreadLocal<>();
        if (continuation.getContext().get(ei.d.a.f57340a) instanceof C) {
            return;
        }
        Object objC = Uj.C.c(eVar, null);
        Uj.C.a(eVar, objC);
        F0(eVar, objC);
    }

    @Override // Uj.u
    public final void C0() {
        E0();
    }

    public final boolean D0() {
        boolean z10 = this.threadLocalIsSet && this.f13589e.get() == null;
        this.f13589e.remove();
        return !z10;
    }

    public final void E0() {
        if (this.threadLocalIsSet) {
            Pair<p108ei.e, Object> pair = this.f13589e.get();
            if (pair != null) {
                Uj.C.a(pair.component1(), pair.component2());
            }
            this.f13589e.remove();
        }
    }

    public final void F0(p108ei.e eVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f13589e.set(new Pair<>(eVar, obj));
    }

    @Override // Uj.u, Nj.C1733x0
    public final void M(Object obj) {
        E0();
        Object objF = Eg.b.f(obj);
        Continuation<T> continuation = this.f22960d;
        p108ei.e context = continuation.getContext();
        Object objC = Uj.C.c(context, null);
        U0<?> u0C = objC != Uj.C.f22905a ? A.c(continuation, context, objC) : null;
        try {
            continuation.resumeWith(objF);
            Unit unit = Unit.f62964a;
        } finally {
            if (u0C == null || u0C.D0()) {
                Uj.C.a(context, objC);
            }
        }
    }
}
