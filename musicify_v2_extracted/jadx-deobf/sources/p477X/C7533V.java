package p477X;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p293O.InterfaceC4172O0;
import p356R.C4907d;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: X.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.pager.PagerState$scrollToPage$2", m24904f = "PagerState.kt", m24905l = {551}, m24906m = "invokeSuspend", m24907v = 1)
public final class C7533V extends AbstractC18781i implements InterfaceC21237p<InterfaceC4172O0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f25602a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7541d f25603b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f25604c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7533V(C7541d c7541d, int i10, Continuation continuation) {
        super(2, continuation);
        this.f25603b = c7541d;
        this.f25604c = i10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7533V(this.f25603b, this.f25604c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4172O0 interfaceC4172O0, Continuation<? super Unit> continuation) {
        return ((C7533V) create(interfaceC4172O0, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f25602a;
        C7541d c7541d = this.f25603b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f25602a = 1;
            if (c7541d.m9981i(this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        double d10 = 0.0f;
        if (-0.5d > d10 || d10 > 0.5d) {
            C4907d.m7139a("pageOffsetFraction 0.0 is not within the range -0.5 to 0.5");
        }
        c7541d.m9992v(0.0f, c7541d.m9982k(this.f25604c), true);
        return Unit.f64582a;
    }
}
