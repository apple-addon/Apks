package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class AndroidAuthContext extends Pointer {
    public static final byte cip = 0;
    public static final byte organic = 2;
    public static final byte purchaseOrFreeTrial = 1;

    static {
        Loader.load();
    }

    public AndroidAuthContext() {
        super((Pointer) null);
        allocate();
    }

    private native void allocate();

    private native void allocateArray(long j10);

    @StdString
    public static native BytePointer getAuthContextId(@ByRef @Const AuthContext authContext);

    @ByVal
    public static native ExpectedAuthContextCIP getOriginCIP(@ByRef @Const AuthContext authContext);

    @ByVal
    public static native ExpectedAuthContextOrganic getOriginOrganic(@ByRef @Const AuthContext authContext);

    @ByVal
    public static native ExpectedAuthContextPurchaseOrFreeTrial getOriginPurchaseOrFreeTrial(@ByRef @Const AuthContext authContext);

    @Cast({"AMSCore::AndroidAuthContext::OriginType"})
    public static native byte getOriginType(@ByRef @Const AuthContext authContext);

    @ByVal
    public static native AuthContext makeCIP(@ByVal @OptionalStringAdapter String str);

    @ByVal
    public static native AuthContext makeOrganic();

    @ByVal
    public static native AuthContext makePurchaseOrFreeTrial(@ByVal @OptionalStringAdapter String str);

    public AndroidAuthContext(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AndroidAuthContext getPointer(long j10) {
        return (AndroidAuthContext) new AndroidAuthContext(this).offsetAddress(j10);
    }

    @Override // org.bytedeco.javacpp.Pointer
    public AndroidAuthContext position(long j10) {
        return (AndroidAuthContext) super.position(j10);
    }

    public AndroidAuthContext(Pointer pointer) {
        super(pointer);
    }
}
