package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Namespace("AMSCore")
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class NavigationController extends ViewController {
    static {
        Loader.load();
    }

    public NavigationController(Pointer pointer) {
        super(pointer);
    }

    @Cast({"bool"})
    public native boolean empty();

    @Cast({"bool"})
    public native boolean getIsNavigationBarHidden();

    @ByRef
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::INavigationBar>"})
    @Const
    public native INavigationBar getNavigationBar();

    @Cast({"AMSCore::INavigationBar::Style"})
    public native byte getNavigationBarStyle();

    @SharedPtr
    public native ViewController getTopViewController();

    public native void getViewHierarchy(@ByRef @Cast({"std::ostream*"}) Pointer pointer, @Cast({"std::size_t"}) long j10);

    @Cast({"bool"})
    public native boolean hasAlertNavigationBarStyle();

    @ByVal
    @StdMove
    public native UnitGuaranteedTask popToViewControllerToIndexRelativeToDescendant(@Cast({"AMSCore::ViewIndex"}) long j10, @SharedPtr ViewController viewController, @Cast({"bool"}) boolean z10);

    @ByVal
    @StdMove
    public native UnitGuaranteedTask pushViewController(@SharedPtr ViewController viewController, @Cast({"bool"}) boolean z10);

    public native void setIsNavigationBarHidden(@Cast({"bool"}) boolean z10);

    public native void setIsNavigationBarHidden(@Cast({"bool"}) boolean z10, @Cast({"bool"}) boolean z11);

    public native void setNavigationBarStyle(@Cast({"AMSCore::INavigationBar::Style"}) byte b10);

    @Cast({"std::size_t"})
    public native long size();

    public native void updateNavigationBar();
}
