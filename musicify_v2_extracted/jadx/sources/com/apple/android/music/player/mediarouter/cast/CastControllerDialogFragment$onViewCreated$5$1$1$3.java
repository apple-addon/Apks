package com.apple.android.music.player.mediarouter.cast;

import E1.M;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "sessionState", "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@p150gi.e(c = "com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1$1$3", f = "CastControllerDialogFragment.kt", l = {}, m = "invokeSuspend")
public final class CastControllerDialogFragment$onViewCreated$5$1$1$3 extends p150gi.i implements p<CastSessionState, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CastControllerDialogFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CastControllerDialogFragment$onViewCreated$5$1$1$3(CastControllerDialogFragment castControllerDialogFragment, Continuation<? super CastControllerDialogFragment$onViewCreated$5$1$1$3> continuation) {
        super(2, continuation);
        this.this$0 = castControllerDialogFragment;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CastControllerDialogFragment$onViewCreated$5$1$1$3 castControllerDialogFragment$onViewCreated$5$1$1$3 = new CastControllerDialogFragment$onViewCreated$5$1$1$3(this.this$0, continuation);
        castControllerDialogFragment$onViewCreated$5$1$1$3.L$0 = obj;
        return castControllerDialogFragment$onViewCreated$5$1$1$3;
    }

    @Override // p308oi.p
    public final Object invoke(CastSessionState castSessionState, Continuation<? super Unit> continuation) {
        return ((CastControllerDialogFragment$onViewCreated$5$1$1$3) create(castSessionState, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r.b(obj);
        CastSessionState castSessionState = (CastSessionState) this.L$0;
        if (castSessionState instanceof CastSessionState.Connected) {
            this.this$0.castSession = ((CastSessionState.Connected) castSessionState).getSession();
            this.this$0.updateCastInfo();
        } else if ((castSessionState instanceof CastSessionState.Disconnected) && M.g(this.this$0).f14735b.f() != null) {
            M.g(this.this$0).f();
        }
        return Unit.f62964a;
    }
}
