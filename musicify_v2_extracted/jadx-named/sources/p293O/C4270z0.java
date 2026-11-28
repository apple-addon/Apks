package p293O;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p212K.EnumC2970O0;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$userScroll$2", m24904f = "MouseWheelScrollable.kt", m24905l = {C13449BR.friendsSetting}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4270z0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f14509a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4232m1 f14510b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C4252t0 f14511c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4270z0(C4232m1 c4232m1, C4252t0 c4252t0, Continuation continuation) {
        super(2, continuation);
        this.f14510b = c4232m1;
        this.f14511c = c4252t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4270z0(this.f14510b, this.f14511c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C4270z0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f14509a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            EnumC2970O0 enumC2970O0 = EnumC2970O0.UserInput;
            this.f14509a = 1;
            if (this.f14510b.m6391f(enumC2970O0, this.f14511c, this) == enumC18475a) {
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
