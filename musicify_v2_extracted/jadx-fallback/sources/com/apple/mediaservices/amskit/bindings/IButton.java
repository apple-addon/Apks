package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IButton extends com.apple.mediaservices.amskit.bindings.IControl {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public IButton(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.Cast({"", "std::string"})
    @org.bytedeco.javacpp.annotation.StdString
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native java.lang.String getTitle();

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void setTitle(@org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);
}
