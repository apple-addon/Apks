package p756m0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: m0.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.input.internal.selection.TextFieldSelectionState_androidKt$addBasicTextFieldTextContextMenuComponents$1$1$1$2", m24904f = "TextFieldSelectionState.android.kt", m24905l = {80}, m24906m = "invokeSuspend", m24907v = 1)
public final class C20427H extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f66316a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20448q f66317b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20427H(C20448q c20448q, Continuation<? super C20427H> continuation) {
        super(1, continuation);
        this.f66317b = c20448q;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C20427H(this.f66317b, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C20427H) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f66316a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C20448q c20448q = this.f66317b;
            boolean zBooleanValue = ((Boolean) c20448q.f66408u.getValue()).booleanValue();
            this.f66316a = 1;
            if (c20448q.m26965e(zBooleanValue, this) == enumC18475a) {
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
