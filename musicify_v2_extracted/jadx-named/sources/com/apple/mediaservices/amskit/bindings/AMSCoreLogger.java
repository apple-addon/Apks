package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::Log::Logger"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class AMSCoreLogger extends Pointer {
    static {
        Loader.load();
    }

    public AMSCoreLogger(Pointer pointer) {
        super(pointer);
    }

    @ByRef
    public static native AMSCoreLogger get();

    @Cast({"AMSCore::Log::Level"})
    @NoException(true)
    public native byte getLoggingLevel();

    @Cast({"bool"})
    public native boolean getShouldLog(@Cast({"AMSCore::Log::Level"}) byte b10);

    public native void setLoggingLevel(@Cast({"AMSCore::Log::Level"}) byte b10);

    public native void silence();
}
