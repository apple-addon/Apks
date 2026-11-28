package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByPtr;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class IBag extends Pointer {
    static {
        Loader.load();
    }

    public IBag(Pointer pointer) {
        super(pointer);
    }

    @ByVal
    public native ExpectedBoolean getBoolValueForKey(@StdString String str);

    @ByVal
    public native ExpectedBoolean getBoolValueForKey(@StdString BytePointer bytePointer);

    @ByVal
    public native ExpectedDouble getDoubleValueForKey(@StdString String str);

    @ByVal
    public native ExpectedDouble getDoubleValueForKey(@StdString BytePointer bytePointer);

    @ByVal
    public native Chrono.TimePoint getExpirationTimePoint();

    @ByVal
    public native ExpectedLong getIntValueForKey(@StdString String str);

    @ByVal
    public native ExpectedLong getIntValueForKey(@StdString BytePointer bytePointer);

    @Cast({"bool"})
    public native boolean getIsExpired();

    @ByVal
    public native ExpectedAMSAnyMapImpl getMapValueForKey(@StdString String str);

    @ByVal
    public native ExpectedAMSAnyMapImpl getMapValueForKey(@StdString BytePointer bytePointer);

    @ByVal
    @OptionalStringAdapter
    public native String getOriginKey();

    @ByVal
    public native ExpectedString getStringValueForKey(@StdString String str);

    @ByVal
    public native ExpectedString getStringValueForKey(@StdString BytePointer bytePointer);

    @ByVal
    public native AMSURLTask getURLValueForKey(@ByVal Session session, @StdString String str, @ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor);

    @ByVal
    public native AMSURLTask getURLValueForKey(@ByVal Session session, @StdString BytePointer bytePointer, @ByVal @ByPtr @SharedPtr MediaAccountAdaptor mediaAccountAdaptor);

    @ByVal
    public native ExpectedAMSURL getURLValueForKey(@StdString String str);

    @ByVal
    public native ExpectedAMSURL getURLValueForKey(@StdString BytePointer bytePointer);

    @ByVal
    @Cast({"const AMSCore::AnyMap*"})
    @SharedPtr
    public native AMSAnyMapImpl.SPtr getUnderlyingMap();

    @ByVal
    public native ExpectedLong getUnsignedIntValueForKey(@StdString String str);

    @ByVal
    public native ExpectedLong getUnsignedIntValueForKey(@StdString BytePointer bytePointer);

    @ByVal
    public native ExpectedAMSAnyVectorImpl getVectorValueForKey(@StdString String str);

    @ByVal
    public native ExpectedAMSAnyVectorImpl getVectorValueForKey(@StdString BytePointer bytePointer);

    @ByVal
    @StdMove
    public native UnitGuaranteedTask invalidate(@StdString String str);

    @ByVal
    @StdMove
    public native UnitGuaranteedTask invalidate(@StdString BytePointer bytePointer);
}
