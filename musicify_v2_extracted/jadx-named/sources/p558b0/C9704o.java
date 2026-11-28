package p558b0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: b0.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$2$1", m24904f = "BasicSecureTextField.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
public final class C9704o extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f35150a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9679f1 f35151b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9704o(boolean z10, C9679f1 c9679f1, Continuation<? super C9704o> continuation) {
        super(2, continuation);
        this.f35150a = z10;
        this.f35151b = c9679f1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9704o(this.f35150a, this.f35151b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C9704o) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        if (!this.f35150a) {
            this.f35151b.f35033b.m14013b(-1);
        }
        return Unit.f64582a;
    }
}
