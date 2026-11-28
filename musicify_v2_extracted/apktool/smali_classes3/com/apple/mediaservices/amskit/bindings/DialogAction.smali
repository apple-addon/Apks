.class public Lcom/apple/mediaservices/amskit/bindings/DialogAction;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/DialogAction$DeepLink;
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


# static fields
.field public static final cancel:B = 0x0t

.field public static final destructive:B = 0x1t

.field public static final normal:B = 0x2t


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

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/StringView;BLjava/lang/String;)V
    .locals 1
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/StringView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::DialogAction::Style"
            }
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/DialogAction;->allocate(Lcom/apple/mediaservices/amskit/bindings/StringView;BLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/StringView;BLorg/bytedeco/javacpp/BytePointer;)V
    .locals 1
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/StringView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::DialogAction::Style"
            }
        .end annotation
    .end param
    .param p3    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/DialogAction;->allocate(Lcom/apple/mediaservices/amskit/bindings/StringView;BLorg/bytedeco/javacpp/BytePointer;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/StringView;Ljava/lang/String;)V
    .locals 1
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/StringView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/DialogAction;->allocate(Lcom/apple/mediaservices/amskit/bindings/StringView;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/StringView;Lorg/bytedeco/javacpp/BytePointer;)V
    .locals 1
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/StringView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    invoke-direct {p0, p1, p2}, Lcom/apple/mediaservices/amskit/bindings/DialogAction;->allocate(Lcom/apple/mediaservices/amskit/bindings/StringView;Lorg/bytedeco/javacpp/BytePointer;)V

    return-void
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/bindings/StringView;BLjava/lang/String;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/StringView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::DialogAction::Style"
            }
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/bindings/StringView;BLorg/bytedeco/javacpp/BytePointer;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/StringView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::DialogAction::Style"
            }
        .end annotation
    .end param
    .param p3    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/bindings/StringView;Ljava/lang/String;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/StringView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method private native allocate(Lcom/apple/mediaservices/amskit/bindings/StringView;Lorg/bytedeco/javacpp/BytePointer;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/StringView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method


# virtual methods
.method public native getDeepLink()Lcom/apple/mediaservices/amskit/bindings/DeepLinkOptional;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getIdentifier()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native getStyle()B
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "AMSCore::DialogAction::Style"
        }
    .end annotation
.end method

.method public native getTargetId()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native getTitle()Lorg/bytedeco/javacpp/BytePointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public native getUserInfo()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation
.end method

.method public native setDeepLink(Lcom/apple/mediaservices/amskit/bindings/DeepLinkOptional;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/DeepLinkOptional;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
.end method
