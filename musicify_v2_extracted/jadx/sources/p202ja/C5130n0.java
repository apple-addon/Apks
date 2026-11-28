package p202ja;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: ja.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.LyricsPreferencesManager$lyricsTranslationsBubbleTipDismissedFlow$1", f = "LyricsPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class C5130n0 extends i implements p<Boolean, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f60892a;

    public C5130n0() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5130n0 c5130n0 = new C5130n0(2, continuation);
        c5130n0.f60892a = ((Boolean) obj).booleanValue();
        return c5130n0;
    }

    @Override // p308oi.p
    public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        Boolean bool2 = bool;
        bool2.booleanValue();
        return ((C5130n0) create(bool2, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        boolean z10 = this.f60892a;
        C5120i0 c5120i0 = C5120i0.f60834a;
        C5120i0.f60847o = Boolean.valueOf(z10);
        return Unit.f62964a;
    }
}
