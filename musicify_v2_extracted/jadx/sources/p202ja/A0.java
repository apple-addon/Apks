package p202ja;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.PlaybackPreferencesManager$vocalAttenuationBubbleTipDismissedFlow$1", f = "PlaybackPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class A0 extends i implements p<Boolean, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f60372a;

    public A0() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        A0 a10 = new A0(2, continuation);
        a10.f60372a = ((Boolean) obj).booleanValue();
        return a10;
    }

    @Override // p308oi.p
    public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        Boolean bool2 = bool;
        bool2.booleanValue();
        return ((A0) create(bool2, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        boolean z10 = this.f60372a;
        C5143u0 c5143u0 = C5143u0.f60961a;
        C5143u0.f60956A = Boolean.valueOf(z10);
        return Unit.f62964a;
    }
}
