package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0006*\u00020\u0002\u001a\n\u0010\u0007\u001a\u00020\u0006*\u00020\u0002\u001a\n\u0010\b\u001a\u00020\u0006*\u00020\u0002¨\u0006\t"}, d2 = {"generateProvider", "Lorg/bytedeco/javacpp/tools/Info;", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "provider", "", "generateMetricsIdentifier", "", "generateMetricsProvider", "generateMetricsEventKeys", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GenerateMetricsKt {
    public static final void generateMetricsEventKeys(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r33) {
            r0 = r33
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.String r1 = "AMSCore::MetricsEventKeys::auto"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "String"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.cppTypes(r2)
            java.lang.String r31 = "Type"
            java.lang.String r32 = "Version"
            java.lang.String r3 = "ActionType"
            java.lang.String r4 = "Anonymous"
            java.lang.String r5 = "BaseVersion"
            java.lang.String r6 = "BundleIdentifier"
            java.lang.String r7 = "BundleVersion"
            java.lang.String r8 = "CanaryIdentifier"
            java.lang.String r9 = "ClientIdentifier"
            java.lang.String r10 = "ClientBuildType"
            java.lang.String r11 = "EngagementMetrics"
            java.lang.String r12 = "HardwareBrand"
            java.lang.String r13 = "HardwareFamily"
            java.lang.String r14 = "HardwareModel"
            java.lang.String r15 = "Identifier"
            java.lang.String r16 = "OperatingSystemBuildNumber"
            java.lang.String r17 = "OperatingSystemName"
            java.lang.String r18 = "PageContext"
            java.lang.String r19 = "PageDetails"
            java.lang.String r20 = "PageIdentifier"
            java.lang.String r21 = "PageType"
            java.lang.String r22 = "PageUrl"
            java.lang.String r23 = "Platform"
            java.lang.String r24 = "PlatformVersion"
            java.lang.String r25 = "StorefrontHeader"
            java.lang.String r26 = "TargetIdentifier"
            java.lang.String r27 = "TargetType"
            java.lang.String r28 = "TimePoint"
            java.lang.String r29 = "TimezoneOffset"
            java.lang.String r30 = "Topic"
            java.lang.String[] r1 = new java.lang.String[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32}
            java.util.List r1 = p042bi.o.t(r1)
            java.util.Iterator r1 = r1.iterator()
        L62:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L8a
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r3 = "AMSCore::MetricsEventKeys::"
            java.lang.String r3 = A.b.e(r3, r2)
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r3 = r0.Info(r3)
            java.lang.String r4 = "MetricsEventKeys"
            java.lang.String r2 = A.b.e(r4, r2)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r3.javaNames(r2)
            goto L62
        L8a:
            return
    }

    public static final void generateMetricsIdentifier(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "AMSCore::MetricsIdentifierKey"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            org.bytedeco.javacpp.tools.Info r0 = r0.skip()
            java.lang.String r1 = "MetricsIdentifierKeyBinding"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.pointerTypes(r1)
            java.lang.String r0 = "IMetricsIdentifierProvider"
            generateProvider(r3, r0)
            java.lang.String r1 = "std::shared_ptr<AMSCore::IMetricsIdentifierProvider>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r3.Info(r1)
            java.lang.String r2 = "@SharedPtr"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r2)
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1.pointerTypes(r0)
            java.lang.String r0 = "AMSCore::IMetricsIdentifierProvider::makeDefault"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::IMetricsIdentifierProvider::MetricsIdentifier"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String r1 = "@StdString"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.annotations(r1)
            java.lang.String r1 = "String"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.pointerTypes(r1)
            java.lang.String r0 = "AMSCore::IMetricsIdentifierProvider::getMetricsIdentifier"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r3 = r3.Info(r0)
            java.lang.String r0 = "@ByVal @NoException(true) public native StringTask getMetricsIdentifier(@ByVal MetricsIdentifierKeyBinding key);"
            r3.javaText(r0)
            return
    }

    public static final void generateMetricsProvider(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r15) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r15, r0)
            java.lang.String r0 = "IMetricsProvider"
            generateProvider(r15, r0)
            generateMetricsEventKeys(r15)
            java.lang.String r0 = "AMSCore::IMetricsProvider::auto"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            java.lang.String r1 = "String"
            java.lang.String[] r2 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.pointerTypes(r2)
            java.lang.String r2 = "@StdString"
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r0.annotations(r3)
            java.lang.String r0 = "AMSCore::LoadURLMetricsEvent::auto"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            java.lang.String[] r3 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.pointerTypes(r3)
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r0.annotations(r3)
            java.lang.String r0 = "AMSCore::MetricsLoggingEvent::auto"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            java.lang.String[] r3 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.pointerTypes(r3)
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r0.annotations(r3)
            java.lang.String r0 = "AMSCore::MetricsLoggingSubsystems::auto"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            java.lang.String[] r3 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.pointerTypes(r3)
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r0.annotations(r3)
            java.lang.String r0 = "AMSCore::OptionalRef<const std::string>"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            java.lang.String r3 = "BytePointer"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r0 = r0.pointerTypes(r3)
            java.lang.String r3 = "@OptionalRef"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r0.annotations(r3)
            java.lang.String r0 = "IDeviceInfo::PlatformVersion"
            java.lang.String r3 = "IDeviceInfo::Platform"
            java.lang.String r4 = "AMSCore::IDeviceInfo::PlatformVersion"
            java.lang.String[] r0 = new java.lang.String[]{r4, r0, r3}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            java.lang.String[] r3 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.pointerTypes(r3)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r0.annotations(r2)
            com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer r9 = new com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer
            java.lang.String r0 = "AMSCore::IMetricsProvider"
            r9.<init>(r0)
            java.lang.String r0 = "Expected<std::shared_ptr<AMSCore::IMetricsProvider> >"
            java.lang.String[] r12 = new java.lang.String[]{r0}
            r13 = 208(0xd0, float:2.91E-43)
            r14 = 0
            java.lang.String r4 = "std::shared_ptr<AMSCore::IMetricsProvider>"
            java.lang.String r5 = "IMetricsProvider"
            java.lang.String r6 = "IMetricsProvider"
            java.lang.String r7 = "IMetricsProvider"
            r8 = 0
            r10 = 0
            r11 = 0
            r3 = r15
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            java.lang.String r15 = "AMSCore::IMetricsProvider::Event"
            java.lang.String r0 = "IMetricsProvider::Event"
            java.lang.String[] r15 = new java.lang.String[]{r15, r0}
            org.bytedeco.javacpp.tools.Info r15 = r3.Info(r15)
            java.lang.String r0 = "IMetricsProvider.Event"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r15 = r15.pointerTypes(r0)
            r15.virtualize()
            java.lang.String r15 = "AMSCore::IMetricsProvider::Event::lockSession"
            java.lang.String[] r15 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r15 = r3.Info(r15)
            r15.skip()
            java.lang.String r15 = "AMSCore::LoadURLMetricsEvent"
            java.lang.String[] r15 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r15 = r3.Info(r15)
            r15.purify()
            java.lang.String r15 = "std::unique_ptr<AMSCore::IMetricsProvider::Event>"
            java.lang.String[] r15 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r15 = r3.Info(r15)
            java.lang.String r0 = "@StdMove"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r15 = r15.annotations(r0)
            java.lang.String r0 = "EventUPtr"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r15.pointerTypes(r0)
            java.lang.String r15 = "const std::vector<std::unique_ptr<AMSCore::IMetricsProvider::Event> >"
            java.lang.String r0 = "std::vector<std::unique_ptr<AMSCore::IMetricsProvider::Event> >"
            java.lang.String[] r15 = new java.lang.String[]{r15, r0}
            org.bytedeco.javacpp.tools.Info r15 = r3.Info(r15)
            java.lang.String r0 = "public native void reserve(@Cast(\"size_t\") long i);\npublic native void emplace_back(@ByRef(true) EventUPtr event);"
            org.bytedeco.javacpp.tools.Info r15 = r15.javaText(r0)
            java.lang.String r0 = "MetricsVector"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r15 = r15.pointerTypes(r0)
            java.lang.String r0 = "@ByRef(true)"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r15 = r15.annotations(r0)
            r15.define()
            java.lang.String r15 = "std::optional<std::string>"
            java.lang.String[] r15 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r15 = r3.Info(r15)
            java.lang.String[] r0 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r15 = r15.pointerTypes(r0)
            java.lang.String r0 = "@OptionalStringAdapter"
            java.lang.String r1 = "@androidx.annotation.Nullable"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            r15.annotations(r0)
            java.lang.String r15 = "AMSCore::IDeviceInfo"
            java.lang.String[] r15 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r15 = r3.Info(r15)
            r15.skip()
            java.lang.String r15 = "AMSCore::FinanceMetricsEvent::extractMetricEvent"
            java.lang.String[] r15 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r15 = r3.Info(r15)
            r15.skip()
            java.lang.String r15 = "AMSCore::MetricsLogLevel"
            java.lang.String[] r15 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r15 = r3.Info(r15)
            org.bytedeco.javacpp.tools.Info r15 = r15.enumerate()
            java.lang.String r0 = "byte"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r15 = r15.pointerTypes(r0)
            java.lang.String r0 = "@Cast(\"AMSCore::MetricsLogLevel\")"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r15.annotations(r0)
            java.lang.String r15 = "AMSCore::MetricsLoggingEvent"
            java.lang.String[] r15 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r15 = r3.Info(r15)
            r15.purify()
            java.lang.String r15 = "std::pair<AMSCore::TimePoint, AMSCore::AnyMap>"
            java.lang.String[] r15 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r15 = r3.Info(r15)
            java.lang.String r0 = "TimePointAnyMapPair"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r15.pointerTypes(r0)
            java.lang.String r15 = "std::vector<std::pair<AMSCore::TimePoint, AMSCore::AnyMap> >"
            java.lang.String r0 = "const std::vector<std::pair<AMSCore::TimePoint, AMSCore::AnyMap> >"
            java.lang.String[] r15 = new java.lang.String[]{r15, r0}
            org.bytedeco.javacpp.tools.Info r15 = r3.Info(r15)
            java.lang.String r0 = "TimePointAnyMapPairVector"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r15.pointerTypes(r0)
            java.lang.String r15 = "AMSCore::MetricsLoggingEvent::withLogLevel"
            java.lang.String[] r15 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r15 = r3.Info(r15)
            java.lang.String r0 = "@ByRef public native MetricsLoggingEvent withLogLevel(@Cast(\"AMSCore::MetricsLogLevel\") byte logLevel);"
            r15.javaText(r0)
            java.lang.String r15 = "AMSCore::MetricsLoggingEvent::withBreadcrumbs"
            java.lang.String[] r15 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r15 = r3.Info(r15)
            java.lang.String r0 = "@ByRef public native MetricsLoggingEvent withBreadcrumbs(@ByVal TimePointAnyMapPairVector breadcrumbs);"
            r15.javaText(r0)
            return
    }

    public static final org.bytedeco.javacpp.tools.Info generateProvider(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r3, java.lang.String r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "provider"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AMSCore::Interface<"
            r0.<init>(r1)
            r1 = 62
            java.lang.String r0 = H.C1151a.f(r0, r4, r1)
            java.lang.String r2 = "AMSCore::Interface<AMSCore::"
            java.lang.String r2 = J3.J.c(r1, r2, r4)
            java.lang.String[] r0 = new java.lang.String[]{r0, r2}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String r2 = "Pointer"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r0.pointerTypes(r2)
            java.lang.String r0 = "AMSCore::ServiceProvider<"
            java.lang.String r0 = J3.J.c(r1, r0, r4)
            java.lang.String r2 = "AMSCore::ServiceProvider<AMSCore::"
            java.lang.String r2 = J3.J.c(r1, r2, r4)
            java.lang.String[] r0 = new java.lang.String[]{r0, r2}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String r2 = "ServiceProvider"
            java.lang.String r2 = r2.concat(r4)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r0 = r0.pointerTypes(r2)
            org.bytedeco.javacpp.tools.Info r0 = r0.skipDefaults()
            r0.purify()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "AMSCore::AsyncServiceProvider<"
            r0.<init>(r2)
            r0.append(r4)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "AMSCore::AsyncServiceProvider<AMSCore::"
            java.lang.String r1 = J3.J.c(r1, r2, r4)
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String r1 = "AsyncServiceProvider"
            java.lang.String r1 = r1.concat(r4)
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.pointerTypes(r1)
            org.bytedeco.javacpp.tools.Info r0 = r0.skipDefaults()
            r0.purify()
            java.lang.String r0 = "AMSCore::"
            java.lang.String r0 = r0.concat(r4)
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r3 = r3.Info(r0)
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r3 = r3.pointerTypes(r4)
            org.bytedeco.javacpp.tools.Info r3 = r3.skipDefaults()
            org.bytedeco.javacpp.tools.Info r3 = r3.purify()
            java.lang.String r4 = "purify(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            return r3
    }
}
