package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.datastorage.AMSAnyImpl;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Optional;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class BagService extends Pointer {
    public static final byte production = 0;
    public static final byte sandbox = 1;

    static {
        Loader.load();
    }

    public BagService(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByRef @Const Session session, @StdString String str, @StdString String str2, @ByVal @Cast({"AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper);

    private native void allocate(@ByRef @Const Session session, @StdString String str, @StdString String str2, @ByVal @Cast({"AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper, @ByVal AccountIdentityImpl accountIdentityImpl);

    private native void allocate(@ByRef @Const Session session, @StdString String str, @StdString String str2, @ByVal @Cast({"AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper, @ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor);

    private native void allocate(@ByRef @Const Session session, @StdString BytePointer bytePointer, @StdString BytePointer bytePointer2, @ByVal @Cast({"AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper);

    private native void allocate(@ByRef @Const Session session, @StdString BytePointer bytePointer, @StdString BytePointer bytePointer2, @ByVal @Cast({"AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper, @ByVal AccountIdentityImpl accountIdentityImpl);

    private native void allocate(@ByRef @Const Session session, @StdString BytePointer bytePointer, @StdString BytePointer bytePointer2, @ByVal @Cast({"AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper, @ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor);

    public static native void clearCache();

    @ByVal
    public static native ExpectedUnit clearPersistedBags(@ByRef @Const Session session);

    @StdString
    public static native BytePointer getURLHost(@Cast({"AMSCore::BagService::Environment"}) byte b10);

    @StdString
    public static native BytePointer getURLPath(@Cast({"AMSCore::BagService::Environment"}) byte b10);

    public static native void invalidateCachedSources(@StdString String str);

    public static native void invalidateCachedSources(@StdString BytePointer bytePointer);

    @Cast({"bool"})
    public native boolean getAddSchemeToURLsIfMissing();

    @Optional
    public native AMSAnyImpl getDefaultValue(@ByRef @Const @StdString String str);

    @ByVal
    public native Chrono.TimePoint.Optional getExpirationTimePoint();

    @ByVal
    public native BagServiceTask getFrozenBag();

    @Cast({"bool"})
    public native boolean getIsExpired();

    @Cast({"bool"})
    public native boolean getIsLoaded();

    @StdString
    public native BytePointer getProfile();

    @StdString
    public native BytePointer getProfileVersion();

    @ByVal
    public native IBagTask getSynchronousBag(@ByVal SynchronousBagPolicy synchronousBagPolicy);

    @ByVal
    public native BagValue getValue(@ByRef @Const @StdString String str);

    @ByVal
    @StdMove
    public native UnitGuaranteedTask invalidate();

    @ByVal
    @StdMove
    public native UnitGuaranteedTask invalidate(@StdString String str);

    @ByVal
    @StdMove
    public native UnitGuaranteedTask invalidate(@StdString BytePointer bytePointer);

    @ByVal
    public native BagUtils.ChangeObserverToken observeChanged(@ByVal BagUtils.ChangeObserver changeObserver);

    @ByVal
    public native BagUtils.ChangeObserverToken observeChanged(@ByVal BagUtils.StringSet stringSet, @ByVal BagUtils.ChangeObserver changeObserver);

    @ByVal
    public native BagUtils.InvalidatedObserverToken observeInvalidated(@ByVal BagUtils.InvalidatedObserver invalidatedObserver);

    public native void setAddSchemeToURLsIfMissing(@Cast({"bool"}) boolean z10);

    public native void setDefaultValue(@ByVal @StdString String str, @Optional AMSAnyImpl aMSAnyImpl);

    @ByVal
    @StdMove
    public native UnitTask sync();

    public BagService(@ByRef @Const Session session, @StdString BytePointer bytePointer, @StdString BytePointer bytePointer2, @ByVal @Cast({"AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper) {
        super((Pointer) null);
        allocate(session, bytePointer, bytePointer2, bundleInfoWrapper);
    }

    public BagService(@ByRef @Const Session session, @StdString String str, @StdString String str2, @ByVal @Cast({"AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper) {
        super((Pointer) null);
        allocate(session, str, str2, bundleInfoWrapper);
    }

    public BagService(@ByRef @Const Session session, @StdString BytePointer bytePointer, @StdString BytePointer bytePointer2, @ByVal @Cast({"AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper, @ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor) {
        super((Pointer) null);
        allocate(session, bytePointer, bytePointer2, bundleInfoWrapper, mediaAccountAdaptor);
    }

    public BagService(@ByRef @Const Session session, @StdString String str, @StdString String str2, @ByVal @Cast({"AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper, @ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor) {
        super((Pointer) null);
        allocate(session, str, str2, bundleInfoWrapper, mediaAccountAdaptor);
    }

    public BagService(@ByRef @Const Session session, @StdString BytePointer bytePointer, @StdString BytePointer bytePointer2, @ByVal @Cast({"AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper, @ByVal AccountIdentityImpl accountIdentityImpl) {
        super((Pointer) null);
        allocate(session, bytePointer, bytePointer2, bundleInfoWrapper, accountIdentityImpl);
    }

    public BagService(@ByRef @Const Session session, @StdString String str, @StdString String str2, @ByVal @Cast({"AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper, @ByVal AccountIdentityImpl accountIdentityImpl) {
        super((Pointer) null);
        allocate(session, str, str2, bundleInfoWrapper, accountIdentityImpl);
    }
}
