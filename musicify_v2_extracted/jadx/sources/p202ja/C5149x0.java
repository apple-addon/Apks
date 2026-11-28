package p202ja;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: ja.x0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.PlaybackPreferencesManager$isPlayerMotionReducedFlow$1", f = "PlaybackPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class C5149x0 extends i implements p<Boolean, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f61002a;

    public C5149x0() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5149x0 c5149x0 = new C5149x0(2, continuation);
        c5149x0.f61002a = ((Boolean) obj).booleanValue();
        return c5149x0;
    }

    @Override // p308oi.p
    public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        Boolean bool2 = bool;
        bool2.booleanValue();
        return ((C5149x0) create(bool2, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        boolean z10 = this.f61002a;
        C5143u0 c5143u0 = C5143u0.f60961a;
        C5143u0.f60980u = Boolean.valueOf(z10);
        return Unit.f62964a;
    }
}
