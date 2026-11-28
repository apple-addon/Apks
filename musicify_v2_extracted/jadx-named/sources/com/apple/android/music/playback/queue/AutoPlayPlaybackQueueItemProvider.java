package com.apple.android.music.playback.queue;

import ai.C8538o;
import android.database.Cursor;
import android.os.Parcel;
import android.os.Parcelable;
import bi.AbstractC10052D;
import bi.C10077p;
import com.apple.android.music.playback.model.StoreMediaItem;
import com.apple.android.music.playback.model.StoreMediaItemMapper;
import com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao;
import com.apple.android.music.playback.queue.radio.parser.AutoPlayPlaybackResponseParser;
import com.apple.android.music.playback.util.PlayerConstants;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p902ui.C23535f;
import p902ui.C23539j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 &2\u00020\u0001:\u0002%&B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0002\u0010\tJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0013H\u0014J\b\u0010\u0017\u001a\u00020\u0013H\u0014J\b\u0010\u0018\u001a\u00020\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0015H\u0016J\b\u0010\u001b\u001a\u00020\u000bH\u0016J\b\u0010\u001c\u001a\u00020\u0015H\u0016J\b\u0010\u001d\u001a\u00020\u0019H\u0016J\u0010\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\u0018\u0010 \u001a\u00020\u00132\u000e\b\u0001\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0016J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\"H\u0002R$\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006'"}, m26487d2 = {"Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider;", "Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;", "<init>", "()V", "builder", "Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$Builder;", "(Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$Builder;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "setTAG", "(Ljava/lang/String;)V", "Ljava/lang/String;", "setId", "", "id", "", "prepareInternal", "listenForEntityChangeNotifications", "isFromContinuousPlayback", "", "getInitialReasonType", "toString", "getContainerType", "isEditable", "canAddToPlaybackQueue", "insertionType", "onItemsFetched", "items", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "getAllItemIds", "Builder", "CREATOR", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AutoPlayPlaybackQueueItemProvider extends BaseRadioPlaybackQueueItemProvider {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String TAG;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$Builder;", "Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;", "<init>", "()V", "build", "Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Builder extends BaseRadioPlaybackQueueItemProvider.Builder {
        @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder
        public BaseRadioPlaybackQueueItemProvider build() {
            return new AutoPlayPlaybackQueueItemProvider(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, m26487d2 = {"Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "", "(I)[Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider;", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion implements Parcelable.Creator<AutoPlayPlaybackQueueItemProvider> {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoPlayPlaybackQueueItemProvider createFromParcel(Parcel parcel) {
            C19981l.m26525g(parcel, "parcel");
            return new AutoPlayPlaybackQueueItemProvider(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AutoPlayPlaybackQueueItemProvider[] newArray(int size) {
            return new AutoPlayPlaybackQueueItemProvider[size];
        }
    }

    public AutoPlayPlaybackQueueItemProvider() {
        this.TAG = "AutoPlayPlaybackQueueItemProvider";
    }

    private final List<String> getAllItemIds() {
        ArrayList arrayList;
        synchronized (this) {
            try {
                Cursor cursorQueryItems = new StorePlaybackQueueItemProviderDao(this.playbackQueueManager).queryItems(this);
                C23535f c23535fM29866n = C23539j.m29866n(0, cursorQueryItems.getCount());
                arrayList = new ArrayList(C10077p.m14397A(c23535fM29866n, 10));
                Iterator<Integer> it = c23535fM29866n.iterator();
                while (it.hasNext()) {
                    cursorQueryItems.moveToPosition(((AbstractC10052D) it).mo2110a());
                    StoreMediaItem storeMediaItemFromCursor = StoreMediaItemMapper.fromCursor(cursorQueryItems);
                    storeMediaItemFromCursor.setIsFromContinuousPlayback(true);
                    arrayList.add(storeMediaItemFromCursor.getPlaybackStoreId());
                }
                cursorQueryItems.close();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return arrayList;
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean canAddToPlaybackQueue(int insertionType) {
        if (insertionType == 2 || insertionType == 3 || insertionType == 4) {
            return true;
        }
        return super.canAddToPlaybackQueue(insertionType);
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getContainerType() {
        return 6;
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public int getInitialReasonType() {
        return 6;
    }

    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isEditable() {
        return true;
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider
    public boolean isFromContinuousPlayback() {
        return true;
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void listenForEntityChangeNotifications() {
        throw new C8538o("An operation is not implemented: Not yet implemented");
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener
    public void onItemsFetched(List<StoreMediaItem> items) {
        C19981l.m26525g(items, "items");
        if (this.radioQueueSource.getDuplicatesAllowed()) {
            super.onItemsFetched(items);
            return;
        }
        List<String> allItemIds = getAllItemIds();
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            if (!allItemIds.contains(((StoreMediaItem) obj).getPlaybackStoreId())) {
                arrayList.add(obj);
            }
        }
        this.removedTracksCount -= items.size() - arrayList.size();
        if (arrayList.isEmpty()) {
            this.eventHandler.sendEmptyMessage(3);
        } else {
            super.onItemsFetched(arrayList);
        }
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void prepareInternal() throws Exception {
        this.responseParser = new AutoPlayPlaybackResponseParser();
        super.prepareInternal();
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void setId(int id2) {
        super.setId(Log.LOG_LEVEL_OFF);
    }

    public final void setTAG(String str) {
        this.TAG = str;
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider
    public String toString() {
        return String.format("AutoPlayPlaybackQueueItemProvider {id = %s %d}", Arrays.copyOf(new Object[]{getContainerStoreId(), Integer.valueOf(this.f47052id)}, 2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoPlayPlaybackQueueItemProvider(Builder builder) {
        super(builder);
        C19981l.m26525g(builder, "builder");
        this.TAG = "AutoPlayPlaybackQueueItemProvider";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoPlayPlaybackQueueItemProvider(Parcel parcel) {
        super(parcel);
        C19981l.m26525g(parcel, "parcel");
        this.TAG = "AutoPlayPlaybackQueueItemProvider";
    }
}
