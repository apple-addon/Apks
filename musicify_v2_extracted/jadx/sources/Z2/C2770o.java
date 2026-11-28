package Z2;

import M0.C1640b;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Z2.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.AppWidgetSession$provideGlance$1$1$configIsReady$2$1", f = "AppWidgetSession.kt", l = {128}, m = "invokeSuspend", v = 1)
public final class C2770o extends p150gi.i implements p308oi.p<p506z0.M0<Boolean>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f27834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2764l f27835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f27836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<O1.h> f27837e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2770o(C2764l c2764l, Context context, InterfaceC7000t0<O1.h> interfaceC7000t0, Continuation<? super C2770o> continuation) {
        super(2, continuation);
        this.f27835c = c2764l;
        this.f27836d = context;
        this.f27837e = interfaceC7000t0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C2770o c2770o = new C2770o(this.f27835c, this.f27836d, this.f27837e, continuation);
        c2770o.f27834b = obj;
        return c2770o;
    }

    @Override // p308oi.p
    public final Object invoke(p506z0.M0<Boolean> m10, Continuation<? super Unit> continuation) {
        return ((C2770o) create(m10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p506z0.M0 m10;
        p216k3.h hVar;
        C1640b c1640bC;
        long jB;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f27833a;
        Context context = this.f27836d;
        C2764l c2764l = this.f27835c;
        if (i10 == 0) {
            p020ai.r.b(obj);
            p506z0.M0 m11 = (p506z0.M0) this.f27834b;
            if (c2764l.f27801j.getValue() != 0 || (hVar = c2764l.f27796e.f27754b) == null) {
                m10 = m11;
                obj = null;
            } else {
                this.f27834b = m11;
                this.f27833a = 1;
                Object objA = c2764l.f27798g.a(context, hVar, c2764l.f60082a, this);
                if (objA == aVar) {
                    return aVar;
                }
                m10 = m11;
                obj = objA;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m10 = (p506z0.M0) this.f27834b;
            p020ai.r.b(obj);
        }
        InterfaceC7000t0<O1.h> interfaceC7000t0 = this.f27837e;
        M0.g gVarJ = M0.n.j();
        C1640b c1640b = gVarJ instanceof C1640b ? (C1640b) gVarJ : null;
        if (c1640b == null || (c1640bC = c1640b.C(null, null)) == null) {
            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
        }
        try {
            M0.g gVarJ2 = c1640bC.j();
            try {
                C2758i c2758i = c2764l.f27797f;
                p506z0.C0 c10 = c2764l.f27802k;
                if (C2781u.b(c2758i)) {
                    Object systemService = context.getSystemService("appwidget");
                    kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.appwidget.AppWidgetManager");
                    AppWidgetManager appWidgetManager = (AppWidgetManager) systemService;
                    DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                    AppWidgetProviderInfo appWidgetInfo = appWidgetManager.getAppWidgetInfo(c2758i.f27770a);
                    if (appWidgetInfo == null) {
                        jB = 0;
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
                        jB = Ei.k0.b(iMin / f10, iMin2 / f10);
                    }
                    interfaceC7000t0.setValue(new O1.h(jB));
                    if (((Bundle) c10.getValue()) == null) {
                        c10.setValue(appWidgetManager.getAppWidgetOptions(c2758i.f27770a));
                    }
                }
                if (obj != null) {
                    c2764l.f27801j.setValue(obj);
                }
                m10.setValue(Boolean.TRUE);
                Unit unit = Unit.f62964a;
                M0.g.q(gVarJ2);
                c1640bC.w().a();
                c1640bC.c();
                return Unit.f62964a;
            } catch (Throwable th2) {
                M0.g.q(gVarJ2);
                throw th2;
            }
        } catch (Throwable th3) {
            c1640bC.c();
            throw th3;
        }
    }
}
