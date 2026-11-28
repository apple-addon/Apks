package p740l0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p756m0.C20448q;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: l0.d1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$onIsFocusedUpdated$1", m24904f = "TextFieldDecoratorModifier.kt", m24905l = {707}, m24906m = "invokeSuspend", m24907v = 1)
public final class C20058d1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f64817a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20052b1 f64818b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20058d1(C20052b1 c20052b1, Continuation<? super C20058d1> continuation) {
        super(2, continuation);
        this.f64818b = c20052b1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C20058d1(this.f64818b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C20058d1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f64817a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C20448q c20448q = this.f64818b.f64776U;
            this.f64817a = 1;
            if (c20448q.m26982x(this) == enumC18475a) {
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
