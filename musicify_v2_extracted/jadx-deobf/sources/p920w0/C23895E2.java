package p920w0;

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
import p941x0.C24819k;
import p941x0.C24841v;

/* JADX INFO: renamed from: w0.E2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.ModalBottomSheetKt$ModalBottomSheet$settleToDismiss$1$1$1", m24904f = "ModalBottomSheet.kt", m24905l = {C13449BR.heroImageUrl}, m24906m = "invokeSuspend")
public final class C23895E2 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f79867a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24154n4 f79868b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f79869c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23895E2(C24154n4 c24154n4, float f10, Continuation<? super C23895E2> continuation) {
        super(2, continuation);
        this.f79868b = c24154n4;
        this.f79869c = f10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C23895E2(this.f79868b, this.f79869c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C23895E2) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Object objM30888b;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f79867a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            this.f79867a = 1;
            C24841v<EnumC24162o4> c24841v = this.f79868b.f81236d;
            T value = c24841v.f84562g.getValue();
            float fM30893g = c24841v.m30893g();
            float f10 = this.f79869c;
            Object objM30889c = c24841v.m30889c(fM30893g, f10, value);
            if (c24841v.f84559d.invoke((T) objM30889c).booleanValue()) {
                objM30888b = c24841v.m30888b(objM30889c, EnumC2970O0.Default, new C24819k(c24841v, f10, null), this);
                if (objM30888b != obj2) {
                    objM30888b = Unit.f64582a;
                }
                if (objM30888b != obj2) {
                    objM30888b = Unit.f64582a;
                }
            } else {
                objM30888b = c24841v.m30888b(value, EnumC2970O0.Default, new C24819k(c24841v, f10, null), this);
                if (objM30888b != obj2) {
                    objM30888b = Unit.f64582a;
                }
                if (objM30888b != obj2) {
                    objM30888b = Unit.f64582a;
                }
            }
            if (objM30888b != obj2) {
                objM30888b = Unit.f64582a;
            }
            if (objM30888b == obj2) {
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
