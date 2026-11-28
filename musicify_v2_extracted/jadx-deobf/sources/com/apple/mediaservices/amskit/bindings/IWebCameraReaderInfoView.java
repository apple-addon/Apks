package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@Properties(inherit = {NativeLibraryConfig.class})
public class IWebCameraReaderInfoView extends IView {
    static {
        Loader.load();
    }

    public IWebCameraReaderInfoView(Pointer pointer) {
        super(pointer);
    }

    @ByVal
    @Virtual(true)
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::IButton>"})
    public native IButton getBottomLink();

    @ByVal
    @Virtual(true)
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::IWebAction>"})
    public native IWebAction getBottomLinkAction();

    @ByVal
    @Virtual(true)
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::ILabel>"})
    public native ILabel getPrimaryLabel();

    @ByVal
    @Virtual(true)
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::ILabel>"})
    public native ILabel getSecondaryLabel();

    @Virtual(true)
    public native void setBottomLink(@ByVal @Cast({"", "std::shared_ptr<AMSCore::IButton>"}) @SharedPtr IButton iButton);

    @Virtual(true)
    public native void setBottomLinkAction(@ByVal @Cast({"", "std::shared_ptr<AMSCore::IWebAction>"}) @SharedPtr IWebAction iWebAction);

    @Virtual(true)
    public native void setPrimaryLabel(@ByVal @Cast({"", "std::shared_ptr<AMSCore::ILabel>"}) @SharedPtr ILabel iLabel);

    @Virtual(true)
    public native void setSecondaryLabel(@ByVal @Cast({"", "std::shared_ptr<AMSCore::ILabel>"}) @SharedPtr ILabel iLabel);
}
