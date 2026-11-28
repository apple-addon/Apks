package com.apple.mediaservices.amskit.bindings;

import bi.C10076o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.tools.Info;
import p000A.C0001b;
import p150H.C1787a;
import p195J3.C2462J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0002\u001a\n\u0010\u0007\u001a\u00020\u0006*\u00020\u0002\u001a\n\u0010\b\u001a\u00020\u0006*\u00020\u0002¨\u0006\t"}, m26487d2 = {"generateProvider", "Lorg/bytedeco/javacpp/tools/Info;", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "provider", "", "generateMetricsIdentifier", "", "generateMetricsProvider", "generateMetricsEventKeys", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GenerateMetricsKt {
    public static final void generateMetricsEventKeys(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        collectInfoMaps.Info("AMSCore::MetricsEventKeys::auto").cppTypes("String");
        for (String str : C10076o.m14390t("ActionType", "Anonymous", "BaseVersion", "BundleIdentifier", "BundleVersion", "CanaryIdentifier", "ClientIdentifier", "ClientBuildType", "EngagementMetrics", "HardwareBrand", "HardwareFamily", "HardwareModel", "Identifier", "OperatingSystemBuildNumber", "OperatingSystemName", "PageContext", "PageDetails", "PageIdentifier", "PageType", "PageUrl", "Platform", "PlatformVersion", "StorefrontHeader", "TargetIdentifier", "TargetType", "TimePoint", "TimezoneOffset", "Topic", "Type", "Version")) {
            collectInfoMaps.Info(C0001b.m5e("AMSCore::MetricsEventKeys::", str)).javaNames(C0001b.m5e("MetricsEventKeys", str));
        }
    }

    public static final void generateMetricsIdentifier(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        collectInfoMaps.Info("AMSCore::MetricsIdentifierKey").skip().pointerTypes("MetricsIdentifierKeyBinding");
        generateProvider(collectInfoMaps, "IMetricsIdentifierProvider");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IMetricsIdentifierProvider>").annotations("@SharedPtr").pointerTypes("IMetricsIdentifierProvider");
        collectInfoMaps.Info("AMSCore::IMetricsIdentifierProvider::makeDefault").skip();
        collectInfoMaps.Info("AMSCore::IMetricsIdentifierProvider::MetricsIdentifier").annotations("@StdString").pointerTypes("String");
        collectInfoMaps.Info("AMSCore::IMetricsIdentifierProvider::getMetricsIdentifier").javaText("@ByVal @NoException(true) public native StringTask getMetricsIdentifier(@ByVal MetricsIdentifierKeyBinding key);");
    }

    public static final void generateMetricsProvider(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        generateProvider(collectInfoMaps, "IMetricsProvider");
        generateMetricsEventKeys(collectInfoMaps);
        collectInfoMaps.Info("AMSCore::IMetricsProvider::auto").pointerTypes("String").annotations("@StdString");
        collectInfoMaps.Info("AMSCore::LoadURLMetricsEvent::auto").pointerTypes("String").annotations("@StdString");
        collectInfoMaps.Info("AMSCore::MetricsLoggingEvent::auto").pointerTypes("String").annotations("@StdString");
        collectInfoMaps.Info("AMSCore::MetricsLoggingSubsystems::auto").pointerTypes("String").annotations("@StdString");
        collectInfoMaps.Info("AMSCore::OptionalRef<const std::string>").pointerTypes("BytePointer").annotations("@OptionalRef");
        collectInfoMaps.Info("AMSCore::IDeviceInfo::PlatformVersion", "IDeviceInfo::PlatformVersion", "IDeviceInfo::Platform").pointerTypes("String").annotations("@StdString");
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "std::shared_ptr<AMSCore::IMetricsProvider>", "IMetricsProvider", "IMetricsProvider", "IMetricsProvider", null, new StorageType.SharedPointer("AMSCore::IMetricsProvider"), null, null, new String[]{"Expected<std::shared_ptr<AMSCore::IMetricsProvider> >"}, C13449BR.isButtonEnabled, null);
        collectInfoMaps.Info(MetricsProviderExtensionKt.EVENT_NAMESPACE, "IMetricsProvider::Event").pointerTypes("IMetricsProvider.Event").virtualize();
        collectInfoMaps.Info("AMSCore::IMetricsProvider::Event::lockSession").skip();
        collectInfoMaps.Info("AMSCore::LoadURLMetricsEvent").purify();
        collectInfoMaps.Info("std::unique_ptr<AMSCore::IMetricsProvider::Event>").annotations("@StdMove").pointerTypes("EventUPtr");
        collectInfoMaps.Info("const std::vector<std::unique_ptr<AMSCore::IMetricsProvider::Event> >", "std::vector<std::unique_ptr<AMSCore::IMetricsProvider::Event> >").javaText("public native void reserve(@Cast(\"size_t\") long i);\npublic native void emplace_back(@ByRef(true) EventUPtr event);").pointerTypes("MetricsVector").annotations("@ByRef(true)").define();
        collectInfoMaps.Info("std::optional<std::string>").pointerTypes("String").annotations("@OptionalStringAdapter", "@androidx.annotation.Nullable");
        collectInfoMaps.Info("AMSCore::IDeviceInfo").skip();
        collectInfoMaps.Info("AMSCore::FinanceMetricsEvent::extractMetricEvent").skip();
        collectInfoMaps.Info("AMSCore::MetricsLogLevel").enumerate().pointerTypes("byte").annotations("@Cast(\"AMSCore::MetricsLogLevel\")");
        collectInfoMaps.Info("AMSCore::MetricsLoggingEvent").purify();
        collectInfoMaps.Info("std::pair<AMSCore::TimePoint, AMSCore::AnyMap>").pointerTypes("TimePointAnyMapPair");
        collectInfoMaps.Info("std::vector<std::pair<AMSCore::TimePoint, AMSCore::AnyMap> >", "const std::vector<std::pair<AMSCore::TimePoint, AMSCore::AnyMap> >").pointerTypes("TimePointAnyMapPairVector");
        collectInfoMaps.Info("AMSCore::MetricsLoggingEvent::withLogLevel").javaText("@ByRef public native MetricsLoggingEvent withLogLevel(@Cast(\"AMSCore::MetricsLogLevel\") byte logLevel);");
        collectInfoMaps.Info("AMSCore::MetricsLoggingEvent::withBreadcrumbs").javaText("@ByRef public native MetricsLoggingEvent withBreadcrumbs(@ByVal TimePointAnyMapPairVector breadcrumbs);");
    }

    public static final Info generateProvider(CollectInfoMaps collectInfoMaps, String provider) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        C19981l.m26525g(provider, "provider");
        collectInfoMaps.Info(C1787a.m3020f(new StringBuilder("AMSCore::Interface<"), provider, '>'), C2462J.m3878c('>', "AMSCore::Interface<AMSCore::", provider)).pointerTypes("Pointer");
        collectInfoMaps.Info(C2462J.m3878c('>', "AMSCore::ServiceProvider<", provider), C2462J.m3878c('>', "AMSCore::ServiceProvider<AMSCore::", provider)).pointerTypes("ServiceProvider".concat(provider)).skipDefaults().purify();
        collectInfoMaps.Info("AMSCore::AsyncServiceProvider<" + provider + '>', C2462J.m3878c('>', "AMSCore::AsyncServiceProvider<AMSCore::", provider)).pointerTypes("AsyncServiceProvider".concat(provider)).skipDefaults().purify();
        Info infoPurify = collectInfoMaps.Info("AMSCore::".concat(provider)).pointerTypes(provider).skipDefaults().purify();
        C19981l.m26524f(infoPurify, "purify(...)");
        return infoPurify;
    }
}
