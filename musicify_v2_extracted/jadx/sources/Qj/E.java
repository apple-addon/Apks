package Qj;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.D f15950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1833h<T> f15952c;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$drop$2$1", f = "Limit.kt", l = {22}, m = "emit")
    public static final class a extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f15953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ E<T> f15954b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15955c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(E<? super T> e10, Continuation<? super a> continuation) {
            super(continuation);
            this.f15954b = e10;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f15953a = obj;
            this.f15955c |= Integer.MIN_VALUE;
            return this.f15954b.emit(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public E(kotlin.jvm.internal.D d10, int i10, InterfaceC1833h<? super T> interfaceC1833h) {
        this.f15950a = d10;
        this.f15951b = i10;
        this.f15952c = interfaceC1833h;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Qj.InterfaceC1833h
    public final Object emit(T t9, Continuation<? super Unit> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f15955c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f15955c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, continuation);
            }
        } else {
            aVar = new a(this, continuation);
        }
        Object obj = aVar.f15953a;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f15955c;
        if (i11 == 0) {
            p020ai.r.b(obj);
            kotlin.jvm.internal.D d10 = this.f15950a;
            int i12 = d10.f62967a;
            if (i12 < this.f15951b) {
                d10.f62967a = i12 + 1;
                return Unit.f62964a;
            }
            aVar.f15955c = 1;
            if (this.f15952c.emit(t9, aVar) == aVar2) {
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
