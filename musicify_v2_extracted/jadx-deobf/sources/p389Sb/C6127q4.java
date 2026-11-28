package p389Sb;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p212K.EnumC2970O0;
import p292Nj.InterfaceC4052G;
import p293O.C4221j;
import p293O.C4239p;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sb.q4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.ui.component.SwipeToRevealKt$SwipeToReveal$1$1", m24904f = "SwipeToReveal.kt", m24905l = {104}, m24906m = "invokeSuspend")
public final class C6127q4 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f20671a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4239p<EnumC5841C4> f20672b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f20673c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f20674d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6127q4(C4239p<EnumC5841C4> c4239p, InterfaceC25623t0<Boolean> interfaceC25623t0, InterfaceC25623t0<Boolean> interfaceC25623t1, Continuation<? super C6127q4> continuation) {
        super(2, continuation);
        this.f20672b = c4239p;
        this.f20673c = interfaceC25623t0;
        this.f20674d = interfaceC25623t1;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6127q4(this.f20672b, this.f20673c, this.f20674d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C6127q4) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f20671a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            if (!this.f20673c.getValue().booleanValue()) {
                EnumC5841C4 enumC5841C4 = EnumC5841C4.Neutral;
                this.f20671a = 1;
                C4221j c4221j = new C4221j(4, null);
                Object objM6412a = this.f20672b.m6412a(enumC5841C4, EnumC2970O0.Default, c4221j, this);
                if (objM6412a != obj2) {
                    objM6412a = Unit.f64582a;
                }
                if (objM6412a == obj2) {
                    return obj2;
                }
            }
            return Unit.f64582a;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        this.f20674d.setValue(Boolean.FALSE);
        return Unit.f64582a;
    }
}
