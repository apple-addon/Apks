.class public Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;
.super Lcom/apple/mediaservices/amskit/bindings/ViewController;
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
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ViewController;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static native asIWebPagePresenter(Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;)Lcom/apple/mediaservices/amskit/bindings/IWebPagePresenter;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "static_cast<AMSCore::IWebPagePresenter*>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    .end annotation
.end method

.method public static native make(Lcom/apple/mediaservices/amskit/bindings/WebClientContext;)Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/WebClientContext;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method


# virtual methods
.method public asIWebPagePresenter()Lcom/apple/mediaservices/amskit/bindings/IWebPagePresenter;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;->asIWebPagePresenter(Lcom/apple/mediaservices/amskit/bindings/WebPageViewController;)Lcom/apple/mediaservices/amskit/bindings/IWebPagePresenter;

    move-result-object p0

    return-object p0
.end method

.method public native getWebView()Lcom/apple/mediaservices/amskit/bindings/IWebView;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "",
            "std::shared_ptr<AMSCore::IWebView>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native loadRequest(Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;)Lcom/apple/mediaservices/amskit/bindings/UnitTask;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/HTTPRequest;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByPtr;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<AMSCore::HTTPRequest>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
    .end annotation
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

.method public native viewWillAppear(Z)V
    .param p1    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
.end method
