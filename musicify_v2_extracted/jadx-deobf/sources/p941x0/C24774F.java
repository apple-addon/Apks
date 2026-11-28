package p941x0;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p212K.EnumC2970O0;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p920w0.C24116i6;

/* JADX INFO: renamed from: x0.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.internal.BasicTooltipKt$anchorSemantics$1$1$1", m24904f = "BasicTooltip.kt", m24905l = {C13449BR.maskCornerRadiusBottom}, m24906m = "invokeSuspend")
public final class C24774F extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f84333a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24116i6 f84334b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24774F(C24116i6 c24116i6, Continuation continuation) {
        super(2, continuation);
        this.f84334b = c24116i6;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C24774F(this.f84334b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C24774F) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f84333a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f84333a = 1;
            if (this.f84334b.m30381c(EnumC2970O0.Default, this) == enumC18475a) {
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
