package com.apple.android.music.playback.queue.radio.source;

import Nj.C1699g;
import Nj.G;
import Nj.Y;
import Uj.q;
import Xj.c;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.playback.model.PlayerRadioMediaItem;
import com.apple.android.music.playback.model.RadioMediaItem;
import com.apple.android.music.playback.model.StoreMediaItem;
import com.apple.android.music.playback.model.StoreMediaItemConverter;
import com.apple.android.music.playback.queue.UtilsKt;
import com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.v;
import p042bi.x;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001+B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u000bH\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u000fH\u0016J)\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u001bH\u0016¢\u0006\u0002\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u000f2\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u001bH\u0016¢\u0006\u0002\u0010\u001eJ\b\u0010\u001f\u001a\u00020\u000fH\u0016J\b\u0010 \u001a\u00020\u000fH\u0016J\u0010\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u000fH\u0016J\u0010\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u000bH\u0016J\u0010\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020)H\u0002J\u001f\u0010*\u001a\u00020\u000f2\u0010\u0010\u001a\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u001bH\u0002¢\u0006\u0002\u0010\u001eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/apple/android/music/playback/queue/radio/source/CastRadioQueueSource;", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource;", "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$Listener;", "remoteQueueLoader", "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;", "<init>", "(Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;)V", "listeners", "", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$Listener;", "isInitialLoad", "", "filterAutoplay", "allowDuplicateItems", "addListener", "", "listener", "removeListener", "fetchItemsIfNeeded", "getDuplicatesAllowed", "getSourceType", "Lcom/apple/android/music/playback/queue/radio/source/RadioQueueSource$SourceType;", "release", "onRemoteQueueLoadComplete", "container", "Lcom/apple/android/music/model/CollectionItemView;", "queueItems", "", "(Lcom/apple/android/music/model/CollectionItemView;[Lcom/apple/android/music/model/CollectionItemView;)V", "onRemoteQueueItemsInserted", "([Lcom/apple/android/music/model/CollectionItemView;)V", "onRemoteQueueLoadFailed", "onRemoteQueueWasCleared", "onRemoteQueueDeviceSessionId", "deviceSessionId", "", "onAutoplayItemsInserted", "onContinuousPlaybackChanged", "enabled", "handleRadioStreamChanged", "radioStation", "Lcom/apple/android/music/model/RadioStation;", "handleRemoteQueueItems", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CastRadioQueueSource implements RadioQueueSource, CastRemoteQueueLoader.Listener {
    private boolean allowDuplicateItems;
    private boolean filterAutoplay;
    private boolean isInitialLoad;
    private final Set<RadioQueueSource.Listener> listeners;
    private final CastRemoteQueueLoader remoteQueueLoader;
    public static final int $stable = 8;
    private static final String TAG = "CastRadioQueueSource";

    /* JADX INFO: renamed from: com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource$fetchItemsIfNeeded$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.android.music.playback.queue.radio.source.CastRadioQueueSource$fetchItemsIfNeeded$1", f = "CastRadioQueueSource.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CastRadioQueueSource.this.new AnonymousClass1(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            CastRadioQueueSource.this.remoteQueueLoader.startLoading();
            return Unit.f62964a;
        }
    }

    public CastRadioQueueSource(CastRemoteQueueLoader remoteQueueLoader) {
        l.g(remoteQueueLoader, "remoteQueueLoader");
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
        List<StoreMediaItem> listM0;
        if (queueItems != null) {
            ArrayList arrayList = new ArrayList();
            for (CollectionItemView collectionItemView : queueItems) {
                if (collectionItemView instanceof PlaybackItem) {
                    arrayList.add(collectionItemView);
                }
            }
            ArrayList arrayList2 = new ArrayList(p042bi.p.A(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(StoreMediaItemConverter.fromPlaybackItem((PlaybackItem) it.next()));
            }
            listM0 = v.M0(arrayList2);
        } else {
            listM0 = x.f36258a;
        }
        if (this.filterAutoplay) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : listM0) {
                if (((StoreMediaItem) obj).isFromContinuousPlayback()) {
                    arrayList3.add(obj);
                }
            }
            listM0 = arrayList3;
        }
        Iterator<T> it2 = this.listeners.iterator();
        while (it2.hasNext()) {
            ((RadioQueueSource.Listener) it2.next()).onItemsFetched(listM0);
        }
        if (this.allowDuplicateItems) {
            return;
        }
        this.allowDuplicateItems = true;
    }

    @Override // com.apple.android.music.playback.queue.radio.source.RadioQueueSource
    public void addListener(RadioQueueSource.Listener listener) {
        l.g(listener, "listener");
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
            this.filterAutoplay = l.c(boolValueOf, bool);
            if (!z11 || (!z12 && !l.c(boolValueOf, bool))) {
                c cVar = Y.f13596a;
                C1699g.d(q.f22955a, new AnonymousClass1(null));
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
        l.g(deviceSessionId, "deviceSessionId");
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
        l.g(listener, "listener");
        this.listeners.remove(listener);
    }

    @Override // com.apple.android.music.player.mediarouter.cast.CastRemoteQueueLoader.Listener
    public void onAutoplayItemsInserted() {
    }
}
