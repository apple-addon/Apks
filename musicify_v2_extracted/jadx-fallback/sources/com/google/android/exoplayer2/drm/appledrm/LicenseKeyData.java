package com.google.android.exoplayer2.drm.appledrm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001a\b\u0087\b\u0018\u0000 _2\u00020\u0001:\u0002_`Bu\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0012\u0010\u0013B£\u0001\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0016\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\n\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0012\u0010\u001aJ\r\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001cJ\u0015\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J-\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\f¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0002H\u0016¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b,\u0010+J\u0010\u0010-\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b-\u0010+J\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010+J\u0010\u0010/\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b/\u0010+J\u0010\u00100\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b0\u0010+J\u0010\u00101\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b1\u0010+J\u0010\u00102\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b2\u0010+J\u0010\u00103\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b3\u0010\u001cJ\u0010\u00104\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b6\u00105J\u0010\u00107\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b7\u00105J\u0010\u00108\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b8\u00105J\u0012\u00109\u001a\u0004\u0018\u00010\u0000HÆ\u0003¢\u0006\u0004\b9\u0010:J\u0094\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0000HÆ\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b=\u0010>J\u001a\u0010@\u001a\u00020\n2\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b@\u0010AJ'\u0010J\u001a\u00020G2\u0006\u0010B\u001a\u00020\u00002\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020EH\u0001¢\u0006\u0004\bH\u0010IR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010K\u001a\u0004\bL\u0010+R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010K\u001a\u0004\bM\u0010+R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010K\u001a\u0004\bN\u0010+R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010K\u001a\u0004\bO\u0010+R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010K\u001a\u0004\bP\u0010+R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010K\u001a\u0004\bQ\u0010+R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010K\u001a\u0004\bR\u0010+R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010S\u001a\u0004\b\u000b\u0010\u001cR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010T\u001a\u0004\bU\u00105R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010T\u001a\u0004\bV\u00105R\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000f\u0010T\u001a\u0004\bW\u00105R\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010T\u001a\u0004\bX\u00105R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0011\u0010Y\u001a\u0004\bZ\u0010:R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010[R\"\u0010\u0017\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010S\u001a\u0004\b\\\u0010\u001c\"\u0004\b]\u0010^¨\u0006a"}, d2 = {"Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "", "", "assetId", "serverUrl", "keyUri", "key", "keyServerProtocol", "keyFormatVersion", "certificateUrl", "", "isOffline", "", "renewAfterInSecs", "creationTimeInMillis", "expiryTimeInMillis", "sourceReleasedTimeMillis", "previousLicenseKeyData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V", "", "seen0", "MAX_LICENSE_DURATION_TO_RENEW_MILLIS", "usedForRendering", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;IZLfk/k0;)V", "requiresRefresh", "()Z", "isUpForDailyUpdate", "", "timeInHrs", "isSourceReleasedTimeAfterHrs", "(D)Z", "decryptionKey", "copyWithNewDecryptionKey", "(Ljava/lang/String;JJJ)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "copyWithPreviousLicenseKeyData", "(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "sourceReleaseTimeInMillis", "copyWithSourceReleaseTime", "(J)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "toString", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "()J", "component10", "component11", "component12", "component13", "()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$ExoPlayerCore_release", "(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getAssetId", "getServerUrl", "getKeyUri", "getKey", "getKeyServerProtocol", "getKeyFormatVersion", "getCertificateUrl", "Z", "J", "getRenewAfterInSecs", "getCreationTimeInMillis", "getExpiryTimeInMillis", "getSourceReleasedTimeMillis", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "getPreviousLicenseKeyData", "I", "getUsedForRendering", "setUsedForRendering", "(Z)V", "Companion", "$serializer", "ExoPlayerCore_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class LicenseKeyData {
    public static final com.google.android.exoplayer2.drm.appledrm.LicenseKeyData.Companion Companion = null;
    public static final java.lang.String DEFAULT_SHARED_LICENSE_KEY_URI = "skd://itunes.apple.com/P000000000/s1/e1";
    private static final com.google.android.exoplayer2.drm.appledrm.LicenseKeyData EMPTY_LICENSE_KEY_DATA = null;
    private final int MAX_LICENSE_DURATION_TO_RENEW_MILLIS;
    private final java.lang.String assetId;
    private final java.lang.String certificateUrl;
    private final long creationTimeInMillis;
    private final long expiryTimeInMillis;
    private final boolean isOffline;
    private final java.lang.String key;
    private final java.lang.String keyFormatVersion;
    private final java.lang.String keyServerProtocol;
    private final java.lang.String keyUri;
    private final com.google.android.exoplayer2.drm.appledrm.LicenseKeyData previousLicenseKeyData;
    private final long renewAfterInSecs;
    private final java.lang.String serverUrl;
    private final long sourceReleasedTimeMillis;
    private volatile boolean usedForRendering;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "serializer", "()Lbk/c;", "EMPTY_LICENSE_KEY_DATA", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "getEMPTY_LICENSE_KEY_DATA", "()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "", "DEFAULT_SHARED_LICENSE_KEY_URI", "Ljava/lang/String;", "ExoPlayerCore_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.google.android.exoplayer2.drm.appledrm.LicenseKeyData getEMPTY_LICENSE_KEY_DATA() {
                r0 = this;
                com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = com.google.android.exoplayer2.drm.appledrm.LicenseKeyData.access$getEMPTY_LICENSE_KEY_DATA$cp()
                return r0
        }

        public final p044bk.c<com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> serializer() {
                r0 = this;
                com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$$serializer r0 = com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$Companion r0 = new com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$Companion
            r1 = 0
            r0.<init>(r1)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData.Companion = r0
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2 = new com.google.android.exoplayer2.drm.appledrm.LicenseKeyData
            r20 = 6144(0x1800, float:8.61E-42)
            r21 = 0
            java.lang.String r3 = ""
            java.lang.String r4 = ""
            java.lang.String r5 = ""
            java.lang.String r6 = ""
            java.lang.String r7 = ""
            java.lang.String r8 = ""
            java.lang.String r9 = ""
            r10 = 0
            r11 = 0
            r13 = 0
            r15 = 0
            r17 = 0
            r19 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r15, r17, r19, r20, r21)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData.EMPTY_LICENSE_KEY_DATA = r2
            return
    }

    public /* synthetic */ LicenseKeyData(int r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, boolean r12, long r13, long r15, long r17, long r19, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r21, int r22, boolean r23, fk.k0 r24) {
            r3 = this;
            r0 = r4 & 2047(0x7ff, float:2.868E-42)
            r1 = 0
            r2 = 2047(0x7ff, float:2.868E-42)
            if (r2 != r0) goto L52
            r3.<init>()
            r3.assetId = r5
            r3.serverUrl = r6
            r3.keyUri = r7
            r3.key = r8
            r3.keyServerProtocol = r9
            r3.keyFormatVersion = r10
            r3.certificateUrl = r11
            r3.isOffline = r12
            r3.renewAfterInSecs = r13
            r5 = r15
            r3.creationTimeInMillis = r5
            r5 = r17
            r3.expiryTimeInMillis = r5
            r5 = r4 & 2048(0x800, float:2.87E-42)
            if (r5 != 0) goto L2c
            r5 = 0
        L29:
            r3.sourceReleasedTimeMillis = r5
            goto L2f
        L2c:
            r5 = r19
            goto L29
        L2f:
            r5 = r4 & 4096(0x1000, float:5.74E-42)
            if (r5 != 0) goto L36
            r3.previousLicenseKeyData = r1
            goto L3a
        L36:
            r5 = r21
            r3.previousLicenseKeyData = r5
        L3a:
            r5 = r4 & 8192(0x2000, float:1.148E-41)
            if (r5 != 0) goto L44
            r5 = 60000(0xea60, float:8.4078E-41)
        L41:
            r3.MAX_LICENSE_DURATION_TO_RENEW_MILLIS = r5
            goto L47
        L44:
            r5 = r22
            goto L41
        L47:
            r4 = r4 & 16384(0x4000, float:2.2959E-41)
            if (r4 != 0) goto L4f
            r4 = 1
        L4c:
            r3.usedForRendering = r4
            return
        L4f:
            r4 = r23
            goto L4c
        L52:
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$$serializer r3 = com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$$serializer.INSTANCE
            dk.e r3 = r3.getDescriptor()
            Ji.e.h(r4, r2, r3)
            throw r1
    }

    public LicenseKeyData(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, boolean r9, long r10, long r12, long r14, long r16, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r18) {
            r1 = this;
            java.lang.String r0 = "assetId"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "serverUrl"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "keyUri"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "keyServerProtocol"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "keyFormatVersion"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "certificateUrl"
            kotlin.jvm.internal.l.g(r8, r0)
            r1.<init>()
            r1.assetId = r2
            r1.serverUrl = r3
            r1.keyUri = r4
            r1.key = r5
            r1.keyServerProtocol = r6
            r1.keyFormatVersion = r7
            r1.certificateUrl = r8
            r1.isOffline = r9
            r1.renewAfterInSecs = r10
            r1.creationTimeInMillis = r12
            r1.expiryTimeInMillis = r14
            r2 = r16
            r1.sourceReleasedTimeMillis = r2
            r2 = r18
            r1.previousLicenseKeyData = r2
            r2 = 60000(0xea60, float:8.4078E-41)
            r1.MAX_LICENSE_DURATION_TO_RENEW_MILLIS = r2
            r2 = 1
            r1.usedForRendering = r2
            return
    }

    public /* synthetic */ LicenseKeyData(java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, boolean r29, long r30, long r32, long r34, long r36, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r38, int r39, kotlin.jvm.internal.C5263g r40) {
            r21 = this;
            r0 = r39
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto Lb
            r1 = 0
            r18 = r1
            goto Ld
        Lb:
            r18 = r36
        Ld:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L2d
            r0 = 0
            r20 = r0
        L14:
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            r8 = r26
            r9 = r27
            r10 = r28
            r11 = r29
            r12 = r30
            r14 = r32
            r16 = r34
            goto L30
        L2d:
            r20 = r38
            goto L14
        L30:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r16, r18, r20)
            return
    }

    public static final /* synthetic */ com.google.android.exoplayer2.drm.appledrm.LicenseKeyData access$getEMPTY_LICENSE_KEY_DATA$cp() {
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = com.google.android.exoplayer2.drm.appledrm.LicenseKeyData.EMPTY_LICENSE_KEY_DATA
            return r0
    }

    public static /* synthetic */ com.google.android.exoplayer2.drm.appledrm.LicenseKeyData copy$default(com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, boolean r24, long r25, long r27, long r29, long r31, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r33, int r34, java.lang.Object r35) {
            r0 = r16
            r1 = r34
            r2 = r1 & 1
            if (r2 == 0) goto Lb
            java.lang.String r2 = r0.assetId
            goto Ld
        Lb:
            r2 = r17
        Ld:
            r3 = r1 & 2
            if (r3 == 0) goto L14
            java.lang.String r3 = r0.serverUrl
            goto L16
        L14:
            r3 = r18
        L16:
            r4 = r1 & 4
            if (r4 == 0) goto L1d
            java.lang.String r4 = r0.keyUri
            goto L1f
        L1d:
            r4 = r19
        L1f:
            r5 = r1 & 8
            if (r5 == 0) goto L26
            java.lang.String r5 = r0.key
            goto L28
        L26:
            r5 = r20
        L28:
            r6 = r1 & 16
            if (r6 == 0) goto L2f
            java.lang.String r6 = r0.keyServerProtocol
            goto L31
        L2f:
            r6 = r21
        L31:
            r7 = r1 & 32
            if (r7 == 0) goto L38
            java.lang.String r7 = r0.keyFormatVersion
            goto L3a
        L38:
            r7 = r22
        L3a:
            r8 = r1 & 64
            if (r8 == 0) goto L41
            java.lang.String r8 = r0.certificateUrl
            goto L43
        L41:
            r8 = r23
        L43:
            r9 = r1 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L4a
            boolean r9 = r0.isOffline
            goto L4c
        L4a:
            r9 = r24
        L4c:
            r10 = r1 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L53
            long r10 = r0.renewAfterInSecs
            goto L55
        L53:
            r10 = r25
        L55:
            r12 = r1 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto L5c
            long r12 = r0.creationTimeInMillis
            goto L5e
        L5c:
            r12 = r27
        L5e:
            r14 = r1 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L65
            long r14 = r0.expiryTimeInMillis
            goto L67
        L65:
            r14 = r29
        L67:
            r17 = r2
            r2 = r1 & 2048(0x800, float:2.87E-42)
            r18 = r3
            if (r2 == 0) goto L72
            long r2 = r0.sourceReleasedTimeMillis
            goto L74
        L72:
            r2 = r31
        L74:
            r1 = r1 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L97
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r1 = r0.previousLicenseKeyData
            r34 = r1
        L7c:
            r19 = r18
            r32 = r2
            r20 = r4
            r21 = r5
            r22 = r6
            r23 = r7
            r24 = r8
            r25 = r9
            r26 = r10
            r28 = r12
            r30 = r14
            r18 = r17
            r17 = r0
            goto L9a
        L97:
            r34 = r33
            goto L7c
        L9a:
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r17.copy(r18, r19, r20, r21, r22, r23, r24, r25, r26, r28, r30, r32, r34)
            return r0
    }

    public static final /* synthetic */ void write$Self$ExoPlayerCore_release(com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r6, ek.b r7, p088dk.e r8) {
            java.lang.String r0 = r6.assetId
            r1 = 0
            r7.w0(r8, r1, r0)
            java.lang.String r0 = r6.serverUrl
            r1 = 1
            r7.w0(r8, r1, r0)
            r0 = 2
            java.lang.String r2 = r6.keyUri
            r7.w0(r8, r0, r2)
            r0 = 3
            java.lang.String r2 = r6.key
            r7.w0(r8, r0, r2)
            r0 = 4
            java.lang.String r2 = r6.keyServerProtocol
            r7.w0(r8, r0, r2)
            r0 = 5
            java.lang.String r2 = r6.keyFormatVersion
            r7.w0(r8, r0, r2)
            r0 = 6
            java.lang.String r2 = r6.certificateUrl
            r7.w0(r8, r0, r2)
            r0 = 7
            boolean r2 = r6.isOffline
            r7.y(r8, r0, r2)
            r0 = 8
            long r2 = r6.renewAfterInSecs
            r7.S(r8, r0, r2)
            r0 = 9
            long r2 = r6.creationTimeInMillis
            r7.S(r8, r0, r2)
            r0 = 10
            long r2 = r6.expiryTimeInMillis
            r7.S(r8, r0, r2)
            boolean r0 = r7.u0(r8)
            if (r0 == 0) goto L4c
            goto L54
        L4c:
            long r2 = r6.sourceReleasedTimeMillis
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L5b
        L54:
            long r2 = r6.sourceReleasedTimeMillis
            r0 = 11
            r7.S(r8, r0, r2)
        L5b:
            boolean r0 = r7.u0(r8)
            if (r0 == 0) goto L62
            goto L66
        L62:
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r6.previousLicenseKeyData
            if (r0 == 0) goto L6f
        L66:
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$$serializer r0 = com.google.android.exoplayer2.drm.appledrm.LicenseKeyData$$serializer.INSTANCE
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2 = r6.previousLicenseKeyData
            r3 = 12
            r7.Z(r8, r3, r0, r2)
        L6f:
            boolean r0 = r7.u0(r8)
            if (r0 == 0) goto L76
            goto L7d
        L76:
            int r0 = r6.MAX_LICENSE_DURATION_TO_RENEW_MILLIS
            r2 = 60000(0xea60, float:8.4078E-41)
            if (r0 == r2) goto L84
        L7d:
            int r0 = r6.MAX_LICENSE_DURATION_TO_RENEW_MILLIS
            r2 = 13
            r7.Y(r2, r0, r8)
        L84:
            boolean r0 = r7.u0(r8)
            if (r0 == 0) goto L8b
            goto L8f
        L8b:
            boolean r0 = r6.usedForRendering
            if (r0 == r1) goto L96
        L8f:
            boolean r6 = r6.usedForRendering
            r0 = 14
            r7.y(r8, r0, r6)
        L96:
            return
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.assetId
            return r0
    }

    public final long component10() {
            r2 = this;
            long r0 = r2.creationTimeInMillis
            return r0
    }

    public final long component11() {
            r2 = this;
            long r0 = r2.expiryTimeInMillis
            return r0
    }

    public final long component12() {
            r2 = this;
            long r0 = r2.sourceReleasedTimeMillis
            return r0
    }

    public final com.google.android.exoplayer2.drm.appledrm.LicenseKeyData component13() {
            r0 = this;
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r0.previousLicenseKeyData
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.serverUrl
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.keyUri
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.key
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.keyServerProtocol
            return r0
    }

    public final java.lang.String component6() {
            r0 = this;
            java.lang.String r0 = r0.keyFormatVersion
            return r0
    }

    public final java.lang.String component7() {
            r0 = this;
            java.lang.String r0 = r0.certificateUrl
            return r0
    }

    public final boolean component8() {
            r0 = this;
            boolean r0 = r0.isOffline
            return r0
    }

    public final long component9() {
            r2 = this;
            long r0 = r2.renewAfterInSecs
            return r0
    }

    public final com.google.android.exoplayer2.drm.appledrm.LicenseKeyData copy(java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, boolean r27, long r28, long r30, long r32, long r34, com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r36) {
            r19 = this;
            java.lang.String r0 = "assetId"
            r2 = r20
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "serverUrl"
            r3 = r21
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "keyUri"
            r4 = r22
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "key"
            r5 = r23
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "keyServerProtocol"
            r6 = r24
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "keyFormatVersion"
            r7 = r25
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "certificateUrl"
            r8 = r26
            kotlin.jvm.internal.l.g(r8, r0)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r1 = new com.google.android.exoplayer2.drm.appledrm.LicenseKeyData
            r9 = r27
            r10 = r28
            r12 = r30
            r14 = r32
            r16 = r34
            r18 = r36
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r14, r16, r18)
            return r1
    }

    public final com.google.android.exoplayer2.drm.appledrm.LicenseKeyData copyWithNewDecryptionKey(java.lang.String r20, long r21, long r23, long r25) {
            r19 = this;
            r1 = r19
            java.lang.String r0 = "decryptionKey"
            r5 = r20
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r2 = r1.assetId
            java.lang.String r3 = r1.serverUrl
            java.lang.String r4 = r1.keyUri
            java.lang.String r6 = r1.keyServerProtocol
            java.lang.String r7 = r1.keyFormatVersion
            java.lang.String r8 = r1.certificateUrl
            boolean r9 = r1.isOffline
            long r10 = r1.sourceReleasedTimeMillis
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r1.previousLicenseKeyData
            r12 = r23
            r14 = r25
            r18 = r0
            r16 = r10
            r10 = r21
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r1.copy(r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r14, r16, r18)
            return r0
    }

    public final com.google.android.exoplayer2.drm.appledrm.LicenseKeyData copyWithPreviousLicenseKeyData(com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r22) {
            r21 = this;
            r1 = r21
            java.lang.String r2 = r1.assetId
            java.lang.String r3 = r1.serverUrl
            java.lang.String r4 = r1.keyUri
            java.lang.String r5 = r1.key
            java.lang.String r6 = r1.keyServerProtocol
            java.lang.String r7 = r1.keyFormatVersion
            java.lang.String r8 = r1.certificateUrl
            boolean r9 = r1.isOffline
            long r10 = r1.renewAfterInSecs
            long r12 = r1.creationTimeInMillis
            long r14 = r1.expiryTimeInMillis
            r0 = r2
            r16 = r3
            long r2 = r1.sourceReleasedTimeMillis
            r19 = r2
            r3 = r16
            r16 = r19
            r18 = r22
            r2 = r0
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r1.copy(r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r14, r16, r18)
            return r0
    }

    public final com.google.android.exoplayer2.drm.appledrm.LicenseKeyData copyWithSourceReleaseTime(long r20) {
            r19 = this;
            r1 = r19
            java.lang.String r2 = r1.assetId
            java.lang.String r3 = r1.serverUrl
            java.lang.String r4 = r1.keyUri
            java.lang.String r5 = r1.key
            java.lang.String r6 = r1.keyServerProtocol
            java.lang.String r7 = r1.keyFormatVersion
            java.lang.String r8 = r1.certificateUrl
            boolean r9 = r1.isOffline
            long r10 = r1.renewAfterInSecs
            long r12 = r1.creationTimeInMillis
            long r14 = r1.expiryTimeInMillis
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r1.previousLicenseKeyData
            r16 = r20
            r18 = r0
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r1.copy(r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r14, r16, r18)
            return r0
    }

    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof com.google.android.exoplayer2.drm.appledrm.LicenseKeyData
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r8 = (com.google.android.exoplayer2.drm.appledrm.LicenseKeyData) r8
            java.lang.String r1 = r7.assetId
            java.lang.String r3 = r8.assetId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r7.serverUrl
            java.lang.String r3 = r8.serverUrl
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r7.keyUri
            java.lang.String r3 = r8.keyUri
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r7.key
            java.lang.String r3 = r8.key
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.String r1 = r7.keyServerProtocol
            java.lang.String r3 = r8.keyServerProtocol
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.String r1 = r7.keyFormatVersion
            java.lang.String r3 = r8.keyFormatVersion
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            java.lang.String r1 = r7.certificateUrl
            java.lang.String r3 = r8.certificateUrl
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            boolean r1 = r7.isOffline
            boolean r3 = r8.isOffline
            if (r1 == r3) goto L60
            return r2
        L60:
            long r3 = r7.renewAfterInSecs
            long r5 = r8.renewAfterInSecs
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L69
            return r2
        L69:
            long r3 = r7.creationTimeInMillis
            long r5 = r8.creationTimeInMillis
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L72
            return r2
        L72:
            long r3 = r7.expiryTimeInMillis
            long r5 = r8.expiryTimeInMillis
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L7b
            return r2
        L7b:
            long r3 = r7.sourceReleasedTimeMillis
            long r5 = r8.sourceReleasedTimeMillis
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 == 0) goto L84
            return r2
        L84:
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r7 = r7.previousLicenseKeyData
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r8 = r8.previousLicenseKeyData
            boolean r7 = kotlin.jvm.internal.l.c(r7, r8)
            if (r7 != 0) goto L8f
            return r2
        L8f:
            return r0
    }

    public final java.lang.String getAssetId() {
            r0 = this;
            java.lang.String r0 = r0.assetId
            return r0
    }

    public final java.lang.String getCertificateUrl() {
            r0 = this;
            java.lang.String r0 = r0.certificateUrl
            return r0
    }

    public final long getCreationTimeInMillis() {
            r2 = this;
            long r0 = r2.creationTimeInMillis
            return r0
    }

    public final long getExpiryTimeInMillis() {
            r2 = this;
            long r0 = r2.expiryTimeInMillis
            return r0
    }

    public final java.lang.String getKey() {
            r0 = this;
            java.lang.String r0 = r0.key
            return r0
    }

    public final java.lang.String getKeyFormatVersion() {
            r0 = this;
            java.lang.String r0 = r0.keyFormatVersion
            return r0
    }

    public final java.lang.String getKeyServerProtocol() {
            r0 = this;
            java.lang.String r0 = r0.keyServerProtocol
            return r0
    }

    public final java.lang.String getKeyUri() {
            r0 = this;
            java.lang.String r0 = r0.keyUri
            return r0
    }

    public final com.google.android.exoplayer2.drm.appledrm.LicenseKeyData getPreviousLicenseKeyData() {
            r0 = this;
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r0.previousLicenseKeyData
            return r0
    }

    public final long getRenewAfterInSecs() {
            r2 = this;
            long r0 = r2.renewAfterInSecs
            return r0
    }

    public final java.lang.String getServerUrl() {
            r0 = this;
            java.lang.String r0 = r0.serverUrl
            return r0
    }

    public final long getSourceReleasedTimeMillis() {
            r2 = this;
            long r0 = r2.sourceReleasedTimeMillis
            return r0
    }

    public final boolean getUsedForRendering() {
            r0 = this;
            boolean r0 = r0.usedForRendering
            return r0
    }

    public int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.assetId
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r4.serverUrl
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r4.keyUri
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r4.key
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r4.keyServerProtocol
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r4.keyFormatVersion
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r4.certificateUrl
            int r0 = J3.C.a(r0, r1, r2)
            boolean r2 = r4.isOffline
            int r0 = F9.j.b(r0, r1, r2)
            long r2 = r4.renewAfterInSecs
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.creationTimeInMillis
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.expiryTimeInMillis
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.sourceReleasedTimeMillis
            int r0 = F9.h.b(r0, r1, r2)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r4 = r4.previousLicenseKeyData
            if (r4 != 0) goto L51
            r4 = 0
            goto L55
        L51:
            int r4 = r4.hashCode()
        L55:
            int r0 = r0 + r4
            return r0
    }

    public final boolean isOffline() {
            r0 = this;
            boolean r0 = r0.isOffline
            return r0
    }

    public final boolean isSourceReleasedTimeAfterHrs(double r7) {
            r6 = this;
            long r0 = r6.sourceReleasedTimeMillis
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L20
            long r0 = java.lang.System.currentTimeMillis()
            double r0 = (double) r0
            long r2 = r6.sourceReleasedTimeMillis
            double r2 = (double) r2
            r6 = 60
            double r4 = (double) r6
            double r7 = r7 * r4
            double r7 = r7 * r4
            r6 = 1000(0x3e8, float:1.401E-42)
            double r4 = (double) r6
            double r7 = r7 * r4
            double r7 = r7 + r2
            int r6 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r6 <= 0) goto L20
            r6 = 1
            return r6
        L20:
            r6 = 0
            return r6
    }

    public final boolean isUpForDailyUpdate() {
            r6 = this;
            boolean r0 = r6.isOffline
            if (r0 == 0) goto L15
            long r0 = java.lang.System.currentTimeMillis()
            long r2 = r6.creationTimeInMillis
            r6 = 86400000(0x5265c00, float:7.82218E-36)
            long r4 = (long) r6
            long r2 = r2 + r4
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 <= 0) goto L15
            r6 = 1
            return r6
        L15:
            r6 = 0
            return r6
    }

    public final boolean requiresRefresh() {
            r8 = this;
            boolean r0 = r8.isOffline
            r1 = 0
            if (r0 == 0) goto L10
            java.lang.String r0 = r8.keyUri
            java.lang.String r2 = "skd://itunes.apple.com/P000000000/s1/e1"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
            if (r0 != 0) goto L10
            return r1
        L10:
            java.lang.String r0 = r8.key
            int r0 = r0.length()
            if (r0 <= 0) goto L28
            long r2 = java.lang.System.currentTimeMillis()
            long r4 = r8.expiryTimeInMillis
            int r8 = r8.MAX_LICENSE_DURATION_TO_RENEW_MILLIS
            long r6 = (long) r8
            long r4 = r4 - r6
            int r8 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r8 <= 0) goto L28
            r8 = 1
            return r8
        L28:
            return r1
    }

    public final void setUsedForRendering(boolean r1) {
            r0 = this;
            r0.usedForRendering = r1
            return
    }

    public java.lang.String toString() {
            r16 = this;
            r0 = r16
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "LicenseKeyData(assetId="
            r1.<init>(r2)
            java.lang.String r2 = r0.assetId
            r1.append(r2)
            java.lang.String r2 = ", serverUrl="
            r1.append(r2)
            java.lang.String r3 = r0.serverUrl
            r1.append(r3)
            java.lang.String r3 = ", keyUri="
            r1.append(r3)
            java.lang.String r4 = r0.keyUri
            r1.append(r4)
            java.lang.String r4 = ", keyHash="
            r1.append(r4)
            java.lang.String r5 = r0.key
            int r5 = r5.hashCode()
            r1.append(r5)
            java.lang.String r5 = ", keyServerProtocol="
            r1.append(r5)
            java.lang.String r6 = r0.keyServerProtocol
            r1.append(r6)
            java.lang.String r6 = ", keyFormatVersion="
            r1.append(r6)
            java.lang.String r7 = r0.keyFormatVersion
            r1.append(r7)
            java.lang.String r7 = ", certificateUrl="
            r1.append(r7)
            java.lang.String r8 = r0.certificateUrl
            r1.append(r8)
            java.lang.String r8 = ", isOffline="
            r1.append(r8)
            boolean r9 = r0.isOffline
            r1.append(r9)
            java.lang.String r9 = ", renewAfterInSecs="
            r1.append(r9)
            long r10 = r0.renewAfterInSecs
            r1.append(r10)
            java.lang.String r10 = ", creationTimeInMillis="
            r1.append(r10)
            long r11 = r0.creationTimeInMillis
            r1.append(r11)
            java.lang.String r11 = ", expiryTimeInMillis="
            r1.append(r11)
            long r12 = r0.expiryTimeInMillis
            r1.append(r12)
            java.lang.String r12 = ", sourceReleasedTimeMillis="
            r1.append(r12)
            long r13 = r0.sourceReleasedTimeMillis
            r1.append(r13)
            java.lang.String r13 = ", usedForRendering="
            r1.append(r13)
            boolean r14 = r0.usedForRendering
            java.lang.String r15 = ", "
            java.lang.String r1 = J3.C1340h.b(r1, r14, r15)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r14 = r0.previousLicenseKeyData
            if (r14 != 0) goto L97
            java.lang.String r0 = "previousLicenseKeyData = null"
            r2 = 41
            goto L124
        L97:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r15 = "previousLicenseKeyData = LicenseKeyData(assetId="
            r14.<init>(r15)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r15 = r0.previousLicenseKeyData
            java.lang.String r15 = r15.assetId
            r14.append(r15)
            r14.append(r2)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2 = r0.previousLicenseKeyData
            java.lang.String r2 = r2.serverUrl
            r14.append(r2)
            r14.append(r3)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2 = r0.previousLicenseKeyData
            java.lang.String r2 = r2.keyUri
            r14.append(r2)
            r14.append(r4)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2 = r0.previousLicenseKeyData
            java.lang.String r2 = r2.key
            int r2 = r2.hashCode()
            r14.append(r2)
            r14.append(r5)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2 = r0.previousLicenseKeyData
            java.lang.String r2 = r2.keyServerProtocol
            r14.append(r2)
            r14.append(r6)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2 = r0.previousLicenseKeyData
            java.lang.String r2 = r2.keyFormatVersion
            r14.append(r2)
            r14.append(r7)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2 = r0.previousLicenseKeyData
            java.lang.String r2 = r2.certificateUrl
            r14.append(r2)
            r14.append(r8)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2 = r0.previousLicenseKeyData
            boolean r2 = r2.isOffline
            r14.append(r2)
            r14.append(r9)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2 = r0.previousLicenseKeyData
            long r2 = r2.renewAfterInSecs
            r14.append(r2)
            r14.append(r10)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2 = r0.previousLicenseKeyData
            long r2 = r2.creationTimeInMillis
            r14.append(r2)
            r14.append(r11)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2 = r0.previousLicenseKeyData
            long r2 = r2.expiryTimeInMillis
            r14.append(r2)
            r14.append(r12)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r2 = r0.previousLicenseKeyData
            long r2 = r2.sourceReleasedTimeMillis
            r14.append(r2)
            r14.append(r13)
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r0 = r0.previousLicenseKeyData
            boolean r0 = r0.usedForRendering
            r2 = 41
            java.lang.String r0 = I8.a.a(r14, r0, r2)
        L124:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = r3.toString()
            return r0
    }
}
