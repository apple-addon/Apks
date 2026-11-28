package p712ja;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.w0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.PlaybackPreferencesManager$isPlaybackUseListeningHistoryFlow$1", m24904f = "PlaybackPreferencesManager.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C19469w0 extends AbstractC18781i implements InterfaceC21237p<Boolean, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ boolean f62585a;

    public C19469w0() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19469w0 c19469w0 = new C19469w0(2, continuation);
        c19469w0.f62585a = ((Boolean) obj).booleanValue();
        return c19469w0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        Boolean bool2 = bool;
        bool2.booleanValue();
        return ((C19469w0) create(bool2, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        boolean z10 = this.f62585a;
        C19465u0 c19465u0 = C19465u0.f62547a;
        C19465u0.f62571y = Boolean.valueOf(z10);
        return Unit.f64582a;
    }
}
