package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class WebActionRegistry extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public WebActionRegistry() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public native com.apple.mediaservices.amskit.bindings.ExpectedIWebAction makeAction(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);

    public native void registerActionClass(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.webcontainers.WebActionFactory r2);

    public native void registerActionClass(@org.bytedeco.javacpp.annotation.StdString org.bytedeco.javacpp.BytePointer r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.webcontainers.WebActionFactory r2);

    public native void unregisterActionClass(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.StringView r1);
}
