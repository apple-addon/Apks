.class public Lcom/apple/mediaservices/amskit/bindings/ViewController;
.super Lcom/apple/mediaservices/amskit/bindings/IViewEvents;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/NoOffset;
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
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/IViewEvents;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public native addChildViewController(Lcom/apple/mediaservices/amskit/bindings/ViewController;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/ViewController;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
.end method

.method public native didMoveToParentViewController(Lcom/apple/mediaservices/amskit/bindings/ViewController;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/ViewController;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
.end method

.method public native dismissViewController(Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;
    .param p1    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
    .end annotation
.end method

.method public native dismissViewController(ZZ)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;
    .param p1    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
    .param p2    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
    .end annotation
.end method

.method public native getBackgroundColor()Lcom/apple/mediaservices/amskit/bindings/IViewColor;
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
.end method

.method public native getIsMovingFromParentViewController()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation
.end method

.method public native getIsMovingToParentViewController()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation
.end method

.method public native getModalPresentationStyle()B
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "AMSCore::WebModalPresentationStyle"
        }
    .end annotation
.end method

.method public native getModalTransitionStyle()B
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "AMSCore::WebModalTransitionStyle"
        }
    .end annotation
.end method

.method public native getNavigationItem()Lcom/apple/mediaservices/amskit/bindings/NavigationItem;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native getNavigationItemViewController()Lcom/apple/mediaservices/amskit/bindings/ViewController;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native getParentViewController()Lcom/apple/mediaservices/amskit/bindings/ViewController;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native getPresentedViewController()Lcom/apple/mediaservices/amskit/bindings/ViewController;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native getRootViewController()Lcom/apple/mediaservices/amskit/bindings/ViewController;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native getToolbarItems()Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getView()Lcom/apple/mediaservices/amskit/bindings/IView;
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
.end method

.method public native getViewFactory()Lcom/apple/mediaservices/amskit/bindings/IViewFactory;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "",
            "std::shared_ptr<AMSCore::IViewFactory>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native hasDescendantViewController(Lcom/apple/mediaservices/amskit/bindings/ViewController;)Z
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/ViewController;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation
.end method

.method public native presentViewController(Lcom/apple/mediaservices/amskit/bindings/ViewController;Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/ViewController;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p2    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
    .end annotation
.end method

.method public native print(Lorg/bytedeco/javacpp/Pointer;)Lorg/bytedeco/javacpp/Pointer;
    .param p1    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "std::ostream*"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "std::ostream*"
        }
    .end annotation
.end method

.method public native removeFromParentViewController()V
.end method

.method public native setBackgroundColor(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IViewColor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<AMSCore::IViewColor>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
.end method

.method public native setChildViewController(Lcom/apple/mediaservices/amskit/bindings/ViewController;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/ViewController;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
.end method

.method public native setIsMovingFromParentViewController(Z)V
    .param p1    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
.end method

.method public native setIsMovingToParentViewController(Z)V
    .param p1    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
.end method

.method public native setModalPresentationStyle(B)V
    .param p1    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::WebModalPresentationStyle"
            }
        .end annotation
    .end param
.end method

.method public native setModalTransitionStyle(B)V
    .param p1    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::WebModalTransitionStyle"
            }
        .end annotation
    .end param
.end method

.method public native setToolbarHidden(ZZ)V
    .param p1    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
    .param p2    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
.end method

.method public native setToolbarItems(Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public native setToolbarItems(Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;Z)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
.end method

.method public native setWindowSize(Lcom/apple/mediaservices/amskit/bindings/ViewSize;Z)Lcom/apple/mediaservices/amskit/bindings/UnitGuaranteedTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/ViewSize;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
    .end annotation
.end method

.method public native unsetChildViewController(Lcom/apple/mediaservices/amskit/bindings/ViewController;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/ViewController;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
.end method

.method public native viewDidAppear(Z)V
    .param p1    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
.end method

.method public native viewDidDisappear(Z)V
    .param p1    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
.end method

.method public native viewDidLoad()V
.end method

.method public native viewSafeAreaInsetsDidChange()V
.end method

.method public native viewWillAppear(Z)V
    .param p1    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
.end method

.method public native viewWillDisappear(Z)V
    .param p1    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
.end method

.method public native willMoveToParentViewController(Lcom/apple/mediaservices/amskit/bindings/ViewController;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/ViewController;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
.end method
