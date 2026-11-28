package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IMetricsProvider extends com.apple.mediaservices.amskit.bindings.AsyncServiceProviderIMetricsProvider {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.NoOffset
    public static class Event extends org.bytedeco.javacpp.Pointer {
        public static final byte clamp = 1;
        public static final byte dontClamp = 0;
        public static final byte epochMilliseconds = 0;
        public static final byte epochSeconds = 1;
        public static final byte iso8601String = 2;
        public static final byte rfc5322String = 3;
        public static final byte rfc7231String = 4;

        static {
                com.apple.mediaservices.amskit.bindings.Loader.load()
                return
        }

        public Event(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r4) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocate(r2, r3, r4)
                return
        }

        public Event(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r2, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r3, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r4) {
                r1 = this;
                r0 = 0
                r1.<init>(r0)
                r1.allocate(r2, r3, r4)
                return
        }

        public Event(org.bytedeco.javacpp.Pointer r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.StdString
        public static native java.lang.String TypeAccount();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.StdString
        public static native java.lang.String TypeAppInstall();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.StdString
        public static native java.lang.String TypeClick();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.StdString
        public static native java.lang.String TypeDialog();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.StdString
        public static native java.lang.String TypeEnter();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.StdString
        public static native java.lang.String TypeExit();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.StdString
        public static native java.lang.String TypeImpressions();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.StdString
        public static native java.lang.String TypeLoadURL();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.StdString
        public static native java.lang.String TypeLog();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.StdString
        public static native java.lang.String TypeMedia();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.StdString
        public static native java.lang.String TypePage();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.StdString
        public static native java.lang.String TypePurchase();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.MemberGetter
        @org.bytedeco.javacpp.annotation.Const
        @org.bytedeco.javacpp.annotation.StdString
        public static native java.lang.String TypeSearch();

        private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r3);

        private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r2, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r3);

        @org.bytedeco.javacpp.annotation.Virtual
        @org.bytedeco.javacpp.annotation.Cast({"AMSCore::AnyMap*", "std::optional<AMSCore::AnyMap>"})
        @org.bytedeco.javacpp.annotation.Const({false, false, true})
        @org.bytedeco.javacpp.annotation.Optional
        public native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl buildPropertiesOverride();

        @org.bytedeco.javacpp.annotation.ByRef
        @org.bytedeco.javacpp.annotation.Const
        public native com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl getAccountIdentity();

        @org.bytedeco.javacpp.annotation.StdString
        public native org.bytedeco.javacpp.BytePointer getIdentifier();

        @org.bytedeco.javacpp.annotation.Cast({"bool"})
        public native boolean getPreventSampling();

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl getProperties();

        @org.bytedeco.javacpp.annotation.Cast({"bool"})
        public native boolean getSkipTreatmentDecoration();

        @org.bytedeco.javacpp.annotation.StdString
        public native org.bytedeco.javacpp.BytePointer getTopic();

        @org.bytedeco.javacpp.annotation.ByVal
        @com.apple.mediaservices.amskit.bindings.OptionalRef
        public native org.bytedeco.javacpp.BytePointer getType();

        @org.bytedeco.javacpp.annotation.Cast({"bool"})
        public native boolean isAnonymous();

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withAccountIdentity(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withBaseVersion(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::IMetricsProvider::Event::Version"}) short r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withBundleIdentifier(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withBundleIdentifier(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withBundleInfo(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withBundleVersion(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withBundleVersion(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withCanaryIdentifier(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withClientBuildType(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withClientIdentifier(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withEngagementMetrics(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withHardwareBrand(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withHardwareFamily(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withHardwareModel(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withIdentifier(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.UUID r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withIdentifier(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withIdentifier(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withIsAnonymous(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withOperatingSystemBuildNumber(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withOperatingSystemBuildNumber(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withOperatingSystemName(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withOperatingSystemName(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withPageDetails(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withPageIdentifier(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withPageIdentifier(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withPageType(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withPageType(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withPlatform(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withPlatformVersion(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withPreventSampling(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withSkipTreatmentDecoration(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withStorefrontHeader(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withTimePoint(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withTimePoint(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withTimePoint(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IMetricsProvider::Event::MetricsTimeFormat"}) byte r3, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IMetricsProvider::Event::ClampOption"}) byte r4);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withTimePoint(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withTimePoint(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IMetricsProvider::Event::MetricsTimeFormat"}) byte r3, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IMetricsProvider::Event::ClampOption"}) byte r4);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withTimezoneOffset(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.Minutes r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withTopic(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withTopic(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withType(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withVersion(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::IMetricsProvider::Event::Version"}) short r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withoutValue(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

        @org.bytedeco.javacpp.annotation.ByRef
        public native com.apple.mediaservices.amskit.bindings.IMetricsProvider.Event withoutValue(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);
    }

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public IMetricsProvider() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.ExpectedIMetricsProvider makeDefault(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r0);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.ExpectedIMetricsProvider makeDefault(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r1);

    public native void cancel();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask dropQueuedEvents();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask dropQueuedEvents(@org.bytedeco.javacpp.annotation.ByVal(nullValue = "std::optional<std::string>{}") @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask enqueueEvent(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdMove com.apple.mediaservices.amskit.bindings.EventUPtr r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask enqueueEvents(@org.bytedeco.javacpp.annotation.ByRef(true) @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.MetricsVector r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask flushQueuedEvents();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask flushQueuedEvents(@org.bytedeco.javacpp.annotation.ByVal(nullValue = "std::optional<std::string>{}") @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask postEvent(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdMove com.apple.mediaservices.amskit.bindings.EventUPtr r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask postEvents(@org.bytedeco.javacpp.annotation.ByRef(true) @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.MetricsVector r1);
}
