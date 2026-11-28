package com.apple.mediaservices.amskit.fairplay;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\bf\u0018\u0000 \u001f2\u00020\u0001:\u0004\u001f !\"J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\tH'¢\u0006\u0004\b\u0016\u0010\rJ\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0018\u0010\u0007J-\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00100\u00042\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\tH'¢\u0006\u0004\b\u001c\u0010\u001dø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006#À\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider;", "", "Lai/z;", "dsid", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;", "request-VKZWuLQ", "(J)Lcom/apple/mediaservices/amskit/bindings/Expected;", "request", "", "sim", "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$SyncResponse;", "synchronize-4PLdz1A", "(J[B)Lcom/apple/mediaservices/amskit/bindings/Expected;", "synchronize", "sessionId", "", "dispose-VKZWuLQ", "(J)V", "dispose", "spim", "Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$StartProvisionResponse;", "startProvisioning-4PLdz1A", "startProvisioning", "eraseProvisioning-VKZWuLQ", "eraseProvisioning", "ptm", "tk", "finishProvisioning-E0BElUM", "(J[B[B)Lcom/apple/mediaservices/amskit/bindings/Expected;", "finishProvisioning", "Companion", "OTPResponse", "StartProvisionResponse", "SyncResponse", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface INativeAnisetteProvider {
    public static final com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\r\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$Companion;", "", "<init>", "()V", "Lai/z;", "getAnisetteV15DefaultMachineAccount-s-VKNKU", "()J", "AnisetteV15DefaultMachineAccount", "getAnisetteV30DefaultMachineAccount-s-VKNKU", "AnisetteV30DefaultMachineAccount", "getAnisetteV30DefaultMachineAccountQA1-s-VKNKU", "AnisetteV30DefaultMachineAccountQA1", "getAnisetteV30DefaultMachineAccountQA2-s-VKNKU", "AnisetteV30DefaultMachineAccountQA2", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.Companion $$INSTANCE = null;

        static {
                com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider$Companion r0 = new com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider$Companion
                r0.<init>()
                com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        /* JADX INFO: renamed from: getAnisetteV15DefaultMachineAccount-s-VKNKU, reason: not valid java name */
        public final long m223getAnisetteV15DefaultMachineAccountsVKNKU() {
                r2 = this;
                long r0 = com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.AnisetteV15DefaultMachineAccount()
                return r0
        }

        /* JADX INFO: renamed from: getAnisetteV30DefaultMachineAccount-s-VKNKU, reason: not valid java name */
        public final long m224getAnisetteV30DefaultMachineAccountsVKNKU() {
                r2 = this;
                long r0 = com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.AnisetteV30DefaultMachineAccount()
                return r0
        }

        /* JADX INFO: renamed from: getAnisetteV30DefaultMachineAccountQA1-s-VKNKU, reason: not valid java name */
        public final long m225getAnisetteV30DefaultMachineAccountQA1sVKNKU() {
                r2 = this;
                long r0 = com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.AnisetteV30DefaultMachineAccountQA1()
                return r0
        }

        /* JADX INFO: renamed from: getAnisetteV30DefaultMachineAccountQA2-s-VKNKU, reason: not valid java name */
        public final long m226getAnisetteV30DefaultMachineAccountQA2sVKNKU() {
                r2 = this;
                long r0 = com.apple.mediaservices.amskit.bindings.INativeAnisetteProvider.AnisetteV30DefaultMachineAccountQA2()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$OTPResponse;", "", "mid", "", "otp", "<init>", "([B[B)V", "getMid", "()[B", "getOtp", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OTPResponse {
        private final byte[] mid;
        private final byte[] otp;

        public OTPResponse(byte[] r2, byte[] r3) {
                r1 = this;
                java.lang.String r0 = "mid"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "otp"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.mid = r2
                r1.otp = r3
                return
        }

        public final byte[] getMid() {
                r0 = this;
                byte[] r0 = r0.mid
                return r0
        }

        public final byte[] getOtp() {
                r0 = this;
                byte[] r0 = r0.otp
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$StartProvisionResponse;", "", "Lai/z;", "sessionId", "", "cpim", "<init>", "(J[BLkotlin/jvm/internal/g;)V", "J", "getSessionId-s-VKNKU", "()J", "[B", "getCpim", "()[B", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class StartProvisionResponse {
        private final byte[] cpim;
        private final long sessionId;

        private StartProvisionResponse(long r2, byte[] r4) {
                r1 = this;
                java.lang.String r0 = "cpim"
                kotlin.jvm.internal.l.g(r4, r0)
                r1.<init>()
                r1.sessionId = r2
                r1.cpim = r4
                return
        }

        public /* synthetic */ StartProvisionResponse(long r1, byte[] r3, kotlin.jvm.internal.C5263g r4) {
                r0 = this;
                r0.<init>(r1, r3)
                return
        }

        public final byte[] getCpim() {
                r0 = this;
                byte[] r0 = r0.cpim
                return r0
        }

        /* JADX INFO: renamed from: getSessionId-s-VKNKU, reason: not valid java name */
        public final long m227getSessionIdsVKNKU() {
                r2 = this;
                long r0 = r2.sessionId
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/fairplay/INativeAnisetteProvider$SyncResponse;", "", "mid", "", "srm", "<init>", "([B[B)V", "getMid", "()[B", "getSrm", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SyncResponse {
        private final byte[] mid;
        private final byte[] srm;

        public SyncResponse(byte[] r2, byte[] r3) {
                r1 = this;
                java.lang.String r0 = "mid"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "srm"
                kotlin.jvm.internal.l.g(r3, r0)
                r1.<init>()
                r1.mid = r2
                r1.srm = r3
                return
        }

        public final byte[] getMid() {
                r0 = this;
                byte[] r0 = r0.mid
                return r0
        }

        public final byte[] getSrm() {
                r0 = this;
                byte[] r0 = r0.srm
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider$Companion r0 = com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.Companion.$$INSTANCE
            com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.Companion = r0
            return
    }

    /* JADX INFO: renamed from: dispose-VKZWuLQ, reason: not valid java name */
    void mo217disposeVKZWuLQ(long r1);

    /* JADX INFO: renamed from: eraseProvisioning-VKZWuLQ, reason: not valid java name */
    com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit> mo218eraseProvisioningVKZWuLQ(long r1);

    /* JADX INFO: renamed from: finishProvisioning-E0BElUM, reason: not valid java name */
    com.apple.mediaservices.amskit.bindings.Expected<kotlin.Unit> mo219finishProvisioningE0BElUM(long r1, byte[] r3, byte[] r4);

    /* JADX INFO: renamed from: request-VKZWuLQ, reason: not valid java name */
    com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.OTPResponse> mo220requestVKZWuLQ(long r1);

    /* JADX INFO: renamed from: startProvisioning-4PLdz1A, reason: not valid java name */
    com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.StartProvisionResponse> mo221startProvisioning4PLdz1A(long r1, byte[] r3);

    /* JADX INFO: renamed from: synchronize-4PLdz1A, reason: not valid java name */
    com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider.SyncResponse> mo222synchronize4PLdz1A(long r1, byte[] r3);
}
