package p376Rj;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4866h;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;

/* JADX INFO: renamed from: Rj.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.internal.FlowCoroutineKt$scopedFlow$1$1", m24904f = "FlowCoroutine.kt", m24905l = {47}, m24906m = "invokeSuspend")
public final class C5502q extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f18767a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f18768b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC18781i f18769c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC4866h<Object> f18770d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5502q(InterfaceC21238q<? super InterfaceC4052G, ? super InterfaceC4866h<Object>, ? super Continuation<? super Unit>, ? extends Object> interfaceC21238q, InterfaceC4866h<Object> interfaceC4866h, Continuation<? super C5502q> continuation) {
        super(2, continuation);
        this.f18769c = (AbstractC18781i) interfaceC21238q;
        this.f18770d = interfaceC4866h;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [gi.i, oi.q] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5502q c5502q = new C5502q(this.f18769c, this.f18770d, continuation);
        c5502q.f18768b = obj;
        return c5502q;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C5502q) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.q] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f18767a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f18768b;
            this.f18767a = 1;
            if (this.f18769c.invoke(interfaceC4052G, this.f18770d, this) == enumC18475a) {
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
