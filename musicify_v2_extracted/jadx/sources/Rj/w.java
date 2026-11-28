package Rj;

import I.N;
import Nj.C1727u0;
import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w<T> extends p150gi.c implements InterfaceC1833h<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1833h<T> f18536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p108ei.e f18537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p108ei.e f18539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Continuation<? super Unit> f18540e;

    /* JADX WARN: Multi-variable type inference failed */
    public w(InterfaceC1833h<? super T> interfaceC1833h, p108ei.e eVar) {
        super(s.f18530a, p108ei.f.f57341a);
        this.f18536a = interfaceC1833h;
        this.f18537b = eVar;
        this.f18538c = ((Number) eVar.fold(0, new v(0))).intValue();
    }

    public final Object c(Continuation<? super Unit> continuation, T t9) {
        p108ei.e context = continuation.getContext();
        C1727u0.i(context);
        p108ei.e eVar = this.f18539d;
        if (eVar != context) {
            if (eVar instanceof o) {
                throw new IllegalStateException(Gj.s.l("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((o) eVar).f18525b + ", but then emission attempt of value '" + t9 + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.fold(0, new N(this, 3))).intValue() != this.f18538c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f18537b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f18539d = context;
        }
        this.f18540e = continuation;
        x.a aVar = x.f18541a;
        InterfaceC1833h<T> interfaceC1833h = this.f18536a;
        kotlin.jvm.internal.l.e(interfaceC1833h, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        aVar.getClass();
        Object objEmit = interfaceC1833h.emit(t9, this);
        if (!kotlin.jvm.internal.l.c(objEmit, p129fi.a.COROUTINE_SUSPENDED)) {
            this.f18540e = null;
        }
        return objEmit;
    }

    @Override // Qj.InterfaceC1833h
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        try {
            Object objC = c(continuation, t9);
            return objC == p129fi.a.COROUTINE_SUSPENDED ? objC : Unit.f62964a;
        } catch (Throwable th2) {
            this.f18539d = new o(continuation.getContext(), th2);
            throw th2;
        }
    }

    @Override // p150gi.a, p150gi.d
    public final p150gi.d getCallerFrame() {
        Continuation<? super Unit> continuation = this.f18540e;
        if (continuation instanceof p150gi.d) {
            return (p150gi.d) continuation;
        }
        return null;
    }

    @Override // p150gi.c, kotlin.coroutines.Continuation
    public final p108ei.e getContext() {
        p108ei.e eVar = this.f18539d;
        return eVar == null ? p108ei.f.f57341a : eVar;
    }

    @Override // p150gi.a
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Throwable thA = p020ai.q.a(obj);
        if (thA != null) {
            this.f18539d = new o(getContext(), thA);
        }
        Continuation<? super Unit> continuation = this.f18540e;
        if (continuation != null) {
            continuation.resumeWith(obj);
        }
        return p129fi.a.COROUTINE_SUSPENDED;
    }
}
