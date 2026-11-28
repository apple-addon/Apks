package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::WebAppearance"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class WebAppearance extends Pointer {
    static {
        Loader.load();
    }

    public WebAppearance(Pointer pointer) {
        super(pointer);
    }

    private native void allocate(@ByVal @Cast({"", "std::shared_ptr<AMSCore::IViewColor>"}) @SharedPtr IViewColor iViewColor, @ByVal @Cast({"", "std::shared_ptr<AMSCore::IViewFactory>"}) @SharedPtr IViewFactory iViewFactory);

    private native void allocate(@ByVal @Cast({"", "std::shared_ptr<AMSCore::IViewColor>"}) @SharedPtr IViewColor iViewColor, @ByVal @Cast({"", "std::shared_ptr<AMSCore::IViewFactory>"}) @SharedPtr IViewFactory iViewFactory, @Cast({"bool"}) boolean z10);

    @ByVal
    public static native WebAppearance makeDefault(@ByVal @Cast({"", "std::shared_ptr<AMSCore::IViewFactory>"}) @SharedPtr IViewFactory iViewFactory);

    @ByVal
    public static native WebAppearance makeTableView(@ByVal @Cast({"", "std::shared_ptr<AMSCore::IViewFactory>"}) @SharedPtr IViewFactory iViewFactory);

    @ByRef
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::IViewColor>"})
    @Const
    public native IViewColor getBackgroundColor();

    @Cast({"bool"})
    public native boolean getClientHandlesDismissability();

    public native void setBackgroundColor(@ByVal @Cast({"", "std::shared_ptr<AMSCore::IViewColor>"}) @SharedPtr IViewColor iViewColor);

    public native void setClientHandlesDismissability(@Cast({"bool"}) boolean z10);

    public native void updateBackgroundColor(@ByVal StringView stringView);

    public WebAppearance(@ByVal @Cast({"", "std::shared_ptr<AMSCore::IViewColor>"}) @SharedPtr IViewColor iViewColor, @ByVal @Cast({"", "std::shared_ptr<AMSCore::IViewFactory>"}) @SharedPtr IViewFactory iViewFactory, @Cast({"bool"}) boolean z10) {
        super((Pointer) null);
        allocate(iViewColor, iViewFactory, z10);
    }

    public WebAppearance(@ByVal @Cast({"", "std::shared_ptr<AMSCore::IViewColor>"}) @SharedPtr IViewColor iViewColor, @ByVal @Cast({"", "std::shared_ptr<AMSCore::IViewFactory>"}) @SharedPtr IViewFactory iViewFactory) {
        super((Pointer) null);
        allocate(iViewColor, iViewFactory);
    }
}
