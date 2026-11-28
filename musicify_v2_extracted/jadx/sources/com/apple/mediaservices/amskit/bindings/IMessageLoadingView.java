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
public class IMessageLoadingView extends IView {
    static {
        Loader.load();
    }

    public IMessageLoadingView(Pointer pointer) {
        super(pointer);
    }

    @Cast({"", "std::string"})
    @StdString
    @Virtual(true)
    public native String getMessage();

    @Virtual(true)
    public native void setMessage(@Const @StdString String str);

    @Virtual(true)
    public native void startAnimating();

    @Virtual(true)
    public native void stopAnimating();
}
