package com.apple.android.music.player;

import J4.A1;
import android.os.Bundle;
import com.apple.android.music.playback.MediaSessionConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.player.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.MediaSessionManager$CastSessionManagerListener$onSessionEnded$1", f = "MediaSessionManager.kt", l = {}, m = "invokeSuspend")
public final class C3938i0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3946m0 f46954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3946m0.a f46955b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3938i0(C3946m0.a aVar, C3946m0 c3946m0, Continuation continuation) {
        super(2, continuation);
        this.f46954a = c3946m0;
        this.f46955b = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3938i0(this.f46955b, this.f46954a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C3938i0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Bundle bundle;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        Bundle bundle2 = new Bundle();
        C3946m0 c3946m0 = this.f46954a;
        A1.b bVar = c3946m0.f46986b;
        if (bVar != null && (bundle = bVar.f8937a.f8076D) != null) {
            bundle2.putAll(bundle);
        }
        bundle2.remove(MediaSessionConstants.EXTRA_CONNECTED_CAST);
        A1.b bVar2 = c3946m0.f46986b;
        if (bVar2 != null) {
            bVar2.e(bundle2);
        }
        C3946m0.i(c3946m0, !this.f46955b.f47010b);
        return Unit.f62964a;
    }
}
