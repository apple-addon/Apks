package p293O;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O.Y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.gestures.ScrollableNode$drag$2$1", m24904f = "Scrollable.kt", m24905l = {C13449BR.secondarySubtitle}, m24906m = "invokeSuspend", m24907v = 1)
public final class C4191Y0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4145B0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f14092a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f14093b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC4180T.b.a f14094c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C4232m1 f14095d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4191Y0(AbstractC4180T.b.a aVar, C4232m1 c4232m1, Continuation continuation) {
        super(2, continuation);
        this.f14094c = aVar;
        this.f14095d = c4232m1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4191Y0 c4191y0 = new C4191Y0(this.f14094c, this.f14095d, continuation);
        c4191y0.f14093b = obj;
        return c4191y0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4145B0 interfaceC4145B0, Continuation<? super Unit> continuation) {
        return ((C4191Y0) create(interfaceC4145B0, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f14092a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C4189X0 c4189x0 = new C4189X0((InterfaceC4145B0) this.f14093b, 0, this.f14095d);
            this.f14092a = 1;
            if (this.f14094c.invoke(c4189x0, this) == enumC18475a) {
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
