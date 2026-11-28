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
import p398T0.InterfaceC6225G;
import p803oi.InterfaceC21237p;
import p920w0.C24116i6;

/* JADX INFO: renamed from: x0.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.internal.BasicTooltipKt$keyboardBehavior$1$1", m24904f = "BasicTooltip.kt", m24905l = {C13449BR.networkBadgeUrl}, m24906m = "invokeSuspend")
public final class C24780I extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f84379a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC6225G f84380b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24116i6 f84381c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24780I(InterfaceC6225G interfaceC6225G, C24116i6 c24116i6, Continuation continuation) {
        super(2, continuation);
        this.f84380b = interfaceC6225G;
        this.f84381c = c24116i6;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C24780I(this.f84380b, this.f84381c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C24780I) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f84379a;
        InterfaceC6225G interfaceC6225G = this.f84380b;
        C24116i6 c24116i6 = this.f84381c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            if (interfaceC6225G.mo8505a()) {
                EnumC2970O0 enumC2970O0 = EnumC2970O0.PreventUserInput;
                this.f84379a = 1;
                if (c24116i6.m30381c(enumC2970O0, this) == enumC18475a) {
                    return enumC18475a;
                }
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        if (c24116i6.m30380b() && !interfaceC6225G.mo8505a()) {
            c24116i6.m30379a();
        }
        return Unit.f64582a;
    }
}
