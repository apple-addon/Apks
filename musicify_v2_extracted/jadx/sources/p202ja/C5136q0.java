package p202ja;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: ja.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.LyricsPreferencesManager$playerLyricsTranslationSelectedFlow$1", f = "LyricsPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class C5136q0 extends i implements p<Boolean, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f60900a;

    public C5136q0() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5136q0 c5136q0 = new C5136q0(2, continuation);
        c5136q0.f60900a = ((Boolean) obj).booleanValue();
        return c5136q0;
    }

    @Override // p308oi.p
    public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        Boolean bool2 = bool;
        bool2.booleanValue();
        return ((C5136q0) create(bool2, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        boolean z10 = this.f60900a;
        C5120i0 c5120i0 = C5120i0.f60834a;
        C5120i0.f60852t = Boolean.valueOf(z10);
        return Unit.f62964a;
    }
}
