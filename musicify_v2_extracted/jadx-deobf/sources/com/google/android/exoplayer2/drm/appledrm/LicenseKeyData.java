package com.google.android.exoplayer2.drm.appledrm;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fk.C18558k0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p118F9.C1364j;
import p179I8.C2316a;
import p195J3.C2448C;
import p195J3.C2501h;
import p210Ji.C2933e;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m26486d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001a\b\u0087\b\u0018\u0000 _2\u00020\u0001:\u0002_`Bu\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0012\u0010\u0013B£\u0001\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\f\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0016\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\n\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0012\u0010\u001aJ\r\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001cJ\u0015\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J-\u0010#\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\f¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0002H\u0016¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b,\u0010+J\u0010\u0010-\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b-\u0010+J\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010+J\u0010\u0010/\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b/\u0010+J\u0010\u00100\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b0\u0010+J\u0010\u00101\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b1\u0010+J\u0010\u00102\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b2\u0010+J\u0010\u00103\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b3\u0010\u001cJ\u0010\u00104\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b6\u00105J\u0010\u00107\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b7\u00105J\u0010\u00108\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b8\u00105J\u0012\u00109\u001a\u0004\u0018\u00010\u0000HÆ\u0003¢\u0006\u0004\b9\u0010:J\u0094\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0000HÆ\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b=\u0010>J\u001a\u0010@\u001a\u00020\n2\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b@\u0010AJ'\u0010J\u001a\u00020G2\u0006\u0010B\u001a\u00020\u00002\u0006\u0010D\u001a\u00020C2\u0006\u0010F\u001a\u00020EH\u0001¢\u0006\u0004\bH\u0010IR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010K\u001a\u0004\bL\u0010+R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010K\u001a\u0004\bM\u0010+R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010K\u001a\u0004\bN\u0010+R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010K\u001a\u0004\bO\u0010+R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010K\u001a\u0004\bP\u0010+R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010K\u001a\u0004\bQ\u0010+R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010K\u001a\u0004\bR\u0010+R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010S\u001a\u0004\b\u000b\u0010\u001cR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010T\u001a\u0004\bU\u00105R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010T\u001a\u0004\bV\u00105R\u0017\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u000f\u0010T\u001a\u0004\bW\u00105R\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010T\u001a\u0004\bX\u00105R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0011\u0010Y\u001a\u0004\bZ\u0010:R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010[R\"\u0010\u0017\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010S\u001a\u0004\b\\\u0010\u001c\"\u0004\b]\u0010^¨\u0006a"}, m26487d2 = {"Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "", "", "assetId", "serverUrl", "keyUri", "key", "keyServerProtocol", "keyFormatVersion", "certificateUrl", "", "isOffline", "", "renewAfterInSecs", "creationTimeInMillis", "expiryTimeInMillis", "sourceReleasedTimeMillis", "previousLicenseKeyData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)V", "", "seen0", "MAX_LICENSE_DURATION_TO_RENEW_MILLIS", "usedForRendering", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;IZLfk/k0;)V", "requiresRefresh", "()Z", "isUpForDailyUpdate", "", "timeInHrs", "isSourceReleasedTimeAfterHrs", "(D)Z", "decryptionKey", "copyWithNewDecryptionKey", "(Ljava/lang/String;JJJ)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "copyWithPreviousLicenseKeyData", "(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "sourceReleaseTimeInMillis", "copyWithSourceReleaseTime", "(J)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "toString", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "()J", "component10", "component11", "component12", "component13", "()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJJJJLcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;)Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$ExoPlayerCore_release", "(Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getAssetId", "getServerUrl", "getKeyUri", "getKey", "getKeyServerProtocol", "getKeyFormatVersion", "getCertificateUrl", "Z", "J", "getRenewAfterInSecs", "getCreationTimeInMillis", "getExpiryTimeInMillis", "getSourceReleasedTimeMillis", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "getPreviousLicenseKeyData", "I", "getUsedForRendering", "setUsedForRendering", "(Z)V", "Companion", "$serializer", "ExoPlayerCore_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final /* data */ class LicenseKeyData {
    public static final String DEFAULT_SHARED_LICENSE_KEY_URI = "skd://itunes.apple.com/P000000000/s1/e1";
    private final int MAX_LICENSE_DURATION_TO_RENEW_MILLIS;
    private final String assetId;
    private final String certificateUrl;
    private final long creationTimeInMillis;
    private final long expiryTimeInMillis;
    private final boolean isOffline;
    private final String key;
    private final String keyFormatVersion;
    private final String keyServerProtocol;
    private final String keyUri;
    private final LicenseKeyData previousLicenseKeyData;
    private final long renewAfterInSecs;
    private final String serverUrl;
    private final long sourceReleasedTimeMillis;
    private volatile boolean usedForRendering;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final LicenseKeyData EMPTY_LICENSE_KEY_DATA = new LicenseKeyData("", "", "", "", "", "", "", false, 0, 0, 0, 0, null, 6144, null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m26487d2 = {"Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "serializer", "()Lbk/c;", "EMPTY_LICENSE_KEY_DATA", "Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "getEMPTY_LICENSE_KEY_DATA", "()Lcom/google/android/exoplayer2/drm/appledrm/LicenseKeyData;", "", "DEFAULT_SHARED_LICENSE_KEY_URI", "Ljava/lang/String;", "ExoPlayerCore_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final LicenseKeyData getEMPTY_LICENSE_KEY_DATA() {
            return LicenseKeyData.EMPTY_LICENSE_KEY_DATA;
        }

        public final InterfaceC10091c<LicenseKeyData> serializer() {
            return LicenseKeyData$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ LicenseKeyData(int i10, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, long j10, long j11, long j12, long j13, LicenseKeyData licenseKeyData, int i11, boolean z11, C18558k0 c18558k0) {
        if (2047 != (i10 & 2047)) {
            C2933e.m4762h(i10, 2047, LicenseKeyData$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.assetId = str;
        this.serverUrl = str2;
        this.keyUri = str3;
        this.key = str4;
        this.keyServerProtocol = str5;
        this.keyFormatVersion = str6;
        this.certificateUrl = str7;
        this.isOffline = z10;
        this.renewAfterInSecs = j10;
        this.creationTimeInMillis = j11;
        this.expiryTimeInMillis = j12;
        this.sourceReleasedTimeMillis = (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0 ? 0L : j13;
        if ((i10 & 4096) == 0) {
            this.previousLicenseKeyData = null;
        } else {
            this.previousLicenseKeyData = licenseKeyData;
        }
        this.MAX_LICENSE_DURATION_TO_RENEW_MILLIS = (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) == 0 ? 60000 : i11;
        this.usedForRendering = (i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0 ? true : z11;
    }

    public static final /* synthetic */ void write$Self$ExoPlayerCore_release(LicenseKeyData self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        output.mo3460w0(serialDesc, 0, self.assetId);
        output.mo3460w0(serialDesc, 1, self.serverUrl);
        output.mo3460w0(serialDesc, 2, self.keyUri);
        output.mo3460w0(serialDesc, 3, self.key);
        output.mo3460w0(serialDesc, 4, self.keyServerProtocol);
        output.mo3460w0(serialDesc, 5, self.keyFormatVersion);
        output.mo3460w0(serialDesc, 6, self.certificateUrl);
        output.mo3462y(serialDesc, 7, self.isOffline);
        output.mo3431S(serialDesc, 8, self.renewAfterInSecs);
        output.mo3431S(serialDesc, 9, self.creationTimeInMillis);
        output.mo3431S(serialDesc, 10, self.expiryTimeInMillis);
        if (output.mo24452u0(serialDesc) || self.sourceReleasedTimeMillis != 0) {
            output.mo3431S(serialDesc, 11, self.sourceReleasedTimeMillis);
        }
        if (output.mo24452u0(serialDesc) || self.previousLicenseKeyData != null) {
            output.mo3434Z(serialDesc, 12, LicenseKeyData$$serializer.INSTANCE, self.previousLicenseKeyData);
        }
        if (output.mo24452u0(serialDesc) || self.MAX_LICENSE_DURATION_TO_RENEW_MILLIS != 60000) {
            output.mo3433Y(13, self.MAX_LICENSE_DURATION_TO_RENEW_MILLIS, serialDesc);
        }
        if (!output.mo24452u0(serialDesc) && self.usedForRendering) {
            return;
        }
        output.mo3462y(serialDesc, 14, self.usedForRendering);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAssetId() {
        return this.assetId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getCreationTimeInMillis() {
        return this.creationTimeInMillis;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getExpiryTimeInMillis() {
        return this.expiryTimeInMillis;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getSourceReleasedTimeMillis() {
        return this.sourceReleasedTimeMillis;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final LicenseKeyData getPreviousLicenseKeyData() {
        return this.previousLicenseKeyData;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getServerUrl() {
        return this.serverUrl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getKeyUri() {
        return this.keyUri;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getKeyServerProtocol() {
        return this.keyServerProtocol;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getKeyFormatVersion() {
        return this.keyFormatVersion;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCertificateUrl() {
        return this.certificateUrl;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsOffline() {
        return this.isOffline;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getRenewAfterInSecs() {
        return this.renewAfterInSecs;
    }

    public final LicenseKeyData copy(String assetId, String serverUrl, String keyUri, String key, String keyServerProtocol, String keyFormatVersion, String certificateUrl, boolean isOffline, long renewAfterInSecs, long creationTimeInMillis, long expiryTimeInMillis, long sourceReleasedTimeMillis, LicenseKeyData previousLicenseKeyData) {
        C19981l.m26525g(assetId, "assetId");
        C19981l.m26525g(serverUrl, "serverUrl");
        C19981l.m26525g(keyUri, "keyUri");
        C19981l.m26525g(key, "key");
        C19981l.m26525g(keyServerProtocol, "keyServerProtocol");
        C19981l.m26525g(keyFormatVersion, "keyFormatVersion");
        C19981l.m26525g(certificateUrl, "certificateUrl");
        return new LicenseKeyData(assetId, serverUrl, keyUri, key, keyServerProtocol, keyFormatVersion, certificateUrl, isOffline, renewAfterInSecs, creationTimeInMillis, expiryTimeInMillis, sourceReleasedTimeMillis, previousLicenseKeyData);
    }

    public final LicenseKeyData copyWithNewDecryptionKey(String decryptionKey, long renewAfterInSecs, long creationTimeInMillis, long expiryTimeInMillis) {
        C19981l.m26525g(decryptionKey, "decryptionKey");
        return copy(this.assetId, this.serverUrl, this.keyUri, decryptionKey, this.keyServerProtocol, this.keyFormatVersion, this.certificateUrl, this.isOffline, renewAfterInSecs, creationTimeInMillis, expiryTimeInMillis, this.sourceReleasedTimeMillis, this.previousLicenseKeyData);
    }

    public final LicenseKeyData copyWithPreviousLicenseKeyData(LicenseKeyData previousLicenseKeyData) {
        return copy(this.assetId, this.serverUrl, this.keyUri, this.key, this.keyServerProtocol, this.keyFormatVersion, this.certificateUrl, this.isOffline, this.renewAfterInSecs, this.creationTimeInMillis, this.expiryTimeInMillis, this.sourceReleasedTimeMillis, previousLicenseKeyData);
    }

    public final LicenseKeyData copyWithSourceReleaseTime(long sourceReleaseTimeInMillis) {
        return copy(this.assetId, this.serverUrl, this.keyUri, this.key, this.keyServerProtocol, this.keyFormatVersion, this.certificateUrl, this.isOffline, this.renewAfterInSecs, this.creationTimeInMillis, this.expiryTimeInMillis, sourceReleaseTimeInMillis, this.previousLicenseKeyData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LicenseKeyData)) {
            return false;
        }
        LicenseKeyData licenseKeyData = (LicenseKeyData) other;
        return C19981l.m26521c(this.assetId, licenseKeyData.assetId) && C19981l.m26521c(this.serverUrl, licenseKeyData.serverUrl) && C19981l.m26521c(this.keyUri, licenseKeyData.keyUri) && C19981l.m26521c(this.key, licenseKeyData.key) && C19981l.m26521c(this.keyServerProtocol, licenseKeyData.keyServerProtocol) && C19981l.m26521c(this.keyFormatVersion, licenseKeyData.keyFormatVersion) && C19981l.m26521c(this.certificateUrl, licenseKeyData.certificateUrl) && this.isOffline == licenseKeyData.isOffline && this.renewAfterInSecs == licenseKeyData.renewAfterInSecs && this.creationTimeInMillis == licenseKeyData.creationTimeInMillis && this.expiryTimeInMillis == licenseKeyData.expiryTimeInMillis && this.sourceReleasedTimeMillis == licenseKeyData.sourceReleasedTimeMillis && C19981l.m26521c(this.previousLicenseKeyData, licenseKeyData.previousLicenseKeyData);
    }

    public final String getAssetId() {
        return this.assetId;
    }

    public final String getCertificateUrl() {
        return this.certificateUrl;
    }

    public final long getCreationTimeInMillis() {
        return this.creationTimeInMillis;
    }

    public final long getExpiryTimeInMillis() {
        return this.expiryTimeInMillis;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getKeyFormatVersion() {
        return this.keyFormatVersion;
    }

    public final String getKeyServerProtocol() {
        return this.keyServerProtocol;
    }

    public final String getKeyUri() {
        return this.keyUri;
    }

    public final LicenseKeyData getPreviousLicenseKeyData() {
        return this.previousLicenseKeyData;
    }

    public final long getRenewAfterInSecs() {
        return this.renewAfterInSecs;
    }

    public final String getServerUrl() {
        return this.serverUrl;
    }

    public final long getSourceReleasedTimeMillis() {
        return this.sourceReleasedTimeMillis;
    }

    public final boolean getUsedForRendering() {
        return this.usedForRendering;
    }

    public int hashCode() {
        int iM2292b = C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1362h.m2292b(C1364j.m2296b(C2448C.m3853a(C2448C.m3853a(C2448C.m3853a(C2448C.m3853a(C2448C.m3853a(C2448C.m3853a(this.assetId.hashCode() * 31, 31, this.serverUrl), 31, this.keyUri), 31, this.key), 31, this.keyServerProtocol), 31, this.keyFormatVersion), 31, this.certificateUrl), 31, this.isOffline), 31, this.renewAfterInSecs), 31, this.creationTimeInMillis), 31, this.expiryTimeInMillis), 31, this.sourceReleasedTimeMillis);
        LicenseKeyData licenseKeyData = this.previousLicenseKeyData;
        return iM2292b + (licenseKeyData == null ? 0 : licenseKeyData.hashCode());
    }

    public final boolean isOffline() {
        return this.isOffline;
    }

    public final boolean isSourceReleasedTimeAfterHrs(double timeInHrs) {
        if (this.sourceReleasedTimeMillis == 0) {
            return false;
        }
        double d10 = 60;
        return ((double) System.currentTimeMillis()) > (((timeInHrs * d10) * d10) * ((double) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE)) + ((double) this.sourceReleasedTimeMillis);
    }

    public final boolean isUpForDailyUpdate() {
        return this.isOffline && System.currentTimeMillis() > this.creationTimeInMillis + ((long) 86400000);
    }

    public final boolean requiresRefresh() {
        return (!this.isOffline || C19981l.m26521c(this.keyUri, "skd://itunes.apple.com/P000000000/s1/e1")) && this.key.length() > 0 && System.currentTimeMillis() > this.expiryTimeInMillis - ((long) this.MAX_LICENSE_DURATION_TO_RENEW_MILLIS);
    }

    public final void setUsedForRendering(boolean z10) {
        this.usedForRendering = z10;
    }

    public String toString() {
        char c10;
        String strM3648a;
        StringBuilder sb2 = new StringBuilder("LicenseKeyData(assetId=");
        sb2.append(this.assetId);
        sb2.append(", serverUrl=");
        sb2.append(this.serverUrl);
        sb2.append(", keyUri=");
        sb2.append(this.keyUri);
        sb2.append(", keyHash=");
        sb2.append(this.key.hashCode());
        sb2.append(", keyServerProtocol=");
        sb2.append(this.keyServerProtocol);
        sb2.append(", keyFormatVersion=");
        sb2.append(this.keyFormatVersion);
        sb2.append(", certificateUrl=");
        sb2.append(this.certificateUrl);
        sb2.append(", isOffline=");
        sb2.append(this.isOffline);
        sb2.append(", renewAfterInSecs=");
        sb2.append(this.renewAfterInSecs);
        sb2.append(", creationTimeInMillis=");
        sb2.append(this.creationTimeInMillis);
        sb2.append(", expiryTimeInMillis=");
        sb2.append(this.expiryTimeInMillis);
        sb2.append(", sourceReleasedTimeMillis=");
        sb2.append(this.sourceReleasedTimeMillis);
        sb2.append(", usedForRendering=");
        String strM3991b = C2501h.m3991b(sb2, this.usedForRendering, ", ");
        if (this.previousLicenseKeyData == null) {
            strM3648a = "previousLicenseKeyData = null";
            c10 = ')';
        } else {
            StringBuilder sb3 = new StringBuilder("previousLicenseKeyData = LicenseKeyData(assetId=");
            sb3.append(this.previousLicenseKeyData.assetId);
            sb3.append(", serverUrl=");
            sb3.append(this.previousLicenseKeyData.serverUrl);
            sb3.append(", keyUri=");
            sb3.append(this.previousLicenseKeyData.keyUri);
            sb3.append(", keyHash=");
            sb3.append(this.previousLicenseKeyData.key.hashCode());
            sb3.append(", keyServerProtocol=");
            sb3.append(this.previousLicenseKeyData.keyServerProtocol);
            sb3.append(", keyFormatVersion=");
            sb3.append(this.previousLicenseKeyData.keyFormatVersion);
            sb3.append(", certificateUrl=");
            sb3.append(this.previousLicenseKeyData.certificateUrl);
            sb3.append(", isOffline=");
            sb3.append(this.previousLicenseKeyData.isOffline);
            sb3.append(", renewAfterInSecs=");
            sb3.append(this.previousLicenseKeyData.renewAfterInSecs);
            sb3.append(", creationTimeInMillis=");
            sb3.append(this.previousLicenseKeyData.creationTimeInMillis);
            sb3.append(", expiryTimeInMillis=");
            sb3.append(this.previousLicenseKeyData.expiryTimeInMillis);
            sb3.append(", sourceReleasedTimeMillis=");
            sb3.append(this.previousLicenseKeyData.sourceReleasedTimeMillis);
            sb3.append(", usedForRendering=");
            c10 = ')';
            strM3648a = C2316a.m3648a(sb3, this.previousLicenseKeyData.usedForRendering, ')');
        }
        return strM3991b + strM3648a + c10;
    }

    public LicenseKeyData(String assetId, String serverUrl, String keyUri, String key, String keyServerProtocol, String keyFormatVersion, String certificateUrl, boolean z10, long j10, long j11, long j12, long j13, LicenseKeyData licenseKeyData) {
        C19981l.m26525g(assetId, "assetId");
        C19981l.m26525g(serverUrl, "serverUrl");
        C19981l.m26525g(keyUri, "keyUri");
        C19981l.m26525g(key, "key");
        C19981l.m26525g(keyServerProtocol, "keyServerProtocol");
        C19981l.m26525g(keyFormatVersion, "keyFormatVersion");
        C19981l.m26525g(certificateUrl, "certificateUrl");
        this.assetId = assetId;
        this.serverUrl = serverUrl;
        this.keyUri = keyUri;
        this.key = key;
        this.keyServerProtocol = keyServerProtocol;
        this.keyFormatVersion = keyFormatVersion;
        this.certificateUrl = certificateUrl;
        this.isOffline = z10;
        this.renewAfterInSecs = j10;
        this.creationTimeInMillis = j11;
        this.expiryTimeInMillis = j12;
        this.sourceReleasedTimeMillis = j13;
        this.previousLicenseKeyData = licenseKeyData;
        this.MAX_LICENSE_DURATION_TO_RENEW_MILLIS = 60000;
        this.usedForRendering = true;
    }

    public /* synthetic */ LicenseKeyData(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, long j10, long j11, long j12, long j13, LicenseKeyData licenseKeyData, int i10, C19976g c19976g) {
        this(str, str2, str3, str4, str5, str6, str7, z10, j10, j11, j12, (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? 0L : j13, (i10 & 4096) != 0 ? null : licenseKeyData);
    }
}
