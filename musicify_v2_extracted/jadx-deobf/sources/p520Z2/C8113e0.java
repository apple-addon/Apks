package p520Z2;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p705j3.InterfaceC19293t;
import p803oi.InterfaceC21239r;

/* JADX INFO: renamed from: Z2.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.GlanceAppWidget$update$4", m24904f = "GlanceAppWidget.kt", m24905l = {C13449BR.hasVariation}, m24906m = "invokeSuspend", m24907v = 1)
public final class C8113e0 extends AbstractC18781i implements InterfaceC21239r<InterfaceC19293t, C8133l, Boolean, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f28139a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ C8133l f28140b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ boolean f28141c;

    @Override // p803oi.InterfaceC21239r
    public final Object invoke(InterfaceC19293t interfaceC19293t, C8133l c8133l, Boolean bool, Continuation<? super Unit> continuation) {
        boolean zBooleanValue = bool.booleanValue();
        C8113e0 c8113e0 = new C8113e0(4, continuation);
        c8113e0.f28140b = c8133l;
        c8113e0.f28141c = zBooleanValue;
        return c8113e0.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f28139a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C8133l c8133l = this.f28140b;
            if (this.f28141c) {
                this.f28139a = 1;
                Object objM25630i = c8133l.m25630i(C8133l.c.f28200a, this);
                if (objM25630i != enumC18475a) {
                    objM25630i = Unit.f64582a;
                }
                if (objM25630i == enumC18475a) {
                    return enumC18475a;
                }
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
