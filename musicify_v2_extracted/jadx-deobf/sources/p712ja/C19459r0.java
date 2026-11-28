package p712ja;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.NotificationsPreferencesManager$onboardingArtistShowNotificationEnabledFlow$1", m24904f = "NotificationsPreferencesManager.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C19459r0 extends AbstractC18781i implements InterfaceC21237p<Integer, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ int f62519a;

    public C19459r0() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19459r0 c19459r0 = new C19459r0(2, continuation);
        c19459r0.f62519a = ((Number) obj).intValue();
        return c19459r0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Integer num, Continuation<? super Unit> continuation) {
        return ((C19459r0) create(Integer.valueOf(num.intValue()), continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        int i10 = this.f62519a;
        C19463t0 c19463t0 = C19463t0.f62524a;
        C19463t0.f62540q = new Integer(i10);
        return Unit.f64582a;
    }
}
