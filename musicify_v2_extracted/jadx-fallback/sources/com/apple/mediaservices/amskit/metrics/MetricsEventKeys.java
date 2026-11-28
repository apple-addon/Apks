package com.apple.mediaservices.amskit.metrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b=\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R\u0011\u0010\u0012\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007R\u0011\u0010\u0014\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0007R\u0011\u0010\u0016\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0007R\u0011\u0010\u0018\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0007R\u0011\u0010\u001a\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0007R\u0011\u0010\u001c\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0007R\u0011\u0010\u001e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0007R\u0011\u0010 \u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b!\u0010\u0007R\u0011\u0010\"\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b#\u0010\u0007R\u0011\u0010$\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b%\u0010\u0007R\u0011\u0010&\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b'\u0010\u0007R\u0011\u0010(\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b)\u0010\u0007R\u0011\u0010*\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b+\u0010\u0007R\u0011\u0010,\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b-\u0010\u0007R\u0011\u0010.\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b/\u0010\u0007R\u0011\u00100\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b1\u0010\u0007R\u0011\u00102\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b3\u0010\u0007R\u0011\u00104\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b5\u0010\u0007R\u0011\u00106\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b7\u0010\u0007R\u0011\u00108\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b9\u0010\u0007R\u0011\u0010:\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b;\u0010\u0007R\u0011\u0010<\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b=\u0010\u0007R\u0011\u0010>\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b?\u0010\u0007R\u0011\u0010@\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bA\u0010\u0007¨\u0006B"}, d2 = {"Lcom/apple/mediaservices/amskit/metrics/MetricsEventKeys;", "", "<init>", "()V", "ActionType", "", "getActionType", "()Ljava/lang/String;", "Anonymous", "getAnonymous", "BaseVersion", "getBaseVersion", "BundleIdentifier", "getBundleIdentifier", "BundleVersion", "getBundleVersion", "CanaryIdentifier", "getCanaryIdentifier", "ClientIdentifier", "getClientIdentifier", "ClientBuildType", "getClientBuildType", "EngagementMetrics", "getEngagementMetrics", "HardwareBrand", "getHardwareBrand", "HardwareFamily", "getHardwareFamily", "HardwareModel", "getHardwareModel", "Identifier", "getIdentifier", "OperatingSystemBuildNumber", "getOperatingSystemBuildNumber", "OperatingSystemName", "getOperatingSystemName", "PageContext", "getPageContext", "PageDetails", "getPageDetails", "PageIdentifier", "getPageIdentifier", "PageType", "getPageType", "PageUrl", "getPageUrl", "Platform", "getPlatform", "PlatformVersion", "getPlatformVersion", "StorefrontHeader", "getStorefrontHeader", "TargetIdentifier", "getTargetIdentifier", "TargetType", "getTargetType", "TimePoint", "getTimePoint", "TimezoneOffset", "getTimezoneOffset", "Topic", "getTopic", "Type", "getType", "Version", "getVersion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MetricsEventKeys {
    public static final com.apple.mediaservices.amskit.metrics.MetricsEventKeys INSTANCE = null;

    static {
            com.apple.mediaservices.amskit.metrics.MetricsEventKeys r0 = new com.apple.mediaservices.amskit.metrics.MetricsEventKeys
            r0.<init>()
            com.apple.mediaservices.amskit.metrics.MetricsEventKeys.INSTANCE = r0
            return
    }

    private MetricsEventKeys() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.String getActionType() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysActionType()
            java.lang.String r0 = "MetricsEventKeysActionType(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getAnonymous() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysAnonymous()
            java.lang.String r0 = "MetricsEventKeysAnonymous(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getBaseVersion() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysBaseVersion()
            java.lang.String r0 = "MetricsEventKeysBaseVersion(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getBundleIdentifier() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysBundleIdentifier()
            java.lang.String r0 = "MetricsEventKeysBundleIdentifier(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getBundleVersion() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysBundleVersion()
            java.lang.String r0 = "MetricsEventKeysBundleVersion(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getCanaryIdentifier() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysCanaryIdentifier()
            java.lang.String r0 = "MetricsEventKeysCanaryIdentifier(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getClientBuildType() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysClientBuildType()
            java.lang.String r0 = "MetricsEventKeysClientBuildType(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getClientIdentifier() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysClientIdentifier()
            java.lang.String r0 = "MetricsEventKeysClientIdentifier(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getEngagementMetrics() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysEngagementMetrics()
            java.lang.String r0 = "MetricsEventKeysEngagementMetrics(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getHardwareBrand() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysHardwareBrand()
            java.lang.String r0 = "MetricsEventKeysHardwareBrand(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getHardwareFamily() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysHardwareFamily()
            java.lang.String r0 = "MetricsEventKeysHardwareFamily(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getHardwareModel() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysHardwareModel()
            java.lang.String r0 = "MetricsEventKeysHardwareModel(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getIdentifier() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysIdentifier()
            java.lang.String r0 = "MetricsEventKeysIdentifier(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getOperatingSystemBuildNumber() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysOperatingSystemBuildNumber()
            java.lang.String r0 = "MetricsEventKeysOperatingSystemBuildNumber(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getOperatingSystemName() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysOperatingSystemName()
            java.lang.String r0 = "MetricsEventKeysOperatingSystemName(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getPageContext() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysPageContext()
            java.lang.String r0 = "MetricsEventKeysPageContext(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getPageDetails() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysPageDetails()
            java.lang.String r0 = "MetricsEventKeysPageDetails(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getPageIdentifier() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysPageIdentifier()
            java.lang.String r0 = "MetricsEventKeysPageIdentifier(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getPageType() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysPageType()
            java.lang.String r0 = "MetricsEventKeysPageType(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getPageUrl() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysPageUrl()
            java.lang.String r0 = "MetricsEventKeysPageUrl(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getPlatform() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysPlatform()
            java.lang.String r0 = "MetricsEventKeysPlatform(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getPlatformVersion() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysPlatformVersion()
            java.lang.String r0 = "MetricsEventKeysPlatformVersion(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getStorefrontHeader() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysStorefrontHeader()
            java.lang.String r0 = "MetricsEventKeysStorefrontHeader(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getTargetIdentifier() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysTargetIdentifier()
            java.lang.String r0 = "MetricsEventKeysTargetIdentifier(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getTargetType() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysTargetType()
            java.lang.String r0 = "MetricsEventKeysTargetType(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getTimePoint() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysTimePoint()
            java.lang.String r0 = "MetricsEventKeysTimePoint(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getTimezoneOffset() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysTimezoneOffset()
            java.lang.String r0 = "MetricsEventKeysTimezoneOffset(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getTopic() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysTopic()
            java.lang.String r0 = "MetricsEventKeysTopic(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getType() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysType()
            java.lang.String r0 = "MetricsEventKeysType(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    public final java.lang.String getVersion() {
            r1 = this;
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.AppleMediaServicesCore.MetricsEventKeysVersion()
            java.lang.String r0 = "MetricsEventKeysVersion(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }
}
