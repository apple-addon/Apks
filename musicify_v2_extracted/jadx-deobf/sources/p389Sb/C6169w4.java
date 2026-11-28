package p389Sb;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p293O.C4224k;
import p293O.C4239p;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Sb.w4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.SwipeToRevealKt$SwipeToReveal$3$3$2$3$1$1$1", m24904f = "SwipeToReveal.kt", m24905l = {C13449BR.horizontalMarginOverride}, m24906m = "invokeSuspend")
public final class C6169w4 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f20801a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4239p<EnumC5841C4> f20802b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6169w4(C4239p<EnumC5841C4> c4239p, Continuation<? super C6169w4> continuation) {
        super(2, continuation);
        this.f20802b = c4239p;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6169w4(this.f20802b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6169w4) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f20801a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            EnumC5841C4 enumC5841C4 = EnumC5841C4.Neutral;
            this.f20801a = 1;
            if (C4224k.m6382c(this.f20802b, enumC5841C4, this) == enumC18475a) {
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
