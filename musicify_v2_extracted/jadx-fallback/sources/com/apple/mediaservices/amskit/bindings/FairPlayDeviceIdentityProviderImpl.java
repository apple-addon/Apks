package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/FairPlay/FairPlayDeviceIdentityProvider.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0000\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0083 J1\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0087 J1\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00102\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0097 ¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "sign", "Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;", "data", "Lcom/apple/mediaservices/amskit/bindings/DataBuffer;", "bag", "Lcom/apple/mediaservices/amskit/bindings/IBag;", "bundleInfoWrapper", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "type", "", "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"IFairPlayDeviceIdentityProvider"})
public class FairPlayDeviceIdentityProviderImpl extends org.bytedeco.javacpp.Pointer {
    public FairPlayDeviceIdentityProviderImpl() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aIFairPlayDeviceIdentityProvider>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    private final native void allocate();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<AMSCore::DataBuffer>")
    @org.bytedeco.javacpp.annotation.NoException(true)
    public final native com.apple.mediaservices.amskit.bindings.DataBufferTask sign(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DataBuffer r1, @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IBag>"}) @org.bytedeco.javacpp.annotation.SharedPtr("AMSCore::IBag") com.apple.mediaservices.amskit.bindings.IBag r2, @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<const AMSCore::IBundleInfo>"}) @org.bytedeco.javacpp.annotation.SharedPtr("const AMSCore::IBundleInfo") com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r3, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IFairPlayDeviceIdentityProvider::FairPlayDeviceIdentityType", "AMSCore::IFairPlayDeviceIdentityProvider::FPDIType"}) byte r4);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<AMSCore::DataBuffer>")
    public native com.apple.mediaservices.amskit.bindings.DataBufferTask sign(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DataBufferView r1, @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IBag>"}) @org.bytedeco.javacpp.annotation.SharedPtr("AMSCore::IBag") com.apple.mediaservices.amskit.bindings.IBag r2, @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<const AMSCore::IBundleInfo>"}) @org.bytedeco.javacpp.annotation.SharedPtr("const AMSCore::IBundleInfo") com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r3, @org.bytedeco.javacpp.annotation.Cast({"AMSCore::IFairPlayDeviceIdentityProvider::FairPlayDeviceIdentityType", "AMSCore::IFairPlayDeviceIdentityProvider::FPDIType"}) byte r4);
}
