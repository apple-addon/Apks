package com.apple.android.music.playback.lease.model;

import bi.C10086y;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001#BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0015\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000bHÆ\u0003JK\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000bHÆ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, m26487d2 = {"Lcom/apple/android/music/playback/lease/model/PlaybackLeaseMessage;", "", "salableAdamId", "", "assetIdentifier", "", "interruptsOtherDevices", "", "fairPlayCertificate", "", "additionalParameters", "", "<init>", "(JLjava/lang/String;Z[BLjava/util/Map;)V", "getSalableAdamId", "()J", "getAssetIdentifier", "()Ljava/lang/String;", "getInterruptsOtherDevices", "()Z", "getFairPlayCertificate", "()[B", "getAdditionalParameters", "()Ljava/util/Map;", "equals", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "copy", "toString", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class PlaybackLeaseMessage {
    public static final String ASSET_IDENTIFIER_KEY = "asset-identifier";
    private final Map<String, Object> additionalParameters;
    private final String assetIdentifier;
    private final byte[] fairPlayCertificate;
    private final boolean interruptsOtherDevices;
    private final long salableAdamId;

    public PlaybackLeaseMessage(long j10, String str, boolean z10, byte[] bArr, Map<String, ? extends Object> additionalParameters) {
        C19981l.m26525g(additionalParameters, "additionalParameters");
        this.salableAdamId = j10;
        this.assetIdentifier = str;
        this.interruptsOtherDevices = z10;
        this.fairPlayCertificate = bArr;
        this.additionalParameters = additionalParameters;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlaybackLeaseMessage copy$default(PlaybackLeaseMessage playbackLeaseMessage, long j10, String str, boolean z10, byte[] bArr, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = playbackLeaseMessage.salableAdamId;
        }
        long j11 = j10;
        if ((i10 & 2) != 0) {
            str = playbackLeaseMessage.assetIdentifier;
        }
        String str2 = str;
        if ((i10 & 4) != 0) {
            z10 = playbackLeaseMessage.interruptsOtherDevices;
        }
        boolean z11 = z10;
        if ((i10 & 8) != 0) {
            bArr = playbackLeaseMessage.fairPlayCertificate;
        }
        byte[] bArr2 = bArr;
        if ((i10 & 16) != 0) {
            map = playbackLeaseMessage.additionalParameters;
        }
        return playbackLeaseMessage.copy(j11, str2, z11, bArr2, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getSalableAdamId() {
        return this.salableAdamId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAssetIdentifier() {
        return this.assetIdentifier;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getInterruptsOtherDevices() {
        return this.interruptsOtherDevices;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final byte[] getFairPlayCertificate() {
        return this.fairPlayCertificate;
    }

    public final Map<String, Object> component5() {
        return this.additionalParameters;
    }

    public final PlaybackLeaseMessage copy(long salableAdamId, String assetIdentifier, boolean interruptsOtherDevices, byte[] fairPlayCertificate, Map<String, ? extends Object> additionalParameters) {
        C19981l.m26525g(additionalParameters, "additionalParameters");
        return new PlaybackLeaseMessage(salableAdamId, assetIdentifier, interruptsOtherDevices, fairPlayCertificate, additionalParameters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!PlaybackLeaseMessage.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        C19981l.m26523e(other, "null cannot be cast to non-null type com.apple.android.music.playback.lease.model.PlaybackLeaseMessage");
        PlaybackLeaseMessage playbackLeaseMessage = (PlaybackLeaseMessage) other;
        if (this.salableAdamId != playbackLeaseMessage.salableAdamId || !C19981l.m26521c(this.assetIdentifier, playbackLeaseMessage.assetIdentifier) || this.interruptsOtherDevices != playbackLeaseMessage.interruptsOtherDevices) {
            return false;
        }
        byte[] bArr = this.fairPlayCertificate;
        if (bArr != null) {
            byte[] bArr2 = playbackLeaseMessage.fairPlayCertificate;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (playbackLeaseMessage.fairPlayCertificate != null) {
            return false;
        }
        return C19981l.m26521c(this.additionalParameters, playbackLeaseMessage.additionalParameters);
    }

    public final Map<String, Object> getAdditionalParameters() {
        return this.additionalParameters;
    }

    public final String getAssetIdentifier() {
        return this.assetIdentifier;
    }

    public final byte[] getFairPlayCertificate() {
        return this.fairPlayCertificate;
    }

    public final boolean getInterruptsOtherDevices() {
        return this.interruptsOtherDevices;
    }

    public final long getSalableAdamId() {
        return this.salableAdamId;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.salableAdamId) * 31;
        String str = this.assetIdentifier;
        int iM2296b = C1364j.m2296b((iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.interruptsOtherDevices);
        byte[] bArr = this.fairPlayCertificate;
        return this.additionalParameters.hashCode() + ((iM2296b + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31);
    }

    public String toString() {
        return "PlaybackLeaseMessage(salableAdamId=" + this.salableAdamId + ", assetIdentifier=" + this.assetIdentifier + ", interruptsOtherDevices=" + this.interruptsOtherDevices + ", fairPlayCertificate=" + Arrays.toString(this.fairPlayCertificate) + ", additionalParameters=" + this.additionalParameters + ")";
    }

    public /* synthetic */ PlaybackLeaseMessage(long j10, String str, boolean z10, byte[] bArr, Map map, int i10, C19976g c19976g) {
        this(j10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? null : bArr, (i10 & 16) != 0 ? C10086y.f36820a : map);
    }
}
