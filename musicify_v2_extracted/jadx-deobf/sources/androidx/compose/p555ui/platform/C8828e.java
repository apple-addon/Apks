package androidx.compose.p555ui.platform;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.compose.ui.platform.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.ui.platform.WrappedComposition$setContent$1$1$2$1", m24904f = "Wrapper.android.kt", m24905l = {C13449BR.extendGradientColor}, m24906m = "invokeSuspend", m24907v = 1)
public final class C8828e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f30600a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C8831h f30601b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8828e(C8831h c8831h, Continuation<? super C8828e> continuation) {
        super(2, continuation);
        this.f30601b = c8831h;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C8828e(this.f30601b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C8828e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f30600a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            ViewTreeObserverOnGlobalLayoutListenerC8824a viewTreeObserverOnGlobalLayoutListenerC8824a = this.f30601b.f30606a;
            this.f30600a = 1;
            Object objM6988a = viewTreeObserverOnGlobalLayoutListenerC8824a.f30486e0.m6988a(this);
            if (objM6988a != enumC18475a) {
                objM6988a = Unit.f64582a;
            }
            if (objM6988a == enumC18475a) {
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
