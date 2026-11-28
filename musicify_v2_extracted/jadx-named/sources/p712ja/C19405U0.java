package p712ja;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.U0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.SocialPreferencesManager$isAllowExplicitProfilesConnectFlow$1", m24904f = "SocialPreferencesManager.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C19405U0 extends AbstractC18781i implements InterfaceC21237p<Boolean, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ boolean f62156a;

    public C19405U0() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19405U0 c19405u0 = new C19405U0(2, continuation);
        c19405u0.f62156a = ((Boolean) obj).booleanValue();
        return c19405u0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        Boolean bool2 = bool;
        bool2.booleanValue();
        return ((C19405U0) create(bool2, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        boolean z10 = this.f62156a;
        C19403T0 c19403t0 = C19403T0.f62133a;
        C19403T0.f62147o = Boolean.valueOf(z10);
        return Unit.f64582a;
    }
}
