package p558b0;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4075S;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: b0.d1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.foundation.text.SecureTextFieldController$observeHideEvents$2", m24904f = "BasicSecureTextField.kt", m24905l = {C13449BR.isSeeAllVisible}, m24906m = "invokeSuspend", m24907v = 1)
public final class C9672d1 extends AbstractC18781i implements InterfaceC21237p<Unit, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f35016a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9679f1 f35017b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9672d1(C9679f1 c9679f1, Continuation<? super C9672d1> continuation) {
        super(2, continuation);
        this.f35017b = c9679f1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9672d1(this.f35017b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
        return ((C9672d1) create(unit, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f35016a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f35016a = 1;
            if (C4075S.m6178b(1500L, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        this.f35017b.f35033b.m14013b(-1);
        return Unit.f64582a;
    }
}
