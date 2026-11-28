package androidx.glance.appwidget;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4124r0;
import p520Z2.C8133l;
import p705j3.InterfaceC19293t;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: androidx.glance.appwidget.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.GlanceRemoteViewsService$GlanceRemoteViewsFactory$startSessionIfNeededAndWaitUntilReady$job$1", m24904f = "GlanceRemoteViewsService.kt", m24905l = {128}, m24906m = "invokeSuspend", m24907v = 1)
public final class C9052e extends AbstractC18781i implements InterfaceC21239r<InterfaceC19293t, C8133l, Boolean, Continuation<? super InterfaceC4124r0>, Object> {

    /* JADX INFO: renamed from: a */
    public int f31682a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ C8133l f31683b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ boolean f31684c;

    @Override // p803oi.InterfaceC21239r
    public final Object invoke(InterfaceC19293t interfaceC19293t, C8133l c8133l, Boolean bool, Continuation<? super InterfaceC4124r0> continuation) {
        boolean zBooleanValue = bool.booleanValue();
        C9052e c9052e = new C9052e(4, continuation);
        c9052e.f31683b = c8133l;
        c9052e.f31684c = zBooleanValue;
        return c9052e.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f31682a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        C8133l c8133l = this.f31683b;
        if (this.f31684c) {
            return null;
        }
        this.f31682a = 1;
        Object objM10667m = c8133l.m10667m(this);
        return objM10667m == enumC18475a ? enumC18475a : objM10667m;
    }
}
