package com.apple.android.music.playback.queue;

import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.common.activity.C11762H;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.model.RadioMediaItem;
import com.apple.android.music.playback.model.StoreMediaItem;
import com.apple.android.music.playback.model.StoreMediaItemConverter;
import com.apple.android.music.playback.model.StoreMediaItemRadioMapParser;
import com.apple.android.music.playback.player.metadata.MetadataItem;
import com.apple.android.music.playback.queue.radio.parser.RadioPlaybackResponseParser;
import com.apple.android.music.playback.reporting.PlayActivityEventBuilder;
import com.apple.android.music.storeapi.model.responses.radio.RadioFetchMetadataResponse;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import p032Ba.C0314f0;
import p067D1.C0767v;
import p182Ib.C2352b;
import p212K.C2947D;
import p292Nj.InterfaceC4124r0;
import p326Pb.C4600b;
import p389Sb.C5925O4;
import p507Y9.C7957h;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class RadioPlaybackQueueItemProvider extends BaseRadioPlaybackQueueItemProvider {
    public static final Parcelable.Creator<RadioPlaybackQueueItemProvider> CREATOR = new Parcelable.Creator<RadioPlaybackQueueItemProvider>() { // from class: com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioPlaybackQueueItemProvider createFromParcel(Parcel parcel) {
            return new RadioPlaybackQueueItemProvider(parcel, 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RadioPlaybackQueueItemProvider[] newArray(int i10) {
            return new RadioPlaybackQueueItemProvider[i10];
        }
    };
    private static final String LOG_TAG = "RadioPlaybackQueue";
    private static final long serialVersionUID = 3;
    byte[] adamIdBlob;
    private InterfaceC4124r0 favoriteListenerJob;
    byte[] jingleBlob;
    private RadioStation station;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends BaseRadioPlaybackQueueItemProvider.Builder {
        private CollectionItemView sourceItem;

        @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder
        public BaseRadioPlaybackQueueItemProvider build() {
            CollectionItemView collectionItemView = this.sourceItem;
            int i10 = 0;
            if (collectionItemView == null) {
                return new RadioPlaybackQueueItemProvider(this, i10);
            }
            if (collectionItemView instanceof PlaybackItem) {
                PlaybackItem playbackItem = (PlaybackItem) collectionItemView;
                super.isPlaybackItem(true);
                String subscriptionStoreId = playbackItem.getSubscriptionStoreId();
                if (subscriptionStoreId != null) {
                    super.stationId(subscriptionStoreId);
                } else {
                    super.stationId(this.sourceItem.getId());
                }
                if (playbackItem.getContainerId() == null) {
                    super.containerId(playbackItem.getCollectionId());
                } else {
                    super.containerId(playbackItem.getContainerId());
                }
                super.title(playbackItem.getCollectionName());
            } else {
                super.stationId(collectionItemView.getId());
                super.title(this.sourceItem.getTitle());
            }
            if (this.sourceItem.getContentType() == 9) {
                super.containerType(3);
            }
            super.itemUrl(this.sourceItem.getUrl());
            super.imageUrl(this.sourceItem.getImageUrl());
            super.stationProviderName(this.sourceItem.getStationProviderName());
            super.recommendationId(this.sourceItem.getRecommendationId());
            super.isMediaKindVideo(this.sourceItem.getIsMediaKindVideo());
            CollectionItemView collectionItemView2 = this.sourceItem;
            if (collectionItemView2 instanceof RadioStation) {
                super.isLiveRadio(((RadioStation) collectionItemView2).isLiveRadio());
            }
            if (this.containerType != 3 && this.continuePlayback && this.isPlaybackItem) {
                this.sourceMediaItem = StoreMediaItemConverter.fromPlaybackItem((PlaybackItem) this.sourceItem);
            }
            return new RadioPlaybackQueueItemProvider(this, i10);
        }

        public Builder sourceItem(CollectionItemView collectionItemView) {
            this.sourceItem = collectionItemView;
            return this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public final class FetchMetaDataTask implements Runnable {
        final byte[] adamIdBlob;

        public FetchMetaDataTask(byte[] bArr) {
            this.adamIdBlob = bArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            RadioPlaybackQueueItemProvider.this.fetchStoreMetadata(this.adamIdBlob);
        }
    }

    public /* synthetic */ RadioPlaybackQueueItemProvider(Parcel parcel, int i10) {
        this(parcel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchStoreMetadata(byte[] bArr) {
        RadioMediaItem radioMediaItem;
        if (this.playerContext.canMakeNetworkRequestWithCurrentConditions()) {
            synchronized (this) {
                radioMediaItem = this.streamItem;
            }
            try {
                C0767v.m1394e();
                C2352b.m3727a(bArr, new C4600b(new C7957h(this, 2, radioMediaItem), new C5925O4(3)));
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$fetchStoreMetadata$1(RadioMediaItem radioMediaItem, StoreMediaItem storeMediaItem, Unit unit) {
        synchronized (this) {
            try {
                if (this.streamItem != null && this.streamItem == radioMediaItem) {
                    this.streamItem.updateStoreMetadata(storeMediaItem);
                    this.eventHandler.obtainMessage(4, 0, 0).sendToTarget();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$fetchStoreMetadata$2(Throwable th2) {
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Unit lambda$fetchStoreMetadata$3(final RadioMediaItem radioMediaItem, RadioFetchMetadataResponse radioFetchMetadataResponse) {
        Map<String, ? extends Object> firstTrackMetadata = RadioFetchMetadataResponse.INSTANCE.getFirstTrackMetadata(radioFetchMetadataResponse);
        if (firstTrackMetadata == null) {
            return Unit.f64582a;
        }
        final StoreMediaItem storeMediaItemDeserializeFromMap = StoreMediaItemRadioMapParser.INSTANCE.deserializeFromMap(firstTrackMetadata);
        ArrayList arrayList = new ArrayList();
        arrayList.add(storeMediaItemDeserializeFromMap);
        UtilsKt.enrichMediaItems("songs", arrayList, new C4600b(new InterfaceC21233l() { // from class: com.apple.android.music.playback.queue.h
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                return this.f47063a.lambda$fetchStoreMetadata$1(radioMediaItem, storeMediaItemDeserializeFromMap, (Unit) obj);
            }
        }, new C2947D(4)));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$fetchStoreMetadata$4(Throwable th2) {
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Unit lambda$listenForEntityChangeNotifications$0(C11954v0 c11954v0) {
        if (this.streamItem != null) {
            this.eventHandler.obtainMessage(4, 0, 0).sendToTarget();
            return null;
        }
        int i10 = c11954v0.f42985b;
        String str = c11954v0.f42984a;
        PlaybackQueueManager playbackQueueManager = this.playbackQueueManager;
        PlayerQueueItem itemAtIndex = playbackQueueManager.getItemAtIndex(playbackQueueManager.getCurrentIndex());
        if (itemAtIndex != null && itemAtIndex.getItem() != null) {
            if (itemAtIndex.getItem().getPlaybackStoreId() != null && itemAtIndex.getItem().getPlaybackStoreId().equals(str)) {
                this.eventHandler.obtainMessage(4, LocalPlaybackQueueManager.providerIndex(itemAtIndex.getPlaybackQueueId()), 0).sendToTarget();
                return null;
            }
            if (itemAtIndex.getItem().getPlaybackStoreId() == null) {
                Exception exc = new Exception("RadioPlaybackQueue listenForEntityChangeNotifications(): no ID for currentItem during favorite event of " + itemAtIndex.getItem().getClass() + " item " + str);
                exc.toString();
                if (FirebaseCrashlytics.getInstance() != null) {
                    FirebaseCrashlytics.getInstance().recordException(exc);
                }
            }
        }
        return null;
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean canAddToPlaybackQueue(int i10) {
        return super.canAddToPlaybackQueue(i10) && this.streamItem == null;
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public PlayerMediaItem getItemAtIndex(int i10) {
        synchronized (this) {
            try {
                if (this.streamItem != null) {
                    this.streamItem.getTitle();
                    return this.streamItem;
                }
                PlayerMediaItem itemAtIndex = super.getItemAtIndex(i10);
                if (itemAtIndex instanceof StoreMediaItem) {
                    ((StoreMediaItem) itemAtIndex).setStationProviderName(this.station.getStationProviderName());
                }
                return itemAtIndex;
            } catch (Exception e10) {
                e10.getMessage();
                return null;
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getItemCount() {
        synchronized (this) {
            try {
                if (this.streamItem != null) {
                    return 1;
                }
                return super.getItemCount();
            } catch (Exception e10) {
                e10.getMessage();
                return 0;
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isEditable() {
        return this.streamItem == null;
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void listenForEntityChangeNotifications() {
        if (this.coroutineScopeHolder == null) {
            return;
        }
        InterfaceC4124r0 interfaceC4124r0 = this.favoriteListenerJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.favoriteListenerJob = C11762H.a.m15985a(this.coroutineScopeHolder.f58234a, new C0314f0(this, 5));
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void populatePlayActivityEventForIndex(PlayActivityEventBuilder playActivityEventBuilder, int i10) {
        long j10;
        super.populatePlayActivityEventForIndex(playActivityEventBuilder, i10);
        synchronized (this) {
            try {
                if (this.streamItem != null) {
                    playActivityEventBuilder.itemType(4);
                    String containerStoreId = getContainerStoreId();
                    if (containerStoreId != null) {
                        containerStoreId = containerStoreId.replaceAll("\\D+", "");
                        j10 = this.streamItem.getSubscriptionStoreId() != null ? Long.parseLong(this.streamItem.getSubscriptionStoreId()) : Long.parseLong(containerStoreId);
                    } else {
                        j10 = 0;
                    }
                    if (this.trackInfoById.containsKey(containerStoreId)) {
                        playActivityEventBuilder.trackInfo(this.trackInfoById.get(containerStoreId));
                    }
                    playActivityEventBuilder.itemSubscriptionId(j10);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void prepareInternal() throws Exception {
        Objects.toString(this.station);
        getContainerStoreId();
        this.station.getTitle();
        this.responseParser = new RadioPlaybackResponseParser(this.station, getContainerStoreId());
        super.prepareInternal();
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        super.readExternal(objectInput);
        synchronized (this) {
            this.station = (RadioStation) objectInput.readObject();
        }
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void release(boolean z10) {
        synchronized (this) {
            super.release(z10);
        }
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public boolean shouldFetchMoreTracks() {
        Objects.toString(this.streamItem);
        PlaybackQueueManager playbackQueueManager = this.playbackQueueManager;
        PlayerQueueItem itemAtIndex = playbackQueueManager.getItemAtIndex(playbackQueueManager.getCurrentIndex());
        synchronized (this) {
            try {
                if (this.streamItem != null) {
                    return false;
                }
                return super.shouldFetchMoreTracks(itemAtIndex);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider
    public String toString() {
        String str;
        synchronized (this) {
            str = "RadioPlaybackQueueItemProvider {id = " + getContainerStoreId() + "}";
        }
        return str;
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void updatePlaybackMetadataForIndex(int i10, List<MetadataItem> list) {
        synchronized (this) {
            try {
                if (this.streamItem != null && i10 == 0) {
                    boolean zUpdatePlaybackMetadata = this.streamItem.updatePlaybackMetadata(list);
                    for (MetadataItem metadataItem : list) {
                        if ("PRIV".equals(metadataItem.getId())) {
                            if ("com.apple.radio.adamid".equals(metadataItem.getInfo())) {
                                byte[] bArrRawValue = metadataItem.rawValue();
                                if (!Arrays.equals(this.adamIdBlob, bArrRawValue)) {
                                    this.streamItem.updateStoreMetadata(null);
                                    this.adamIdBlob = bArrRawValue;
                                    if (bArrRawValue != null && bArrRawValue.length > 0) {
                                        this.backgroundExecutorService.submit(new FetchMetaDataTask(bArrRawValue));
                                    }
                                    zUpdatePlaybackMetadata = true;
                                    break;
                                }
                            } else if ("com.apple.radio.ping.jingle".equals(metadataItem.getInfo())) {
                                byte[] bArrRawValue2 = metadataItem.rawValue();
                                if (!Arrays.equals(this.jingleBlob, bArrRawValue2)) {
                                    this.streamItem.updateStoreMetadata(null);
                                    this.jingleBlob = bArrRawValue2;
                                }
                            }
                        }
                    }
                    if (zUpdatePlaybackMetadata) {
                        this.eventHandler.obtainMessage(4, 0, 0).sendToTarget();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        super.writeExternal(objectOutput);
        synchronized (this) {
            objectOutput.writeObject(this.station);
        }
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        synchronized (this) {
            parcel.writeSerializable(this.station);
        }
    }

    public /* synthetic */ RadioPlaybackQueueItemProvider(Builder builder, int i10) {
        this(builder);
    }

    public RadioPlaybackQueueItemProvider() {
    }

    private RadioPlaybackQueueItemProvider(Builder builder) {
        super(builder);
        RadioStation radioStation = new RadioStation();
        this.station = radioStation;
        if (builder.containerType == 3) {
            radioStation.setId(builder.stationId);
            this.station.setTitle(builder.title);
            this.station.setUrl(builder.url);
            this.station.setImageUrl(builder.imageUrl);
            this.station.setStationProviderName(builder.stationProviderName);
            this.station.setRecommendationId(builder.recommendationId);
            this.station.setIsMediaKindVideo(builder.isMediaKindVideo);
            this.station.setIsLiveRadio(builder.isLiveRadio);
        }
    }

    private RadioPlaybackQueueItemProvider(Parcel parcel) {
        super(parcel);
        this.station = (RadioStation) parcel.readSerializable();
    }
}
