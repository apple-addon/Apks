package com.apple.mediaservices.amskit.fairplay;

import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.apple.mediaservices.amskit.bindings.Expected;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\bf\u0018\u0000 \u001f2\u00020\u0001:\u0004\u001f !\"J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\tH'¢\u0006\u0004\b\u0016\u0010\rJ\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0018\u0010\u0007J-\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00100\u00042\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\tH'¢\u0006\u0004\b\u001c\u0010\u001dø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006#À\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;", "", "Lai/z;", AccountProperties.DSID, "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;", "request-VKZWuLQ", "(J)Lcom/apple/mediaservices/amskit/bindings/Expected;", "request", "", "sim", "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$SyncResponse;", "synchronize-4PLdz1A", "(J[B)Lcom/apple/mediaservices/amskit/bindings/Expected;", "synchronize", "sessionId", "", "dispose-VKZWuLQ", "(J)V", "dispose", "spim", "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$StartProvisionResponse;", "startProvisioning-4PLdz1A", "startProvisioning", "eraseProvisioning-VKZWuLQ", "eraseProvisioning", "ptm", "tk", "finishProvisioning-E0BElUM", "(J[B[B)Lcom/apple/mediaservices/amskit/bindings/Expected;", "finishProvisioning", "Companion", "OTPResponse", "StartProvisionResponse", "SyncResponse", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface INativeAnisetteProvider {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\r\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$Companion;", "", "<init>", "()V", "Lai/z;", "getAnisetteV15DefaultMachineAccount-s-VKNKU", "()J", "AnisetteV15DefaultMachineAccount", "getAnisetteV30DefaultMachineAccount-s-VKNKU", "AnisetteV30DefaultMachineAccount", "getAnisetteV30DefaultMachineAccountQA1-s-VKNKU", "AnisetteV30DefaultMachineAccountQA1", "getAnisetteV30DefaultMachineAccountQA2-s-VKNKU", "AnisetteV30DefaultMachineAccountQA2", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        /* JADX INFO: renamed from: getAnisetteV15DefaultMachineAccount-s-VKNKU, reason: not valid java name */
        public final long m32528getAnisetteV15DefaultMachineAccountsVKNKU() {
            return com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.AnisetteV15DefaultMachineAccount();
        }

        /* JADX INFO: renamed from: getAnisetteV30DefaultMachineAccount-s-VKNKU, reason: not valid java name */
        public final long m32529getAnisetteV30DefaultMachineAccountsVKNKU() {
            return com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.AnisetteV30DefaultMachineAccount();
        }

        /* JADX INFO: renamed from: getAnisetteV30DefaultMachineAccountQA1-s-VKNKU, reason: not valid java name */
        public final long m32530getAnisetteV30DefaultMachineAccountQA1sVKNKU() {
            return com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.AnisetteV30DefaultMachineAccountQA1();
        }

        /* JADX INFO: renamed from: getAnisetteV30DefaultMachineAccountQA2-s-VKNKU, reason: not valid java name */
        public final long m32531getAnisetteV30DefaultMachineAccountQA2sVKNKU() {
            return com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.AnisetteV30DefaultMachineAccountQA2();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;", "", "mid", "", "otp", "<init>", "([B[B)V", "getMid", "()[B", "getOtp", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class OTPResponse {
        private final byte[] mid;
        private final byte[] otp;

        public OTPResponse(byte[] mid, byte[] otp) {
            C19981l.m26525g(mid, "mid");
            C19981l.m26525g(otp, "otp");
            this.mid = mid;
            this.otp = otp;
        }

        public final byte[] getMid() {
            return this.mid;
        }

        public final byte[] getOtp() {
            return this.otp;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$StartProvisionResponse;", "", "Lai/z;", "sessionId", "", "cpim", "<init>", "(J[BLkotlin/jvm/internal/g;)V", "J", "getSessionId-s-VKNKU", "()J", "[B", "getCpim", "()[B", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class StartProvisionResponse {
        private final byte[] cpim;
        private final long sessionId;

        public /* synthetic */ StartProvisionResponse(long j10, byte[] bArr, C19976g c19976g) {
            this(j10, bArr);
        }

        public final byte[] getCpim() {
            return this.cpim;
        }

        /* JADX INFO: renamed from: getSessionId-s-VKNKU, reason: not valid java name and from getter */
        public final long getSessionId() {
            return this.sessionId;
        }

        private StartProvisionResponse(long j10, byte[] cpim) {
            C19981l.m26525g(cpim, "cpim");
            this.sessionId = j10;
            this.cpim = cpim;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$SyncResponse;", "", "mid", "", "srm", "<init>", "([B[B)V", "getMid", "()[B", "getSrm", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class SyncResponse {
        private final byte[] mid;
        private final byte[] srm;

        public SyncResponse(byte[] mid, byte[] srm) {
            C19981l.m26525g(mid, "mid");
            C19981l.m26525g(srm, "srm");
            this.mid = mid;
            this.srm = srm;
        }

        public final byte[] getMid() {
            return this.mid;
        }

        public final byte[] getSrm() {
            return this.srm;
        }
    }

    /* JADX INFO: renamed from: dispose-VKZWuLQ, reason: not valid java name */
    void mo32522disposeVKZWuLQ(long sessionId);

    /* JADX INFO: renamed from: eraseProvisioning-VKZWuLQ, reason: not valid java name */
    Expected<Unit> mo32523eraseProvisioningVKZWuLQ(long dsid);

    /* JADX INFO: renamed from: finishProvisioning-E0BElUM, reason: not valid java name */
    Expected<Unit> mo32524finishProvisioningE0BElUM(long sessionId, byte[] ptm, byte[] tk2);

    /* JADX INFO: renamed from: request-VKZWuLQ, reason: not valid java name */
    Expected<OTPResponse> mo32525requestVKZWuLQ(long dsid);

    /* JADX INFO: renamed from: startProvisioning-4PLdz1A, reason: not valid java name */
    Expected<StartProvisionResponse> mo32526startProvisioning4PLdz1A(long dsid, byte[] spim);

    /* JADX INFO: renamed from: synchronize-4PLdz1A, reason: not valid java name */
    Expected<SyncResponse> mo32527synchronize4PLdz1A(long dsid, byte[] sim);
}
