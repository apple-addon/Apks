package com.apple.android.music.player;

import android.os.Bundle;
import com.apple.android.music.playback.MediaSessionConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.player.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionCallbacks$onCustomCommand$2", f = "MediaSessionCallbacks.kt", l = {}, m = "invokeSuspend")
public final class C3889d0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3891e0 f46356b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3889d0(int i10, C3891e0 c3891e0, Continuation<? super C3889d0> continuation) {
        super(2, continuation);
        this.f46355a = i10;
        this.f46356b = c3891e0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3889d0(this.f46355a, this.f46356b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3889d0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        Bundle bundle = new Bundle();
        bundle.putInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_IS_CONTINUOUS_PLAYBACK_ON, this.f46355a);
        this.f46356b.f46374a.j(bundle);
        return Unit.f62964a;
    }
}
