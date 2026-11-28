package com.apple.android.music.player;

import ai.C8541r;
import android.os.Bundle;
import com.apple.android.music.playback.MediaSessionConstants;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.player.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.player.MediaSessionCallbacks$onCustomCommand$2", m24904f = "MediaSessionCallbacks.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C13651d0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f47626a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C13654e0 f47627b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13651d0(int i10, C13654e0 c13654e0, Continuation<? super C13651d0> continuation) {
        super(2, continuation);
        this.f47626a = i10;
        this.f47627b = c13654e0;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C13651d0(this.f47626a, this.f47627b, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
        return ((C13651d0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        Bundle bundle = new Bundle();
        bundle.putInt(MediaSessionConstants.PLAYBACK_STATE_EXTRA_IS_CONTINUOUS_PLAYBACK_ON, this.f47626a);
        this.f47627b.f47645a.m17473j(bundle);
        return Unit.f64582a;
    }
}
