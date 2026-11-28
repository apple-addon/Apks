package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.AccountProviderImpl;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSKit")
@Properties(inherit = {NativeLibraryConfig.class})
public class SessionBuilder extends Pointer {
    static {
        Loader.load();
    }

    public SessionBuilder() {
        super((Pointer) null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    @ByVal
    public native ExpectedSession make(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, @ByVal @Cast({"AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper, String str11, String str12, @Cast({"bool"}) boolean z10, @Cast({"uint8_t"}) byte b10, @Cast({"bool"}) boolean z11);

    @ByVal
    public native ExpectedSession make(@Cast({"const char*"}) BytePointer bytePointer, @Cast({"const char*"}) BytePointer bytePointer2, @Cast({"const char*"}) BytePointer bytePointer3, @Cast({"const char*"}) BytePointer bytePointer4, @Cast({"const char*"}) BytePointer bytePointer5, @Cast({"const char*"}) BytePointer bytePointer6, @Cast({"const char*"}) BytePointer bytePointer7, @Cast({"const char*"}) BytePointer bytePointer8, @Cast({"const char*"}) BytePointer bytePointer9, @Cast({"const char*"}) BytePointer bytePointer10, @ByVal @Cast({"AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper, @Cast({"const char*"}) BytePointer bytePointer11, @Cast({"const char*"}) BytePointer bytePointer12, @Cast({"bool"}) boolean z10, @Cast({"uint8_t"}) byte b10, @Cast({"bool"}) boolean z11);

    public native void setAccountProvider(@SharedPtr AccountProviderImpl accountProviderImpl);

    public native void setExternalAppIntegrityProvider(@ByVal @SharedPtr IExternalAppIntegrityProvider iExternalAppIntegrityProvider);

    public native void setFairPlayCoreProvider(@ByVal @SharedPtr FairPlayCoreProviderImpl fairPlayCoreProviderImpl);

    public native void setFairPlayDeviceIdentityProvider(@ByVal @Cast({"", "std::shared_ptr<AMSCore::IFairPlayDeviceIdentityProvider>"}) @SharedPtr FairPlayDeviceIdentityProviderImpl fairPlayDeviceIdentityProviderImpl);

    public native void setHTTPProvider(@SharedPtr IAndroidHTTPProvider iAndroidHTTPProvider);

    public native void setMescalProvider(@ByVal @SharedPtr MescalProviderImpl mescalProviderImpl);

    public SessionBuilder(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public SessionBuilder getPointer(long j10) {
        return (SessionBuilder) new SessionBuilder(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public SessionBuilder position(long j10) {
        return (SessionBuilder) super.position(j10);
    }

    public SessionBuilder(Pointer pointer) {
        super(pointer);
    }
}
