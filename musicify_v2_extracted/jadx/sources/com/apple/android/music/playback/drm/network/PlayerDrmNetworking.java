package com.apple.android.music.playback.drm.network;

import A6.m;
import F9.j;
import G4.A;
import Gj.C1150b;
import I.W;
import I3.C1283d;
import J3.B;
import J3.C;
import J4.C1480w1;
import Ji.e;
import android.util.Base64;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.drm.exceptions.DrmCertificateException;
import com.apple.android.music.playback.drm.exceptions.DrmLicenseKeyException;
import com.apple.android.music.playback.drm.model.CertificateData;
import com.apple.android.music.playback.model.NetworkConnectionDeniedException;
import com.apple.android.music.playback.player.MediaPlayerContext;
import com.google.android.exoplayer2.drm.appledrm.LicenseKeyData;
import ek.b;
import fk.C4962e;
import fk.k0;
import gk.AbstractC5005c;
import gk.q;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.o;
import p042bi.v;
import p042bi.x;
import p042bi.y;
import p044bk.c;
import p044bk.h;
import p129fi.a;
import p242la.C5335f0;
import p516zb.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\r\u0018\u00002\u00020\u0001:\n'()*+,-./0B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\u000fJN\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\u001aJ>\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u0010\u001fJ>\u0010 \u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u0010\u001fJ8\u0010!\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0007H\u0002J0\u0010#\u001a\u00020$2\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u0007H\u0002JH\u0010%\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010&\u001a\u00020$2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking;", "Lcom/apple/android/music/playback/drm/network/DrmNetworking;", "playerContext", "Lcom/apple/android/music/playback/player/MediaPlayerContext;", "<init>", "(Lcom/apple/android/music/playback/player/MediaPlayerContext;)V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "CKC_STATUS_SLOT_ERROR", "", "getCertificateData", "Lcom/apple/android/music/playback/drm/model/CertificateData;", "certificateUrl", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLicenseKeyData", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "licenseKeyServerUrl", "keyUri", "keyServerProtocol", "keyFormatVersion", "spc", "isOfflineKey", "", "assetId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchKeyData", "keyServerUrl", "params", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performLicenseRequest", "createDrmRequestParameters", "protocol", "createKeyRequestBody", "", "createKeyDataFromResponse", "responseBody", "DrmRequestParameters", "SimplifiedProtocolKeyRequest", "SimplifiedProtocolKeyResponse", "StandardProtocolKeyRequest", "FairPlayStreamingRequest", "StreamingKeyRequest", "StandardProtocolKeyResponse", "FairplayStreamingResponse", "StreamingKeyResponse", "SlotErrorException", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlayerDrmNetworking implements DrmNetworking {
    private final int CKC_STATUS_SLOT_ERROR;
    private final String TAG;
    private final MediaPlayerContext playerContext;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$DrmRequestParameters;", "", "protocol", "", "isOfflineKey", "", "spc", "requestBody", "", "<init>", "(Ljava/lang/String;ZLjava/lang/String;[B)V", "getProtocol", "()Ljava/lang/String;", "()Z", "getSpc", "getRequestBody", "()[B", "copyWithRequestBody", "newRequestBody", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DrmRequestParameters {
        private final boolean isOfflineKey;
        private final String protocol;
        private final byte[] requestBody;
        private final String spc;

        public DrmRequestParameters(String protocol, boolean z10, String spc, byte[] requestBody) {
            l.g(protocol, "protocol");
            l.g(spc, "spc");
            l.g(requestBody, "requestBody");
            this.protocol = protocol;
            this.isOfflineKey = z10;
            this.spc = spc;
            this.requestBody = requestBody;
        }

        public static /* synthetic */ DrmRequestParameters copy$default(DrmRequestParameters drmRequestParameters, String str, boolean z10, String str2, byte[] bArr, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = drmRequestParameters.protocol;
            }
            if ((i10 & 2) != 0) {
                z10 = drmRequestParameters.isOfflineKey;
            }
            if ((i10 & 4) != 0) {
                str2 = drmRequestParameters.spc;
            }
            if ((i10 & 8) != 0) {
                bArr = drmRequestParameters.requestBody;
            }
            return drmRequestParameters.copy(str, z10, str2, bArr);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getProtocol() {
            return this.protocol;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsOfflineKey() {
            return this.isOfflineKey;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSpc() {
            return this.spc;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final byte[] getRequestBody() {
            return this.requestBody;
        }

        public final DrmRequestParameters copy(String protocol, boolean isOfflineKey, String spc, byte[] requestBody) {
            l.g(protocol, "protocol");
            l.g(spc, "spc");
            l.g(requestBody, "requestBody");
            return new DrmRequestParameters(protocol, isOfflineKey, spc, requestBody);
        }

        public final DrmRequestParameters copyWithRequestBody(byte[] newRequestBody) {
            l.g(newRequestBody, "newRequestBody");
            return new DrmRequestParameters(this.protocol, this.isOfflineKey, this.spc, newRequestBody);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DrmRequestParameters)) {
                return false;
            }
            DrmRequestParameters drmRequestParameters = (DrmRequestParameters) other;
            return l.c(this.protocol, drmRequestParameters.protocol) && this.isOfflineKey == drmRequestParameters.isOfflineKey && l.c(this.spc, drmRequestParameters.spc) && l.c(this.requestBody, drmRequestParameters.requestBody);
        }

        public final String getProtocol() {
            return this.protocol;
        }

        public final byte[] getRequestBody() {
            return this.requestBody;
        }

        public final String getSpc() {
            return this.spc;
        }

        public int hashCode() {
            return Arrays.hashCode(this.requestBody) + C.a(j.b(this.protocol.hashCode() * 31, 31, this.isOfflineKey), 31, this.spc);
        }

        public final boolean isOfflineKey() {
            return this.isOfflineKey;
        }

        public String toString() {
            String str = this.protocol;
            boolean z10 = this.isOfflineKey;
            String str2 = this.spc;
            String string = Arrays.toString(this.requestBody);
            StringBuilder sb2 = new StringBuilder("DrmRequestParameters(protocol=");
            sb2.append(str);
            sb2.append(", isOfflineKey=");
            sb2.append(z10);
            sb2.append(", spc=");
            return C1283d.e(sb2, str2, ", requestBody=", string, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002'&B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\"\u0012\u0004\b$\u0010%\u001a\u0004\b#\u0010\u0016¨\u0006("}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;", "", "", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyRequest;", "streaming_keys", "<init>", "(Ljava/util/List;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/List;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getStreaming_keys", "getStreaming_keys$annotations", "()V", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @h
    public static final /* data */ class FairPlayStreamingRequest {
        private final List<StreamingKeyRequest> streaming_keys;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final c<Object>[] $childSerializers = {new C4962e(PlayerDrmNetworking$StreamingKeyRequest$$serializer.INSTANCE)};

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;", "serializer", "()Lbk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final c<FairPlayStreamingRequest> serializer() {
                return PlayerDrmNetworking$FairPlayStreamingRequest$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }
        }

        public /* synthetic */ FairPlayStreamingRequest(int i10, List list, k0 k0Var) {
            if (1 == (i10 & 1)) {
                this.streaming_keys = list;
            } else {
                e.h(i10, 1, PlayerDrmNetworking$FairPlayStreamingRequest$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FairPlayStreamingRequest copy$default(FairPlayStreamingRequest fairPlayStreamingRequest, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                list = fairPlayStreamingRequest.streaming_keys;
            }
            return fairPlayStreamingRequest.copy(list);
        }

        public final List<StreamingKeyRequest> component1() {
            return this.streaming_keys;
        }

        public final FairPlayStreamingRequest copy(List<StreamingKeyRequest> streaming_keys) {
            l.g(streaming_keys, "streaming_keys");
            return new FairPlayStreamingRequest(streaming_keys);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FairPlayStreamingRequest) && l.c(this.streaming_keys, ((FairPlayStreamingRequest) other).streaming_keys);
        }

        public final List<StreamingKeyRequest> getStreaming_keys() {
            return this.streaming_keys;
        }

        public int hashCode() {
            return this.streaming_keys.hashCode();
        }

        public String toString() {
            return "FairPlayStreamingRequest(streaming_keys=" + this.streaming_keys + ")";
        }

        public FairPlayStreamingRequest(List<StreamingKeyRequest> streaming_keys) {
            l.g(streaming_keys, "streaming_keys");
            this.streaming_keys = streaming_keys;
        }

        public static /* synthetic */ void getStreaming_keys$annotations() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002+*B!\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB3\b\u0010\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0007\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J*\u0010\u001a\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0019J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010$\u0012\u0004\b&\u0010'\u001a\u0004\b%\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u0019¨\u0006,"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;", "", "", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;", "streaming_keys", "", "version", "<init>", "(Ljava/util/List;I)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/List;ILfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/util/List;", "component2", "()I", "copy", "(Ljava/util/List;I)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getStreaming_keys", "getStreaming_keys$annotations", "()V", "I", "getVersion", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @h
    @q
    public static final /* data */ class FairplayStreamingResponse {
        private final List<StreamingKeyResponse> streaming_keys;
        private final int version;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final c<Object>[] $childSerializers = {new C4962e(PlayerDrmNetworking$StreamingKeyResponse$$serializer.INSTANCE), null};

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;", "serializer", "()Lbk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final c<FairplayStreamingResponse> serializer() {
                return PlayerDrmNetworking$FairplayStreamingResponse$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public FairplayStreamingResponse() {
            this((List) null, 0, 3, (C5263g) (0 == true ? 1 : 0));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ FairplayStreamingResponse copy$default(FairplayStreamingResponse fairplayStreamingResponse, List list, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                list = fairplayStreamingResponse.streaming_keys;
            }
            if ((i11 & 2) != 0) {
                i10 = fairplayStreamingResponse.version;
            }
            return fairplayStreamingResponse.copy(list, i10);
        }

        public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(FairplayStreamingResponse self, b output, p088dk.e serialDesc) {
            c<Object>[] cVarArr = $childSerializers;
            if (output.u0(serialDesc) || !l.c(self.streaming_keys, x.f36258a)) {
                output.v(serialDesc, 0, cVarArr[0], self.streaming_keys);
            }
            if (!output.u0(serialDesc) && self.version == 0) {
                return;
            }
            output.Y(1, self.version, serialDesc);
        }

        public final List<StreamingKeyResponse> component1() {
            return this.streaming_keys;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getVersion() {
            return this.version;
        }

        public final FairplayStreamingResponse copy(List<StreamingKeyResponse> streaming_keys, int version) {
            l.g(streaming_keys, "streaming_keys");
            return new FairplayStreamingResponse(streaming_keys, version);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FairplayStreamingResponse)) {
                return false;
            }
            FairplayStreamingResponse fairplayStreamingResponse = (FairplayStreamingResponse) other;
            return l.c(this.streaming_keys, fairplayStreamingResponse.streaming_keys) && this.version == fairplayStreamingResponse.version;
        }

        public final List<StreamingKeyResponse> getStreaming_keys() {
            return this.streaming_keys;
        }

        public final int getVersion() {
            return this.version;
        }

        public int hashCode() {
            return Integer.hashCode(this.version) + (this.streaming_keys.hashCode() * 31);
        }

        public String toString() {
            return "FairplayStreamingResponse(streaming_keys=" + this.streaming_keys + ", version=" + this.version + ")";
        }

        public /* synthetic */ FairplayStreamingResponse(int i10, List list, int i11, k0 k0Var) {
            this.streaming_keys = (i10 & 1) == 0 ? x.f36258a : list;
            if ((i10 & 2) == 0) {
                this.version = 0;
            } else {
                this.version = i11;
            }
        }

        public FairplayStreamingResponse(List<StreamingKeyResponse> streaming_keys, int i10) {
            l.g(streaming_keys, "streaming_keys");
            this.streaming_keys = streaming_keys;
            this.version = i10;
        }

        public /* synthetic */ FairplayStreamingResponse(List list, int i10, int i11, C5263g c5263g) {
            this((i11 & 1) != 0 ? x.f36258a : list, (i11 & 2) != 0 ? 0 : i10);
        }

        public static /* synthetic */ void getStreaming_keys$annotations() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002.-B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tBM\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019JB\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b*\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b+\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b,\u0010\u0019¨\u0006/"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyRequest;", "", "", "guid", "adamId", "offline", "keyUri", "spc", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyRequest;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyRequest;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getGuid", "getAdamId", "getOffline", "getKeyUri", "getSpc", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @h
    public static final /* data */ class SimplifiedProtocolKeyRequest {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String adamId;
        private final String guid;
        private final String keyUri;
        private final String offline;
        private final String spc;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyRequest$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyRequest;", "serializer", "()Lbk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final c<SimplifiedProtocolKeyRequest> serializer() {
                return PlayerDrmNetworking$SimplifiedProtocolKeyRequest$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }
        }

        public /* synthetic */ SimplifiedProtocolKeyRequest(int i10, String str, String str2, String str3, String str4, String str5, k0 k0Var) {
            if (31 != (i10 & 31)) {
                e.h(i10, 31, PlayerDrmNetworking$SimplifiedProtocolKeyRequest$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this.guid = str;
            this.adamId = str2;
            this.offline = str3;
            this.keyUri = str4;
            this.spc = str5;
        }

        public static /* synthetic */ SimplifiedProtocolKeyRequest copy$default(SimplifiedProtocolKeyRequest simplifiedProtocolKeyRequest, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = simplifiedProtocolKeyRequest.guid;
            }
            if ((i10 & 2) != 0) {
                str2 = simplifiedProtocolKeyRequest.adamId;
            }
            if ((i10 & 4) != 0) {
                str3 = simplifiedProtocolKeyRequest.offline;
            }
            if ((i10 & 8) != 0) {
                str4 = simplifiedProtocolKeyRequest.keyUri;
            }
            if ((i10 & 16) != 0) {
                str5 = simplifiedProtocolKeyRequest.spc;
            }
            String str6 = str5;
            String str7 = str3;
            return simplifiedProtocolKeyRequest.copy(str, str2, str7, str4, str6);
        }

        public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(SimplifiedProtocolKeyRequest self, b output, p088dk.e serialDesc) {
            output.w0(serialDesc, 0, self.guid);
            output.w0(serialDesc, 1, self.adamId);
            output.w0(serialDesc, 2, self.offline);
            output.w0(serialDesc, 3, self.keyUri);
            output.w0(serialDesc, 4, self.spc);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGuid() {
            return this.guid;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAdamId() {
            return this.adamId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOffline() {
            return this.offline;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getKeyUri() {
            return this.keyUri;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getSpc() {
            return this.spc;
        }

        public final SimplifiedProtocolKeyRequest copy(String guid, String adamId, String offline, String keyUri, String spc) {
            l.g(guid, "guid");
            l.g(adamId, "adamId");
            l.g(offline, "offline");
            l.g(keyUri, "keyUri");
            l.g(spc, "spc");
            return new SimplifiedProtocolKeyRequest(guid, adamId, offline, keyUri, spc);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SimplifiedProtocolKeyRequest)) {
                return false;
            }
            SimplifiedProtocolKeyRequest simplifiedProtocolKeyRequest = (SimplifiedProtocolKeyRequest) other;
            return l.c(this.guid, simplifiedProtocolKeyRequest.guid) && l.c(this.adamId, simplifiedProtocolKeyRequest.adamId) && l.c(this.offline, simplifiedProtocolKeyRequest.offline) && l.c(this.keyUri, simplifiedProtocolKeyRequest.keyUri) && l.c(this.spc, simplifiedProtocolKeyRequest.spc);
        }

        public final String getAdamId() {
            return this.adamId;
        }

        public final String getGuid() {
            return this.guid;
        }

        public final String getKeyUri() {
            return this.keyUri;
        }

        public final String getOffline() {
            return this.offline;
        }

        public final String getSpc() {
            return this.spc;
        }

        public int hashCode() {
            return this.spc.hashCode() + C.a(C.a(C.a(this.guid.hashCode() * 31, 31, this.adamId), 31, this.offline), 31, this.keyUri);
        }

        public String toString() {
            String str = this.guid;
            String str2 = this.adamId;
            String str3 = this.offline;
            String str4 = this.keyUri;
            String str5 = this.spc;
            StringBuilder sbB = m.b("SimplifiedProtocolKeyRequest(guid=", str, ", adamId=", str2, ", offline=");
            A.c(sbB, str3, ", keyUri=", str4, ", spc=");
            return B.a(sbB, str5, ")");
        }

        public SimplifiedProtocolKeyRequest(String guid, String adamId, String offline, String keyUri, String spc) {
            l.g(guid, "guid");
            l.g(adamId, "adamId");
            l.g(offline, "offline");
            l.g(keyUri, "keyUri");
            l.g(spc, "spc");
            this.guid = guid;
            this.adamId = adamId;
            this.offline = offline;
            this.keyUri = keyUri;
            this.spc = spc;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000210B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nB=\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0019J8\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\u001bJ\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0019J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u001bR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010+\u0012\u0004\b-\u0010.\u001a\u0004\b,\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b/\u0010\u0019¨\u00062"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;", "", "", "version", "", "ckc", "", "renewAfter", EmojiClass.COLUMN_EMOJI_STATUS, "<init>", "(ILjava/lang/String;JI)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(IILjava/lang/String;JILfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;Lek/b;Ldk/e;)V", "write$Self", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()J", "component4", "copy", "(ILjava/lang/String;JI)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getVersion", "Ljava/lang/String;", "getCkc", "J", "getRenewAfter", "getRenewAfter$annotations", "()V", "getStatus", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @h
    @q
    public static final /* data */ class SimplifiedProtocolKeyResponse {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String ckc;
        private final long renewAfter;
        private final int status;
        private final int version;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SimplifiedProtocolKeyResponse;", "serializer", "()Lbk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final c<SimplifiedProtocolKeyResponse> serializer() {
                return PlayerDrmNetworking$SimplifiedProtocolKeyResponse$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }
        }

        public SimplifiedProtocolKeyResponse() {
            this(0, (String) null, 0L, 0, 15, (C5263g) null);
        }

        public static /* synthetic */ SimplifiedProtocolKeyResponse copy$default(SimplifiedProtocolKeyResponse simplifiedProtocolKeyResponse, int i10, String str, long j10, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = simplifiedProtocolKeyResponse.version;
            }
            if ((i12 & 2) != 0) {
                str = simplifiedProtocolKeyResponse.ckc;
            }
            if ((i12 & 4) != 0) {
                j10 = simplifiedProtocolKeyResponse.renewAfter;
            }
            if ((i12 & 8) != 0) {
                i11 = simplifiedProtocolKeyResponse.status;
            }
            int i13 = i11;
            return simplifiedProtocolKeyResponse.copy(i10, str, j10, i13);
        }

        public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(SimplifiedProtocolKeyResponse self, b output, p088dk.e serialDesc) {
            if (output.u0(serialDesc) || self.version != 0) {
                output.Y(0, self.version, serialDesc);
            }
            if (output.u0(serialDesc) || !l.c(self.ckc, "")) {
                output.w0(serialDesc, 1, self.ckc);
            }
            if (output.u0(serialDesc) || self.renewAfter != -1) {
                output.S(serialDesc, 2, self.renewAfter);
            }
            if (!output.u0(serialDesc) && self.status == 0) {
                return;
            }
            output.Y(3, self.status, serialDesc);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getVersion() {
            return this.version;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCkc() {
            return this.ckc;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getRenewAfter() {
            return this.renewAfter;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getStatus() {
            return this.status;
        }

        public final SimplifiedProtocolKeyResponse copy(int version, String ckc, long renewAfter, int status) {
            l.g(ckc, "ckc");
            return new SimplifiedProtocolKeyResponse(version, ckc, renewAfter, status);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SimplifiedProtocolKeyResponse)) {
                return false;
            }
            SimplifiedProtocolKeyResponse simplifiedProtocolKeyResponse = (SimplifiedProtocolKeyResponse) other;
            return this.version == simplifiedProtocolKeyResponse.version && l.c(this.ckc, simplifiedProtocolKeyResponse.ckc) && this.renewAfter == simplifiedProtocolKeyResponse.renewAfter && this.status == simplifiedProtocolKeyResponse.status;
        }

        public final String getCkc() {
            return this.ckc;
        }

        public final long getRenewAfter() {
            return this.renewAfter;
        }

        public final int getStatus() {
            return this.status;
        }

        public final int getVersion() {
            return this.version;
        }

        public int hashCode() {
            return Integer.hashCode(this.status) + F9.h.b(C.a(Integer.hashCode(this.version) * 31, 31, this.ckc), 31, this.renewAfter);
        }

        public String toString() {
            return "SimplifiedProtocolKeyResponse(version=" + this.version + ", ckc=" + this.ckc + ", renewAfter=" + this.renewAfter + ", status=" + this.status + ")";
        }

        public /* synthetic */ SimplifiedProtocolKeyResponse(int i10, int i11, String str, long j10, int i12, k0 k0Var) {
            if ((i10 & 1) == 0) {
                this.version = 0;
            } else {
                this.version = i11;
            }
            if ((i10 & 2) == 0) {
                this.ckc = "";
            } else {
                this.ckc = str;
            }
            if ((i10 & 4) == 0) {
                this.renewAfter = -1L;
            } else {
                this.renewAfter = j10;
            }
            if ((i10 & 8) == 0) {
                this.status = 0;
            } else {
                this.status = i12;
            }
        }

        public SimplifiedProtocolKeyResponse(int i10, String ckc, long j10, int i11) {
            l.g(ckc, "ckc");
            this.version = i10;
            this.ckc = ckc;
            this.renewAfter = j10;
            this.status = i11;
        }

        public /* synthetic */ SimplifiedProtocolKeyResponse(int i10, String str, long j10, int i11, int i12, C5263g c5263g) {
            this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? "" : str, (i12 & 4) != 0 ? -1L : j10, (i12 & 8) != 0 ? 0 : i11);
        }

        public static /* synthetic */ void getRenewAfter$annotations() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$SlotErrorException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SlotErrorException extends Exception {
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002&%B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u0015¨\u0006'"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyRequest;", "", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;", "fairplay_streaming_request", "<init>", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyRequest;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;", "copy", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyRequest;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairPlayStreamingRequest;", "getFairplay_streaming_request", "getFairplay_streaming_request$annotations", "()V", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @h
    public static final /* data */ class StandardProtocolKeyRequest {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final FairPlayStreamingRequest fairplay_streaming_request;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyRequest$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyRequest;", "serializer", "()Lbk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final c<StandardProtocolKeyRequest> serializer() {
                return PlayerDrmNetworking$StandardProtocolKeyRequest$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }
        }

        public /* synthetic */ StandardProtocolKeyRequest(int i10, FairPlayStreamingRequest fairPlayStreamingRequest, k0 k0Var) {
            if (1 == (i10 & 1)) {
                this.fairplay_streaming_request = fairPlayStreamingRequest;
            } else {
                e.h(i10, 1, PlayerDrmNetworking$StandardProtocolKeyRequest$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
        }

        public static /* synthetic */ StandardProtocolKeyRequest copy$default(StandardProtocolKeyRequest standardProtocolKeyRequest, FairPlayStreamingRequest fairPlayStreamingRequest, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                fairPlayStreamingRequest = standardProtocolKeyRequest.fairplay_streaming_request;
            }
            return standardProtocolKeyRequest.copy(fairPlayStreamingRequest);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FairPlayStreamingRequest getFairplay_streaming_request() {
            return this.fairplay_streaming_request;
        }

        public final StandardProtocolKeyRequest copy(FairPlayStreamingRequest fairplay_streaming_request) {
            l.g(fairplay_streaming_request, "fairplay_streaming_request");
            return new StandardProtocolKeyRequest(fairplay_streaming_request);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StandardProtocolKeyRequest) && l.c(this.fairplay_streaming_request, ((StandardProtocolKeyRequest) other).fairplay_streaming_request);
        }

        public final FairPlayStreamingRequest getFairplay_streaming_request() {
            return this.fairplay_streaming_request;
        }

        public int hashCode() {
            return this.fairplay_streaming_request.hashCode();
        }

        public String toString() {
            return "StandardProtocolKeyRequest(fairplay_streaming_request=" + this.fairplay_streaming_request + ")";
        }

        public StandardProtocolKeyRequest(FairPlayStreamingRequest fairplay_streaming_request) {
            l.g(fairplay_streaming_request, "fairplay_streaming_request");
            this.fairplay_streaming_request = fairplay_streaming_request;
        }

        public static /* synthetic */ void getFairplay_streaming_request$annotations() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 %2\u00020\u0001:\u0002&%B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u0015¨\u0006'"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyResponse;", "", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;", "streaming_keys", "<init>", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyResponse;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;", "copy", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyResponse;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$FairplayStreamingResponse;", "getStreaming_keys", "getStreaming_keys$annotations", "()V", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @h
    @q
    public static final /* data */ class StandardProtocolKeyResponse {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final FairplayStreamingResponse streaming_keys;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StandardProtocolKeyResponse;", "serializer", "()Lbk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final c<StandardProtocolKeyResponse> serializer() {
                return PlayerDrmNetworking$StandardProtocolKeyResponse$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public StandardProtocolKeyResponse() {
            this((FairplayStreamingResponse) null, 1, (C5263g) (0 == true ? 1 : 0));
        }

        public static /* synthetic */ StandardProtocolKeyResponse copy$default(StandardProtocolKeyResponse standardProtocolKeyResponse, FairplayStreamingResponse fairplayStreamingResponse, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                fairplayStreamingResponse = standardProtocolKeyResponse.streaming_keys;
            }
            return standardProtocolKeyResponse.copy(fairplayStreamingResponse);
        }

        public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(StandardProtocolKeyResponse self, b output, p088dk.e serialDesc) {
            if (!output.u0(serialDesc) && l.c(self.streaming_keys, new FairplayStreamingResponse(x.f36258a, 0))) {
                return;
            }
            output.v(serialDesc, 0, PlayerDrmNetworking$FairplayStreamingResponse$$serializer.INSTANCE, self.streaming_keys);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final FairplayStreamingResponse getStreaming_keys() {
            return this.streaming_keys;
        }

        public final StandardProtocolKeyResponse copy(FairplayStreamingResponse streaming_keys) {
            l.g(streaming_keys, "streaming_keys");
            return new StandardProtocolKeyResponse(streaming_keys);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StandardProtocolKeyResponse) && l.c(this.streaming_keys, ((StandardProtocolKeyResponse) other).streaming_keys);
        }

        public final FairplayStreamingResponse getStreaming_keys() {
            return this.streaming_keys;
        }

        public int hashCode() {
            return this.streaming_keys.hashCode();
        }

        public String toString() {
            return "StandardProtocolKeyResponse(streaming_keys=" + this.streaming_keys + ")";
        }

        public /* synthetic */ StandardProtocolKeyResponse(int i10, FairplayStreamingResponse fairplayStreamingResponse, k0 k0Var) {
            if ((i10 & 1) == 0) {
                this.streaming_keys = new FairplayStreamingResponse(x.f36258a, 0);
            } else {
                this.streaming_keys = fairplayStreamingResponse;
            }
        }

        public StandardProtocolKeyResponse(FairplayStreamingResponse streaming_keys) {
            l.g(streaming_keys, "streaming_keys");
            this.streaming_keys = streaming_keys;
        }

        public /* synthetic */ StandardProtocolKeyResponse(FairplayStreamingResponse fairplayStreamingResponse, int i10, C5263g c5263g) {
            this((i10 & 1) != 0 ? new FairplayStreamingResponse(x.f36258a, 0) : fairplayStreamingResponse);
        }

        public static /* synthetic */ void getStreaming_keys$annotations() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002('B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J.\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010\u0017¨\u0006)"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyRequest;", "", "", "id", "uri", "spc", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyRequest;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyRequest;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getUri", "getSpc", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @h
    public static final /* data */ class StreamingKeyRequest {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String id;
        private final String spc;
        private final String uri;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyRequest$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyRequest;", "serializer", "()Lbk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final c<StreamingKeyRequest> serializer() {
                return PlayerDrmNetworking$StreamingKeyRequest$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }
        }

        public /* synthetic */ StreamingKeyRequest(int i10, String str, String str2, String str3, k0 k0Var) {
            if (7 != (i10 & 7)) {
                e.h(i10, 7, PlayerDrmNetworking$StreamingKeyRequest$$serializer.INSTANCE.getDescriptor());
                throw null;
            }
            this.id = str;
            this.uri = str2;
            this.spc = str3;
        }

        public static /* synthetic */ StreamingKeyRequest copy$default(StreamingKeyRequest streamingKeyRequest, String str, String str2, String str3, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = streamingKeyRequest.id;
            }
            if ((i10 & 2) != 0) {
                str2 = streamingKeyRequest.uri;
            }
            if ((i10 & 4) != 0) {
                str3 = streamingKeyRequest.spc;
            }
            return streamingKeyRequest.copy(str, str2, str3);
        }

        public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(StreamingKeyRequest self, b output, p088dk.e serialDesc) {
            output.w0(serialDesc, 0, self.id);
            output.w0(serialDesc, 1, self.uri);
            output.w0(serialDesc, 2, self.spc);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUri() {
            return this.uri;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSpc() {
            return this.spc;
        }

        public final StreamingKeyRequest copy(String id2, String uri, String spc) {
            l.g(id2, "id");
            l.g(uri, "uri");
            l.g(spc, "spc");
            return new StreamingKeyRequest(id2, uri, spc);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StreamingKeyRequest)) {
                return false;
            }
            StreamingKeyRequest streamingKeyRequest = (StreamingKeyRequest) other;
            return l.c(this.id, streamingKeyRequest.id) && l.c(this.uri, streamingKeyRequest.uri) && l.c(this.spc, streamingKeyRequest.spc);
        }

        public final String getId() {
            return this.id;
        }

        public final String getSpc() {
            return this.spc;
        }

        public final String getUri() {
            return this.uri;
        }

        public int hashCode() {
            return this.spc.hashCode() + C.a(this.id.hashCode() * 31, 31, this.uri);
        }

        public String toString() {
            String str = this.id;
            String str2 = this.uri;
            return B.a(m.b("StreamingKeyRequest(id=", str, ", uri=", str2, ", spc="), this.spc, ")");
        }

        public StreamingKeyRequest(String id2, String uri, String spc) {
            l.g(id2, "id");
            l.g(uri, "uri");
            l.g(spc, "spc");
            this.id = id2;
            this.uri = uri;
            this.spc = spc;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0002,+B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tB?\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\b\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ8\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u001aJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0018J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b)\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b*\u0010\u001a¨\u0006-"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;", "", "", "id", "", "ckc", EmojiClass.COLUMN_EMOJI_STATUS, "event", "<init>", "(ILjava/lang/String;ILjava/lang/String;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(IILjava/lang/String;ILjava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaPlayback_fuseRelease", "(Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;Lek/b;Ldk/e;)V", "write$Self", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(ILjava/lang/String;ILjava/lang/String;)Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getId", "Ljava/lang/String;", "getCkc", "getStatus", "getEvent", "Companion", "$serializer", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @h
    @q
    public static final /* data */ class StreamingKeyResponse {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String ckc;
        private final String event;
        private final int id;
        private final int status;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/playback/drm/network/PlayerDrmNetworking$StreamingKeyResponse;", "serializer", "()Lbk/c;", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final c<StreamingKeyResponse> serializer() {
                return PlayerDrmNetworking$StreamingKeyResponse$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }
        }

        public StreamingKeyResponse() {
            this(0, (String) null, 0, (String) null, 15, (C5263g) null);
        }

        public static /* synthetic */ StreamingKeyResponse copy$default(StreamingKeyResponse streamingKeyResponse, int i10, String str, int i11, String str2, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i10 = streamingKeyResponse.id;
            }
            if ((i12 & 2) != 0) {
                str = streamingKeyResponse.ckc;
            }
            if ((i12 & 4) != 0) {
                i11 = streamingKeyResponse.status;
            }
            if ((i12 & 8) != 0) {
                str2 = streamingKeyResponse.event;
            }
            return streamingKeyResponse.copy(i10, str, i11, str2);
        }

        public static final /* synthetic */ void write$Self$SV_MediaPlayback_fuseRelease(StreamingKeyResponse self, b output, p088dk.e serialDesc) {
            if (output.u0(serialDesc) || self.id != 0) {
                output.Y(0, self.id, serialDesc);
            }
            if (output.u0(serialDesc) || !l.c(self.ckc, "")) {
                output.w0(serialDesc, 1, self.ckc);
            }
            if (output.u0(serialDesc) || self.status != -1) {
                output.Y(2, self.status, serialDesc);
            }
            if (!output.u0(serialDesc) && l.c(self.event, "")) {
                return;
            }
            output.w0(serialDesc, 3, self.event);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCkc() {
            return this.ckc;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getStatus() {
            return this.status;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getEvent() {
            return this.event;
        }

        public final StreamingKeyResponse copy(int id2, String ckc, int status, String event) {
            l.g(ckc, "ckc");
            l.g(event, "event");
            return new StreamingKeyResponse(id2, ckc, status, event);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StreamingKeyResponse)) {
                return false;
            }
            StreamingKeyResponse streamingKeyResponse = (StreamingKeyResponse) other;
            return this.id == streamingKeyResponse.id && l.c(this.ckc, streamingKeyResponse.ckc) && this.status == streamingKeyResponse.status && l.c(this.event, streamingKeyResponse.event);
        }

        public final String getCkc() {
            return this.ckc;
        }

        public final String getEvent() {
            return this.event;
        }

        public final int getId() {
            return this.id;
        }

        public final int getStatus() {
            return this.status;
        }

        public int hashCode() {
            return this.event.hashCode() + W.a(this.status, C.a(Integer.hashCode(this.id) * 31, 31, this.ckc), 31);
        }

        public String toString() {
            return "StreamingKeyResponse(id=" + this.id + ", ckc=" + this.ckc + ", status=" + this.status + ", event=" + this.event + ")";
        }

        public /* synthetic */ StreamingKeyResponse(int i10, int i11, String str, int i12, String str2, k0 k0Var) {
            this.id = (i10 & 1) == 0 ? 0 : i11;
            if ((i10 & 2) == 0) {
                this.ckc = "";
            } else {
                this.ckc = str;
            }
            if ((i10 & 4) == 0) {
                this.status = -1;
            } else {
                this.status = i12;
            }
            if ((i10 & 8) == 0) {
                this.event = "";
            } else {
                this.event = str2;
            }
        }

        public StreamingKeyResponse(int i10, String ckc, int i11, String event) {
            l.g(ckc, "ckc");
            l.g(event, "event");
            this.id = i10;
            this.ckc = ckc;
            this.status = i11;
            this.event = event;
        }

        public /* synthetic */ StreamingKeyResponse(int i10, String str, int i11, String str2, int i12, C5263g c5263g) {
            this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? "" : str, (i12 & 4) != 0 ? -1 : i11, (i12 & 8) != 0 ? "" : str2);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.drm.network.PlayerDrmNetworking$fetchKeyData$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.drm.network.PlayerDrmNetworking", f = "PlayerDrmNetworking.kt", l = {107, BR.drawableResId}, m = "fetchKeyData")
    public static final class AnonymousClass1 extends p150gi.c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlayerDrmNetworking.this.fetchKeyData(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.drm.network.PlayerDrmNetworking$getCertificateData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.drm.network.PlayerDrmNetworking", f = "PlayerDrmNetworking.kt", l = {42}, m = "getCertificateData")
    public static final class C38461 extends p150gi.c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C38461(Continuation<? super C38461> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlayerDrmNetworking.this.getCertificateData(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.drm.network.PlayerDrmNetworking$getLicenseKeyData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.drm.network.PlayerDrmNetworking", f = "PlayerDrmNetworking.kt", l = {80}, m = "getLicenseKeyData")
    public static final class C38471 extends p150gi.c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C38471(Continuation<? super C38471> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlayerDrmNetworking.this.getLicenseKeyData(null, null, null, null, null, false, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.playback.drm.network.PlayerDrmNetworking$performLicenseRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.android.music.playback.drm.network.PlayerDrmNetworking", f = "PlayerDrmNetworking.kt", l = {134}, m = "performLicenseRequest")
    public static final class C38481 extends p150gi.c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public C38481(Continuation<? super C38481> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PlayerDrmNetworking.this.performLicenseRequest(null, null, null, null, null, null, this);
        }
    }

    public PlayerDrmNetworking(MediaPlayerContext playerContext) {
        l.g(playerContext, "playerContext");
        this.playerContext = playerContext;
        this.TAG = "PlayerDrmNetworking";
        this.CKC_STATUS_SLOT_ERROR = -1004;
    }

    private final DrmRequestParameters createDrmRequestParameters(String assetId, String keyUri, String keyFormatVersion, boolean isOfflineKey, String protocol, String spc) throws IOException {
        spc.length();
        return new DrmRequestParameters(protocol, isOfflineKey, spc, createKeyRequestBody(protocol, assetId, keyUri, isOfflineKey, spc));
    }

    private final LicenseKeyData createKeyDataFromResponse(String protocol, byte[] responseBody, String assetId, String keyServerUrl, String keyFormatVersion, String certificateUrl, boolean isOfflineKey, String keyUri) throws Exception {
        try {
            String lowerCase = protocol.toLowerCase(Locale.ROOT);
            l.f(lowerCase, "toLowerCase(...)");
            if (lowerCase.equals("simplified")) {
                AbstractC5005c.a aVar = AbstractC5005c.f58899d;
                String str = new String(responseBody, C1150b.f5517b);
                aVar.getClass();
                SimplifiedProtocolKeyResponse simplifiedProtocolKeyResponse = (SimplifiedProtocolKeyResponse) aVar.b(SimplifiedProtocolKeyResponse.INSTANCE.serializer(), str);
                if (simplifiedProtocolKeyResponse.getStatus() == this.CKC_STATUS_SLOT_ERROR) {
                    throw new SlotErrorException();
                }
                if (simplifiedProtocolKeyResponse.getCkc().length() != 0) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    return new LicenseKeyData(assetId, keyServerUrl, keyUri, simplifiedProtocolKeyResponse.getCkc(), "simplified", keyFormatVersion, certificateUrl, isOfflineKey, simplifiedProtocolKeyResponse.getRenewAfter(), jCurrentTimeMillis, simplifiedProtocolKeyResponse.getRenewAfter() == -1 ? Long.MAX_VALUE : (simplifiedProtocolKeyResponse.getRenewAfter() * 1000) + jCurrentTimeMillis, 0L, null, 6144, null);
                }
                simplifiedProtocolKeyResponse.getCkc();
                throw new IOException("createKeyDataFromResponse() KEY_SERVER_PROTOCOL_SIMPLIFIED ckc from response is invalid: " + simplifiedProtocolKeyResponse.getCkc());
            }
            if (!lowerCase.equals("standard")) {
                throw new IllegalArgumentException("Invalid Key Protocol");
            }
            AbstractC5005c.a aVar2 = AbstractC5005c.f58899d;
            String str2 = new String(responseBody, C1150b.f5517b);
            aVar2.getClass();
            StreamingKeyResponse streamingKeyResponse = (StreamingKeyResponse) v.e0(0, ((StandardProtocolKeyResponse) aVar2.b(StandardProtocolKeyResponse.INSTANCE.serializer(), str2)).getStreaming_keys().getStreaming_keys());
            if (streamingKeyResponse == null) {
                throw new IOException("streamingKey is not available");
            }
            if (streamingKeyResponse.getCkc().length() != 0) {
                return new LicenseKeyData(assetId, keyServerUrl, keyUri, streamingKeyResponse.getCkc(), "standard", keyFormatVersion, certificateUrl, isOfflineKey, -1L, System.currentTimeMillis(), Long.MAX_VALUE, 0L, null, 6144, null);
            }
            streamingKeyResponse.getCkc();
            throw new IOException("createKeyDataFromResponse() KEY_SERVER_PROTOCOL_STANDARD ckc from response is invalid: " + streamingKeyResponse.getCkc());
        } catch (Exception e10) {
            if (e10 instanceof SlotErrorException) {
                throw e10;
            }
            e10.toString();
            throw new IOException(e10);
        }
    }

    private final byte[] createKeyRequestBody(String protocol, String assetId, String keyUri, boolean isOfflineKey, String spc) throws IllegalArgumentException {
        String lowerCase = protocol.toLowerCase(Locale.ROOT);
        l.f(lowerCase, "toLowerCase(...)");
        if (lowerCase.equals("simplified")) {
            SimplifiedProtocolKeyRequest simplifiedProtocolKeyRequest = new SimplifiedProtocolKeyRequest(C5335f0.z().a().a(), assetId, String.valueOf(isOfflineKey), keyUri, spc);
            AbstractC5005c.a aVar = AbstractC5005c.f58899d;
            aVar.getClass();
            byte[] bytes = aVar.d(SimplifiedProtocolKeyRequest.INSTANCE.serializer(), simplifiedProtocolKeyRequest).getBytes(C1150b.f5517b);
            l.f(bytes, "getBytes(...)");
            return bytes;
        }
        if (!lowerCase.equals("standard")) {
            throw new IllegalArgumentException("Invalid Key Protocol ".concat(protocol));
        }
        StandardProtocolKeyRequest standardProtocolKeyRequest = new StandardProtocolKeyRequest(new FairPlayStreamingRequest(o.v(new StreamingKeyRequest("0", keyUri, spc))));
        AbstractC5005c.a aVar2 = AbstractC5005c.f58899d;
        aVar2.getClass();
        byte[] bytes2 = aVar2.d(StandardProtocolKeyRequest.INSTANCE.serializer(), standardProtocolKeyRequest).getBytes(C1150b.f5517b);
        l.f(bytes2, "getBytes(...)");
        return bytes2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x00b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object fetchKeyData(String str, String str2, String str3, String str4, String str5, DrmRequestParameters drmRequestParameters, Continuation<? super LicenseKeyData> continuation) throws IOException {
        AnonymousClass1 anonymousClass1;
        String str6;
        String str7;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        Object obj2 = a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass2.label;
        try {
            if (i11 == 0) {
                r.b(obj);
                anonymousClass2.L$0 = this;
                anonymousClass2.L$1 = str;
                anonymousClass2.L$2 = str2;
                anonymousClass2.L$3 = str3;
                anonymousClass2.L$4 = str4;
                anonymousClass2.L$5 = str5;
                anonymousClass2.L$6 = drmRequestParameters;
                anonymousClass2.label = 1;
                Object objPerformLicenseRequest = performLicenseRequest(str, str2, str3, str4, str5, drmRequestParameters, anonymousClass2);
                if (objPerformLicenseRequest == obj2) {
                    return obj2;
                }
                return objPerformLicenseRequest;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str7 = (String) anonymousClass2.L$1;
                str6 = (String) anonymousClass2.L$0;
                try {
                    r.b(obj);
                    return obj;
                } catch (SlotErrorException unused) {
                    throw new DrmLicenseKeyException(-84, C1480w1.d("fetchKeyData() SlotErrorException after retry for assetId: ", str6, ", keyUri: ", str7), null, 4, null);
                }
            }
            r.b(obj);
            return obj;
        } catch (SlotErrorException unused2) {
            String str8 = this.TAG;
            String str9 = str2;
            DrmRequestParameters drmRequestParametersCopyWithRequestBody = drmRequestParameters.copyWithRequestBody(createKeyRequestBody(drmRequestParameters.getProtocol(), str, str9, !drmRequestParameters.isOfflineKey(), drmRequestParameters.getSpc()));
            try {
                anonymousClass2.L$0 = str;
                anonymousClass2.L$1 = str9;
                anonymousClass2.L$2 = null;
                anonymousClass2.L$3 = null;
                anonymousClass2.L$4 = null;
                anonymousClass2.L$5 = null;
                anonymousClass2.L$6 = null;
                anonymousClass2.label = 2;
                str6 = str;
                try {
                    Object objPerformLicenseRequest2 = performLicenseRequest(str6, str9, str3, str4, str5, drmRequestParametersCopyWithRequestBody, anonymousClass2);
                    if (objPerformLicenseRequest2 == obj2) {
                        return obj2;
                    }
                    return objPerformLicenseRequest2;
                } catch (SlotErrorException unused3) {
                    str9 = str9;
                    str7 = str9;
                    throw new DrmLicenseKeyException(-84, C1480w1.d("fetchKeyData() SlotErrorException after retry for assetId: ", str6, ", keyUri: ", str7), null, 4, null);
                }
            } catch (SlotErrorException unused4) {
                str6 = str;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object performLicenseRequest(String str, String str2, String str3, String str4, String str5, DrmRequestParameters drmRequestParameters, Continuation<? super LicenseKeyData> continuation) throws IOException, SlotErrorException {
        C38481 c38481;
        PlayerDrmNetworking playerDrmNetworking;
        String str6;
        String str7;
        DrmRequestParameters drmRequestParameters2;
        String str8;
        String str9;
        String str10;
        if (continuation instanceof C38481) {
            c38481 = (C38481) continuation;
            int i10 = c38481.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c38481.label = i10 - Integer.MIN_VALUE;
            } else {
                c38481 = new C38481(continuation);
            }
        } else {
            c38481 = new C38481(continuation);
        }
        Object objA = c38481.result;
        Object obj = a.COROUTINE_SUSPENDED;
        int i11 = c38481.label;
        if (i11 == 0) {
            r.b(objA);
            p243lb.b bVarE = D1.v.e();
            byte[] requestBody = drmRequestParameters.getRequestBody();
            c38481.L$0 = this;
            c38481.L$1 = str;
            c38481.L$2 = str2;
            c38481.L$3 = str3;
            c38481.L$4 = str4;
            c38481.L$5 = str5;
            c38481.L$6 = drmRequestParameters;
            c38481.label = 1;
            objA = p516zb.h.a(bVarE, str3, requestBody, y.f36259a, c38481);
            if (objA == obj) {
                return obj;
            }
            playerDrmNetworking = this;
            str6 = str2;
            str7 = str5;
            drmRequestParameters2 = drmRequestParameters;
            str8 = str3;
            str9 = str4;
            str10 = str;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            drmRequestParameters2 = (DrmRequestParameters) c38481.L$6;
            String str11 = (String) c38481.L$5;
            String str12 = (String) c38481.L$4;
            String str13 = (String) c38481.L$3;
            String str14 = (String) c38481.L$2;
            String str15 = (String) c38481.L$1;
            PlayerDrmNetworking playerDrmNetworking2 = (PlayerDrmNetworking) c38481.L$0;
            r.b(objA);
            str7 = str11;
            str9 = str12;
            str8 = str13;
            str6 = str14;
            str10 = str15;
            playerDrmNetworking = playerDrmNetworking2;
        }
        byte[] bArr = (byte[]) objA;
        String str16 = playerDrmNetworking.TAG;
        int length = bArr.length;
        return playerDrmNetworking.createKeyDataFromResponse(drmRequestParameters2.getProtocol(), bArr, str10, str8, str9, str7, drmRequestParameters2.isOfflineKey(), str6);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.android.music.playback.drm.network.DrmNetworking
    public Object getCertificateData(String str, Continuation<? super CertificateData> continuation) throws Exception {
        C38461 c38461;
        if (continuation instanceof C38461) {
            c38461 = (C38461) continuation;
            int i10 = c38461.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c38461.label = i10 - Integer.MIN_VALUE;
            } else {
                c38461 = new C38461(continuation);
            }
        } else {
            c38461 = new C38461(continuation);
        }
        Object objA = c38461.result;
        Object obj = a.COROUTINE_SUSPENDED;
        int i11 = c38461.label;
        try {
            if (i11 == 0) {
                r.b(objA);
                if (!this.playerContext.canMakeNetworkRequestWithCurrentConditions()) {
                    throw new NetworkConnectionDeniedException();
                }
                D1.v.e();
                c38461.L$0 = this;
                c38461.L$1 = str;
                c38461.label = 1;
                objA = d.a(str, c38461);
                if (objA == obj) {
                    return obj;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) c38461.L$1;
                this = (PlayerDrmNetworking) c38461.L$0;
                r.b(objA);
            }
            String strEncodeToString = Base64.encodeToString((byte[]) objA, 2);
            l.f(strEncodeToString, "encodeToString(...)");
            return new CertificateData(strEncodeToString);
        } catch (Exception e10) {
            if ((e10 instanceof CancellationException) || (e10 instanceof DrmCertificateException)) {
                throw e10;
            }
            String str2 = this.TAG;
            e10.toString();
            throw new DrmCertificateException(-80, "Unknown exception occurred at getCertificateData for certificateUrl: " + str + ". " + e10, null, 4, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // com.apple.android.music.playback.drm.network.DrmNetworking
    public Object getLicenseKeyData(String str, String str2, String str3, String str4, String str5, boolean z10, String str6, String str7, Continuation<? super LicenseKeyData> continuation) throws Exception {
        C38471 c38471;
        PlayerDrmNetworking playerDrmNetworking;
        String str8;
        String str9;
        String str10;
        if (continuation instanceof C38471) {
            c38471 = (C38471) continuation;
            int i10 = c38471.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c38471.label = i10 - Integer.MIN_VALUE;
            } else {
                c38471 = new C38471(continuation);
            }
        } else {
            c38471 = new C38471(continuation);
        }
        C38471 c38472 = c38471;
        Object obj = c38472.result;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c38472.label;
        if (i11 == 0) {
            r.b(obj);
            if (!this.playerContext.canMakeNetworkRequestWithCurrentConditions()) {
                throw new NetworkConnectionDeniedException();
            }
            try {
                DrmRequestParameters drmRequestParametersCreateDrmRequestParameters = createDrmRequestParameters(str6, str2, str4, z10, str3, str5);
                c38472.L$0 = this;
                c38472.L$1 = str;
                c38472.L$2 = str2;
                c38472.L$3 = str6;
                c38472.label = 1;
                Object objFetchKeyData = fetchKeyData(str6, str2, str, str4, str7, drmRequestParametersCreateDrmRequestParameters, c38472);
                return objFetchKeyData == aVar ? aVar : objFetchKeyData;
            } catch (Exception e10) {
                e = e10;
                playerDrmNetworking = this;
                str8 = str;
                str9 = str2;
                str10 = str6;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str10 = (String) c38472.L$3;
            str9 = (String) c38472.L$2;
            str8 = (String) c38472.L$1;
            playerDrmNetworking = (PlayerDrmNetworking) c38472.L$0;
            try {
                r.b(obj);
                return obj;
            } catch (Exception e11) {
                e = e11;
            }
        }
        if ((e instanceof CancellationException) || (e instanceof DrmLicenseKeyException)) {
            throw e;
        }
        String str11 = playerDrmNetworking.TAG;
        e.toString();
        StringBuilder sbB = m.b("Unknown exception occurred at getLicenseKeyData() for assetId: ", str10, ", keyUri: ", str9, ", licenseKeyServerUrl: ");
        sbB.append(str8);
        sbB.append(". ");
        sbB.append(e);
        throw new DrmLicenseKeyException(-82, sbB.toString(), null, 4, null);
    }
}
