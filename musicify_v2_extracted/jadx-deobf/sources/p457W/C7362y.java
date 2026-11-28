package p457W;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2098c;
import p170I.C2137p;
import p292Nj.InterfaceC4052G;
import p295O1.C4296j;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: W.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$cancelPlacementAnimation$1", m24904f = "LazyLayoutItemAnimation.kt", m24905l = {106}, m24906m = "invokeSuspend", m24907v = 1)
public final class C7362y extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f24965a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7350s f24966b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7362y(C7350s c7350s, Continuation<? super C7362y> continuation) {
        super(2, continuation);
        this.f24966b = c7350s;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7362y(this.f24966b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C7362y) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f24965a;
        C7350s c7350s = this.f24966b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C2098c<C4296j, C2137p> c2098c = c7350s.f24915o;
            C4296j c4296j = new C4296j(0L);
            this.f24965a = 1;
            if (c2098c.m3482e(c4296j, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        int i11 = C7350s.f24900t;
        c7350s.m9804g(0L);
        c7350s.m9803f(false);
        return Unit.f64582a;
    }
}
