package p202ja;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: ja.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.PlaybackPreferencesManager$motionEnabledFlow$1", f = "PlaybackPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class C5151y0 extends i implements p<Boolean, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f61004a;

    public C5151y0() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C5151y0 c5151y0 = new C5151y0(2, continuation);
        c5151y0.f61004a = ((Boolean) obj).booleanValue();
        return c5151y0;
    }

    @Override // p308oi.p
    public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        Boolean bool2 = bool;
        bool2.booleanValue();
        return ((C5151y0) create(bool2, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        boolean z10 = this.f61004a;
        C5143u0 c5143u0 = C5143u0.f60961a;
        C5143u0.f60979t = Boolean.valueOf(z10);
        return Unit.f62964a;
    }
}
