.class public Lcom/apple/mediaservices/amskit/bindings/WebAppearance;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "AMSCore::WebAppearance"
    }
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

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/IViewColor;Lcom/apple/mediaservices/amskit/bindings/IViewFactory;)V
    .locals 1
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IViewColor;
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
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/IViewFactory;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<AMSCore::IViewFactory>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/WebAppearance;->allocate(Lcom/apple/mediaservices/amskit/bindings/IViewColor;Lcom/apple/mediaservices/amskit/bindings/IViewFactory;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/IViewColor;Lcom/apple/mediaservices/amskit/bindings/IViewFactory;Z)V
    .locals 1
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IViewColor;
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
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/IViewFactory;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<AMSCore::IViewFactory>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p3    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/WebAppearance;->allocate(Lcom/apple/mediaservices/amskit/bindings/IViewColor;Lcom/apple/mediaservices/amskit/bindings/IViewFactory;Z)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/bindings/IViewColor;Lcom/apple/mediaservices/amskit/bindings/IViewFactory;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IViewColor;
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
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/IViewFactory;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<AMSCore::IViewFactory>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/bindings/IViewColor;Lcom/apple/mediaservices/amskit/bindings/IViewFactory;Z)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IViewColor;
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
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/IViewFactory;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<AMSCore::IViewFactory>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .param p3    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
.end method

.method public static native makeDefault(Lcom/apple/mediaservices/amskit/bindings/IViewFactory;)Lcom/apple/mediaservices/amskit/bindings/WebAppearance;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/IViewFactory;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<AMSCore::IViewFactory>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static native makeTableView(Lcom/apple/mediaservices/amskit/bindings/IViewFactory;)Lcom/apple/mediaservices/amskit/bindings/WebAppearance;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/IViewFactory;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "",
                "std::shared_ptr<AMSCore::IViewFactory>"
            }
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method


# virtual methods
.method public native getBackgroundColor()Lcom/apple/mediaservices/amskit/bindings/IViewColor;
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
.end method

.method public native getClientHandlesDismissability()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation
.end method

.method public native setBackgroundColor(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IViewColor;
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
    .end param
.end method

.method public native setClientHandlesDismissability(Z)V
    .param p1    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
.end method

.method public native updateBackgroundColor(Lcom/apple/mediaservices/amskit/bindings/StringView;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/StringView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method
