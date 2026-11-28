package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.NoOffset
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class ViewController extends com.apple.mediaservices.amskit.bindings.IViewEvents {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public ViewController(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public native void addChildViewController(@org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.ViewController r1);

    public native void didMoveToParentViewController(@org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.ViewController r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask dismissViewController(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask dismissViewController(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r2);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IViewColor>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.IViewColor getBackgroundColor();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean getIsMovingFromParentViewController();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean getIsMovingToParentViewController();

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::WebModalPresentationStyle"})
    public native byte getModalPresentationStyle();

    @org.bytedeco.javacpp.annotation.Cast({"AMSCore::WebModalTransitionStyle"})
    public native byte getModalTransitionStyle();

    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.NavigationItem getNavigationItem();

    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.ViewController getNavigationItemViewController();

    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.ViewController getParentViewController();

    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.ViewController getPresentedViewController();

    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.ViewController getRootViewController();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.IBarButtonItemVector getToolbarItems();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IView>"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    public native com.apple.mediaservices.amskit.bindings.IView getView();

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.SharedPtr
    @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IViewFactory>"})
    @org.bytedeco.javacpp.annotation.Const
    public native com.apple.mediaservices.amskit.bindings.IViewFactory getViewFactory();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    public native boolean hasDescendantViewController(@org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.ViewController r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask presentViewController(@org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.ViewController r1, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r2);

    @org.bytedeco.javacpp.annotation.ByRef
    @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"})
    public native org.bytedeco.javacpp.Pointer print(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Cast({"std::ostream*"}) org.bytedeco.javacpp.Pointer r1);

    public native void removeFromParentViewController();

    public native void setBackgroundColor(@org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.SharedPtr @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IViewColor>"}) @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.IViewColor r1);

    public native void setChildViewController(@org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.ViewController r1);

    public native void setIsMovingFromParentViewController(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    public native void setIsMovingToParentViewController(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    public native void setModalPresentationStyle(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::WebModalPresentationStyle"}) byte r1);

    public native void setModalTransitionStyle(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::WebModalTransitionStyle"}) byte r1);

    public native void setToolbarHidden(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r2);

    public native void setToolbarItems(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.IBarButtonItemVector r1);

    public native void setToolbarItems(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.IBarButtonItemVector r1, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r2);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitGuaranteedTask setWindowSize(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.ViewSize r1, @org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r2);

    public native void unsetChildViewController(@org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.ViewController r1);

    @Override // com.apple.mediaservices.amskit.bindings.IViewEvents
    public native void viewDidAppear(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    @Override // com.apple.mediaservices.amskit.bindings.IViewEvents
    public native void viewDidDisappear(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    public native void viewDidLoad();

    @Override // com.apple.mediaservices.amskit.bindings.IViewEvents
    public native void viewSafeAreaInsetsDidChange();

    @Override // com.apple.mediaservices.amskit.bindings.IViewEvents
    public native void viewWillAppear(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    @Override // com.apple.mediaservices.amskit.bindings.IViewEvents
    public native void viewWillDisappear(@org.bytedeco.javacpp.annotation.Cast({"bool"}) boolean r1);

    public native void willMoveToParentViewController(@org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.ViewController r1);
}
