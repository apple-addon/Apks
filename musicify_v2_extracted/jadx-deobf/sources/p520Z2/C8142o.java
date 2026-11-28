package p520Z2;

import ai.C8541r;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import com.google.android.exoplayer2.util.Log;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1151k0;
import p253M0.AbstractC3574g;
import p253M0.C3569b;
import p253M0.C3581n;
import p295O1.C4294h;
import p726k3.C19672h;
import p803oi.InterfaceC21237p;
import p984z0.C25512C0;
import p984z0.InterfaceC25539M0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Z2.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.AppWidgetSession$provideGlance$1$1$configIsReady$2$1", m24904f = "AppWidgetSession.kt", m24905l = {128}, m24906m = "invokeSuspend", m24907v = 1)
public final class C8142o extends AbstractC18781i implements InterfaceC21237p<InterfaceC25539M0<Boolean>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f28226a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f28227b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C8133l f28228c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Context f28229d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25623t0<C4294h> f28230e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8142o(C8133l c8133l, Context context, InterfaceC25623t0<C4294h> interfaceC25623t0, Continuation<? super C8142o> continuation) {
        super(2, continuation);
        this.f28228c = c8133l;
        this.f28229d = context;
        this.f28230e = interfaceC25623t0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C8142o c8142o = new C8142o(this.f28228c, this.f28229d, this.f28230e, continuation);
        c8142o.f28227b = obj;
        return c8142o;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC25539M0<Boolean> interfaceC25539M0, Continuation<? super Unit> continuation) {
        return ((C8142o) create(interfaceC25539M0, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC25539M0 interfaceC25539M0;
        C19672h c19672h;
        C3569b c3569bMo5481C;
        long jM1879b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f28226a;
        Context context = this.f28229d;
        C8133l c8133l = this.f28228c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC25539M0 interfaceC25539M1 = (InterfaceC25539M0) this.f28227b;
            if (c8133l.f28193j.getValue() != 0 || (c19672h = c8133l.f28188e.f28146b) == null) {
                interfaceC25539M0 = interfaceC25539M1;
                obj = null;
            } else {
                this.f28227b = interfaceC25539M1;
                this.f28226a = 1;
                Object objMo26248a = c8133l.f28190g.mo26248a(context, c19672h, c8133l.f61652a, this);
                if (objMo26248a == enumC18475a) {
                    return enumC18475a;
                }
                interfaceC25539M0 = interfaceC25539M1;
                obj = objMo26248a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC25539M0 = (InterfaceC25539M0) this.f28227b;
            C8541r.m11034b(obj);
        }
        InterfaceC25623t0<C4294h> interfaceC25623t0 = this.f28230e;
        AbstractC3574g abstractC3574gM5537j = C3581n.m5537j();
        C3569b c3569b = abstractC3574gM5537j instanceof C3569b ? (C3569b) abstractC3574gM5537j : null;
        if (c3569b == null || (c3569bMo5481C = c3569b.mo5481C(null, null)) == null) {
            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
        }
        try {
            AbstractC3574g abstractC3574gM5509j = c3569bMo5481C.m5509j();
            try {
                C8124i c8124i = c8133l.f28189f;
                C25512C0 c25512c0 = c8133l.f28194k;
                if (C8159u.m10678b(c8124i)) {
                    Object systemService = context.getSystemService("appwidget");
                    C19981l.m26523e(systemService, "null cannot be cast to non-null type android.appwidget.AppWidgetManager");
                    AppWidgetManager appWidgetManager = (AppWidgetManager) systemService;
                    DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                    AppWidgetProviderInfo appWidgetInfo = appWidgetManager.getAppWidgetInfo(c8124i.f28162a);
                    if (appWidgetInfo == null) {
                        jM1879b = 0;
                    } else {
                        int i11 = appWidgetInfo.minWidth;
                        int i12 = 1 & appWidgetInfo.resizeMode;
                        int i13 = Log.LOG_LEVEL_OFF;
                        int iMin = Math.min(i11, i12 != 0 ? appWidgetInfo.minResizeWidth : Integer.MAX_VALUE);
                        int i14 = appWidgetInfo.minHeight;
                        if ((appWidgetInfo.resizeMode & 2) != 0) {
                            i13 = appWidgetInfo.minResizeHeight;
                        }
                        int iMin2 = Math.min(i14, i13);
                        float f10 = displayMetrics.density;
                        jM1879b = C1151k0.m1879b(iMin / f10, iMin2 / f10);
                    }
                    interfaceC25623t0.setValue(new C4294h(jM1879b));
                    if (((Bundle) c25512c0.getValue()) == null) {
                        c25512c0.setValue(appWidgetManager.getAppWidgetOptions(c8124i.f28162a));
                    }
                }
                if (obj != null) {
                    c8133l.f28193j.setValue(obj);
                }
                interfaceC25539M0.setValue(Boolean.TRUE);
                Unit unit = Unit.f64582a;
                AbstractC3574g.m5507q(abstractC3574gM5509j);
                c3569bMo5481C.mo5498w().mo5515a();
                c3569bMo5481C.mo5483c();
                return Unit.f64582a;
            } catch (Throwable th2) {
                AbstractC3574g.m5507q(abstractC3574gM5509j);
                throw th2;
            }
        } catch (Throwable th3) {
            c3569bMo5481C.mo5483c();
            throw th3;
        }
    }
}
