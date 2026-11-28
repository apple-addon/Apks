package com.apple.android.music.player;

import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.controller.MediaPlayerController;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaPlaybackService$handleLogout$1", f = "MediaPlaybackService.kt", l = {BR.label}, m = "invokeSuspend")
public final class W extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaPlaybackService f46285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaPlayerController f46286c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(MediaPlaybackService mediaPlaybackService, MediaPlayerController mediaPlayerController, Continuation<? super W> continuation) {
        super(2, continuation);
        this.f46285b = mediaPlaybackService;
        this.f46286c = mediaPlayerController;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new W(this.f46285b, this.f46286c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((W) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f46284a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            C3946m0 c3946m0 = this.f46285b.f46073Q;
            if (c3946m0 == null) {
                kotlin.jvm.internal.l.m("mediaSessionManager");
                throw null;
            }
            this.f46284a = 1;
            if (c3946m0.h(this.f46286c, false, this) == aVar) {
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
