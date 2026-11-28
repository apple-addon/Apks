package p941x0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p920w0.C24116i6;

/* JADX INFO: renamed from: x0.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.internal.BasicTooltipKt$TooltipPopup$1$1$1", m24904f = "BasicTooltip.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C24770D extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24116i6 f84325a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24770D(C24116i6 c24116i6, Continuation continuation) {
        super(2, continuation);
        this.f84325a = c24116i6;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C24770D(this.f84325a, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C24770D) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        this.f84325a.m30379a();
        return Unit.f64582a;
    }
}
