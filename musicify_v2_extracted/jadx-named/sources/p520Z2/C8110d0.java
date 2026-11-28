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

/* JADX INFO: renamed from: Z2.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.glance.appwidget.GlanceAppWidget$triggerAction$2", m24904f = "GlanceAppWidget.kt", m24905l = {C13449BR.hideTitle}, m24906m = "invokeSuspend", m24907v = 1)
public final class C8110d0 extends AbstractC18781i implements InterfaceC21239r<InterfaceC19293t, C8133l, Boolean, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f28135a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ C8133l f28136b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f28137c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8110d0(String str, Continuation<? super C8110d0> continuation) {
        super(4, continuation);
        this.f28137c = str;
    }

    @Override // p803oi.InterfaceC21239r
    public final Object invoke(InterfaceC19293t interfaceC19293t, C8133l c8133l, Boolean bool, Continuation<? super Unit> continuation) {
        bool.getClass();
        C8110d0 c8110d0 = new C8110d0(this.f28137c, continuation);
        c8110d0.f28136b = c8133l;
        return c8110d0.invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f28135a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C8133l c8133l = this.f28136b;
            this.f28135a = 1;
            c8133l.getClass();
            Object objM25630i = c8133l.m25630i(new C8133l.a(this.f28137c), this);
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
