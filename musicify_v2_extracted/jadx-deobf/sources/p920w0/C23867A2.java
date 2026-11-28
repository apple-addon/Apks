package p920w0;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: w0.A2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$3$1$3", m24904f = "ModalBottomSheet.kt", m24905l = {C13449BR.horizontalMarginOverride}, m24906m = "invokeSuspend")
public final class C23867A2 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f79708a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24154n4 f79709b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23867A2(C24154n4 c24154n4, Continuation<? super C23867A2> continuation) {
        super(2, continuation);
        this.f79709b = c24154n4;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C23867A2(this.f79709b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C23867A2) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f79708a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f79708a = 1;
            if (this.f79709b.m30409c(this) == enumC18475a) {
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
