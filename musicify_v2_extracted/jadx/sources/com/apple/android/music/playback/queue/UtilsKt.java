package com.apple.android.music.playback.queue;

import Gj.w;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.playback.model.LibraryMediaItem;
import com.apple.android.music.playback.model.PlayerRadioStation;
import com.apple.android.music.playback.model.StoreMediaItem;
import com.apple.android.music.playback.model.StoreMediaItemConverter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.H;
import p042bi.p;
import p455w9.InterfaceC6589a;
import p455w9.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\t\u001a\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\u000b\u001a&\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001d\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/apple/android/medialibrary/results/l;", "queryResults", "", "index", "", "collectDebugInformation", "(Lcom/apple/android/medialibrary/results/l;I)Ljava/lang/String;", "Lcom/apple/android/music/model/PlaybackItem;", LookupType.ITEM, "(Lcom/apple/android/music/model/PlaybackItem;)Ljava/lang/String;", "Lcom/apple/android/music/playback/model/LibraryMediaItem;", "(Lcom/apple/android/music/playback/model/LibraryMediaItem;)Ljava/lang/String;", "type", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "items", "", "enrichMediaItems", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/model/RadioStation;", "radioStation", "Lcom/apple/android/music/playback/model/PlayerRadioStation;", "convertToPlaybackRadioStation", "(Lcom/apple/android/music/model/RadioStation;)Lcom/apple/android/music/playback/model/PlayerRadioStation;", "containerType", "itemType", "convertTypesForQueueItemsAdded", "(II)I", "app_fuseRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UtilsKt {

    /* JADX INFO: renamed from: com.apple.android.music.playback.queue.UtilsKt$enrichMediaItems$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.queue.UtilsKt", f = "Utils.kt", l = {88}, m = "enrichMediaItems")
    public static final class AnonymousClass1 extends p150gi.c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UtilsKt.enrichMediaItems(null, null, this);
        }
    }

    public static final String collectDebugInformation(l queryResults, int i10) {
        kotlin.jvm.internal.l.g(queryResults, "queryResults");
        CollectionItemView itemAtIndex = queryResults.getItemAtIndex(i10);
        kotlin.jvm.internal.l.f(itemAtIndex, "getItemAtIndex(...)");
        if (itemAtIndex instanceof PlaybackItem) {
            return collectDebugInformation((PlaybackItem) itemAtIndex);
        }
        return null;
    }

    public static final PlayerRadioStation convertToPlaybackRadioStation(RadioStation radioStation) {
        kotlin.jvm.internal.l.g(radioStation, "radioStation");
        return new PlayerRadioStation(radioStation.getId(), radioStation.getTitle(), radioStation.getUrl(), radioStation.getImageUrl(), radioStation.getStationProviderName(), radioStation.isExplicit(), radioStation.getIsMediaKindVideo(), radioStation.hasWidevineEncryption(), radioStation.isLiveRadio(), radioStation.getStreamingRadioSubType());
    }

    public static final int convertTypesForQueueItemsAdded(int i10, int i11) {
        if (i10 == 1) {
            return 3;
        }
        if (i10 == 2) {
            return 4;
        }
        switch (i11) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 30;
            case 4:
                return 27;
            case 5:
                return 42;
            case 6:
                return 14;
            case 7:
                return 31;
            default:
                return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object enrichMediaItems(String str, List<StoreMediaItem> list, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        String[] artworkJoeColors;
        Map<String, Object> editorialVideos;
        MediaEntity[] data;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objH = anonymousClass1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(objH);
            if (list.isEmpty()) {
                return Unit.f62964a;
            }
            List<StoreMediaItem> list2 = list;
            ArrayList arrayList = new ArrayList(p.A(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((StoreMediaItem) it.next()).getPlaybackStoreId());
            }
            Map mapS = H.s(new Pair("fields[albums]", "editorialVideo"), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY));
            InterfaceC6589a interfaceC6589aH = E.a.h();
            anonymousClass1.L$0 = list;
            anonymousClass1.label = 1;
            objH = ((Q) interfaceC6589aH).H(str, arrayList, mapS, anonymousClass1);
            if (objH == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) anonymousClass1.L$0;
            r.b(objH);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objH;
        for (StoreMediaItem storeMediaItem : list) {
            MediaEntity mediaEntity = null;
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                for (MediaEntity mediaEntity2 : data) {
                    if (w.y(mediaEntity2.getId(), storeMediaItem.getPlaybackStoreId(), false)) {
                        mediaEntity = mediaEntity2;
                        break;
                    }
                }
            }
            if (mediaEntity != null && (editorialVideos = mediaEntity.getEditorialVideos()) != null) {
                StoreMediaItemConverter.applyEditorialVideo(storeMediaItem, editorialVideos);
            }
            if (mediaEntity != null && (artworkJoeColors = mediaEntity.getArtworkJoeColors()) != null) {
                StoreMediaItemConverter.applyArtworkJoeColors(storeMediaItem, artworkJoeColors);
            }
        }
        return Unit.f62964a;
    }

    public static final String collectDebugInformation(PlaybackItem item) {
        kotlin.jvm.internal.l.g(item, "item");
        boolean zIsAvailable = item.isAvailable();
        boolean zIsInLibrary = item.isInLibrary();
        boolean zIsDownloaded = item.isDownloaded();
        long cloudId = item.getCloudId();
        String cloudLibraryUniversalId = item.getCloudLibraryUniversalId();
        String subscriptionStoreId = item.getSubscriptionStoreId();
        long reportingAdamId = item.getReportingAdamId();
        if (!zIsInLibrary) {
            kotlin.jvm.internal.l.d(subscriptionStoreId);
            if (subscriptionStoreId.length() > 0 && reportingAdamId == 0) {
                reportingAdamId = Long.parseLong(subscriptionStoreId);
            }
        }
        boolean zShouldReportPlayActivity = item.shouldReportPlayActivity();
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        return String.format(Locale.getDefault(), "cloud-asset-available:%b,in-library:%b,is-downloaded:%b,cloud-id:%d,universal-cloud-id:%s,cloud-revision:%d,last-cloud-sync-date:%d,reporting-adam-id:%d,adam-id:%s,needs-reporting:%b", Arrays.copyOf(new Object[]{Boolean.valueOf(zIsAvailable), Boolean.valueOf(zIsInLibrary), Boolean.valueOf(zIsDownloaded), Long.valueOf(cloudId), cloudLibraryUniversalId, mediaLibraryD0 != null ? Long.valueOf(((com.apple.android.medialibrary.library.a) mediaLibraryD0).q0()) : null, mediaLibraryD0 != null ? Long.valueOf(((com.apple.android.medialibrary.library.a) mediaLibraryD0).h0()) : null, Long.valueOf(reportingAdamId), subscriptionStoreId, Boolean.valueOf(zShouldReportPlayActivity)}, 10));
    }

    public static final String collectDebugInformation(LibraryMediaItem item) {
        kotlin.jvm.internal.l.g(item, "item");
        boolean zIsAvailable = item.isAvailable();
        boolean zInLibrary = item.inLibrary();
        boolean zIsDownloaded = item.isDownloaded();
        long cloudId = item.getCloudId();
        String cloudLibraryUniversalId = item.getCloudLibraryUniversalId();
        long reportingAdamId = item.getReportingAdamId();
        String subscriptionStoreId = item.getSubscriptionStoreId();
        boolean zShouldReportPlayActivity = item.shouldReportPlayActivity();
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        return String.format(Locale.getDefault(), "cloud-asset-available:%b,in-library:%b,is-downloaded:%b,cloud-id:%d,universal-cloud-id:%s,cloud-revision:%d,last-cloud-sync-date:%d,reporting-adam-id:%d,adam-id:%s,needs-reporting:%b", Arrays.copyOf(new Object[]{Boolean.valueOf(zIsAvailable), Boolean.valueOf(zInLibrary), Boolean.valueOf(zIsDownloaded), Long.valueOf(cloudId), cloudLibraryUniversalId, Long.valueOf(mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).q0() : 0L), Long.valueOf(mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).h0() : 0L), Long.valueOf(reportingAdamId), subscriptionStoreId, Boolean.valueOf(zShouldReportPlayActivity)}, 10));
    }
}
