package com.apple.android.music.player.mediarouter.cast;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p089E1.C0953M;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m26487d2 = {"<anonymous>", "", "sessionState", "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;"}, m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC18777e(m24903c = "com.apple.android.music.player.mediarouter.cast.CastControllerDialogFragment$onViewCreated$5$1$1$3", m24904f = "CastControllerDialogFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class CastControllerDialogFragment$onViewCreated$5$1$1$3 extends AbstractC18781i implements InterfaceC21237p<CastSessionState, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CastControllerDialogFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CastControllerDialogFragment$onViewCreated$5$1$1$3(CastControllerDialogFragment castControllerDialogFragment, Continuation<? super CastControllerDialogFragment$onViewCreated$5$1$1$3> continuation) {
        super(2, continuation);
        this.this$0 = castControllerDialogFragment;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CastControllerDialogFragment$onViewCreated$5$1$1$3 castControllerDialogFragment$onViewCreated$5$1$1$3 = new CastControllerDialogFragment$onViewCreated$5$1$1$3(this.this$0, continuation);
        castControllerDialogFragment$onViewCreated$5$1$1$3.L$0 = obj;
        return castControllerDialogFragment$onViewCreated$5$1$1$3;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(CastSessionState castSessionState, Continuation<? super Unit> continuation) {
        return ((CastControllerDialogFragment$onViewCreated$5$1$1$3) create(castSessionState, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(obj);
        CastSessionState castSessionState = (CastSessionState) this.L$0;
        if (castSessionState instanceof CastSessionState.Connected) {
            this.this$0.castSession = ((CastSessionState.Connected) castSessionState).getSession();
            this.this$0.updateCastInfo();
        } else if ((castSessionState instanceof CastSessionState.Disconnected) && C0953M.m1666g(this.this$0).f14923b.m7307f() != null) {
            C0953M.m1666g(this.this$0).m6721f();
        }
        return Unit.f64582a;
    }
}
