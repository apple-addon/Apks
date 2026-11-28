package p202ja;

import com.apple.android.music.player.O;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: ja.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.LyricsPreferencesManager$lyricsLargerTextOptionFlow$2", f = "LyricsPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class C5128m0 extends i implements p<O, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f60888a;

    public C5128m0() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5128m0 c5128m0 = new C5128m0(2, continuation);
        c5128m0.f60888a = obj;
        return c5128m0;
    }

    @Override // p308oi.p
    public final Object invoke(O o10, Continuation<? super Unit> continuation) {
        return ((C5128m0) create(o10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        O o10 = (O) this.f60888a;
        C5120i0 c5120i0 = C5120i0.f60834a;
        C5120i0.f60850r = o10;
        return Unit.f62964a;
    }
}
