package com.google.android.exoplayer2.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@android.annotation.TargetApi(23)
public final class FrameworkMediaDrm implements com.google.android.exoplayer2.drm.ExoMediaDrm<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> {
    private static final java.lang.String CENC_SCHEME_MIME_TYPE = "cenc";
    public static final com.google.android.exoplayer2.drm.ExoMediaDrm.Provider<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> DEFAULT_PROVIDER = null;
    private static final java.lang.String MOCK_LA_URL = "<LA_URL>https://x</LA_URL>";
    private static final java.lang.String MOCK_LA_URL_VALUE = "https://x";
    private static final java.lang.String TAG = "FrameworkMediaDrm";
    private static final int UTF_16_BYTES_PER_CHARACTER = 2;
    private final android.media.MediaDrm mediaDrm;
    private int referenceCount;
    private final java.util.UUID uuid;

    static {
            com.google.android.exoplayer2.drm.c r0 = new com.google.android.exoplayer2.drm.c
            r0.<init>()
            com.google.android.exoplayer2.drm.FrameworkMediaDrm.DEFAULT_PROVIDER = r0
            return
    }

    private FrameworkMediaDrm(java.util.UUID r4) throws android.media.UnsupportedSchemeException {
            r3 = this;
            r3.<init>()
            com.google.android.exoplayer2.util.Assertions.checkNotNull(r4)
            java.util.UUID r0 = com.google.android.exoplayer2.C.COMMON_PSSH_UUID
            boolean r0 = r0.equals(r4)
            r1 = 1
            r0 = r0 ^ r1
            java.lang.String r2 = "Use C.CLEARKEY_UUID instead"
            com.google.android.exoplayer2.util.Assertions.checkArgument(r0, r2)
            r3.uuid = r4
            android.media.MediaDrm r0 = new android.media.MediaDrm
            java.util.UUID r2 = adjustUuid(r4)
            r0.<init>(r2)
            r3.mediaDrm = r0
            r3.referenceCount = r1
            java.util.UUID r3 = com.google.android.exoplayer2.C.WIDEVINE_UUID
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L33
            boolean r3 = needsForceWidevineL3Workaround()
            if (r3 == 0) goto L33
            forceWidevineL3(r0)
        L33:
            return
    }

    public static /* synthetic */ com.google.android.exoplayer2.drm.ExoMediaDrm a(java.util.UUID r0) {
            com.google.android.exoplayer2.drm.ExoMediaDrm r0 = lambda$static$0(r0)
            return r0
    }

    private static byte[] addLaUrlAttributeIfMissing(byte[] r8) {
            com.google.android.exoplayer2.util.ParsableByteArray r0 = new com.google.android.exoplayer2.util.ParsableByteArray
            r0.<init>(r8)
            int r1 = r0.readLittleEndianInt()
            short r2 = r0.readLittleEndianShort()
            short r3 = r0.readLittleEndianShort()
            java.lang.String r4 = "FrameworkMediaDrm"
            r5 = 1
            if (r2 != r5) goto L8b
            if (r3 == r5) goto L19
            goto L8b
        L19:
            short r5 = r0.readLittleEndianShort()
            java.lang.String r6 = "UTF-16LE"
            java.nio.charset.Charset r7 = java.nio.charset.Charset.forName(r6)
            java.lang.String r0 = r0.readString(r5, r7)
            java.lang.String r5 = "<LA_URL>"
            boolean r5 = r0.contains(r5)
            if (r5 == 0) goto L30
            return r8
        L30:
            java.lang.String r8 = "</DATA>"
            int r8 = r0.indexOf(r8)
            r5 = -1
            if (r8 != r5) goto L3e
            java.lang.String r5 = "Could not find the </DATA> tag. Skipping LA_URL workaround."
            com.google.android.exoplayer2.util.Log.w(r4, r5)
        L3e:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r5 = 0
            java.lang.String r5 = r0.substring(r5, r8)
            r4.append(r5)
            java.lang.String r5 = "<LA_URL>https://x</LA_URL>"
            r4.append(r5)
            java.lang.String r8 = r0.substring(r8)
            r4.append(r8)
            java.lang.String r8 = r4.toString()
            int r1 = r1 + 52
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r1)
            java.nio.ByteOrder r4 = java.nio.ByteOrder.LITTLE_ENDIAN
            r0.order(r4)
            r0.putInt(r1)
            short r1 = (short) r2
            r0.putShort(r1)
            short r1 = (short) r3
            r0.putShort(r1)
            int r1 = r8.length()
            int r1 = r1 * 2
            short r1 = (short) r1
            r0.putShort(r1)
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r6)
            byte[] r8 = r8.getBytes(r1)
            r0.put(r8)
            byte[] r8 = r0.array()
            return r8
        L8b:
            java.lang.String r0 = "Unexpected record count or type. Skipping LA_URL workaround."
            com.google.android.exoplayer2.util.Log.i(r4, r0)
            return r8
    }

    private static byte[] adjustRequestData(java.util.UUID r1, byte[] r2) {
            java.util.UUID r0 = com.google.android.exoplayer2.C.CLEARKEY_UUID
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto Ld
            byte[] r1 = com.google.android.exoplayer2.drm.ClearKeyUtil.adjustRequestData(r2)
            return r1
        Ld:
            return r2
    }

    private static byte[] adjustRequestInitData(java.util.UUID r3, byte[] r4) {
            java.util.UUID r0 = com.google.android.exoplayer2.C.PLAYREADY_UUID
            boolean r1 = r0.equals(r3)
            if (r1 == 0) goto L18
            byte[] r1 = com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil.parseSchemeSpecificData(r4, r3)
            if (r1 != 0) goto Lf
            goto L10
        Lf:
            r4 = r1
        L10:
            byte[] r4 = addLaUrlAttributeIfMissing(r4)
            byte[] r4 = com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil.buildPsshAtom(r0, r4)
        L18:
            int r1 = com.google.android.exoplayer2.util.Util.SDK_INT
            r2 = 21
            if (r1 >= r2) goto L26
            java.util.UUID r1 = com.google.android.exoplayer2.C.WIDEVINE_UUID
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L50
        L26:
            boolean r0 = r0.equals(r3)
            if (r0 == 0) goto L57
            java.lang.String r0 = "Amazon"
            java.lang.String r1 = com.google.android.exoplayer2.util.Util.MANUFACTURER
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L57
            java.lang.String r0 = com.google.android.exoplayer2.util.Util.MODEL
            java.lang.String r1 = "AFTB"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L50
            java.lang.String r1 = "AFTS"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L50
            java.lang.String r1 = "AFTM"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L57
        L50:
            byte[] r3 = com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil.parseSchemeSpecificData(r4, r3)
            if (r3 == 0) goto L57
            return r3
        L57:
            return r4
    }

    private static java.lang.String adjustRequestMimeType(java.util.UUID r2, java.lang.String r3) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 26
            if (r0 >= r1) goto L21
            java.util.UUID r0 = com.google.android.exoplayer2.C.CLEARKEY_UUID
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L21
            java.lang.String r2 = "video/mp4"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L1e
            java.lang.String r2 = "audio/mp4"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L21
        L1e:
            java.lang.String r2 = "cenc"
            return r2
        L21:
            return r3
    }

    private static java.util.UUID adjustUuid(java.util.UUID r2) {
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 27
            if (r0 >= r1) goto L10
            java.util.UUID r0 = com.google.android.exoplayer2.C.CLEARKEY_UUID
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L10
            java.util.UUID r2 = com.google.android.exoplayer2.C.COMMON_PSSH_UUID
        L10:
            return r2
    }

    public static /* synthetic */ void b(com.google.android.exoplayer2.drm.FrameworkMediaDrm r0, com.google.android.exoplayer2.drm.ExoMediaDrm.OnKeyStatusChangeListener r1, android.media.MediaDrm r2, byte[] r3, java.util.List r4, boolean r5) {
            r0.lambda$setOnKeyStatusChangeListener$2(r1, r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ void c(com.google.android.exoplayer2.drm.FrameworkMediaDrm r0, com.google.android.exoplayer2.drm.ExoMediaDrm.OnEventListener r1, android.media.MediaDrm r2, byte[] r3, int r4, int r5, byte[] r6) {
            r0.lambda$setOnEventListener$1(r1, r2, r3, r4, r5, r6)
            return
    }

    @android.annotation.SuppressLint({"WrongConstant"})
    private static void forceWidevineL3(android.media.MediaDrm r2) {
            java.lang.String r0 = "securityLevel"
            java.lang.String r1 = "L3"
            r2.setPropertyString(r0, r1)
            return
    }

    private static com.google.android.exoplayer2.drm.DrmInitData.SchemeData getSchemeData(java.util.UUID r8, java.util.List<com.google.android.exoplayer2.drm.DrmInitData.SchemeData> r9) {
            java.util.UUID r0 = com.google.android.exoplayer2.C.WIDEVINE_UUID
            boolean r8 = r0.equals(r8)
            r0 = 0
            if (r8 != 0) goto L10
            java.lang.Object r8 = r9.get(r0)
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r8 = (com.google.android.exoplayer2.drm.DrmInitData.SchemeData) r8
            return r8
        L10:
            int r8 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 28
            r2 = 1
            if (r8 < r1) goto L7d
            int r8 = r9.size()
            if (r8 <= r2) goto L7d
            java.lang.Object r8 = r9.get(r0)
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r8 = (com.google.android.exoplayer2.drm.DrmInitData.SchemeData) r8
            r1 = r0
            r3 = r1
        L25:
            int r4 = r9.size()
            if (r1 >= r4) goto L58
            java.lang.Object r4 = r9.get(r1)
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r4 = (com.google.android.exoplayer2.drm.DrmInitData.SchemeData) r4
            byte[] r5 = r4.data
            java.lang.Object r5 = com.google.android.exoplayer2.util.Util.castNonNull(r5)
            byte[] r5 = (byte[]) r5
            java.lang.String r6 = r4.mimeType
            java.lang.String r7 = r8.mimeType
            boolean r6 = com.google.android.exoplayer2.util.Util.areEqual(r6, r7)
            if (r6 == 0) goto L7d
            java.lang.String r4 = r4.licenseServerUrl
            java.lang.String r6 = r8.licenseServerUrl
            boolean r4 = com.google.android.exoplayer2.util.Util.areEqual(r4, r6)
            if (r4 == 0) goto L7d
            boolean r4 = com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil.isPsshAtom(r5)
            if (r4 == 0) goto L7d
            int r4 = r5.length
            int r3 = r3 + r4
            int r1 = r1 + 1
            goto L25
        L58:
            byte[] r1 = new byte[r3]
            r2 = r0
            r3 = r2
        L5c:
            int r4 = r9.size()
            if (r2 >= r4) goto L78
            java.lang.Object r4 = r9.get(r2)
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r4 = (com.google.android.exoplayer2.drm.DrmInitData.SchemeData) r4
            byte[] r4 = r4.data
            java.lang.Object r4 = com.google.android.exoplayer2.util.Util.castNonNull(r4)
            byte[] r4 = (byte[]) r4
            int r5 = r4.length
            java.lang.System.arraycopy(r4, r0, r1, r3, r5)
            int r3 = r3 + r5
            int r2 = r2 + 1
            goto L5c
        L78:
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r8 = r8.copyWithData(r1)
            return r8
        L7d:
            r8 = r0
        L7e:
            int r1 = r9.size()
            if (r8 >= r1) goto La7
            java.lang.Object r1 = r9.get(r8)
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r1 = (com.google.android.exoplayer2.drm.DrmInitData.SchemeData) r1
            byte[] r3 = r1.data
            java.lang.Object r3 = com.google.android.exoplayer2.util.Util.castNonNull(r3)
            byte[] r3 = (byte[]) r3
            int r3 = com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil.parseVersion(r3)
            int r4 = com.google.android.exoplayer2.util.Util.SDK_INT
            r5 = 23
            if (r4 >= r5) goto L9f
            if (r3 != 0) goto L9f
            goto La3
        L9f:
            if (r4 < r5) goto La4
            if (r3 != r2) goto La4
        La3:
            return r1
        La4:
            int r8 = r8 + 1
            goto L7e
        La7:
            java.lang.Object r8 = r9.get(r0)
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r8 = (com.google.android.exoplayer2.drm.DrmInitData.SchemeData) r8
            return r8
    }

    private /* synthetic */ void lambda$setOnEventListener$1(com.google.android.exoplayer2.drm.ExoMediaDrm.OnEventListener r1, android.media.MediaDrm r2, byte[] r3, int r4, int r5, byte[] r6) {
            r0 = this;
            r2 = r1
            r1 = r0
            r0 = r2
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            r0.onEvent(r1, r2, r3, r4, r5)
            return
    }

    private /* synthetic */ void lambda$setOnKeyStatusChangeListener$2(com.google.android.exoplayer2.drm.ExoMediaDrm.OnKeyStatusChangeListener r4, android.media.MediaDrm r5, byte[] r6, java.util.List r7, boolean r8) {
            r3 = this;
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r7 = r7.iterator()
        L9:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L26
            java.lang.Object r0 = r7.next()
            android.media.MediaDrm$KeyStatus r0 = (android.media.MediaDrm.KeyStatus) r0
            com.google.android.exoplayer2.drm.ExoMediaDrm$KeyStatus r1 = new com.google.android.exoplayer2.drm.ExoMediaDrm$KeyStatus
            int r2 = r0.getStatusCode()
            byte[] r0 = r0.getKeyId()
            r1.<init>(r2, r0)
            r5.add(r1)
            goto L9
        L26:
            r4.onKeyStatusChange(r3, r6, r5, r8)
            return
    }

    private static /* synthetic */ com.google.android.exoplayer2.drm.ExoMediaDrm lambda$static$0(java.util.UUID r2) {
            com.google.android.exoplayer2.drm.FrameworkMediaDrm r2 = newInstance(r2)     // Catch: com.google.android.exoplayer2.drm.UnsupportedDrmException -> L5
            return r2
        L5:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Failed to instantiate a FrameworkMediaDrm for uuid: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = "."
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            java.lang.String r0 = "FrameworkMediaDrm"
            com.google.android.exoplayer2.util.Log.e(r0, r2)
            com.google.android.exoplayer2.drm.DummyExoMediaDrm r2 = new com.google.android.exoplayer2.drm.DummyExoMediaDrm
            r2.<init>()
            return r2
    }

    private static boolean needsForceWidevineL3Workaround() {
            java.lang.String r0 = "ASUS_Z00AD"
            java.lang.String r1 = com.google.android.exoplayer2.util.Util.MODEL
            boolean r0 = r0.equals(r1)
            return r0
    }

    public static com.google.android.exoplayer2.drm.FrameworkMediaDrm newInstance(java.util.UUID r2) throws com.google.android.exoplayer2.drm.UnsupportedDrmException {
            com.google.android.exoplayer2.drm.FrameworkMediaDrm r0 = new com.google.android.exoplayer2.drm.FrameworkMediaDrm     // Catch: java.lang.Exception -> L6 android.media.UnsupportedSchemeException -> Le
            r0.<init>(r2)     // Catch: java.lang.Exception -> L6 android.media.UnsupportedSchemeException -> Le
            return r0
        L6:
            r2 = move-exception
            com.google.android.exoplayer2.drm.UnsupportedDrmException r0 = new com.google.android.exoplayer2.drm.UnsupportedDrmException
            r1 = 2
            r0.<init>(r1, r2)
            throw r0
        Le:
            r2 = move-exception
            com.google.android.exoplayer2.drm.UnsupportedDrmException r0 = new com.google.android.exoplayer2.drm.UnsupportedDrmException
            r1 = 1
            r0.<init>(r1, r2)
            throw r0
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public synchronized void acquire() {
            r2 = this;
            monitor-enter(r2)
            int r0 = r2.referenceCount     // Catch: java.lang.Throwable -> L13
            r1 = 1
            if (r0 <= 0) goto L8
            r0 = r1
            goto L9
        L8:
            r0 = 0
        L9:
            com.google.android.exoplayer2.util.Assertions.checkState(r0)     // Catch: java.lang.Throwable -> L13
            int r0 = r2.referenceCount     // Catch: java.lang.Throwable -> L13
            int r0 = r0 + r1
            r2.referenceCount = r0     // Catch: java.lang.Throwable -> L13
            monitor-exit(r2)
            return
        L13:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L13
            throw r0
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public void closeSession(byte[] r1) {
            r0 = this;
            android.media.MediaDrm r0 = r0.mediaDrm
            r0.closeSession(r1)
            return
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public /* bridge */ /* synthetic */ com.google.android.exoplayer2.drm.ExoMediaCrypto createMediaCrypto(byte[] r1) throws android.media.MediaCryptoException {
            r0 = this;
            com.google.android.exoplayer2.drm.FrameworkMediaCrypto r0 = r0.createMediaCrypto(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public com.google.android.exoplayer2.drm.FrameworkMediaCrypto createMediaCrypto(byte[] r3) throws android.media.MediaCryptoException {
            r2 = this;
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 21
            if (r0 >= r1) goto L20
            java.util.UUID r0 = com.google.android.exoplayer2.C.WIDEVINE_UUID
            java.util.UUID r1 = r2.uuid
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L20
            java.lang.String r0 = "securityLevel"
            java.lang.String r0 = r2.getPropertyString(r0)
            java.lang.String r1 = "L3"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L20
            r0 = 1
            goto L21
        L20:
            r0 = 0
        L21:
            com.google.android.exoplayer2.drm.FrameworkMediaCrypto r1 = new com.google.android.exoplayer2.drm.FrameworkMediaCrypto
            java.util.UUID r2 = r2.uuid
            java.util.UUID r2 = adjustUuid(r2)
            r1.<init>(r2, r3, r0)
            return r1
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public java.lang.Class<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> getExoMediaCryptoType() {
            r0 = this;
            java.lang.Class<com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r0 = com.google.android.exoplayer2.drm.FrameworkMediaCrypto.class
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public com.google.android.exoplayer2.drm.ExoMediaDrm.KeyRequest getKeyRequest(byte[] r7, java.util.List<com.google.android.exoplayer2.drm.DrmInitData.SchemeData> r8, int r9, java.util.HashMap<java.lang.String, java.lang.String> r10) throws android.media.NotProvisionedException {
            r6 = this;
            if (r8 == 0) goto L21
            java.util.UUID r0 = r6.uuid
            com.google.android.exoplayer2.drm.DrmInitData$SchemeData r8 = getSchemeData(r0, r8)
            java.util.UUID r0 = r6.uuid
            byte[] r1 = r8.data
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            byte[] r1 = (byte[]) r1
            byte[] r0 = adjustRequestInitData(r0, r1)
            java.util.UUID r1 = r6.uuid
            java.lang.String r2 = r8.mimeType
            java.lang.String r1 = adjustRequestMimeType(r1, r2)
            r2 = r0
            r3 = r1
            goto L24
        L21:
            r8 = 0
            r2 = r8
            r3 = r2
        L24:
            android.media.MediaDrm r0 = r6.mediaDrm
            r1 = r7
            r4 = r9
            r5 = r10
            android.media.MediaDrm$KeyRequest r7 = r0.getKeyRequest(r1, r2, r3, r4, r5)
            java.util.UUID r6 = r6.uuid
            byte[] r9 = r7.getData()
            byte[] r6 = adjustRequestData(r6, r9)
            java.lang.String r7 = r7.getDefaultUrl()
            java.lang.String r9 = "https://x"
            boolean r9 = r9.equals(r7)
            if (r9 == 0) goto L45
            java.lang.String r7 = ""
        L45:
            boolean r9 = android.text.TextUtils.isEmpty(r7)
            if (r9 == 0) goto L57
            if (r8 == 0) goto L57
            java.lang.String r9 = r8.licenseServerUrl
            boolean r9 = android.text.TextUtils.isEmpty(r9)
            if (r9 != 0) goto L57
            java.lang.String r7 = r8.licenseServerUrl
        L57:
            com.google.android.exoplayer2.drm.ExoMediaDrm$KeyRequest r8 = new com.google.android.exoplayer2.drm.ExoMediaDrm$KeyRequest
            r8.<init>(r6, r7)
            return r8
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    @android.annotation.TargetApi(28)
    public android.os.PersistableBundle getMetrics() {
            r2 = this;
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 28
            if (r0 >= r1) goto L8
            r2 = 0
            return r2
        L8:
            android.media.MediaDrm r2 = r2.mediaDrm
            android.os.PersistableBundle r2 = r2.getMetrics()
            return r2
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public byte[] getPropertyByteArray(java.lang.String r1) {
            r0 = this;
            android.media.MediaDrm r0 = r0.mediaDrm
            byte[] r0 = r0.getPropertyByteArray(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public java.lang.String getPropertyString(java.lang.String r1) {
            r0 = this;
            android.media.MediaDrm r0 = r0.mediaDrm
            java.lang.String r0 = r0.getPropertyString(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public com.google.android.exoplayer2.drm.ExoMediaDrm.ProvisionRequest getProvisionRequest() {
            r2 = this;
            android.media.MediaDrm r2 = r2.mediaDrm
            android.media.MediaDrm$ProvisionRequest r2 = r2.getProvisionRequest()
            com.google.android.exoplayer2.drm.ExoMediaDrm$ProvisionRequest r0 = new com.google.android.exoplayer2.drm.ExoMediaDrm$ProvisionRequest
            byte[] r1 = r2.getData()
            java.lang.String r2 = r2.getDefaultUrl()
            r0.<init>(r1, r2)
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public byte[] openSession() throws android.media.MediaDrmException {
            r0 = this;
            android.media.MediaDrm r0 = r0.mediaDrm
            byte[] r0 = r0.openSession()
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public byte[] provideKeyResponse(byte[] r3, byte[] r4) throws android.media.NotProvisionedException, android.media.DeniedByServerException {
            r2 = this;
            java.util.UUID r0 = com.google.android.exoplayer2.C.CLEARKEY_UUID
            java.util.UUID r1 = r2.uuid
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Le
            byte[] r4 = com.google.android.exoplayer2.drm.ClearKeyUtil.adjustResponseData(r4)
        Le:
            android.media.MediaDrm r2 = r2.mediaDrm
            byte[] r2 = r2.provideKeyResponse(r3, r4)
            return r2
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public void provideProvisionResponse(byte[] r1) throws android.media.DeniedByServerException {
            r0 = this;
            android.media.MediaDrm r0 = r0.mediaDrm
            r0.provideProvisionResponse(r1)
            return
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public java.util.Map<java.lang.String, java.lang.String> queryKeyStatus(byte[] r1) {
            r0 = this;
            android.media.MediaDrm r0 = r0.mediaDrm
            java.util.HashMap r0 = r0.queryKeyStatus(r1)
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public synchronized void release() {
            r1 = this;
            monitor-enter(r1)
            int r0 = r1.referenceCount     // Catch: java.lang.Throwable -> Lf
            int r0 = r0 + (-1)
            r1.referenceCount = r0     // Catch: java.lang.Throwable -> Lf
            if (r0 != 0) goto L11
            android.media.MediaDrm r0 = r1.mediaDrm     // Catch: java.lang.Throwable -> Lf
            r0.release()     // Catch: java.lang.Throwable -> Lf
            goto L11
        Lf:
            r0 = move-exception
            goto L13
        L11:
            monitor-exit(r1)
            return
        L13:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public void restoreKeys(byte[] r1, byte[] r2) {
            r0 = this;
            android.media.MediaDrm r0 = r0.mediaDrm
            r0.restoreKeys(r1, r2)
            return
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public void setOnEventListener(com.google.android.exoplayer2.drm.ExoMediaDrm.OnEventListener<? super com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r3) {
            r2 = this;
            android.media.MediaDrm r0 = r2.mediaDrm
            if (r3 != 0) goto L6
            r2 = 0
            goto Lc
        L6:
            com.google.android.exoplayer2.drm.d r1 = new com.google.android.exoplayer2.drm.d
            r1.<init>(r2, r3)
            r2 = r1
        Lc:
            r0.setOnEventListener(r2)
            return
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public void setOnKeyStatusChangeListener(com.google.android.exoplayer2.drm.ExoMediaDrm.OnKeyStatusChangeListener<? super com.google.android.exoplayer2.drm.FrameworkMediaCrypto> r4) {
            r3 = this;
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 23
            if (r0 < r1) goto L16
            android.media.MediaDrm r0 = r3.mediaDrm
            r1 = 0
            if (r4 != 0) goto Ld
            r2 = r1
            goto L12
        Ld:
            com.google.android.exoplayer2.drm.b r2 = new com.google.android.exoplayer2.drm.b
            r2.<init>(r3, r4)
        L12:
            r0.setOnKeyStatusChangeListener(r2, r1)
            return
        L16:
            java.lang.UnsupportedOperationException r3 = new java.lang.UnsupportedOperationException
            r3.<init>()
            throw r3
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public void setPropertyByteArray(java.lang.String r1, byte[] r2) {
            r0 = this;
            android.media.MediaDrm r0 = r0.mediaDrm
            r0.setPropertyByteArray(r1, r2)
            return
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public void setPropertyString(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            android.media.MediaDrm r0 = r0.mediaDrm
            r0.setPropertyString(r1, r2)
            return
    }
}
