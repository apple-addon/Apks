.class public Lcom/apple/mediaservices/amskit/bindings/NavigationItem;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/NavigationItem$LargeTitleDisplayMode;,
        Lcom/apple/mediaservices/amskit/bindings/NavigationItem$BackgroundStyle;
    }
.end annotation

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
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static native make()Lcom/apple/mediaservices/amskit/bindings/NavigationItem;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method


# virtual methods
.method public native getBackAction()Lcom/apple/mediaservices/amskit/bindings/ViewAction;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getBackBarButtonItem()Lcom/apple/mediaservices/amskit/bindings/IBarButtonItem;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "",
            "std::shared_ptr<AMSCore::IBarButtonItem>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
    .end annotation
.end method

.method public native getBackgroundStyle()B
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "AMSCore::NavigationItem::BackgroundStyle"
        }
    .end annotation
.end method

.method public native getDismissAction()Lcom/apple/mediaservices/amskit/bindings/ViewAction;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getHidesBackButton()Z
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "bool"
        }
    .end annotation
.end method

.method public native getLargeTitleDisplayMode()B
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "AMSCore::NavigationItem::LargeTitleDisplayMode"
        }
    .end annotation
.end method

.method public native getLeftBarButtonItems()Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getRightBarButtonItems()Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getTitle()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native setBackAction(Lcom/apple/mediaservices/amskit/bindings/ViewAction;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/ViewAction;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public native setBackBarButtonItem(Lcom/apple/mediaservices/amskit/bindings/IBarButtonItem;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IBarButtonItem;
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
    .end param
.end method

.method public native setBackgroundStyle(B)V
    .param p1    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::NavigationItem::BackgroundStyle"
            }
        .end annotation
    .end param
.end method

.method public native setDismissHandler(Lcom/apple/mediaservices/amskit/bindings/ViewAction;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/ViewAction;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public native setHidesBackButton(Z)V
    .param p1    # Z
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "bool"
            }
        .end annotation
    .end param
.end method

.method public native setLargeTitleDisplayMode(B)V
    .param p1    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::NavigationItem::LargeTitleDisplayMode"
            }
        .end annotation
    .end param
.end method

.method public native setLeftBarButtonItems(Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public native setRightBarButtonItems(Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/IBarButtonItemVector;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method

.method public native setTitle(Ljava/lang/String;)V
    .param p1    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method public native setTitle(Lorg/bytedeco/javacpp/BytePointer;)V
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method
