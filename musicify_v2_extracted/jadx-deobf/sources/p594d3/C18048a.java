package p594d3;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p296O2.AbstractC4310e;
import p296O2.C4306a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: d3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.state.GlanceAppWidgetStateKt$updateAppWidgetState$4", m24904f = "GlanceAppWidgetState.kt", m24905l = {74}, m24906m = "invokeSuspend", m24907v = 1)
public final class C18048a extends AbstractC18781i implements InterfaceC21237p<AbstractC4310e, Continuation<? super AbstractC4310e>, Object> {

    /* JADX INFO: renamed from: a */
    public int f58070a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f58071b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC18781i f58072c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C18048a(InterfaceC21237p<? super C4306a, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p, Continuation<? super C18048a> continuation) {
        super(2, continuation);
        this.f58072c = (AbstractC18781i) interfaceC21237p;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C18048a c18048a = new C18048a(this.f58072c, continuation);
        c18048a.f58071b = obj;
        return c18048a;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(AbstractC4310e abstractC4310e, Continuation<? super AbstractC4310e> continuation) {
        return ((C18048a) create(abstractC4310e, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [gi.i, oi.p] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f58070a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C4306a c4306a = (C4306a) this.f58071b;
            C8541r.m11034b(obj);
            return c4306a;
        }
        C8541r.m11034b(obj);
        C4306a c4306aM6539d = ((AbstractC4310e) this.f58071b).m6539d();
        this.f58071b = c4306aM6539d;
        this.f58070a = 1;
        return this.f58072c.invoke(c4306aM6539d, this) == enumC18475a ? enumC18475a : c4306aM6539d;
    }
}
