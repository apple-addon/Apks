package p293O;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p334Pj.C4677c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.MouseWheelScrollingLogic$dispatchMouseWheelScroll$waitNextScrollDelta$2", m24904f = "MouseWheelScrollable.kt", m24905l = {C13449BR.label}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4258v0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C4237o0.a>, Object> {

    /* JADX INFO: renamed from: a */
    public int f14455a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4237o0 f14456b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4258v0(C4237o0 c4237o0, Continuation<? super C4258v0> continuation) {
        super(2, continuation);
        this.f14456b = c4237o0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C4258v0(this.f14456b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C4237o0.a> continuation) {
        return ((C4258v0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f14455a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        C4677c c4677c = this.f14456b.f14328e;
        this.f14455a = 1;
        Object objM6146e = C4054H.m6146e(new C4243q0(c4677c, null), this);
        return objM6146e == enumC18475a ? enumC18475a : objM6146e;
    }
}
