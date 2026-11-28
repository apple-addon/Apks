package com.apple.android.music.playback.drm.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\r\u0018\u00002\u00020\u0001:\n'()*+,-./0B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\u000fJN\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\u001aJ>\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u0010\u001fJ>\u0010 \u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u0010\u001fJ8\u0010!\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0002J0\u0010#\u001a\u00020$2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u0007H\u0002JH\u0010%\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010&\u001a\u00020$2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;", "Lcom/apple/android/music/playback/drm/network/DrmNetworking;", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "CKC_STATUS_SLOT_ERROR", "", "getCertificateData", "Lcom/apple/android/music/playback/drm/model/CertificateData;", "certificateUrl", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLicenseKeyData", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "licenseKeyServerUrl", "keyUri", "keyServerProtocol", "keyFormatVersion", "spc", "isOfflineKey", "", "assetId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchKeyData", "keyServerUrl", "params", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performLicenseRequest", "createDrmRequestParameters", "protocol", "createKeyRequestBody", "", "createKeyDataFromResponse", "responseBody", "DrmRequestParameters", "SimplifiedProtocolKeyRequest", "SimplifiedProtocolKeyResponse", "StandardProtocolKeyRequest", "FairPlayStreamingRequest", "StreamingKeyRequest", "StandardProtocolKeyResponse", "FairplayStreamingResponse", "StreamingKeyResponse", "SlotErrorException", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayerDrmNetworking implements com.apple.android.music.playback.drm.network.DrmNetworking {
    private final int CKC_STATUS_SLOT_ERROR;
    private final java.lang.String TAG;
    private final com.apple.android.music.playback.player.MediaPlayerContext playerContext;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;", "", "protocol", "", "isOfflineKey", "", "spc", "requestBody", "", "<init>", "(Ljava/lang/String;ZLjava/lang/String;[B)V", "getProtocol", "()Ljava/lang/String;", "()Z", "getSpc", "getRequestBody", "()[B", "copyWithRequestBody", "newRequestBody", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DrmRequestParameters {
        private final boolean isOfflineKey;
        private final java.lang.String protocol;
        private final byte[] requestBody;
        private final java.lang.String spc;

        public DrmRequestParameters(java.lang.String r2, boolean r3, java.lang.String r4, byte[] r5) {
                r1 = this;
                java.lang.String r0 = "protocol"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "spc"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "requestBody"
                kotlin.jvm.internal.l.g(r5, r0)
                r1.<init>()
                r1.protocol = r2
                r1.isOfflineKey = r3
                r1.spc = r4
                r1.requestBody = r5
                return
        }

        public static /* synthetic */ com.apple.android.music.playback.drm.network.PlayerDrmNetworking.DrmRequestParameters copy$default(com.apple.android.music.playback.drm.network.PlayerDrmNetworking.DrmRequestParameters r0, java.lang.String r1, boolean r2, java.lang.String r3, byte[] r4, int r5, java.lang.Object r6) {
                r6 = r5 & 1
                if (r6 == 0) goto L6
                java.lang.String r1 = r0.protocol
            L6:
                r6 = r5 & 2
                if (r6 == 0) goto Lc
                boolean r2 = r0.isOfflineKey
            Lc:
                r6 = r5 & 4
                if (r6 == 0) goto L12
                java.lang.String r3 = r0.spc
            L12:
                r5 = r5 & 8
                if (r5 == 0) goto L18
                byte[] r4 = r0.requestBody
            L18:
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$DrmRequestParameters r0 = r0.copy(r1, r2, r3, r4)
                return r0
        }

        public final java.lang.String component1() {
                r0 = this;
                java.lang.String r0 = r0.protocol
                return r0
        }

        public final boolean component2() {
                r0 = this;
                boolean r0 = r0.isOfflineKey
                return r0
        }

        public final java.lang.String component3() {
                r0 = this;
                java.lang.String r0 = r0.spc
                return r0
        }

        public final byte[] component4() {
                r0 = this;
                byte[] r0 = r0.requestBody
                return r0
        }

        public final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.DrmRequestParameters copy(java.lang.String r1, boolean r2, java.lang.String r3, byte[] r4) {
                r0 = this;
                java.lang.String r0 = "protocol"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "spc"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "requestBody"
                kotlin.jvm.internal.l.g(r4, r0)
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$DrmRequestParameters r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$DrmRequestParameters
                r0.<init>(r1, r2, r3, r4)
                return r0
        }

        public final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.DrmRequestParameters copyWithRequestBody(byte[] r4) {
                r3 = this;
                java.lang.String r0 = "newRequestBody"
                kotlin.jvm.internal.l.g(r4, r0)
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$DrmRequestParameters r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$DrmRequestParameters
                java.lang.String r1 = r3.protocol
                boolean r2 = r3.isOfflineKey
                java.lang.String r3 = r3.spc
                r0.<init>(r1, r2, r3, r4)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.playback.drm.network.PlayerDrmNetworking.DrmRequestParameters
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$DrmRequestParameters r5 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking.DrmRequestParameters) r5
                java.lang.String r1 = r4.protocol
                java.lang.String r3 = r5.protocol
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                boolean r1 = r4.isOfflineKey
                boolean r3 = r5.isOfflineKey
                if (r1 == r3) goto L1e
                return r2
            L1e:
                java.lang.String r1 = r4.spc
                java.lang.String r3 = r5.spc
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L29
                return r2
            L29:
                byte[] r4 = r4.requestBody
                byte[] r5 = r5.requestBody
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L34
                return r2
            L34:
                return r0
        }

        public final java.lang.String getProtocol() {
                r0 = this;
                java.lang.String r0 = r0.protocol
                return r0
        }

        public final byte[] getRequestBody() {
                r0 = this;
                byte[] r0 = r0.requestBody
                return r0
        }

        public final java.lang.String getSpc() {
                r0 = this;
                java.lang.String r0 = r0.spc
                return r0
        }

        public int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.protocol
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                boolean r2 = r3.isOfflineKey
                int r0 = F9.j.b(r0, r1, r2)
                java.lang.String r2 = r3.spc
                int r0 = J3.C.a(r0, r1, r2)
                byte[] r3 = r3.requestBody
                int r3 = java.util.Arrays.hashCode(r3)
                int r3 = r3 + r0
                return r3
        }

        public final boolean isOfflineKey() {
                r0 = this;
                boolean r0 = r0.isOfflineKey
                return r0
        }

        public java.lang.String toString() {
                r5 = this;
                java.lang.String r0 = r5.protocol
                boolean r1 = r5.isOfflineKey
                java.lang.String r2 = r5.spc
                byte[] r5 = r5.requestBody
                java.lang.String r5 = java.util.Arrays.toString(r5)
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r4 = "DrmRequestParameters(protocol="
                r3.<init>(r4)
                r3.append(r0)
                java.lang.String r0 = ", isOfflineKey="
                r3.append(r0)
                r3.append(r1)
                java.lang.String r0 = ", spc="
                r3.append(r0)
                java.lang.String r0 = ", requestBody="
                java.lang.String r1 = ")"
                java.lang.String r5 = I3.C1283d.e(r3, r2, r0, r5, r1)
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002'&B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\"\u0012\u0004\b$\u0010%\u001a\u0004\b#\u0010\u0016¨\u0006("}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;", "", "", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyRequest;", "streaming_keys", "<init>", "(Ljava/util/List;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/List;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getStreaming_keys", "getStreaming_keys$annotations", "()V", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @p044bk.h
    public static final class FairPlayStreamingRequest {
        private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
        public static final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest.Companion Companion = null;
        private final java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyRequest> streaming_keys;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;", "serializer", "()Lbk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final p044bk.c<com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest> serializer() {
                    r0 = this;
                    com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest$$serializer r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest$$serializer.INSTANCE
                    return r0
            }
        }

        static {
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest$Companion r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest.Companion = r0
                fk.e r0 = new fk.e
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest$$serializer r1 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest$$serializer.INSTANCE
                r0.<init>(r1)
                r1 = 1
                bk.c[] r1 = new p044bk.c[r1]
                r2 = 0
                r1[r2] = r0
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest.$childSerializers = r1
                return
        }

        public /* synthetic */ FairPlayStreamingRequest(int r2, java.util.List r3, fk.k0 r4) {
                r1 = this;
                r4 = r2 & 1
                r0 = 1
                if (r0 != r4) goto Lb
                r1.<init>()
                r1.streaming_keys = r3
                return
            Lb:
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest$$serializer r1 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest$$serializer.INSTANCE
                dk.e r1 = r1.getDescriptor()
                Ji.e.h(r2, r0, r1)
                r1 = 0
                throw r1
        }

        public FairPlayStreamingRequest(java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyRequest> r2) {
                r1 = this;
                java.lang.String r0 = "streaming_keys"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.streaming_keys = r2
                return
        }

        public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
                bk.c<java.lang.Object>[] r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest.$childSerializers
                return r0
        }

        public static /* synthetic */ com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest copy$default(com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest r0, java.util.List r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest> r1 = r0.streaming_keys
            L6:
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest r0 = r0.copy(r1)
                return r0
        }

        public static /* synthetic */ void getStreaming_keys$annotations() {
                return
        }

        public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest r2, ek.b r3, p088dk.e r4) {
                bk.c<java.lang.Object>[] r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest.$childSerializers
                r1 = 0
                r0 = r0[r1]
                java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest> r2 = r2.streaming_keys
                r3.v(r4, r1, r0, r2)
                return
        }

        public final java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyRequest> component1() {
                r0 = this;
                java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest> r0 = r0.streaming_keys
                return r0
        }

        public final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest copy(java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyRequest> r1) {
                r0 = this;
                java.lang.String r0 = "streaming_keys"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest r4 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest) r4
                java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest> r3 = r3.streaming_keys
                java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest> r4 = r4.streaming_keys
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyRequest> getStreaming_keys() {
                r0 = this;
                java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest> r0 = r0.streaming_keys
                return r0
        }

        public int hashCode() {
                r0 = this;
                java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest> r0 = r0.streaming_keys
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest> r2 = r2.streaming_keys
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "FairPlayStreamingRequest(streaming_keys="
                r0.<init>(r1)
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002+*B!\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB3\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0007\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J*\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0019J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010$\u0012\u0004\b&\u0010'\u001a\u0004\b%\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u0019¨\u0006,"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;", "", "", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;", "streaming_keys", "", "version", "<init>", "(Ljava/util/List;I)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/List;ILfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/util/List;", "component2", "()I", "copy", "(Ljava/util/List;I)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getStreaming_keys", "getStreaming_keys$annotations", "()V", "I", "getVersion", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @p044bk.h
    @gk.q
    public static final class FairplayStreamingResponse {
        private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
        public static final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairplayStreamingResponse.Companion Companion = null;
        private final java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyResponse> streaming_keys;
        private final int version;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;", "serializer", "()Lbk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final p044bk.c<com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairplayStreamingResponse> serializer() {
                    r0 = this;
                    com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse$$serializer r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse$$serializer.INSTANCE
                    return r0
            }
        }

        static {
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse$Companion r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairplayStreamingResponse.Companion = r0
                fk.e r0 = new fk.e
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse$$serializer r2 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse$$serializer.INSTANCE
                r0.<init>(r2)
                r2 = 2
                bk.c[] r2 = new p044bk.c[r2]
                r3 = 0
                r2[r3] = r0
                r0 = 1
                r2[r0] = r1
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairplayStreamingResponse.$childSerializers = r2
                return
        }

        public FairplayStreamingResponse() {
                r3 = this;
                r0 = 0
                r1 = 3
                r2 = 0
                r3.<init>(r2, r0, r1, r2)
                return
        }

        public /* synthetic */ FairplayStreamingResponse(int r1, java.util.List r2, int r3, fk.k0 r4) {
                r0 = this;
                r0.<init>()
                r4 = r1 & 1
                if (r4 != 0) goto L9
                bi.x r2 = p042bi.x.f36258a
            L9:
                r0.streaming_keys = r2
                r1 = r1 & 2
                if (r1 != 0) goto L13
                r1 = 0
                r0.version = r1
                return
            L13:
                r0.version = r3
                return
        }

        public FairplayStreamingResponse(java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyResponse> r2, int r3) {
                r1 = this;
                java.lang.String r0 = "streaming_keys"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.streaming_keys = r2
                r1.version = r3
                return
        }

        public /* synthetic */ FairplayStreamingResponse(java.util.List r1, int r2, int r3, kotlin.jvm.internal.C5263g r4) {
                r0 = this;
                r4 = r3 & 1
                if (r4 == 0) goto L6
                bi.x r1 = p042bi.x.f36258a
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lb
                r2 = 0
            Lb:
                r0.<init>(r1, r2)
                return
        }

        public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
                bk.c<java.lang.Object>[] r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairplayStreamingResponse.$childSerializers
                return r0
        }

        public static /* synthetic */ com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairplayStreamingResponse copy$default(com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairplayStreamingResponse r0, java.util.List r1, int r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse> r1 = r0.streaming_keys
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                int r2 = r0.version
            Lc:
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse r0 = r0.copy(r1, r2)
                return r0
        }

        public static /* synthetic */ void getStreaming_keys$annotations() {
                return
        }

        public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairplayStreamingResponse r3, ek.b r4, p088dk.e r5) {
                bk.c<java.lang.Object>[] r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairplayStreamingResponse.$childSerializers
                boolean r1 = r4.u0(r5)
                if (r1 == 0) goto L9
                goto L13
            L9:
                java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse> r1 = r3.streaming_keys
                bi.x r2 = p042bi.x.f36258a
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 != 0) goto L1b
            L13:
                r1 = 0
                r0 = r0[r1]
                java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse> r2 = r3.streaming_keys
                r4.v(r5, r1, r0, r2)
            L1b:
                boolean r0 = r4.u0(r5)
                if (r0 == 0) goto L22
                goto L26
            L22:
                int r0 = r3.version
                if (r0 == 0) goto L2c
            L26:
                int r3 = r3.version
                r0 = 1
                r4.Y(r0, r3, r5)
            L2c:
                return
        }

        public final java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyResponse> component1() {
                r0 = this;
                java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse> r0 = r0.streaming_keys
                return r0
        }

        public final int component2() {
                r0 = this;
                int r0 = r0.version
                return r0
        }

        public final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairplayStreamingResponse copy(java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyResponse> r1, int r2) {
                r0 = this;
                java.lang.String r0 = "streaming_keys"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse
                r0.<init>(r1, r2)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairplayStreamingResponse
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse r5 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairplayStreamingResponse) r5
                java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse> r1 = r4.streaming_keys
                java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse> r3 = r5.streaming_keys
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                int r4 = r4.version
                int r5 = r5.version
                if (r4 == r5) goto L1e
                return r2
            L1e:
                return r0
        }

        public final java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyResponse> getStreaming_keys() {
                r0 = this;
                java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse> r0 = r0.streaming_keys
                return r0
        }

        public final int getVersion() {
                r0 = this;
                int r0 = r0.version
                return r0
        }

        public int hashCode() {
                r1 = this;
                java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse> r0 = r1.streaming_keys
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                int r1 = r1.version
                int r1 = java.lang.Integer.hashCode(r1)
                int r1 = r1 + r0
                return r1
        }

        public java.lang.String toString() {
                r3 = this;
                java.util.List<com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse> r0 = r3.streaming_keys
                int r3 = r3.version
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r2 = "FairplayStreamingResponse(streaming_keys="
                r1.<init>(r2)
                r1.append(r0)
                java.lang.String r0 = ", version="
                r1.append(r0)
                r1.append(r3)
                java.lang.String r3 = ")"
                r1.append(r3)
                java.lang.String r3 = r1.toString()
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002.-B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tBM\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019JB\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b*\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b+\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b,\u0010\u0019¨\u0006/"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyRequest;", "", "", "guid", "adamId", "offline", "keyUri", "spc", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyRequest;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyRequest;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getGuid", "getAdamId", "getOffline", "getKeyUri", "getSpc", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @p044bk.h
    public static final class SimplifiedProtocolKeyRequest {
        public static final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyRequest.Companion Companion = null;
        private final java.lang.String adamId;
        private final java.lang.String guid;
        private final java.lang.String keyUri;
        private final java.lang.String offline;
        private final java.lang.String spc;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyRequest$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyRequest;", "serializer", "()Lbk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final p044bk.c<com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyRequest> serializer() {
                    r0 = this;
                    com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest$$serializer r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest$$serializer.INSTANCE
                    return r0
            }
        }

        static {
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest$Companion r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyRequest.Companion = r0
                return
        }

        public /* synthetic */ SimplifiedProtocolKeyRequest(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, fk.k0 r8) {
                r1 = this;
                r8 = r2 & 31
                r0 = 31
                if (r0 != r8) goto L14
                r1.<init>()
                r1.guid = r3
                r1.adamId = r4
                r1.offline = r5
                r1.keyUri = r6
                r1.spc = r7
                return
            L14:
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest$$serializer r1 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest$$serializer.INSTANCE
                dk.e r1 = r1.getDescriptor()
                Ji.e.h(r2, r0, r1)
                r1 = 0
                throw r1
        }

        public SimplifiedProtocolKeyRequest(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
                r1 = this;
                java.lang.String r0 = "guid"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "adamId"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "offline"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "keyUri"
                kotlin.jvm.internal.l.g(r5, r0)
                java.lang.String r0 = "spc"
                kotlin.jvm.internal.l.g(r6, r0)
                r1.<init>()
                r1.guid = r2
                r1.adamId = r3
                r1.offline = r4
                r1.keyUri = r5
                r1.spc = r6
                return
        }

        public static /* synthetic */ com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyRequest copy$default(com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyRequest r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, int r6, java.lang.Object r7) {
                r7 = r6 & 1
                if (r7 == 0) goto L6
                java.lang.String r1 = r0.guid
            L6:
                r7 = r6 & 2
                if (r7 == 0) goto Lc
                java.lang.String r2 = r0.adamId
            Lc:
                r7 = r6 & 4
                if (r7 == 0) goto L12
                java.lang.String r3 = r0.offline
            L12:
                r7 = r6 & 8
                if (r7 == 0) goto L18
                java.lang.String r4 = r0.keyUri
            L18:
                r6 = r6 & 16
                if (r6 == 0) goto L1e
                java.lang.String r5 = r0.spc
            L1e:
                r6 = r4
                r7 = r5
                r4 = r2
                r5 = r3
                r2 = r0
                r3 = r1
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest r0 = r2.copy(r3, r4, r5, r6, r7)
                return r0
        }

        public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyRequest r2, ek.b r3, p088dk.e r4) {
                java.lang.String r0 = r2.guid
                r1 = 0
                r3.w0(r4, r1, r0)
                r0 = 1
                java.lang.String r1 = r2.adamId
                r3.w0(r4, r0, r1)
                r0 = 2
                java.lang.String r1 = r2.offline
                r3.w0(r4, r0, r1)
                r0 = 3
                java.lang.String r1 = r2.keyUri
                r3.w0(r4, r0, r1)
                r0 = 4
                java.lang.String r2 = r2.spc
                r3.w0(r4, r0, r2)
                return
        }

        public final java.lang.String component1() {
                r0 = this;
                java.lang.String r0 = r0.guid
                return r0
        }

        public final java.lang.String component2() {
                r0 = this;
                java.lang.String r0 = r0.adamId
                return r0
        }

        public final java.lang.String component3() {
                r0 = this;
                java.lang.String r0 = r0.offline
                return r0
        }

        public final java.lang.String component4() {
                r0 = this;
                java.lang.String r0 = r0.keyUri
                return r0
        }

        public final java.lang.String component5() {
                r0 = this;
                java.lang.String r0 = r0.spc
                return r0
        }

        public final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyRequest copy(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
                r6 = this;
                java.lang.String r6 = "guid"
                kotlin.jvm.internal.l.g(r7, r6)
                java.lang.String r6 = "adamId"
                kotlin.jvm.internal.l.g(r8, r6)
                java.lang.String r6 = "offline"
                kotlin.jvm.internal.l.g(r9, r6)
                java.lang.String r6 = "keyUri"
                kotlin.jvm.internal.l.g(r10, r6)
                java.lang.String r6 = "spc"
                kotlin.jvm.internal.l.g(r11, r6)
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest
                r1 = r7
                r2 = r8
                r3 = r9
                r4 = r10
                r5 = r11
                r0.<init>(r1, r2, r3, r4, r5)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyRequest
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest r5 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyRequest) r5
                java.lang.String r1 = r4.guid
                java.lang.String r3 = r5.guid
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.adamId
                java.lang.String r3 = r5.adamId
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                java.lang.String r1 = r4.offline
                java.lang.String r3 = r5.offline
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                java.lang.String r1 = r4.keyUri
                java.lang.String r3 = r5.keyUri
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L38
                return r2
            L38:
                java.lang.String r4 = r4.spc
                java.lang.String r5 = r5.spc
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L43
                return r2
            L43:
                return r0
        }

        public final java.lang.String getAdamId() {
                r0 = this;
                java.lang.String r0 = r0.adamId
                return r0
        }

        public final java.lang.String getGuid() {
                r0 = this;
                java.lang.String r0 = r0.guid
                return r0
        }

        public final java.lang.String getKeyUri() {
                r0 = this;
                java.lang.String r0 = r0.keyUri
                return r0
        }

        public final java.lang.String getOffline() {
                r0 = this;
                java.lang.String r0 = r0.offline
                return r0
        }

        public final java.lang.String getSpc() {
                r0 = this;
                java.lang.String r0 = r0.spc
                return r0
        }

        public int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.guid
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                java.lang.String r2 = r3.adamId
                int r0 = J3.C.a(r0, r1, r2)
                java.lang.String r2 = r3.offline
                int r0 = J3.C.a(r0, r1, r2)
                java.lang.String r2 = r3.keyUri
                int r0 = J3.C.a(r0, r1, r2)
                java.lang.String r3 = r3.spc
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        public java.lang.String toString() {
                r7 = this;
                java.lang.String r0 = r7.guid
                java.lang.String r1 = r7.adamId
                java.lang.String r2 = r7.offline
                java.lang.String r3 = r7.keyUri
                java.lang.String r7 = r7.spc
                java.lang.String r4 = "SimplifiedProtocolKeyRequest(guid="
                java.lang.String r5 = ", adamId="
                java.lang.String r6 = ", offline="
                java.lang.StringBuilder r0 = A6.m.b(r4, r0, r5, r1, r6)
                java.lang.String r1 = ", keyUri="
                java.lang.String r4 = ", spc="
                G4.A.c(r0, r2, r1, r3, r4)
                java.lang.String r1 = ")"
                java.lang.String r7 = J3.B.a(r0, r7, r1)
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000210B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nB=\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0019J8\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\u001bJ\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0019J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u001bR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010+\u0012\u0004\b-\u0010.\u001a\u0004\b,\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b/\u0010\u0019¨\u00062"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;", "", "", "version", "", "ckc", "", "renewAfter", "status", "<init>", "(ILjava/lang/String;JI)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(IILjava/lang/String;JILfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;Lek/b;Ldk/e;)V", "write$Self", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()J", "component4", "copy", "(ILjava/lang/String;JI)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getVersion", "Ljava/lang/String;", "getCkc", "J", "getRenewAfter", "getRenewAfter$annotations", "()V", "getStatus", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @p044bk.h
    @gk.q
    public static final class SimplifiedProtocolKeyResponse {
        public static final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyResponse.Companion Companion = null;
        private final java.lang.String ckc;
        private final long renewAfter;
        private final int status;
        private final int version;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;", "serializer", "()Lbk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final p044bk.c<com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyResponse> serializer() {
                    r0 = this;
                    com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyResponse$$serializer r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyResponse$$serializer.INSTANCE
                    return r0
            }
        }

        static {
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyResponse$Companion r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyResponse$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyResponse.Companion = r0
                return
        }

        public SimplifiedProtocolKeyResponse() {
                r8 = this;
                r6 = 15
                r7 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r5 = 0
                r0 = r8
                r0.<init>(r1, r2, r3, r5, r6, r7)
                return
        }

        public /* synthetic */ SimplifiedProtocolKeyResponse(int r2, int r3, java.lang.String r4, long r5, int r7, fk.k0 r8) {
                r1 = this;
                r1.<init>()
                r8 = r2 & 1
                r0 = 0
                if (r8 != 0) goto Lb
                r1.version = r0
                goto Ld
            Lb:
                r1.version = r3
            Ld:
                r3 = r2 & 2
                if (r3 != 0) goto L16
                java.lang.String r3 = ""
                r1.ckc = r3
                goto L18
            L16:
                r1.ckc = r4
            L18:
                r3 = r2 & 4
                if (r3 != 0) goto L21
                r3 = -1
                r1.renewAfter = r3
                goto L23
            L21:
                r1.renewAfter = r5
            L23:
                r2 = r2 & 8
                if (r2 != 0) goto L2a
                r1.status = r0
                return
            L2a:
                r1.status = r7
                return
        }

        public SimplifiedProtocolKeyResponse(int r2, java.lang.String r3, long r4, int r6) {
                r1 = this;
                java.lang.String r0 = "ckc"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.version = r2
                r1.ckc = r3
                r1.renewAfter = r4
                r1.status = r6
                return
        }

        public /* synthetic */ SimplifiedProtocolKeyResponse(int r2, java.lang.String r3, long r4, int r6, int r7, kotlin.jvm.internal.C5263g r8) {
                r1 = this;
                r8 = r7 & 1
                r0 = 0
                if (r8 == 0) goto L6
                r2 = r0
            L6:
                r8 = r7 & 2
                if (r8 == 0) goto Lc
                java.lang.String r3 = ""
            Lc:
                r8 = r7 & 4
                if (r8 == 0) goto L12
                r4 = -1
            L12:
                r7 = r7 & 8
                if (r7 == 0) goto L17
                r6 = r0
            L17:
                r1.<init>(r2, r3, r4, r6)
                return
        }

        public static /* synthetic */ com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyResponse copy$default(com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyResponse r0, int r1, java.lang.String r2, long r3, int r5, int r6, java.lang.Object r7) {
                r7 = r6 & 1
                if (r7 == 0) goto L6
                int r1 = r0.version
            L6:
                r7 = r6 & 2
                if (r7 == 0) goto Lc
                java.lang.String r2 = r0.ckc
            Lc:
                r7 = r6 & 4
                if (r7 == 0) goto L12
                long r3 = r0.renewAfter
            L12:
                r6 = r6 & 8
                if (r6 == 0) goto L18
                int r5 = r0.status
            L18:
                r7 = r5
                r5 = r3
                r3 = r1
                r4 = r2
                r2 = r0
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyResponse r0 = r2.copy(r3, r4, r5, r7)
                return r0
        }

        public static /* synthetic */ void getRenewAfter$annotations() {
                return
        }

        public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyResponse r4, ek.b r5, p088dk.e r6) {
                boolean r0 = r5.u0(r6)
                if (r0 == 0) goto L7
                goto Lb
            L7:
                int r0 = r4.version
                if (r0 == 0) goto L11
            Lb:
                int r0 = r4.version
                r1 = 0
                r5.Y(r1, r0, r6)
            L11:
                boolean r0 = r5.u0(r6)
                if (r0 == 0) goto L18
                goto L22
            L18:
                java.lang.String r0 = r4.ckc
                java.lang.String r1 = ""
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L28
            L22:
                java.lang.String r0 = r4.ckc
                r1 = 1
                r5.w0(r6, r1, r0)
            L28:
                boolean r0 = r5.u0(r6)
                if (r0 == 0) goto L2f
                goto L37
            L2f:
                long r0 = r4.renewAfter
                r2 = -1
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto L3d
            L37:
                long r0 = r4.renewAfter
                r2 = 2
                r5.S(r6, r2, r0)
            L3d:
                boolean r0 = r5.u0(r6)
                if (r0 == 0) goto L44
                goto L48
            L44:
                int r0 = r4.status
                if (r0 == 0) goto L4e
            L48:
                int r4 = r4.status
                r0 = 3
                r5.Y(r0, r4, r6)
            L4e:
                return
        }

        public final int component1() {
                r0 = this;
                int r0 = r0.version
                return r0
        }

        public final java.lang.String component2() {
                r0 = this;
                java.lang.String r0 = r0.ckc
                return r0
        }

        public final long component3() {
                r2 = this;
                long r0 = r2.renewAfter
                return r0
        }

        public final int component4() {
                r0 = this;
                int r0 = r0.status
                return r0
        }

        public final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyResponse copy(int r7, java.lang.String r8, long r9, int r11) {
                r6 = this;
                java.lang.String r6 = "ckc"
                kotlin.jvm.internal.l.g(r8, r6)
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyResponse r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyResponse
                r1 = r7
                r2 = r8
                r3 = r9
                r5 = r11
                r0.<init>(r1, r2, r3, r5)
                return r0
        }

        public boolean equals(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                if (r7 != r8) goto L4
                return r0
            L4:
                boolean r1 = r8 instanceof com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyResponse
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyResponse r8 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyResponse) r8
                int r1 = r7.version
                int r3 = r8.version
                if (r1 == r3) goto L13
                return r2
            L13:
                java.lang.String r1 = r7.ckc
                java.lang.String r3 = r8.ckc
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L1e
                return r2
            L1e:
                long r3 = r7.renewAfter
                long r5 = r8.renewAfter
                int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r1 == 0) goto L27
                return r2
            L27:
                int r7 = r7.status
                int r8 = r8.status
                if (r7 == r8) goto L2e
                return r2
            L2e:
                return r0
        }

        public final java.lang.String getCkc() {
                r0 = this;
                java.lang.String r0 = r0.ckc
                return r0
        }

        public final long getRenewAfter() {
                r2 = this;
                long r0 = r2.renewAfter
                return r0
        }

        public final int getStatus() {
                r0 = this;
                int r0 = r0.status
                return r0
        }

        public final int getVersion() {
                r0 = this;
                int r0 = r0.version
                return r0
        }

        public int hashCode() {
                r4 = this;
                int r0 = r4.version
                int r0 = java.lang.Integer.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                java.lang.String r2 = r4.ckc
                int r0 = J3.C.a(r0, r1, r2)
                long r2 = r4.renewAfter
                int r0 = F9.h.b(r0, r1, r2)
                int r4 = r4.status
                int r4 = java.lang.Integer.hashCode(r4)
                int r4 = r4 + r0
                return r4
        }

        public java.lang.String toString() {
                r6 = this;
                int r0 = r6.version
                java.lang.String r1 = r6.ckc
                long r2 = r6.renewAfter
                int r6 = r6.status
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                java.lang.String r5 = "SimplifiedProtocolKeyResponse(version="
                r4.<init>(r5)
                r4.append(r0)
                java.lang.String r0 = ", ckc="
                r4.append(r0)
                r4.append(r1)
                java.lang.String r0 = ", renewAfter="
                r4.append(r0)
                r4.append(r2)
                java.lang.String r0 = ", status="
                r4.append(r0)
                r4.append(r6)
                java.lang.String r6 = ")"
                r4.append(r6)
                java.lang.String r6 = r4.toString()
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SlotErrorException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SlotErrorException extends java.lang.Exception {
        public SlotErrorException() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002&%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u0015¨\u0006'"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyRequest;", "", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;", "fairplay_streaming_request", "<init>", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyRequest;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;", "copy", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyRequest;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;", "getFairplay_streaming_request", "getFairplay_streaming_request$annotations", "()V", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @p044bk.h
    public static final class StandardProtocolKeyRequest {
        public static final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StandardProtocolKeyRequest.Companion Companion = null;
        private final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest fairplay_streaming_request;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyRequest$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyRequest;", "serializer", "()Lbk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final p044bk.c<com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StandardProtocolKeyRequest> serializer() {
                    r0 = this;
                    com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyRequest$$serializer r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyRequest$$serializer.INSTANCE
                    return r0
            }
        }

        static {
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyRequest$Companion r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyRequest$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StandardProtocolKeyRequest.Companion = r0
                return
        }

        public /* synthetic */ StandardProtocolKeyRequest(int r2, com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest r3, fk.k0 r4) {
                r1 = this;
                r4 = r2 & 1
                r0 = 1
                if (r0 != r4) goto Lb
                r1.<init>()
                r1.fairplay_streaming_request = r3
                return
            Lb:
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyRequest$$serializer r1 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyRequest$$serializer.INSTANCE
                dk.e r1 = r1.getDescriptor()
                Ji.e.h(r2, r0, r1)
                r1 = 0
                throw r1
        }

        public StandardProtocolKeyRequest(com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest r2) {
                r1 = this;
                java.lang.String r0 = "fairplay_streaming_request"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.fairplay_streaming_request = r2
                return
        }

        public static /* synthetic */ com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StandardProtocolKeyRequest copy$default(com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StandardProtocolKeyRequest r0, com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest r1 = r0.fairplay_streaming_request
            L6:
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyRequest r0 = r0.copy(r1)
                return r0
        }

        public static /* synthetic */ void getFairplay_streaming_request$annotations() {
                return
        }

        public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StandardProtocolKeyRequest r2, ek.b r3, p088dk.e r4) {
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest$$serializer r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest$$serializer.INSTANCE
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest r2 = r2.fairplay_streaming_request
                r1 = 0
                r3.v(r4, r1, r0, r2)
                return
        }

        public final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest component1() {
                r0 = this;
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest r0 = r0.fairplay_streaming_request
                return r0
        }

        public final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StandardProtocolKeyRequest copy(com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest r1) {
                r0 = this;
                java.lang.String r0 = "fairplay_streaming_request"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyRequest r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyRequest
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StandardProtocolKeyRequest
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyRequest r4 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StandardProtocolKeyRequest) r4
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest r3 = r3.fairplay_streaming_request
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest r4 = r4.fairplay_streaming_request
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairPlayStreamingRequest getFairplay_streaming_request() {
                r0 = this;
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest r0 = r0.fairplay_streaming_request
                return r0
        }

        public int hashCode() {
                r0 = this;
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest r0 = r0.fairplay_streaming_request
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest r2 = r2.fairplay_streaming_request
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "StandardProtocolKeyRequest(fairplay_streaming_request="
                r0.<init>(r1)
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002&%B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u0015¨\u0006'"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyResponse;", "", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;", "streaming_keys", "<init>", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyResponse;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;", "copy", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyResponse;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;", "getStreaming_keys", "getStreaming_keys$annotations", "()V", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @p044bk.h
    @gk.q
    public static final class StandardProtocolKeyResponse {
        public static final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StandardProtocolKeyResponse.Companion Companion = null;
        private final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairplayStreamingResponse streaming_keys;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyResponse;", "serializer", "()Lbk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final p044bk.c<com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StandardProtocolKeyResponse> serializer() {
                    r0 = this;
                    com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyResponse$$serializer r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyResponse$$serializer.INSTANCE
                    return r0
            }
        }

        static {
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyResponse$Companion r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyResponse$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StandardProtocolKeyResponse.Companion = r0
                return
        }

        public StandardProtocolKeyResponse() {
                r2 = this;
                r0 = 0
                r1 = 1
                r2.<init>(r0, r1, r0)
                return
        }

        public /* synthetic */ StandardProtocolKeyResponse(int r1, com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairplayStreamingResponse r2, fk.k0 r3) {
                r0 = this;
                r0.<init>()
                r1 = r1 & 1
                if (r1 != 0) goto L12
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse r1 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse
                bi.x r2 = p042bi.x.f36258a
                r3 = 0
                r1.<init>(r2, r3)
                r0.streaming_keys = r1
                return
            L12:
                r0.streaming_keys = r2
                return
        }

        public StandardProtocolKeyResponse(com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairplayStreamingResponse r2) {
                r1 = this;
                java.lang.String r0 = "streaming_keys"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.streaming_keys = r2
                return
        }

        public /* synthetic */ StandardProtocolKeyResponse(com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairplayStreamingResponse r1, int r2, kotlin.jvm.internal.C5263g r3) {
                r0 = this;
                r2 = r2 & 1
                if (r2 == 0) goto Lc
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse r1 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse
                bi.x r2 = p042bi.x.f36258a
                r3 = 0
                r1.<init>(r2, r3)
            Lc:
                r0.<init>(r1)
                return
        }

        public static /* synthetic */ com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StandardProtocolKeyResponse copy$default(com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StandardProtocolKeyResponse r0, com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairplayStreamingResponse r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse r1 = r0.streaming_keys
            L6:
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyResponse r0 = r0.copy(r1)
                return r0
        }

        public static /* synthetic */ void getStreaming_keys$annotations() {
                return
        }

        public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StandardProtocolKeyResponse r4, ek.b r5, p088dk.e r6) {
                boolean r0 = r5.u0(r6)
                r1 = 0
                if (r0 == 0) goto L8
                goto L17
            L8:
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse r0 = r4.streaming_keys
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse r2 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse
                bi.x r3 = p042bi.x.f36258a
                r2.<init>(r3, r1)
                boolean r0 = kotlin.jvm.internal.l.c(r0, r2)
                if (r0 != 0) goto L1e
            L17:
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse$$serializer r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse$$serializer.INSTANCE
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse r4 = r4.streaming_keys
                r5.v(r6, r1, r0, r4)
            L1e:
                return
        }

        public final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairplayStreamingResponse component1() {
                r0 = this;
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse r0 = r0.streaming_keys
                return r0
        }

        public final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StandardProtocolKeyResponse copy(com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairplayStreamingResponse r1) {
                r0 = this;
                java.lang.String r0 = "streaming_keys"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyResponse r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyResponse
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StandardProtocolKeyResponse
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyResponse r4 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StandardProtocolKeyResponse) r4
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse r3 = r3.streaming_keys
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse r4 = r4.streaming_keys
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.FairplayStreamingResponse getStreaming_keys() {
                r0 = this;
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse r0 = r0.streaming_keys
                return r0
        }

        public int hashCode() {
                r0 = this;
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse r0 = r0.streaming_keys
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse r2 = r2.streaming_keys
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "StandardProtocolKeyResponse(streaming_keys="
                r0.<init>(r1)
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002('B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J.\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010\u0017¨\u0006)"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyRequest;", "", "", "id", "uri", "spc", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyRequest;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyRequest;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getUri", "getSpc", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @p044bk.h
    public static final class StreamingKeyRequest {
        public static final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyRequest.Companion Companion = null;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final java.lang.String f45702id;
        private final java.lang.String spc;
        private final java.lang.String uri;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyRequest$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyRequest;", "serializer", "()Lbk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final p044bk.c<com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyRequest> serializer() {
                    r0 = this;
                    com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest$$serializer r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest$$serializer.INSTANCE
                    return r0
            }
        }

        static {
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest$Companion r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyRequest.Companion = r0
                return
        }

        public /* synthetic */ StreamingKeyRequest(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, fk.k0 r6) {
                r1 = this;
                r6 = r2 & 7
                r0 = 7
                if (r0 != r6) goto Lf
                r1.<init>()
                r1.f45702id = r3
                r1.uri = r4
                r1.spc = r5
                return
            Lf:
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest$$serializer r1 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest$$serializer.INSTANCE
                dk.e r1 = r1.getDescriptor()
                Ji.e.h(r2, r0, r1)
                r1 = 0
                throw r1
        }

        public StreamingKeyRequest(java.lang.String r2, java.lang.String r3, java.lang.String r4) {
                r1 = this;
                java.lang.String r0 = "id"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "uri"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "spc"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.<init>()
                r1.f45702id = r2
                r1.uri = r3
                r1.spc = r4
                return
        }

        public static /* synthetic */ com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyRequest copy$default(com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyRequest r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, int r4, java.lang.Object r5) {
                r5 = r4 & 1
                if (r5 == 0) goto L6
                java.lang.String r1 = r0.f45702id
            L6:
                r5 = r4 & 2
                if (r5 == 0) goto Lc
                java.lang.String r2 = r0.uri
            Lc:
                r4 = r4 & 4
                if (r4 == 0) goto L12
                java.lang.String r3 = r0.spc
            L12:
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest r0 = r0.copy(r1, r2, r3)
                return r0
        }

        public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyRequest r2, ek.b r3, p088dk.e r4) {
                java.lang.String r0 = r2.f45702id
                r1 = 0
                r3.w0(r4, r1, r0)
                r0 = 1
                java.lang.String r1 = r2.uri
                r3.w0(r4, r0, r1)
                r0 = 2
                java.lang.String r2 = r2.spc
                r3.w0(r4, r0, r2)
                return
        }

        public final java.lang.String component1() {
                r0 = this;
                java.lang.String r0 = r0.f45702id
                return r0
        }

        public final java.lang.String component2() {
                r0 = this;
                java.lang.String r0 = r0.uri
                return r0
        }

        public final java.lang.String component3() {
                r0 = this;
                java.lang.String r0 = r0.spc
                return r0
        }

        public final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyRequest copy(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
                r0 = this;
                java.lang.String r0 = "id"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "uri"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "spc"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest
                r0.<init>(r1, r2, r3)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyRequest
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest r5 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyRequest) r5
                java.lang.String r1 = r4.f45702id
                java.lang.String r3 = r5.f45702id
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.uri
                java.lang.String r3 = r5.uri
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                java.lang.String r4 = r4.spc
                java.lang.String r5 = r5.spc
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L2d
                return r2
            L2d:
                return r0
        }

        public final java.lang.String getId() {
                r0 = this;
                java.lang.String r0 = r0.f45702id
                return r0
        }

        public final java.lang.String getSpc() {
                r0 = this;
                java.lang.String r0 = r0.spc
                return r0
        }

        public final java.lang.String getUri() {
                r0 = this;
                java.lang.String r0 = r0.uri
                return r0
        }

        public int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.f45702id
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                java.lang.String r2 = r3.uri
                int r0 = J3.C.a(r0, r1, r2)
                java.lang.String r3 = r3.spc
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        public java.lang.String toString() {
                r5 = this;
                java.lang.String r0 = r5.f45702id
                java.lang.String r1 = r5.uri
                java.lang.String r5 = r5.spc
                java.lang.String r2 = "StreamingKeyRequest(id="
                java.lang.String r3 = ", uri="
                java.lang.String r4 = ", spc="
                java.lang.StringBuilder r0 = A6.m.b(r2, r0, r3, r1, r4)
                java.lang.String r1 = ")"
                java.lang.String r5 = J3.B.a(r0, r5, r1)
                return r5
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002,+B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tB?\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\b\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ8\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u001aJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0018J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b)\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b*\u0010\u001a¨\u0006-"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;", "", "", "id", "", "ckc", "status", "event", "<init>", "(ILjava/lang/String;ILjava/lang/String;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(IILjava/lang/String;ILjava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;Lek/b;Ldk/e;)V", "write$Self", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(ILjava/lang/String;ILjava/lang/String;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getId", "Ljava/lang/String;", "getCkc", "getStatus", "getEvent", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @p044bk.h
    @gk.q
    public static final class StreamingKeyResponse {
        public static final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyResponse.Companion Companion = null;
        private final java.lang.String ckc;
        private final java.lang.String event;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private final int f45703id;
        private final int status;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;", "serializer", "()Lbk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public final p044bk.c<com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyResponse> serializer() {
                    r0 = this;
                    com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse$$serializer r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse$$serializer.INSTANCE
                    return r0
            }
        }

        static {
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse$Companion r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyResponse.Companion = r0
                return
        }

        public StreamingKeyResponse() {
                r7 = this;
                r5 = 15
                r6 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r0 = r7
                r0.<init>(r1, r2, r3, r4, r5, r6)
                return
        }

        public /* synthetic */ StreamingKeyResponse(int r1, int r2, java.lang.String r3, int r4, java.lang.String r5, fk.k0 r6) {
                r0 = this;
                r0.<init>()
                r6 = r1 & 1
                if (r6 != 0) goto L8
                r2 = 0
            L8:
                r0.f45703id = r2
                r2 = r1 & 2
                java.lang.String r6 = ""
                if (r2 != 0) goto L13
                r0.ckc = r6
                goto L15
            L13:
                r0.ckc = r3
            L15:
                r2 = r1 & 4
                if (r2 != 0) goto L1d
                r2 = -1
                r0.status = r2
                goto L1f
            L1d:
                r0.status = r4
            L1f:
                r1 = r1 & 8
                if (r1 != 0) goto L26
                r0.event = r6
                return
            L26:
                r0.event = r5
                return
        }

        public StreamingKeyResponse(int r2, java.lang.String r3, int r4, java.lang.String r5) {
                r1 = this;
                java.lang.String r0 = "ckc"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "event"
                kotlin.jvm.internal.l.g(r5, r0)
                r1.<init>()
                r1.f45703id = r2
                r1.ckc = r3
                r1.status = r4
                r1.event = r5
                return
        }

        public /* synthetic */ StreamingKeyResponse(int r2, java.lang.String r3, int r4, java.lang.String r5, int r6, kotlin.jvm.internal.C5263g r7) {
                r1 = this;
                r7 = r6 & 1
                if (r7 == 0) goto L5
                r2 = 0
            L5:
                r7 = r6 & 2
                java.lang.String r0 = ""
                if (r7 == 0) goto Lc
                r3 = r0
            Lc:
                r7 = r6 & 4
                if (r7 == 0) goto L11
                r4 = -1
            L11:
                r6 = r6 & 8
                if (r6 == 0) goto L16
                r5 = r0
            L16:
                r1.<init>(r2, r3, r4, r5)
                return
        }

        public static /* synthetic */ com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyResponse copy$default(com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyResponse r0, int r1, java.lang.String r2, int r3, java.lang.String r4, int r5, java.lang.Object r6) {
                r6 = r5 & 1
                if (r6 == 0) goto L6
                int r1 = r0.f45703id
            L6:
                r6 = r5 & 2
                if (r6 == 0) goto Lc
                java.lang.String r2 = r0.ckc
            Lc:
                r6 = r5 & 4
                if (r6 == 0) goto L12
                int r3 = r0.status
            L12:
                r5 = r5 & 8
                if (r5 == 0) goto L18
                java.lang.String r4 = r0.event
            L18:
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse r0 = r0.copy(r1, r2, r3, r4)
                return r0
        }

        public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyResponse r3, ek.b r4, p088dk.e r5) {
                boolean r0 = r4.u0(r5)
                if (r0 == 0) goto L7
                goto Lb
            L7:
                int r0 = r3.f45703id
                if (r0 == 0) goto L11
            Lb:
                int r0 = r3.f45703id
                r1 = 0
                r4.Y(r1, r0, r5)
            L11:
                boolean r0 = r4.u0(r5)
                java.lang.String r1 = ""
                if (r0 == 0) goto L1a
                goto L22
            L1a:
                java.lang.String r0 = r3.ckc
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L28
            L22:
                java.lang.String r0 = r3.ckc
                r2 = 1
                r4.w0(r5, r2, r0)
            L28:
                boolean r0 = r4.u0(r5)
                if (r0 == 0) goto L2f
                goto L34
            L2f:
                int r0 = r3.status
                r2 = -1
                if (r0 == r2) goto L3a
            L34:
                int r0 = r3.status
                r2 = 2
                r4.Y(r2, r0, r5)
            L3a:
                boolean r0 = r4.u0(r5)
                if (r0 == 0) goto L41
                goto L49
            L41:
                java.lang.String r0 = r3.event
                boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
                if (r0 != 0) goto L4f
            L49:
                java.lang.String r3 = r3.event
                r0 = 3
                r4.w0(r5, r0, r3)
            L4f:
                return
        }

        public final int component1() {
                r0 = this;
                int r0 = r0.f45703id
                return r0
        }

        public final java.lang.String component2() {
                r0 = this;
                java.lang.String r0 = r0.ckc
                return r0
        }

        public final int component3() {
                r0 = this;
                int r0 = r0.status
                return r0
        }

        public final java.lang.String component4() {
                r0 = this;
                java.lang.String r0 = r0.event
                return r0
        }

        public final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyResponse copy(int r1, java.lang.String r2, int r3, java.lang.String r4) {
                r0 = this;
                java.lang.String r0 = "ckc"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "event"
                kotlin.jvm.internal.l.g(r4, r0)
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse
                r0.<init>(r1, r2, r3, r4)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyResponse
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse r5 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyResponse) r5
                int r1 = r4.f45703id
                int r3 = r5.f45703id
                if (r1 == r3) goto L13
                return r2
            L13:
                java.lang.String r1 = r4.ckc
                java.lang.String r3 = r5.ckc
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L1e
                return r2
            L1e:
                int r1 = r4.status
                int r3 = r5.status
                if (r1 == r3) goto L25
                return r2
            L25:
                java.lang.String r4 = r4.event
                java.lang.String r5 = r5.event
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L30
                return r2
            L30:
                return r0
        }

        public final java.lang.String getCkc() {
                r0 = this;
                java.lang.String r0 = r0.ckc
                return r0
        }

        public final java.lang.String getEvent() {
                r0 = this;
                java.lang.String r0 = r0.event
                return r0
        }

        public final int getId() {
                r0 = this;
                int r0 = r0.f45703id
                return r0
        }

        public final int getStatus() {
                r0 = this;
                int r0 = r0.status
                return r0
        }

        public int hashCode() {
                r3 = this;
                int r0 = r3.f45703id
                int r0 = java.lang.Integer.hashCode(r0)
                r1 = 31
                int r0 = r0 * r1
                java.lang.String r2 = r3.ckc
                int r0 = J3.C.a(r0, r1, r2)
                int r2 = r3.status
                int r0 = I.W.a(r2, r0, r1)
                java.lang.String r3 = r3.event
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }

        public java.lang.String toString() {
                r5 = this;
                int r0 = r5.f45703id
                java.lang.String r1 = r5.ckc
                int r2 = r5.status
                java.lang.String r5 = r5.event
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                java.lang.String r4 = "StreamingKeyResponse(id="
                r3.<init>(r4)
                r3.append(r0)
                java.lang.String r0 = ", ckc="
                r3.append(r0)
                r3.append(r1)
                java.lang.String r0 = ", status="
                r3.append(r0)
                r3.append(r2)
                java.lang.String r0 = ", event="
                r3.append(r0)
                r3.append(r5)
                java.lang.String r5 = ")"
                r3.append(r5)
                java.lang.String r5 = r3.toString()
                return r5
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.drm.network.PlayerDrmNetworking$fetchKeyData$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.drm.network.PlayerDrmNetworking", f = "PlayerDrmNetworking.kt", l = {107, 118}, m = "fetchKeyData")
    public static final class AnonymousClass1 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        java.lang.Object L$5;
        java.lang.Object L$6;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.drm.network.PlayerDrmNetworking this$0;

        public AnonymousClass1(com.apple.android.music.playback.drm.network.PlayerDrmNetworking r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.drm.network.PlayerDrmNetworking.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                r8.result = r9
                int r9 = r8.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r9 = r9 | r0
                r8.label = r9
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking r0 = r8.this$0
                r5 = 0
                r6 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r7 = r8
                java.lang.Object r8 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking.access$fetchKeyData(r0, r1, r2, r3, r4, r5, r6, r7)
                return r8
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.drm.network.PlayerDrmNetworking$getCertificateData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.drm.network.PlayerDrmNetworking", f = "PlayerDrmNetworking.kt", l = {42}, m = "getCertificateData")
    public static final class C38461 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.drm.network.PlayerDrmNetworking this$0;

        public C38461(com.apple.android.music.playback.drm.network.PlayerDrmNetworking r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.drm.network.PlayerDrmNetworking.C38461> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.getCertificateData(r0, r1)
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.drm.network.PlayerDrmNetworking$getLicenseKeyData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.drm.network.PlayerDrmNetworking", f = "PlayerDrmNetworking.kt", l = {80}, m = "getLicenseKeyData")
    public static final class C38471 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.drm.network.PlayerDrmNetworking this$0;

        public C38471(com.apple.android.music.playback.drm.network.PlayerDrmNetworking r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.drm.network.PlayerDrmNetworking.C38471> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                r10 = this;
                r10.result = r11
                int r11 = r10.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r11 = r11 | r0
                r10.label = r11
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking r0 = r10.this$0
                r7 = 0
                r8 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r9 = r10
                java.lang.Object r10 = r0.getLicenseKeyData(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                return r10
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.drm.network.PlayerDrmNetworking$performLicenseRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.drm.network.PlayerDrmNetworking", f = "PlayerDrmNetworking.kt", l = {134}, m = "performLicenseRequest")
    public static final class C38481 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        java.lang.Object L$2;
        java.lang.Object L$3;
        java.lang.Object L$4;
        java.lang.Object L$5;
        java.lang.Object L$6;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.android.music.playback.drm.network.PlayerDrmNetworking this$0;

        public C38481(com.apple.android.music.playback.drm.network.PlayerDrmNetworking r1, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.drm.network.PlayerDrmNetworking.C38481> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                r8.result = r9
                int r9 = r8.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r9 = r9 | r0
                r8.label = r9
                com.apple.android.music.playback.drm.network.PlayerDrmNetworking r0 = r8.this$0
                r5 = 0
                r6 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r7 = r8
                java.lang.Object r8 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking.access$performLicenseRequest(r0, r1, r2, r3, r4, r5, r6, r7)
                return r8
        }
    }

    public PlayerDrmNetworking(com.apple.android.music.playback.player.MediaPlayerContext r2) {
            r1 = this;
            java.lang.String r0 = "playerContext"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.playerContext = r2
            java.lang.String r2 = "PlayerDrmNetworking"
            r1.TAG = r2
            r2 = -1004(0xfffffffffffffc14, float:NaN)
            r1.CKC_STATUS_SLOT_ERROR = r2
            return
    }

    public static final /* synthetic */ java.lang.Object access$fetchKeyData(com.apple.android.music.playback.drm.network.PlayerDrmNetworking r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.playback.drm.network.PlayerDrmNetworking.DrmRequestParameters r6, kotlin.coroutines.Continuation r7) {
            java.lang.Object r0 = r0.fetchKeyData(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$performLicenseRequest(com.apple.android.music.playback.drm.network.PlayerDrmNetworking r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, com.apple.android.music.playback.drm.network.PlayerDrmNetworking.DrmRequestParameters r6, kotlin.coroutines.Continuation r7) {
            java.lang.Object r0 = r0.performLicenseRequest(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    private final com.apple.android.music.playback.drm.network.PlayerDrmNetworking.DrmRequestParameters createDrmRequestParameters(java.lang.String r1, java.lang.String r2, java.lang.String r3, boolean r4, java.lang.String r5, java.lang.String r6) throws java.io.IOException {
            r0 = this;
            r6.length()
            r3 = r2
            r2 = r1
            r1 = r5
            r5 = r6
            byte[] r0 = r0.createKeyRequestBody(r1, r2, r3, r4, r5)
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$DrmRequestParameters r2 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$DrmRequestParameters
            r2.<init>(r1, r4, r5, r0)
            return r2
    }

    private final com.google.android.exoplayer2.drm.appledrm.LicenseKeyData createKeyDataFromResponse(java.lang.String r24, byte[] r25, java.lang.String r26, java.lang.String r27, java.lang.String r28, java.lang.String r29, boolean r30, java.lang.String r31) throws java.io.IOException, com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException {
            r23 = this;
            r0 = r25
            java.lang.String r1 = "createKeyDataFromResponse() KEY_SERVER_PROTOCOL_STANDARD ckc from response is invalid: "
            java.lang.String r2 = "createKeyDataFromResponse() KEY_SERVER_PROTOCOL_SIMPLIFIED ckc from response is invalid: "
            java.util.Locale r3 = java.util.Locale.ROOT     // Catch: java.lang.Exception -> L138
            r4 = r24
            java.lang.String r3 = r4.toLowerCase(r3)     // Catch: java.lang.Exception -> L138
            java.lang.String r4 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r3, r4)     // Catch: java.lang.Exception -> L138
            java.lang.String r4 = "simplified"
            boolean r4 = r3.equals(r4)     // Catch: java.lang.Exception -> L138
            if (r4 == 0) goto La9
            gk.c$a r1 = gk.AbstractC5005c.f58899d     // Catch: java.lang.Exception -> L138
            java.lang.String r3 = new java.lang.String     // Catch: java.lang.Exception -> L138
            java.nio.charset.Charset r4 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L138
            r3.<init>(r0, r4)     // Catch: java.lang.Exception -> L138
            r1.getClass()     // Catch: java.lang.Exception -> L138
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyResponse$Companion r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyResponse.Companion     // Catch: java.lang.Exception -> L138
            bk.c r0 = r0.serializer()     // Catch: java.lang.Exception -> L138
            java.lang.Object r0 = r1.b(r0, r3)     // Catch: java.lang.Exception -> L138
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyResponse r0 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyResponse) r0     // Catch: java.lang.Exception -> L138
            int r1 = r0.getStatus()     // Catch: java.lang.Exception -> L138
            r3 = r23
            int r3 = r3.CKC_STATUS_SLOT_ERROR     // Catch: java.lang.Exception -> L138
            if (r1 == r3) goto La3
            java.lang.String r1 = r0.getCkc()     // Catch: java.lang.Exception -> L138
            int r1 = r1.length()     // Catch: java.lang.Exception -> L138
            if (r1 == 0) goto L8a
            long r14 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L138
            long r1 = r0.getRenewAfter()     // Catch: java.lang.Exception -> L138
            r3 = -1
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L5d
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L5a:
            r16 = r1
            goto L66
        L5d:
            long r1 = r0.getRenewAfter()     // Catch: java.lang.Exception -> L138
            r3 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 * r3
            long r1 = r1 + r14
            goto L5a
        L66:
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r3 = new com.google.android.exoplayer2.drm.appledrm.LicenseKeyData     // Catch: java.lang.Exception -> L138
            java.lang.String r7 = r0.getCkc()     // Catch: java.lang.Exception -> L138
            java.lang.String r8 = "simplified"
            long r12 = r0.getRenewAfter()     // Catch: java.lang.Exception -> L138
            r18 = 0
            r20 = 0
            r21 = 6144(0x1800, float:8.61E-42)
            r22 = 0
            r4 = r26
            r5 = r27
            r9 = r28
            r10 = r29
            r11 = r30
            r6 = r31
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r16, r18, r20, r21, r22)     // Catch: java.lang.Exception -> L138
            return r3
        L8a:
            r0.getCkc()     // Catch: java.lang.Exception -> L138
            java.io.IOException r1 = new java.io.IOException     // Catch: java.lang.Exception -> L138
            java.lang.String r0 = r0.getCkc()     // Catch: java.lang.Exception -> L138
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L138
            r3.<init>(r2)     // Catch: java.lang.Exception -> L138
            r3.append(r0)     // Catch: java.lang.Exception -> L138
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Exception -> L138
            r1.<init>(r0)     // Catch: java.lang.Exception -> L138
            throw r1     // Catch: java.lang.Exception -> L138
        La3:
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SlotErrorException r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SlotErrorException     // Catch: java.lang.Exception -> L138
            r0.<init>()     // Catch: java.lang.Exception -> L138
            throw r0     // Catch: java.lang.Exception -> L138
        La9:
            java.lang.String r2 = "standard"
            boolean r2 = r3.equals(r2)     // Catch: java.lang.Exception -> L138
            if (r2 == 0) goto L130
            gk.c$a r2 = gk.AbstractC5005c.f58899d     // Catch: java.lang.Exception -> L138
            java.lang.String r3 = new java.lang.String     // Catch: java.lang.Exception -> L138
            java.nio.charset.Charset r4 = Gj.C1150b.f5517b     // Catch: java.lang.Exception -> L138
            r3.<init>(r0, r4)     // Catch: java.lang.Exception -> L138
            r2.getClass()     // Catch: java.lang.Exception -> L138
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyResponse$Companion r0 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StandardProtocolKeyResponse.Companion     // Catch: java.lang.Exception -> L138
            bk.c r0 = r0.serializer()     // Catch: java.lang.Exception -> L138
            java.lang.Object r0 = r2.b(r0, r3)     // Catch: java.lang.Exception -> L138
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyResponse r0 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StandardProtocolKeyResponse) r0     // Catch: java.lang.Exception -> L138
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairplayStreamingResponse r0 = r0.getStreaming_keys()     // Catch: java.lang.Exception -> L138
            java.util.List r0 = r0.getStreaming_keys()     // Catch: java.lang.Exception -> L138
            r2 = 0
            java.lang.Object r0 = p042bi.v.e0(r2, r0)     // Catch: java.lang.Exception -> L138
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyResponse r0 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyResponse) r0     // Catch: java.lang.Exception -> L138
            if (r0 == 0) goto L128
            java.lang.String r2 = r0.getCkc()     // Catch: java.lang.Exception -> L138
            int r2 = r2.length()     // Catch: java.lang.Exception -> L138
            if (r2 == 0) goto L10f
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r1 = new com.google.android.exoplayer2.drm.appledrm.LicenseKeyData     // Catch: java.lang.Exception -> L138
            java.lang.String r5 = r0.getCkc()     // Catch: java.lang.Exception -> L138
            java.lang.String r6 = "standard"
            long r12 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L138
            r16 = 0
            r18 = 0
            r19 = 6144(0x1800, float:8.61E-42)
            r20 = 0
            r10 = -1
            r14 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r2 = r26
            r3 = r27
            r7 = r28
            r8 = r29
            r9 = r30
            r4 = r31
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r12, r14, r16, r18, r19, r20)     // Catch: java.lang.Exception -> L138
            return r1
        L10f:
            r0.getCkc()     // Catch: java.lang.Exception -> L138
            java.io.IOException r2 = new java.io.IOException     // Catch: java.lang.Exception -> L138
            java.lang.String r0 = r0.getCkc()     // Catch: java.lang.Exception -> L138
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L138
            r3.<init>(r1)     // Catch: java.lang.Exception -> L138
            r3.append(r0)     // Catch: java.lang.Exception -> L138
            java.lang.String r0 = r3.toString()     // Catch: java.lang.Exception -> L138
            r2.<init>(r0)     // Catch: java.lang.Exception -> L138
            throw r2     // Catch: java.lang.Exception -> L138
        L128:
            java.io.IOException r0 = new java.io.IOException     // Catch: java.lang.Exception -> L138
            java.lang.String r1 = "streamingKey is not available"
            r0.<init>(r1)     // Catch: java.lang.Exception -> L138
            throw r0     // Catch: java.lang.Exception -> L138
        L130:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch: java.lang.Exception -> L138
            java.lang.String r1 = "Invalid Key Protocol"
            r0.<init>(r1)     // Catch: java.lang.Exception -> L138
            throw r0     // Catch: java.lang.Exception -> L138
        L138:
            r0 = move-exception
            boolean r1 = r0 instanceof com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException
            if (r1 == 0) goto L13e
            throw r0
        L13e:
            r0.toString()
            java.io.IOException r1 = new java.io.IOException
            r1.<init>(r0)
            throw r1
    }

    private final byte[] createKeyRequestBody(java.lang.String r9, java.lang.String r10, java.lang.String r11, boolean r12, java.lang.String r13) throws java.lang.IllegalArgumentException {
            r8 = this;
            java.util.Locale r8 = java.util.Locale.ROOT
            java.lang.String r8 = r9.toLowerCase(r8)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.l.f(r8, r0)
            java.lang.String r0 = "simplified"
            boolean r0 = r8.equals(r0)
            java.lang.String r1 = "getBytes(...)"
            if (r0 == 0) goto L46
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest r2 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest
            P8.a r8 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r8 = r8.a()
            java.lang.String r3 = r8.a()
            java.lang.String r5 = java.lang.String.valueOf(r12)
            r4 = r10
            r6 = r11
            r7 = r13
            r2.<init>(r3, r4, r5, r6, r7)
            gk.c$a r8 = gk.AbstractC5005c.f58899d
            r8.getClass()
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$SimplifiedProtocolKeyRequest$Companion r9 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SimplifiedProtocolKeyRequest.Companion
            bk.c r9 = r9.serializer()
            java.lang.String r8 = r8.d(r9, r2)
            java.nio.charset.Charset r9 = Gj.C1150b.f5517b
            byte[] r8 = r8.getBytes(r9)
            kotlin.jvm.internal.l.f(r8, r1)
            return r8
        L46:
            r6 = r11
            r7 = r13
            java.lang.String r10 = "standard"
            boolean r8 = r8.equals(r10)
            if (r8 == 0) goto L82
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyRequest r8 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyRequest
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest r9 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$FairPlayStreamingRequest
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest r10 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest
            java.lang.String r11 = "0"
            r10.<init>(r11, r6, r7)
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StreamingKeyRequest[] r10 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StreamingKeyRequest[]{r10}
            java.util.ArrayList r10 = p042bi.o.v(r10)
            r9.<init>(r10)
            r8.<init>(r9)
            gk.c$a r9 = gk.AbstractC5005c.f58899d
            r9.getClass()
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$StandardProtocolKeyRequest$Companion r10 = com.apple.android.music.playback.drm.network.PlayerDrmNetworking.StandardProtocolKeyRequest.Companion
            bk.c r10 = r10.serializer()
            java.lang.String r8 = r9.d(r10, r8)
            java.nio.charset.Charset r9 = Gj.C1150b.f5517b
            byte[] r8 = r8.getBytes(r9)
            kotlin.jvm.internal.l.f(r8, r1)
            return r8
        L82:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "Invalid Key Protocol "
            java.lang.String r9 = r10.concat(r9)
            r8.<init>(r9)
            throw r8
    }

    private final java.lang.Object fetchKeyData(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, com.apple.android.music.playback.drm.network.PlayerDrmNetworking.DrmRequestParameters r12, kotlin.coroutines.Continuation<? super com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r13) throws java.io.IOException {
            r6 = this;
            boolean r0 = r13 instanceof com.apple.android.music.playback.drm.network.PlayerDrmNetworking.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r13
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$fetchKeyData$1 r0 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r13 = r0
            goto L1a
        L14:
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$fetchKeyData$1 r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$fetchKeyData$1
            r0.<init>(r6, r13)
            goto L12
        L1a:
            java.lang.Object r0 = r13.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r13.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L67
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r6 = r13.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r13.L$0
            java.lang.String r7 = (java.lang.String) r7
            p020ai.r.b(r0)     // Catch: com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException -> Lc1
            return r0
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            java.lang.Object r6 = r13.L$6
            r12 = r6
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$DrmRequestParameters r12 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking.DrmRequestParameters) r12
            java.lang.Object r6 = r13.L$5
            r11 = r6
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r6 = r13.L$4
            r10 = r6
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r6 = r13.L$3
            r9 = r6
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r6 = r13.L$2
            r8 = r6
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r6 = r13.L$1
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r13.L$0
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking r6 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking) r6
            p020ai.r.b(r0)     // Catch: com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException -> L62
            return r0
        L62:
            r0 = r10
            r2 = r11
            r5 = r12
            r12 = r9
            goto L82
        L67:
            p020ai.r.b(r0)
            r13.L$0 = r6     // Catch: com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException -> L62
            r13.L$1 = r7     // Catch: com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException -> L62
            r13.L$2 = r8     // Catch: com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException -> L62
            r13.L$3 = r9     // Catch: com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException -> L62
            r13.L$4 = r10     // Catch: com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException -> L62
            r13.L$5 = r11     // Catch: com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException -> L62
            r13.L$6 = r12     // Catch: com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException -> L62
            r13.label = r4     // Catch: com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException -> L62
            java.lang.Object r6 = r6.performLicenseRequest(r7, r8, r9, r10, r11, r12, r13)     // Catch: com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException -> L62
            if (r6 != r1) goto L81
            goto Lb9
        L81:
            return r6
        L82:
            java.lang.String r9 = r6.TAG
            r9 = r8
            r8 = r7
            java.lang.String r7 = r5.getProtocol()
            boolean r10 = r5.isOfflineKey()
            r10 = r10 ^ r4
            java.lang.String r11 = r5.getSpc()
            byte[] r7 = r6.createKeyRequestBody(r7, r8, r9, r10, r11)
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$DrmRequestParameters r7 = r5.copyWithRequestBody(r7)
            r13.L$0 = r8     // Catch: com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException -> Lbf
            r13.L$1 = r9     // Catch: com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException -> Lbf
            r10 = 0
            r13.L$2 = r10     // Catch: com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException -> Lbf
            r13.L$3 = r10     // Catch: com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException -> Lbf
            r13.L$4 = r10     // Catch: com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException -> Lbf
            r13.L$5 = r10     // Catch: com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException -> Lbf
            r13.L$6 = r10     // Catch: com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException -> Lbf
            r13.label = r3     // Catch: com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException -> Lbf
            r10 = r12
            r12 = r7
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r0
            r11 = r2
            java.lang.Object r6 = r6.performLicenseRequest(r7, r8, r9, r10, r11, r12, r13)     // Catch: com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException -> Lbb
            if (r6 != r1) goto Lba
        Lb9:
            return r1
        Lba:
            return r6
        Lbb:
            r9 = r8
            r8 = r7
        Lbd:
            r6 = r9
            goto Lc1
        Lbf:
            r7 = r8
            goto Lbd
        Lc1:
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r8 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            java.lang.String r9 = "fetchKeyData() SlotErrorException after retry for assetId: "
            java.lang.String r10 = ", keyUri: "
            java.lang.String r10 = J4.C1480w1.d(r9, r7, r10, r6)
            r12 = 4
            r13 = 0
            r9 = -84
            r11 = 0
            r8.<init>(r9, r10, r11, r12, r13)
            throw r8
    }

    private final java.lang.Object performLicenseRequest(java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, com.apple.android.music.playback.drm.network.PlayerDrmNetworking.DrmRequestParameters r19, kotlin.coroutines.Continuation<? super com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r20) throws java.io.IOException, com.apple.android.music.playback.drm.network.PlayerDrmNetworking.SlotErrorException {
            r13 = this;
            r0 = r16
            r1 = r20
            boolean r2 = r1 instanceof com.apple.android.music.playback.drm.network.PlayerDrmNetworking.C38481
            if (r2 == 0) goto L17
            r2 = r1
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$performLicenseRequest$1 r2 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking.C38481) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$performLicenseRequest$1 r2 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$performLicenseRequest$1
            r2.<init>(r13, r1)
        L1c:
            java.lang.Object r1 = r2.result
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.label
            r5 = 1
            if (r4 == 0) goto L55
            if (r4 != r5) goto L4d
            java.lang.Object r13 = r2.L$6
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$DrmRequestParameters r13 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking.DrmRequestParameters) r13
            java.lang.Object r14 = r2.L$5
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r0 = r2.L$4
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r3 = r2.L$3
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r2.L$2
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r2.L$1
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r2 = r2.L$0
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking r2 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking) r2
            p020ai.r.b(r1)
            r10 = r14
            r9 = r0
            r8 = r3
            r12 = r4
            r7 = r5
            r4 = r2
            goto L86
        L4d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L55:
            p020ai.r.b(r1)
            lb.b r1 = D1.v.e()
            byte[] r4 = r19.getRequestBody()
            r2.L$0 = r13
            r2.L$1 = r14
            r2.L$2 = r15
            r2.L$3 = r0
            r7 = r17
            r2.L$4 = r7
            r8 = r18
            r2.L$5 = r8
            r9 = r19
            r2.L$6 = r9
            r2.label = r5
            bi.y r5 = p042bi.y.f36259a
            java.io.Serializable r1 = p516zb.h.a(r1, r0, r4, r5, r2)
            if (r1 != r3) goto L7f
            return r3
        L7f:
            r4 = r13
            r12 = r15
            r10 = r8
            r13 = r9
            r8 = r0
            r9 = r7
            r7 = r14
        L86:
            r6 = r1
            byte[] r6 = (byte[]) r6
            java.lang.String r14 = r4.TAG
            int r14 = r6.length
            java.lang.String r5 = r13.getProtocol()
            boolean r11 = r13.isOfflineKey()
            com.google.android.exoplayer2.drm.appledrm.LicenseKeyData r13 = r4.createKeyDataFromResponse(r5, r6, r7, r8, r9, r10, r11, r12)
            return r13
    }

    @Override // com.apple.android.music.playback.drm.network.DrmNetworking
    public java.lang.Object getCertificateData(java.lang.String r7, kotlin.coroutines.Continuation<? super com.apple.android.music.playback.drm.model.CertificateData> r8) throws com.apple.android.music.playback.drm.exceptions.DrmCertificateException, com.apple.android.music.playback.model.NetworkConnectionDeniedException {
            r6 = this;
            boolean r0 = r8 instanceof com.apple.android.music.playback.drm.network.PlayerDrmNetworking.C38461
            if (r0 == 0) goto L13
            r0 = r8
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$getCertificateData$1 r0 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking.C38461) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$getCertificateData$1 r0 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$getCertificateData$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r6 = r0.L$1
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r0.L$0
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking r6 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking) r6
            p020ai.r.b(r8)     // Catch: java.lang.Exception -> L30
            goto L56
        L30:
            r0 = move-exception
            r8 = r0
            goto L68
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            p020ai.r.b(r8)
            com.apple.android.music.playback.player.MediaPlayerContext r8 = r6.playerContext
            boolean r8 = r8.canMakeNetworkRequestWithCurrentConditions()
            if (r8 == 0) goto L98
            D1.v.e()     // Catch: java.lang.Exception -> L30
            r0.L$0 = r6     // Catch: java.lang.Exception -> L30
            r0.L$1 = r7     // Catch: java.lang.Exception -> L30
            r0.label = r3     // Catch: java.lang.Exception -> L30
            java.io.Serializable r8 = p516zb.d.a(r7, r0)     // Catch: java.lang.Exception -> L30
            if (r8 != r1) goto L56
            return r1
        L56:
            byte[] r8 = (byte[]) r8     // Catch: java.lang.Exception -> L30
            com.apple.android.music.playback.drm.model.CertificateData r0 = new com.apple.android.music.playback.drm.model.CertificateData     // Catch: java.lang.Exception -> L30
            r1 = 2
            java.lang.String r8 = android.util.Base64.encodeToString(r8, r1)     // Catch: java.lang.Exception -> L30
            java.lang.String r1 = "encodeToString(...)"
            kotlin.jvm.internal.l.f(r8, r1)     // Catch: java.lang.Exception -> L30
            r0.<init>(r8)     // Catch: java.lang.Exception -> L30
            return r0
        L68:
            boolean r0 = r8 instanceof java.util.concurrent.CancellationException
            if (r0 != 0) goto L97
            boolean r0 = r8 instanceof com.apple.android.music.playback.drm.exceptions.DrmCertificateException
            if (r0 == 0) goto L71
            throw r8
        L71:
            java.lang.String r6 = r6.TAG
            r8.toString()
            com.apple.android.music.playback.drm.exceptions.DrmCertificateException r0 = new com.apple.android.music.playback.drm.exceptions.DrmCertificateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r1 = "Unknown exception occurred at getCertificateData for certificateUrl: "
            r6.<init>(r1)
            r6.append(r7)
            java.lang.String r7 = ". "
            r6.append(r7)
            r6.append(r8)
            java.lang.String r2 = r6.toString()
            r1 = -80
            r3 = 0
            r4 = 4
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
        L97:
            throw r8
        L98:
            com.apple.android.music.playback.model.NetworkConnectionDeniedException r6 = new com.apple.android.music.playback.model.NetworkConnectionDeniedException
            r6.<init>()
            throw r6
    }

    @Override // com.apple.android.music.playback.drm.network.DrmNetworking
    public java.lang.Object getLicenseKeyData(java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, boolean r17, java.lang.String r18, java.lang.String r19, kotlin.coroutines.Continuation<? super com.google.android.exoplayer2.drm.appledrm.LicenseKeyData> r20) throws com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException, com.apple.android.music.playback.model.NetworkConnectionDeniedException {
            r11 = this;
            r0 = r20
            boolean r2 = r0 instanceof com.apple.android.music.playback.drm.network.PlayerDrmNetworking.C38471
            if (r2 == 0) goto L16
            r2 = r0
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$getLicenseKeyData$1 r2 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking.C38471) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r2.label = r3
        L14:
            r8 = r2
            goto L1c
        L16:
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$getLicenseKeyData$1 r2 = new com.apple.android.music.playback.drm.network.PlayerDrmNetworking$getLicenseKeyData$1
            r2.<init>(r11, r0)
            goto L14
        L1c:
            java.lang.Object r0 = r8.result
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r8.label
            r10 = 1
            if (r2 == 0) goto L45
            if (r2 != r10) goto L3d
            java.lang.Object r1 = r8.L$3
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r2 = r8.L$2
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r8.L$1
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r8.L$0
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking r4 = (com.apple.android.music.playback.drm.network.PlayerDrmNetworking) r4
            p020ai.r.b(r0)     // Catch: java.lang.Exception -> L3b
            return r0
        L3b:
            r0 = move-exception
            goto L7e
        L3d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L45:
            p020ai.r.b(r0)
            com.apple.android.music.playback.player.MediaPlayerContext r0 = r11.playerContext
            boolean r0 = r0.canMakeNetworkRequestWithCurrentConditions()
            if (r0 == 0) goto Lb9
            r1 = r11
            r3 = r13
            r6 = r14
            r4 = r15
            r7 = r16
            r5 = r17
            r2 = r18
            com.apple.android.music.playback.drm.network.PlayerDrmNetworking$DrmRequestParameters r7 = r1.createDrmRequestParameters(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L78
            r8.L$0 = r11     // Catch: java.lang.Exception -> L78
            r8.L$1 = r12     // Catch: java.lang.Exception -> L78
            r8.L$2 = r13     // Catch: java.lang.Exception -> L78
            r2 = r18
            r8.L$3 = r2     // Catch: java.lang.Exception -> L78
            r8.label = r10     // Catch: java.lang.Exception -> L78
            r1 = r11
            r4 = r12
            r3 = r13
            r5 = r15
            r6 = r19
            java.lang.Object r0 = r1.fetchKeyData(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L78
            if (r0 != r9) goto L77
            return r9
        L77:
            return r0
        L78:
            r0 = move-exception
            r4 = r11
            r3 = r12
            r2 = r13
            r1 = r18
        L7e:
            boolean r5 = r0 instanceof java.util.concurrent.CancellationException
            if (r5 != 0) goto Lb8
            boolean r5 = r0 instanceof com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            if (r5 == 0) goto L87
            throw r0
        L87:
            java.lang.String r4 = r4.TAG
            r0.toString()
            com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException r4 = new com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException
            java.lang.String r5 = "Unknown exception occurred at getLicenseKeyData() for assetId: "
            java.lang.String r6 = ", keyUri: "
            java.lang.String r7 = ", licenseKeyServerUrl: "
            java.lang.StringBuilder r1 = A6.m.b(r5, r1, r6, r2, r7)
            r1.append(r3)
            java.lang.String r2 = ". "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 4
            r2 = 0
            r3 = -82
            r5 = 0
            r13 = r0
            r15 = r1
            r16 = r2
            r12 = r3
            r11 = r4
            r14 = r5
            r11.<init>(r12, r13, r14, r15, r16)
            r0 = r11
            throw r0
        Lb8:
            throw r0
        Lb9:
            com.apple.android.music.playback.model.NetworkConnectionDeniedException r0 = new com.apple.android.music.playback.model.NetworkConnectionDeniedException
            r0.<init>()
            throw r0
    }
}
