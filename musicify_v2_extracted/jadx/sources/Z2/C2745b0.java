package Z2;

import android.content.Context;
import android.os.Bundle;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p195j3.AbstractC5090j;

/* JADX INFO: renamed from: Z2.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceAppWidget$getOrCreateAppWidgetSession$2", f = "GlanceAppWidget.kt", l = {BR.isLyricRtl, 240, BR.isPlayerVisible}, m = "invokeSuspend", v = 1)
public final class C2745b0 extends p150gi.i implements p308oi.p<p195j3.t, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f27724a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f27726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f27727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2758i f27728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractC2753f0 f27729f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bundle f27730g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f27731h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2745b0(Context context, C2758i c2758i, AbstractC2753f0 abstractC2753f0, Bundle bundle, p308oi.r<? super p195j3.t, ? super C2764l, ? super Boolean, ? super Continuation<Object>, ? extends Object> rVar, Continuation<? super C2745b0> continuation) {
        super(2, continuation);
        this.f27727d = context;
        this.f27728e = c2758i;
        this.f27729f = abstractC2753f0;
        this.f27730g = bundle;
        this.f27731h = (p150gi.i) rVar;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [gi.i, oi.r] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ?? r10 = this.f27731h;
        C2745b0 c2745b0 = new C2745b0(this.f27727d, this.f27728e, this.f27729f, this.f27730g, r10, continuation);
        c2745b0.f27726c = obj;
        return c2745b0;
    }

    @Override // p308oi.p
    public final Object invoke(p195j3.t tVar, Continuation<Object> continuation) {
        return ((C2745b0) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0094 A[RETURN] */
    /* JADX WARN: Type inference failed for: r3v5, types: [gi.i, oi.r] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p195j3.t tVar;
        boolean zBooleanValue;
        p195j3.t tVar2;
        boolean z10;
        Object objInvoke;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f27725b;
        C2758i c2758i = this.f27728e;
        Context context = this.f27727d;
        if (i10 == 0) {
            p020ai.r.b(obj);
            p195j3.t tVar3 = (p195j3.t) this.f27726c;
            String strA = C2781u.a(c2758i.f27770a);
            this.f27726c = tVar3;
            this.f27725b = 1;
            Object objC = tVar3.c(context, strA, this);
            if (objC != aVar) {
                tVar = tVar3;
                obj = objC;
            }
            return aVar;
        }
        if (i10 == 1) {
            tVar = (p195j3.t) this.f27726c;
            p020ai.r.b(obj);
        } else {
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
                return obj;
            }
            z10 = this.f27724a;
            tVar2 = (p195j3.t) this.f27726c;
            p020ai.r.b(obj);
        }
        zBooleanValue = z10;
        tVar = tVar2;
        AbstractC5090j abstractC5090jD = tVar.d(C2781u.a(c2758i.f27770a));
        kotlin.jvm.internal.l.e(abstractC5090jD, "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetSession");
        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
        this.f27726c = null;
        this.f27725b = 3;
        objInvoke = this.f27731h.invoke(tVar, (C2764l) abstractC5090jD, boolValueOf, this);
        if (objInvoke == aVar) {
            return aVar;
        }
        return objInvoke;
        zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            AbstractC5090j abstractC5090jD2 = tVar.d(C2781u.a(c2758i.f27770a));
            kotlin.jvm.internal.l.e(abstractC5090jD2, "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetSession");
            Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue);
            this.f27726c = null;
            this.f27725b = 3;
            objInvoke = this.f27731h.invoke(tVar, (C2764l) abstractC5090jD2, boolValueOf2, this);
            if (objInvoke == aVar) {
                return objInvoke;
            }
        } else {
            AbstractC2753f0 abstractC2753f0 = this.f27729f;
            abstractC2753f0.getClass();
            C2764l c2764l = new C2764l(abstractC2753f0, c2758i, this.f27730g);
            this.f27726c = tVar;
            this.f27724a = zBooleanValue;
            this.f27725b = 2;
            if (tVar.e(context, c2764l, this) != aVar) {
                tVar2 = tVar;
                z10 = zBooleanValue;
                zBooleanValue = z10;
                tVar = tVar2;
                AbstractC5090j abstractC5090jD3 = tVar.d(C2781u.a(c2758i.f27770a));
                kotlin.jvm.internal.l.e(abstractC5090jD3, "null cannot be cast to non-null type androidx.glance.appwidget.AppWidgetSession");
                Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue);
                this.f27726c = null;
                this.f27725b = 3;
                objInvoke = this.f27731h.invoke(tVar, (C2764l) abstractC5090jD3, boolValueOf3, this);
                if (objInvoke == aVar) {
                    return objInvoke;
                }
            }
        }
        return aVar;
    }
}
