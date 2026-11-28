package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Name({"AMSCore::Log::Logger"})
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class AMSCoreLogger extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public AMSCoreLogger(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.ByRef
    public static native com.apple.mediaservices.amskit.bindings.AMSCoreLogger get();

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::Log::Level"})
    @org.bytedeco.javacpp.annotation.NoException(true)
    public native byte getLoggingLevel();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean getShouldLog(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::Log::Level"}) byte r1);

    public native void setLoggingLevel(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::Log::Level"}) byte r1);

    public native void silence();
}
