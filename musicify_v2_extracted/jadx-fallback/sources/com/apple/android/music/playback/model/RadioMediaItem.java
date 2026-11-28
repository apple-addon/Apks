package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class RadioMediaItem implements com.apple.android.music.playback.model.PlayerRadioMediaItem, java.io.Externalizable {
    public static final android.os.Parcelable.Creator<com.apple.android.music.playback.model.RadioMediaItem> CREATOR = null;
    private static final java.lang.String TAG = "PlayerRadioMediaItem";
    private boolean isLiveRadio;
    protected java.util.HashMap<java.lang.String, com.apple.android.music.playback.model.MediaItemAsset> mFlavorToAssetMap;
    protected boolean mIsExplicit;
    protected boolean mIsMediaKindVideo;
    protected boolean mIsWidevineEncrypted;
    protected java.lang.String mStationImageUrl;
    protected java.lang.String mStationProviderName;
    protected java.lang.String mStationTitle;
    protected java.lang.String mStationUrl;
    protected com.apple.android.music.playback.model.StoreMediaItem mStoreItem;
    protected com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType mStreamType;
    private java.lang.String stationId;
    private java.lang.String streamingRadioSubType;


    /* JADX INFO: renamed from: com.apple.android.music.playback.model.RadioMediaItem$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    public class AnonymousClass2 extends java.util.HashMap<java.lang.String, p384se.e<java.lang.String>> {
        final /* synthetic */ com.apple.android.music.playback.model.RadioMediaItem this$0;

        public AnonymousClass2(com.apple.android.music.playback.model.RadioMediaItem r2) {
                r1 = this;
                r1.this$0 = r2
                r1.<init>()
                com.apple.android.music.playback.model.a r2 = new com.apple.android.music.playback.model.a
                r2.<init>(r1)
                java.lang.String r0 = "TIT2"
                r1.put(r0, r2)
                com.apple.android.music.playback.model.b r2 = new com.apple.android.music.playback.model.b
                r2.<init>(r1)
                java.lang.String r0 = "WXXX"
                r1.put(r0, r2)
                return
        }

        public static /* synthetic */ boolean a(com.apple.android.music.playback.model.RadioMediaItem.AnonymousClass2 r0, java.lang.String r1) {
                boolean r0 = r0.lambda$new$1(r1)
                return r0
        }

        public static /* synthetic */ boolean b(com.apple.android.music.playback.model.RadioMediaItem.AnonymousClass2 r0, java.lang.String r1) {
                boolean r0 = r0.lambda$new$0(r1)
                return r0
        }

        private /* synthetic */ boolean lambda$new$0(java.lang.String r3) {
                r2 = this;
                com.apple.android.music.playback.model.RadioMediaItem r0 = r2.this$0
                java.lang.String r1 = r0.mStationTitle
                boolean r0 = com.apple.android.music.playback.model.RadioMediaItem.a(r0, r3, r1)
                if (r0 == 0) goto Le
                com.apple.android.music.playback.model.RadioMediaItem r2 = r2.this$0
                r2.mStationTitle = r3
            Le:
                return r0
        }

        private /* synthetic */ boolean lambda$new$1(java.lang.String r3) {
                r2 = this;
                com.apple.android.music.playback.model.RadioMediaItem r0 = r2.this$0
                java.lang.String r1 = r0.mStationImageUrl
                boolean r0 = com.apple.android.music.playback.model.RadioMediaItem.a(r0, r3, r1)
                if (r0 == 0) goto Le
                com.apple.android.music.playback.model.RadioMediaItem r2 = r2.this$0
                r2.mStationImageUrl = r3
            Le:
                return r0
        }
    }

    static {
            com.apple.android.music.playback.model.RadioMediaItem$1 r0 = new com.apple.android.music.playback.model.RadioMediaItem$1
            r0.<init>()
            com.apple.android.music.playback.model.RadioMediaItem.CREATOR = r0
            return
    }

    public RadioMediaItem() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mFlavorToAssetMap = r0
            r1.mStationTitle = r0
            r1.mStationUrl = r0
            r1.mStationImageUrl = r0
            r0 = 0
            r1.mIsExplicit = r0
            r1.mIsMediaKindVideo = r0
            r1.mIsWidevineEncrypted = r0
            return
    }

    public RadioMediaItem(android.os.Parcel r7) {
            r6 = this;
            r6.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r6.mFlavorToAssetMap = r0
            int r0 = r7.readInt()
            r1 = 0
            r2 = r1
        L10:
            if (r2 >= r0) goto L2a
            java.lang.String r3 = r7.readString()
            java.lang.Class<com.apple.android.music.playback.model.MediaItemAsset> r4 = com.apple.android.music.playback.model.MediaItemAsset.class
            java.lang.ClassLoader r4 = r4.getClassLoader()
            android.os.Parcelable r4 = r7.readParcelable(r4)
            com.apple.android.music.playback.model.MediaItemAsset r4 = (com.apple.android.music.playback.model.MediaItemAsset) r4
            java.util.HashMap<java.lang.String, com.apple.android.music.playback.model.MediaItemAsset> r5 = r6.mFlavorToAssetMap
            r5.put(r3, r4)
            int r2 = r2 + 1
            goto L10
        L2a:
            java.lang.String r0 = r7.readString()
            r6.mStationTitle = r0
            java.lang.String r0 = r7.readString()
            r6.mStationUrl = r0
            java.lang.String r0 = r7.readString()
            r6.mStationImageUrl = r0
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType[] r0 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.values()
            int r2 = r7.readInt()
            r0 = r0[r2]
            r6.mStreamType = r0
            int r0 = r7.readInt()
            r2 = 1
            if (r0 != r2) goto L51
            r0 = r2
            goto L52
        L51:
            r0 = r1
        L52:
            r6.mIsExplicit = r0
            int r0 = r7.readInt()
            if (r0 != r2) goto L5c
            r0 = r2
            goto L5d
        L5c:
            r0 = r1
        L5d:
            r6.mIsMediaKindVideo = r0
            int r0 = r7.readInt()
            if (r0 != r2) goto L67
            r0 = r2
            goto L68
        L67:
            r0 = r1
        L68:
            r6.mIsWidevineEncrypted = r0
            int r0 = r7.readInt()
            if (r0 != r2) goto L71
            r1 = r2
        L71:
            r6.isLiveRadio = r1
            java.lang.String r0 = r7.readString()
            r6.stationId = r0
            java.lang.String r7 = r7.readString()
            r6.streamingRadioSubType = r7
            return
    }

    public RadioMediaItem(com.apple.android.music.playback.model.PlayerRadioStation r2) {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.mFlavorToAssetMap = r0
            java.lang.String r0 = r2.getTitle()
            r1.mStationTitle = r0
            java.lang.String r0 = r2.getUrl()
            r1.mStationUrl = r0
            java.lang.String r0 = r2.getImageUrl()
            r1.mStationImageUrl = r0
            java.lang.String r0 = r2.getStationProviderName()
            r1.mStationProviderName = r0
            boolean r0 = r2.isExplicit()
            r1.mIsExplicit = r0
            boolean r0 = r2.isMediaKindVideo()
            r1.mIsMediaKindVideo = r0
            boolean r0 = r2.getHasWidevineEncryption()
            r1.mIsWidevineEncrypted = r0
            boolean r0 = r2.isLiveRadio()
            r1.isLiveRadio = r0
            java.lang.String r0 = r2.getId()
            r1.stationId = r0
            java.lang.String r2 = r2.getStreamingRadioSubType()
            r1.streamingRadioSubType = r2
            return
    }

    public static /* bridge */ /* synthetic */ boolean a(com.apple.android.music.playback.model.RadioMediaItem r0, java.lang.String r1, java.lang.String r2) {
            boolean r0 = r0.isValid(r1, r2)
            return r0
    }

    private boolean isValid(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0 = 1
            if (r2 == 0) goto L9
            boolean r2 = r2.equals(r1)
            r2 = r2 ^ r0
            goto La
        L9:
            r2 = r0
        La:
            if (r1 == 0) goto L15
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L15
            if (r2 == 0) goto L15
            return r0
        L15:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public void addAssetForFlavor(java.lang.String r1, com.apple.android.music.playback.model.MediaItemAsset r2) {
            r0 = this;
            java.util.HashMap<java.lang.String, com.apple.android.music.playback.model.MediaItemAsset> r0 = r0.mFlavorToAssetMap
            r0.put(r1, r2)
            return
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String assetsRootDir() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int containerCollaboratorStatus() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // android.os.Parcelable
    public int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized java.lang.String getAlbumArtistName() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getAlbumArtistName()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            monitor-exit(r1)
            r1 = 0
            return r1
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized int getAlbumDiscCount() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            int r0 = r0.getAlbumDiscCount()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            monitor-exit(r1)
            r1 = 0
            return r1
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized int getAlbumDiscNumber() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            int r0 = r0.getAlbumDiscNumber()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            monitor-exit(r1)
            r1 = 0
            return r1
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized java.lang.String getAlbumSubscriptionStoreId() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getAlbumSubscriptionStoreId()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            monitor-exit(r1)
            r1 = 0
            return r1
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized java.lang.String getAlbumTitle() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getAlbumTitle()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            monitor-exit(r1)
            r1 = 0
            return r1
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized int getAlbumTrackCount() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            int r0 = r0.getAlbumTrackCount()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            monitor-exit(r1)
            r1 = 0
            return r1
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized int getAlbumTrackNumber() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            int r0 = r0.getAlbumTrackNumber()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            monitor-exit(r1)
            r1 = 0
            return r1
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized java.lang.String getArtistName() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getArtistName()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            monitor-exit(r1)
            r1 = 0
            return r1
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized java.lang.String getArtistSubscriptionStoreId() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getArtistSubscriptionStoreId()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            monitor-exit(r1)
            r1 = 0
            return r1
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized int getArtworkBackgroundColor() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            int r0 = r0.getArtworkBackgroundColor()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            monitor-exit(r1)
            r1 = -1
            return r1
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String[] getArtworkJoeColors() {
            r0 = this;
            com.apple.android.music.playback.model.StoreMediaItem r0 = r0.mStoreItem
            if (r0 == 0) goto L7
            java.lang.String[] r0 = r0.artworkJoeColors
            return r0
        L7:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getArtworkUrl() {
            r1 = this;
            r0 = 512(0x200, float:7.17E-43)
            java.lang.String r1 = r1.getArtworkUrl(r0, r0)
            return r1
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getArtworkUrl(int r3, int r4) {
            r2 = this;
            monitor-enter(r2)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r2.mStoreItem     // Catch: java.lang.Throwable -> Lf
            if (r0 == 0) goto L11
            java.lang.String r1 = r2.mStationImageUrl     // Catch: java.lang.Throwable -> Lf
            if (r1 != 0) goto L11
            java.lang.String r3 = r0.getArtworkUrl(r3, r4)     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            return r3
        Lf:
            r3 = move-exception
            goto L1f
        L11:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            java.lang.String r2 = r2.mStationImageUrl
            if (r2 == 0) goto L1d
            java.lang.String r0 = "cc"
            java.lang.String r2 = com.apple.android.music.playback.util.MetadataUtil.replaceArtworkUrlDimensions(r2, r3, r4, r0)
            return r2
        L1d:
            r2 = 0
            return r2
        L1f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lf
            throw r3
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getAssetUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public android.util.Pair<java.lang.String, java.lang.String> getAssetUrlForPreferredFlavor(java.lang.String[] r11) {
            r10 = this;
            int r0 = r11.length
            r1 = 0
            java.lang.String r2 = ""
            r3 = 0
            r4 = r3
            r3 = r2
        L7:
            if (r4 >= r0) goto L4d
            r5 = r11[r4]
            java.util.HashMap<java.lang.String, com.apple.android.music.playback.model.MediaItemAsset> r6 = r10.mFlavorToAssetMap
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L15:
            boolean r7 = r6.hasNext()
            java.lang.String r8 = " "
            if (r7 == 0) goto L46
            java.lang.Object r1 = r6.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r7 = r1.getKey()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.playback.model.MediaItemAsset r1 = (com.apple.android.music.playback.model.MediaItemAsset) r1
            java.lang.String r1 = r1.getStreamUrl()
            boolean r9 = r7.equalsIgnoreCase(r5)
            if (r9 == 0) goto L41
            if (r1 == 0) goto L41
            android.util.Pair r10 = new android.util.Pair
            r10.<init>(r1, r5)
            return r10
        L41:
            java.lang.String r3 = J3.C1334e.a(r3, r7, r8)
            goto L15
        L46:
            java.lang.String r2 = J3.C1334e.a(r2, r5, r8)
            int r4 = r4 + 1
            goto L7
        L4d:
            android.util.Pair r10 = new android.util.Pair
            r10.<init>(r1, r3)
            return r10
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized java.lang.String getAttribution() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getAttribution()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            monitor-exit(r1)
            r1 = 0
            return r1
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getAudioTraits() {
            r0 = this;
            com.apple.android.music.model.AudioCapability r0 = com.apple.android.music.model.AudioCapability.Undefined
            int r0 = r0.getValue()
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getCloudLibraryUniversalId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getCollectionPersistentId() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized java.lang.String getComposerName() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getComposerName()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            monitor-exit(r1)
            r1 = 0
            return r1
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized java.lang.String getCustomLyrics() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getCustomLyrics()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            monitor-exit(r1)
            r1 = 0
            return r1
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getDownloadMediaAssetType() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getDownloadMediaAssetUrl() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getDownloadMediaAssetVariant() {
            r0 = this;
            r0 = -1
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getDuration() {
            r2 = this;
            r0 = -1
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.util.Map<java.lang.String, java.lang.Object> getEditorialVideos() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized int getExplicitContentRating() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            int r0 = r0.getExplicitContentRating()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            monitor-exit(r1)
            r1 = 0
            return r1
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized java.lang.String getGenreName() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getGenreName()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            monitor-exit(r1)
            r1 = 0
            return r1
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized int getLikeState() {
            r0 = this;
            monitor-enter(r0)
            monitor-exit(r0)
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerRadioMediaItem
    public com.apple.android.music.playback.model.PlayerMediaItem getMediaItem(java.lang.String[] r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getPersistentId() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getPlaybackEndpointParams() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getPlaybackEndpointType() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getPlaybackQueryParams() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getPlaybackSource() {
            r1 = this;
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r1 = r1.mStreamType
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r0 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.M3U
            if (r1 != r0) goto L9
            java.lang.String r1 = "m3u-streaming"
            return r1
        L9:
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r0 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.HLS
            if (r1 != r0) goto L10
            java.lang.String r1 = "hls-streaming"
            return r1
        L10:
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r0 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.PLS
            if (r1 != r0) goto L17
            java.lang.String r1 = "pls-streaming"
            return r1
        L17:
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r0 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.Shoutcast
            if (r1 != r0) goto L1e
            java.lang.String r1 = "url-streaming"
            return r1
        L1e:
            java.lang.String r1 = "unknown"
            return r1
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized java.lang.String getPlaybackStoreId() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getPlaybackStoreId()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L11
        Ld:
            java.lang.String r0 = ""
            monitor-exit(r1)
            return r0
        L11:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getPlaylistItemPersistentId() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getPlaylistSubscriptionStoreId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public int getRadioLikeState() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getRadioStationId() {
            r1 = this;
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem
            if (r0 == 0) goto L9
            java.lang.String r1 = r0.getRadioStationId()
            return r1
        L9:
            java.lang.String r1 = r1.stationId
            return r1
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized java.util.Date getReleaseDate() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            java.util.Date r0 = r0.getReleaseDate()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            monitor-exit(r1)
            r1 = 0
            return r1
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long getReportingAdamId() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public com.apple.android.music.model.SocialProfile getSocialProfile() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getStationProviderName() {
            r0 = this;
            java.lang.String r0 = r0.mStationProviderName
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerRadioMediaItem
    public com.apple.android.music.playback.model.PlayerMediaItem getStoreItem() {
            r0 = this;
            com.apple.android.music.playback.model.StoreMediaItem r0 = r0.mStoreItem
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerRadioMediaItem, com.apple.android.music.playback.model.PlayerMediaItem
    public com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType getStreamType() {
            r0 = this;
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r0 = r0.mStreamType
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized java.lang.String getSubscriptionStoreId() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getSubscriptionStoreId()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            monitor-exit(r1)
            r1 = 0
            return r1
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized java.lang.String getTitle() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getTitle()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L11
        Ld:
            java.lang.String r0 = r1.mStationTitle     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        L11:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized int getType() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            int r0 = r0.getType()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            monitor-exit(r1)
            r1 = 0
            return r1
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized java.lang.String getUrl() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.getUrl()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L11
        Ld:
            java.lang.String r0 = r1.mStationUrl     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        L11:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized boolean hasCustomLyrics() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            boolean r0 = r0.hasCustomLyrics()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            monitor-exit(r1)
            r1 = 0
            return r1
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean hasDynamicMetadata() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized boolean hasLyricsAvailable() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            boolean r0 = r0.hasLyricsAvailable()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            monitor-exit(r1)
            r1 = 0
            return r1
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean inLibrary() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isCacheable() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isDownloadedAsset() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized boolean isExplicitContent() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            boolean r0 = r0.isExplicitContent()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L11
        Ld:
            boolean r0 = r1.mIsExplicit     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        L11:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerRadioMediaItem
    public boolean isExplicitStation() {
            r0 = this;
            boolean r0 = r0.mIsExplicit
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isFromCollaborativeContainer() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isFromContinuousPlayback() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isLiveRadio() {
            r0 = this;
            boolean r0 = r0.isLiveRadio
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isMediaKindVideo() {
            r0 = this;
            boolean r0 = r0.mIsMediaKindVideo
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isPlayableContent() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isRadioEpisode() {
            r1 = this;
            java.lang.String r0 = r1.streamingRadioSubType
            if (r0 == 0) goto L15
            com.apple.android.music.mediaapi.models.RadioStation$StreamingRadioSubType r0 = com.apple.android.music.mediaapi.models.RadioStation.StreamingRadioSubType.EPISODE
            int r0 = r0.getTypeId()
            java.lang.String r0 = java.lang.Integer.toString(r0)
            java.lang.String r1 = r1.streamingRadioSubType
            boolean r1 = r1.equals(r0)
            return r1
        L15:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isVocalAttenuationAllowed() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean isWidevineEncrypted() {
            r0 = this;
            boolean r0 = r0.mIsWidevineEncrypted
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public long reactionCount() {
            r2 = this;
            r0 = 0
            return r0
    }

    @Override // java.io.Externalizable
    public void readExternal(java.io.ObjectInput r2) throws java.lang.ClassNotFoundException, java.io.IOException {
            r1 = this;
            java.lang.Object r0 = r2.readObject()
            java.util.HashMap r0 = (java.util.HashMap) r0
            r1.mFlavorToAssetMap = r0
            java.lang.Object r0 = r2.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r1.mStationTitle = r0
            java.lang.Object r0 = r2.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r1.mStationUrl = r0
            java.lang.Object r0 = r2.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r1.mStationImageUrl = r0
            java.lang.Object r0 = r2.readObject()
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r0 = (com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType) r0
            r1.mStreamType = r0
            boolean r0 = r2.readBoolean()
            r1.mIsExplicit = r0
            boolean r0 = r2.readBoolean()
            r1.mIsMediaKindVideo = r0
            boolean r0 = r2.readBoolean()
            r1.mIsWidevineEncrypted = r0
            boolean r0 = r2.readBoolean()
            r1.isLiveRadio = r0
            java.lang.Object r0 = r2.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r1.stationId = r0
            java.lang.Object r2 = r2.readObject()
            java.lang.String r2 = (java.lang.String) r2
            r1.streamingRadioSubType = r2
            return
    }

    public void setStreamType(com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType r1) {
            r0 = this;
            r0.mStreamType = r1
            return
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public synchronized boolean shouldBookmarkPlayPosition() {
            r1 = this;
            monitor-enter(r1)
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem     // Catch: java.lang.Throwable -> Lb
            if (r0 == 0) goto Ld
            boolean r0 = r0.shouldBookmarkPlayPosition()     // Catch: java.lang.Throwable -> Lb
            monitor-exit(r1)
            return r0
        Lb:
            r0 = move-exception
            goto L10
        Ld:
            monitor-exit(r1)
            r1 = 0
            return r1
        L10:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb
            throw r0
    }

    @Override // com.apple.android.music.playback.model.PlayerMediaItem
    public boolean shouldShowComposerAsArtist() {
            r0 = this;
            r0 = 0
            return r0
    }

    public boolean updatePlaybackMetadata(java.util.List<com.apple.android.music.playback.player.metadata.MetadataItem> r5) {
            r4 = this;
            java.util.Iterator r0 = r5.iterator()
        L4:
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 == 0) goto L50
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.player.metadata.MetadataItem r1 = (com.apple.android.music.playback.player.metadata.MetadataItem) r1
            java.lang.String r3 = "PRIV"
            java.lang.String r1 = r1.getId()
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L4
            com.apple.android.music.playback.model.RadioMediaItem$2 r0 = new com.apple.android.music.playback.model.RadioMediaItem$2
            r0.<init>(r4)
            java.util.Iterator r4 = r5.iterator()
        L26:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L50
            java.lang.Object r5 = r4.next()
            com.apple.android.music.playback.player.metadata.MetadataItem r5 = (com.apple.android.music.playback.player.metadata.MetadataItem) r5
            java.lang.String r1 = r5.getId()
            boolean r3 = r0.containsKey(r1)
            if (r3 == 0) goto L26
            java.lang.Object r3 = r0.get(r1)
            se.e r3 = (p384se.e) r3
            java.lang.String r5 = r5.valueAsString()
            boolean r5 = r3.a(r5)
            r5 = r5 | r2
            r0.remove(r1)
            r2 = r5
            goto L26
        L50:
            return r2
    }

    public synchronized void updateStoreMetadata(com.apple.android.music.playback.model.StoreMediaItem r1) {
            r0 = this;
            monitor-enter(r0)
            r0.mStoreItem = r1     // Catch: java.lang.Throwable -> L5
            monitor-exit(r0)
            return
        L5:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5
            throw r1
    }

    @Override // java.io.Externalizable
    public void writeExternal(java.io.ObjectOutput r2) throws java.io.IOException {
            r1 = this;
            java.util.HashMap<java.lang.String, com.apple.android.music.playback.model.MediaItemAsset> r0 = r1.mFlavorToAssetMap
            r2.writeObject(r0)
            java.lang.String r0 = r1.mStationTitle
            r2.writeObject(r0)
            java.lang.String r0 = r1.mStationUrl
            r2.writeObject(r0)
            java.lang.String r0 = r1.mStationImageUrl
            r2.writeObject(r0)
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r0 = r1.mStreamType
            r2.writeObject(r0)
            boolean r0 = r1.mIsExplicit
            r2.writeBoolean(r0)
            boolean r0 = r1.mIsMediaKindVideo
            r2.writeBoolean(r0)
            boolean r0 = r1.mIsWidevineEncrypted
            r2.writeBoolean(r0)
            boolean r0 = r1.isLiveRadio
            r2.writeBoolean(r0)
            java.lang.String r0 = r1.stationId
            r2.writeObject(r0)
            java.lang.String r1 = r1.streamingRadioSubType
            r2.writeObject(r1)
            return
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r4, int r5) {
            r3 = this;
            java.util.HashMap<java.lang.String, com.apple.android.music.playback.model.MediaItemAsset> r0 = r3.mFlavorToAssetMap
            int r0 = r0.size()
            r4.writeInt(r0)
            java.util.HashMap<java.lang.String, com.apple.android.music.playback.model.MediaItemAsset> r0 = r3.mFlavorToAssetMap
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L13:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L32
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            r4.writeString(r2)
            java.lang.Object r1 = r1.getValue()
            android.os.Parcelable r1 = (android.os.Parcelable) r1
            r4.writeParcelable(r1, r5)
            goto L13
        L32:
            java.lang.String r5 = r3.mStationTitle
            r4.writeString(r5)
            java.lang.String r5 = r3.mStationUrl
            r4.writeString(r5)
            java.lang.String r5 = r3.mStationImageUrl
            r4.writeString(r5)
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r5 = r3.mStreamType
            int r5 = r5.ordinal()
            r4.writeInt(r5)
            boolean r5 = r3.mIsExplicit
            r4.writeInt(r5)
            boolean r5 = r3.mIsMediaKindVideo
            r4.writeInt(r5)
            boolean r5 = r3.mIsWidevineEncrypted
            r4.writeInt(r5)
            boolean r5 = r3.isLiveRadio
            r4.writeInt(r5)
            java.lang.String r5 = r3.stationId
            r4.writeString(r5)
            java.lang.String r3 = r3.streamingRadioSubType
            r4.writeString(r3)
            return
    }
}
