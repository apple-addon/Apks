package com.apple.mediaservices.amskit.bindings;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0004\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0005\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0006\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u0007\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\b\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\t\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\n\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\u000b\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\f\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\f\u0010\r\u001a\u00020\u0001*\u00020\u0002H\u0002¨\u0006\u000e"}, m26487d2 = {"generateWebContainers", "", "Lcom/apple/mediaservices/amskit/bindings/CollectInfoMaps;", "generateJSAccountOption", "generateWebAppearance", "generateWebJSDataProvider", "generateWebClientContext", "generateViewFactory", "generateWebActionRegistry", "generateView", "generateWebView", "generateWebHandler", "generateIWindow", "generateNavigationController", "AMSKit_fullRelease"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class GenerateWebContainersKt {
    private static final void generateIWindow(CollectInfoMaps collectInfoMaps) {
        collectInfoMaps.Info("AMSCore::IWindow").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidWindow").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidWindow::AndroidWindow").annotations("@SharedPtr", "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWindow>\")");
        collectInfoMaps.Info("AMSCore::IWindowScene").virtualize();
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IWindowScene>").annotations("@SharedPtr", "@Cast({\"\", \"std::shared_ptr<AMSCore::IWindowScene>\"})").pointerTypes("IWindowScene");
        collectInfoMaps.Info("AMSCore::IWindowScene::getSessionPersistentIdentifier").javaText("@Virtual(true) @Cast({\"\", \"std::string\"}) @StdString\n             public native String getSessionPersistentIdentifier();");
        collectInfoMaps.Info("AMSCore::AndroidWindowScene").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidWindowScene::AndroidWindowScene").annotations("@SharedPtr", "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWindowScene>\")");
    }

    private static final void generateJSAccountOption(CollectInfoMaps collectInfoMaps) {
        collectInfoMaps.Info("AMSCore::JSAccountOption").skipDefaults().purify();
        collectInfoMaps.Info("AMSCore::JSAccountOption::JSAccountOption").skip();
        collectInfoMaps.Info("AMSKit/Core/Web Containers/JSAccountOption.hpp").linePatterns(".*explicit JSAccountOption.*").skip();
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "AMSCore::JSAccountOption", null, null, null, null, null, null, null, null, 510, null);
    }

    private static final void generateNavigationController(CollectInfoMaps collectInfoMaps) {
        collectInfoMaps.Info("std::enable_shared_from_this<NavigationController>").pointerTypes("Pointer");
        collectInfoMaps.Info("AMSCore::NavigationController::getViewControllers").skip();
        collectInfoMaps.Info("AMSCore::NavigationController::popToRootViewController").skip();
        collectInfoMaps.Info("AMSCore::NavigationController::popToViewController").skip();
        collectInfoMaps.Info("AMSCore::NavigationController::popViewController").skip();
        collectInfoMaps.Info("AMSCore::NavigationController::observeDismissed").skip();
        collectInfoMaps.Info("AMSCore::NavigationController::loadView").skip();
        collectInfoMaps.Info("AMSCore::NavigationController::setViewControllers").skip();
        collectInfoMaps.Info("AMSCore::NavigationController::make").skip();
    }

    private static final void generateView(CollectInfoMaps collectInfoMaps) {
        collectInfoMaps.Info("AMSCore::UserInterfaceStyle").enumerate().annotations("@Cast(\"AMSCore::UserInterfaceStyle\")").pointerTypes("byte");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IViewColor>").annotations("@SharedPtr", "@Cast({\"\", \"std::shared_ptr<AMSCore::IViewColor>\"})").pointerTypes("IViewColor");
        collectInfoMaps.Info("AMSCore::IViewColor::getRGBHexString").javaText("\n            @Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getRGBHexString();\n            ");
        collectInfoMaps.Info("AMSCore::IView::setUserInterfaceStyle").javaText("@Virtual(true) public native void\nsetUserInterfaceStyle(\n    @Cast({\"AMSCore::UserInterfaceStyle\", \"AMSCore::UserInterfaceStyle\"})\n    byte style\n);");
        collectInfoMaps.Info("AMSCore::IView::addSubview").javaText("@Virtual(true) @NoException(true)\npublic native void addSubview(@Const @SharedPtr @ByRef @Cast({\"\", \"const std::shared_ptr<AMSCore::IView> &\"}) IView subview);");
        collectInfoMaps.Info("AMSCore::IView::removeFromSuperview").javaText("@Virtual(true) @NoException(true)\npublic native void removeFromSuperview();");
        collectInfoMaps.Info("AMSCore::IView::bringSubviewToFront").javaText("@Virtual(true) @NoException(true)\npublic native void bringSubviewToFront(@Const @SharedPtr @ByRef @Cast({\"\", \"const std::shared_ptr<AMSCore::IView> &\"}) IView subview);");
        collectInfoMaps.Info("AMSCore::IView::setBackgroundColor").javaText("@Virtual(true) @NoException(true)\npublic native void setBackgroundColor(@Const @SharedPtr @Cast({\"\", \"std::shared_ptr<AMSCore::IViewColor> &\"}) @ByRef IViewColor color);");
        collectInfoMaps.Info("AMSCore::AndroidView").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidView::AndroidView").annotations("@SharedPtr", "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidView>\")");
        collectInfoMaps.Info("AMSCore::AndroidViewColor").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidViewColor::AndroidViewColor").annotations("@SharedPtr", "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidViewColor>\")");
    }

    private static final void generateViewFactory(CollectInfoMaps collectInfoMaps) {
        collectInfoMaps.Info("AMSCore::AndroidViewFactory").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidViewFactory::AndroidViewFactory").annotations("@SharedPtr", "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidViewFactory>\")");
        collectInfoMaps.Info("AMSCore::IActivityIndicatorView").virtualize();
        collectInfoMaps.Info("AMSCore::IBarButtonItem").virtualize();
        collectInfoMaps.Info("AMSCore::IButton").virtualize();
        collectInfoMaps.Info("AMSCore::IControl").virtualize();
        collectInfoMaps.Info("AMSCore::IErrorView").virtualize();
        collectInfoMaps.Info("AMSCore::ILabel").virtualize();
        collectInfoMaps.Info("AMSCore::IMessageLoadingView").virtualize();
        collectInfoMaps.Info("AMSCore::INavigationBar").virtualize();
        collectInfoMaps.Info("AMSCore::ISandboxedWebView").virtualize();
        collectInfoMaps.Info("AMSCore::ISandboxedWebViewHandler").virtualize();
        collectInfoMaps.Info("AMSCore::INavigationView").virtualize();
        collectInfoMaps.Info("AMSCore::IView").virtualize();
        collectInfoMaps.Info("AMSCore::IViewColor").virtualize();
        collectInfoMaps.Info("AMSCore::IViewFactory").virtualize();
        collectInfoMaps.Info("AMSCore::IWebCameraReaderInfoView").virtualize();
        collectInfoMaps.Info("AMSCore::IWebSnapshotView").virtualize();
        collectInfoMaps.Info("AMSCore::IWebHandler").virtualize();
        collectInfoMaps.Info("AMSCore::IWebView").virtualize();
        collectInfoMaps.Info("AMSCore::IWebContainerView").virtualize();
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IActivityIndicatorView>").annotations("@SharedPtr", "@Cast({\"\", \"std::shared_ptr<AMSCore::IActivityIndicatorView>\"})").pointerTypes("IActivityIndicatorView");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IBarButtonItem>").annotations("@SharedPtr", "@Cast({\"\", \"std::shared_ptr<AMSCore::IBarButtonItem>\"})").pointerTypes("IBarButtonItem");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IButton>").annotations("@SharedPtr", "@Cast({\"\", \"std::shared_ptr<AMSCore::IButton>\"})").pointerTypes("IButton");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IControl>").annotations("@SharedPtr", "@Cast({\"\", \"std::shared_ptr<AMSCore::IControl>\"})").pointerTypes("IControl");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IErrorView>").annotations("@SharedPtr", "@Cast({\"\", \"std::shared_ptr<AMSCore::IErrorView>\"})").pointerTypes("IErrorView");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::ILabel>").annotations("@SharedPtr", "@Cast({\"\", \"std::shared_ptr<AMSCore::ILabel>\"})").pointerTypes("ILabel");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IMessageLoadingView>").annotations("@SharedPtr", "@Cast({\"\", \"std::shared_ptr<AMSCore::IMessageLoadingView>\"})").pointerTypes("IMessageLoadingView");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::INavigationBar>").annotations("@SharedPtr", "@Cast({\"\", \"std::shared_ptr<AMSCore::INavigationBar>\"})").pointerTypes("INavigationBar");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::INavigationView>").annotations("@SharedPtr", "@Cast({\"\", \"std::shared_ptr<AMSCore::INavigationView>\"})").pointerTypes("INavigationView");
        collectInfoMaps.Info("AMSCore::AndroidSandboxedWebHandler").skipDefaults();
        collectInfoMaps.Info("AMSCore::AndroidSandboxedWebHandler::AndroidSandboxedWebHandler").skip();
        collectInfoMaps.Info("AMSCore::AndroidSandboxedWebHandler::getTarget").skip();
        collectInfoMaps.Info("std::weak_ptr<AMSCore::ISandboxedWebHandler>").annotations("@WeakHandle", "@Cast({\"\", \"std::weak_ptr<AMSCore::ISandboxedWebHandler>\"})").pointerTypes("AndroidSandboxedWebHandler");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::ISandboxedWebView>").annotations("@SharedPtr", "@Cast({\"\", \"std::shared_ptr<AMSCore::ISandboxedWebView>\"})").pointerTypes("ISandboxedWebView");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IView>").annotations("@SharedPtr", "@Cast({\"\", \"std::shared_ptr<AMSCore::IView>\"})").pointerTypes("IView");
        collectInfoMaps.Info("AMSCore::AndroidViewEvents").skipDefaults();
        collectInfoMaps.Info("AMSCore::AndroidViewEvents::AndroidViewEvents").skip();
        collectInfoMaps.Info("AMSCore::AndroidViewEvents::getEvents").skip();
        collectInfoMaps.Info("std::weak_ptr<AMSCore::IViewEvents>").annotations("@WeakHandle", "@Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"})").pointerTypes("AndroidViewEvents");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IViewFactory>").annotations("@SharedPtr", "@Cast({\"\", \"std::shared_ptr<AMSCore::IViewFactory>\"})").pointerTypes("IViewFactory");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IWebCameraReaderInfoView>").annotations("@SharedPtr", "@Cast({\"\", \"std::shared_ptr<AMSCore::IWebCameraReaderInfoView>\"})").pointerTypes("IWebCameraReaderInfoView");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IWebSnapshotView>").annotations("@SharedPtr", "@Cast({\"\", \"std::shared_ptr<AMSCore::IWebSnapshotView>\"})").pointerTypes("IWebSnapshotView");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IWebView>").annotations("@SharedPtr", "@Cast({\"\", \"std::shared_ptr<AMSCore::IWebView>\"})").pointerTypes("IWebView");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IWebContainerView>").annotations("@SharedPtr", "@Cast({\"\", \"std::shared_ptr<AMSCore::IWebContainerView>\"})").pointerTypes("IWebContainerView");
        collectInfoMaps.Info("AMSCore::ViewOffset").javaNames("double");
        collectInfoMaps.Info("AMSCore::IBarButtonItem::getTitle").javaText("@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getTitle();");
        collectInfoMaps.Info("AMSCore::IBarButtonItem::setTitle").javaText("@Virtual(true) public native void setTitle(@Const @StdString String title);");
        collectInfoMaps.Info("AMSCore::IButton::getTitle").javaText("@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getTitle();");
        collectInfoMaps.Info("AMSCore::IButton::setTitle").javaText("@Virtual(true) public native void setTitle(@Const @StdString String title);");
        collectInfoMaps.Info("AMSCore::IErrorView::getButtonTitle").javaText("@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getButtonTitle();");
        collectInfoMaps.Info("AMSCore::IErrorView::setButtonTitle").javaText("@Virtual(true) public native void setButtonTitle(@Const @StdString String title);");
        collectInfoMaps.Info("AMSCore::IErrorView::getMessage").javaText("@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getMessage();");
        collectInfoMaps.Info("AMSCore::IErrorView::setMessage").javaText("@Virtual(true) public native void setMessage(@Const @StdString String message);");
        collectInfoMaps.Info("AMSCore::IErrorView::getTitle").javaText("@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getTitle();");
        collectInfoMaps.Info("AMSCore::IErrorView::setTitle").javaText("@Virtual(true) public native void setTitle(@Const @StdString String title);");
        collectInfoMaps.Info("AMSCore::ILabel::getText").javaText("@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getText();");
        collectInfoMaps.Info("AMSCore::ILabel::setText").javaText("@Virtual(true) public native void setText(@Const @StdString String text);");
        collectInfoMaps.Info("AMSCore::ILabel::getTextAlignment").javaText("@Virtual(true) public native @Cast(\"AMSCore::TextAlignment\") int getTextAlignment();");
        collectInfoMaps.Info("AMSCore::ILabel::setTextAlignment").javaText("@Virtual(true) public native void setTextAlignment(@Cast(\"AMSCore::TextAlignment\") int alignment);");
        collectInfoMaps.Info("AMSCore::IMessageLoadingView::getMessage").javaText("@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getMessage();");
        collectInfoMaps.Info("AMSCore::IMessageLoadingView::setMessage").javaText("@Virtual(true) public native void setMessage(@Const @StdString String message);");
        collectInfoMaps.Info("AMSCore::INavigationBar::setBackAction").javaText("@Virtual(true) public native void setBackAction(@ByVal ViewAction action);");
        collectInfoMaps.Info("AMSCore::INavigationBar::getTitle").javaText("@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getTitle();");
        collectInfoMaps.Info("AMSCore::INavigationBar::setTitle").javaText("@Virtual(true) public native void setTitle(@Const @StdString String title);");
        collectInfoMaps.Info("AMSCore::INavigationBar::swapTo").javaText("@Virtual(true) public native void swapTo(@Cast(\"AMSCore::ViewAnimation\") byte animation);");
        collectInfoMaps.Info("AMSCore::ISandboxedWebView::getLogKey").javaText("@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getLogKey();");
        collectInfoMaps.Info("AMSCore::ISandboxedWebView::setLogKey").javaText("@Virtual(true) public native void setLogKey(@Const @StdString String key);");
        collectInfoMaps.Info("AMSCore::ISandboxedWebView::getScheme").javaText("@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getScheme();");
        collectInfoMaps.Info("AMSCore::ISandboxedWebView::setScheme").javaText("@Virtual(true) public native void setScheme(@Const @StdString String scheme);");
        collectInfoMaps.Info("AMSCore::IView::getAccessibilityIdentifier").javaText("\n            @Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String getAccessibilityIdentifier();\n            ");
        collectInfoMaps.Info("AMSCore::IView::setAccessibilityIdentifier").javaText("@Virtual(true) public native void setAccessibilityIdentifier(@Const @StdString String identifier);");
        collectInfoMaps.Info("AMSCore::IView::debugDescription").javaText("@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String debugDescription();");
        collectInfoMaps.Info("AMSCore::IView::getViewHierarchyString").javaText("@Virtual(true) public native @Cast({\"\", \"std::string\"}) @StdString String\ngetViewHierarchyString(@Cast(\"bool\") boolean fromRoot);");
        collectInfoMaps.Info("AMSCore::IViewFactory::makeActivityIndicatorView").javaText("@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IActivityIndicatorView>\"})\npublic native @ByVal IActivityIndicatorView makeActivityIndicatorView();");
        collectInfoMaps.Info("AMSCore::IViewFactory::makeBackBarButtonItem").javaText("@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IBarButtonItem>\"})\npublic native @ByVal IBarButtonItem makeBackBarButtonItem();");
        collectInfoMaps.Info("AMSCore::IViewFactory::makeBarButtonItem").javaText("@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IBarButtonItem>\"})\npublic native @ByVal IBarButtonItem makeBarButtonItem(\n    @SharedPtr @Cast({\"\", \"std::shared_ptr<AMSCore::WebButtonModel>\"}) WebButtonModel button,\n    @SharedPtr @Cast({\"\", \"std::shared_ptr<AMSCore::WebNavigationBarModel>\"}) WebNavigationBarModel navigationBar,\n    @ByVal @Cast({\"\", \"AMSCore::ViewAction\"}) ViewAction action);");
        collectInfoMaps.Info("AMSCore::IViewFactory::makeView").javaText("@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IView>\"})\npublic native @ByVal IView makeView(\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"}) AndroidViewEvents events);");
        collectInfoMaps.Info("AMSCore::IViewFactory::makeErrorView").javaText("@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IErrorView>\"})\npublic native @ByVal IErrorView makeErrorView(\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"}) AndroidViewEvents events,\n    @ByVal com.apple.mediaservices.amskit.bindings.ViewRect frame,\n    @Const @StdString String title);");
        collectInfoMaps.Info("AMSCore::IViewFactory::makeMessageLoadingView").javaText("@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IMessageLoadingView>\"})\npublic native @ByVal IMessageLoadingView makeMessageLoadingView();");
        collectInfoMaps.Info("AMSCore::IViewFactory::makeNavigationBar").javaText("@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::INavigationBar>\"})\npublic native @ByVal INavigationBar makeNavigationBar();");
        collectInfoMaps.Info("AMSCore::IViewFactory::makeNavigationView").javaText("@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::INavigationView>\"})\npublic native @ByVal INavigationView makeNavigationView(\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"}) AndroidViewEvents events);");
        collectInfoMaps.Info("AMSCore::IViewFactory::makeSandboxedWebView").javaText("@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::ISandboxedWebView>\"})\npublic native @ByVal ISandboxedWebView makeSandboxedWebView(\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"}) AndroidViewEvents events,\n    @Const @ByRef com.apple.mediaservices.amskit.bindings.WebAppearance appearance,\n    @Const @StdString String scheme,\n    @Const @ByRef com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl data,\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::ISandboxedWebHandler>\"}) AndroidSandboxedWebHandler handler);");
        collectInfoMaps.Info("AMSCore::IViewFactory::makeWebCameraReaderInfoView").javaText("@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IWebCameraReaderInfoView>\"})\npublic native @ByVal IWebCameraReaderInfoView makeWebCameraReaderInfoView(\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"}) AndroidViewEvents events);");
        collectInfoMaps.Info("AMSCore::IViewFactory::makeWebContainerView").javaText("@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IWebContainerView>\"})\npublic native @ByVal IWebContainerView makeWebContainerView(\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"}) AndroidViewEvents events);");
        collectInfoMaps.Info("AMSCore::IViewFactory::makeWebSnapshotView").javaText("@Virtual(true) @ByVal @NoException(true) @StdMove(\"AMSCore::Task<std::shared_ptr<AMSCore::IWebSnapshotView> >\")\npublic native IWebSnapshotViewTask makeWebSnapshotView(\n    @SharedPtr @Cast({\"\", \"std::shared_ptr<AMSCore::IWebView>\"}) IWebView view);");
        collectInfoMaps.Info("AMSCore::IViewFactory::makeWebView").javaText("@Virtual(true)\n@SharedPtr\n@Cast({\"\", \"std::shared_ptr<AMSCore::IWebView>\"})\npublic native @ByVal IWebView makeWebView(\n    @WeakHandle @Cast({\"\", \"std::weak_ptr<AMSCore::IViewEvents>\"}) AndroidViewEvents events,\n            @Cast({\"AMSCore::WebClientContext*\", \"std::shared_ptr<AMSCore::WebClientContext>\"})\n            @SharedPtr WebClientContext context,\n            @ByVal\n            @Cast({\n                \"\",\n                \"std::span<const AMSCore::JavaScriptView>\"\n            })\n            StringSpan scripts);");
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "std::shared_ptr<AMSCore::IWebSnapshotView>", "IWebSnapshotView", "IWebSnapshotView", "IWebSnapshotView", new StorageType.SharedPointer("AMSCore::IWebSnapshotView"), null, null, true, null, null, null, 1888, null).annotations("@StdMove");
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "std::unique_ptr<AMSCore::IPrivacyBundle>", "com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle", "IPrivacyBundle", "com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle", new StorageType.UniquePointer("AMSCore::IPrivacyBundle"), null, null, true, null, null, null, 1888, null).annotations("@StdMove");
        collectInfoMaps.Info("AMSCore::IActivityIndicatorView").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidActivityIndicatorView").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidActivityIndicatorView::AndroidActivityIndicatorView").annotations("@SharedPtr", "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidActivityIndicatorView>\")");
        collectInfoMaps.Info("AMSCore::IBarButtonItem").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidBarButtonItem").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidBarButtonItem::AndroidBarButtonItem").annotations("@SharedPtr", "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidBarButtonItem>\")");
        collectInfoMaps.Info("AMSCore::IBarButtonItem::getTitle").javaText("@Virtual(true)\n@Cast({\"\", \"std::string\"})\n@StdString\n@ByVal\npublic native  String getTitle();");
        collectInfoMaps.Info("AMSCore::WebButtonModel").pointerTypes("com.apple.mediaservices.amskit.bindings.webcontainers.WebButtonModel").define(false);
        collectInfoMaps.Info("AMSCore::WebButtonModel::make").skip();
        collectInfoMaps.Info("AMSCore::WebButtonModel::getAction").skip();
        collectInfoMaps.Info("AMSCore::WebButtonModel::getActivityIndicator").skip();
        collectInfoMaps.Info("AMSCore::WebButtonModel::getTitle").javaText("@Cast({\"\", \"std::string\"})\n@StdString\n@ByVal\npublic native String getTitle();");
        collectInfoMaps.Info("AMSCore::AndroidErrorView").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidErrorView::AndroidErrorView").annotations("@SharedPtr", "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidErrorView>\")");
        collectInfoMaps.Info("AMSCore::INavigationBar").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidNavigationBar").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidNavigationBar::AndroidNavigationBar").annotations("@SharedPtr", "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidNavigationBar>\")");
        collectInfoMaps.Info("std::vector<std::shared_ptr<AMSCore::IBarButtonItem> >").pointerTypes("IBarButtonItemVector").define();
        collectInfoMaps.Info("AMSCore::NavigationItem::getLeftBarButtonItems").javaText("public native @Const @ByRef IBarButtonItemVector getLeftBarButtonItems();");
        collectInfoMaps.Info("AMSCore::NavigationItem::getRightBarButtonItems").javaText("public native @Const @ByRef IBarButtonItemVector getRightBarButtonItems();");
        collectInfoMaps.Info("AMSCore::NavigationItem::BackgroundStyle").enumerate().annotations("@Cast(\"AMSCore::NavigationItem::BackgroundStyle\")").pointerTypes("byte");
        collectInfoMaps.Info("AMSCore::NavigationItem::LargeTitleDisplayMode").enumerate().annotations("@Cast(\"AMSCore::NavigationItem::LargeTitleDisplayMode\")").pointerTypes("byte");
        collectInfoMaps.Info("AMSCore::ViewAnimation").enumerate().annotations("@Cast(\"AMSCore::ViewAnimation\")").pointerTypes("byte");
        collectInfoMaps.Info("AMSCore::INavigationView::swapTo").javaText("@Virtual(true) public native void swapTo(\n    @SharedPtr @Cast({\"\", \"std::shared_ptr<AMSCore::IView>\"}) @ByVal IView view,\n    @Cast(\"AMSCore::ViewAnimation\") byte animation);");
        collectInfoMaps.Info("AMSCore::INavigationView::setOnDismissedByUser").javaText("@Virtual(true) public native void setOnDismissedByUser(@ByVal ViewAction action);");
        collectInfoMaps.Info("AMSCore::AndroidNavigationView").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidNavigationView::AndroidNavigationView").annotations("@SharedPtr", "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidNavigationView>\")");
        collectInfoMaps.Info("AMSCore::AndroidSandboxedWebView").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidSandboxedWebView::AndroidSandboxedWebView").annotations("@SharedPtr", "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidSandboxedWebView>\")");
        collectInfoMaps.Info("AMSCore::AndroidButton").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidButton::AndroidButton").annotations("@SharedPtr", "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidButton>\")");
        collectInfoMaps.Info("AMSCore::AndroidControl").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidControl::AndroidControl").annotations("@SharedPtr", "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidControl>\")");
        collectInfoMaps.Info("AMSCore::AndroidLabel").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidLabel::AndroidLabel").annotations("@SharedPtr", "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidLabel>\")");
        collectInfoMaps.Info("AMSCore::AndroidMessageLoadingView").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidMessageLoadingView::AndroidMessageLoadingView").annotations("@SharedPtr", "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidMessageLoadingView>\")");
        collectInfoMaps.Info("AMSCore::AndroidWebCameraReaderInfoView").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidWebCameraReaderInfoView::AndroidWebCameraReaderInfoView").annotations("@SharedPtr", "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWebCameraReaderInfoView>\")");
        collectInfoMaps.Info("AMSCore::AndroidWebContainerView").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidWebContainerView::AndroidWebContainerView").annotations("@SharedPtr", "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWebContainerView>\")");
        collectInfoMaps.Info("AMSCore::AndroidWebSnapshotView").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidWebSnapshotView::AndroidWebSnapshotView").annotations("@SharedPtr", "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWebSnapshotView>\")");
    }

    private static final void generateWebActionRegistry(CollectInfoMaps collectInfoMaps) {
        collectInfoMaps.Info("AMSCore::WebActionRegistry").skipDefaults();
        collectInfoMaps.Info("AMSCore::WebActionRegistry::WebActionRegistry").skip();
        collectInfoMaps.Info("AMSCore::IWebActionRunnerHandler::actionDidEncodeNetworkRequest").skip();
        collectInfoMaps.Info("AMSCore::IWebActionRunnerHandler::actionDidFinishPurchaseWithResult").skip();
        collectInfoMaps.Info("AMSCore::IWebActionRunnerHandler::handleOpenURL").skip();
        collectInfoMaps.Info("AMSCore::IWebAction").skip().pointerTypes("com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction");
        collectInfoMaps.Info("AMSCore::WebActionFactory").skip().pointerTypes("com.apple.mediaservices.amskit.bindings.webcontainers.WebActionFactory");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IWebAction>").annotations("@SharedPtr", "@Cast({\"\", \"std::shared_ptr<AMSCore::IWebAction>\"})").pointerTypes("com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction");
        GenerateTasksKt.makeExpectedInfo$default(collectInfoMaps, "std::shared_ptr<AMSCore::IWebAction>", "com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction", "IWebAction", "com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction", null, new StorageType.SharedPointer("AMSCore::IWebAction"), null, null, null, 464, null);
        collectInfoMaps.Info("AMSCore::WebActions::Buy::make").javaText("@Namespace(\"AMSCore::WebActions::Buy\")\n@ByVal\n@Name(\"make\")\npublic static native ExpectedIWebAction makeBuyAction(\n    @Const @ByRef com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl data,\n    @Cast({\"\", \"std::shared_ptr<AMSCore::WebClientContext>\"})\n    @SharedPtr @ByVal WebClientContext context);");
    }

    private static final void generateWebAppearance(CollectInfoMaps collectInfoMaps) {
        collectInfoMaps.Info("AMSCore::WebAppearance").pointerTypes("com.apple.mediaservices.amskit.bindings.WebAppearance").define(false);
        collectInfoMaps.Info("ViewFactory.hpp").linePatterns(".*class WebAppearance.*").skip();
        collectInfoMaps.Info("ViewFactory.hpp").linePatterns(".*class WebClientContext.*").skip();
    }

    private static final void generateWebClientContext(CollectInfoMaps collectInfoMaps) {
        collectInfoMaps.Info("std::enable_shared_from_this<AMSCore::WebClientContext>").pointerTypes("Pointer");
        collectInfoMaps.Info("std::enable_shared_from_this<WebClientContext>").pointerTypes("Pointer");
        collectInfoMaps.Info("AMSCore::WebClientContext::make").skip();
        collectInfoMaps.Info("AMSCore::WebClientContext::getViewFactory").skip();
        collectInfoMaps.Info("AMSCore::WebClientContext::getAccountFromDSID").skip();
        collectInfoMaps.Info("AMSCore::WebClientContext::getAccountIdentityFromJSAccount").skip();
        collectInfoMaps.Info("AMSCore::WebClientContext::getActionHandler").skip();
        collectInfoMaps.Info("AMSCore::WebClientContext::getBagService").javaText("public native @ByVal @NoException(true)\ncom.apple.mediaservices.amskit.bindings.BagService getBagService();");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::WebClientContext>").pointerTypes("WebClientContext").annotations("@SharedPtr");
    }

    public static final void generateWebContainers(CollectInfoMaps collectInfoMaps) {
        C19981l.m26525g(collectInfoMaps, "<this>");
        collectInfoMaps.Info("AMSCore::ViewController::getNavigationController").skip();
        collectInfoMaps.Info("AMSCore::ViewController::getNavigationIndex").skip();
        collectInfoMaps.Info("AMSCore::ViewController::ViewHierarchyPrintFlag").skip();
        collectInfoMaps.Info("AMSCore::ViewController::getViewHierarchy").skip();
        collectInfoMaps.Info("AMSCore::WebContainerPresentationType").skip();
        collectInfoMaps.Info("AMSCore::WebContainerViewController").skip();
        collectInfoMaps.Info("AMSCore::IWebPagePresenter::willPresentPageModel").skip();
        collectInfoMaps.Info("AMSCore::WebPageViewController::willPresentPageModel").skip();
        collectInfoMaps.Info("AMSCore::WebViewController::getHandler").skip();
        collectInfoMaps.Info("std::shared_ptr<AMSCore::WebViewController>").annotations("@SharedPtr").pointerTypes("WebViewController");
        collectInfoMaps.Info("AMSCore::WebViewController::loadRequest").skip();
        collectInfoMaps.Info("std::function<void()>").pointerTypes("Pointer");
        collectInfoMaps.Info("std::enable_shared_from_this<ViewController>").pointerTypes("Pointer");
        collectInfoMaps.Info("std::enable_shared_from_this<WebViewController>").pointerTypes("Pointer");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::NavigationItem>").annotations("@SharedPtr").pointerTypes("NavigationItem");
        collectInfoMaps.Info("AMSCore::WebJSAccountParameters::auto").pointerTypes("BytePointer");
        collectInfoMaps.Info("AMSCore::AndroidWebActionRegistry").purify();
        collectInfoMaps.Info("AMSCore::AndroidWebActionRegistry::AndroidWebActionFactory").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidWebActionRegistry::AndroidWebActionFactory::operator ()").javaText("@Virtual(true) @ByVal @Name(\"operator ()\") @StdMove\npublic native AMSAnyImplTask apply(\n    @ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl arg0,\n    @Cast({\"\", \"std::shared_ptr<AMSCore::WebClientContext>\"}) @SharedPtr @ByVal WebClientContext arg1);");
        collectInfoMaps.Info("std::span<const JavaScriptView>").pointerTypes("StringSpan");
        collectInfoMaps.Info("std::byte").annotations("@Cast({\"std::byte\", \"std::byte\"})");
        collectInfoMaps.Info("AMSCore::ViewRectEdges").enumerate().annotations("@Cast(\"AMSCore::ViewRectEdges\")").pointerTypes("byte");
        generateWebHandler(collectInfoMaps);
        generateViewFactory(collectInfoMaps);
        generateView(collectInfoMaps);
        generateWebView(collectInfoMaps);
        generateWebActionRegistry(collectInfoMaps);
        generateWebClientContext(collectInfoMaps);
        generateJSAccountOption(collectInfoMaps);
        generateWebJSDataProvider(collectInfoMaps);
        generateWebAppearance(collectInfoMaps);
        generateIWindow(collectInfoMaps);
        generateNavigationController(collectInfoMaps);
    }

    private static final void generateWebHandler(CollectInfoMaps collectInfoMaps) {
        collectInfoMaps.Info("AMSCore::WebActions::OpenURL::make").skip();
        collectInfoMaps.Info("AMSCore::AndroidWebHandler::AndroidWebHandler").annotations("@SharedPtr", "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aIWebHandler>\")");
        collectInfoMaps.Info("std::weak_ptr<AMSCore::IWebHandler>").annotations("@WeakPtr").pointerTypes("IWebHandler");
        collectInfoMaps.Info("AMSCore::IWebHandler::getLocalizedString").javaText("\n            @Virtual(true)\n            public\n            native\n            @Cast({\"\", \"std::string\"}) @StdString String getLocalizedString(\n                @Cast({\"\", \"const std::string &\"}) @StdString String identifier\n            );\n            ");
        collectInfoMaps.Info("AMSCore::IWebHandler::presentPrivacySplash").javaText("@Virtual(true) @ByVal @NoException(true) @StdMove(\"AMSCore::Task<std::unique_ptr<AMSCore::IPrivacyBundle> >\")\npublic native IPrivacyBundleTask presentPrivacySplash(\n    @Cast({\"\", \"std::string\"}) @StdString String privacyIdentifier\n);");
    }

    private static final void generateWebJSDataProvider(CollectInfoMaps collectInfoMaps) {
        collectInfoMaps.Info("AMSCore::WebJSDataProvider").skipDefaults();
        collectInfoMaps.Info("AMSCore::WebJSDataProvider::WebJSDataProvider").skip();
        collectInfoMaps.Info("AMSCore::WebJSDataProvider::getProperties").skip();
        collectInfoMaps.Info("AMSCore::WebJSDataProvider::getWebView").skip();
        collectInfoMaps.Info("AMSCore::WebJSDataProvider::makeWebView").skip();
        collectInfoMaps.Info("AMSCore::WebJSDataProvider::loadPageRenderData").skip();
        collectInfoMaps.Info("AMSCore::WebJSDataProvider::loadPageModelWithInfo").skip();
        collectInfoMaps.Info("AMSCore::WebJSDataProvider::runJSRequest").skip();
    }

    private static final void generateWebView(CollectInfoMaps collectInfoMaps) {
        collectInfoMaps.Info("std::shared_ptr<AMSCore::HTTPRequest>").annotations("@SharedPtr", "@Cast({\"\", \"std::shared_ptr<AMSCore::HTTPRequest>\"})", "@ByPtr").pointerTypes("HTTPRequest");
        collectInfoMaps.Info("AMSCore::IWebView::Task<>").annotations("@StdMove(\"AMSCore::Task<>\")").pointerTypes("UnitTask");
        collectInfoMaps.Info("AMSCore::IWebView::Task<Any>").annotations("@StdMove(\"AMSCore::Task<AMSCore::Any>\")").pointerTypes("AMSAnyImplTask");
        collectInfoMaps.Info("AMSCore::IWebView::Task<std::shared_ptr<AMSCore::WebJSResponse> >").annotations("@StdMove(\"AMSCore::Task<std::shared_ptr<AMSCore::WebJSResponse> >\")").pointerTypes("WebJSResponseTask");
        collectInfoMaps.Info("AMSCore::IWebHandler::Task<AMSCore::Any>").annotations("@StdMove(\"AMSCore::Task<AMSCore::Any>\")").pointerTypes("AMSAnyImplTask");
        collectInfoMaps.Info("AMSCore::IWebHandler::Task<AMSCore::AuthenticateResult>").annotations("@StdMove(\"AMSCore::Task<AMSCore::AuthenticateResult>\")").pointerTypes("AuthenticateResultTask");
        collectInfoMaps.Info("AMSCore::IWebHandler::Task<AMSCore::DialogResult>").annotations("@StdMove(\"AMSCore::Task<AMSCore::DialogResult>\")").pointerTypes("DialogResultTask");
        collectInfoMaps.Info("AMSCore::IWebHandler::Task<std::unique_ptr<AMSCore::IPrivacyBundle> >").annotations("@StdMove(\"AMSCore::Task<std::unique_ptr<AMSCore::IPrivacyBundle> >\")").pointerTypes("IPrivacyBundleTask");
        collectInfoMaps.Info("AMSCore::IWebView::callAsyncJavaScript").javaText("\n            @Virtual(true)\n            @ByVal\n            @NoException(true)\n            @StdMove(\"AMSCore::Task<>\")\n            public\n            native\n            UnitTask callAsyncJavaScript(\n                @Cast({\"\", \"std::string\"})\n                @ByVal @StdString String function,\n                @ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl arguments\n            );\n            ");
        collectInfoMaps.Info("AMSCore::IWebView::evaluateJavaScript").javaText("\n            @Virtual(true)\n            @ByVal\n            @NoException(true)\n            @StdMove(\"AMSCore::Task<AMSCore::Any>\")\n            public\n            native\n            AMSAnyImplTask evaluateJavaScript(\n                @Cast({\"\", \"std::string\"})\n                @ByVal @StdString String function\n            );\n            ");
        collectInfoMaps.Info("AMSCore::IWebView::getTintColor").javaText("@Virtual(true) public native\n@ByVal\n@StdMove(\"AMSCore::Task<std::string>\")\n@Cast({\"\", \"AMSCore::Task<std::string>\"})\nStringTask getTintColor();");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IWindow>").annotations("@SharedPtr", "@Cast({\"\", \"std::shared_ptr<AMSCore::IWindow>\"})").pointerTypes("IWindow");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::WebJSResponse>").pointerTypes("WebJSResponse").annotations("SharedPtr(\"AMSCore::WebJSResponse\")", "@Cast(\"AMSCore::WebJSResponse*\")");
        collectInfoMaps.Info("std::shared_ptr<const AMSCore::WebJSRequest>").pointerTypes("WebJSRequest").annotations("@SharedPtr(\"const AMSCore::WebJSRequest\")", "@Cast({\"\", \"std::shared_ptr<const AMSCore::WebJSRequest>\"})");
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "std::shared_ptr<AMSCore::WebJSResponse>", "WebJSResponse", "WebJSResponse", "WebJSResponse", new StorageType.SharedPointer("AMSCore::WebJSResponse"), null, null, true, null, null, null, 1888, null).annotations("@StdMove");
        collectInfoMaps.Info("AMSCore::AndroidWebView").virtualize();
        collectInfoMaps.Info("AMSCore::AndroidWebView::AndroidWebView").annotations("@SharedPtr", "@Name(\"makeSPtrForVirtualJavaCPPClass<JavaCPP_AMSCore_0003a_0003aAndroidWebView>\")");
        collectInfoMaps.Info("std::shared_ptr<AMSCore::IView>").annotations("@SharedPtr").pointerTypes("IView");
        collectInfoMaps.Info("AMSCore::AndroidViewUtils");
        collectInfoMaps.Info("AMSCore::IWebView::getJVMView").skip();
        collectInfoMaps.Info("AMSCore::IWebView::getJVMView").cppTypes(new String[0]).annotations(new String[0]);
        collectInfoMaps.Info("AMSCore::AndroidView::Wrapper", "Wrapper").annotations("@StdMove").pointerTypes("com.apple.mediaservices.amskit.bindings.AndroidViewUtils.Wrapper");
        GenerateTasksKt.makeTaskAndExpectedInfo$default(collectInfoMaps, "std::shared_ptr<AMSCore::IView>", "IView", "IView", "IView", new StorageType.SharedPointer("AMSCore::IView"), null, null, true, null, null, null, 1888, null).annotations("@StdMove");
    }
}
