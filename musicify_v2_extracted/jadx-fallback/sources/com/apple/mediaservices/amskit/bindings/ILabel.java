package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class ILabel extends com.apple.mediaservices.amskit.bindings.IControl {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public ILabel(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    @org.bytedeco.javacpp.annotation.Cast({"", "std::string"})
    @org.bytedeco.javacpp.annotation.StdString
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native java.lang.String getText();

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::TextAlignment"})
    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native int getTextAlignment();

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void setText(@org.bytedeco.javacpp.annotation.Const @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.Virtual(true)
    public native void setTextAlignment(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::TextAlignment"}) int r1);
}
