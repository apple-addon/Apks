package p520Z2;

import ai.C8541r;
import android.content.Context;
import android.os.Bundle;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p705j3.AbstractC19283j;
import p705j3.InterfaceC19293t;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: Z2.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.GlanceAppWidget$getOrCreateAppWidgetSession$2", m24904f = "GlanceAppWidget.kt", m24905l = {C13449BR.isLyricRtl, 240, C13449BR.isPlayerVisible}, m24906m = "invokeSuspend", m24907v = 1)
public final class C8104b0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC19293t, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a */
    public boolean f28116a;

    /* JADX INFO: renamed from: b */
    public int f28117b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object f28118c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Context f28119d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C8124i f28120e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AbstractC8116f0 f28121f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Bundle f28122g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC18781i f28123h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C8104b0(Context context, C8124i c8124i, AbstractC8116f0 abstractC8116f0, Bundle bundle, InterfaceC21239r<? super InterfaceC19293t, ? super C8133l, ? super Boolean, ? super Continuation<Object>, ? extends Object> interfaceC21239r, Continuation<? super C8104b0> continuation) {
        super(2, continuation);
        this.f28119d = context;
        this.f28120e = c8124i;
        this.f28121f = abstractC8116f0;
        this.f28122g = bundle;
        this.f28123h = (AbstractC18781i) interfaceC21239r;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [gi.i, oi.r] */
    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ?? r10 = this.f28123h;
        C8104b0 c8104b0 = new C8104b0(this.f28119d, this.f28120e, this.f28121f, this.f28122g, r10, continuation);
        c8104b0.f28118c = obj;
        return c8104b0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC19293t interfaceC19293t, Continuation<Object> continuation) {
        return ((C8104b0) create(interfaceC19293t, continuation)).invokeSuspend(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0094 A[RETURN] */
    /* JADX WARN: Type inference failed for: r3v5, types: [gi.i, oi.r] */
    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC19293t interfaceC19293t;
        boolean zBooleanValue;
        InterfaceC19293t interfaceC19293t2;
        boolean z10;
        Object objInvoke;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f28117b;
        C8124i c8124i = this.f28120e;
        Context context = this.f28119d;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC19293t interfaceC19293t3 = (InterfaceC19293t) this.f28118c;
            String strM10677a = C8159u.m10677a(c8124i.f28162a);
            this.f28118c = interfaceC19293t3;
            this.f28117b = 1;
            Object objMo25634c = interfaceC19293t3.mo25634c(context, strM10677a, this);
            if (objMo25634c != enumC18475a) {
                interfaceC19293t = interfaceC19293t3;
                obj = objMo25634c;
            }
            return enumC18475a;
        }
        if (i10 == 1) {
            interfaceC19293t = (InterfaceC19293t) this.f28118c;
            C8541r.m11034b(obj);
        } else {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                return obj;
            }
            z10 = this.f28116a;
            interfaceC19293t2 = (InterfaceC19293t) this.f28118c;
            C8541r.m11034b(obj);
        }
        zBooleanValue = z10;
        interfaceC19293t = interfaceC19293t2;
        AbstractC19283j abstractC19283jMo25635d = interfaceC19293t.mo25635d(C8159u.m10677a(c8124i.f28162a));
        C19981l.m26523e(abstractC19283jMo25635d, "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetSession");
        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
        this.f28118c = null;
        this.f28117b = 3;
        objInvoke = this.f28123h.invoke(interfaceC19293t, (C8133l) abstractC19283jMo25635d, boolValueOf, this);
        if (objInvoke == enumC18475a) {
            return enumC18475a;
        }
        return objInvoke;
        zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            AbstractC19283j abstractC19283jMo25635d2 = interfaceC19293t.mo25635d(C8159u.m10677a(c8124i.f28162a));
            C19981l.m26523e(abstractC19283jMo25635d2, "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetSession");
            Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue);
            this.f28118c = null;
            this.f28117b = 3;
            objInvoke = this.f28123h.invoke(interfaceC19293t, (C8133l) abstractC19283jMo25635d2, boolValueOf2, this);
            if (objInvoke == enumC18475a) {
                return objInvoke;
            }
        } else {
            AbstractC8116f0 abstractC8116f0 = this.f28121f;
            abstractC8116f0.getClass();
            C8133l c8133l = new C8133l(abstractC8116f0, c8124i, this.f28122g);
            this.f28118c = interfaceC19293t;
            this.f28116a = zBooleanValue;
            this.f28117b = 2;
            if (interfaceC19293t.mo25636e(context, c8133l, this) != enumC18475a) {
                interfaceC19293t2 = interfaceC19293t;
                z10 = zBooleanValue;
                zBooleanValue = z10;
                interfaceC19293t = interfaceC19293t2;
                AbstractC19283j abstractC19283jMo25635d3 = interfaceC19293t.mo25635d(C8159u.m10677a(c8124i.f28162a));
                C19981l.m26523e(abstractC19283jMo25635d3, "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetSession");
                Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue);
                this.f28118c = null;
                this.f28117b = 3;
                objInvoke = this.f28123h.invoke(interfaceC19293t, (C8133l) abstractC19283jMo25635d3, boolValueOf3, this);
                if (objInvoke == enumC18475a) {
                    return objInvoke;
                }
            }
        }
        return enumC18475a;
    }
}
