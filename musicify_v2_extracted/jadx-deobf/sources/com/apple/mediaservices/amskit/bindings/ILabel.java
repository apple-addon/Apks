package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.StdString;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class ILabel extends IControl {
    static {
        Loader.load();
    }

    public ILabel(Pointer pointer) {
        super(pointer);
    }

    @Cast({"", "std::string"})
    @StdString
    @Virtual(true)
    public native String getText();

    @Cast({"AMSCore::TextAlignment"})
    @Virtual(true)
    public native int getTextAlignment();

    @Virtual(true)
    public native void setText(@Const @StdString String str);

    @Virtual(true)
    public native void setTextAlignment(@Cast({"AMSCore::TextAlignment"}) int i10);
}
