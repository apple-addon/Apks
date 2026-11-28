package p712ja;

import ai.C8541r;
import com.apple.android.music.player.EnumC13614O;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.LyricsPreferencesManager$lyricsLargerTextOptionFlow$2", m24904f = "LyricsPreferencesManager.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C19449m0 extends AbstractC18781i implements InterfaceC21237p<EnumC13614O, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f62472a;

    public C19449m0() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19449m0 c19449m0 = new C19449m0(2, continuation);
        c19449m0.f62472a = obj;
        return c19449m0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(EnumC13614O enumC13614O, Continuation<? super Unit> continuation) {
        return ((C19449m0) create(enumC13614O, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        EnumC13614O enumC13614O = (EnumC13614O) this.f62472a;
        C19441i0 c19441i0 = C19441i0.f62417a;
        C19441i0.f62434r = enumC13614O;
        return Unit.f64582a;
    }
}
