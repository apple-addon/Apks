package com.apple.android.music.playback.queue.radio.source;

import ai.C8541r;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.playback.model.PlayerRadioMediaItem;
import com.apple.android.music.playback.model.RadioMediaItem;
import com.apple.android.music.playback.model.StoreMediaItem;
import com.apple.android.music.playback.model.StoreMediaItemConverter;
import com.apple.android.music.playback.queue.UtilsKt;
import com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001+B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u000bH\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u000fH\u0016J)\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u001bH\u0016¢\u0006\u0002\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u000f2\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u001bH\u0016¢\u0006\u0002\u0010\u001eJ\b\u0010\u001f\u001a\u00020\u000fH\u0016J\b\u0010 \u001a\u00020\u000fH\u0016J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u000fH\u0016J\u0010\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u000bH\u0016J\u0010\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020)H\u0002J\u001f\u0010*\u001a\u00020\u000f2\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u001bH\u0002¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, m26487d2 = {"Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;", "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;", "remoteQueueLoader", "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;", "<init>", "(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;)V", "listeners", "", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;", "isInitialLoad", "", "filterAutoplay", "allowDuplicateItems", "addListener", "", "listener", "removeListener", "fetchItemsIfNeeded", "getDuplicatesAllowed", "getSourceType", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;", "release", "onRemoteQueueLoadComplete", "container", "Lcom/apple/android/music/model/CollectionItemView;", "queueItems", "", "(Lcom/apple/android/music/model/CollectionItemView;[Lcom/apple/android/music/model/CollectionItemView;)V", "onRemoteQueueItemsInserted", "([Lcom/apple/android/music/model/CollectionItemView;)V", "onRemoteQueueLoadFailed", "onRemoteQueueWasCleared", "onRemoteQueueDeviceSessionId", "deviceSessionId", "", "onAutoplayItemsInserted", "onContinuousPlaybackChanged", "enabled", "handleRadioStreamChanged", "radioStation", "Lcom/apple/android/music/model/RadioStation;", "handleRemoteQueueItems", "Companion", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CastRadioQueueSource implements RadioQueueSource, CastRemoteQueueLoader.Listener {
    private boolean allowDuplicateItems;
    private boolean filterAutoplay;
    private boolean isInitialLoad;
    private final Set<RadioQueueSource.Listener> listeners;
    private final CastRemoteQueueLoader remoteQueueLoader;
    public static final int $stable = 8;
    private static final String TAG = "CastRadioQueueSource";

    /* JADX INFO: renamed from: com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource$fetchItemsIfNeeded$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource$fetchItemsIfNeeded$1", m24904f = "CastRadioQueueSource.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C135761 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        int label;

        public C135761(Continuation<? super C135761> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CastRadioQueueSource.this.new C135761(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C135761) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            CastRadioQueueSource.this.remoteQueueLoader.startLoading();
            return Unit.f64582a;
        }
    }

    public CastRadioQueueSource(CastRemoteQueueLoader remoteQueueLoader) {
        C19981l.m26525g(remoteQueueLoader, "remoteQueueLoader");
        this.remoteQueueLoader = remoteQueueLoader;
        this.listeners = new LinkedHashSet();
        this.isInitialLoad = true;
        this.allowDuplicateItems = true;
        remoteQueueLoader.addListener(this);
    }

    private final void handleRadioStreamChanged(RadioStation radioStation) {
        RadioMediaItem radioMediaItem = new RadioMediaItem(UtilsKt.convertToPlaybackRadioStation(radioStation));
        radioMediaItem.setStreamType(PlayerRadioMediaItem.StreamType.HLS);
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((RadioQueueSource.Listener) it.next()).onRadioStreamItemChanged(radioMediaItem);
        }
    }

    private final void handleRemoteQueueItems(CollectionItemView[] queueItems) {
        List<StoreMediaItem> listM14426M0;
        if (queueItems != null) {
            ArrayList arrayList = new ArrayList();
            for (CollectionItemView collectionItemView : queueItems) {
                if (collectionItemView instanceof PlaybackItem) {
                    arrayList.add(collectionItemView);
                }
            }
            ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(StoreMediaItemConverter.fromPlaybackItem((PlaybackItem) it.next()));
            }
            listM14426M0 = C10083v.m14426M0(arrayList2);
        } else {
            listM14426M0 = C10085x.f36819a;
        }
        if (this.filterAutoplay) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : listM14426M0) {
                if (((StoreMediaItem) obj).isFromContinuousPlayback()) {
                    arrayList3.add(obj);
                }
            }
            listM14426M0 = arrayList3;
        }
        Iterator<T> it2 = this.listeners.iterator();
        while (it2.hasNext()) {
            ((RadioQueueSource.Listener) it2.next()).onItemsFetched(listM14426M0);
        }
        if (this.allowDuplicateItems) {
            return;
        }
        this.allowDuplicateItems = true;
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public void addListener(RadioQueueSource.Listener listener) {
        C19981l.m26525g(listener, "listener");
        this.listeners.add(listener);
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public void fetchItemsIfNeeded() throws Throwable {
        Boolean boolValueOf;
        boolean z10;
        if (this.isInitialLoad) {
            boolean z11 = this.remoteQueueLoader.getState() == CastRemoteQueueLoader.State.LOAD_COMPLETE;
            CollectionItemView container = this.remoteQueueLoader.getContainer();
            boolean z12 = container != null && container.getContentType() == 9;
            CollectionItemView[] collectionItemViewArrQueueItems = this.remoteQueueLoader.queueItems();
            if (collectionItemViewArrQueueItems != null) {
                int length = collectionItemViewArrQueueItems.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        z10 = false;
                        break;
                    }
                    CollectionItemView collectionItemView = collectionItemViewArrQueueItems[i10];
                    if ((collectionItemView instanceof PlaybackItem) && ((PlaybackItem) collectionItemView).isContinuousPlayback()) {
                        z10 = true;
                        break;
                    }
                    i10++;
                }
                boolValueOf = Boolean.valueOf(z10);
            } else {
                boolValueOf = null;
            }
            Boolean bool = Boolean.TRUE;
            this.filterAutoplay = C19981l.m26521c(boolValueOf, bool);
            if (!z11 || (!z12 && !C19981l.m26521c(boolValueOf, bool))) {
                C7858c c7858c = C4087Y.f13770a;
                C4101g.m6222d(C6890q.f23247a, new C135761(null));
                return;
            }
            CollectionItemView container2 = this.remoteQueueLoader.getContainer();
            RadioStation radioStation = container2 instanceof RadioStation ? (RadioStation) container2 : null;
            if (radioStation == null || !radioStation.isLiveRadio()) {
                handleRemoteQueueItems(this.remoteQueueLoader.queueItems());
            } else {
                handleRadioStreamChanged(radioStation);
            }
            this.isInitialLoad = false;
        }
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    /* JADX INFO: renamed from: getDuplicatesAllowed, reason: from getter */
    public boolean getAllowDuplicateItems() {
        return this.allowDuplicateItems;
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public RadioQueueSource.SourceType getSourceType() {
        return RadioQueueSource.SourceType.CAST;
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onContinuousPlaybackChanged(boolean enabled) {
        if (enabled) {
            this.allowDuplicateItems = false;
        }
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onRemoteQueueDeviceSessionId(String deviceSessionId) {
        C19981l.m26525g(deviceSessionId, "deviceSessionId");
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onRemoteQueueItemsInserted(CollectionItemView[] queueItems) {
        if (this.isInitialLoad) {
            return;
        }
        handleRemoteQueueItems(queueItems);
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onRemoteQueueLoadComplete(CollectionItemView container, CollectionItemView[] queueItems) {
        if (container != null) {
            container.getContentType();
        }
        this.isInitialLoad = false;
        if (container == null || container.getContentType() != 9) {
            if (container != null) {
                container.getContentType();
            }
            this.remoteQueueLoader.removeListener(this);
        } else {
            RadioStation radioStation = container instanceof RadioStation ? (RadioStation) container : null;
            if (radioStation == null || !radioStation.isLiveRadio()) {
                handleRemoteQueueItems(queueItems);
            } else {
                handleRadioStreamChanged(radioStation);
            }
        }
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onRemoteQueueLoadFailed() {
        this.remoteQueueLoader.removeListener(this);
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((RadioQueueSource.Listener) it.next()).onSourceError(new IOException("Remote Queue load failed"));
        }
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onRemoteQueueWasCleared() {
        this.remoteQueueLoader.removeListener(this);
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public void release() {
        this.remoteQueueLoader.removeListener(this);
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public void removeListener(RadioQueueSource.Listener listener) {
        C19981l.m26525g(listener, "listener");
        this.listeners.remove(listener);
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onAutoplayItemsInserted() {
    }
}
