package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class IAnisetteProvider extends Pointer {
    static {
        Loader.load();
    }

    public IAnisetteProvider() {
        super((Pointer) null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    @ByVal
    @StdMove("AMSCore::Task<>")
    @Virtual(true)
    public native UnitTask eraseProvisioning(@Cast({"std::uint64_t"}) long j10);

    @ByVal
    @StdMove("AMSCore::Task<>")
    @Name({"eraseProvisioning"})
    public native UnitTask eraseProvisioningNormally(@Cast({"std::uint64_t"}) long j10);

    @ByVal
    @StdMove("AMSCore::Task<>")
    @Virtual(true)
    public native UnitTask provision(@ByVal Session session, @ByVal DataBuffer dataBuffer, @ByVal @SharedPtr("AMSCore::IMediaAccount") @Cast({"", "std::shared_ptr<AMSCore::IMediaAccount>"}) @ByPtr MediaAccountAdaptor mediaAccountAdaptor, @ByVal @Cast({"AMSCore::INativeAnisetteProvider::AnisetteType"}) int i10, @Cast({"", "std::shared_ptr<AMSCore::IBag>"}) @SharedPtr("AMSCore::IBag") IBag iBag, @ByVal @Cast({"", "std::shared_ptr<const AMSCore::IBundleInfo>"}) @SharedPtr("const AMSCore::IBundleInfo") BundleInfoWrapper bundleInfoWrapper);

    @ByVal
    @StdMove("AMSCore::Task<>")
    @Name({"provision"})
    public native UnitTask provisionNormally(@ByVal Session session, @ByVal DataBuffer dataBuffer, @ByVal @SharedPtr("AMSCore::IMediaAccount") @Cast({"", "std::shared_ptr<AMSCore::IMediaAccount>"}) @ByPtr MediaAccountAdaptor mediaAccountAdaptor, @ByVal @Cast({"AMSCore::INativeAnisetteProvider::AnisetteType"}) int i10, @Cast({"", "std::shared_ptr<AMSCore::IBag>"}) @SharedPtr("AMSCore::IBag") IBag iBag, @ByVal @Cast({"", "std::shared_ptr<const AMSCore::IBundleInfo>"}) @SharedPtr("const AMSCore::IBundleInfo") BundleInfoWrapper bundleInfoWrapper);

    @ByVal
    @StdMove("AMSCore::Task<AMSCore::INativeAnisetteProvider::OTPResponse>")
    @Virtual(true)
    public native OTPResponseTask request(@Cast({"std::uint64_t"}) long j10);

    @ByVal
    @StdMove("AMSCore::Task<AMSCore::INativeAnisetteProvider::OTPResponse>")
    @Name({"request"})
    public native OTPResponseTask requestNormally(@Cast({"std::uint64_t"}) long j10);

    @ByVal
    @StdMove("AMSCore::Task<>")
    @Virtual(true)
    public native UnitTask synchronize(@ByVal Session session, @ByVal DataBuffer dataBuffer, @ByVal AccountIdentityImpl accountIdentityImpl, @ByVal @Cast({"AMSCore::INativeAnisetteProvider::AnisetteType"}) int i10, @Cast({"", "std::shared_ptr<AMSCore::IBag>"}) @SharedPtr("AMSCore::IBag") IBag iBag, @ByVal @Cast({"", "std::shared_ptr<const AMSCore::IBundleInfo>"}) @SharedPtr("const AMSCore::IBundleInfo") BundleInfoWrapper bundleInfoWrapper);

    @ByVal
    @StdMove("AMSCore::Task<>")
    @Name({"synchronize"})
    public native UnitTask synchronizeNormally(@ByVal Session session, @ByVal DataBuffer dataBuffer, @ByVal AccountIdentityImpl accountIdentityImpl, @ByVal @Cast({"AMSCore::INativeAnisetteProvider::AnisetteType"}) int i10, @Cast({"", "std::shared_ptr<AMSCore::IBag>"}) @SharedPtr("AMSCore::IBag") IBag iBag, @ByVal @Cast({"", "std::shared_ptr<const AMSCore::IBundleInfo>"}) @SharedPtr("const AMSCore::IBundleInfo") BundleInfoWrapper bundleInfoWrapper);

    public IAnisetteProvider(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public IAnisetteProvider getPointer(long j10) {
        return (IAnisetteProvider) new IAnisetteProvider(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public IAnisetteProvider position(long j10) {
        return (IAnisetteProvider) super.position(j10);
    }

    public IAnisetteProvider(Pointer pointer) {
        super(pointer);
    }
}
