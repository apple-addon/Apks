package com.apple.android.music.playback.queue;

import ai.C8541r;
import bi.C10056H;
import bi.C10077p;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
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
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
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
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p149Gj.C1732w;
import p929w9.C24445Q;
import p929w9.InterfaceC24474a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\t\u001a\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\n¢\u0006\u0004\b\u0005\u0010\u000b\u001a&\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001d\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/android/medialibrary/results/l;", "queryResults", "", "index", "", "collectDebugInformation", "(Lcom/apple/android/medialibrary/results/l;I)Ljava/lang/String;", "Lcom/apple/android/music/model/PlaybackItem;", LookupType.ITEM, "(Lcom/apple/android/music/model/PlaybackItem;)Ljava/lang/String;", "Lcom/apple/android/music/playback/model/LibraryMediaItem;", "(Lcom/apple/android/music/playback/model/LibraryMediaItem;)Ljava/lang/String;", "type", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "items", "", "enrichMediaItems", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/android/music/model/RadioStation;", "radioStation", "Lcom/apple/android/music/playback/model/PlayerRadioStation;", "convertToPlaybackRadioStation", "(Lcom/apple/android/music/model/RadioStation;)Lcom/apple/android/music/playback/model/PlayerRadioStation;", "containerType", "itemType", "convertTypesForQueueItemsAdded", "(II)I", "app_fuseRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UtilsKt {

    /* JADX INFO: renamed from: com.apple.android.music.playback.queue.UtilsKt$enrichMediaItems$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.playback.queue.UtilsKt", m24904f = "Utils.kt", m24905l = {88}, m24906m = "enrichMediaItems")
    public static final class C135671 extends AbstractC18775c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C135671(Continuation<? super C135671> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UtilsKt.enrichMediaItems(null, null, this);
        }
    }

    public static final String collectDebugInformation(AbstractC10525l queryResults, int i10) {
        C19981l.m26525g(queryResults, "queryResults");
        CollectionItemView itemAtIndex = queryResults.getItemAtIndex(i10);
        C19981l.m26524f(itemAtIndex, "getItemAtIndex(...)");
        if (itemAtIndex instanceof PlaybackItem) {
            return collectDebugInformation((PlaybackItem) itemAtIndex);
        }
        return null;
    }

    public static final PlayerRadioStation convertToPlaybackRadioStation(RadioStation radioStation) {
        C19981l.m26525g(radioStation, "radioStation");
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
        C135671 c135671;
        String[] artworkJoeColors;
        Map<String, Object> editorialVideos;
        MediaEntity[] data;
        if (continuation instanceof C135671) {
            c135671 = (C135671) continuation;
            int i10 = c135671.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c135671.label = i10 - Integer.MIN_VALUE;
            } else {
                c135671 = new C135671(continuation);
            }
        } else {
            c135671 = new C135671(continuation);
        }
        Object objMo30573H = c135671.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c135671.label;
        if (i11 == 0) {
            C8541r.m11034b(objMo30573H);
            if (list.isEmpty()) {
                return Unit.f64582a;
            }
            List<StoreMediaItem> list2 = list;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((StoreMediaItem) it.next()).getPlaybackStoreId());
            }
            Map mapM14324s = C10056H.m14324s(new Pair("fields[albums]", "editorialVideo"), new Pair("include[songs]", Relationship.ALBUMS_RELATIONSHIP_KEY));
            InterfaceC24474a interfaceC24474aM1576h = C0911a.m1576h();
            c135671.L$0 = list;
            c135671.label = 1;
            objMo30573H = ((C24445Q) interfaceC24474aM1576h).mo30573H(str, arrayList, mapM14324s, c135671);
            if (objMo30573H == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) c135671.L$0;
            C8541r.m11034b(objMo30573H);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objMo30573H;
        for (StoreMediaItem storeMediaItem : list) {
            MediaEntity mediaEntity = null;
            if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null) {
                for (MediaEntity mediaEntity2 : data) {
                    if (C1732w.m2980y(mediaEntity2.getId(), storeMediaItem.getPlaybackStoreId(), false)) {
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
        return Unit.f64582a;
    }

    public static final String collectDebugInformation(PlaybackItem item) {
        C19981l.m26525g(item, "item");
        boolean zIsAvailable = item.isAvailable();
        boolean zIsInLibrary = item.isInLibrary();
        boolean zIsDownloaded = item.isDownloaded();
        long cloudId = item.getCloudId();
        String cloudLibraryUniversalId = item.getCloudLibraryUniversalId();
        String subscriptionStoreId = item.getSubscriptionStoreId();
        long reportingAdamId = item.getReportingAdamId();
        if (!zIsInLibrary) {
            C19981l.m26522d(subscriptionStoreId);
            if (subscriptionStoreId.length() > 0 && reportingAdamId == 0) {
                reportingAdamId = Long.parseLong(subscriptionStoreId);
            }
        }
        boolean zShouldReportPlayActivity = item.shouldReportPlayActivity();
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        return String.format(Locale.getDefault(), "cloud-asset-available:%b,in-library:%b,is-downloaded:%b,cloud-id:%d,universal-cloud-id:%s,cloud-revision:%d,last-cloud-sync-date:%d,reporting-adam-id:%d,adam-id:%s,needs-reporting:%b", Arrays.copyOf(new Object[]{Boolean.valueOf(zIsAvailable), Boolean.valueOf(zIsInLibrary), Boolean.valueOf(zIsDownloaded), Long.valueOf(cloudId), cloudLibraryUniversalId, mediaLibraryM15114d0 != null ? Long.valueOf(((C10503a) mediaLibraryM15114d0).m15135q0()) : null, mediaLibraryM15114d0 != null ? Long.valueOf(((C10503a) mediaLibraryM15114d0).m15126h0()) : null, Long.valueOf(reportingAdamId), subscriptionStoreId, Boolean.valueOf(zShouldReportPlayActivity)}, 10));
    }

    public static final String collectDebugInformation(LibraryMediaItem item) {
        C19981l.m26525g(item, "item");
        boolean zIsAvailable = item.isAvailable();
        boolean zInLibrary = item.inLibrary();
        boolean zIsDownloaded = item.isDownloaded();
        long cloudId = item.getCloudId();
        String cloudLibraryUniversalId = item.getCloudLibraryUniversalId();
        long reportingAdamId = item.getReportingAdamId();
        String subscriptionStoreId = item.getSubscriptionStoreId();
        boolean zShouldReportPlayActivity = item.shouldReportPlayActivity();
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        return String.format(Locale.getDefault(), "cloud-asset-available:%b,in-library:%b,is-downloaded:%b,cloud-id:%d,universal-cloud-id:%s,cloud-revision:%d,last-cloud-sync-date:%d,reporting-adam-id:%d,adam-id:%s,needs-reporting:%b", Arrays.copyOf(new Object[]{Boolean.valueOf(zIsAvailable), Boolean.valueOf(zInLibrary), Boolean.valueOf(zIsDownloaded), Long.valueOf(cloudId), cloudLibraryUniversalId, Long.valueOf(mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).m15135q0() : 0L), Long.valueOf(mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).m15126h0() : 0L), Long.valueOf(reportingAdamId), subscriptionStoreId, Boolean.valueOf(zShouldReportPlayActivity)}, 10));
    }
}
