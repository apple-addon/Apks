package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"AMSCore::EncodeHTTPRequestTask::OptionsBuilder"})
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class EncodeHTTPRequestTaskOptionsBuilder extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public EncodeHTTPRequestTaskOptionsBuilder(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IBag r3, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3, r4)
            return
    }

    public EncodeHTTPRequestTaskOptionsBuilder(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2)
            return
    }

    public EncodeHTTPRequestTaskOptionsBuilder(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings.Options r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2)
            return
    }

    public EncodeHTTPRequestTaskOptionsBuilder(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IBag r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r3);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r1);

    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings.Options r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilderTask make(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r0, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r1);

    @org.bytedeco.javacpp.annotation.ByRef(true)
    public native com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings.Options build();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Name({"operator ="})
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder put(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withAccount(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withAlwaysAddCacheBuster(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withAlwaysSendDeviceGUID(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withAnisetteType(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::INativeAnisetteProvider::AnisetteType"}) int r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withAuthorizationBearer(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withAuthorizationBearer(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withBag(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IBag r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withBody(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IData::Encoding"}) byte r2);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withCachePolicyHeader(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withCompression(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withFairPlayProviderIdentity(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl.Optional r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withFairPlayProviderIdentity(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withHeader(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r2);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withHeader(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1, @org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r2);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withHeaders(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withIgnoreFairPlay(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withMescalType(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IMescalProvider::MescalType"}) int r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withMethod(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::IHTTPMethod"}) int r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withSkipTreatmentDecoration(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withURL(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.AMSURL r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withURLAdditionalEncodedCharacters(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.CharSet r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withUseOnlyCacheData(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder withUserAgentSuffix(@org.bytedeco.javacpp.annotation.ByVal @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1);
}
