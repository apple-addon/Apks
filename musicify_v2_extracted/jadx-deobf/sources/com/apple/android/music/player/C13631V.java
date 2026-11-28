package com.apple.android.music.player;

import ai.C8541r;
import android.os.Handler;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.controller.MediaPlayerControllerFactory;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.player.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackService$handleIntent$4", m24904f = "MediaPlaybackService.kt", m24905l = {C13449BR.isEnabled}, m24906m = "invokeSuspend")
public final class C13631V extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f47512a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaPlaybackService f47513b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13631V(MediaPlaybackService mediaPlaybackService, Continuation<? super C13631V> continuation) {
        super(2, continuation);
        this.f47513b = mediaPlaybackService;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13631V(this.f47513b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13631V) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f47512a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            MediaPlaybackService mediaPlaybackService = this.f47513b;
            C13834m0 c13834m0 = mediaPlaybackService.f47340Q;
            if (c13834m0 == null) {
                C19981l.m26531m("mediaSessionManager");
                throw null;
            }
            Handler handler = mediaPlaybackService.f47343x;
            if (handler == null) {
                C19981l.m26531m("serviceHandler");
                throw null;
            }
            MediaPlayerController mediaPlayerControllerCreateLocalController = MediaPlayerControllerFactory.createLocalController(handler);
            C19981l.m26524f(mediaPlayerControllerCreateLocalController, "createLocalController(...)");
            this.f47512a = 1;
            if (c13834m0.m17472h(mediaPlayerControllerCreateLocalController, false, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
