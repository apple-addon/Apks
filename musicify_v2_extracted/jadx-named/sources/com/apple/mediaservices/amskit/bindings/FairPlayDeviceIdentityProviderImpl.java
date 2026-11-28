package com.apple.mediaservices.amskit.bindings;

import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/FairPlay/FairPlayDeviceIdentityProvider.hpp"})
@Namespace("AMSCore")
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0000\b\u0011\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0083 J1\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0087 J1\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00102\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0097 ¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/FairPlayDeviceIdentityProviderImpl;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "sign", "Lcom/apple/mediaservices/amskit/bindings/DataBufferTask;", "data", "Lcom/apple/mediaservices/amskit/bindings/DataBuffer;", "bag", "Lcom/apple/mediaservices/amskit/bindings/IBag;", "bundleInfoWrapper", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "type", "", "Lcom/apple/mediaservices/amskit/bindings/DataBufferView;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"IFairPlayDeviceIdentityProvider"})
public class FairPlayDeviceIdentityProviderImpl extends Pointer {
    public FairPlayDeviceIdentityProviderImpl() {
        allocate();
    }

    @Name({"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aIFairPlayDeviceIdentityProvider>"})
    @SharedPtr
    private final native void allocate();

    @ByVal
    @StdMove("AMSCore::Task<AMSCore::DataBuffer>")
    @NoException(true)
    public final native DataBufferTask sign(@ByVal DataBuffer data, @Cast({"", "std::shared_ptr<AMSCore::IBag>"}) @SharedPtr("AMSCore::IBag") IBag bag, @Cast({"", "std::shared_ptr<const AMSCore::IBundleInfo>"}) @SharedPtr("const AMSCore::IBundleInfo") BundleInfoWrapper bundleInfoWrapper, @Cast({"AMSCore::IFairPlayDeviceIdentityProvider::FairPlayDeviceIdentityType", "AMSCore::IFairPlayDeviceIdentityProvider::FPDIType"}) byte type);

    @ByVal
    @NoException(true)
    @Virtual(true)
    @StdMove("AMSCore::Task<AMSCore::DataBuffer>")
    public native DataBufferTask sign(@ByVal DataBufferView data, @Cast({"", "std::shared_ptr<AMSCore::IBag>"}) @SharedPtr("AMSCore::IBag") IBag bag, @Cast({"", "std::shared_ptr<const AMSCore::IBundleInfo>"}) @SharedPtr("const AMSCore::IBundleInfo") BundleInfoWrapper bundleInfoWrapper, @Cast({"AMSCore::IFairPlayDeviceIdentityProvider::FairPlayDeviceIdentityType", "AMSCore::IFairPlayDeviceIdentityProvider::FPDIType"}) byte type);
}
