package androidx.glance.appwidget;

import Nj.InterfaceC1721r0;
import Z2.C2764l;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p150gi.i;
import p195j3.t;
import p308oi.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.glance.appwidget.GlanceRemoteViewsService$GlanceRemoteViewsFactory$startSessionIfNeededAndWaitUntilReady$job$1", f = "GlanceRemoteViewsService.kt", l = {128}, m = "invokeSuspend", v = 1)
public final class e extends i implements r<t, C2764l, Boolean, Continuation<? super InterfaceC1721r0>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ C2764l f31220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ boolean f31221c;

    @Override // p308oi.r
    public final Object invoke(t tVar, C2764l c2764l, Boolean bool, Continuation<? super InterfaceC1721r0> continuation) {
        boolean zBooleanValue = bool.booleanValue();
        e eVar = new e(4, continuation);
        eVar.f31220b = c2764l;
        eVar.f31221c = zBooleanValue;
        return eVar.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f31219a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        C2764l c2764l = this.f31220b;
        if (this.f31221c) {
            return null;
        }
        this.f31219a = 1;
        Object objM = c2764l.m(this);
        return objM == aVar ? aVar : objM;
    }
}
