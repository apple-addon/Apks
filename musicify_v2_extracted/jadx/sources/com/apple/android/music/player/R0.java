package com.apple.android.music.player;

import J4.C1483x;
import J4.r4;
import android.content.Context;
import android.os.Bundle;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.MediaSessionConstants;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.utils.C4153i;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.PlayerHelper$playNext$1", f = "PlayerHelper.kt", l = {700}, m = "invokeSuspend")
public final class R0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CollectionItemView f46205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f46206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f46207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ F9.a f46208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a1 f46209f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R0(CollectionItemView collectionItemView, Context context, int i10, F9.a aVar, a1 a1Var, Continuation continuation) {
        super(2, continuation);
        this.f46205b = collectionItemView;
        this.f46206c = context;
        this.f46207d = i10;
        this.f46208e = aVar;
        this.f46209f = a1Var;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new R0(this.f46205b, this.f46206c, this.f46207d, this.f46208e, this.f46209f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((R0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        C1483x c1483x;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f46204a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            CollectionItemView collectionItemView = this.f46205b;
            Context context = this.f46206c;
            this.f46204a = 1;
            obj = C4153i.b(collectionItemView, context, false, true, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            L0 l10 = L0.f45981a;
            Context context2 = this.f46206c;
            CollectionItemView collectionItemView2 = this.f46205b;
            int i11 = this.f46207d;
            F9.a aVar2 = this.f46208e;
            l10.getClass();
            PlaybackQueueItemProvider playbackQueueItemProviderL = L0.l(context2, collectionItemView2, null, -1, false, false, i11, aVar2, null);
            if (playbackQueueItemProviderL != null && (c1483x = p182ia.a.f59746f) != null) {
                Bundle bundle = new Bundle(2);
                bundle.putParcelable(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_ITEM_PROVIDER, playbackQueueItemProviderL);
                bundle.putInt(MediaSessionConstants.COMMAND_ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE, 3);
                c1483x.q0(new r4(MediaSessionConstants.COMMAND_ADD_QUEUE_ITEMS, bundle), bundle);
                a1 a1Var = this.f46209f;
                if (a1Var != null) {
                    a1Var.invoke(Boolean.TRUE);
                }
                return Unit.f62964a;
            }
        }
        a1 a1Var2 = this.f46209f;
        if (a1Var2 != null) {
            a1Var2.invoke(Boolean.FALSE);
        }
        return Unit.f62964a;
    }
}
