package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class BagService extends org.bytedeco.javacpp.Pointer {
    public static final byte production = 0;
    public static final byte sandbox = 1;

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public BagService(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, @org.bytedeco.javacpp.annotation.StdString java.lang.String r4, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r5) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3, r4, r5)
            return
    }

    public BagService(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, @org.bytedeco.javacpp.annotation.StdString java.lang.String r4, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r5, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r6) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3, r4, r5, r6)
            return
    }

    public BagService(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, @org.bytedeco.javacpp.annotation.StdString java.lang.String r4, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r5, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r6) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3, r4, r5, r6)
            return
    }

    public BagService(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r2, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r3, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r4, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r5) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3, r4, r5)
            return
    }

    public BagService(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r2, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r3, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r4, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r5, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r6) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3, r4, r5, r6)
            return
    }

    public BagService(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r2, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r3, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r4, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r5, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r6) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3, r4, r5, r6)
            return
    }

    public BagService(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r4);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r4, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r5);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r4, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r5);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r2, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r3, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r4);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r2, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r3, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r4, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r5);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r2, @org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r3, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r4, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r5);

    public static native void clearCache();

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.ExpectedUnit clearPersistedBags(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r0);

    @org.bytedeco.javacpp.annotation.StdString
    public static native org.bytedeco.javacpp.BytePointer getURLHost(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::BagService::Environment"}) byte r0);

    @org.bytedeco.javacpp.annotation.StdString
    public static native org.bytedeco.javacpp.BytePointer getURLPath(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::BagService::Environment"}) byte r0);

    public static native void invalidateCachedSources(@org.bytedeco.javacpp.annotation.StdString java.lang.String r0);

    public static native void invalidateCachedSources(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r0);

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean getAddSchemeToURLsIfMissing();

    @org.bytedeco.javacpp.annotation.Optional
    public native com.apple.mediaservices.amskit.datastorage.AMSAnyImpl getDefaultValue(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional getExpirationTimePoint();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.BagServiceTask getFrozenBag();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean getIsExpired();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean getIsLoaded();

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer getProfile();

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer getProfileVersion();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.IBagTask getSynchronousBag(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.SynchronousBagPolicy r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.BagValue getValue(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask invalidate();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask invalidate(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask invalidate(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.BagUtils.ChangeObserverToken observeChanged(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagUtils.ChangeObserver r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.BagUtils.ChangeObserverToken observeChanged(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagUtils.StringSet r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagUtils.ChangeObserver r2);

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.BagUtils.InvalidatedObserverToken observeInvalidated(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagUtils.InvalidatedObserver r1);

    public native void setAddSchemeToURLsIfMissing(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    public native void setDefaultValue(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.Optional com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r2);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask sync();
}
