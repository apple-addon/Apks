package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0004\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0005\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0006\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0007\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\b\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\t\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\n\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u000b\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\f\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\r\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u000e"}, d2 = {"generateWebContainers", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "generateJSAccountOption", "generateWebAppearance", "generateWebJSDataProvider", "generateWebClientContext", "generateViewFactory", "generateWebActionRegistry", "generateView", "generateWebView", "generateWebHandler", "generateIWindow", "generateNavigationController", "AMSKit_fullRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class GenerateWebContainersKt {
    private static final void generateIWindow(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r3) {
            java.lang.String r0 = "AMSCore::IWindow"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            r0.virtualize()
            java.lang.String r0 = "AMSCore::AndroidWindow"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            r0.virtualize()
            java.lang.String r0 = "AMSCore::AndroidWindow::AndroidWindow"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String r1 = "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWindow>\")"
            java.lang.String r2 = "@SharedPtr"
            java.lang.String[] r1 = new java.lang.String[]{r2, r1}
            r0.annotations(r1)
            java.lang.String r0 = "AMSCore::IWindowScene"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            r0.virtualize()
            java.lang.String r0 = "std::shared_ptr<AMSCore::IWindowScene>"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String r1 = "@Cast({\"\", \"std::shared_ptr<AMSCore::IWindowScene>\"})"
            java.lang.String[] r1 = new java.lang.String[]{r2, r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.annotations(r1)
            java.lang.String r1 = "IWindowScene"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.pointerTypes(r1)
            java.lang.String r0 = "AMSCore::IWindowScene::getSessionPersistentIdentifier"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String r1 = "@Virtual(true) @Cast({\"\", \"std::string\"}) @StdString\n             public native String getSessionPersistentIdentifier();"
            r0.javaText(r1)
            java.lang.String r0 = "AMSCore::AndroidWindowScene"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            r0.virtualize()
            java.lang.String r0 = "AMSCore::AndroidWindowScene::AndroidWindowScene"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r3 = r3.Info(r0)
            java.lang.String r0 = "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWindowScene>\")"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0}
            r3.annotations(r0)
            return
    }

    private static final void generateJSAccountOption(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r13) {
            java.lang.String r0 = "AMSCore::JSAccountOption"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r13.Info(r0)
            org.bytedeco.javacpp.tools.Info r0 = r0.skipDefaults()
            r0.purify()
            java.lang.String r0 = "AMSCore::JSAccountOption::JSAccountOption"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r13.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSKit/Core/Web Containers/JSAccountOption.hpp"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r13.Info(r0)
            java.lang.String r1 = ".*explicit JSAccountOption.*"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.linePatterns(r1)
            r0.skip()
            r11 = 510(0x1fe, float:7.15E-43)
            r12 = 0
            java.lang.String r2 = "AMSCore::JSAccountOption"
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r1 = r13
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
    }

    private static final void generateNavigationController(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r2) {
            java.lang.String r0 = "std::enable_shared_from_this<NavigationController>"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r2.Info(r0)
            java.lang.String r1 = "Pointer"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.pointerTypes(r1)
            java.lang.String r0 = "AMSCore::NavigationController::getViewControllers"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r2.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::NavigationController::popToRootViewController"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r2.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::NavigationController::popToViewController"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r2.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::NavigationController::popViewController"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r2.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::NavigationController::observeDismissed"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r2.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::NavigationController::loadView"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r2.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::NavigationController::setViewControllers"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r2.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::NavigationController::make"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r2 = r2.Info(r0)
            r2.skip()
            return
    }

    private static final void generateView(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r3) {
            java.lang.String r0 = "AMSCore::UserInterfaceStyle"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            org.bytedeco.javacpp.tools.Info r0 = r0.enumerate()
            java.lang.String r1 = "@Cast(\"AMSCore::UserInterfaceStyle\")"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.annotations(r1)
            java.lang.String r1 = "byte"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.pointerTypes(r1)
            java.lang.String r0 = "std::shared_ptr<AMSCore::IViewColor>"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String r1 = "@Cast({\"\", \"std::shared_ptr<AMSCore::IViewColor>\"})"
            java.lang.String r2 = "@SharedPtr"
            java.lang.String[] r1 = new java.lang.String[]{r2, r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.annotations(r1)
            java.lang.String r1 = "IViewColor"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.pointerTypes(r1)
            java.lang.String r0 = "AMSCore::IViewColor::getRGBHexString"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String r1 = "\n            @Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getRGBHexString();\n            "
            r0.javaText(r1)
            java.lang.String r0 = "AMSCore::IView::setUserInterfaceStyle"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String r1 = "@Virtual(true) public native void\nsetUserInterfaceStyle(\n    @Cast({\"AMSCore::UserInterfaceStyle\", \"AMSCore::UserInterfaceStyle\"})\n    byte style\n);"
            r0.javaText(r1)
            java.lang.String r0 = "AMSCore::IView::addSubview"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String r1 = "@Virtual(true) @NoException(true)\npublic native void addSubview(@Const @SharedPtr @ByRef @Cast({\"\", \"const std::shared_ptr<AMSCore::IView> &\"}) IView subview);"
            r0.javaText(r1)
            java.lang.String r0 = "AMSCore::IView::removeFromSuperview"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String r1 = "@Virtual(true) @NoException(true)\npublic native void removeFromSuperview();"
            r0.javaText(r1)
            java.lang.String r0 = "AMSCore::IView::bringSubviewToFront"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String r1 = "@Virtual(true) @NoException(true)\npublic native void bringSubviewToFront(@Const @SharedPtr @ByRef @Cast({\"\", \"const std::shared_ptr<AMSCore::IView> &\"}) IView subview);"
            r0.javaText(r1)
            java.lang.String r0 = "AMSCore::IView::setBackgroundColor"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String r1 = "@Virtual(true) @NoException(true)\npublic native void setBackgroundColor(@Const @SharedPtr @Cast({\"\", \"std::shared_ptr<AMSCore::IViewColor> &\"}) @ByRef IViewColor color);"
            r0.javaText(r1)
            java.lang.String r0 = "AMSCore::AndroidView"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            r0.virtualize()
            java.lang.String r0 = "AMSCore::AndroidView::AndroidView"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String r1 = "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidView>\")"
            java.lang.String[] r1 = new java.lang.String[]{r2, r1}
            r0.annotations(r1)
            java.lang.String r0 = "AMSCore::AndroidViewColor"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            r0.virtualize()
            java.lang.String r0 = "AMSCore::AndroidViewColor::AndroidViewColor"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r3 = r3.Info(r0)
            java.lang.String r0 = "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidViewColor>\")"
            java.lang.String[] r0 = new java.lang.String[]{r2, r0}
            r3.annotations(r0)
            return
    }

    private static final void generateViewFactory(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r20) {
            r0 = r20
            java.lang.String r1 = "AMSCore::AndroidViewFactory"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::AndroidViewFactory::AndroidViewFactory"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidViewFactory>\")"
            java.lang.String r14 = "@SharedPtr"
            java.lang.String[] r2 = new java.lang.String[]{r14, r2}
            r1.annotations(r2)
            java.lang.String r15 = "AMSCore::IActivityIndicatorView"
            java.lang.String[] r1 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r16 = "AMSCore::IBarButtonItem"
            java.lang.String[] r1 = new java.lang.String[]{r16}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::IButton"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::IControl"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::IErrorView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::ILabel"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::IMessageLoadingView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r17 = "AMSCore::INavigationBar"
            java.lang.String[] r1 = new java.lang.String[]{r17}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::ISandboxedWebView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::ISandboxedWebViewHandler"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::INavigationView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::IView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::IViewColor"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::IViewFactory"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::IWebCameraReaderInfoView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::IWebSnapshotView"
            java.lang.String[] r2 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            r2.virtualize()
            java.lang.String r2 = "AMSCore::IWebHandler"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            r2.virtualize()
            java.lang.String r2 = "AMSCore::IWebView"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            r2.virtualize()
            java.lang.String r2 = "AMSCore::IWebContainerView"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            r2.virtualize()
            java.lang.String r2 = "std::shared_ptr<AMSCore::IActivityIndicatorView>"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Cast({\"\", \"std::shared_ptr<AMSCore::IActivityIndicatorView>\"})"
            java.lang.String[] r3 = new java.lang.String[]{r14, r3}
            org.bytedeco.javacpp.tools.Info r2 = r2.annotations(r3)
            java.lang.String r3 = "IActivityIndicatorView"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.pointerTypes(r3)
            java.lang.String r2 = "std::shared_ptr<AMSCore::IBarButtonItem>"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Cast({\"\", \"std::shared_ptr<AMSCore::IBarButtonItem>\"})"
            java.lang.String[] r3 = new java.lang.String[]{r14, r3}
            org.bytedeco.javacpp.tools.Info r2 = r2.annotations(r3)
            java.lang.String r3 = "IBarButtonItem"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.pointerTypes(r3)
            java.lang.String r2 = "std::shared_ptr<AMSCore::IButton>"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Cast({\"\", \"std::shared_ptr<AMSCore::IButton>\"})"
            java.lang.String[] r3 = new java.lang.String[]{r14, r3}
            org.bytedeco.javacpp.tools.Info r2 = r2.annotations(r3)
            java.lang.String r3 = "IButton"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.pointerTypes(r3)
            java.lang.String r2 = "std::shared_ptr<AMSCore::IControl>"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Cast({\"\", \"std::shared_ptr<AMSCore::IControl>\"})"
            java.lang.String[] r3 = new java.lang.String[]{r14, r3}
            org.bytedeco.javacpp.tools.Info r2 = r2.annotations(r3)
            java.lang.String r3 = "IControl"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.pointerTypes(r3)
            java.lang.String r2 = "std::shared_ptr<AMSCore::IErrorView>"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Cast({\"\", \"std::shared_ptr<AMSCore::IErrorView>\"})"
            java.lang.String[] r3 = new java.lang.String[]{r14, r3}
            org.bytedeco.javacpp.tools.Info r2 = r2.annotations(r3)
            java.lang.String r3 = "IErrorView"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.pointerTypes(r3)
            java.lang.String r2 = "std::shared_ptr<AMSCore::ILabel>"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Cast({\"\", \"std::shared_ptr<AMSCore::ILabel>\"})"
            java.lang.String[] r3 = new java.lang.String[]{r14, r3}
            org.bytedeco.javacpp.tools.Info r2 = r2.annotations(r3)
            java.lang.String r3 = "ILabel"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.pointerTypes(r3)
            java.lang.String r2 = "std::shared_ptr<AMSCore::IMessageLoadingView>"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Cast({\"\", \"std::shared_ptr<AMSCore::IMessageLoadingView>\"})"
            java.lang.String[] r3 = new java.lang.String[]{r14, r3}
            org.bytedeco.javacpp.tools.Info r2 = r2.annotations(r3)
            java.lang.String r3 = "IMessageLoadingView"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.pointerTypes(r3)
            java.lang.String r2 = "std::shared_ptr<AMSCore::INavigationBar>"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Cast({\"\", \"std::shared_ptr<AMSCore::INavigationBar>\"})"
            java.lang.String[] r3 = new java.lang.String[]{r14, r3}
            org.bytedeco.javacpp.tools.Info r2 = r2.annotations(r3)
            java.lang.String r3 = "INavigationBar"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.pointerTypes(r3)
            java.lang.String r2 = "std::shared_ptr<AMSCore::INavigationView>"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Cast({\"\", \"std::shared_ptr<AMSCore::INavigationView>\"})"
            java.lang.String[] r3 = new java.lang.String[]{r14, r3}
            org.bytedeco.javacpp.tools.Info r2 = r2.annotations(r3)
            java.lang.String r3 = "INavigationView"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.pointerTypes(r3)
            java.lang.String r2 = "AMSCore::AndroidSandboxedWebHandler"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            r2.skipDefaults()
            java.lang.String r2 = "AMSCore::AndroidSandboxedWebHandler::AndroidSandboxedWebHandler"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            r2.skip()
            java.lang.String r2 = "AMSCore::AndroidSandboxedWebHandler::getTarget"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            r2.skip()
            java.lang.String r2 = "std::weak_ptr<AMSCore::ISandboxedWebHandler>"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Cast({\"\", \"std::weak_ptr<AMSCore::ISandboxedWebHandler>\"})"
            java.lang.String r4 = "@WeakHandle"
            java.lang.String[] r3 = new java.lang.String[]{r4, r3}
            org.bytedeco.javacpp.tools.Info r2 = r2.annotations(r3)
            java.lang.String r3 = "AndroidSandboxedWebHandler"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.pointerTypes(r3)
            java.lang.String r2 = "std::shared_ptr<AMSCore::ISandboxedWebView>"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Cast({\"\", \"std::shared_ptr<AMSCore::ISandboxedWebView>\"})"
            java.lang.String[] r3 = new java.lang.String[]{r14, r3}
            org.bytedeco.javacpp.tools.Info r2 = r2.annotations(r3)
            java.lang.String r3 = "ISandboxedWebView"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.pointerTypes(r3)
            java.lang.String r2 = "std::shared_ptr<AMSCore::IView>"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Cast({\"\", \"std::shared_ptr<AMSCore::IView>\"})"
            java.lang.String[] r3 = new java.lang.String[]{r14, r3}
            org.bytedeco.javacpp.tools.Info r2 = r2.annotations(r3)
            java.lang.String r3 = "IView"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.pointerTypes(r3)
            java.lang.String r2 = "AMSCore::AndroidViewEvents"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            r2.skipDefaults()
            java.lang.String r2 = "AMSCore::AndroidViewEvents::AndroidViewEvents"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            r2.skip()
            java.lang.String r2 = "AMSCore::AndroidViewEvents::getEvents"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            r2.skip()
            java.lang.String r2 = "std::weak_ptr<AMSCore::IViewEvents>"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"})"
            java.lang.String[] r3 = new java.lang.String[]{r4, r3}
            org.bytedeco.javacpp.tools.Info r2 = r2.annotations(r3)
            java.lang.String r3 = "AndroidViewEvents"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.pointerTypes(r3)
            java.lang.String r2 = "std::shared_ptr<AMSCore::IViewFactory>"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Cast({\"\", \"std::shared_ptr<AMSCore::IViewFactory>\"})"
            java.lang.String[] r3 = new java.lang.String[]{r14, r3}
            org.bytedeco.javacpp.tools.Info r2 = r2.annotations(r3)
            java.lang.String r3 = "IViewFactory"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.pointerTypes(r3)
            java.lang.String r2 = "std::shared_ptr<AMSCore::IWebCameraReaderInfoView>"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Cast({\"\", \"std::shared_ptr<AMSCore::IWebCameraReaderInfoView>\"})"
            java.lang.String[] r3 = new java.lang.String[]{r14, r3}
            org.bytedeco.javacpp.tools.Info r2 = r2.annotations(r3)
            java.lang.String r3 = "IWebCameraReaderInfoView"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.pointerTypes(r3)
            java.lang.String r2 = "std::shared_ptr<AMSCore::IWebSnapshotView>"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Cast({\"\", \"std::shared_ptr<AMSCore::IWebSnapshotView>\"})"
            java.lang.String[] r3 = new java.lang.String[]{r14, r3}
            org.bytedeco.javacpp.tools.Info r2 = r2.annotations(r3)
            java.lang.String r3 = "IWebSnapshotView"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.pointerTypes(r3)
            java.lang.String r2 = "std::shared_ptr<AMSCore::IWebView>"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Cast({\"\", \"std::shared_ptr<AMSCore::IWebView>\"})"
            java.lang.String[] r3 = new java.lang.String[]{r14, r3}
            org.bytedeco.javacpp.tools.Info r2 = r2.annotations(r3)
            java.lang.String r3 = "IWebView"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.pointerTypes(r3)
            java.lang.String r2 = "std::shared_ptr<AMSCore::IWebContainerView>"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Cast({\"\", \"std::shared_ptr<AMSCore::IWebContainerView>\"})"
            java.lang.String[] r3 = new java.lang.String[]{r14, r3}
            org.bytedeco.javacpp.tools.Info r2 = r2.annotations(r3)
            java.lang.String r3 = "IWebContainerView"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.pointerTypes(r3)
            java.lang.String r2 = "AMSCore::ViewOffset"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "double"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r2.javaNames(r3)
            java.lang.String r18 = "AMSCore::IBarButtonItem::getTitle"
            java.lang.String[] r2 = new java.lang.String[]{r18}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getTitle();"
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::IBarButtonItem::setTitle"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r4 = "@Virtual(true) public native void setTitle(@Const @StdString String title);"
            r2.javaText(r4)
            java.lang.String r2 = "AMSCore::IButton::getTitle"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::IButton::setTitle"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            r2.javaText(r4)
            java.lang.String r2 = "AMSCore::IErrorView::getButtonTitle"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r5 = "@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getButtonTitle();"
            r2.javaText(r5)
            java.lang.String r2 = "AMSCore::IErrorView::setButtonTitle"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r5 = "@Virtual(true) public native void setButtonTitle(@Const @StdString String title);"
            r2.javaText(r5)
            java.lang.String r2 = "AMSCore::IErrorView::getMessage"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r5 = "@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getMessage();"
            r2.javaText(r5)
            java.lang.String r2 = "AMSCore::IErrorView::setMessage"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r6 = "@Virtual(true) public native void setMessage(@Const @StdString String message);"
            r2.javaText(r6)
            java.lang.String r2 = "AMSCore::IErrorView::getTitle"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::IErrorView::setTitle"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            r2.javaText(r4)
            java.lang.String r2 = "AMSCore::ILabel::getText"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r7 = "@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getText();"
            r2.javaText(r7)
            java.lang.String r2 = "AMSCore::ILabel::setText"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r7 = "@Virtual(true) public native void setText(@Const @StdString String text);"
            r2.javaText(r7)
            java.lang.String r2 = "AMSCore::ILabel::getTextAlignment"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r7 = "@Virtual(true) public native @Cast(\"AMSCore::TextAlignment\") int getTextAlignment();"
            r2.javaText(r7)
            java.lang.String r2 = "AMSCore::ILabel::setTextAlignment"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r7 = "@Virtual(true) public native void setTextAlignment(@Cast(\"AMSCore::TextAlignment\") int alignment);"
            r2.javaText(r7)
            java.lang.String r2 = "AMSCore::IMessageLoadingView::getMessage"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            r2.javaText(r5)
            java.lang.String r2 = "AMSCore::IMessageLoadingView::setMessage"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            r2.javaText(r6)
            java.lang.String r2 = "AMSCore::INavigationBar::setBackAction"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r5 = "@Virtual(true) public native void setBackAction(@ByVal ViewAction action);"
            r2.javaText(r5)
            java.lang.String r2 = "AMSCore::INavigationBar::getTitle"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::INavigationBar::setTitle"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            r2.javaText(r4)
            java.lang.String r2 = "AMSCore::INavigationBar::swapTo"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Virtual(true) public native void swapTo(@Cast(\"AMSCore::ViewAnimation\") byte animation);"
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::ISandboxedWebView::getLogKey"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getLogKey();"
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::ISandboxedWebView::setLogKey"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Virtual(true) public native void setLogKey(@Const @StdString String key);"
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::ISandboxedWebView::getScheme"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getScheme();"
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::ISandboxedWebView::setScheme"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Virtual(true) public native void setScheme(@Const @StdString String scheme);"
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::IView::getAccessibilityIdentifier"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "\n            @Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getAccessibilityIdentifier();\n            "
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::IView::setAccessibilityIdentifier"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Virtual(true) public native void setAccessibilityIdentifier(@Const @StdString String identifier);"
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::IView::debugDescription"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String debugDescription();"
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::IView::getViewHierarchyString"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String\ngetViewHierarchyString(@Cast(\"bool\") boolean fromRoot);"
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::IViewFactory::makeActivityIndicatorView"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IActivityIndicatorView>\"})\npublic native @ByVal IActivityIndicatorView makeActivityIndicatorView();"
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::IViewFactory::makeBackBarButtonItem"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IBarButtonItem>\"})\npublic native @ByVal IBarButtonItem makeBackBarButtonItem();"
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::IViewFactory::makeBarButtonItem"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IBarButtonItem>\"})\npublic native @ByVal IBarButtonItem makeBarButtonItem(\n    @SharedPtr @Cast({\"\", \"std::shared_ptr<AMSCore::WebButtonModel>\"}) WebButtonModel button,\n    @SharedPtr @Cast({\"\", \"std::shared_ptr<AMSCore::WebNavigationBarModel>\"}) WebNavigationBarModel navigationBar,\n    @ByVal @Cast({\"\", \"AMSCore::ViewAction\"}) ViewAction action);"
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::IViewFactory::makeView"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IView>\"})\npublic native @ByVal IView makeView(\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"}) AndroidViewEvents events);"
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::IViewFactory::makeErrorView"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IErrorView>\"})\npublic native @ByVal IErrorView makeErrorView(\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"}) AndroidViewEvents events,\n    @ByVal com.apple.mediaservices.amskit.bindings.ViewRect frame,\n    @Const @StdString String title);"
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::IViewFactory::makeMessageLoadingView"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IMessageLoadingView>\"})\npublic native @ByVal IMessageLoadingView makeMessageLoadingView();"
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::IViewFactory::makeNavigationBar"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::INavigationBar>\"})\npublic native @ByVal INavigationBar makeNavigationBar();"
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::IViewFactory::makeNavigationView"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::INavigationView>\"})\npublic native @ByVal INavigationView makeNavigationView(\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"}) AndroidViewEvents events);"
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::IViewFactory::makeSandboxedWebView"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::ISandboxedWebView>\"})\npublic native @ByVal ISandboxedWebView makeSandboxedWebView(\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"}) AndroidViewEvents events,\n    @Const @ByRef com.apple.mediaservices.amskit.bindings.WebAppearance appearance,\n    @Const @StdString String scheme,\n    @Const @ByRef com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl data,\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::ISandboxedWebHandler>\"}) AndroidSandboxedWebHandler handler);"
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::IViewFactory::makeWebCameraReaderInfoView"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IWebCameraReaderInfoView>\"})\npublic native @ByVal IWebCameraReaderInfoView makeWebCameraReaderInfoView(\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"}) AndroidViewEvents events);"
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::IViewFactory::makeWebContainerView"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IWebContainerView>\"})\npublic native @ByVal IWebContainerView makeWebContainerView(\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"}) AndroidViewEvents events);"
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::IViewFactory::makeWebSnapshotView"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Virtual(true) @ByVal @NoException(true) @StdMove(\"AMSCore::Task<std::shared_ptr<AMSCore::IWebSnapshotView> >\")\npublic native IWebSnapshotViewTask makeWebSnapshotView(\n    @SharedPtr @Cast({\"\", \"std::shared_ptr<AMSCore::IWebView>\"}) IWebView view);"
            r2.javaText(r3)
            java.lang.String r2 = "AMSCore::IViewFactory::makeWebView"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            java.lang.String r3 = "@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IWebView>\"})\npublic native @ByVal IWebView makeWebView(\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"}) AndroidViewEvents events,\n            @Cast({\"AMSCore::WebClientContext*\", \"std::shared_ptr<AMSCore::WebClientContext>\"})\n            @SharedPtr WebClientContext context,\n            @ByVal\n            @Cast({\n                \"\",\n                \"std::span<const AMSCore::JavaScriptView>\"\n            })\n            StringSpan scripts);"
            r2.javaText(r3)
            com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer r5 = new com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer
            r5.<init>(r1)
            r12 = 1888(0x760, float:2.646E-42)
            r13 = 0
            java.lang.String r1 = "std::shared_ptr<AMSCore::IWebSnapshotView>"
            java.lang.String r2 = "IWebSnapshotView"
            java.lang.String r3 = "IWebSnapshotView"
            java.lang.String r4 = "IWebSnapshotView"
            r6 = 0
            r7 = 0
            r8 = 1
            r9 = 0
            r10 = 0
            r11 = 0
            org.bytedeco.javacpp.tools.Info r1 = com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r19 = "@StdMove"
            java.lang.String[] r0 = new java.lang.String[]{r19}
            r1.annotations(r0)
            com.apple.mediaservices.amskit.bindings.StorageType$UniquePointer r5 = new com.apple.mediaservices.amskit.bindings.StorageType$UniquePointer
            java.lang.String r0 = "AMSCore::IPrivacyBundle"
            r5.<init>(r0)
            java.lang.String r1 = "std::unique_ptr<AMSCore::IPrivacyBundle>"
            java.lang.String r2 = "com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle"
            java.lang.String r3 = "IPrivacyBundle"
            java.lang.String r4 = "com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle"
            r0 = r20
            org.bytedeco.javacpp.tools.Info r1 = com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String[] r2 = new java.lang.String[]{r19}
            r1.annotations(r2)
            java.lang.String[] r1 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::AndroidActivityIndicatorView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::AndroidActivityIndicatorView::AndroidActivityIndicatorView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidActivityIndicatorView>\")"
            java.lang.String[] r2 = new java.lang.String[]{r14, r2}
            r1.annotations(r2)
            java.lang.String[] r1 = new java.lang.String[]{r16}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::AndroidBarButtonItem"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::AndroidBarButtonItem::AndroidBarButtonItem"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidBarButtonItem>\")"
            java.lang.String[] r2 = new java.lang.String[]{r14, r2}
            r1.annotations(r2)
            java.lang.String[] r1 = new java.lang.String[]{r18}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@Virtual(true)\n@Cast({\"\", \"std::string\"})\n@StdString\n@ByVal\npublic native  String getTitle();"
            r1.javaText(r2)
            java.lang.String r1 = "AMSCore::WebButtonModel"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "com.apple.mediaservices.amskit.bindings.webcontainers.WebButtonModel"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r2)
            r2 = 0
            r1.define(r2)
            java.lang.String r1 = "AMSCore::WebButtonModel::make"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::WebButtonModel::getAction"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::WebButtonModel::getActivityIndicator"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.skip()
            java.lang.String r1 = "AMSCore::WebButtonModel::getTitle"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@Cast({\"\", \"std::string\"})\n@StdString\n@ByVal\npublic native String getTitle();"
            r1.javaText(r2)
            java.lang.String r1 = "AMSCore::AndroidErrorView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::AndroidErrorView::AndroidErrorView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidErrorView>\")"
            java.lang.String[] r2 = new java.lang.String[]{r14, r2}
            r1.annotations(r2)
            java.lang.String[] r1 = new java.lang.String[]{r17}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::AndroidNavigationBar"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::AndroidNavigationBar::AndroidNavigationBar"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidNavigationBar>\")"
            java.lang.String[] r2 = new java.lang.String[]{r14, r2}
            r1.annotations(r2)
            java.lang.String r1 = "std::vector<std::shared_ptr<AMSCore::IBarButtonItem> >"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "IBarButtonItemVector"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r2)
            r1.define()
            java.lang.String r1 = "AMSCore::NavigationItem::getLeftBarButtonItems"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "public native @Const @ByRef IBarButtonItemVector getLeftBarButtonItems();"
            r1.javaText(r2)
            java.lang.String r1 = "AMSCore::NavigationItem::getRightBarButtonItems"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "public native @Const @ByRef IBarButtonItemVector getRightBarButtonItems();"
            r1.javaText(r2)
            java.lang.String r1 = "AMSCore::NavigationItem::BackgroundStyle"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            org.bytedeco.javacpp.tools.Info r1 = r1.enumerate()
            java.lang.String r2 = "@Cast(\"AMSCore::NavigationItem::BackgroundStyle\")"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r2)
            java.lang.String r2 = "byte"
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r1.pointerTypes(r3)
            java.lang.String r1 = "AMSCore::NavigationItem::LargeTitleDisplayMode"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            org.bytedeco.javacpp.tools.Info r1 = r1.enumerate()
            java.lang.String r3 = "@Cast(\"AMSCore::NavigationItem::LargeTitleDisplayMode\")"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r3)
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r1.pointerTypes(r3)
            java.lang.String r1 = "AMSCore::ViewAnimation"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            org.bytedeco.javacpp.tools.Info r1 = r1.enumerate()
            java.lang.String r3 = "@Cast(\"AMSCore::ViewAnimation\")"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r3)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::INavigationView::swapTo"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@Virtual(true) public native void swapTo(\n    @SharedPtr @Cast({\"\", \"std::shared_ptr<AMSCore::IView>\"}) @ByVal IView view,\n    @Cast(\"AMSCore::ViewAnimation\") byte animation);"
            r1.javaText(r2)
            java.lang.String r1 = "AMSCore::INavigationView::setOnDismissedByUser"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@Virtual(true) public native void setOnDismissedByUser(@ByVal ViewAction action);"
            r1.javaText(r2)
            java.lang.String r1 = "AMSCore::AndroidNavigationView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::AndroidNavigationView::AndroidNavigationView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidNavigationView>\")"
            java.lang.String[] r2 = new java.lang.String[]{r14, r2}
            r1.annotations(r2)
            java.lang.String r1 = "AMSCore::AndroidSandboxedWebView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::AndroidSandboxedWebView::AndroidSandboxedWebView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidSandboxedWebView>\")"
            java.lang.String[] r2 = new java.lang.String[]{r14, r2}
            r1.annotations(r2)
            java.lang.String r1 = "AMSCore::AndroidButton"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::AndroidButton::AndroidButton"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidButton>\")"
            java.lang.String[] r2 = new java.lang.String[]{r14, r2}
            r1.annotations(r2)
            java.lang.String r1 = "AMSCore::AndroidControl"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::AndroidControl::AndroidControl"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidControl>\")"
            java.lang.String[] r2 = new java.lang.String[]{r14, r2}
            r1.annotations(r2)
            java.lang.String r1 = "AMSCore::AndroidLabel"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::AndroidLabel::AndroidLabel"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidLabel>\")"
            java.lang.String[] r2 = new java.lang.String[]{r14, r2}
            r1.annotations(r2)
            java.lang.String r1 = "AMSCore::AndroidMessageLoadingView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::AndroidMessageLoadingView::AndroidMessageLoadingView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidMessageLoadingView>\")"
            java.lang.String[] r2 = new java.lang.String[]{r14, r2}
            r1.annotations(r2)
            java.lang.String r1 = "AMSCore::AndroidWebCameraReaderInfoView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::AndroidWebCameraReaderInfoView::AndroidWebCameraReaderInfoView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWebCameraReaderInfoView>\")"
            java.lang.String[] r2 = new java.lang.String[]{r14, r2}
            r1.annotations(r2)
            java.lang.String r1 = "AMSCore::AndroidWebContainerView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::AndroidWebContainerView::AndroidWebContainerView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWebContainerView>\")"
            java.lang.String[] r2 = new java.lang.String[]{r14, r2}
            r1.annotations(r2)
            java.lang.String r1 = "AMSCore::AndroidWebSnapshotView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::AndroidWebSnapshotView::AndroidWebSnapshotView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.Info(r1)
            java.lang.String r1 = "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWebSnapshotView>\")"
            java.lang.String[] r1 = new java.lang.String[]{r14, r1}
            r0.annotations(r1)
            return
    }

    private static final void generateWebActionRegistry(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r15) {
            java.lang.String r0 = "AMSCore::WebActionRegistry"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            r0.skipDefaults()
            java.lang.String r0 = "AMSCore::WebActionRegistry::WebActionRegistry"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::IWebActionRunnerHandler::actionDidEncodeNetworkRequest"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::IWebActionRunnerHandler::actionDidFinishPurchaseWithResult"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::IWebActionRunnerHandler::handleOpenURL"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r15.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::IWebAction"
            java.lang.String[] r1 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            org.bytedeco.javacpp.tools.Info r1 = r1.skip()
            java.lang.String r2 = "com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction"
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r1.pointerTypes(r3)
            java.lang.String r1 = "AMSCore::WebActionFactory"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            org.bytedeco.javacpp.tools.Info r1 = r1.skip()
            java.lang.String r3 = "com.apple.mediaservices.amskit.bindings.webcontainers.WebActionFactory"
            java.lang.String[] r3 = new java.lang.String[]{r3}
            r1.pointerTypes(r3)
            java.lang.String r1 = "std::shared_ptr<AMSCore::IWebAction>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r15.Info(r1)
            java.lang.String r3 = "@SharedPtr"
            java.lang.String r4 = "@Cast({\"\", \"std::shared_ptr<AMSCore::IWebAction>\"})"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r3)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer r9 = new com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer
            r9.<init>(r0)
            r13 = 464(0x1d0, float:6.5E-43)
            r14 = 0
            java.lang.String r4 = "std::shared_ptr<AMSCore::IWebAction>"
            java.lang.String r5 = "com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction"
            java.lang.String r6 = "IWebAction"
            java.lang.String r7 = "com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction"
            r8 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r3 = r15
            com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeExpectedInfo$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            java.lang.String r15 = "AMSCore::WebActions::Buy::make"
            java.lang.String[] r15 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r15 = r3.Info(r15)
            java.lang.String r0 = "@Namespace(\"AMSCore::WebActions::Buy\")\n@ByVal\n@Name(\"make\")\npublic static native ExpectedIWebAction makeBuyAction(\n    @Const @ByRef com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl data,\n    @Cast({\"\", \"std::shared_ptr<AMSCore::WebClientContext>\"})\n    @SharedPtr @ByVal WebClientContext context);"
            r15.javaText(r0)
            return
    }

    private static final void generateWebAppearance(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r3) {
            java.lang.String r0 = "AMSCore::WebAppearance"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String r1 = "com.apple.mediaservices.amskit.bindings.WebAppearance"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.pointerTypes(r1)
            r1 = 0
            r0.define(r1)
            java.lang.String r0 = "ViewFactory.hpp"
            java.lang.String[] r1 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r1 = r3.Info(r1)
            java.lang.String r2 = ".*class WebAppearance.*"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.linePatterns(r2)
            r1.skip()
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r3 = r3.Info(r0)
            java.lang.String r0 = ".*class WebClientContext.*"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r3 = r3.linePatterns(r0)
            r3.skip()
            return
    }

    private static final void generateWebClientContext(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r3) {
            java.lang.String r0 = "std::enable_shared_from_this<AMSCore::WebClientContext>"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String r1 = "Pointer"
            java.lang.String[] r2 = new java.lang.String[]{r1}
            r0.pointerTypes(r2)
            java.lang.String r0 = "std::enable_shared_from_this<WebClientContext>"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.pointerTypes(r1)
            java.lang.String r0 = "AMSCore::WebClientContext::make"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::WebClientContext::getViewFactory"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::WebClientContext::getAccountFromDSID"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::WebClientContext::getAccountIdentityFromJSAccount"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::WebClientContext::getActionHandler"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::WebClientContext::getBagService"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String r1 = "public native @ByVal @NoException(true)\ncom.apple.mediaservices.amskit.bindings.BagService getBagService();"
            r0.javaText(r1)
            java.lang.String r0 = "std::shared_ptr<AMSCore::WebClientContext>"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r3 = r3.Info(r0)
            java.lang.String r0 = "WebClientContext"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r3 = r3.pointerTypes(r0)
            java.lang.String r0 = "@SharedPtr"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r3.annotations(r0)
            return
    }

    public static final void generateWebContainers(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "AMSCore::ViewController::getNavigationController"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r4.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::ViewController::getNavigationIndex"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r4.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::ViewController::ViewHierarchyPrintFlag"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r4.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::ViewController::getViewHierarchy"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r4.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::WebContainerPresentationType"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r4.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::WebContainerViewController"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r4.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::IWebPagePresenter::willPresentPageModel"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r4.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::WebPageViewController::willPresentPageModel"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r4.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::WebViewController::getHandler"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r4.Info(r0)
            r0.skip()
            java.lang.String r0 = "std::shared_ptr<AMSCore::WebViewController>"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r4.Info(r0)
            java.lang.String r1 = "@SharedPtr"
            java.lang.String[] r2 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.annotations(r2)
            java.lang.String r2 = "WebViewController"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r0.pointerTypes(r2)
            java.lang.String r0 = "AMSCore::WebViewController::loadRequest"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r4.Info(r0)
            r0.skip()
            java.lang.String r0 = "std::function<void()>"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r4.Info(r0)
            java.lang.String r2 = "Pointer"
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r0.pointerTypes(r3)
            java.lang.String r0 = "std::enable_shared_from_this<ViewController>"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r4.Info(r0)
            java.lang.String[] r3 = new java.lang.String[]{r2}
            r0.pointerTypes(r3)
            java.lang.String r0 = "std::enable_shared_from_this<WebViewController>"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r4.Info(r0)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r0.pointerTypes(r2)
            java.lang.String r0 = "std::shared_ptr<AMSCore::NavigationItem>"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r4.Info(r0)
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.annotations(r1)
            java.lang.String r1 = "NavigationItem"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.pointerTypes(r1)
            java.lang.String r0 = "AMSCore::WebJSAccountParameters::auto"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r4.Info(r0)
            java.lang.String r1 = "BytePointer"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.pointerTypes(r1)
            java.lang.String r0 = "AMSCore::AndroidWebActionRegistry"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r4.Info(r0)
            r0.purify()
            java.lang.String r0 = "AMSCore::AndroidWebActionRegistry::AndroidWebActionFactory"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r4.Info(r0)
            r0.virtualize()
            java.lang.String r0 = "AMSCore::AndroidWebActionRegistry::AndroidWebActionFactory::operator ()"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r4.Info(r0)
            java.lang.String r1 = "@Virtual(true) @ByVal @Name(\"operator ()\") @StdMove\npublic native AMSAnyImplTask apply(\n    @ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl arg0,\n    @Cast({\"\", \"std::shared_ptr<AMSCore::WebClientContext>\"}) @SharedPtr @ByVal WebClientContext arg1);"
            r0.javaText(r1)
            java.lang.String r0 = "std::span<const JavaScriptView>"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r4.Info(r0)
            java.lang.String r1 = "StringSpan"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.pointerTypes(r1)
            java.lang.String r0 = "std::byte"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r4.Info(r0)
            java.lang.String r1 = "@Cast({\"std::byte\", \"std::byte\"})"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.annotations(r1)
            java.lang.String r0 = "AMSCore::ViewRectEdges"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r4.Info(r0)
            org.bytedeco.javacpp.tools.Info r0 = r0.enumerate()
            java.lang.String r1 = "@Cast(\"AMSCore::ViewRectEdges\")"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.annotations(r1)
            java.lang.String r1 = "byte"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.pointerTypes(r1)
            generateWebHandler(r4)
            generateViewFactory(r4)
            generateView(r4)
            generateWebView(r4)
            generateWebActionRegistry(r4)
            generateWebClientContext(r4)
            generateJSAccountOption(r4)
            generateWebJSDataProvider(r4)
            generateWebAppearance(r4)
            generateIWindow(r4)
            generateNavigationController(r4)
            return
    }

    private static final void generateWebHandler(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r3) {
            java.lang.String r0 = "AMSCore::WebActions::OpenURL::make"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::AndroidWebHandler::AndroidWebHandler"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String r1 = "@SharedPtr"
            java.lang.String r2 = "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aIWebHandler>\")"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            r0.annotations(r1)
            java.lang.String r0 = "std::weak_ptr<AMSCore::IWebHandler>"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String r1 = "@WeakPtr"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r0 = r0.annotations(r1)
            java.lang.String r1 = "IWebHandler"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.pointerTypes(r1)
            java.lang.String r0 = "AMSCore::IWebHandler::getLocalizedString"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r3.Info(r0)
            java.lang.String r1 = "\n            @Virtual(true)\n            public\n            native\n            @Cast({\"\", \"std::string\"}) @StdString String getLocalizedString(\n                @Cast({\"\", \"const std::string &\"}) @StdString String identifier\n            );\n            "
            r0.javaText(r1)
            java.lang.String r0 = "AMSCore::IWebHandler::presentPrivacySplash"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r3 = r3.Info(r0)
            java.lang.String r0 = "@Virtual(true) @ByVal @NoException(true) @StdMove(\"AMSCore::Task<std::unique_ptr<AMSCore::IPrivacyBundle> >\")\npublic native IPrivacyBundleTask presentPrivacySplash(\n    @Cast({\"\", \"std::string\"}) @StdString String privacyIdentifier\n);"
            r3.javaText(r0)
            return
    }

    private static final void generateWebJSDataProvider(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r1) {
            java.lang.String r0 = "AMSCore::WebJSDataProvider"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r1.Info(r0)
            r0.skipDefaults()
            java.lang.String r0 = "AMSCore::WebJSDataProvider::WebJSDataProvider"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r1.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::WebJSDataProvider::getProperties"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r1.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::WebJSDataProvider::getWebView"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r1.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::WebJSDataProvider::makeWebView"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r1.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::WebJSDataProvider::loadPageRenderData"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r1.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::WebJSDataProvider::loadPageModelWithInfo"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r0 = r1.Info(r0)
            r0.skip()
            java.lang.String r0 = "AMSCore::WebJSDataProvider::runJSRequest"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            org.bytedeco.javacpp.tools.Info r1 = r1.Info(r0)
            r1.skip()
            return
    }

    private static final void generateWebView(com.apple.mediaservices.amskit.bindings.CollectInfoMaps r16) {
            r0 = r16
            java.lang.String r1 = "std::shared_ptr<AMSCore::HTTPRequest>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@Cast({\"\", \"std::shared_ptr<AMSCore::HTTPRequest>\"})"
            java.lang.String r3 = "@ByPtr"
            java.lang.String r14 = "@SharedPtr"
            java.lang.String[] r2 = new java.lang.String[]{r14, r2, r3}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r2)
            java.lang.String r2 = "HTTPRequest"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::IWebView::Task<>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@StdMove(\"AMSCore::Task<>\")"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r2)
            java.lang.String r2 = "UnitTask"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::IWebView::Task<Any>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@StdMove(\"AMSCore::Task<AMSCore::Any>\")"
            java.lang.String[] r3 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r3)
            java.lang.String r3 = "AMSAnyImplTask"
            java.lang.String[] r4 = new java.lang.String[]{r3}
            r1.pointerTypes(r4)
            java.lang.String r1 = "AMSCore::IWebView::Task<std::shared_ptr<AMSCore::WebJSResponse> >"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r4 = "@StdMove(\"AMSCore::Task<std::shared_ptr<AMSCore::WebJSResponse> >\")"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r4)
            java.lang.String r4 = "WebJSResponseTask"
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r1.pointerTypes(r4)
            java.lang.String r1 = "AMSCore::IWebHandler::Task<AMSCore::Any>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r2)
            java.lang.String[] r2 = new java.lang.String[]{r3}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::IWebHandler::Task<AMSCore::AuthenticateResult>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@StdMove(\"AMSCore::Task<AMSCore::AuthenticateResult>\")"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r2)
            java.lang.String r2 = "AuthenticateResultTask"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::IWebHandler::Task<AMSCore::DialogResult>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@StdMove(\"AMSCore::Task<AMSCore::DialogResult>\")"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r2)
            java.lang.String r2 = "DialogResultTask"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::IWebHandler::Task<std::unique_ptr<AMSCore::IPrivacyBundle> >"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@StdMove(\"AMSCore::Task<std::unique_ptr<AMSCore::IPrivacyBundle> >\")"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r2)
            java.lang.String r2 = "IPrivacyBundleTask"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::IWebView::callAsyncJavaScript"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "\n            @Virtual(true)\n            @ByVal\n            @NoException(true)\n            @StdMove(\"AMSCore::Task<>\")\n            public\n            native\n            UnitTask callAsyncJavaScript(\n                @Cast({\"\", \"std::string\"})\n                @ByVal @StdString String function,\n                @ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl arguments\n            );\n            "
            r1.javaText(r2)
            java.lang.String r1 = "AMSCore::IWebView::evaluateJavaScript"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "\n            @Virtual(true)\n            @ByVal\n            @NoException(true)\n            @StdMove(\"AMSCore::Task<AMSCore::Any>\")\n            public\n            native\n            AMSAnyImplTask evaluateJavaScript(\n                @Cast({\"\", \"std::string\"})\n                @ByVal @StdString String function\n            );\n            "
            r1.javaText(r2)
            java.lang.String r1 = "AMSCore::IWebView::getTintColor"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@Virtual(true) public native\n@ByVal\n@StdMove(\"AMSCore::Task<std::string>\")\n@Cast({\"\", \"AMSCore::Task<std::string>\"})\nStringTask getTintColor();"
            r1.javaText(r2)
            java.lang.String r1 = "std::shared_ptr<AMSCore::IWindow>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@Cast({\"\", \"std::shared_ptr<AMSCore::IWindow>\"})"
            java.lang.String[] r2 = new java.lang.String[]{r14, r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r2)
            java.lang.String r2 = "IWindow"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "std::shared_ptr<AMSCore::WebJSResponse>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "WebJSResponse"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r2)
            java.lang.String r2 = "SharedPtr(\"AMSCore::WebJSResponse\")"
            java.lang.String r3 = "@Cast(\"AMSCore::WebJSResponse*\")"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3}
            r1.annotations(r2)
            java.lang.String r1 = "std::shared_ptr<const AMSCore::WebJSRequest>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "WebJSRequest"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            org.bytedeco.javacpp.tools.Info r1 = r1.pointerTypes(r2)
            java.lang.String r2 = "@SharedPtr(\"const AMSCore::WebJSRequest\")"
            java.lang.String r3 = "@Cast({\"\", \"std::shared_ptr<const AMSCore::WebJSRequest>\"})"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3}
            r1.annotations(r2)
            com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer r5 = new com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer
            java.lang.String r1 = "AMSCore::WebJSResponse"
            r5.<init>(r1)
            r12 = 1888(0x760, float:2.646E-42)
            r13 = 0
            java.lang.String r1 = "std::shared_ptr<AMSCore::WebJSResponse>"
            java.lang.String r2 = "WebJSResponse"
            java.lang.String r3 = "WebJSResponse"
            java.lang.String r4 = "WebJSResponse"
            r6 = 0
            r7 = 0
            r8 = 1
            r9 = 0
            r10 = 0
            r11 = 0
            org.bytedeco.javacpp.tools.Info r1 = com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String r15 = "@StdMove"
            java.lang.String[] r2 = new java.lang.String[]{r15}
            r1.annotations(r2)
            java.lang.String r1 = "AMSCore::AndroidWebView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r1.virtualize()
            java.lang.String r1 = "AMSCore::AndroidWebView::AndroidWebView"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String r2 = "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWebView>\")"
            java.lang.String[] r2 = new java.lang.String[]{r14, r2}
            r1.annotations(r2)
            java.lang.String r1 = "std::shared_ptr<AMSCore::IView>"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String[] r2 = new java.lang.String[]{r14}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r2)
            java.lang.String r2 = "IView"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            java.lang.String r1 = "AMSCore::AndroidViewUtils"
            java.lang.String[] r1 = new java.lang.String[]{r1}
            r0.Info(r1)
            java.lang.String r1 = "AMSCore::IWebView::getJVMView"
            java.lang.String[] r2 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r2 = r0.Info(r2)
            r2.skip()
            java.lang.String[] r1 = new java.lang.String[]{r1}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            r2 = 0
            java.lang.String[] r3 = new java.lang.String[r2]
            org.bytedeco.javacpp.tools.Info r1 = r1.cppTypes(r3)
            java.lang.String[] r2 = new java.lang.String[r2]
            r1.annotations(r2)
            java.lang.String r1 = "AMSCore::AndroidView::Wrapper"
            java.lang.String r2 = "Wrapper"
            java.lang.String[] r1 = new java.lang.String[]{r1, r2}
            org.bytedeco.javacpp.tools.Info r1 = r0.Info(r1)
            java.lang.String[] r2 = new java.lang.String[]{r15}
            org.bytedeco.javacpp.tools.Info r1 = r1.annotations(r2)
            java.lang.String r2 = "com.apple.mediaservices.amskit.bindings.AndroidViewUtils.Wrapper"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r1.pointerTypes(r2)
            com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer r5 = new com.apple.mediaservices.amskit.bindings.StorageType$SharedPointer
            java.lang.String r1 = "AMSCore::IView"
            r5.<init>(r1)
            java.lang.String r1 = "std::shared_ptr<AMSCore::IView>"
            java.lang.String r2 = "IView"
            java.lang.String r3 = "IView"
            java.lang.String r4 = "IView"
            org.bytedeco.javacpp.tools.Info r0 = com.apple.mediaservices.amskit.bindings.GenerateTasksKt.makeTaskAndExpectedInfo$default(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.String[] r1 = new java.lang.String[]{r15}
            r0.annotations(r1)
            return
    }
}
