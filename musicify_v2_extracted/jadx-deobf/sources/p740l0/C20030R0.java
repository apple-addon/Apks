package p740l0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p756m0.C20448q;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: l0.R0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.TextFieldCoreModifierNode$textContextMenuToolbarHandlerNode$2", m24904f = "TextFieldCoreModifier.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
public final class C20030R0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20027P0 f64723a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20030R0(C20027P0 c20027p0, Continuation<? super C20030R0> continuation) {
        super(1, continuation);
        this.f64723a = c20027p0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C20030R0(this.f64723a, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C20030R0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C20448q c20448q = this.f64723a.f64701W;
        c20448q.f66408u.setValue(Boolean.FALSE);
        return Unit.f64582a;
    }
}
