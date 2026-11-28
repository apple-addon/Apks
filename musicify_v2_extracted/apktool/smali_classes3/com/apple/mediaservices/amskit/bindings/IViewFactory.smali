.class public Lcom/apple/mediaservices/amskit/bindings/IViewFactory;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    inherit = {
        Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;
    }
.end annotation


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Loader;->load()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public native makeActivityIndicatorView()Lcom/apple/mediaservices/amskit/bindings/IActivityIndicatorView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "",
            "std::shared_ptr<AMSCore::IActivityIndicatorView>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native makeBackBarButtonItem()Lcom/apple/mediaservices/amskit/bindings/IBarButtonItem;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "",
            "std::shared_ptr<AMSCore::IBarButtonItem>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native makeBarButtonItem(Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;Lcom/apple/mediaservices/amskit/bindings/WebNavigationBarModel;Lcom/apple/mediaservices/amskit/bindings/ViewAction;)Lcom/apple/mediaservices/amskit/bindings/IBarButtonItem;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/WebButtonModel;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<AMSCore::WebButtonModel>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/WebNavigationBarModel;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<AMSCore::WebNavigationBarModel>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/ViewAction;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "AMSCore::ViewAction"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "",
            "std::shared_ptr<AMSCore::IBarButtonItem>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native makeColorFromName(I)Lcom/apple/mediaservices/amskit/bindings/IViewColor;
    .param p1    # I
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::ColorName"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "",
            "std::shared_ptr<AMSCore::IViewColor>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native makeColorFromRGBA(BBBB)Lcom/apple/mediaservices/amskit/bindings/IViewColor;
    .param p1    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::byte",
                "std::byte"
            }
        .end annotation
    .end param
    .param p2    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::byte",
                "std::byte"
            }
        .end annotation
    .end param
    .param p3    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::byte",
                "std::byte"
            }
        .end annotation
    .end param
    .param p4    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::byte",
                "std::byte"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "",
            "std::shared_ptr<AMSCore::IViewColor>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native makeErrorView(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;Lcom/apple/mediaservices/amskit/bindings/ViewRect;Ljava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/IErrorView;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/WeakHandle;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::weak_ptr<AMSCore::IViewEvents>"
            }
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/ViewRect;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "",
            "std::shared_ptr<AMSCore::IErrorView>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native makeMessageLoadingView()Lcom/apple/mediaservices/amskit/bindings/IMessageLoadingView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "",
            "std::shared_ptr<AMSCore::IMessageLoadingView>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native makeNavigationBar()Lcom/apple/mediaservices/amskit/bindings/INavigationBar;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "",
            "std::shared_ptr<AMSCore::INavigationBar>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native makeNavigationView(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;)Lcom/apple/mediaservices/amskit/bindings/INavigationView;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/WeakHandle;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::weak_ptr<AMSCore::IViewEvents>"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "",
            "std::shared_ptr<AMSCore::INavigationView>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native makeSandboxedWebView(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;Lcom/apple/mediaservices/amskit/bindings/WebAppearance;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;)Lcom/apple/mediaservices/amskit/bindings/ISandboxedWebView;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/WeakHandle;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::weak_ptr<AMSCore::IViewEvents>"
            }
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/WebAppearance;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
    .param p4    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p5    # Lcom/apple/mediaservices/amskit/bindings/AndroidSandboxedWebHandler;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/WeakHandle;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::weak_ptr<AMSCore::ISandboxedWebHandler>"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "",
            "std::shared_ptr<AMSCore::ISandboxedWebView>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native makeView(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;)Lcom/apple/mediaservices/amskit/bindings/IView;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/WeakHandle;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::weak_ptr<AMSCore::IViewEvents>"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "",
            "std::shared_ptr<AMSCore::IView>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native makeWebCameraReaderInfoView(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;)Lcom/apple/mediaservices/amskit/bindings/IWebCameraReaderInfoView;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/WeakHandle;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::weak_ptr<AMSCore::IViewEvents>"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "",
            "std::shared_ptr<AMSCore::IWebCameraReaderInfoView>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native makeWebContainerView(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;)Lcom/apple/mediaservices/amskit/bindings/IWebContainerView;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/WeakHandle;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::weak_ptr<AMSCore::IViewEvents>"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "",
            "std::shared_ptr<AMSCore::IWebContainerView>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native makeWebSnapshotView(Lcom/apple/mediaservices/amskit/bindings/IWebView;)Lcom/apple/mediaservices/amskit/bindings/IWebSnapshotViewTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IWebView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<AMSCore::IWebView>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
        value = true
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
        value = "AMSCore::Task<std::shared_ptr<AMSCore::IWebSnapshotView> >"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method

.method public native makeWebView(Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;Lcom/apple/mediaservices/amskit/bindings/WebClientContext;Lcom/apple/mediaservices/amskit/bindings/StringSpan;)Lcom/apple/mediaservices/amskit/bindings/IWebView;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/AndroidViewEvents;
        .annotation runtime Lcom/apple/mediaservices/amskit/bindings/WeakHandle;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::weak_ptr<AMSCore::IViewEvents>"
            }
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/WebClientContext;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::WebClientContext*",
                "std::shared_ptr<AMSCore::WebClientContext>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/StringSpan;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::span<const AMSCore::JavaScriptView>"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "",
            "std::shared_ptr<AMSCore::IWebView>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method
