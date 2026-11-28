package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 &2\u00020\u0001:\u0002%&B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0002\u0010\tJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0013H\u0014J\b\u0010\u0017\u001a\u00020\u0013H\u0014J\b\u0010\u0018\u001a\u00020\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u0015H\u0016J\b\u0010\u001b\u001a\u00020\u000bH\u0016J\b\u0010\u001c\u001a\u00020\u0015H\u0016J\b\u0010\u001d\u001a\u00020\u0019H\u0016J\u0010\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020\u0015H\u0016J\u0018\u0010 \u001a\u00020\u00132\u000e\b\u0001\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0016J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\"H\u0002R$\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006'"}, d2 = {"Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider;", "Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;", "<init>", "()V", "builder", "Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$Builder;", "(Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$Builder;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "setTAG", "(Ljava/lang/String;)V", "Ljava/lang/String;", "setId", "", "id", "", "prepareInternal", "listenForEntityChangeNotifications", "isFromContinuousPlayback", "", "getInitialReasonType", "toString", "getContainerType", "isEditable", "canAddToPlaybackQueue", "insertionType", "onItemsFetched", "items", "", "Lcom/apple/android/music/playback/model/StoreMediaItem;", "getAllItemIds", "Builder", "CREATOR", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AutoPlayPlaybackQueueItemProvider extends com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider {
    public static final com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider.CREATOR CREATOR = null;
    private java.lang.String TAG;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$Builder;", "Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider$Builder;", "<init>", "()V", "build", "Lcom/apple/android/music/playback/queue/BaseRadioPlaybackQueueItemProvider;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder extends com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder {
        public Builder() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider.Builder
        public com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider build() {
                r1 = this;
                com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider r0 = new com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider
                r0.<init>(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001d\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/apple/android/music/playback/queue/AutoPlayPlaybackQueueItemProvider;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CREATOR implements android.os.Parcelable.Creator<com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider> {
        private CREATOR() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ CREATOR(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider createFromParcel(android.os.Parcel r1) {
                r0 = this;
                java.lang.String r0 = "parcel"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider r0 = new com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider
                r0.<init>(r1)
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider createFromParcel(android.os.Parcel r1) {
                r0 = this;
                com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider r0 = r0.createFromParcel(r1)
                return r0
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider[] newArray(int r1) {
                r0 = this;
                com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider[] r0 = new com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider[r1]
                return r0
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider[] newArray(int r1) {
                r0 = this;
                com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider[] r0 = r0.newArray(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider$CREATOR r0 = new com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider$CREATOR
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider.CREATOR = r0
            return
    }

    public AutoPlayPlaybackQueueItemProvider() {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = "AutoPlayPlaybackQueueItemProvider"
            r1.TAG = r0
            return
    }

    public AutoPlayPlaybackQueueItemProvider(android.os.Parcel r2) {
            r1 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            java.lang.String r2 = "AutoPlayPlaybackQueueItemProvider"
            r1.TAG = r2
            return
    }

    public AutoPlayPlaybackQueueItemProvider(com.apple.android.music.playback.queue.AutoPlayPlaybackQueueItemProvider.Builder r2) {
            r1 = this;
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2)
            java.lang.String r2 = "AutoPlayPlaybackQueueItemProvider"
            r1.TAG = r2
            return
    }

    private final java.util.List<java.lang.String> getAllItemIds() {
            r5 = this;
            monitor-enter(r5)
            com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao r0 = new com.apple.android.music.playback.queue.persistence.StorePlaybackQueueItemProviderDao     // Catch: java.lang.Throwable -> L44
            com.apple.android.music.playback.queue.PlaybackQueueManager r1 = r5.playbackQueueManager     // Catch: java.lang.Throwable -> L44
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L44
            android.database.Cursor r0 = r0.queryItems(r5)     // Catch: java.lang.Throwable -> L44
            int r1 = r0.getCount()     // Catch: java.lang.Throwable -> L44
            r2 = 0
            ui.f r1 = p425ui.j.n(r2, r1)     // Catch: java.lang.Throwable -> L44
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L44
            r3 = 10
            int r3 = p042bi.p.A(r1, r3)     // Catch: java.lang.Throwable -> L44
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L44
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L44
        L24:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> L44
            if (r3 == 0) goto L46
            r3 = r1
            bi.D r3 = (p042bi.D) r3     // Catch: java.lang.Throwable -> L44
            int r3 = r3.a()     // Catch: java.lang.Throwable -> L44
            r0.moveToPosition(r3)     // Catch: java.lang.Throwable -> L44
            com.apple.android.music.playback.model.StoreMediaItem r3 = com.apple.android.music.playback.model.StoreMediaItemMapper.fromCursor(r0)     // Catch: java.lang.Throwable -> L44
            r4 = 1
            r3.setIsFromContinuousPlayback(r4)     // Catch: java.lang.Throwable -> L44
            java.lang.String r3 = r3.getPlaybackStoreId()     // Catch: java.lang.Throwable -> L44
            r2.add(r3)     // Catch: java.lang.Throwable -> L44
            goto L24
        L44:
            r0 = move-exception
            goto L4b
        L46:
            r0.close()     // Catch: java.lang.Throwable -> L44
            monitor-exit(r5)
            return r2
        L4b:
            monitor-exit(r5)
            throw r0
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean canAddToPlaybackQueue(int r2) {
            r1 = this;
            r0 = 2
            if (r2 == r0) goto Le
            r0 = 3
            if (r2 == r0) goto Le
            r0 = 4
            if (r2 == r0) goto Le
            boolean r1 = super.canAddToPlaybackQueue(r2)
            return r1
        Le:
            r1 = 1
            return r1
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public int getContainerType() {
            r0 = this;
            r0 = 6
            return r0
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.radio.source.RadioQueueSource.ConfigInformationProvider
    public int getInitialReasonType() {
            r0 = this;
            r0 = 6
            return r0
    }

    public final java.lang.String getTAG() {
            r0 = this;
            java.lang.String r0 = r0.TAG
            return r0
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public boolean isEditable() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider
    public boolean isFromContinuousPlayback() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void listenForEntityChangeNotifications() {
            r1 = this;
            ai.o r1 = new ai.o
            java.lang.String r0 = "An operation is not implemented: Not yet implemented"
            r1.<init>(r0)
            throw r1
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.radio.source.RadioQueueSource.Listener
    public void onItemsFetched(java.util.List<com.apple.android.music.playback.model.StoreMediaItem> r6) {
            r5 = this;
            java.lang.String r0 = "items"
            kotlin.jvm.internal.l.g(r6, r0)
            com.apple.android.music.playback.queue.radio.source.RadioQueueSource r0 = r5.radioQueueSource
            boolean r0 = r0.getDuplicatesAllowed()
            if (r0 == 0) goto L11
            super.onItemsFetched(r6)
            return
        L11:
            java.util.List r0 = r5.getAllItemIds()
            r1 = r6
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r1 = r1.iterator()
        L21:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L3c
            java.lang.Object r3 = r1.next()
            r4 = r3
            com.apple.android.music.playback.model.StoreMediaItem r4 = (com.apple.android.music.playback.model.StoreMediaItem) r4
            java.lang.String r4 = r4.getPlaybackStoreId()
            boolean r4 = r0.contains(r4)
            if (r4 != 0) goto L21
            r2.add(r3)
            goto L21
        L3c:
            int r0 = r5.removedTracksCount
            int r6 = r6.size()
            int r1 = r2.size()
            int r6 = r6 - r1
            int r0 = r0 - r6
            r5.removedTracksCount = r0
            boolean r6 = r2.isEmpty()
            if (r6 == 0) goto L57
            android.os.Handler r5 = r5.eventHandler
            r6 = 3
            r5.sendEmptyMessage(r6)
            return
        L57:
            super.onItemsFetched(r2)
            return
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider, com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider
    public void prepareInternal() {
            r1 = this;
            com.apple.android.music.playback.queue.radio.parser.AutoPlayPlaybackResponseParser r0 = new com.apple.android.music.playback.queue.radio.parser.AutoPlayPlaybackResponseParser
            r0.<init>()
            r1.responseParser = r0
            super.prepareInternal()
            return
    }

    @Override // com.apple.android.music.playback.queue.BasePlaybackQueueItemProvider, com.apple.android.music.playback.queue.PlaybackQueueItemProvider
    public void setId(int r1) {
            r0 = this;
            r1 = 2147483647(0x7fffffff, float:NaN)
            super.setId(r1)
            return
    }

    public final void setTAG(java.lang.String r1) {
            r0 = this;
            r0.TAG = r1
            return
    }

    @Override // com.apple.android.music.playback.queue.BaseRadioPlaybackQueueItemProvider
    public java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = r1.getContainerStoreId()
            int r1 = r1.f45792id
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            r0 = 2
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r0)
            java.lang.String r0 = "AutoPlayPlaybackQueueItemProvider {id = %s %d}"
            java.lang.String r1 = java.lang.String.format(r0, r1)
            return r1
    }
}
