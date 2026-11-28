package p376Rj;

import ai.C8540q;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18776d;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1728s;
import p170I.C2067N;
import p292Nj.C4130u0;
import p355Qj.InterfaceC4866h;
import p625ei.C18311f;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Rj.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5508w<T> extends AbstractC18775c implements InterfaceC4866h<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4866h<T> f18777a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18310e f18778b;

    /* JADX INFO: renamed from: c */
    public final int f18779c;

    /* JADX INFO: renamed from: d */
    public InterfaceC18310e f18780d;

    /* JADX INFO: renamed from: e */
    public Continuation<? super Unit> f18781e;

    /* JADX WARN: Multi-variable type inference failed */
    public C5508w(InterfaceC4866h<? super T> interfaceC4866h, InterfaceC18310e interfaceC18310e) {
        super(C5504s.f18771a, C18311f.f58862a);
        this.f18777a = interfaceC4866h;
        this.f18778b = interfaceC18310e;
        this.f18779c = ((Number) interfaceC18310e.fold(0, new C5507v(0))).intValue();
    }

    /* JADX INFO: renamed from: c */
    public final Object m8120c(Continuation<? super Unit> continuation, T t9) {
        InterfaceC18310e context = continuation.getContext();
        C4130u0.m6265i(context);
        InterfaceC18310e interfaceC18310e = this.f18780d;
        if (interfaceC18310e != context) {
            if (interfaceC18310e instanceof C5500o) {
                throw new IllegalStateException(C1728s.m2962l("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((C5500o) interfaceC18310e).f18766b + ", but then emission attempt of value '" + t9 + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.fold(0, new C2067N(this, 3))).intValue() != this.f18779c) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f18778b + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f18780d = context;
        }
        this.f18781e = continuation;
        C5509x.a aVar = C5509x.f18782a;
        InterfaceC4866h<T> interfaceC4866h = this.f18777a;
        C19981l.m26523e(interfaceC4866h, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        aVar.getClass();
        Object objEmit = interfaceC4866h.emit(t9, this);
        if (!C19981l.m26521c(objEmit, EnumC18475a.COROUTINE_SUSPENDED)) {
            this.f18781e = null;
        }
        return objEmit;
    }

    @Override // p355Qj.InterfaceC4866h
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        try {
            Object objM8120c = m8120c(continuation, t9);
            return objM8120c == EnumC18475a.COROUTINE_SUSPENDED ? objM8120c : Unit.f64582a;
        } catch (Throwable th2) {
            this.f18780d = new C5500o(continuation.getContext(), th2);
            throw th2;
        }
    }

    @Override // gi.AbstractC18773a, gi.InterfaceC18776d
    public final InterfaceC18776d getCallerFrame() {
        Continuation<? super Unit> continuation = this.f18781e;
        if (continuation instanceof InterfaceC18776d) {
            return (InterfaceC18776d) continuation;
        }
        return null;
    }

    @Override // gi.AbstractC18775c, kotlin.coroutines.Continuation
    public final InterfaceC18310e getContext() {
        InterfaceC18310e interfaceC18310e = this.f18780d;
        return interfaceC18310e == null ? C18311f.f58862a : interfaceC18310e;
    }

    @Override // gi.AbstractC18773a
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Throwable thM11032a = C8540q.m11032a(obj);
        if (thM11032a != null) {
            this.f18780d = new C5500o(getContext(), thM11032a);
        }
        Continuation<? super Unit> continuation = this.f18781e;
        if (continuation != null) {
            continuation.resumeWith(obj);
        }
        return EnumC18475a.COROUTINE_SUSPENDED;
    }
}
