package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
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
public class IErrorView extends IView {
    static {
        Loader.load();
    }

    public IErrorView(Pointer pointer) {
        super(pointer);
    }

    @Cast({"", "std::string"})
    @StdString
    @Virtual(true)
    public native String getButtonTitle();

    @Cast({"", "std::string"})
    @StdString
    @Virtual(true)
    public native String getMessage();

    @Cast({"", "std::string"})
    @StdString
    @Virtual(true)
    public native String getTitle();

    @Virtual(true)
    public native void setButtonAction(@ByVal ViewAction viewAction);

    @Virtual(true)
    public native void setButtonTitle(@Const @StdString String str);

    @Virtual(true)
    public native void setMessage(@Const @StdString String str);

    @Virtual(true)
    public native void setTitle(@Const @StdString String str);
}
