package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class MediaTokenRefreshProperties extends org.bytedeco.javacpp.Pointer {
    public static final double defaultRefreshPercentage = 0.0d;

    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            double r0 = defaultRefreshPercentage()
            com.apple.mediaservices.amskit.bindings.MediaTokenRefreshProperties.defaultRefreshPercentage = r0
            return
    }

    public MediaTokenRefreshProperties() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate()
            return
    }

    public MediaTokenRefreshProperties(double r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.FloatSec r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate(r2, r4)
            return
    }

    private native void allocate();

    private native void allocate(double r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.FloatSec r3);

    @org.bytedeco.javacpp.annotation.MemberGetter
    public static native double defaultRefreshPercentage();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    @org.bytedeco.javacpp.annotation.MemberGetter
    public static native com.apple.mediaservices.amskit.bindings.Chrono.FloatSec defaultRefreshTime();

    @org.bytedeco.javacpp.annotation.ByVal
    public static native com.apple.mediaservices.amskit.bindings.MediaTokenRefreshPropertiesGuaranteedTask make(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r0);

    public native double refreshPercentage();

    public native com.apple.mediaservices.amskit.bindings.MediaTokenRefreshProperties refreshPercentage(double r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.Chrono.FloatSec refreshTime();

    public native com.apple.mediaservices.amskit.bindings.MediaTokenRefreshProperties refreshTime(com.apple.mediaservices.amskit.bindings.Chrono.FloatSec r1);
}
