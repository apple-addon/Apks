package p712ja;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.LyricsPreferencesManager$lyricsTranslationsButtonDisplayCountFlow$1", m24904f = "LyricsPreferencesManager.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C19453o0 extends AbstractC18781i implements InterfaceC21237p<Integer, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ int f62478a;

    public C19453o0() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19453o0 c19453o0 = new C19453o0(2, continuation);
        c19453o0.f62478a = ((Number) obj).intValue();
        return c19453o0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Integer num, Continuation<? super Unit> continuation) {
        return ((C19453o0) create(Integer.valueOf(num.intValue()), continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        int i10 = this.f62478a;
        C19441i0 c19441i0 = C19441i0.f62417a;
        C19441i0.f62432p = new Integer(i10);
        return Unit.f64582a;
    }
}
