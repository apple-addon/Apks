package com.apple.android.music.player;

import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.player.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionManager$CastSessionManagerListener$onSessionResumed$1", f = "MediaSessionManager.kt", l = {}, m = "invokeSuspend")
public final class C3940j0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3946m0.a f46970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3946m0 f46971b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3940j0(C3946m0.a aVar, C3946m0 c3946m0, Continuation<? super C3940j0> continuation) {
        super(2, continuation);
        this.f46970a = aVar;
        this.f46971b = c3946m0;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3940j0(this.f46970a, this.f46971b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3940j0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        C3946m0.a aVar2 = this.f46970a;
        aVar2.f47010b = false;
        String str = aVar2.f47009a;
        C3946m0 c3946m0 = this.f46971b;
        Objects.toString(c3946m0.f46992h);
        MediaPlayerController mediaPlayerController = c3946m0.f46992h;
        CastMediaPlayerController castMediaPlayerController = mediaPlayerController instanceof CastMediaPlayerController ? (CastMediaPlayerController) mediaPlayerController : null;
        if (castMediaPlayerController != null) {
            castMediaPlayerController.sendBag();
        } else {
            C3946m0.a(c3946m0);
        }
        return Unit.f62964a;
    }
}
