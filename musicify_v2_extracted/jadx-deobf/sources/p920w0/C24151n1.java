package p920w0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p212K.EnumC2970O0;
import p292Nj.InterfaceC4052G;
import p418U.C6509L;
import p418U.C6510M;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: w0.n1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollDownAction$1$1", m24904f = "DateRangePicker.kt", m24905l = {1100}, m24906m = "invokeSuspend")
public final class C24151n1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f81224a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6509L f81225b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24151n1(C6509L c6509l, Continuation<? super C24151n1> continuation) {
        super(2, continuation);
        this.f81225b = c6509l;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C24151n1(this.f81225b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C24151n1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f81224a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C6509L c6509l = this.f81225b;
            int iM8757h = c6509l.m8757h() + 1;
            this.f81224a = 1;
            Object objMo4863a = c6509l.mo4863a(EnumC2970O0.Default, new C6510M(c6509l, iM8757h, 0, null), this);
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
