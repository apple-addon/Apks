package p756m0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: m0.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState_androidKt$addBasicTextFieldTextContextMenuComponents$1$1$1$3", m24904f = "TextFieldSelectionState.android.kt", m24905l = {82}, m24906m = "invokeSuspend", m24907v = 1)
public final class C20428I extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f66318a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20448q f66319b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20428I(C20448q c20448q, Continuation<? super C20428I> continuation) {
        super(1, continuation);
        this.f66319b = c20448q;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C20428I(this.f66319b, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C20428I) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f66318a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f66318a = 1;
            if (this.f66319b.m26977s(this) == enumC18475a) {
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
