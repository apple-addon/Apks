package com.apple.mediaservices.amskit.device;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 72\u00020\u0001:\u000267Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012B\u008b\u0001\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0015J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\t\u0010.\u001a\u00020\u000fHÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u0083\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001J\u0013\u00101\u001a\u00020\u000f2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\"R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017¨\u00068"}, d2 = {"Lcom/apple/mediaservices/amskit/device/IDeviceInfo;", "", "deviceId", "", "buildVersion", "hardwareType", "platformName", "machineName", "platformVersion", "manufacturer", "model", "stableIdentifier", "buildType", "Lcom/apple/mediaservices/amskit/device/IDeviceInfo$BuildType;", "isDiagnosticsSubmissionAllowed", "", "applicationId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/device/IDeviceInfo$BuildType;ZLjava/lang/String;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/device/IDeviceInfo$BuildType;ZLjava/lang/String;)V", "getDeviceId", "()Ljava/lang/String;", "getBuildVersion", "getHardwareType", "getPlatformName", "getMachineName", "getPlatformVersion", "getManufacturer", "getModel", "getStableIdentifier", "getBuildType", "()Lcom/apple/mediaservices/amskit/device/IDeviceInfo$BuildType;", "()Z", "getApplicationId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "", "toString", "BuildType", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IDeviceInfo {
    public static final com.apple.mediaservices.amskit.device.IDeviceInfo.Companion Companion = null;
    private final java.lang.String applicationId;
    private final com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType buildType;
    private final java.lang.String buildVersion;
    private final java.lang.String deviceId;
    private final java.lang.String hardwareType;
    private final boolean isDiagnosticsSubmissionAllowed;
    private final java.lang.String machineName;
    private final java.lang.String manufacturer;
    private final java.lang.String model;
    private final java.lang.String platformName;
    private final java.lang.String platformVersion;
    private final java.lang.String stableIdentifier;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/device/IDeviceInfo$BuildType;", "", "type", "", "<init>", "(Ljava/lang/String;II)V", "getType", "()I", "Customer", "Internal", "Seed", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum BuildType extends java.lang.Enum<com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType Customer = null;
        public static final com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType Internal = null;
        public static final com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType Seed = null;
        private final int type;

        private static final /* synthetic */ com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType[] $values() {
                com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType r0 = com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType.Customer
                com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType r1 = com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType.Internal
                com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType r2 = com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType.Seed
                com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType[] r0 = new com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType r0 = new com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType
                java.lang.String r1 = "Customer"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType.Customer = r0
                com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType r0 = new com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType
                java.lang.String r1 = "Internal"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType.Internal = r0
                com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType r0 = new com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType
                java.lang.String r1 = "Seed"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType.Seed = r0
                com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType[] r0 = $values()
                com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType.$ENTRIES = r0
                return
        }

        private BuildType(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.type = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType> r0 = com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType r1 = (com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType[] values() {
                com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType[] r0 = com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType[] r0 = (com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType[]) r0
                return r0
        }

        public final int getType() {
                r0 = this;
                int r0 = r0.type
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\u0005J\u0017\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fJ\u0017\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\rJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u000fJ\u0017\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u0011J\r\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0014J\u0015\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0016J\u0006\u0010\u0017\u001a\u00020\u0005¨\u0006\u0019"}, d2 = {"Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion;", "", "<init>", "()V", "getBuildVersion", "", "context", "Landroid/content/Context;", "getHardwareType", "getManufacturer", "build", "Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;", "getHardwareType$AMSKit_fullRelease", "getManufacturer$AMSKit_fullRelease", "getMachineName", "getMachineName$AMSKit_fullRelease", "getModel", "getModel$AMSKit_fullRelease", "getBuildType", "Lcom/apple/mediaservices/amskit/device/IDeviceInfo$BuildType;", "getBuildType$AMSKit_fullRelease", "getStableIdentifier", "getStableIdentifier$AMSKit_fullRelease", "getLanguageCode", "IBuild", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b`\u0018\u0000 \b2\u00020\u0001:\u0001\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;", "", "manufacturer", "", "getManufacturer", "()Ljava/lang/String;", "model", "getModel", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public interface IBuild {
            public static final com.apple.mediaservices.amskit.device.IDeviceInfo.Companion.IBuild.C0625Companion Companion = null;

            /* JADX INFO: renamed from: com.apple.mediaservices.amskit.device.IDeviceInfo$Companion$IBuild$Companion, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild$Companion;", "Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;", "<init>", "()V", "manufacturer", "", "getManufacturer", "()Ljava/lang/String;", "model", "getModel", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class C0625Companion implements com.apple.mediaservices.amskit.device.IDeviceInfo.Companion.IBuild {
                static final /* synthetic */ com.apple.mediaservices.amskit.device.IDeviceInfo.Companion.IBuild.C0625Companion $$INSTANCE = null;

                static {
                        com.apple.mediaservices.amskit.device.IDeviceInfo$Companion$IBuild$Companion r0 = new com.apple.mediaservices.amskit.device.IDeviceInfo$Companion$IBuild$Companion
                        r0.<init>()
                        com.apple.mediaservices.amskit.device.IDeviceInfo.Companion.IBuild.C0625Companion.$$INSTANCE = r0
                        return
                }

                private C0625Companion() {
                        r0 = this;
                        r0.<init>()
                        return
                }

                @Override // com.apple.mediaservices.amskit.device.IDeviceInfo.Companion.IBuild
                public java.lang.String getManufacturer() {
                        r1 = this;
                        java.lang.String r1 = android.os.Build.MANUFACTURER
                        java.lang.String r0 = "MANUFACTURER"
                        kotlin.jvm.internal.l.f(r1, r0)
                        return r1
                }

                @Override // com.apple.mediaservices.amskit.device.IDeviceInfo.Companion.IBuild
                public java.lang.String getModel() {
                        r1 = this;
                        java.lang.String r1 = android.os.Build.MODEL
                        java.lang.String r0 = "MODEL"
                        kotlin.jvm.internal.l.f(r1, r0)
                        return r1
                }
            }

            static {
                    com.apple.mediaservices.amskit.device.IDeviceInfo$Companion$IBuild$Companion r0 = com.apple.mediaservices.amskit.device.IDeviceInfo.Companion.IBuild.C0625Companion.$$INSTANCE
                    com.apple.mediaservices.amskit.device.IDeviceInfo.Companion.IBuild.Companion = r0
                    return
            }

            java.lang.String getManufacturer();

            java.lang.String getModel();
        }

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

        public static /* synthetic */ java.lang.String getHardwareType$AMSKit_fullRelease$default(com.apple.mediaservices.amskit.device.IDeviceInfo.Companion r0, com.apple.mediaservices.amskit.device.IDeviceInfo.Companion.IBuild r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                com.apple.mediaservices.amskit.device.IDeviceInfo$Companion$IBuild$Companion r1 = com.apple.mediaservices.amskit.device.IDeviceInfo.Companion.IBuild.Companion
            L6:
                java.lang.String r0 = r0.getHardwareType$AMSKit_fullRelease(r1)
                return r0
        }

        public static /* synthetic */ java.lang.String getManufacturer$AMSKit_fullRelease$default(com.apple.mediaservices.amskit.device.IDeviceInfo.Companion r0, com.apple.mediaservices.amskit.device.IDeviceInfo.Companion.IBuild r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                com.apple.mediaservices.amskit.device.IDeviceInfo$Companion$IBuild$Companion r1 = com.apple.mediaservices.amskit.device.IDeviceInfo.Companion.IBuild.Companion
            L6:
                java.lang.String r0 = r0.getManufacturer$AMSKit_fullRelease(r1)
                return r0
        }

        public static /* synthetic */ java.lang.String getModel$AMSKit_fullRelease$default(com.apple.mediaservices.amskit.device.IDeviceInfo.Companion r0, com.apple.mediaservices.amskit.device.IDeviceInfo.Companion.IBuild r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                com.apple.mediaservices.amskit.device.IDeviceInfo$Companion$IBuild$Companion r1 = com.apple.mediaservices.amskit.device.IDeviceInfo.Companion.IBuild.Companion
            L6:
                java.lang.String r0 = r0.getModel$AMSKit_fullRelease(r1)
                return r0
        }

        public final com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType getBuildType$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType r0 = com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType.Customer
                return r0
        }

        public final java.lang.String getBuildVersion(android.content.Context r2) {
                r1 = this;
                java.lang.String r1 = "context"
                kotlin.jvm.internal.l.g(r2, r1)
                android.content.pm.PackageManager r1 = r2.getPackageManager()
                java.lang.String r2 = r2.getPackageName()
                r0 = 0
                android.content.pm.PackageInfo r1 = r1.getPackageInfo(r2, r0)
                java.lang.String r2 = "getPackageInfo(...)"
                kotlin.jvm.internal.l.f(r1, r2)
                long r1 = r1.getLongVersionCode()
                java.lang.String r1 = java.lang.String.valueOf(r1)
                return r1
        }

        public final java.lang.String getHardwareType() {
                r1 = this;
                com.apple.mediaservices.amskit.device.IDeviceInfo$Companion$IBuild$Companion r0 = com.apple.mediaservices.amskit.device.IDeviceInfo.Companion.IBuild.Companion
                java.lang.String r1 = r1.getHardwareType$AMSKit_fullRelease(r0)
                return r1
        }

        public final java.lang.String getHardwareType$AMSKit_fullRelease(com.apple.mediaservices.amskit.device.IDeviceInfo.Companion.IBuild r5) {
                r4 = this;
                java.lang.String r4 = "build"
                kotlin.jvm.internal.l.g(r5, r4)
                java.lang.String r4 = r5.getManufacturer()
                java.lang.String r5 = r5.getModel()
                r0 = 0
                boolean r1 = Gj.w.E(r5, r4, r0)
                if (r1 == 0) goto L15
                goto L19
            L15:
                java.lang.String r5 = r4.concat(r5)
            L19:
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                int r1 = r5.length()
            L22:
                if (r0 >= r1) goto L34
                char r2 = r5.charAt(r0)
                boolean r3 = java.lang.Character.isLetterOrDigit(r2)
                if (r3 == 0) goto L31
                r4.append(r2)
            L31:
                int r0 = r0 + 1
                goto L22
            L34:
                java.lang.String r4 = r4.toString()
                return r4
        }

        public final java.lang.String getLanguageCode() {
                r1 = this;
                java.util.Locale r1 = java.util.Locale.getDefault()
                java.lang.String r1 = r1.toLanguageTag()
                java.lang.String r0 = "toLanguageTag(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                return r1
        }

        public final java.lang.String getMachineName$AMSKit_fullRelease(android.content.Context r1) {
                r0 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r1, r0)
                android.content.ContentResolver r0 = r1.getContentResolver()
                java.lang.String r1 = "device_name"
                java.lang.String r0 = android.provider.Settings.Global.getString(r0, r1)
                return r0
        }

        public final java.lang.String getManufacturer() {
                r1 = this;
                com.apple.mediaservices.amskit.device.IDeviceInfo$Companion$IBuild$Companion r0 = com.apple.mediaservices.amskit.device.IDeviceInfo.Companion.IBuild.Companion
                java.lang.String r1 = r1.getManufacturer$AMSKit_fullRelease(r0)
                return r1
        }

        public final java.lang.String getManufacturer$AMSKit_fullRelease(com.apple.mediaservices.amskit.device.IDeviceInfo.Companion.IBuild r5) {
                r4 = this;
                java.lang.String r4 = "build"
                kotlin.jvm.internal.l.g(r5, r4)
                java.lang.String r4 = r5.getManufacturer()
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                int r0 = r4.length()
                r1 = 0
            L13:
                if (r1 >= r0) goto L25
                char r2 = r4.charAt(r1)
                boolean r3 = java.lang.Character.isLetterOrDigit(r2)
                if (r3 == 0) goto L22
                r5.append(r2)
            L22:
                int r1 = r1 + 1
                goto L13
            L25:
                java.lang.String r4 = r5.toString()
                return r4
        }

        public final java.lang.String getModel$AMSKit_fullRelease(com.apple.mediaservices.amskit.device.IDeviceInfo.Companion.IBuild r5) {
                r4 = this;
                java.lang.String r4 = "build"
                kotlin.jvm.internal.l.g(r5, r4)
                java.lang.String r4 = r5.getModel()
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                int r0 = r4.length()
                r1 = 0
            L13:
                if (r1 >= r0) goto L25
                char r2 = r4.charAt(r1)
                boolean r3 = java.lang.Character.isLetterOrDigit(r2)
                if (r3 == 0) goto L22
                r5.append(r2)
            L22:
                int r1 = r1 + 1
                goto L13
            L25:
                java.lang.String r4 = r5.toString()
                return r4
        }

        public final java.lang.String getStableIdentifier$AMSKit_fullRelease(android.content.Context r1) {
                r0 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = com.apple.mediaservices.amskit.device.AMSStableIdentifierKt.getAppleStableIdentifier(r1)
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.device.IDeviceInfo$Companion r0 = new com.apple.mediaservices.amskit.device.IDeviceInfo$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.device.IDeviceInfo.Companion = r0
            return
    }

    public IDeviceInfo(android.content.Context r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType r24, boolean r25, java.lang.String r26) {
            r13 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.String r14 = "deviceId"
            kotlin.jvm.internal.l.g(r15, r14)
            java.lang.String r14 = "buildVersion"
            r2 = r16
            kotlin.jvm.internal.l.g(r2, r14)
            java.lang.String r14 = "hardwareType"
            r3 = r17
            kotlin.jvm.internal.l.g(r3, r14)
            java.lang.String r14 = "platformName"
            r4 = r18
            kotlin.jvm.internal.l.g(r4, r14)
            java.lang.String r14 = "platformVersion"
            r6 = r20
            kotlin.jvm.internal.l.g(r6, r14)
            java.lang.String r14 = "manufacturer"
            r7 = r21
            kotlin.jvm.internal.l.g(r7, r14)
            java.lang.String r14 = "model"
            r8 = r22
            kotlin.jvm.internal.l.g(r8, r14)
            java.lang.String r14 = "stableIdentifier"
            r9 = r23
            kotlin.jvm.internal.l.g(r9, r14)
            java.lang.String r14 = "buildType"
            r10 = r24
            kotlin.jvm.internal.l.g(r10, r14)
            java.lang.String r14 = "applicationId"
            r12 = r26
            kotlin.jvm.internal.l.g(r12, r14)
            r0 = r13
            r1 = r15
            r5 = r19
            r11 = r25
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    public /* synthetic */ IDeviceInfo(android.content.Context r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType r23, boolean r24, java.lang.String r25, int r26, kotlin.jvm.internal.C5263g r27) {
            r12 = this;
            r0 = r26
            r1 = r0 & 2
            if (r1 == 0) goto L9
            java.lang.String r1 = ""
            goto La
        L9:
            r1 = r14
        La:
            r2 = r0 & 4
            if (r2 == 0) goto L15
            com.apple.mediaservices.amskit.device.IDeviceInfo$Companion r2 = com.apple.mediaservices.amskit.device.IDeviceInfo.Companion
            java.lang.String r2 = r2.getBuildVersion(r13)
            goto L16
        L15:
            r2 = r15
        L16:
            r3 = r0 & 8
            if (r3 == 0) goto L21
            com.apple.mediaservices.amskit.device.IDeviceInfo$Companion r3 = com.apple.mediaservices.amskit.device.IDeviceInfo.Companion
            java.lang.String r3 = r3.getHardwareType()
            goto L23
        L21:
            r3 = r16
        L23:
            r4 = r0 & 16
            if (r4 == 0) goto L2a
            java.lang.String r4 = "Android"
            goto L2c
        L2a:
            r4 = r17
        L2c:
            r5 = r0 & 32
            if (r5 == 0) goto L37
            com.apple.mediaservices.amskit.device.IDeviceInfo$Companion r5 = com.apple.mediaservices.amskit.device.IDeviceInfo.Companion
            java.lang.String r5 = r5.getMachineName$AMSKit_fullRelease(r13)
            goto L39
        L37:
            r5 = r18
        L39:
            r6 = r0 & 64
            if (r6 == 0) goto L40
            java.lang.String r6 = android.os.Build.VERSION.RELEASE
            goto L42
        L40:
            r6 = r19
        L42:
            r7 = r0 & 128(0x80, float:1.8E-43)
            if (r7 == 0) goto L4d
            com.apple.mediaservices.amskit.device.IDeviceInfo$Companion r7 = com.apple.mediaservices.amskit.device.IDeviceInfo.Companion
            java.lang.String r7 = r7.getManufacturer()
            goto L4f
        L4d:
            r7 = r20
        L4f:
            r8 = r0 & 256(0x100, float:3.59E-43)
            if (r8 == 0) goto L5c
            com.apple.mediaservices.amskit.device.IDeviceInfo$Companion r8 = com.apple.mediaservices.amskit.device.IDeviceInfo.Companion
            r9 = 1
            r10 = 0
            java.lang.String r8 = com.apple.mediaservices.amskit.device.IDeviceInfo.Companion.getModel$AMSKit_fullRelease$default(r8, r10, r9, r10)
            goto L5e
        L5c:
            r8 = r21
        L5e:
            r9 = r0 & 512(0x200, float:7.17E-43)
            if (r9 == 0) goto L67
            java.lang.String r9 = com.apple.mediaservices.amskit.device.AMSStableIdentifierKt.getAppleStableIdentifier(r13)
            goto L69
        L67:
            r9 = r22
        L69:
            r10 = r0 & 1024(0x400, float:1.435E-42)
            if (r10 == 0) goto L74
            com.apple.mediaservices.amskit.device.IDeviceInfo$Companion r10 = com.apple.mediaservices.amskit.device.IDeviceInfo.Companion
            com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType r10 = r10.getBuildType$AMSKit_fullRelease()
            goto L76
        L74:
            r10 = r23
        L76:
            r11 = r0 & 2048(0x800, float:2.87E-42)
            if (r11 == 0) goto L7c
            r11 = 0
            goto L7e
        L7c:
            r11 = r24
        L7e:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto La1
            java.lang.String r0 = r13.getPackageName()
            r27 = r0
        L88:
            r14 = r12
            r15 = r13
            r16 = r1
            r17 = r2
            r18 = r3
            r19 = r4
            r20 = r5
            r21 = r6
            r22 = r7
            r23 = r8
            r24 = r9
            r25 = r10
            r26 = r11
            goto La4
        La1:
            r27 = r25
            goto L88
        La4:
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            return
    }

    public IDeviceInfo(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType r11, boolean r12, java.lang.String r13) {
            r1 = this;
            java.lang.String r0 = "deviceId"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "buildVersion"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "hardwareType"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "platformName"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "platformVersion"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "manufacturer"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "model"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "stableIdentifier"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "buildType"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "applicationId"
            kotlin.jvm.internal.l.g(r13, r0)
            r1.<init>()
            r1.deviceId = r2
            r1.buildVersion = r3
            r1.hardwareType = r4
            r1.platformName = r5
            r1.machineName = r6
            r1.platformVersion = r7
            r1.manufacturer = r8
            r1.model = r9
            r1.stableIdentifier = r10
            r1.buildType = r11
            r1.isDiagnosticsSubmissionAllowed = r12
            r1.applicationId = r13
            return
    }

    public /* synthetic */ IDeviceInfo(java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType r24, boolean r25, java.lang.String r26, int r27, kotlin.jvm.internal.C5263g r28) {
            r14 = this;
            r0 = r27
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L20
            java.lang.String r0 = ""
            r13 = r0
        L9:
            r1 = r14
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r8 = r21
            r9 = r22
            r10 = r23
            r11 = r24
            r12 = r25
            goto L23
        L20:
            r13 = r26
            goto L9
        L23:
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.device.IDeviceInfo copy$default(com.apple.mediaservices.amskit.device.IDeviceInfo r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType r10, boolean r11, java.lang.String r12, int r13, java.lang.Object r14) {
            r14 = r13 & 1
            if (r14 == 0) goto L6
            java.lang.String r1 = r0.deviceId
        L6:
            r14 = r13 & 2
            if (r14 == 0) goto Lc
            java.lang.String r2 = r0.buildVersion
        Lc:
            r14 = r13 & 4
            if (r14 == 0) goto L12
            java.lang.String r3 = r0.hardwareType
        L12:
            r14 = r13 & 8
            if (r14 == 0) goto L18
            java.lang.String r4 = r0.platformName
        L18:
            r14 = r13 & 16
            if (r14 == 0) goto L1e
            java.lang.String r5 = r0.machineName
        L1e:
            r14 = r13 & 32
            if (r14 == 0) goto L24
            java.lang.String r6 = r0.platformVersion
        L24:
            r14 = r13 & 64
            if (r14 == 0) goto L2a
            java.lang.String r7 = r0.manufacturer
        L2a:
            r14 = r13 & 128(0x80, float:1.8E-43)
            if (r14 == 0) goto L30
            java.lang.String r8 = r0.model
        L30:
            r14 = r13 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L36
            java.lang.String r9 = r0.stableIdentifier
        L36:
            r14 = r13 & 512(0x200, float:7.17E-43)
            if (r14 == 0) goto L3c
            com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType r10 = r0.buildType
        L3c:
            r14 = r13 & 1024(0x400, float:1.435E-42)
            if (r14 == 0) goto L42
            boolean r11 = r0.isDiagnosticsSubmissionAllowed
        L42:
            r13 = r13 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L48
            java.lang.String r12 = r0.applicationId
        L48:
            r13 = r11
            r14 = r12
            r11 = r9
            r12 = r10
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            r2 = r0
            com.apple.mediaservices.amskit.device.IDeviceInfo r0 = r2.copy(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.deviceId
            return r0
    }

    public final com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType component10() {
            r0 = this;
            com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType r0 = r0.buildType
            return r0
    }

    public final boolean component11() {
            r0 = this;
            boolean r0 = r0.isDiagnosticsSubmissionAllowed
            return r0
    }

    public final java.lang.String component12() {
            r0 = this;
            java.lang.String r0 = r0.applicationId
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.buildVersion
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.hardwareType
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.platformName
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.machineName
            return r0
    }

    public final java.lang.String component6() {
            r0 = this;
            java.lang.String r0 = r0.platformVersion
            return r0
    }

    public final java.lang.String component7() {
            r0 = this;
            java.lang.String r0 = r0.manufacturer
            return r0
    }

    public final java.lang.String component8() {
            r0 = this;
            java.lang.String r0 = r0.model
            return r0
    }

    public final java.lang.String component9() {
            r0 = this;
            java.lang.String r0 = r0.stableIdentifier
            return r0
    }

    public final com.apple.mediaservices.amskit.device.IDeviceInfo copy(java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType r23, boolean r24, java.lang.String r25) {
            r13 = this;
            java.lang.String r13 = "deviceId"
            kotlin.jvm.internal.l.g(r14, r13)
            java.lang.String r13 = "buildVersion"
            kotlin.jvm.internal.l.g(r15, r13)
            java.lang.String r13 = "hardwareType"
            r3 = r16
            kotlin.jvm.internal.l.g(r3, r13)
            java.lang.String r13 = "platformName"
            r4 = r17
            kotlin.jvm.internal.l.g(r4, r13)
            java.lang.String r13 = "platformVersion"
            r6 = r19
            kotlin.jvm.internal.l.g(r6, r13)
            java.lang.String r13 = "manufacturer"
            r7 = r20
            kotlin.jvm.internal.l.g(r7, r13)
            java.lang.String r13 = "model"
            r8 = r21
            kotlin.jvm.internal.l.g(r8, r13)
            java.lang.String r13 = "stableIdentifier"
            r9 = r22
            kotlin.jvm.internal.l.g(r9, r13)
            java.lang.String r13 = "buildType"
            r10 = r23
            kotlin.jvm.internal.l.g(r10, r13)
            java.lang.String r13 = "applicationId"
            r12 = r25
            kotlin.jvm.internal.l.g(r12, r13)
            com.apple.mediaservices.amskit.device.IDeviceInfo r0 = new com.apple.mediaservices.amskit.device.IDeviceInfo
            r1 = r14
            r2 = r15
            r5 = r18
            r11 = r24
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.mediaservices.amskit.device.IDeviceInfo
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amskit.device.IDeviceInfo r5 = (com.apple.mediaservices.amskit.device.IDeviceInfo) r5
            java.lang.String r1 = r4.deviceId
            java.lang.String r3 = r5.deviceId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.buildVersion
            java.lang.String r3 = r5.buildVersion
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.hardwareType
            java.lang.String r3 = r5.hardwareType
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.platformName
            java.lang.String r3 = r5.platformName
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.String r1 = r4.machineName
            java.lang.String r3 = r5.machineName
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.String r1 = r4.platformVersion
            java.lang.String r3 = r5.platformVersion
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            java.lang.String r1 = r4.manufacturer
            java.lang.String r3 = r5.manufacturer
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L59
            return r2
        L59:
            java.lang.String r1 = r4.model
            java.lang.String r3 = r5.model
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L64
            return r2
        L64:
            java.lang.String r1 = r4.stableIdentifier
            java.lang.String r3 = r5.stableIdentifier
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L6f
            return r2
        L6f:
            com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType r1 = r4.buildType
            com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType r3 = r5.buildType
            if (r1 == r3) goto L76
            return r2
        L76:
            boolean r1 = r4.isDiagnosticsSubmissionAllowed
            boolean r3 = r5.isDiagnosticsSubmissionAllowed
            if (r1 == r3) goto L7d
            return r2
        L7d:
            java.lang.String r4 = r4.applicationId
            java.lang.String r5 = r5.applicationId
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L88
            return r2
        L88:
            return r0
    }

    public final java.lang.String getApplicationId() {
            r0 = this;
            java.lang.String r0 = r0.applicationId
            return r0
    }

    public final com.apple.mediaservices.amskit.device.IDeviceInfo.BuildType getBuildType() {
            r0 = this;
            com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType r0 = r0.buildType
            return r0
    }

    public final java.lang.String getBuildVersion() {
            r0 = this;
            java.lang.String r0 = r0.buildVersion
            return r0
    }

    public final java.lang.String getDeviceId() {
            r0 = this;
            java.lang.String r0 = r0.deviceId
            return r0
    }

    public final java.lang.String getHardwareType() {
            r0 = this;
            java.lang.String r0 = r0.hardwareType
            return r0
    }

    public final java.lang.String getMachineName() {
            r0 = this;
            java.lang.String r0 = r0.machineName
            return r0
    }

    public final java.lang.String getManufacturer() {
            r0 = this;
            java.lang.String r0 = r0.manufacturer
            return r0
    }

    public final java.lang.String getModel() {
            r0 = this;
            java.lang.String r0 = r0.model
            return r0
    }

    public final java.lang.String getPlatformName() {
            r0 = this;
            java.lang.String r0 = r0.platformName
            return r0
    }

    public final java.lang.String getPlatformVersion() {
            r0 = this;
            java.lang.String r0 = r0.platformVersion
            return r0
    }

    public final java.lang.String getStableIdentifier() {
            r0 = this;
            java.lang.String r0 = r0.stableIdentifier
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.deviceId
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.buildVersion
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.hardwareType
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.platformName
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.machineName
            if (r2 != 0) goto L21
            r2 = 0
            goto L25
        L21:
            int r2 = r2.hashCode()
        L25:
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.lang.String r2 = r3.platformVersion
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.manufacturer
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.model
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r3.stableIdentifier
            int r0 = J3.C.a(r0, r1, r2)
            com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType r2 = r3.buildType
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            boolean r0 = r3.isDiagnosticsSubmissionAllowed
            int r0 = F9.j.b(r2, r1, r0)
            java.lang.String r3 = r3.applicationId
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public final boolean isDiagnosticsSubmissionAllowed() {
            r0 = this;
            boolean r0 = r0.isDiagnosticsSubmissionAllowed
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "IDeviceInfo(deviceId="
            r0.<init>(r1)
            java.lang.String r1 = r2.deviceId
            r0.append(r1)
            java.lang.String r1 = ", buildVersion="
            r0.append(r1)
            java.lang.String r1 = r2.buildVersion
            r0.append(r1)
            java.lang.String r1 = ", hardwareType="
            r0.append(r1)
            java.lang.String r1 = r2.hardwareType
            r0.append(r1)
            java.lang.String r1 = ", platformName="
            r0.append(r1)
            java.lang.String r1 = r2.platformName
            r0.append(r1)
            java.lang.String r1 = ", machineName="
            r0.append(r1)
            java.lang.String r1 = r2.machineName
            r0.append(r1)
            java.lang.String r1 = ", platformVersion="
            r0.append(r1)
            java.lang.String r1 = r2.platformVersion
            r0.append(r1)
            java.lang.String r1 = ", manufacturer="
            r0.append(r1)
            java.lang.String r1 = r2.manufacturer
            r0.append(r1)
            java.lang.String r1 = ", model="
            r0.append(r1)
            java.lang.String r1 = r2.model
            r0.append(r1)
            java.lang.String r1 = ", stableIdentifier="
            r0.append(r1)
            java.lang.String r1 = r2.stableIdentifier
            r0.append(r1)
            java.lang.String r1 = ", buildType="
            r0.append(r1)
            com.apple.mediaservices.amskit.device.IDeviceInfo$BuildType r1 = r2.buildType
            r0.append(r1)
            java.lang.String r1 = ", isDiagnosticsSubmissionAllowed="
            r0.append(r1)
            boolean r1 = r2.isDiagnosticsSubmissionAllowed
            r0.append(r1)
            java.lang.String r1 = ", applicationId="
            r0.append(r1)
            java.lang.String r2 = r2.applicationId
            r1 = 41
            java.lang.String r2 = H.C1151a.f(r0, r2, r1)
            return r2
    }
}
