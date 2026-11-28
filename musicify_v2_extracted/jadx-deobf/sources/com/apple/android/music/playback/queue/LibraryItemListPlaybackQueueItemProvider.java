package com.apple.android.music.playback.queue;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.apple.android.music.common.C11952u0;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.common.activity.C11762H;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.model.LibraryMediaItem;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.playback.reporting.PlayActivityEventBuilder;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Vector;
import kotlin.Unit;
import p138G8.C1592m;
import p292Nj.C4054H;
import p292Nj.InterfaceC4124r0;
import p449Vb.C7086A0;
import p524Z6.InterfaceC8239f;
import p603dc.C18086a;
import p814p7.C21528a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class LibraryItemListPlaybackQueueItemProvider extends BasePlaybackQueueItemProvider {
    public static final Parcelable.Creator<LibraryItemListPlaybackQueueItemProvider> CREATOR = new Parcelable.Creator<LibraryItemListPlaybackQueueItemProvider>() { // from class: com.apple.android.music.playback.queue.LibraryItemListPlaybackQueueItemProvider.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LibraryItemListPlaybackQueueItemProvider createFromParcel(Parcel parcel) {
            return new LibraryItemListPlaybackQueueItemProvider(parcel, 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LibraryItemListPlaybackQueueItemProvider[] newArray(int i10) {
            return new LibraryItemListPlaybackQueueItemProvider[i10];
        }
    };
    private static final String TAG = "LibraryItemPlaybackQue";
    private static final long serialVersionUID = 1;
    private String cloudAlbumId;
    private String cloudLibraryUniversalId;
    private String cloudPlaylistId;
    private long containerPersistentId;
    boolean containerPlayCountReported;
    private String containerStoreId;
    private C18086a coroutineScopeHolder;
    private InterfaceC4124r0 favoriteListenerJob;
    private boolean isCollaborative;
    private boolean isSmartPlaylist;
    private volatile Vector<LibraryMediaItem> items;
    private int mediaContainerType;
    private String playlistGlobalId;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder {
        MediaEntity containerItem;
        private long containerPersistentId;
        private String containerStoreId;
        private String containerTitle;
        private int containerType;
        private List<LibraryMediaItem> items;
        String playActivityFeatureName;

        @Deprecated
        String playlistVersionHash;
        String recommendationId;
        int startItemIndex = -1;
        int shuffleMode = 0;
        int globalShuffleMode = -1;

        public PlaybackQueueItemProvider build() {
            return new LibraryItemListPlaybackQueueItemProvider(this, 0);
        }

        public Builder containerItem(MediaEntity mediaEntity) {
            this.containerItem = mediaEntity;
            return this;
        }

        public Builder dataSource(InterfaceC8239f interfaceC8239f, CollectionItemView collectionItemView) {
            String str;
            String str2;
            String str3;
            String str4;
            int i10 = 0;
            this.containerType = 0;
            this.recommendationId = null;
            if (interfaceC8239f instanceof C21528a) {
                C21528a c21528a = (C21528a) interfaceC8239f;
                MediaEntity mediaEntity = c21528a.f69804c;
                if (mediaEntity != null) {
                    this.containerItem = mediaEntity;
                }
                Bundle bundle = c21528a.f69803b;
                if (bundle == null || (str = bundle.getString("titleOfPage", new String())) == null) {
                    str = new String();
                }
                this.containerTitle = str;
                if (bundle == null || (str2 = bundle.getString("intent_key_recommendation_id", new String())) == null) {
                    str2 = new String();
                }
                this.recommendationId = str2;
                this.containerPersistentId = bundle != null ? bundle.getLong("medialibrary_pid", 0L) : 0L;
                if (bundle == null || (str3 = bundle.getString("adamId", new String())) == null) {
                    str3 = new String();
                }
                this.containerStoreId = str3;
                this.containerType = BasePlaybackQueueItemProvider.convertContainerTypeToMediaContainerType(bundle != null ? bundle.getInt("intent_key_content_type") : 0);
                if (bundle == null || (str4 = bundle.getString("cloudVersionHash", new String())) == null) {
                    str4 = new String();
                }
                this.playlistVersionHash = str4;
            }
            int itemCount = interfaceC8239f.getItemCount();
            this.items = new ArrayList();
            if (interfaceC8239f.isGroupedCollectionItemDataSource()) {
                int i11 = 0;
                while (i10 < itemCount) {
                    for (CollectionItemView collectionItemView2 : interfaceC8239f.getGroupedCollectionItemAtIndex(i10)) {
                        if (collectionItemView2 instanceof PlaybackItem) {
                            this.items.add(new LibraryMediaItem((PlaybackItem) collectionItemView2));
                            if (collectionItemView != null && collectionItemView2 == collectionItemView) {
                                this.startItemIndex = i11;
                            }
                            i11++;
                        }
                    }
                    i10++;
                }
            } else {
                int i12 = 0;
                while (i10 < itemCount) {
                    CollectionItemView itemAtIndex = interfaceC8239f.getItemAtIndex(i10);
                    if (itemAtIndex instanceof PlaybackItem) {
                        this.items.add(new LibraryMediaItem((PlaybackItem) itemAtIndex));
                        if (collectionItemView != null && itemAtIndex == collectionItemView) {
                            this.startItemIndex = i12;
                        }
                        i12++;
                    }
                    i10++;
                }
            }
            return this;
        }

        public Builder globalShuffleMode(int i10) {
            this.globalShuffleMode = i10;
            return this;
        }

        public Builder playActivityFeatureName(String str) {
            this.playActivityFeatureName = str;
            return this;
        }

        public Builder recommendationId(String str) {
            this.recommendationId = str;
            return this;
        }

        public Builder shuffleMode(int i10) {
            this.shuffleMode = i10;
            return this;
        }

        public Builder startItemIndex(int i10) {
            this.startItemIndex = i10;
            return this;
        }
    }

    public /* synthetic */ LibraryItemListPlaybackQueueItemProvider(Parcel parcel, int i10) {
        this(parcel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Unit lambda$listenForEntityChangeNotifications$0(C11954v0 c11954v0) {
        int i10 = c11954v0.f42985b;
        PlaybackQueueManager playbackQueueManager = this.playbackQueueManager;
        PlayerQueueItem itemAtIndex = playbackQueueManager.getItemAtIndex(playbackQueueManager.getCurrentIndex());
        if (itemAtIndex == null || !itemAtIndex.getItem().getPlaybackStoreId().equals(c11954v0.f42984a)) {
            return null;
        }
        this.eventHandler.obtainMessage(4, LocalPlaybackQueueManager.providerIndex(itemAtIndex.getPlaybackQueueId()), 0).sendToTarget();
        return null;
    }

    public String getCloudAlbumId() {
        return this.containerStoreId;
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public String getContainerCloudLibraryUniversalId() {
        return this.cloudLibraryUniversalId;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public long getContainerPersistentId() {
        return this.containerPersistentId;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public String getContainerStoreId() {
        return this.containerStoreId;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getContainerType() {
        return this.mediaContainerType;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public PlayerMediaItem getItemAtIndex(int i10) {
        synchronized (this) {
            try {
                if (this.items != null && i10 >= 0 && i10 < this.items.size()) {
                    return this.items.get(i10);
                }
                Objects.toString(this.items);
                if (this.items != null) {
                    this.items.size();
                }
                return null;
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getItemCount() {
        synchronized (this) {
            try {
                try {
                    if (this.items != null) {
                        return this.items.size();
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
                return 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isCollaborative() {
        return this.isCollaborative;
    }

    @Override // com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isEditable() {
        return !isDynamic();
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
        this.favoriteListenerJob = C11762H.a.m15985a(this.coroutineScopeHolder.f58234a, new C7086A0(this, 3));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001f  */
    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void populatePlayActivityEventForIndex(PlayActivityEventBuilder playActivityEventBuilder, int i10) {
        int i11;
        super.populatePlayActivityEventForIndex(playActivityEventBuilder, i10);
        PlayerMediaItem itemAtIndex = getItemAtIndex(i10);
        if (itemAtIndex != null) {
            int i12 = this.mediaContainerType;
            int i13 = C11952u0.f42979a;
            int i14 = 3;
            if (i12 == 1) {
                i11 = i14;
            } else if (i12 != 2) {
                if (i12 != 3) {
                    i14 = 6;
                    if (i12 != 4) {
                        if (i12 != 6) {
                            i14 = 0;
                        } else {
                            i14 = 9;
                        }
                    }
                } else {
                    i14 = 9;
                }
                i11 = i14;
            } else {
                i11 = 4;
            }
            if (!this.containerPlayCountReported) {
                LibraryItemPlaybackQueueItemProvider.updateContainerPlayCountIfNeeded(playActivityEventBuilder, i11, this.containerPersistentId);
            }
            LibraryItemPlaybackQueueItemProvider.populatePlayActivityForContainer(itemAtIndex, playActivityEventBuilder, new LibraryContainerItemInfo(this.cloudAlbumId, this.cloudPlaylistId, this.cloudLibraryUniversalId, this.playlistGlobalId, this.isSmartPlaylist, getContainerStoreId(), i11, this.playlistVersionHash));
            playActivityEventBuilder.debugInformation(UtilsKt.collectDebugInformation((LibraryMediaItem) itemAtIndex));
            if (playActivityEventBuilder.eventType == 0) {
                playActivityEventBuilder.isCollaborative(isCollaborative());
            }
        }
        this.containerPlayCountReported = true;
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void prepareInternal() throws Exception {
        if (this.items == null || this.items.isEmpty()) {
            this.eventHandler.sendEmptyMessage(2);
            return;
        }
        this.coroutineScopeHolder = new C18086a();
        listenForEntityChangeNotifications();
        this.eventHandler.sendEmptyMessage(1);
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        super.readExternal(objectInput);
        this.mediaContainerType = objectInput.readInt();
        this.items = (Vector) objectInput.readObject();
        this.containerStoreId = (String) objectInput.readObject();
        this.containerPersistentId = objectInput.readLong();
        this.cloudAlbumId = (String) objectInput.readObject();
        this.cloudPlaylistId = (String) objectInput.readObject();
        this.cloudLibraryUniversalId = (String) objectInput.readObject();
        this.playlistGlobalId = (String) objectInput.readObject();
        this.isSmartPlaylist = objectInput.readBoolean();
        this.isCollaborative = objectInput.readBoolean();
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void release(boolean z10) {
        super.release(z10);
        C18086a c18086a = this.coroutineScopeHolder;
        if (c18086a != null) {
            C4054H.m6144c(c18086a.f58234a, "Provider released", null);
        }
    }

    public String toString() {
        return C1592m.m2677b(this.mediaContainerType, "}", new StringBuilder("LibraryItemListPlaybackQueueItemProvider, mediaContainerType = "));
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        super.writeExternal(objectOutput);
        objectOutput.writeInt(this.mediaContainerType);
        objectOutput.writeObject(this.items);
        objectOutput.writeObject(this.containerStoreId);
        objectOutput.writeLong(this.containerPersistentId);
        objectOutput.writeObject(this.cloudAlbumId);
        objectOutput.writeObject(this.cloudPlaylistId);
        objectOutput.writeObject(this.cloudLibraryUniversalId);
        objectOutput.writeObject(this.playlistGlobalId);
        objectOutput.writeBoolean(this.isSmartPlaylist);
        objectOutput.writeBoolean(this.isCollaborative);
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeInt(this.mediaContainerType);
        parcel.writeTypedList(this.items);
        parcel.writeString(this.containerStoreId);
        parcel.writeLong(this.containerPersistentId);
        parcel.writeString(this.cloudAlbumId);
        parcel.writeString(this.cloudPlaylistId);
        parcel.writeString(this.cloudLibraryUniversalId);
        parcel.writeString(this.playlistGlobalId);
        parcel.writeByte(this.isSmartPlaylist ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isCollaborative ? (byte) 1 : (byte) 0);
    }

    public /* synthetic */ LibraryItemListPlaybackQueueItemProvider(Builder builder, int i10) {
        this(builder);
    }

    public LibraryItemListPlaybackQueueItemProvider() {
        this.containerStoreId = "";
    }

    private LibraryItemListPlaybackQueueItemProvider(Builder builder) {
        this.containerStoreId = "";
        this.mediaContainerType = builder.containerType;
        this.startItemIndex = builder.startItemIndex;
        this.shuffleMode = builder.shuffleMode;
        this.globalShuffleMode = builder.globalShuffleMode;
        this.playActivityFeatureName = builder.playActivityFeatureName;
        this.recommendationId = builder.recommendationId;
        this.containerStoreId = builder.containerStoreId;
        this.containerPersistentId = builder.containerPersistentId;
        this.containerTitle = builder.containerTitle;
        this.containerPlayCountReported = false;
        this.items = new Vector<>();
        int size = builder.items.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.items.add((LibraryMediaItem) builder.items.get(i10));
        }
        MediaEntity mediaEntity = builder.containerItem;
        if (mediaEntity != null) {
            Long persistentId = mediaEntity.getPersistentId();
            this.containerPersistentId = persistentId != null ? persistentId.longValue() : 0L;
            this.containerStoreId = mediaEntity.getId();
            this.playlistVersionHash = builder.playlistVersionHash;
            if (mediaEntity instanceof Album) {
                this.cloudAlbumId = ((Album) mediaEntity).getCloudId();
            } else if (mediaEntity instanceof Playlist) {
                PlaylistLibraryAttributes playlistLibraryAttributes = (PlaylistLibraryAttributes) ((Playlist) mediaEntity).getLibraryAttributes();
                Objects.requireNonNull(playlistLibraryAttributes);
                if (playlistLibraryAttributes.getIsPublic() || playlistLibraryAttributes.getIsSubscribed()) {
                    this.playlistGlobalId = playlistLibraryAttributes.getGlobalId();
                }
                this.cloudLibraryUniversalId = playlistLibraryAttributes.getUniversalCloudId();
                this.cloudPlaylistId = playlistLibraryAttributes.getCloudId();
                this.isSmartPlaylist = playlistLibraryAttributes.getIsSmart();
                this.isCollaborative = playlistLibraryAttributes.getIsCollaborative();
                String str = this.playlistVersionHash;
                if ((str == null || str.length() == 0) && playlistLibraryAttributes.getCloudVersionHash() != null && playlistLibraryAttributes.getCloudVersionHash().length() > 0) {
                    this.playlistVersionHash = playlistLibraryAttributes.getCloudVersionHash();
                }
            }
        }
        this.items.size();
        this.items.size();
    }

    private LibraryItemListPlaybackQueueItemProvider(Parcel parcel) {
        super(parcel);
        this.containerStoreId = "";
        this.mediaContainerType = parcel.readInt();
        this.items = new Vector<>();
        parcel.readTypedList(this.items, LibraryMediaItem.CREATOR);
        this.containerStoreId = parcel.readString();
        this.containerPersistentId = parcel.readLong();
        this.cloudAlbumId = parcel.readString();
        this.cloudPlaylistId = parcel.readString();
        this.cloudLibraryUniversalId = parcel.readString();
        this.playlistGlobalId = parcel.readString();
        this.isSmartPlaylist = parcel.readByte() == 1;
        this.isCollaborative = parcel.readByte() == 1;
        this.items.size();
    }
}
