package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaAssetInfo implements com.apple.android.music.playback.util.Persistable {
    private static final int CURRENT_PERSISTABLE_VERSION = 1;
    private static final byte[] DEFAULT_DRM_DATA = null;
    public static final java.lang.String FILE_EXTENSION = ".m4p";
    private static final java.lang.String PERSISTABLE_ENDPOINT_TYPE = "endpoint-type";
    private static final java.lang.String PERSISTABLE_KEY_ADAM_ID = "adam-id";
    private static final java.lang.String PERSISTABLE_KEY_DP_INFO_PREFIX = "dp-";
    private static final java.lang.String PERSISTABLE_KEY_FILE_EXTENSION = "file-extension";
    private static final java.lang.String PERSISTABLE_KEY_FILE_SIZE = "file-size";
    private static final java.lang.String PERSISTABLE_KEY_FLAVOR = "flavor";
    private static final java.lang.String PERSISTABLE_KEY_PROTECTION_TYPE = "protection-type";
    private static final java.lang.String PERSISTABLE_KEY_SINF1_PREFIX = "s1-";
    private static final java.lang.String PERSISTABLE_KEY_SINF2_PREFIX = "s2-";
    private static final java.lang.String PERSISTABLE_KEY_STORE_ID = "store-id";
    private static final java.lang.String PERSISTABLE_KEY_TYPE = "asset-type";
    private static final java.lang.String PERSISTABLE_KEY_VERSION = "version";
    private long adamId;
    private java.lang.String assetDownloadName;
    private java.lang.String checkSum;
    private java.lang.String downloadKey;
    private java.lang.String downloadUrl;
    private android.util.SparseArray<byte[]> dpInfos;
    private int endpointType;
    private java.lang.String fileExtension;
    private long fileSize;
    private java.lang.String flavor;
    private java.lang.String keyCertUrl;
    private java.lang.String keyServerProtocolType;
    private java.lang.String keyServerUrl;
    private byte[] miniSinf;
    private long periodId;
    private int protectionType;
    private android.util.SparseArray<byte[]> sinfs1;
    private android.util.SparseArray<byte[]> sinfs2;
    private long storeId;
    private com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType type;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum MediaAssetInfoType extends java.lang.Enum<com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType> {
        private static final /* synthetic */ com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType[] $VALUES = null;
        public static final com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType CACHED = null;
        public static final com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType CACHE_WITH_MINISINF = null;
        public static final com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType DOWNLOADED = null;
        public static final com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType HLS_FAST_PATH = null;
        public static final com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType HLS_SUBPLAYBACK_DISPATCH = null;
        public static final com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType PROGRESSIVE_DOWNLOAD = null;
        public static final com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType PROGRESSIVE_DOWNLOAD_WITH_MINISINF = null;
        public static final com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType UNKNOWN = null;

        private static /* synthetic */ com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType[] $values() {
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r0 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.UNKNOWN
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r1 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.DOWNLOADED
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r2 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.CACHED
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r3 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r4 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD_WITH_MINISINF
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r5 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.CACHE_WITH_MINISINF
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r6 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.HLS_FAST_PATH
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r7 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.HLS_SUBPLAYBACK_DISPATCH
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType[] r0 = new com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType[]{r0, r1, r2, r3, r4, r5, r6, r7}
                return r0
        }

        static {
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r0 = new com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType
                java.lang.String r1 = "UNKNOWN"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.UNKNOWN = r0
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r0 = new com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType
                java.lang.String r1 = "DOWNLOADED"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.DOWNLOADED = r0
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r0 = new com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType
                java.lang.String r1 = "CACHED"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.CACHED = r0
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r0 = new com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType
                java.lang.String r1 = "PROGRESSIVE_DOWNLOAD"
                r2 = 3
                r0.<init>(r1, r2)
                com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD = r0
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r0 = new com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType
                java.lang.String r1 = "PROGRESSIVE_DOWNLOAD_WITH_MINISINF"
                r2 = 4
                r0.<init>(r1, r2)
                com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD_WITH_MINISINF = r0
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r0 = new com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType
                java.lang.String r1 = "CACHE_WITH_MINISINF"
                r2 = 5
                r0.<init>(r1, r2)
                com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.CACHE_WITH_MINISINF = r0
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r0 = new com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType
                java.lang.String r1 = "HLS_FAST_PATH"
                r2 = 6
                r0.<init>(r1, r2)
                com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.HLS_FAST_PATH = r0
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r0 = new com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType
                java.lang.String r1 = "HLS_SUBPLAYBACK_DISPATCH"
                r2 = 7
                r0.<init>(r1, r2)
                com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.HLS_SUBPLAYBACK_DISPATCH = r0
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType[] r0 = $values()
                com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.$VALUES = r0
                return
        }

        private MediaAssetInfoType(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType> r0 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r1 = (com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType) r1
                return r1
        }

        public static com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType[] values() {
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType[] r0 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType[] r0 = (com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType[]) r0
                return r0
        }
    }

    static {
            r0 = 0
            byte[] r0 = new byte[r0]
            com.apple.android.music.playback.model.MediaAssetInfo.DEFAULT_DRM_DATA = r0
            return
    }

    public MediaAssetInfo() {
            r9 = this;
            r7 = 1
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r8 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.UNKNOWN
            r1 = 0
            r3 = 0
            java.lang.String r5 = "HQ"
            r6 = 0
            r0 = r9
            r0.<init>(r1, r3, r5, r6, r7, r8)
            return
    }

    public MediaAssetInfo(long r3, long r5, java.lang.String r7, int r8, int r9, com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType r10) {
            r2 = this;
            r2.<init>()
            r0 = -1
            r2.fileSize = r0
            r2.storeId = r3
            r2.adamId = r5
            r2.flavor = r7
            r2.endpointType = r8
            r2.protectionType = r9
            r2.type = r10
            java.lang.String r3 = ".m4p"
            r2.fileExtension = r3
            android.util.SparseArray r3 = new android.util.SparseArray
            r4 = 1
            r3.<init>(r4)
            r2.sinfs1 = r3
            android.util.SparseArray r3 = new android.util.SparseArray
            r3.<init>(r4)
            r2.sinfs2 = r3
            android.util.SparseArray r3 = new android.util.SparseArray
            r3.<init>(r4)
            r2.dpInfos = r3
            java.lang.String r3 = ""
            r2.keyServerUrl = r3
            r2.keyCertUrl = r3
            r2.keyServerProtocolType = r3
            byte[] r3 = com.apple.android.music.playback.model.MediaAssetInfo.DEFAULT_DRM_DATA
            r2.miniSinf = r3
            return
    }

    public void addDpInfo(int r1, byte[] r2) {
            r0 = this;
            android.util.SparseArray<byte[]> r0 = r0.dpInfos
            r0.put(r1, r2)
            return
    }

    public void addSinf(int r2, byte[] r3, byte[] r4) {
            r1 = this;
            if (r3 != 0) goto L4
            byte[] r3 = com.apple.android.music.playback.model.MediaAssetInfo.DEFAULT_DRM_DATA
        L4:
            android.util.SparseArray<byte[]> r0 = r1.sinfs1
            r0.put(r2, r3)
            if (r4 != 0) goto Ld
            byte[] r4 = com.apple.android.music.playback.model.MediaAssetInfo.DEFAULT_DRM_DATA
        Ld:
            android.util.SparseArray<byte[]> r1 = r1.sinfs2
            r1.put(r2, r4)
            return
    }

    public long getAdamId() {
            r2 = this;
            long r0 = r2.adamId
            return r0
    }

    public java.lang.String getAssetDownloadName() {
            r0 = this;
            java.lang.String r0 = r0.assetDownloadName
            return r0
    }

    public java.lang.String getCheckSum() {
            r0 = this;
            java.lang.String r0 = r0.checkSum
            return r0
    }

    public java.lang.String getDownloadKey() {
            r0 = this;
            java.lang.String r0 = r0.downloadKey
            return r0
    }

    public java.lang.String getDownloadUrl() {
            r0 = this;
            java.lang.String r0 = r0.downloadUrl
            return r0
    }

    public byte[] getDpInfo(int r2) {
            r1 = this;
            android.util.SparseArray<byte[]> r1 = r1.dpInfos
            byte[] r0 = com.apple.android.music.playback.model.MediaAssetInfo.DEFAULT_DRM_DATA
            java.lang.Object r1 = r1.get(r2, r0)
            byte[] r1 = (byte[]) r1
            return r1
    }

    public int getEndpointType() {
            r0 = this;
            int r0 = r0.endpointType
            return r0
    }

    public java.lang.String getFileExtension() {
            r0 = this;
            java.lang.String r0 = r0.fileExtension
            return r0
    }

    public long getFileSize() {
            r2 = this;
            long r0 = r2.fileSize
            return r0
    }

    public java.lang.String getFlavor() {
            r0 = this;
            java.lang.String r0 = r0.flavor
            return r0
    }

    public java.lang.String getKeyCertUrl() {
            r0 = this;
            java.lang.String r0 = r0.keyCertUrl
            return r0
    }

    public java.lang.String getKeyServerProtocolType() {
            r0 = this;
            java.lang.String r0 = r0.keyServerProtocolType
            return r0
    }

    public java.lang.String getKeyServerUrl() {
            r0 = this;
            java.lang.String r0 = r0.keyServerUrl
            return r0
    }

    public long getPeriodId() {
            r2 = this;
            long r0 = r2.periodId
            return r0
    }

    public int getProtectionType() {
            r0 = this;
            int r0 = r0.protectionType
            return r0
    }

    public byte[] getSinf1(int r3) {
            r2 = this;
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r0 = r2.type
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r1 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD_WITH_MINISINF
            if (r0 == r1) goto L16
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r1 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.CACHE_WITH_MINISINF
            if (r0 != r1) goto Lb
            goto L16
        Lb:
            android.util.SparseArray<byte[]> r2 = r2.sinfs1
            byte[] r0 = com.apple.android.music.playback.model.MediaAssetInfo.DEFAULT_DRM_DATA
            java.lang.Object r2 = r2.get(r3, r0)
            byte[] r2 = (byte[]) r2
            return r2
        L16:
            byte[] r2 = r2.miniSinf
            return r2
    }

    public byte[] getSinf2(int r3) {
            r2 = this;
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r0 = r2.type
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r1 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD_WITH_MINISINF
            if (r0 == r1) goto L16
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r1 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.CACHE_WITH_MINISINF
            if (r0 != r1) goto Lb
            goto L16
        Lb:
            android.util.SparseArray<byte[]> r2 = r2.sinfs2
            byte[] r0 = com.apple.android.music.playback.model.MediaAssetInfo.DEFAULT_DRM_DATA
            java.lang.Object r2 = r2.get(r3, r0)
            byte[] r2 = (byte[]) r2
            return r2
        L16:
            byte[] r2 = com.apple.android.music.playback.model.MediaAssetInfo.DEFAULT_DRM_DATA
            return r2
    }

    public long getStoreId() {
            r2 = this;
            long r0 = r2.storeId
            return r0
    }

    public com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType getType() {
            r0 = this;
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r0 = r0.type
            return r0
    }

    @Override // com.apple.android.music.playback.util.Persistable
    public void readFromByteArray(byte[] r2) throws java.io.IOException {
            r1 = this;
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream
            r0.<init>(r2)
            r1.readFromInputStream(r0)
            return
    }

    @Override // com.apple.android.music.playback.util.Persistable
    public void readFromInputStream(java.io.InputStream r6) throws java.io.IOException {
            r5 = this;
            com.apple.android.music.playback.util.PersistableMap r6 = com.apple.android.music.playback.util.PersistableMap.createFromInputStream(r6)
            java.lang.String r0 = "store-id"
            long r0 = r6.getLong(r0)
            r5.storeId = r0
            java.lang.String r0 = "adam-id"
            long r0 = r6.getLong(r0)
            r5.adamId = r0
            java.lang.String r0 = "endpoint-type"
            r1 = 0
            int r0 = r6.getInt(r0, r1)
            r5.endpointType = r0
            java.lang.String r0 = "protection-type"
            int r0 = r6.getInt(r0, r1)
            r5.protectionType = r0
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType[] r0 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.values()
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r1 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.UNKNOWN
            int r1 = r1.ordinal()
            java.lang.String r2 = "asset-type"
            int r1 = r6.getInt(r2, r1)
            r0 = r0[r1]
            r5.type = r0
            java.lang.String r0 = "flavor"
            java.lang.String r0 = r6.getString(r0)
            r5.flavor = r0
            java.lang.String r0 = "file-size"
            long r0 = r6.getLong(r0)
            r5.fileSize = r0
            java.lang.String r0 = "file-extension"
            java.lang.String r0 = r6.getString(r0)
            r5.fileExtension = r0
            java.util.Set r0 = r6.keySet()
            java.util.Iterator r0 = r0.iterator()
        L59:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lb8
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "s1-"
            boolean r2 = r1.startsWith(r2)
            r3 = 3
            if (r2 == 0) goto L82
            java.lang.String r2 = r1.substring(r3)
            int r2 = java.lang.Integer.parseInt(r2)
            android.util.SparseArray<byte[]> r3 = r5.sinfs1
            byte[] r4 = com.apple.android.music.playback.model.MediaAssetInfo.DEFAULT_DRM_DATA
            byte[] r1 = r6.getByteArray(r1, r4)
            r3.put(r2, r1)
            goto L59
        L82:
            java.lang.String r2 = "s2-"
            boolean r2 = r1.startsWith(r2)
            if (r2 == 0) goto L9e
            java.lang.String r2 = r1.substring(r3)
            int r2 = java.lang.Integer.parseInt(r2)
            android.util.SparseArray<byte[]> r3 = r5.sinfs2
            byte[] r4 = com.apple.android.music.playback.model.MediaAssetInfo.DEFAULT_DRM_DATA
            byte[] r1 = r6.getByteArray(r1, r4)
            r3.put(r2, r1)
            goto L59
        L9e:
            java.lang.String r2 = "dp-"
            boolean r2 = r1.startsWith(r2)
            if (r2 == 0) goto L59
            java.lang.String r2 = r1.substring(r3)
            int r2 = java.lang.Integer.parseInt(r2)
            android.util.SparseArray<byte[]> r3 = r5.dpInfos
            byte[] r1 = r6.getByteArray(r1)
            r3.put(r2, r1)
            goto L59
        Lb8:
            return
    }

    public void setAssetDownloadName(java.lang.String r1) {
            r0 = this;
            r0.assetDownloadName = r1
            return
    }

    public void setCheckSum(java.lang.String r1) {
            r0 = this;
            r0.checkSum = r1
            return
    }

    public void setDownloadKey(java.lang.String r1) {
            r0 = this;
            r0.downloadKey = r1
            return
    }

    public void setDownloadUrl(java.lang.String r1) {
            r0 = this;
            r0.downloadUrl = r1
            return
    }

    public void setEndpointType(int r1) {
            r0 = this;
            r0.endpointType = r1
            return
    }

    public void setFileExtension(java.lang.String r1) {
            r0 = this;
            r0.fileExtension = r1
            return
    }

    public void setFileSize(long r3) {
            r2 = this;
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L8
            r2.fileSize = r3
        L8:
            return
    }

    public void setKeyCertUrl(java.lang.String r1) {
            r0 = this;
            r0.keyCertUrl = r1
            return
    }

    public void setKeyServerProtocolType(java.lang.String r1) {
            r0 = this;
            r0.keyServerProtocolType = r1
            return
    }

    public void setKeyServerUrl(java.lang.String r1) {
            r0 = this;
            r0.keyServerUrl = r1
            return
    }

    public void setMiniSinf(byte[] r1) {
            r0 = this;
            if (r1 != 0) goto L7
            byte[] r1 = com.apple.android.music.playback.model.MediaAssetInfo.DEFAULT_DRM_DATA
            r0.miniSinf = r1
            return
        L7:
            r0.miniSinf = r1
            return
    }

    public void setPeriodId(long r1) {
            r0 = this;
            r0.periodId = r1
            return
    }

    public void setProtectionType(int r1) {
            r0 = this;
            r0.protectionType = r1
            return
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "MediaAssetInfo(storeId="
            r0.<init>(r1)
            long r1 = r3.storeId
            r0.append(r1)
            java.lang.String r1 = ", adamId="
            r0.append(r1)
            long r1 = r3.adamId
            r0.append(r1)
            java.lang.String r1 = ", flavor="
            r0.append(r1)
            java.lang.String r1 = r3.flavor
            r0.append(r1)
            java.lang.String r1 = ", endpointType="
            r0.append(r1)
            int r1 = r3.endpointType
            r0.append(r1)
            java.lang.String r1 = ", protectionType="
            r0.append(r1)
            int r1 = r3.protectionType
            r0.append(r1)
            java.lang.String r1 = ", type="
            r0.append(r1)
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r3 = r3.type
            r0.append(r3)
            java.lang.String r3 = ")"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }

    @Override // com.apple.android.music.playback.util.Persistable
    public byte[] writeToByteArray() throws java.io.IOException {
            r1 = this;
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            r1.writeToOutputStream(r0)
            byte[] r1 = r0.toByteArray()
            return r1
    }

    @Override // com.apple.android.music.playback.util.Persistable
    public void writeToOutputStream(java.io.OutputStream r9) throws java.io.IOException {
            r8 = this;
            com.apple.android.music.playback.util.PersistableMap r0 = new com.apple.android.music.playback.util.PersistableMap
            r1 = 8
            r0.<init>(r1)
            java.lang.String r1 = "version"
            r2 = 1
            r0.putInt(r1, r2)
            java.lang.String r1 = "store-id"
            long r2 = r8.storeId
            r0.putLong(r1, r2)
            java.lang.String r1 = "adam-id"
            long r2 = r8.adamId
            r0.putLong(r1, r2)
            java.lang.String r1 = "endpoint-type"
            int r2 = r8.endpointType
            r0.putInt(r1, r2)
            java.lang.String r1 = "protection-type"
            int r2 = r8.protectionType
            r0.putInt(r1, r2)
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r1 = r8.type
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r2 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.PROGRESSIVE_DOWNLOAD
            if (r1 != r2) goto L31
            com.apple.android.music.playback.model.MediaAssetInfo$MediaAssetInfoType r1 = com.apple.android.music.playback.model.MediaAssetInfo.MediaAssetInfoType.CACHED
        L31:
            int r1 = r1.ordinal()
            java.lang.String r2 = "asset-type"
            r0.putInt(r2, r1)
            java.lang.String r1 = "flavor"
            java.lang.String r2 = r8.flavor
            r0.putString(r1, r2)
            java.lang.String r1 = "file-size"
            long r2 = r8.fileSize
            r0.putLong(r1, r2)
            java.lang.String r1 = "file-extension"
            java.lang.String r2 = r8.fileExtension
            r0.putString(r1, r2)
            android.util.SparseArray<byte[]> r1 = r8.sinfs1
            int r1 = r1.size()
            r2 = 0
            r3 = r2
        L57:
            if (r3 >= r1) goto L7b
            android.util.SparseArray<byte[]> r4 = r8.sinfs1
            int r4 = r4.keyAt(r3)
            android.util.SparseArray<byte[]> r5 = r8.sinfs1
            java.lang.Object r5 = r5.valueAt(r3)
            byte[] r5 = (byte[]) r5
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "s1-"
            r6.<init>(r7)
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r0.putByteArray(r4, r5)
            int r3 = r3 + 1
            goto L57
        L7b:
            android.util.SparseArray<byte[]> r1 = r8.sinfs1
            int r1 = r1.size()
            r3 = r2
        L82:
            if (r3 >= r1) goto La6
            android.util.SparseArray<byte[]> r4 = r8.sinfs2
            int r4 = r4.keyAt(r3)
            android.util.SparseArray<byte[]> r5 = r8.sinfs2
            java.lang.Object r5 = r5.valueAt(r3)
            byte[] r5 = (byte[]) r5
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "s2-"
            r6.<init>(r7)
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r0.putByteArray(r4, r5)
            int r3 = r3 + 1
            goto L82
        La6:
            android.util.SparseArray<byte[]> r1 = r8.dpInfos
            int r1 = r1.size()
        Lac:
            if (r2 >= r1) goto Ld0
            android.util.SparseArray<byte[]> r3 = r8.dpInfos
            int r3 = r3.keyAt(r2)
            android.util.SparseArray<byte[]> r4 = r8.dpInfos
            java.lang.Object r4 = r4.valueAt(r2)
            byte[] r4 = (byte[]) r4
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "dp-"
            r5.<init>(r6)
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            r0.putByteArray(r3, r4)
            int r2 = r2 + 1
            goto Lac
        Ld0:
            com.apple.android.music.playback.util.PersistableMap.writeToOutputStream(r0, r9)
            return
    }
}
