package com.apple.android.music.player;

import android.os.Handler;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.controller.MediaPlayerControllerFactory;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaPlaybackService$handleIntent$4", f = "MediaPlaybackService.kt", l = {BR.isEnabled}, m = "invokeSuspend")
public final class V extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaPlaybackService f46245b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(MediaPlaybackService mediaPlaybackService, Continuation<? super V> continuation) {
        super(2, continuation);
        this.f46245b = mediaPlaybackService;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new V(this.f46245b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((V) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f46244a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            MediaPlaybackService mediaPlaybackService = this.f46245b;
            C3946m0 c3946m0 = mediaPlaybackService.f46073Q;
            if (c3946m0 == null) {
                kotlin.jvm.internal.l.m("mediaSessionManager");
                throw null;
            }
            Handler handler = mediaPlaybackService.f46075x;
            if (handler == null) {
                kotlin.jvm.internal.l.m("serviceHandler");
                throw null;
            }
            MediaPlayerController mediaPlayerControllerCreateLocalController = MediaPlayerControllerFactory.createLocalController(handler);
            kotlin.jvm.internal.l.f(mediaPlayerControllerCreateLocalController, "createLocalController(...)");
            this.f46244a = 1;
            if (c3946m0.h(mediaPlayerControllerCreateLocalController, false, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
