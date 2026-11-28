package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class MediaToken extends Pointer {
    static {
        Loader.load();
    }

    public MediaToken(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@StdString String str, @ByVal Chrono.TimePoint timePoint, @ByVal Chrono.TimePoint timePoint2);

    private native void allocate(@StdString String str, @ByVal Chrono.TimePoint timePoint, @ByVal Chrono.TimePoint timePoint2, @ByVal AccountIdentityImpl accountIdentityImpl);

    private native void allocate(@StdString BytePointer bytePointer, @ByVal Chrono.TimePoint timePoint, @ByVal Chrono.TimePoint timePoint2);

    private native void allocate(@StdString BytePointer bytePointer, @ByVal Chrono.TimePoint timePoint, @ByVal Chrono.TimePoint timePoint2, @ByVal AccountIdentityImpl accountIdentityImpl);

    @ByVal
    public static native ExpectedMediaToken make(@StdString String str);

    @ByVal
    public static native ExpectedMediaToken make(@StdString String str, @ByVal AccountIdentityImpl accountIdentityImpl);

    @ByVal
    public static native ExpectedMediaToken make(@StdString BytePointer bytePointer);

    @ByVal
    public static native ExpectedMediaToken make(@StdString BytePointer bytePointer, @ByVal AccountIdentityImpl accountIdentityImpl);

    @Cast({"bool"})
    @Name({"operator =="})
    public native boolean equals(@ByRef @Const MediaToken mediaToken);

    @ByRef
    @Const
    public native AccountIdentityImpl getAccountIdentity();

    @ByVal
    public native Chrono.TimePoint getExpiryDate();

    @ByVal
    public native Chrono.TimePoint getIssueDate();

    @Cast({"bool"})
    public native boolean hasExpired(@ByVal Chrono.TimePoint timePoint);

    @Cast({"bool"})
    public native boolean isExpiring(@ByVal Chrono.FloatSec floatSec, double d10, @ByVal Chrono.TimePoint timePoint);

    public native double lifetimeRemaining(@ByVal Chrono.TimePoint timePoint);

    @StdString
    public native BytePointer takeTokenString();

    @StdString
    public native BytePointer tokenString();

    public MediaToken(@StdString BytePointer bytePointer, @ByVal Chrono.TimePoint timePoint, @ByVal Chrono.TimePoint timePoint2, @ByVal AccountIdentityImpl accountIdentityImpl) {
        super((Pointer) null);
        allocate(bytePointer, timePoint, timePoint2, accountIdentityImpl);
    }

    public MediaToken(@StdString String str, @ByVal Chrono.TimePoint timePoint, @ByVal Chrono.TimePoint timePoint2, @ByVal AccountIdentityImpl accountIdentityImpl) {
        super((Pointer) null);
        allocate(str, timePoint, timePoint2, accountIdentityImpl);
    }

    public MediaToken(@StdString BytePointer bytePointer, @ByVal Chrono.TimePoint timePoint, @ByVal Chrono.TimePoint timePoint2) {
        super((Pointer) null);
        allocate(bytePointer, timePoint, timePoint2);
    }

    public MediaToken(@StdString String str, @ByVal Chrono.TimePoint timePoint, @ByVal Chrono.TimePoint timePoint2) {
        super((Pointer) null);
        allocate(str, timePoint, timePoint2);
    }
}
