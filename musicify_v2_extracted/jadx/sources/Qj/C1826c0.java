package Qj;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Qj.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1826c0<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h<p042bi.A<? extends T>> f16081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.D f16082b;

    /* JADX INFO: renamed from: Qj.c0$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$1$1", f = "Transform.kt", l = {67}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f16083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C1826c0<T> f16084b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f16085c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C1826c0<? super T> c1826c0, Continuation<? super a> continuation) {
            super(continuation);
            this.f16084b = c1826c0;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f16083a = obj;
            this.f16085c |= Integer.MIN_VALUE;
            return this.f16084b.emit(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1826c0(InterfaceC1833h<? super p042bi.A<? extends T>> interfaceC1833h, kotlin.jvm.internal.D d10) {
        this.f16081a = interfaceC1833h;
        this.f16082b = d10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Qj.InterfaceC1833h
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f16085c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f16085c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f16083a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f16085c;
        if (i11 == 0) {
            p020ai.r.b(obj);
            kotlin.jvm.internal.D d10 = this.f16082b;
            int i12 = d10.f62967a;
            d10.f62967a = i12 + 1;
            if (i12 < 0) {
                throw new ArithmeticException("Index overflow has happened");
            }
            p042bi.A<? extends T> a10 = new p042bi.A<>(i12, t9);
            aVar.f16085c = 1;
            if (this.f16081a.emit(a10, aVar) == aVar2) {
                return aVar2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
