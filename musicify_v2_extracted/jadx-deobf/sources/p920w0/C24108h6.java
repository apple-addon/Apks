package p920w0;

import ai.C8541r;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4111l;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: w0.h6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.TooltipStateImpl$show$cancellableShow$1", m24904f = "Tooltip.kt", m24905l = {1655}, m24906m = "invokeSuspend")
public final class C24108h6 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f81015a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24116i6 f81016b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24108h6(C24116i6 c24116i6, Continuation<? super C24108h6> continuation) {
        super(1, continuation);
        this.f81016b = c24116i6;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24108h6(this.f81016b, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C24108h6) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f81015a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C24116i6 c24116i6 = this.f81016b;
            this.f81015a = 1;
            C4111l c4111l = new C4111l(1, C12957W.m16698c(this));
            c4111l.m6245s();
            c24116i6.f81066b.m3477I(Boolean.TRUE);
            c24116i6.f81067c = c4111l;
            if (c4111l.m6244r() == enumC18475a) {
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
