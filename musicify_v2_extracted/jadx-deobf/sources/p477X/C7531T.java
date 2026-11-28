package p477X;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p212K.EnumC2970O0;
import p292Nj.InterfaceC4052G;
import p293O.C4170N0;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: X.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.pager.PagerState$requestScrollToPage$1", m24904f = "PagerState.kt", m24905l = {634}, m24906m = "invokeSuspend", m24907v = 1)
public final class C7531T extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f25559a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C7541d f25560b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7531T(C7541d c7541d, Continuation continuation) {
        super(2, continuation);
        this.f25560b = c7541d;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7531T(this.f25560b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C7531T) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f25559a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f25559a = 1;
            Object objMo4863a = this.f25560b.mo4863a(EnumC2970O0.Default, new C4170N0(2, null), this);
            if (objMo4863a != enumC18475a) {
                objMo4863a = Unit.f64582a;
            }
            if (objMo4863a == enumC18475a) {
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
