package com.apple.mediaservices.amskit.metrics;

import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b=\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0007R\u0011\u0010\u001e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0007R\u0011\u0010 \u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b!\u0010\u0007R\u0011\u0010\"\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b#\u0010\u0007R\u0011\u0010$\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b%\u0010\u0007R\u0011\u0010&\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b'\u0010\u0007R\u0011\u0010(\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b)\u0010\u0007R\u0011\u0010*\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b+\u0010\u0007R\u0011\u0010,\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b-\u0010\u0007R\u0011\u0010.\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b/\u0010\u0007R\u0011\u00100\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b1\u0010\u0007R\u0011\u00102\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b3\u0010\u0007R\u0011\u00104\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b5\u0010\u0007R\u0011\u00106\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b7\u0010\u0007R\u0011\u00108\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b9\u0010\u0007R\u0011\u0010:\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b;\u0010\u0007R\u0011\u0010<\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b=\u0010\u0007R\u0011\u0010>\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b?\u0010\u0007R\u0011\u0010@\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bA\u0010\u0007¨\u0006B"}, d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;", "", "<init>", "()V", "ActionType", "", "getActionType", "()Ljava/lang/String;", "Anonymous", "getAnonymous", "BaseVersion", "getBaseVersion", "BundleIdentifier", "getBundleIdentifier", "BundleVersion", "getBundleVersion", "CanaryIdentifier", "getCanaryIdentifier", "ClientIdentifier", "getClientIdentifier", "ClientBuildType", "getClientBuildType", "EngagementMetrics", "getEngagementMetrics", "HardwareBrand", "getHardwareBrand", "HardwareFamily", "getHardwareFamily", "HardwareModel", "getHardwareModel", "Identifier", "getIdentifier", "OperatingSystemBuildNumber", "getOperatingSystemBuildNumber", "OperatingSystemName", "getOperatingSystemName", "PageContext", "getPageContext", "PageDetails", "getPageDetails", "PageIdentifier", "getPageIdentifier", "PageType", "getPageType", "PageUrl", "getPageUrl", "Platform", "getPlatform", "PlatformVersion", "getPlatformVersion", "StorefrontHeader", "getStorefrontHeader", "TargetIdentifier", "getTargetIdentifier", "TargetType", "getTargetType", "TimePoint", "getTimePoint", "TimezoneOffset", "getTimezoneOffset", "Topic", "getTopic", "Type", "getType", "Version", "getVersion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MetricsEventKeys {
    public static final MetricsEventKeys INSTANCE = new MetricsEventKeys();

    private MetricsEventKeys() {
    }

    public final String getActionType() {
        String strMetricsEventKeysActionType = AppleMediaServicesCore.MetricsEventKeysActionType();
        l.f(strMetricsEventKeysActionType, "MetricsEventKeysActionType(...)");
        return strMetricsEventKeysActionType;
    }

    public final String getAnonymous() {
        String strMetricsEventKeysAnonymous = AppleMediaServicesCore.MetricsEventKeysAnonymous();
        l.f(strMetricsEventKeysAnonymous, "MetricsEventKeysAnonymous(...)");
        return strMetricsEventKeysAnonymous;
    }

    public final String getBaseVersion() {
        String strMetricsEventKeysBaseVersion = AppleMediaServicesCore.MetricsEventKeysBaseVersion();
        l.f(strMetricsEventKeysBaseVersion, "MetricsEventKeysBaseVersion(...)");
        return strMetricsEventKeysBaseVersion;
    }

    public final String getBundleIdentifier() {
        String strMetricsEventKeysBundleIdentifier = AppleMediaServicesCore.MetricsEventKeysBundleIdentifier();
        l.f(strMetricsEventKeysBundleIdentifier, "MetricsEventKeysBundleIdentifier(...)");
        return strMetricsEventKeysBundleIdentifier;
    }

    public final String getBundleVersion() {
        String strMetricsEventKeysBundleVersion = AppleMediaServicesCore.MetricsEventKeysBundleVersion();
        l.f(strMetricsEventKeysBundleVersion, "MetricsEventKeysBundleVersion(...)");
        return strMetricsEventKeysBundleVersion;
    }

    public final String getCanaryIdentifier() {
        String strMetricsEventKeysCanaryIdentifier = AppleMediaServicesCore.MetricsEventKeysCanaryIdentifier();
        l.f(strMetricsEventKeysCanaryIdentifier, "MetricsEventKeysCanaryIdentifier(...)");
        return strMetricsEventKeysCanaryIdentifier;
    }

    public final String getClientBuildType() {
        String strMetricsEventKeysClientBuildType = AppleMediaServicesCore.MetricsEventKeysClientBuildType();
        l.f(strMetricsEventKeysClientBuildType, "MetricsEventKeysClientBuildType(...)");
        return strMetricsEventKeysClientBuildType;
    }

    public final String getClientIdentifier() {
        String strMetricsEventKeysClientIdentifier = AppleMediaServicesCore.MetricsEventKeysClientIdentifier();
        l.f(strMetricsEventKeysClientIdentifier, "MetricsEventKeysClientIdentifier(...)");
        return strMetricsEventKeysClientIdentifier;
    }

    public final String getEngagementMetrics() {
        String strMetricsEventKeysEngagementMetrics = AppleMediaServicesCore.MetricsEventKeysEngagementMetrics();
        l.f(strMetricsEventKeysEngagementMetrics, "MetricsEventKeysEngagementMetrics(...)");
        return strMetricsEventKeysEngagementMetrics;
    }

    public final String getHardwareBrand() {
        String strMetricsEventKeysHardwareBrand = AppleMediaServicesCore.MetricsEventKeysHardwareBrand();
        l.f(strMetricsEventKeysHardwareBrand, "MetricsEventKeysHardwareBrand(...)");
        return strMetricsEventKeysHardwareBrand;
    }

    public final String getHardwareFamily() {
        String strMetricsEventKeysHardwareFamily = AppleMediaServicesCore.MetricsEventKeysHardwareFamily();
        l.f(strMetricsEventKeysHardwareFamily, "MetricsEventKeysHardwareFamily(...)");
        return strMetricsEventKeysHardwareFamily;
    }

    public final String getHardwareModel() {
        String strMetricsEventKeysHardwareModel = AppleMediaServicesCore.MetricsEventKeysHardwareModel();
        l.f(strMetricsEventKeysHardwareModel, "MetricsEventKeysHardwareModel(...)");
        return strMetricsEventKeysHardwareModel;
    }

    public final String getIdentifier() {
        String strMetricsEventKeysIdentifier = AppleMediaServicesCore.MetricsEventKeysIdentifier();
        l.f(strMetricsEventKeysIdentifier, "MetricsEventKeysIdentifier(...)");
        return strMetricsEventKeysIdentifier;
    }

    public final String getOperatingSystemBuildNumber() {
        String strMetricsEventKeysOperatingSystemBuildNumber = AppleMediaServicesCore.MetricsEventKeysOperatingSystemBuildNumber();
        l.f(strMetricsEventKeysOperatingSystemBuildNumber, "MetricsEventKeysOperatingSystemBuildNumber(...)");
        return strMetricsEventKeysOperatingSystemBuildNumber;
    }

    public final String getOperatingSystemName() {
        String strMetricsEventKeysOperatingSystemName = AppleMediaServicesCore.MetricsEventKeysOperatingSystemName();
        l.f(strMetricsEventKeysOperatingSystemName, "MetricsEventKeysOperatingSystemName(...)");
        return strMetricsEventKeysOperatingSystemName;
    }

    public final String getPageContext() {
        String strMetricsEventKeysPageContext = AppleMediaServicesCore.MetricsEventKeysPageContext();
        l.f(strMetricsEventKeysPageContext, "MetricsEventKeysPageContext(...)");
        return strMetricsEventKeysPageContext;
    }

    public final String getPageDetails() {
        String strMetricsEventKeysPageDetails = AppleMediaServicesCore.MetricsEventKeysPageDetails();
        l.f(strMetricsEventKeysPageDetails, "MetricsEventKeysPageDetails(...)");
        return strMetricsEventKeysPageDetails;
    }

    public final String getPageIdentifier() {
        String strMetricsEventKeysPageIdentifier = AppleMediaServicesCore.MetricsEventKeysPageIdentifier();
        l.f(strMetricsEventKeysPageIdentifier, "MetricsEventKeysPageIdentifier(...)");
        return strMetricsEventKeysPageIdentifier;
    }

    public final String getPageType() {
        String strMetricsEventKeysPageType = AppleMediaServicesCore.MetricsEventKeysPageType();
        l.f(strMetricsEventKeysPageType, "MetricsEventKeysPageType(...)");
        return strMetricsEventKeysPageType;
    }

    public final String getPageUrl() {
        String strMetricsEventKeysPageUrl = AppleMediaServicesCore.MetricsEventKeysPageUrl();
        l.f(strMetricsEventKeysPageUrl, "MetricsEventKeysPageUrl(...)");
        return strMetricsEventKeysPageUrl;
    }

    public final String getPlatform() {
        String strMetricsEventKeysPlatform = AppleMediaServicesCore.MetricsEventKeysPlatform();
        l.f(strMetricsEventKeysPlatform, "MetricsEventKeysPlatform(...)");
        return strMetricsEventKeysPlatform;
    }

    public final String getPlatformVersion() {
        String strMetricsEventKeysPlatformVersion = AppleMediaServicesCore.MetricsEventKeysPlatformVersion();
        l.f(strMetricsEventKeysPlatformVersion, "MetricsEventKeysPlatformVersion(...)");
        return strMetricsEventKeysPlatformVersion;
    }

    public final String getStorefrontHeader() {
        String strMetricsEventKeysStorefrontHeader = AppleMediaServicesCore.MetricsEventKeysStorefrontHeader();
        l.f(strMetricsEventKeysStorefrontHeader, "MetricsEventKeysStorefrontHeader(...)");
        return strMetricsEventKeysStorefrontHeader;
    }

    public final String getTargetIdentifier() {
        String strMetricsEventKeysTargetIdentifier = AppleMediaServicesCore.MetricsEventKeysTargetIdentifier();
        l.f(strMetricsEventKeysTargetIdentifier, "MetricsEventKeysTargetIdentifier(...)");
        return strMetricsEventKeysTargetIdentifier;
    }

    public final String getTargetType() {
        String strMetricsEventKeysTargetType = AppleMediaServicesCore.MetricsEventKeysTargetType();
        l.f(strMetricsEventKeysTargetType, "MetricsEventKeysTargetType(...)");
        return strMetricsEventKeysTargetType;
    }

    public final String getTimePoint() {
        String strMetricsEventKeysTimePoint = AppleMediaServicesCore.MetricsEventKeysTimePoint();
        l.f(strMetricsEventKeysTimePoint, "MetricsEventKeysTimePoint(...)");
        return strMetricsEventKeysTimePoint;
    }

    public final String getTimezoneOffset() {
        String strMetricsEventKeysTimezoneOffset = AppleMediaServicesCore.MetricsEventKeysTimezoneOffset();
        l.f(strMetricsEventKeysTimezoneOffset, "MetricsEventKeysTimezoneOffset(...)");
        return strMetricsEventKeysTimezoneOffset;
    }

    public final String getTopic() {
        String strMetricsEventKeysTopic = AppleMediaServicesCore.MetricsEventKeysTopic();
        l.f(strMetricsEventKeysTopic, "MetricsEventKeysTopic(...)");
        return strMetricsEventKeysTopic;
    }

    public final String getType() {
        String strMetricsEventKeysType = AppleMediaServicesCore.MetricsEventKeysType();
        l.f(strMetricsEventKeysType, "MetricsEventKeysType(...)");
        return strMetricsEventKeysType;
    }

    public final String getVersion() {
        String strMetricsEventKeysVersion = AppleMediaServicesCore.MetricsEventKeysVersion();
        l.f(strMetricsEventKeysVersion, "MetricsEventKeysVersion(...)");
        return strMetricsEventKeysVersion;
    }
}
