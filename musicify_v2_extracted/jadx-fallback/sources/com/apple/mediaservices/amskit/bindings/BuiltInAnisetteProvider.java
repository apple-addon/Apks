package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class BuiltInAnisetteProvider extends com.apple.mediaservices.amskit.bindings.IAnisetteProvider {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public BuiltInAnisetteProvider(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.fairplay.NativeAnisetteProviderAdaptor r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3)
            return
    }

    public BuiltInAnisetteProvider(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"std::make_shared<AMSCore::BuiltInAnisetteProvider>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    private native void allocate(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.fairplay.NativeAnisetteProviderAdaptor r2);

    @Override // com.apple.mediaservices.amskit.bindings.IAnisetteProvider
    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask eraseProvisioning(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t"}) long r1);

    @Override // com.apple.mediaservices.amskit.bindings.IAnisetteProvider
    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask provision(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DataBuffer r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r3, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::INativeAnisetteProvider::AnisetteType"}) int r4, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IBag r5, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r6);

    @Override // com.apple.mediaservices.amskit.bindings.IAnisetteProvider
    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.OTPResponseTask request(@org.bytedeco.javacpp.annotation.Cast({"std::uint64_t"}) long r1);

    @Override // com.apple.mediaservices.amskit.bindings.IAnisetteProvider
    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask synchronize(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.DataBuffer r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r3, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::INativeAnisetteProvider::AnisetteType"}) int r4, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.ByPtr @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.IBag r5, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r6);
}
