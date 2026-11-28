package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IAnisetteProvider extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public IAnisetteProvider() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate()
            return
    }

    public IAnisetteProvider(long r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocateArray(r2)
            return
    }

    public IAnisetteProvider(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate();

    private native void allocateArray(long r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<>")
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.UnitTask eraseProvisioning(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t"}) long r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<>")
    @org.bytedeco.javacpp.annotation.Name({"eraseProvisioning"})
    public native com.apple.mediaservices.amskit.bindings.UnitTask eraseProvisioningNormally(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t"}) long r1);

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.IAnisetteProvider getPointer(long r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.IAnisetteProvider r0 = new com.apple.mediaservices.amskit.bindings.IAnisetteProvider
            r0.<init>(r1)
            org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
            com.apple.mediaservices.amskit.bindings.IAnisetteProvider r1 = (com.apple.mediaservices.amskit.bindings.IAnisetteProvider) r1
            return r1
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IAnisetteProvider r0 = r0.getPointer(r1)
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.IAnisetteProvider position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.position(r1)
            com.apple.mediaservices.amskit.bindings.IAnisetteProvider r0 = (com.apple.mediaservices.amskit.bindings.IAnisetteProvider) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IAnisetteProvider r0 = r0.position(r1)
            return r0
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<>")
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.UnitTask provision(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DataBuffer r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr("AMSCore::IMediaAccount") @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IMediaAccount>"}) @org.bytedeco.javacpp.annotation.ByPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r3, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::INativeAnisetteProvider::AnisetteType"}) int r4, @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IBag>"}) @org.bytedeco.javacpp.annotation.SharedPtr("AMSCore::IBag") com.apple.mediaservices.amskit.bindings.IBag r5, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<const AMSCore::IBundleInfo>"}) @org.bytedeco.javacpp.annotation.SharedPtr("const AMSCore::IBundleInfo") com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r6);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<>")
    @org.bytedeco.javacpp.annotation.Name({"provision"})
    public native com.apple.mediaservices.amskit.bindings.UnitTask provisionNormally(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DataBuffer r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr("AMSCore::IMediaAccount") @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IMediaAccount>"}) @org.bytedeco.javacpp.annotation.ByPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r3, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::INativeAnisetteProvider::AnisetteType"}) int r4, @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IBag>"}) @org.bytedeco.javacpp.annotation.SharedPtr("AMSCore::IBag") com.apple.mediaservices.amskit.bindings.IBag r5, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<const AMSCore::IBundleInfo>"}) @org.bytedeco.javacpp.annotation.SharedPtr("const AMSCore::IBundleInfo") com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r6);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<AMSCore::INativeAnisetteProvider::OTPResponse>")
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.OTPResponseTask request(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t"}) long r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<AMSCore::INativeAnisetteProvider::OTPResponse>")
    @org.bytedeco.javacpp.annotation.Name({"request"})
    public native com.apple.mediaservices.amskit.bindings.OTPResponseTask requestNormally(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t"}) long r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<>")
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native com.apple.mediaservices.amskit.bindings.UnitTask synchronize(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DataBuffer r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r3, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::INativeAnisetteProvider::AnisetteType"}) int r4, @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IBag>"}) @org.bytedeco.javacpp.annotation.SharedPtr("AMSCore::IBag") com.apple.mediaservices.amskit.bindings.IBag r5, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<const AMSCore::IBundleInfo>"}) @org.bytedeco.javacpp.annotation.SharedPtr("const AMSCore::IBundleInfo") com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r6);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove("AMSCore::Task<>")
    @org.bytedeco.javacpp.annotation.Name({"synchronize"})
    public native com.apple.mediaservices.amskit.bindings.UnitTask synchronizeNormally(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DataBuffer r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r3, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::INativeAnisetteProvider::AnisetteType"}) int r4, @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IBag>"}) @org.bytedeco.javacpp.annotation.SharedPtr("AMSCore::IBag") com.apple.mediaservices.amskit.bindings.IBag r5, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<const AMSCore::IBundleInfo>"}) @org.bytedeco.javacpp.annotation.SharedPtr("const AMSCore::IBundleInfo") com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r6);
}
