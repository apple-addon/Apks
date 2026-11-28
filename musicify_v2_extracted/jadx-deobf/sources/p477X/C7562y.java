package p477X;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p170I.C2128m;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: X.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.pager.PagerKt$pagerSemantics$performBackwardPaging$1", m24904f = "Pager.kt", m24905l = {560}, m24906m = "invokeSuspend", m24907v = 1)
public final class C7562y extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f25705a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7541d f25706b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7562y(C7541d c7541d, Continuation continuation) {
        super(2, continuation);
        this.f25706b = c7541d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7562y(this.f25706b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C7562y) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Object objM9979f;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f25705a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f25705a = 1;
            float f10 = C7535X.f25607a;
            C7541d c7541d = this.f25706b;
            if (c7541d.m9983l() - 1 < 0 || (objM9979f = c7541d.m9979f(c7541d.m9983l() - 1, C2128m.m3508e(0.0f, 0.0f, null, 7), this)) != obj2) {
                objM9979f = Unit.f64582a;
            }
            if (objM9979f == obj2) {
                return obj2;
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
