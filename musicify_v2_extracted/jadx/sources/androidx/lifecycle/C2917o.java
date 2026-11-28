package androidx.lifecycle;

import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.lifecycle.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.lifecycle.FlowLiveDataConversions$asLiveData$1", f = "FlowLiveData.kt", l = {78}, m = "invokeSuspend", v = 1)
public final class C2917o extends p150gi.i implements p308oi.p<I<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f31586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g<Object> f31587c;

    /* JADX INFO: renamed from: androidx.lifecycle.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC1833h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ I<T> f31588a;

        public a(I<T> i10) {
            this.f31588a = i10;
        }

        @Override // Qj.InterfaceC1833h
        public final Object emit(T t9, Continuation<? super Unit> continuation) {
            Object objEmit = this.f31588a.emit(t9, continuation);
            return objEmit == p129fi.a.COROUTINE_SUSPENDED ? objEmit : Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2917o(InterfaceC1832g<Object> interfaceC1832g, Continuation<? super C2917o> continuation) {
        super(2, continuation);
        this.f31587c = interfaceC1832g;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2917o c2917o = new C2917o(this.f31587c, continuation);
        c2917o.f31586b = obj;
        return c2917o;
    }

    @Override // p308oi.p
    public final Object invoke(I<Object> i10, Continuation<? super Unit> continuation) {
        return ((C2917o) create(i10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f31585a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            a aVar2 = new a((I) this.f31586b);
            this.f31585a = 1;
            if (this.f31587c.collect(aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
