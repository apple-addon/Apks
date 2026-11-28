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
public class ViewController extends IViewEvents {
    static {
        Loader.load();
    }

    public ViewController(Pointer pointer) {
        super(pointer);
    }

    public native void addChildViewController(@SharedPtr ViewController viewController);

    public native void didMoveToParentViewController(@SharedPtr ViewController viewController);

    @ByVal
    @StdMove
    public native UnitGuaranteedTask dismissViewController(@Cast({"bool"}) boolean z10);

    @ByVal
    @StdMove
    public native UnitGuaranteedTask dismissViewController(@Cast({"bool"}) boolean z10, @Cast({"bool"}) boolean z11);

    @ByVal
    @Cast({"", "std::shared_ptr<AMSCore::IViewColor>"})
    @SharedPtr
    public native IViewColor getBackgroundColor();

    @Cast({"bool"})
    public native boolean getIsMovingFromParentViewController();

    @Cast({"bool"})
    public native boolean getIsMovingToParentViewController();

    @Cast({"AMSCore::WebModalPresentationStyle"})
    public native byte getModalPresentationStyle();

    @Cast({"AMSCore::WebModalTransitionStyle"})
    public native byte getModalTransitionStyle();

    @SharedPtr
    public native NavigationItem getNavigationItem();

    @SharedPtr
    public native ViewController getNavigationItemViewController();

    @SharedPtr
    public native ViewController getParentViewController();

    @SharedPtr
    public native ViewController getPresentedViewController();

    @SharedPtr
    public native ViewController getRootViewController();

    @ByRef
    @Const
    public native IBarButtonItemVector getToolbarItems();

    @ByVal
    @Cast({"", "std::shared_ptr<AMSCore::IView>"})
    @SharedPtr
    public native IView getView();

    @ByRef
    @SharedPtr
    @Cast({"", "std::shared_ptr<AMSCore::IViewFactory>"})
    @Const
    public native IViewFactory getViewFactory();

    @Cast({"bool"})
    public native boolean hasDescendantViewController(@SharedPtr ViewController viewController);

    @ByVal
    @StdMove
    public native UnitGuaranteedTask presentViewController(@SharedPtr ViewController viewController, @Cast({"bool"}) boolean z10);

    @ByRef
    @Cast({"std::ostream*"})
    public native Pointer print(@ByRef @Cast({"std::ostream*"}) Pointer pointer);

    public native void removeFromParentViewController();

    public native void setBackgroundColor(@ByRef @SharedPtr @Cast({"", "std::shared_ptr<AMSCore::IViewColor>"}) @Const IViewColor iViewColor);

    public native void setChildViewController(@SharedPtr ViewController viewController);

    public native void setIsMovingFromParentViewController(@Cast({"bool"}) boolean z10);

    public native void setIsMovingToParentViewController(@Cast({"bool"}) boolean z10);

    public native void setModalPresentationStyle(@Cast({"AMSCore::WebModalPresentationStyle"}) byte b10);

    public native void setModalTransitionStyle(@Cast({"AMSCore::WebModalTransitionStyle"}) byte b10);

    public native void setToolbarHidden(@Cast({"bool"}) boolean z10, @Cast({"bool"}) boolean z11);

    public native void setToolbarItems(@ByVal IBarButtonItemVector iBarButtonItemVector);

    public native void setToolbarItems(@ByVal IBarButtonItemVector iBarButtonItemVector, @Cast({"bool"}) boolean z10);

    @ByVal
    @StdMove
    public native UnitGuaranteedTask setWindowSize(@ByVal ViewSize viewSize, @Cast({"bool"}) boolean z10);

    public native void unsetChildViewController(@SharedPtr ViewController viewController);

    @Override // com.apple.mediaservices.amskit.bindings.IViewEvents
    public native void viewDidAppear(@Cast({"bool"}) boolean z10);

    @Override // com.apple.mediaservices.amskit.bindings.IViewEvents
    public native void viewDidDisappear(@Cast({"bool"}) boolean z10);

    public native void viewDidLoad();

    @Override // com.apple.mediaservices.amskit.bindings.IViewEvents
    public native void viewSafeAreaInsetsDidChange();

    @Override // com.apple.mediaservices.amskit.bindings.IViewEvents
    public native void viewWillAppear(@Cast({"bool"}) boolean z10);

    @Override // com.apple.mediaservices.amskit.bindings.IViewEvents
    public native void viewWillDisappear(@Cast({"bool"}) boolean z10);

    public native void willMoveToParentViewController(@SharedPtr ViewController viewController);
}
