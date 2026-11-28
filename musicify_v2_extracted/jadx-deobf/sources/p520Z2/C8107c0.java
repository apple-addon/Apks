package p520Z2;

import ai.C8541r;
import android.os.Bundle;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p705j3.InterfaceC19293t;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: Z2.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.GlanceAppWidget$resize$2", m24904f = "GlanceAppWidget.kt", m24905l = {192}, m24906m = "invokeSuspend", m24907v = 1)
public final class C8107c0 extends AbstractC18781i implements InterfaceC21239r<InterfaceC19293t, C8133l, Boolean, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f28128a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ C8133l f28129b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Bundle f28130c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8107c0(Bundle bundle, Continuation<? super C8107c0> continuation) {
        super(4, continuation);
        this.f28130c = bundle;
    }

    @Override // p803oi.InterfaceC21239r
    public final Object invoke(InterfaceC19293t interfaceC19293t, C8133l c8133l, Boolean bool, Continuation<? super Unit> continuation) {
        bool.getClass();
        C8107c0 c8107c0 = new C8107c0(this.f28130c, continuation);
        c8107c0.f28129b = c8133l;
        return c8107c0.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f28128a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C8133l c8133l = this.f28129b;
            this.f28128a = 1;
            c8133l.getClass();
            Object objM25630i = c8133l.m25630i(new C8133l.b(this.f28130c), this);
            if (objM25630i != enumC18475a) {
                objM25630i = Unit.f64582a;
            }
            if (objM25630i == enumC18475a) {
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
