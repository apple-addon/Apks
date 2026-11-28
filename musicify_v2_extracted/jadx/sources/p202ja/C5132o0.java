package p202ja;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: ja.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.LyricsPreferencesManager$lyricsTranslationsButtonDisplayCountFlow$1", f = "LyricsPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class C5132o0 extends i implements p<Integer, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ int f60894a;

    public C5132o0() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5132o0 c5132o0 = new C5132o0(2, continuation);
        c5132o0.f60894a = ((Number) obj).intValue();
        return c5132o0;
    }

    @Override // p308oi.p
    public final Object invoke(Integer num, Continuation<? super Unit> continuation) {
        return ((C5132o0) create(Integer.valueOf(num.intValue()), continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        int i10 = this.f60894a;
        C5120i0 c5120i0 = C5120i0.f60834a;
        C5120i0.f60848p = new Integer(i10);
        return Unit.f62964a;
    }
}
