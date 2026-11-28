package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class HlsRadioMediaItem extends com.apple.android.music.playback.model.RadioMediaItem implements java.io.Externalizable, com.apple.android.music.playback.model.PlayerHlsMediaItem {
    public static final android.os.Parcelable.Creator<com.apple.android.music.playback.model.HlsRadioMediaItem> CREATOR = null;
    private static final java.util.regex.Pattern IMAGE_URL_DIMENSION_PATTERN = null;
    public static final java.lang.String KEY_CERT_URL = null;
    public static final java.lang.String KEY_SERVER_URL = null;
    private static final java.lang.String METADATA_ARTWORK_DESCRIPTION_PREFIX = "artworkURL_";
    private static final java.lang.String TAG = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private java.lang.String f45704id;
    private java.lang.String itemAlbumTitle;
    private java.lang.String itemArtistName;
    private android.util.SparseArray<java.lang.String> itemImageUrls;
    private java.lang.String itemTitle;
    private java.lang.String url;


    static {
            com.apple.android.music.playback.model.HlsRadioMediaItem$1 r0 = new com.apple.android.music.playback.model.HlsRadioMediaItem$1
            r0.<init>()
            com.apple.android.music.playback.model.HlsRadioMediaItem.CREATOR = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class<com.apple.android.music.playback.model.HlsRadioMediaItem> r1 = com.apple.android.music.playback.model.HlsRadioMediaItem.class
            java.lang.String r2 = r1.getCanonicalName()
            r0.append(r2)
            java.lang.String r2 = ".key_server_url"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            com.apple.android.music.playback.model.HlsRadioMediaItem.KEY_SERVER_URL = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r1.getCanonicalName()
            r0.append(r1)
            java.lang.String r1 = ".key_cert_url"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.apple.android.music.playback.model.HlsRadioMediaItem.KEY_CERT_URL = r0
            java.lang.String r0 = "HlsRadioMediaItem"
            com.apple.android.music.playback.model.HlsRadioMediaItem.TAG = r0
            java.lang.String r0 = "([0-9]+)x([0-9]+)"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            com.apple.android.music.playback.model.HlsRadioMediaItem.IMAGE_URL_DIMENSION_PATTERN = r0
            return
    }

    public HlsRadioMediaItem() {
            r2 = this;
            r2.<init>()
            android.util.SparseArray r0 = new android.util.SparseArray
            r1 = 4
            r0.<init>(r1)
            r2.itemImageUrls = r0
            return
    }

    private HlsRadioMediaItem(android.os.Parcel r2) {
            r1 = this;
            r1.<init>()
            java.lang.String r0 = r2.readString()
            r1.mStationTitle = r0
            java.lang.String r0 = r2.readString()
            r1.mStationUrl = r0
            java.lang.String r2 = r2.readString()
            r1.mStationImageUrl = r2
            r2 = 0
            r1.itemTitle = r2
            r1.itemAlbumTitle = r2
            r1.itemArtistName = r2
            android.util.SparseArray r2 = new android.util.SparseArray
            r0 = 4
            r2.<init>(r0)
            r1.itemImageUrls = r2
            return
    }

    public /* synthetic */ HlsRadioMediaItem(android.os.Parcel r1, int r2) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public HlsRadioMediaItem(com.apple.android.music.playback.model.PlayerRadioStation r3) {
            r2 = this;
            r2.<init>(r3)
            com.apple.android.music.playback.model.PlayerRadioMediaItem$StreamType r0 = com.apple.android.music.playback.model.PlayerRadioMediaItem.StreamType.HLS
            r2.setStreamType(r0)
            android.util.SparseArray r0 = new android.util.SparseArray
            r1 = 4
            r0.<init>(r1)
            r2.itemImageUrls = r0
            java.lang.String r0 = r3.getId()
            r2.f45704id = r0
            java.lang.String r3 = r3.getUrl()
            r2.url = r3
            return
    }

    private com.apple.android.music.playback.model.MediaItemAsset assetForFlavors(java.lang.String[] r7) {
            r6 = this;
            int r0 = r7.length
            r1 = 0
            r2 = 0
        L3:
            if (r2 >= r0) goto L33
            r3 = r7[r2]
            java.util.HashMap<java.lang.String, com.apple.android.music.playback.model.MediaItemAsset> r4 = r6.mFlavorToAssetMap
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L11:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L30
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r5 = r1.getKey()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.playback.model.MediaItemAsset r1 = (com.apple.android.music.playback.model.MediaItemAsset) r1
            boolean r5 = r5.equalsIgnoreCase(r3)
            if (r5 == 0) goto L11
            return r1
        L30:
            int r2 = r2 + 1
            goto L3
        L33:
            r7.toString()
            java.util.HashMap<java.lang.String, com.apple.android.music.playback.model.MediaItemAsset> r6 = r6.mFlavorToAssetMap
            r6.toString()
            return r1
    }

    private static boolean sparseArrayEquals(android.util.SparseArray<java.lang.String> r6, android.util.SparseArray<java.lang.String> r7) {
            int r0 = r6.size()
            int r1 = r7.size()
            r2 = 0
            if (r0 == r1) goto Lc
            return r2
        Lc:
            r1 = r2
        Ld:
            if (r1 >= r0) goto L2f
            int r3 = r6.keyAt(r1)
            java.lang.Object r4 = r6.get(r3)
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r3 = r7.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            if (r4 == 0) goto L27
            boolean r5 = r4.equals(r3)
            if (r5 == 0) goto L2b
        L27:
            if (r4 != 0) goto L2c
            if (r3 == 0) goto L2c
        L2b:
            return r2
        L2c:
            int r1 = r1 + 1
            goto Ld
        L2f:
            r6 = 1
            return r6
    }

    @Override // com.apple.android.music.playback.model.RadioMediaItem, com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getAlbumTitle() {
            r1 = this;
            java.lang.String r0 = super.getAlbumTitle()
            if (r0 != 0) goto Lb
            java.lang.String r1 = r1.itemAlbumTitle
            if (r1 == 0) goto Lb
            return r1
        Lb:
            return r0
    }

    @Override // com.apple.android.music.playback.model.RadioMediaItem, com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getArtistName() {
            r1 = this;
            java.lang.String r0 = super.getArtistName()
            if (r0 != 0) goto Lb
            java.lang.String r1 = r1.itemArtistName
            if (r1 == 0) goto Lb
            return r1
        Lb:
            return r0
    }

    @Override // com.apple.android.music.playback.model.RadioMediaItem, com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getArtworkUrl(int r4, int r5) {
            r3 = this;
            com.apple.android.music.playback.model.StoreMediaItem r0 = r3.mStoreItem
            if (r0 == 0) goto L9
            java.lang.String r3 = r0.getArtworkUrl(r4, r5)
            return r3
        L9:
            android.util.SparseArray<java.lang.String> r0 = r3.itemImageUrls
            int r0 = r0.size()
            if (r0 <= 0) goto L34
            android.util.SparseArray<java.lang.String> r5 = r3.itemImageUrls
            r1 = 0
            int r5 = r5.keyAt(r1)
            r1 = 1
        L19:
            if (r1 >= r0) goto L2b
            android.util.SparseArray<java.lang.String> r2 = r3.itemImageUrls
            int r2 = r2.keyAt(r1)
            if (r2 < r4) goto L28
            if (r2 < r5) goto L27
            if (r5 >= r4) goto L28
        L27:
            r5 = r2
        L28:
            int r1 = r1 + 1
            goto L19
        L2b:
            android.util.SparseArray<java.lang.String> r3 = r3.itemImageUrls
            java.lang.Object r3 = r3.get(r5)
            java.lang.String r3 = (java.lang.String) r3
            return r3
        L34:
            java.lang.String r3 = r3.mStationImageUrl
            if (r3 != 0) goto L3a
            r3 = 0
            return r3
        L3a:
            java.lang.String r0 = "cc"
            java.lang.String r3 = com.apple.android.music.playback.util.MetadataUtil.replaceArtworkUrlDimensions(r3, r4, r5, r0)
            return r3
    }

    @Override // com.apple.android.music.playback.model.PlayerHlsMediaItem
    public java.lang.String getKeyCertUrl(java.lang.String[] r1) {
            r0 = this;
            com.apple.android.music.playback.model.MediaItemAsset r0 = r0.assetForFlavors(r1)
            if (r0 == 0) goto Ld
            java.lang.String r1 = com.apple.android.music.playback.model.HlsRadioMediaItem.KEY_CERT_URL
            java.lang.String r0 = r0.getExtra(r1)
            return r0
        Ld:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerHlsMediaItem
    public java.lang.String getKeyServerUrl(java.lang.String[] r1) {
            r0 = this;
            com.apple.android.music.playback.model.MediaItemAsset r0 = r0.assetForFlavors(r1)
            if (r0 == 0) goto Ld
            java.lang.String r1 = com.apple.android.music.playback.model.HlsRadioMediaItem.KEY_SERVER_URL
            java.lang.String r0 = r0.getExtra(r1)
            return r0
        Ld:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.RadioMediaItem, com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getPlaybackSource() {
            r0 = this;
            java.lang.String r0 = "hls-streaming"
            return r0
    }

    @Override // com.apple.android.music.playback.model.RadioMediaItem, com.apple.android.music.playback.model.PlayerMediaItem
    public java.lang.String getTitle() {
            r1 = this;
            com.apple.android.music.playback.model.StoreMediaItem r0 = r1.mStoreItem
            if (r0 == 0) goto L9
            java.lang.String r1 = r0.getTitle()
            return r1
        L9:
            java.lang.String r0 = r1.itemTitle
            if (r0 == 0) goto L16
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L16
            java.lang.String r1 = r1.itemTitle
            return r1
        L16:
            java.lang.String r1 = r1.mStationTitle
            return r1
    }

    @Override // com.apple.android.music.playback.model.PlayerHlsMediaItem
    public java.lang.String id() {
            r0 = this;
            java.lang.String r0 = r0.f45704id
            return r0
    }

    @Override // com.apple.android.music.playback.model.RadioMediaItem, com.apple.android.music.playback.model.PlayerMediaItem
    public boolean isDownloadedAsset() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.model.RadioMediaItem
    public boolean updatePlaybackMetadata(java.util.List<com.apple.android.music.playback.player.metadata.MetadataItem> r10) {
            r9 = this;
            java.util.Iterator r0 = r10.iterator()
        L4:
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 == 0) goto Lde
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.player.metadata.MetadataItem r1 = (com.apple.android.music.playback.player.metadata.MetadataItem) r1
            java.lang.String r3 = "PRIV"
            java.lang.String r1 = r1.getId()
            boolean r1 = r3.equals(r1)
            if (r1 != 0) goto L4
            android.util.SparseArray r0 = new android.util.SparseArray
            r1 = 4
            r0.<init>(r1)
            java.util.Iterator r10 = r10.iterator()
            r1 = 0
            r3 = r1
            r4 = r3
        L2a:
            boolean r5 = r10.hasNext()
            r6 = 1
            if (r5 == 0) goto L9a
            java.lang.Object r5 = r10.next()
            com.apple.android.music.playback.player.metadata.MetadataItem r5 = (com.apple.android.music.playback.player.metadata.MetadataItem) r5
            java.lang.String r7 = r5.getId()
            java.lang.String r8 = "TIT2"
            boolean r8 = r8.equals(r7)
            if (r8 == 0) goto L48
            java.lang.String r1 = r5.valueAsString()
            goto L2a
        L48:
            java.lang.String r8 = "TALB"
            boolean r8 = r8.equals(r7)
            if (r8 == 0) goto L55
            java.lang.String r3 = r5.valueAsString()
            goto L2a
        L55:
            java.lang.String r8 = "TPE1"
            boolean r8 = r8.equals(r7)
            if (r8 == 0) goto L62
            java.lang.String r4 = r5.valueAsString()
            goto L2a
        L62:
            java.lang.String r8 = "WXXX"
            boolean r7 = r8.equals(r7)
            if (r7 == 0) goto L2a
            java.lang.String r7 = r5.getInfo()
            java.lang.String r5 = r5.valueAsString()
            if (r7 == 0) goto L2a
            java.lang.String r8 = "artworkURL_"
            boolean r7 = r7.startsWith(r8)
            if (r7 == 0) goto L2a
            if (r5 == 0) goto L2a
            java.util.regex.Pattern r7 = com.apple.android.music.playback.model.HlsRadioMediaItem.IMAGE_URL_DIMENSION_PATTERN
            java.util.regex.Matcher r7 = r7.matcher(r5)
            boolean r8 = r7.find()
            if (r8 == 0) goto L2a
            java.lang.String r6 = r7.group(r6)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            int r6 = r6.intValue()
            r0.put(r6, r5)
            goto L2a
        L9a:
            java.lang.String r10 = r9.itemTitle
            if (r10 == 0) goto La4
            boolean r10 = r10.equals(r1)
            if (r10 == 0) goto Laa
        La4:
            java.lang.String r10 = r9.itemTitle
            if (r10 != 0) goto Lad
            if (r1 == 0) goto Lad
        Laa:
            r9.itemTitle = r1
            r2 = r6
        Lad:
            java.lang.String r10 = r9.itemAlbumTitle
            if (r10 == 0) goto Lb7
            boolean r10 = r10.equals(r3)
            if (r10 == 0) goto Lbd
        Lb7:
            java.lang.String r10 = r9.itemAlbumTitle
            if (r10 != 0) goto Lc0
            if (r3 == 0) goto Lc0
        Lbd:
            r9.itemAlbumTitle = r3
            r2 = r6
        Lc0:
            java.lang.String r10 = r9.itemArtistName
            if (r10 == 0) goto Lca
            boolean r10 = r10.equals(r4)
            if (r10 == 0) goto Ld0
        Lca:
            java.lang.String r10 = r9.itemArtistName
            if (r10 != 0) goto Ld3
            if (r4 == 0) goto Ld3
        Ld0:
            r9.itemArtistName = r4
            r2 = r6
        Ld3:
            android.util.SparseArray<java.lang.String> r10 = r9.itemImageUrls
            boolean r10 = sparseArrayEquals(r10, r0)
            if (r10 != 0) goto Lde
            r9.itemImageUrls = r0
            return r6
        Lde:
            return r2
    }

    @Override // com.apple.android.music.playback.model.PlayerHlsMediaItem
    public java.lang.String url() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }
}
