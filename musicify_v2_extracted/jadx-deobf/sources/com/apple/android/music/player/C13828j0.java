package com.apple.android.music.player;

import ai.C8541r;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.player.mediarouter.cast.CastMediaPlayerController;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.player.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaSessionManager$CastSessionManagerListener$onSessionResumed$1", m24904f = "MediaSessionManager.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C13828j0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C13834m0.a f48245a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C13834m0 f48246b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13828j0(C13834m0.a aVar, C13834m0 c13834m0, Continuation<? super C13828j0> continuation) {
        super(2, continuation);
        this.f48245a = aVar;
        this.f48246b = c13834m0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13828j0(this.f48245a, this.f48246b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13828j0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C13834m0.a aVar = this.f48245a;
        aVar.f48287b = false;
        String str = aVar.f48286a;
        C13834m0 c13834m0 = this.f48246b;
        Objects.toString(c13834m0.f48267h);
        MediaPlayerController mediaPlayerController = c13834m0.f48267h;
        CastMediaPlayerController castMediaPlayerController = mediaPlayerController instanceof CastMediaPlayerController ? (CastMediaPlayerController) mediaPlayerController : null;
        if (castMediaPlayerController != null) {
            castMediaPlayerController.sendBag();
        } else {
            C13834m0.m17464a(c13834m0);
        }
        return Unit.f64582a;
    }
}
