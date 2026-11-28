package p215K2;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K2.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.datastore.core.DataStoreImpl$writeActor$3", m24904f = "DataStoreImpl.kt", m24905l = {207}, m24906m = "invokeSuspend")
public final class C3091H extends AbstractC18781i implements InterfaceC21237p<AbstractC3108Z.a<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f10026a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f10027b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3133m<Object> f10028c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3091H(C3133m<Object> c3133m, Continuation<? super C3091H> continuation) {
        super(2, continuation);
        this.f10028c = c3133m;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C3091H c3091h = new C3091H(this.f10028c, continuation);
        c3091h.f10027b = obj;
        return c3091h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(AbstractC3108Z.a<Object> aVar, Continuation<? super Unit> continuation) {
        return ((C3091H) create(aVar, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f10026a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            AbstractC3108Z.a aVar = (AbstractC3108Z.a) this.f10027b;
            this.f10026a = 1;
            if (C3133m.m4922c(this.f10028c, aVar, this) == enumC18475a) {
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
