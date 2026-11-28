package com.apple.android.music.player;

import ai.C8541r;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.controller.MediaPlayerController;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.player.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaPlaybackService$handleLogout$1", m24904f = "MediaPlaybackService.kt", m24905l = {C13449BR.label}, m24906m = "invokeSuspend")
public final class C13633W extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f47554a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaPlaybackService f47555b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaPlayerController f47556c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13633W(MediaPlaybackService mediaPlaybackService, MediaPlayerController mediaPlayerController, Continuation<? super C13633W> continuation) {
        super(2, continuation);
        this.f47555b = mediaPlaybackService;
        this.f47556c = mediaPlayerController;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13633W(this.f47555b, this.f47556c, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13633W) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f47554a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C13834m0 c13834m0 = this.f47555b.f47340Q;
            if (c13834m0 == null) {
                C19981l.m26531m("mediaSessionManager");
                throw null;
            }
            this.f47554a = 1;
            if (c13834m0.m17472h(this.f47556c, false, this) == enumC18475a) {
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
