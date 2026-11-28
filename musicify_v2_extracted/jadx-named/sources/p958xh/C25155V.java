package p958xh;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25614q0;

/* JADX INFO: renamed from: xh.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC18777e(m24903c = "io.morfly.compose.bottomsheet.material3.BottomSheetStateKt$rememberBottomSheetState$3", m24904f = "BottomSheetState.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C25155V extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19964F<C25175o<Object>> f85842a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25614q0 f85843b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25155V(C19964F<C25175o<Object>> c19964f, InterfaceC25614q0 interfaceC25614q0, Continuation<? super C25155V> continuation) {
        super(2, continuation);
        this.f85842a = c19964f;
        this.f85843b = interfaceC25614q0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C25155V(this.f85842a, this.f85843b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C25155V) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        InterfaceC25614q0 interfaceC25614q0 = this.f85843b;
        if (Float.isNaN(interfaceC25614q0.mo31756a())) {
            C25175o<Object> c25175o = this.f85842a.f64587a;
            if (c25175o == null) {
                C19981l.m26531m("draggableState");
                throw null;
            }
            C25175o<Object> c25175o2 = c25175o;
            interfaceC25614q0.mo31896o(c25175o2.m31301e().mo31292c(c25175o2.f85930g.getValue()));
        }
        return Unit.f64582a;
    }
}
