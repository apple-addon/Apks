package com.apple.android.music.player;

import android.content.Context;
import android.os.Bundle;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.utils.C4153i;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.player.PlayerHelper$playItemCollectionWithShuffle$2", f = "PlayerHelper.kt", l = {BR.isLive}, m = "invokeSuspend")
public final class Q0 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CollectionItemView f46190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f46191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Z6.f f46192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f46193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f46194f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f46195g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f46196h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p448w2.a<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Z6.f f46197a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f46198b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f46199c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ CollectionItemView f46200d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Context f46201e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f46202f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p308oi.a<Unit> f46203g;

        public a(Z6.f fVar, boolean z10, boolean z11, CollectionItemView collectionItemView, Context context, String str, p308oi.a<Unit> aVar) {
            this.f46197a = fVar;
            this.f46198b = z10;
            this.f46199c = z11;
            this.f46200d = collectionItemView;
            this.f46201e = context;
            this.f46202f = str;
            this.f46203g = aVar;
        }

        /* JADX WARN: Code duplicated, block: B:25:0x0071  */
        /* JADX WARN: Code duplicated, block: B:27:0x0080  */
        @Override // p448w2.a
        public final void accept(Boolean bool) {
            PlaybackQueueItemProvider playbackQueueItemProviderBuild;
            boolean zBooleanValue = bool.booleanValue();
            Z6.f fVar = this.f46197a;
            if (fVar == null || fVar.getItemCount() <= 0) {
                return;
            }
            int i10 = this.f46199c ? 0 : -1;
            boolean z10 = fVar instanceof p120f9.b;
            Context context = this.f46201e;
            String str = this.f46202f;
            CollectionItemView collectionItemView = this.f46200d;
            boolean z11 = this.f46198b;
            if (z10) {
                LibraryItemListPlaybackQueueItemProvider.Builder builderGlobalShuffleMode = new LibraryItemListPlaybackQueueItemProvider.Builder().shuffleMode(z11 ? 1 : 0).globalShuffleMode(i10);
                if (z11) {
                    collectionItemView = null;
                }
                playbackQueueItemProviderBuild = builderGlobalShuffleMode.dataSource(fVar, collectionItemView).playActivityFeatureName(L0.o(context)).recommendationId(str).build();
            } else {
                if (fVar instanceof p318p7.a) {
                    Bundle bundle = ((p318p7.a) fVar).f68116b;
                    if ((bundle != null ? bundle.getLong("medialibrary_pid", 0L) : 0L) != 0) {
                        LibraryItemListPlaybackQueueItemProvider.Builder builderGlobalShuffleMode2 = new LibraryItemListPlaybackQueueItemProvider.Builder().shuffleMode(z11 ? 1 : 0).globalShuffleMode(i10);
                        if (z11) {
                            collectionItemView = null;
                        }
                        playbackQueueItemProviderBuild = builderGlobalShuffleMode2.dataSource(fVar, collectionItemView).playActivityFeatureName(L0.o(context)).recommendationId(str).build();
                    }
                }
                ItemListPlaybackQueueItemProvider.Builder builderGlobalShuffleMode3 = new ItemListPlaybackQueueItemProvider.Builder().shuffleMode(z11 ? 1 : 0).globalShuffleMode(i10);
                if (z11) {
                    collectionItemView = null;
                }
                ItemListPlaybackQueueItemProvider.Builder builderRecommendationId = builderGlobalShuffleMode3.dataSource(fVar, collectionItemView).playActivityFeatureName(L0.o(context)).recommendationId(str);
                L0.f45981a.getClass();
                playbackQueueItemProviderBuild = builderRecommendationId.isMirroringRemoteQueue(L0.p()).build();
            }
            this.f46203g.invoke();
            L0.E(0, 24, context, playbackQueueItemProviderBuild, zBooleanValue);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q0(CollectionItemView collectionItemView, Context context, Z6.f fVar, boolean z10, boolean z11, String str, p308oi.a<Unit> aVar, Continuation<? super Q0> continuation) {
        super(2, continuation);
        this.f46190b = collectionItemView;
        this.f46191c = context;
        this.f46192d = fVar;
        this.f46193e = z10;
        this.f46194f = z11;
        this.f46195g = str;
        this.f46196h = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        p308oi.a<Unit> aVar = this.f46196h;
        return new Q0(this.f46190b, this.f46191c, this.f46192d, this.f46193e, this.f46194f, this.f46195g, aVar, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((Q0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f46189a;
        CollectionItemView collectionItemView = this.f46190b;
        if (i10 == 0) {
            p020ai.r.b(obj);
            this.f46189a = 1;
            obj = C4153i.b(collectionItemView, this.f46191c, false, true, this);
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
            L0.f45981a.getClass();
            if (L0.g(collectionItemView)) {
                return Unit.f62964a;
            }
            if (!L0.e(null, collectionItemView)) {
                return Unit.f62964a;
            }
            p308oi.a<Unit> aVar2 = this.f46196h;
            Z6.f fVar = this.f46192d;
            boolean z10 = this.f46193e;
            boolean z11 = this.f46194f;
            CollectionItemView collectionItemView2 = this.f46190b;
            Context context = this.f46191c;
            L0.d(collectionItemView2, context, new a(fVar, z10, z11, collectionItemView2, context, this.f46195g, aVar2));
        }
        return Unit.f62964a;
    }
}
