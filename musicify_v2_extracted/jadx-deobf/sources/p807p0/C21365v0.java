package p807p0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: p0.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$addBasicTextFieldTextContextMenuComponents$1$2$1$2", m24904f = "TextFieldSelectionManager.android.kt", m24905l = {}, m24906m = "invokeSuspend", m24907v = 1)
public final class C21365v0 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C21353p0 f69405a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21365v0(C21353p0 c21353p0, Continuation<? super C21365v0> continuation) {
        super(1, continuation);
        this.f69405a = c21353p0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C21365v0(this.f69405a, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C21365v0) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C21353p0 c21353p0 = this.f69405a;
        c21353p0.m28112d(c21353p0.f69338C);
        return Unit.f64582a;
    }
}
