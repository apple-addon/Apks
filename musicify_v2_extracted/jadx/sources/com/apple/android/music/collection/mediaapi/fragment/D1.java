package com.apple.android.music.collection.mediaapi.fragment;

import Ta.C2393s;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment$triggerGenerationCancelAnimationOnBackPressed$1", f = "PlaylistEditFragment.kt", l = {1383}, m = "invokeSuspend")
public final class D1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditFragment f38717b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D1(PlaylistEditFragment playlistEditFragment, Continuation<? super D1> continuation) {
        super(2, continuation);
        this.f38717b = playlistEditFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new D1(this.f38717b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((D1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f38716a;
        PlaylistEditFragment playlistEditFragment = this.f38717b;
        if (i10 == 0) {
            p020ai.r.b(obj);
            C2393s c2393s = C2393s.f21386a;
            Ck.h0 h0Var = new Ck.h0(playlistEditFragment, 4);
            this.f38716a = 1;
            if (c2393s.d(h0Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        playlistEditFragment.finish();
        return Unit.f62964a;
    }
}
