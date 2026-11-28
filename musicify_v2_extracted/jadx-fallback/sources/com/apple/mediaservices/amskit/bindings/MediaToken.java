package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class MediaToken extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public MediaToken(@org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r3, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3, r4)
            return
    }

    public MediaToken(@org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r3, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r4, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r5) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3, r4, r5)
            return
    }

    public MediaToken(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r3, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3, r4)
            return
    }

    public MediaToken(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r3, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r4, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r5) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r3, r4, r5)
            return
    }

    public MediaToken(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r3);

    private native void allocate(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r3, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r4);

    private native void allocate(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r3);

    private native void allocate(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r3, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r4);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.ExpectedMediaToken make(@org.bytedeco.javacpp.annotation.StdString java.lang.String r0);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.ExpectedMediaToken make(@org.bytedeco.javacpp.annotation.StdString java.lang.String r0, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.ExpectedMediaToken make(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r0);

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.ExpectedMediaToken make(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r0, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1);

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    @org.bytedeco.javacpp.annotation.Name({"operator =="})
    public native boolean equals(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.MediaToken r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl getAccountIdentity();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.Chrono.TimePoint getExpiryDate();

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.Chrono.TimePoint getIssueDate();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean hasExpired(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r1);

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean isExpiring(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.FloatSec r1, double r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r4);

    public native double lifetimeRemaining(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r1);

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer takeTokenString();

    @org.bytedeco.javacpp.annotation.StdString
    public native org.bytedeco.javacpp.BytePointer tokenString();
}
