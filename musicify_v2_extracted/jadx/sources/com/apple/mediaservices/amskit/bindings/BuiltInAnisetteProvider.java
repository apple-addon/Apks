package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.fairplay.NativeAnisetteProviderAdaptor;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class BuiltInAnisetteProvider extends IAnisetteProvider {
    static {
        Loader.load();
    }

    public BuiltInAnisetteProvider(Pointer pointer) {
        super(pointer);
    }

    @Name({"std::make_shared<AMSCore::BuiltInAnisetteProvider>"})
    @SharedPtr
    private native void allocate(@ByRef @Const Session session, @ByVal @SharedPtr NativeAnisetteProviderAdaptor nativeAnisetteProviderAdaptor);

    @Override // com.apple.mediaservices.amskit.bindings.IAnisetteProvider
    @ByVal
    @StdMove
    public native UnitTask eraseProvisioning(@Cast({"std::uint64_t"}) long j10);

    @Override // com.apple.mediaservices.amskit.bindings.IAnisetteProvider
    @ByVal
    @StdMove
    public native UnitTask provision(@ByVal Session session, @ByVal DataBuffer dataBuffer, @ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor, @ByVal @Cast({"AMSCore::INativeAnisetteProvider::AnisetteType"}) int i10, @ByVal @ByPtr @SharedPtr IBag iBag, @ByVal @Cast({"const AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper);

    @Override // com.apple.mediaservices.amskit.bindings.IAnisetteProvider
    @ByVal
    public native OTPResponseTask request(@Cast({"std::uint64_t"}) long j10);

    @Override // com.apple.mediaservices.amskit.bindings.IAnisetteProvider
    @ByVal
    @StdMove
    public native UnitTask synchronize(@ByVal Session session, @ByVal DataBuffer dataBuffer, @ByVal AccountIdentityImpl accountIdentityImpl, @ByVal @Cast({"AMSCore::INativeAnisetteProvider::AnisetteType"}) int i10, @ByVal @ByPtr @SharedPtr IBag iBag, @ByVal @Cast({"const AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper);

    public BuiltInAnisetteProvider(@ByRef @Const Session session, @ByVal @SharedPtr NativeAnisetteProviderAdaptor nativeAnisetteProviderAdaptor) {
        super((Pointer) null);
        allocate(session, nativeAnisetteProviderAdaptor);
    }
}
