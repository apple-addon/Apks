package p520Z2;

import ai.C8541r;
import android.content.Context;
import androidx.glance.appwidget.AbstractC9045a;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Z2.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.GlanceAppWidgetReceiver$doUpdate$2$1", m24904f = "GlanceAppWidgetReceiver.kt", m24905l = {124}, m24906m = "invokeSuspend", m24907v = 1)
public final class C8155s0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f28290a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC9045a f28291b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Context f28292c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f28293d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8155s0(AbstractC9045a abstractC9045a, Context context, int i10, Continuation<? super C8155s0> continuation) {
        super(2, continuation);
        this.f28291b = abstractC9045a;
        this.f28292c = context;
        this.f28293d = i10;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C8155s0(this.f28291b, this.f28292c, this.f28293d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C8155s0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f28290a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            AbstractC8116f0 f52964c = this.f28291b.getF52962c();
            this.f28290a = 1;
            if (AbstractC8116f0.m10638g(f52964c, this.f28292c, this.f28293d, this) == enumC18475a) {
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
