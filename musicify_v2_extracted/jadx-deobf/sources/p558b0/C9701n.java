package p558b0;

import ai.C8541r;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: b0.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.BasicSecureTextFieldKt$BasicSecureTextField$1$1", m24904f = "BasicSecureTextField.kt", m24905l = {C13449BR.footerAction}, m24906m = "invokeSuspend", m24907v = 1)
public final class C9701n extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f35142a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9679f1 f35143b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9701n(C9679f1 c9679f1, Continuation<? super C9701n> continuation) {
        super(2, continuation);
        this.f35143b = c9679f1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9701n(this.f35143b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C9701n) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f35142a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f35142a = 1;
            C9679f1 c9679f1 = this.f35143b;
            Object objM16681k = C12947Q0.m16681k(C12947Q0.m16683m(c9679f1.f35036e), new C9672d1(c9679f1, null), this);
            if (objM16681k != obj2) {
                objM16681k = Unit.f64582a;
            }
            if (objM16681k == obj2) {
                return obj2;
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
