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

/* JADX INFO: renamed from: l0.f1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$updateNode$1", m24904f = "TextFieldDecoratorModifier.kt", m24905l = {516}, m24906m = "invokeSuspend", m24907v = 1)
public final class C20064f1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f64839a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20448q f64840b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20064f1(C20448q c20448q, Continuation<? super C20064f1> continuation) {
        super(2, continuation);
        this.f64840b = c20448q;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C20064f1(this.f64840b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C20064f1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f64839a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f64839a = 1;
            if (this.f64840b.m26982x(this) == enumC18475a) {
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
