package p712ja;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: ja.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.preferences.ConcertsPreferencesManager$concertSelectedLocationDisplayNameFlow$1", m24904f = "ConcertsPreferencesManager.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C19466v extends AbstractC18781i implements InterfaceC21237p<String, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ Object f62580a;

    public C19466v() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C19466v c19466v = new C19466v(2, continuation);
        c19466v.f62580a = obj;
        return c19466v;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(String str, Continuation<? super Unit> continuation) {
        return ((C19466v) create(str, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        String str = (String) this.f62580a;
        C19458r c19458r = C19458r.f62485a;
        C19458r.f62500p = str;
        return Unit.f64582a;
    }
}
