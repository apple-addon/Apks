package com.apple.android.music.player;

import J4.A1;
import android.os.Bundle;
import com.apple.android.music.playback.MediaSessionConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.player.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionManager$CastSessionManagerListener$onSessionStarted$1", f = "MediaSessionManager.kt", l = {}, m = "invokeSuspend")
public final class C3942k0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3946m0 f46972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f46973b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3942k0(C3946m0 c3946m0, String str, Continuation<? super C3942k0> continuation) {
        super(2, continuation);
        this.f46972a = c3946m0;
        this.f46973b = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3942k0(this.f46972a, this.f46973b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3942k0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Bundle bundle;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        A1.b bVar = this.f46972a.f46986b;
        if (bVar != null) {
            if (bVar == null || (bundle = bVar.f8937a.f8076D) == null) {
                bundle = new Bundle();
            }
            bundle.putString(MediaSessionConstants.EXTRA_CONNECTED_CAST, this.f46973b);
            bVar.e(bundle);
        }
        return Unit.f62964a;
    }
}
