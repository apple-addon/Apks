package androidx.lifecycle;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.lifecycle.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.lifecycle.FlowLiveDataConversions$asLiveData$1", m24904f = "FlowLiveData.kt", m24905l = {78}, m24906m = "invokeSuspend", m24907v = 1)
public final class C9181o extends AbstractC18781i implements InterfaceC21237p<InterfaceC9139I<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f32050a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f32051b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4864g<Object> f32052c;

    /* JADX INFO: renamed from: androidx.lifecycle.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC4866h {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC9139I<T> f32053a;

        public a(InterfaceC9139I<T> interfaceC9139I) {
            this.f32053a = interfaceC9139I;
        }

        @Override // p355Qj.InterfaceC4866h
        public final Object emit(T t9, Continuation<? super Unit> continuation) {
            Object objEmit = this.f32053a.emit(t9, continuation);
            return objEmit == EnumC18475a.COROUTINE_SUSPENDED ? objEmit : Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9181o(InterfaceC4864g<Object> interfaceC4864g, Continuation<? super C9181o> continuation) {
        super(2, continuation);
        this.f32052c = interfaceC4864g;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C9181o c9181o = new C9181o(this.f32052c, continuation);
        c9181o.f32051b = obj;
        return c9181o;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC9139I<Object> interfaceC9139I, Continuation<? super Unit> continuation) {
        return ((C9181o) create(interfaceC9139I, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f32050a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            a aVar = new a((InterfaceC9139I) this.f32051b);
            this.f32050a = 1;
            if (this.f32052c.collect(aVar, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
