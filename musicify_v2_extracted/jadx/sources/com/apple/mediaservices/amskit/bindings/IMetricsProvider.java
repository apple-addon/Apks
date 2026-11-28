package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Optional;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.StdString;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class IMetricsProvider extends AsyncServiceProviderIMetricsProvider {

    /* JADX INFO: compiled from: MusicApp */
    @NoOffset
    public static class Event extends Pointer {
        public static final byte clamp = 1;
        public static final byte dontClamp = 0;
        public static final byte epochMilliseconds = 0;
        public static final byte epochSeconds = 1;
        public static final byte iso8601String = 2;
        public static final byte rfc5322String = 3;
        public static final byte rfc7231String = 4;

        static {
            Loader.load();
        }

        public Event(Pointer pointer) {
            super(pointer);
        }

        @ByRef
        @MemberGetter
        @Const
        @StdString
        public static native String TypeAccount();

        @ByRef
        @MemberGetter
        @Const
        @StdString
        public static native String TypeAppInstall();

        @ByRef
        @MemberGetter
        @Const
        @StdString
        public static native String TypeClick();

        @ByRef
        @MemberGetter
        @Const
        @StdString
        public static native String TypeDialog();

        @ByRef
        @MemberGetter
        @Const
        @StdString
        public static native String TypeEnter();

        @ByRef
        @MemberGetter
        @Const
        @StdString
        public static native String TypeExit();

        @ByRef
        @MemberGetter
        @Const
        @StdString
        public static native String TypeImpressions();

        @ByRef
        @MemberGetter
        @Const
        @StdString
        public static native String TypeLoadURL();

        @ByRef
        @MemberGetter
        @Const
        @StdString
        public static native String TypeLog();

        @ByRef
        @MemberGetter
        @Const
        @StdString
        public static native String TypeMedia();

        @ByRef
        @MemberGetter
        @Const
        @StdString
        public static native String TypePage();

        @ByRef
        @MemberGetter
        @Const
        @StdString
        public static native String TypePurchase();

        @ByRef
        @MemberGetter
        @Const
        @StdString
        public static native String TypeSearch();

        private native void allocate(@ByRef @Const Session session, @StdString String str, @ByRef @Const BundleInfoWrapper bundleInfoWrapper);

        private native void allocate(@ByRef @Const Session session, @StdString BytePointer bytePointer, @ByRef @Const BundleInfoWrapper bundleInfoWrapper);

        @Virtual
        @Cast({"AMSCore::AnyMap*", "std::optional<AMSCore::AnyMap>"})
        @Const({false, false, true})
        @Optional
        public native AMSAnyMapImpl buildPropertiesOverride();

        @ByRef
        @Const
        public native AccountIdentityImpl getAccountIdentity();

        @StdString
        public native BytePointer getIdentifier();

        @Cast({"bool"})
        public native boolean getPreventSampling();

        @ByRef
        public native AMSAnyMapImpl getProperties();

        @Cast({"bool"})
        public native boolean getSkipTreatmentDecoration();

        @StdString
        public native BytePointer getTopic();

        @ByVal
        @OptionalRef
        public native BytePointer getType();

        @Cast({"bool"})
        public native boolean isAnonymous();

        @ByRef
        public native Event withAccountIdentity(@ByVal AccountIdentityImpl accountIdentityImpl);

        @ByRef
        public native Event withBaseVersion(@Cast({"AMSCore::IMetricsProvider::Event::Version"}) short s10);

        @ByRef
        public native Event withBundleIdentifier(@StdString String str);

        @ByRef
        public native Event withBundleIdentifier(@StdString BytePointer bytePointer);

        @ByRef
        public native Event withBundleInfo(@ByRef @Const BundleInfoWrapper bundleInfoWrapper);

        @ByRef
        public native Event withBundleVersion(@StdString String str);

        @ByRef
        public native Event withBundleVersion(@StdString BytePointer bytePointer);

        @ByRef
        public native Event withCanaryIdentifier(@ByVal @OptionalStringAdapter String str);

        @ByRef
        public native Event withClientBuildType(@ByVal @OptionalStringAdapter String str);

        @ByRef
        public native Event withClientIdentifier(@ByVal @OptionalStringAdapter String str);

        @ByRef
        public native Event withEngagementMetrics(@ByVal AMSAnyMapImpl aMSAnyMapImpl);

        @ByRef
        public native Event withHardwareBrand(@ByVal @OptionalStringAdapter String str);

        @ByRef
        public native Event withHardwareFamily(@ByVal @OptionalStringAdapter String str);

        @ByRef
        public native Event withHardwareModel(@ByVal @OptionalStringAdapter String str);

        @ByRef
        public native Event withIdentifier(@ByRef @Const UUID uuid);

        @ByRef
        public native Event withIdentifier(@StdString String str);

        @ByRef
        public native Event withIdentifier(@StdString BytePointer bytePointer);

        @ByRef
        public native Event withIsAnonymous(@Cast({"bool"}) boolean z10);

        @ByRef
        public native Event withOperatingSystemBuildNumber(@StdString String str);

        @ByRef
        public native Event withOperatingSystemBuildNumber(@StdString BytePointer bytePointer);

        @ByRef
        public native Event withOperatingSystemName(@StdString String str);

        @ByRef
        public native Event withOperatingSystemName(@StdString BytePointer bytePointer);

        @ByRef
        public native Event withPageDetails(@ByVal AMSAnyMapImpl aMSAnyMapImpl);

        @ByRef
        public native Event withPageIdentifier(@StdString String str);

        @ByRef
        public native Event withPageIdentifier(@StdString BytePointer bytePointer);

        @ByRef
        public native Event withPageType(@StdString String str);

        @ByRef
        public native Event withPageType(@StdString BytePointer bytePointer);

        @ByRef
        public native Event withPlatform(@ByVal @StdString String str);

        @ByRef
        public native Event withPlatformVersion(@ByVal @StdString String str);

        @ByRef
        public native Event withPreventSampling(@Cast({"bool"}) boolean z10);

        @ByRef
        public native Event withSkipTreatmentDecoration(@Cast({"bool"}) boolean z10);

        @ByRef
        public native Event withStorefrontHeader(@ByVal @OptionalStringAdapter String str);

        @ByRef
        public native Event withTimePoint(@ByVal Chrono.TimePoint timePoint);

        @ByRef
        public native Event withTimePoint(@StdString String str, @ByVal Chrono.TimePoint timePoint);

        @ByRef
        public native Event withTimePoint(@StdString String str, @ByVal Chrono.TimePoint timePoint, @Cast({"AMSCore::IMetricsProvider::Event::MetricsTimeFormat"}) byte b10, @Cast({"AMSCore::IMetricsProvider::Event::ClampOption"}) byte b11);

        @ByRef
        public native Event withTimePoint(@StdString BytePointer bytePointer, @ByVal Chrono.TimePoint timePoint);

        @ByRef
        public native Event withTimePoint(@StdString BytePointer bytePointer, @ByVal Chrono.TimePoint timePoint, @Cast({"AMSCore::IMetricsProvider::Event::MetricsTimeFormat"}) byte b10, @Cast({"AMSCore::IMetricsProvider::Event::ClampOption"}) byte b11);

        @ByRef
        public native Event withTimezoneOffset(@ByVal Chrono.Minutes minutes);

        @ByRef
        public native Event withTopic(@StdString String str);

        @ByRef
        public native Event withTopic(@StdString BytePointer bytePointer);

        @ByRef
        public native Event withType(@ByVal @OptionalStringAdapter String str);

        @ByRef
        public native Event withVersion(@Cast({"AMSCore::IMetricsProvider::Event::Version"}) short s10);

        @ByRef
        public native Event withoutValue(@StdString String str);

        @ByRef
        public native Event withoutValue(@StdString BytePointer bytePointer);

        public Event(@ByRef @Const Session session, @StdString BytePointer bytePointer, @ByRef @Const BundleInfoWrapper bundleInfoWrapper) {
            super((Pointer) null);
            allocate(session, bytePointer, bundleInfoWrapper);
        }

        public Event(@ByRef @Const Session session, @StdString String str, @ByRef @Const BundleInfoWrapper bundleInfoWrapper) {
            super((Pointer) null);
            allocate(session, str, bundleInfoWrapper);
        }
    }

    static {
        Loader.load();
    }

    @ByVal
    public static native ExpectedIMetricsProvider makeDefault(@ByRef @Const Session session);

    @ByVal
    public static native ExpectedIMetricsProvider makeDefault(@ByRef @Const Session session, @ByVal BagService bagService);

    public native void cancel();

    @ByVal
    @StdMove
    public native UnitTask dropQueuedEvents();

    @ByVal
    @StdMove
    public native UnitTask dropQueuedEvents(@ByVal(nullValue = "std::optional<std::string>{}") @OptionalStringAdapter String str);

    @ByVal
    @StdMove
    public native UnitTask enqueueEvent(@ByVal @StdMove EventUPtr eventUPtr);

    @ByVal
    @StdMove
    public native UnitTask enqueueEvents(@ByRef(true) @ByVal MetricsVector metricsVector);

    @ByVal
    @StdMove
    public native UnitTask flushQueuedEvents();

    @ByVal
    @StdMove
    public native UnitTask flushQueuedEvents(@ByVal(nullValue = "std::optional<std::string>{}") @OptionalStringAdapter String str);

    @ByVal
    @StdMove
    public native UnitTask postEvent(@ByVal @StdMove EventUPtr eventUPtr);

    @ByVal
    @StdMove
    public native UnitTask postEvents(@ByRef(true) @ByVal MetricsVector metricsVector);
}
