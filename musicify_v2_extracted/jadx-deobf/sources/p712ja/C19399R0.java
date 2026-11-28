package p712ja;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.R0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.SearchPreferencesManager$searchNonsubUpsellCloseTimeFlow$1", m24904f = "SearchPreferencesManager.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C19399R0 extends AbstractC18781i implements InterfaceC21237p<Long, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ long f62125a;

    public C19399R0() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19399R0 c19399r0 = new C19399R0(2, continuation);
        c19399r0.f62125a = ((Number) obj).longValue();
        return c19399r0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Long l, Continuation<? super Unit> continuation) {
        return ((C19399R0) create(Long.valueOf(l.longValue()), continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        long j10 = this.f62125a;
        C19390M0 c19390m0 = C19390M0.f62101a;
        C19390M0.f62106f = new Long(j10);
        return Unit.f64582a;
    }
}
