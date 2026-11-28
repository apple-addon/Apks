package p920w0;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p212K.EnumC2970O0;
import p292Nj.C4076S0;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: w0.g6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.compose.material3.TooltipStateImpl$show$2", m24904f = "Tooltip.kt", m24905l = {1184, 1186}, m24906m = "invokeSuspend")
public final class C24100g6 extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f80969a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24116i6 f80970b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24108h6 f80971c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ EnumC2970O0 f80972d;

    /* JADX INFO: renamed from: w0.g6$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.compose.material3.TooltipStateImpl$show$2$1", m24904f = "Tooltip.kt", m24905l = {1186}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f80973a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C24108h6 f80974b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C24108h6 c24108h6, Continuation continuation) {
            super(2, continuation);
            this.f80974b = c24108h6;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f80974b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f80973a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f80973a = 1;
                if (this.f80974b.invoke(this) == enumC18475a) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24100g6(C24116i6 c24116i6, C24108h6 c24108h6, EnumC2970O0 enumC2970O0, Continuation continuation) {
        super(1, continuation);
        this.f80970b = c24116i6;
        this.f80971c = c24108h6;
        this.f80972d = enumC2970O0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C24100g6(this.f80970b, this.f80971c, this.f80972d, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((C24100g6) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f80969a;
        EnumC2970O0 enumC2970O0 = this.f80972d;
        C24116i6 c24116i6 = this.f80970b;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                c24116i6.getClass();
                a aVar = new a(this.f80971c, null);
                this.f80969a = 2;
                if (C4076S0.m6183b(1500L, aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            if (enumC2970O0 != EnumC2970O0.PreventUserInput) {
                c24116i6.m30379a();
            }
            return Unit.f64582a;
        } catch (Throwable th2) {
            if (enumC2970O0 != EnumC2970O0.PreventUserInput) {
                c24116i6.m30379a();
            }
            throw th2;
        }
    }
}
