.class public final Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;,
        Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u0000 \u00082\u00020\u0001:\u0002\u0007\u0008B\u0013\u0012\n\u0008\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\t\u0010\u0005\u001a\u00020\u0006H\u0087 \u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "p",
        "<init>",
        "(Lorg/bytedeco/javacpp/Pointer;)V",
        "getJVMView",
        "Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;",
        "Wrapper",
        "Companion",
        "AMSKit_fullRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Properties;
    inherit = {
        Lcom/apple/mediaservices/amskit/bindings/NativeLibraryConfig;
    }
.end annotation


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils;->Companion:Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 1
    invoke-direct {p0, v0, v1, v0}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils;-><init>(Lorg/bytedeco/javacpp/Pointer;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method public synthetic constructor <init>(Lorg/bytedeco/javacpp/Pointer;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 3
    :cond_0
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method public static final synthetic access$getView(Lcom/apple/mediaservices/amskit/bindings/IView;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils;->getView(Lcom/apple/mediaservices/amskit/bindings/IView;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getView(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)Ljava/lang/Object;
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils;->getView(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getView(Lcom/apple/mediaservices/amskit/bindings/IWindow;)Ljava/lang/Object;
    .locals 0

    .line 3
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils;->getView(Lcom/apple/mediaservices/amskit/bindings/IWindow;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getView(Lcom/apple/mediaservices/amskit/bindings/IWindowScene;)Ljava/lang/Object;
    .locals 0

    .line 4
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils;->getView(Lcom/apple/mediaservices/amskit/bindings/IWindowScene;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private static final native getView(Lcom/apple/mediaservices/amskit/bindings/IView;)Ljava/lang/Object;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/IView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
        withEnv = true
    .end annotation
.end method

.method private static final native getView(Lcom/apple/mediaservices/amskit/bindings/IViewColor;)Ljava/lang/Object;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/IViewColor;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
        withEnv = true
    .end annotation
.end method

.method private static final native getView(Lcom/apple/mediaservices/amskit/bindings/IWindow;)Ljava/lang/Object;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/IWindow;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
        withEnv = true
    .end annotation
.end method

.method private static final native getView(Lcom/apple/mediaservices/amskit/bindings/IWindowScene;)Ljava/lang/Object;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/IWindowScene;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/SharedPtr;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
        withEnv = true
    .end annotation
.end method


# virtual methods
.method public final native getJVMView()Lcom/apple/mediaservices/amskit/bindings/AndroidViewUtils$Wrapper;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "AMSCore::AndroidView"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdMove;
        value = "AMSCore::AndroidViewUtils::Wrapper"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Virtual;
        value = true
    .end annotation
.end method
