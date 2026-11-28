package p212K;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p874t1.C23247c;

/* JADX INFO: renamed from: K.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.FocusableNode$onFocusStateChange$1", m24904f = "Focusable.kt", m24905l = {C13449BR.isFirst}, m24906m = "invokeSuspend", m24907v = 1)
public final class C3029m0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f9855a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3026l0 f9856b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3029m0(C3026l0 c3026l0, Continuation<? super C3029m0> continuation) {
        super(2, continuation);
        this.f9856b = c3026l0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3029m0(this.f9856b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C3029m0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f9855a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f9855a = 1;
            if (C23247c.m29548a(this.f9856b, null, this) == enumC18475a) {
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
