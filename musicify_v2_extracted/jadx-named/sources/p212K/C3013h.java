package p212K;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p335Q.InterfaceC4709k;
import p335Q.InterfaceC4711m;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: K.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.AbstractClickableNode$onFocusChange$2$1", m24904f = "Clickable.kt", m24905l = {1461}, m24906m = "invokeSuspend", m24907v = 1)
public final class C3013h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f9803a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC2998c f9804b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4711m.b f9805c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3013h(AbstractC2998c abstractC2998c, InterfaceC4711m.b bVar, Continuation<? super C3013h> continuation) {
        super(2, continuation);
        this.f9804b = abstractC2998c;
        this.f9805c = bVar;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3013h(this.f9804b, this.f9805c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C3013h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f9803a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4709k interfaceC4709k = this.f9804b.f9695Q;
            if (interfaceC4709k != null) {
                InterfaceC4711m.a aVar = new InterfaceC4711m.a(this.f9805c);
                this.f9803a = 1;
                if (interfaceC4709k.mo6986b(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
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
