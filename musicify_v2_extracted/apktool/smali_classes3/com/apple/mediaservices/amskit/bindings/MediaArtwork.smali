.class public Lcom/apple/mediaservices/amskit/bindings/MediaArtwork;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$Size;,
        Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$Formats;,
        Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$CropStyles;,
        Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$ColorKinds;,
        Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$Color;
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

.method public static native make(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)Lcom/apple/mediaservices/amskit/bindings/ExpectedMediaArtwork;
    .param p0    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method


# virtual methods
.method public native getColor(Lcom/apple/mediaservices/amskit/bindings/StringView;)Lcom/apple/mediaservices/amskit/bindings/ExpectedMediaArtworkColor;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/StringView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::MediaArtwork::ColorKind*"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public native getMap()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getSize()Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$Size;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
    .end annotation
.end method

.method public native getURL(Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$Size;Lcom/apple/mediaservices/amskit/bindings/StringView;Lcom/apple/mediaservices/amskit/bindings/StringView;B)Lcom/apple/mediaservices/amskit/bindings/ExpectedAMSURL;
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/MediaArtwork$Size;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/StringView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::MediaArtwork::CropStyle*"
            }
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/bindings/StringView;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::MediaArtwork::Format*"
            }
        .end annotation
    .end param
    .param p4    # B
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "AMSCore::MediaArtwork::Quality"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method
