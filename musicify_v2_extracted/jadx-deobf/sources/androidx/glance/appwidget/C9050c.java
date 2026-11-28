package androidx.glance.appwidget;

import ai.C8541r;
import android.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p520Z2.C8124i;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: androidx.glance.appwidget.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.GlanceRemoteViewsService$GlanceRemoteViewsFactory$loadData$1", m24904f = "GlanceRemoteViewsService.kt", m24905l = {110}, m24906m = "invokeSuspend", m24907v = 1)
public final class C9050c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Object>, Object> {

    /* JADX INFO: renamed from: a */
    public int f31677a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ GlanceRemoteViewsService.C9042a f31678b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9050c(GlanceRemoteViewsService.C9042a c9042a, Continuation<? super C9050c> continuation) {
        super(2, continuation);
        this.f31678b = c9042a;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C9050c(this.f31678b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Object> continuation) {
        return ((C9050c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f31677a;
        try {
            if (i10 == 0) {
                C8541r.m11034b(obj);
                GlanceRemoteViewsService.C9042a c9042a = this.f31678b;
                C8124i c8124i = new C8124i(c9042a.f31636b);
                this.f31677a = 1;
                if (GlanceRemoteViewsService.C9042a.m12358a(c9042a, c8124i, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        } catch (Throwable th2) {
            return new Integer(Log.e("GlanceRemoteViewService", "Error when trying to start session for list items", th2));
        }
    }
}
