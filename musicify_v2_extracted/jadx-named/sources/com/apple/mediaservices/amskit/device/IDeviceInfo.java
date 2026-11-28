package com.apple.mediaservices.amskit.device;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p149Gj.C1732w;
import p150H.C1787a;
import p195J3.C2448C;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 72\u00020\u0001:\u000267Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012B\u008b\u0001\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0015J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\rHÆ\u0003J\t\u0010.\u001a\u00020\u000fHÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u0083\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001J\u0013\u00101\u001a\u00020\u000f2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\"R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017¨\u00068"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/device/IDeviceInfo;", "", "deviceId", "", "buildVersion", "hardwareType", "platformName", "machineName", "platformVersion", "manufacturer", "model", "stableIdentifier", "buildType", "Lcom/apple/mediaservices/amskit/device/IDeviceInfo$BuildType;", "isDiagnosticsSubmissionAllowed", "", "applicationId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/device/IDeviceInfo$BuildType;ZLjava/lang/String;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/device/IDeviceInfo$BuildType;ZLjava/lang/String;)V", "getDeviceId", "()Ljava/lang/String;", "getBuildVersion", "getHardwareType", "getPlatformName", "getMachineName", "getPlatformVersion", "getManufacturer", "getModel", "getStableIdentifier", "getBuildType", "()Lcom/apple/mediaservices/amskit/device/IDeviceInfo$BuildType;", "()Z", "getApplicationId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "", "toString", "BuildType", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class IDeviceInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String applicationId;
    private final BuildType buildType;
    private final String buildVersion;
    private final String deviceId;
    private final String hardwareType;
    private final boolean isDiagnosticsSubmissionAllowed;
    private final String machineName;
    private final String manufacturer;
    private final String model;
    private final String platformName;
    private final String platformVersion;
    private final String stableIdentifier;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/device/IDeviceInfo$BuildType;", "", "type", "", "<init>", "(Ljava/lang/String;II)V", "getType", "()I", "Customer", "Internal", "Seed", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum BuildType {
        Customer(0),
        Internal(1),
        Seed(2);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final int type;

        BuildType(int i10) {
            this.type = i10;
        }

        public static InterfaceC18961a<BuildType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\u0005J\u0017\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fJ\u0017\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\rJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u000fJ\u0017\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u0011J\r\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0014J\u0015\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u0016J\u0006\u0010\u0017\u001a\u00020\u0005¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion;", "", "<init>", "()V", "getBuildVersion", "", "context", "Landroid/content/Context;", "getHardwareType", "getManufacturer", "build", "Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;", "getHardwareType$AMSKit_fullRelease", "getManufacturer$AMSKit_fullRelease", "getMachineName", "getMachineName$AMSKit_fullRelease", "getModel", "getModel$AMSKit_fullRelease", "getBuildType", "Lcom/apple/mediaservices/amskit/device/IDeviceInfo$BuildType;", "getBuildType$AMSKit_fullRelease", "getStableIdentifier", "getStableIdentifier$AMSKit_fullRelease", "getLanguageCode", "IBuild", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b`\u0018\u0000 \b2\u00020\u0001:\u0001\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;", "", "manufacturer", "", "getManufacturer", "()Ljava/lang/String;", "model", "getModel", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public interface IBuild {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = Companion.$$INSTANCE;

            /* JADX INFO: compiled from: MusicApp */
            @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild$Companion;", "Lcom/apple/mediaservices/amskit/device/IDeviceInfo$Companion$IBuild;", "<init>", "()V", "manufacturer", "", "getManufacturer", "()Ljava/lang/String;", "model", "getModel", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
            public static final class Companion implements IBuild {
                static final /* synthetic */ Companion $$INSTANCE = new Companion();

                private Companion() {
                }

                @Override // com.apple.mediaservices.amskit.device.IDeviceInfo.Companion.IBuild
                public String getManufacturer() {
                    String MANUFACTURER = Build.MANUFACTURER;
                    C19981l.m26524f(MANUFACTURER, "MANUFACTURER");
                    return MANUFACTURER;
                }

                @Override // com.apple.mediaservices.amskit.device.IDeviceInfo.Companion.IBuild
                public String getModel() {
                    String MODEL = Build.MODEL;
                    C19981l.m26524f(MODEL, "MODEL");
                    return MODEL;
                }
            }

            String getManufacturer();

            String getModel();
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public static /* synthetic */ String getHardwareType$AMSKit_fullRelease$default(Companion companion, IBuild iBuild, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                iBuild = IBuild.INSTANCE;
            }
            return companion.getHardwareType$AMSKit_fullRelease(iBuild);
        }

        public static /* synthetic */ String getManufacturer$AMSKit_fullRelease$default(Companion companion, IBuild iBuild, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                iBuild = IBuild.INSTANCE;
            }
            return companion.getManufacturer$AMSKit_fullRelease(iBuild);
        }

        public static /* synthetic */ String getModel$AMSKit_fullRelease$default(Companion companion, IBuild iBuild, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                iBuild = IBuild.INSTANCE;
            }
            return companion.getModel$AMSKit_fullRelease(iBuild);
        }

        public final BuildType getBuildType$AMSKit_fullRelease() {
            return BuildType.Customer;
        }

        public final String getBuildVersion(Context context) throws PackageManager.NameNotFoundException {
            C19981l.m26525g(context, "context");
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            C19981l.m26524f(packageInfo, "getPackageInfo(...)");
            return String.valueOf(packageInfo.getLongVersionCode());
        }

        public final String getHardwareType() {
            return getHardwareType$AMSKit_fullRelease(IBuild.INSTANCE);
        }

        public final String getHardwareType$AMSKit_fullRelease(IBuild build) {
            C19981l.m26525g(build, "build");
            String manufacturer = build.getManufacturer();
            String model = build.getModel();
            if (!C1732w.m2973E(model, manufacturer, false)) {
                model = manufacturer.concat(model);
            }
            StringBuilder sb2 = new StringBuilder();
            int length = model.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = model.charAt(i10);
                if (Character.isLetterOrDigit(cCharAt)) {
                    sb2.append(cCharAt);
                }
            }
            return sb2.toString();
        }

        public final String getLanguageCode() {
            String languageTag = Locale.getDefault().toLanguageTag();
            C19981l.m26524f(languageTag, "toLanguageTag(...)");
            return languageTag;
        }

        public final String getMachineName$AMSKit_fullRelease(Context context) {
            C19981l.m26525g(context, "context");
            return Settings.Global.getString(context.getContentResolver(), "device_name");
        }

        public final String getManufacturer() {
            return getManufacturer$AMSKit_fullRelease(IBuild.INSTANCE);
        }

        public final String getManufacturer$AMSKit_fullRelease(IBuild build) {
            C19981l.m26525g(build, "build");
            String manufacturer = build.getManufacturer();
            StringBuilder sb2 = new StringBuilder();
            int length = manufacturer.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = manufacturer.charAt(i10);
                if (Character.isLetterOrDigit(cCharAt)) {
                    sb2.append(cCharAt);
                }
            }
            return sb2.toString();
        }

        public final String getModel$AMSKit_fullRelease(IBuild build) {
            C19981l.m26525g(build, "build");
            String model = build.getModel();
            StringBuilder sb2 = new StringBuilder();
            int length = model.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = model.charAt(i10);
                if (Character.isLetterOrDigit(cCharAt)) {
                    sb2.append(cCharAt);
                }
            }
            return sb2.toString();
        }

        public final String getStableIdentifier$AMSKit_fullRelease(Context context) {
            C19981l.m26525g(context, "context");
            return AMSStableIdentifierKt.getAppleStableIdentifier(context);
        }

        private Companion() {
        }
    }

    public IDeviceInfo(String deviceId, String buildVersion, String hardwareType, String platformName, String str, String platformVersion, String manufacturer, String model, String stableIdentifier, BuildType buildType, boolean z10, String applicationId) {
        C19981l.m26525g(deviceId, "deviceId");
        C19981l.m26525g(buildVersion, "buildVersion");
        C19981l.m26525g(hardwareType, "hardwareType");
        C19981l.m26525g(platformName, "platformName");
        C19981l.m26525g(platformVersion, "platformVersion");
        C19981l.m26525g(manufacturer, "manufacturer");
        C19981l.m26525g(model, "model");
        C19981l.m26525g(stableIdentifier, "stableIdentifier");
        C19981l.m26525g(buildType, "buildType");
        C19981l.m26525g(applicationId, "applicationId");
        this.deviceId = deviceId;
        this.buildVersion = buildVersion;
        this.hardwareType = hardwareType;
        this.platformName = platformName;
        this.machineName = str;
        this.platformVersion = platformVersion;
        this.manufacturer = manufacturer;
        this.model = model;
        this.stableIdentifier = stableIdentifier;
        this.buildType = buildType;
        this.isDiagnosticsSubmissionAllowed = z10;
        this.applicationId = applicationId;
    }

    public static /* synthetic */ IDeviceInfo copy$default(IDeviceInfo iDeviceInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, BuildType buildType, boolean z10, String str10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = iDeviceInfo.deviceId;
        }
        if ((i10 & 2) != 0) {
            str2 = iDeviceInfo.buildVersion;
        }
        if ((i10 & 4) != 0) {
            str3 = iDeviceInfo.hardwareType;
        }
        if ((i10 & 8) != 0) {
            str4 = iDeviceInfo.platformName;
        }
        if ((i10 & 16) != 0) {
            str5 = iDeviceInfo.machineName;
        }
        if ((i10 & 32) != 0) {
            str6 = iDeviceInfo.platformVersion;
        }
        if ((i10 & 64) != 0) {
            str7 = iDeviceInfo.manufacturer;
        }
        if ((i10 & 128) != 0) {
            str8 = iDeviceInfo.model;
        }
        if ((i10 & 256) != 0) {
            str9 = iDeviceInfo.stableIdentifier;
        }
        if ((i10 & 512) != 0) {
            buildType = iDeviceInfo.buildType;
        }
        if ((i10 & 1024) != 0) {
            z10 = iDeviceInfo.isDiagnosticsSubmissionAllowed;
        }
        if ((i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0) {
            str10 = iDeviceInfo.applicationId;
        }
        boolean z11 = z10;
        String str11 = str10;
        String str12 = str9;
        BuildType buildType2 = buildType;
        String str13 = str7;
        String str14 = str8;
        String str15 = str5;
        String str16 = str6;
        return iDeviceInfo.copy(str, str2, str3, str4, str15, str16, str13, str14, str12, buildType2, z11, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final BuildType getBuildType() {
        return this.buildType;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsDiagnosticsSubmissionAllowed() {
        return this.isDiagnosticsSubmissionAllowed;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getApplicationId() {
        return this.applicationId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBuildVersion() {
        return this.buildVersion;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHardwareType() {
        return this.hardwareType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPlatformName() {
        return this.platformName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMachineName() {
        return this.machineName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPlatformVersion() {
        return this.platformVersion;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getManufacturer() {
        return this.manufacturer;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStableIdentifier() {
        return this.stableIdentifier;
    }

    public final IDeviceInfo copy(String deviceId, String buildVersion, String hardwareType, String platformName, String machineName, String platformVersion, String manufacturer, String model, String stableIdentifier, BuildType buildType, boolean isDiagnosticsSubmissionAllowed, String applicationId) {
        C19981l.m26525g(deviceId, "deviceId");
        C19981l.m26525g(buildVersion, "buildVersion");
        C19981l.m26525g(hardwareType, "hardwareType");
        C19981l.m26525g(platformName, "platformName");
        C19981l.m26525g(platformVersion, "platformVersion");
        C19981l.m26525g(manufacturer, "manufacturer");
        C19981l.m26525g(model, "model");
        C19981l.m26525g(stableIdentifier, "stableIdentifier");
        C19981l.m26525g(buildType, "buildType");
        C19981l.m26525g(applicationId, "applicationId");
        return new IDeviceInfo(deviceId, buildVersion, hardwareType, platformName, machineName, platformVersion, manufacturer, model, stableIdentifier, buildType, isDiagnosticsSubmissionAllowed, applicationId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IDeviceInfo)) {
            return false;
        }
        IDeviceInfo iDeviceInfo = (IDeviceInfo) other;
        return C19981l.m26521c(this.deviceId, iDeviceInfo.deviceId) && C19981l.m26521c(this.buildVersion, iDeviceInfo.buildVersion) && C19981l.m26521c(this.hardwareType, iDeviceInfo.hardwareType) && C19981l.m26521c(this.platformName, iDeviceInfo.platformName) && C19981l.m26521c(this.machineName, iDeviceInfo.machineName) && C19981l.m26521c(this.platformVersion, iDeviceInfo.platformVersion) && C19981l.m26521c(this.manufacturer, iDeviceInfo.manufacturer) && C19981l.m26521c(this.model, iDeviceInfo.model) && C19981l.m26521c(this.stableIdentifier, iDeviceInfo.stableIdentifier) && this.buildType == iDeviceInfo.buildType && this.isDiagnosticsSubmissionAllowed == iDeviceInfo.isDiagnosticsSubmissionAllowed && C19981l.m26521c(this.applicationId, iDeviceInfo.applicationId);
    }

    public final String getApplicationId() {
        return this.applicationId;
    }

    public final BuildType getBuildType() {
        return this.buildType;
    }

    public final String getBuildVersion() {
        return this.buildVersion;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getHardwareType() {
        return this.hardwareType;
    }

    public final String getMachineName() {
        return this.machineName;
    }

    public final String getManufacturer() {
        return this.manufacturer;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getPlatformName() {
        return this.platformName;
    }

    public final String getPlatformVersion() {
        return this.platformVersion;
    }

    public final String getStableIdentifier() {
        return this.stableIdentifier;
    }

    public int hashCode() {
        int iM3853a = C2448C.m3853a(C2448C.m3853a(C2448C.m3853a(this.deviceId.hashCode() * 31, 31, this.buildVersion), 31, this.hardwareType), 31, this.platformName);
        String str = this.machineName;
        return this.applicationId.hashCode() + C1364j.m2296b((this.buildType.hashCode() + C2448C.m3853a(C2448C.m3853a(C2448C.m3853a(C2448C.m3853a((iM3853a + (str == null ? 0 : str.hashCode())) * 31, 31, this.platformVersion), 31, this.manufacturer), 31, this.model), 31, this.stableIdentifier)) * 31, 31, this.isDiagnosticsSubmissionAllowed);
    }

    public final boolean isDiagnosticsSubmissionAllowed() {
        return this.isDiagnosticsSubmissionAllowed;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("IDeviceInfo(deviceId=");
        sb2.append(this.deviceId);
        sb2.append(", buildVersion=");
        sb2.append(this.buildVersion);
        sb2.append(", hardwareType=");
        sb2.append(this.hardwareType);
        sb2.append(", platformName=");
        sb2.append(this.platformName);
        sb2.append(", machineName=");
        sb2.append(this.machineName);
        sb2.append(", platformVersion=");
        sb2.append(this.platformVersion);
        sb2.append(", manufacturer=");
        sb2.append(this.manufacturer);
        sb2.append(", model=");
        sb2.append(this.model);
        sb2.append(", stableIdentifier=");
        sb2.append(this.stableIdentifier);
        sb2.append(", buildType=");
        sb2.append(this.buildType);
        sb2.append(", isDiagnosticsSubmissionAllowed=");
        sb2.append(this.isDiagnosticsSubmissionAllowed);
        sb2.append(", applicationId=");
        return C1787a.m3020f(sb2, this.applicationId, ')');
    }

    public /* synthetic */ IDeviceInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, BuildType buildType, boolean z10, String str10, int i10, C19976g c19976g) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, buildType, z10, (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? "" : str10);
    }

    public /* synthetic */ IDeviceInfo(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, BuildType buildType, boolean z10, String str10, int i10, C19976g c19976g) {
        this(context, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? INSTANCE.getBuildVersion(context) : str2, (i10 & 8) != 0 ? INSTANCE.getHardwareType() : str3, (i10 & 16) != 0 ? "Android" : str4, (i10 & 32) != 0 ? INSTANCE.getMachineName$AMSKit_fullRelease(context) : str5, (i10 & 64) != 0 ? Build.VERSION.RELEASE : str6, (i10 & 128) != 0 ? INSTANCE.getManufacturer() : str7, (i10 & 256) != 0 ? Companion.getModel$AMSKit_fullRelease$default(INSTANCE, null, 1, null) : str8, (i10 & 512) != 0 ? AMSStableIdentifierKt.getAppleStableIdentifier(context) : str9, (i10 & 1024) != 0 ? INSTANCE.getBuildType$AMSKit_fullRelease() : buildType, (i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0 ? false : z10, (i10 & 4096) != 0 ? context.getPackageName() : str10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IDeviceInfo(Context context, String deviceId, String buildVersion, String hardwareType, String platformName, String str, String platformVersion, String manufacturer, String model, String stableIdentifier, BuildType buildType, boolean z10, String applicationId) {
        this(deviceId, buildVersion, hardwareType, platformName, str, platformVersion, manufacturer, model, stableIdentifier, buildType, z10, applicationId);
        C19981l.m26525g(context, "context");
        C19981l.m26525g(deviceId, "deviceId");
        C19981l.m26525g(buildVersion, "buildVersion");
        C19981l.m26525g(hardwareType, "hardwareType");
        C19981l.m26525g(platformName, "platformName");
        C19981l.m26525g(platformVersion, "platformVersion");
        C19981l.m26525g(manufacturer, "manufacturer");
        C19981l.m26525g(model, "model");
        C19981l.m26525g(stableIdentifier, "stableIdentifier");
        C19981l.m26525g(buildType, "buildType");
        C19981l.m26525g(applicationId, "applicationId");
    }
}
