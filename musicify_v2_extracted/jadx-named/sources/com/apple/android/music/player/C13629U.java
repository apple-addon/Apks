package com.apple.android.music.player;

import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.playback.model.StoreMediaItem;
import com.apple.android.music.playback.model.StoreMediaItemConverter;
import com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.player.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13629U implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaybackQueueItemProvider.CancellationContext f47508a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseContentItem f47509b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaPlayerController f47510c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C13629U(PlaybackQueueItemProvider.CancellationContext cancellationContext, C13622Q c13622q, PlaybackItem playbackItem, MediaPlayerController mediaPlayerController) {
        this.f47508a = cancellationContext;
        this.f47509b = (BaseContentItem) playbackItem;
        this.f47510c = mediaPlayerController;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.PlaybackItem] */
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        PlaybackQueueItemProvider.CancellationContext cancellationContext = this.f47508a;
        Objects.toString(cancellationContext);
        Boolean boolValueOf = cancellationContext != null ? Boolean.valueOf(cancellationContext.isCanceled()) : null;
        if (boolValueOf == null || boolValueOf.booleanValue()) {
            return Unit.f64582a;
        }
        MediaPlayerController mediaPlayerController = this.f47510c;
        int playbackQueueItemCount = mediaPlayerController.getPlaybackQueueItemCount();
        ?? r10 = this.f47509b;
        String subscriptionStoreId = r10.getSubscriptionStoreId();
        if (subscriptionStoreId == null) {
            subscriptionStoreId = r10.getId();
        }
        String collectionId = r10.getCollectionId();
        if (collectionId == null) {
            collectionId = r10.getContainerId();
        }
        String title = r10.getTitle();
        int i10 = r10.getContentType() == 9 ? 3 : 0;
        String url = r10.getUrl();
        String imageUrl = r10.getImageUrl();
        String stationProviderName = r10.getStationProviderName();
        String recommendationId = r10.getRecommendationId();
        boolean isMediaKindVideo = r10.getIsMediaKindVideo();
        boolean zIsLiveRadio = r10 instanceof RadioStation ? ((RadioStation) r10).isLiveRadio() : false;
        StoreMediaItem storeMediaItemFromPlaybackItem = StoreMediaItemConverter.fromPlaybackItem(r10);
        AutoPlayPlaybackQueueItemProvider.Builder builder = new AutoPlayPlaybackQueueItemProvider.Builder();
        builder.setStartItemIndex(playbackQueueItemCount);
        builder.isPlaybackItem(true);
        builder.stationId(subscriptionStoreId);
        builder.containerId(collectionId);
        builder.title(title);
        builder.containerType(i10);
        builder.itemUrl(url);
        builder.imageUrl(imageUrl);
        builder.stationProviderName(stationProviderName);
        builder.recommendationId(recommendationId);
        builder.isMediaKindVideo(isMediaKindVideo);
        builder.isLiveRadio(zIsLiveRadio);
        builder.playActivityFeatureName("now_playing");
        builder.item(storeMediaItemFromPlaybackItem);
        BaseRadioPlaybackQueueItemProvider baseRadioPlaybackQueueItemProviderBuild = builder.build();
        C19981l.m26523e(baseRadioPlaybackQueueItemProviderBuild, "null cannot be cast to non-null type com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider");
        AutoPlayPlaybackQueueItemProvider autoPlayPlaybackQueueItemProvider = (AutoPlayPlaybackQueueItemProvider) baseRadioPlaybackQueueItemProviderBuild;
        autoPlayPlaybackQueueItemProvider.setMinItemsToMaintain(iIntValue2);
        autoPlayPlaybackQueueItemProvider.setMaxQueueSizeInRequest(iIntValue);
        autoPlayPlaybackQueueItemProvider.setCancellationContext(cancellationContext);
        mediaPlayerController.addQueueItems(autoPlayPlaybackQueueItemProvider, 2);
        return Unit.f64582a;
    }
}
