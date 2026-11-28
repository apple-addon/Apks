package p376Rj;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p334Pj.InterfaceC4694t;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Rj.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlinx.coroutines.flow.internal.ChannelFlow$collectToFun$1", m24904f = "ChannelFlow.kt", m24905l = {56}, m24906m = "invokeSuspend")
public final class C5491f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4694t<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f18712a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f18713b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC5492g<Object> f18714c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5491f(AbstractC5492g<Object> abstractC5492g, Continuation<? super C5491f> continuation) {
        super(2, continuation);
        this.f18714c = abstractC5492g;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5491f c5491f = new C5491f(this.f18714c, continuation);
        c5491f.f18713b = obj;
        return c5491f;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4694t<Object> interfaceC4694t, Continuation<? super Unit> continuation) {
        return ((C5491f) create(interfaceC4694t, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f18712a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4694t<? super Object> interfaceC4694t = (InterfaceC4694t) this.f18713b;
            this.f18712a = 1;
            if (this.f18714c.mo7099f(interfaceC4694t, this) == enumC18475a) {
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
