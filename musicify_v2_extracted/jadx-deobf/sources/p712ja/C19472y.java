package p712ja;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.ConcertsPreferencesManager$isConcertSelectedLocationNearbyFlow$1", m24904f = "ConcertsPreferencesManager.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C19472y extends AbstractC18781i implements InterfaceC21237p<Boolean, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ boolean f62591a;

    public C19472y() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19472y c19472y = new C19472y(2, continuation);
        c19472y.f62591a = ((Boolean) obj).booleanValue();
        return c19472y;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        Boolean bool2 = bool;
        bool2.booleanValue();
        return ((C19472y) create(bool2, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        boolean z10 = this.f62591a;
        C19458r c19458r = C19458r.f62485a;
        C19458r.f62499o = Boolean.valueOf(z10);
        return Unit.f64582a;
    }
}
