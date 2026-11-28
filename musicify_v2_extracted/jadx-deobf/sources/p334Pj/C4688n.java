package p334Pj;

import ai.C8540q;
import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Pj.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "kotlinx.coroutines.channels.ChannelsKt__ChannelsKt$trySendBlocking$2", m24904f = "Channels.kt", m24905l = {39}, m24906m = "invokeSuspend")
public final class C4688n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C4686l<? extends Unit>>, Object> {

    /* JADX INFO: renamed from: a */
    public int f15743a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f15744b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4697w<Object> f15745c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f15746d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4688n(InterfaceC4697w<Object> interfaceC4697w, Object obj, Continuation<? super C4688n> continuation) {
        super(2, continuation);
        this.f15745c = interfaceC4697w;
        this.f15746d = obj;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4688n c4688n = new C4688n(this.f15745c, this.f15746d, continuation);
        c4688n.f15744b = obj;
        return c4688n;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C4686l<? extends Unit>> continuation) {
        return ((C4688n) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Object objM11033a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f15743a;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4697w<Object> interfaceC4697w = this.f15745c;
                Object obj2 = this.f15746d;
                this.f15743a = 1;
                if (interfaceC4697w.mo6942I(obj2, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            objM11033a = Unit.f64582a;
        } catch (Throwable th2) {
            objM11033a = C8541r.m11033a(th2);
        }
        return new C4686l(!(objM11033a instanceof C8540q.a) ? Unit.f64582a : new C4686l.a(C8540q.m11032a(objM11033a)));
    }
}
