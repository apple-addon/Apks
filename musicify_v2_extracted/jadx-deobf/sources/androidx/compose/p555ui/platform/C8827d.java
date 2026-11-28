package androidx.compose.p555ui.platform;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.compose.ui.platform.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.platform.WrappedComposition$setContent$1$1$1$1", m24904f = "Wrapper.android.kt", m24905l = {138}, m24906m = "invokeSuspend", m24907v = 1)
public final class C8827d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f30598a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8831h f30599b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8827d(C8831h c8831h, Continuation<? super C8827d> continuation) {
        super(2, continuation);
        this.f30599b = c8831h;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C8827d(this.f30599b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C8827d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f30598a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = this.f30599b.f30606a;
            this.f30598a = 1;
            Object objM11514l = viewTreeObserverOnGlobalLayoutListenerC8824a.f30483d0.m11514l(this);
            if (objM11514l != enumC18475a) {
                objM11514l = Unit.f64582a;
            }
            if (objM11514l == enumC18475a) {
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
