package com.apple.mediaservices.amskit.metrics;

import com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b=\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0007R\u0011\u0010\u001e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0007R\u0011\u0010 \u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b!\u0010\u0007R\u0011\u0010\"\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b#\u0010\u0007R\u0011\u0010$\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b%\u0010\u0007R\u0011\u0010&\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b'\u0010\u0007R\u0011\u0010(\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b)\u0010\u0007R\u0011\u0010*\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b+\u0010\u0007R\u0011\u0010,\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b-\u0010\u0007R\u0011\u0010.\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b/\u0010\u0007R\u0011\u00100\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b1\u0010\u0007R\u0011\u00102\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b3\u0010\u0007R\u0011\u00104\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b5\u0010\u0007R\u0011\u00106\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b7\u0010\u0007R\u0011\u00108\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b9\u0010\u0007R\u0011\u0010:\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b;\u0010\u0007R\u0011\u0010<\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b=\u0010\u0007R\u0011\u0010>\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b?\u0010\u0007R\u0011\u0010@\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bA\u0010\u0007¨\u0006B"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;", "", "<init>", "()V", "ActionType", "", "getActionType", "()Ljava/lang/String;", "Anonymous", "getAnonymous", "BaseVersion", "getBaseVersion", "BundleIdentifier", "getBundleIdentifier", "BundleVersion", "getBundleVersion", "CanaryIdentifier", "getCanaryIdentifier", "ClientIdentifier", "getClientIdentifier", "ClientBuildType", "getClientBuildType", "EngagementMetrics", "getEngagementMetrics", "HardwareBrand", "getHardwareBrand", "HardwareFamily", "getHardwareFamily", "HardwareModel", "getHardwareModel", "Identifier", "getIdentifier", "OperatingSystemBuildNumber", "getOperatingSystemBuildNumber", "OperatingSystemName", "getOperatingSystemName", "PageContext", "getPageContext", "PageDetails", "getPageDetails", "PageIdentifier", "getPageIdentifier", "PageType", "getPageType", "PageUrl", "getPageUrl", "Platform", "getPlatform", "PlatformVersion", "getPlatformVersion", "StorefrontHeader", "getStorefrontHeader", "TargetIdentifier", "getTargetIdentifier", "TargetType", "getTargetType", "TimePoint", "getTimePoint", "TimezoneOffset", "getTimezoneOffset", "Topic", "getTopic", "Type", "getType", "Version", "getVersion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MetricsEventKeys {
    public static final MetricsEventKeys INSTANCE = new MetricsEventKeys();

    private MetricsEventKeys() {
    }

    public final String getActionType() {
        String strMetricsEventKeysActionType = AppleMediaServicesCore.MetricsEventKeysActionType();
        C19981l.m26524f(strMetricsEventKeysActionType, "MetricsEventKeysActionType(...)");
        return strMetricsEventKeysActionType;
    }

    public final String getAnonymous() {
        String strMetricsEventKeysAnonymous = AppleMediaServicesCore.MetricsEventKeysAnonymous();
        C19981l.m26524f(strMetricsEventKeysAnonymous, "MetricsEventKeysAnonymous(...)");
        return strMetricsEventKeysAnonymous;
    }

    public final String getBaseVersion() {
        String strMetricsEventKeysBaseVersion = AppleMediaServicesCore.MetricsEventKeysBaseVersion();
        C19981l.m26524f(strMetricsEventKeysBaseVersion, "MetricsEventKeysBaseVersion(...)");
        return strMetricsEventKeysBaseVersion;
    }

    public final String getBundleIdentifier() {
        String strMetricsEventKeysBundleIdentifier = AppleMediaServicesCore.MetricsEventKeysBundleIdentifier();
        C19981l.m26524f(strMetricsEventKeysBundleIdentifier, "MetricsEventKeysBundleIdentifier(...)");
        return strMetricsEventKeysBundleIdentifier;
    }

    public final String getBundleVersion() {
        String strMetricsEventKeysBundleVersion = AppleMediaServicesCore.MetricsEventKeysBundleVersion();
        C19981l.m26524f(strMetricsEventKeysBundleVersion, "MetricsEventKeysBundleVersion(...)");
        return strMetricsEventKeysBundleVersion;
    }

    public final String getCanaryIdentifier() {
        String strMetricsEventKeysCanaryIdentifier = AppleMediaServicesCore.MetricsEventKeysCanaryIdentifier();
        C19981l.m26524f(strMetricsEventKeysCanaryIdentifier, "MetricsEventKeysCanaryIdentifier(...)");
        return strMetricsEventKeysCanaryIdentifier;
    }

    public final String getClientBuildType() {
        String strMetricsEventKeysClientBuildType = AppleMediaServicesCore.MetricsEventKeysClientBuildType();
        C19981l.m26524f(strMetricsEventKeysClientBuildType, "MetricsEventKeysClientBuildType(...)");
        return strMetricsEventKeysClientBuildType;
    }

    public final String getClientIdentifier() {
        String strMetricsEventKeysClientIdentifier = AppleMediaServicesCore.MetricsEventKeysClientIdentifier();
        C19981l.m26524f(strMetricsEventKeysClientIdentifier, "MetricsEventKeysClientIdentifier(...)");
        return strMetricsEventKeysClientIdentifier;
    }

    public final String getEngagementMetrics() {
        String strMetricsEventKeysEngagementMetrics = AppleMediaServicesCore.MetricsEventKeysEngagementMetrics();
        C19981l.m26524f(strMetricsEventKeysEngagementMetrics, "MetricsEventKeysEngagementMetrics(...)");
        return strMetricsEventKeysEngagementMetrics;
    }

    public final String getHardwareBrand() {
        String strMetricsEventKeysHardwareBrand = AppleMediaServicesCore.MetricsEventKeysHardwareBrand();
        C19981l.m26524f(strMetricsEventKeysHardwareBrand, "MetricsEventKeysHardwareBrand(...)");
        return strMetricsEventKeysHardwareBrand;
    }

    public final String getHardwareFamily() {
        String strMetricsEventKeysHardwareFamily = AppleMediaServicesCore.MetricsEventKeysHardwareFamily();
        C19981l.m26524f(strMetricsEventKeysHardwareFamily, "MetricsEventKeysHardwareFamily(...)");
        return strMetricsEventKeysHardwareFamily;
    }

    public final String getHardwareModel() {
        String strMetricsEventKeysHardwareModel = AppleMediaServicesCore.MetricsEventKeysHardwareModel();
        C19981l.m26524f(strMetricsEventKeysHardwareModel, "MetricsEventKeysHardwareModel(...)");
        return strMetricsEventKeysHardwareModel;
    }

    public final String getIdentifier() {
        String strMetricsEventKeysIdentifier = AppleMediaServicesCore.MetricsEventKeysIdentifier();
        C19981l.m26524f(strMetricsEventKeysIdentifier, "MetricsEventKeysIdentifier(...)");
        return strMetricsEventKeysIdentifier;
    }

    public final String getOperatingSystemBuildNumber() {
        String strMetricsEventKeysOperatingSystemBuildNumber = AppleMediaServicesCore.MetricsEventKeysOperatingSystemBuildNumber();
        C19981l.m26524f(strMetricsEventKeysOperatingSystemBuildNumber, "MetricsEventKeysOperatingSystemBuildNumber(...)");
        return strMetricsEventKeysOperatingSystemBuildNumber;
    }

    public final String getOperatingSystemName() {
        String strMetricsEventKeysOperatingSystemName = AppleMediaServicesCore.MetricsEventKeysOperatingSystemName();
        C19981l.m26524f(strMetricsEventKeysOperatingSystemName, "MetricsEventKeysOperatingSystemName(...)");
        return strMetricsEventKeysOperatingSystemName;
    }

    public final String getPageContext() {
        String strMetricsEventKeysPageContext = AppleMediaServicesCore.MetricsEventKeysPageContext();
        C19981l.m26524f(strMetricsEventKeysPageContext, "MetricsEventKeysPageContext(...)");
        return strMetricsEventKeysPageContext;
    }

    public final String getPageDetails() {
        String strMetricsEventKeysPageDetails = AppleMediaServicesCore.MetricsEventKeysPageDetails();
        C19981l.m26524f(strMetricsEventKeysPageDetails, "MetricsEventKeysPageDetails(...)");
        return strMetricsEventKeysPageDetails;
    }

    public final String getPageIdentifier() {
        String strMetricsEventKeysPageIdentifier = AppleMediaServicesCore.MetricsEventKeysPageIdentifier();
        C19981l.m26524f(strMetricsEventKeysPageIdentifier, "MetricsEventKeysPageIdentifier(...)");
        return strMetricsEventKeysPageIdentifier;
    }

    public final String getPageType() {
        String strMetricsEventKeysPageType = AppleMediaServicesCore.MetricsEventKeysPageType();
        C19981l.m26524f(strMetricsEventKeysPageType, "MetricsEventKeysPageType(...)");
        return strMetricsEventKeysPageType;
    }

    public final String getPageUrl() {
        String strMetricsEventKeysPageUrl = AppleMediaServicesCore.MetricsEventKeysPageUrl();
        C19981l.m26524f(strMetricsEventKeysPageUrl, "MetricsEventKeysPageUrl(...)");
        return strMetricsEventKeysPageUrl;
    }

    public final String getPlatform() {
        String strMetricsEventKeysPlatform = AppleMediaServicesCore.MetricsEventKeysPlatform();
        C19981l.m26524f(strMetricsEventKeysPlatform, "MetricsEventKeysPlatform(...)");
        return strMetricsEventKeysPlatform;
    }

    public final String getPlatformVersion() {
        String strMetricsEventKeysPlatformVersion = AppleMediaServicesCore.MetricsEventKeysPlatformVersion();
        C19981l.m26524f(strMetricsEventKeysPlatformVersion, "MetricsEventKeysPlatformVersion(...)");
        return strMetricsEventKeysPlatformVersion;
    }

    public final String getStorefrontHeader() {
        String strMetricsEventKeysStorefrontHeader = AppleMediaServicesCore.MetricsEventKeysStorefrontHeader();
        C19981l.m26524f(strMetricsEventKeysStorefrontHeader, "MetricsEventKeysStorefrontHeader(...)");
        return strMetricsEventKeysStorefrontHeader;
    }

    public final String getTargetIdentifier() {
        String strMetricsEventKeysTargetIdentifier = AppleMediaServicesCore.MetricsEventKeysTargetIdentifier();
        C19981l.m26524f(strMetricsEventKeysTargetIdentifier, "MetricsEventKeysTargetIdentifier(...)");
        return strMetricsEventKeysTargetIdentifier;
    }

    public final String getTargetType() {
        String strMetricsEventKeysTargetType = AppleMediaServicesCore.MetricsEventKeysTargetType();
        C19981l.m26524f(strMetricsEventKeysTargetType, "MetricsEventKeysTargetType(...)");
        return strMetricsEventKeysTargetType;
    }

    public final String getTimePoint() {
        String strMetricsEventKeysTimePoint = AppleMediaServicesCore.MetricsEventKeysTimePoint();
        C19981l.m26524f(strMetricsEventKeysTimePoint, "MetricsEventKeysTimePoint(...)");
        return strMetricsEventKeysTimePoint;
    }

    public final String getTimezoneOffset() {
        String strMetricsEventKeysTimezoneOffset = AppleMediaServicesCore.MetricsEventKeysTimezoneOffset();
        C19981l.m26524f(strMetricsEventKeysTimezoneOffset, "MetricsEventKeysTimezoneOffset(...)");
        return strMetricsEventKeysTimezoneOffset;
    }

    public final String getTopic() {
        String strMetricsEventKeysTopic = AppleMediaServicesCore.MetricsEventKeysTopic();
        C19981l.m26524f(strMetricsEventKeysTopic, "MetricsEventKeysTopic(...)");
        return strMetricsEventKeysTopic;
    }

    public final String getType() {
        String strMetricsEventKeysType = AppleMediaServicesCore.MetricsEventKeysType();
        C19981l.m26524f(strMetricsEventKeysType, "MetricsEventKeysType(...)");
        return strMetricsEventKeysType;
    }

    public final String getVersion() {
        String strMetricsEventKeysVersion = AppleMediaServicesCore.MetricsEventKeysVersion();
        C19981l.m26524f(strMetricsEventKeysVersion, "MetricsEventKeysVersion(...)");
        return strMetricsEventKeysVersion;
    }
}
