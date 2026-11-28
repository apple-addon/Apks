package com.apple.android.music.player;

import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.utils.C4153i;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.PlayerHelper$playNext$4", f = "PlayerHelper.kt", l = {745}, m = "invokeSuspend")
public final class S0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f46218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CollectionItemView f46219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseActivity f46220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CollectionItemView f46221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ F9.a f46222f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S0(CollectionItemView collectionItemView, BaseActivity baseActivity, CollectionItemView collectionItemView2, F9.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f46219c = collectionItemView;
        this.f46220d = baseActivity;
        this.f46221e = collectionItemView2;
        this.f46222f = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        S0 s10 = new S0(this.f46219c, this.f46220d, this.f46221e, this.f46222f, continuation);
        s10.f46218b = obj;
        return s10;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((S0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Nj.G g10;
        PlaybackQueueItemProvider playbackQueueItemProviderBuild;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f46217a;
        BaseActivity baseActivity = this.f46220d;
        CollectionItemView collectionItemView = this.f46219c;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Nj.G g11 = (Nj.G) this.f46218b;
            this.f46218b = g11;
            this.f46217a = 1;
            Object objB = C4153i.b(collectionItemView, baseActivity, false, true, this);
            if (objB == aVar) {
                return aVar;
            }
            g10 = g11;
            obj = objB;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g10 = (Nj.G) this.f46218b;
            p020ai.r.b(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            kotlin.jvm.internal.l.g(g10, "<this>");
            return Unit.f62964a;
        }
        if (this.f46221e.isInLibrary()) {
            LibraryItemPlaybackQueueItemProvider.Builder builderPlayActivityFeatureName = new LibraryItemPlaybackQueueItemProvider.Builder(collectionItemView).playActivityFeatureName(L0.o(baseActivity));
            F9.a aVar2 = this.f46222f;
            if (aVar2 != null) {
                builderPlayActivityFeatureName.filterOfflineContent(aVar2.f4103a);
                builderPlayActivityFeatureName.filterByContentType(aVar2.f4104b);
                builderPlayActivityFeatureName.filterById(aVar2.f4106d);
            }
            L0.f45981a.getClass();
            builderPlayActivityFeatureName.isMirroringRemoteQueue(L0.p());
            playbackQueueItemProviderBuild = builderPlayActivityFeatureName.build();
        } else {
            ItemListPlaybackQueueItemProvider.Builder builderPlayActivityFeatureName2 = new ItemListPlaybackQueueItemProvider.Builder().item(collectionItemView instanceof PlaybackItem ? (PlaybackItem) collectionItemView : null).playActivityFeatureName(L0.o(baseActivity));
            L0.f45981a.getClass();
            playbackQueueItemProviderBuild = builderPlayActivityFeatureName2.isMirroringRemoteQueue(L0.p()).build();
        }
        if (playbackQueueItemProviderBuild == null) {
            kotlin.jvm.internal.l.g(g10, "<this>");
            return Unit.f62964a;
        }
        L0.a(L0.f45981a, playbackQueueItemProviderBuild, 3);
        return Unit.f62964a;
    }
}
