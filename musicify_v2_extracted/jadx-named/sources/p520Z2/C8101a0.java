package p520Z2;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p705j3.InterfaceC19293t;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Z2.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.GlanceAppWidget$deleted$2", m24904f = "GlanceAppWidget.kt", m24905l = {140}, m24906m = "invokeSuspend", m24907v = 1)
public final class C8101a0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC19293t, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f28110a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f28111b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C8124i f28112c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8101a0(C8124i c8124i, Continuation<? super C8101a0> continuation) {
        super(2, continuation);
        this.f28112c = c8124i;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C8101a0 c8101a0 = new C8101a0(this.f28112c, continuation);
        c8101a0.f28111b = obj;
        return c8101a0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC19293t interfaceC19293t, Continuation<? super Unit> continuation) {
        return ((C8101a0) create(interfaceC19293t, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f28110a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC19293t interfaceC19293t = (InterfaceC19293t) this.f28111b;
            String strM10677a = C8159u.m10677a(this.f28112c.f28162a);
            this.f28110a = 1;
            if (interfaceC19293t.mo25632a(strM10677a) == enumC18475a) {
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
