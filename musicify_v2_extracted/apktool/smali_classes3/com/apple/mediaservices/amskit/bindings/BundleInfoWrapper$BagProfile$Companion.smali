.class public final Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u0007H\u0083 J\u0013\u0010\u0008\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u0007H\u0083 \u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile$Companion;",
        "",
        "<init>",
        "()V",
        "first",
        "",
        "bagProfile",
        "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;",
        "second",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile$Companion;-><init>()V

    return-void
.end method

.method public static final synthetic access$first(Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile$Companion;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile$Companion;->first(Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$second(Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile$Companion;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile$Companion;->second(Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final first(Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;)Ljava/lang/String;
    .locals 0
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "get<0>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::std"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;->access$first(Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final second(Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;)Ljava/lang/String;
    .locals 0
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "get<1>"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::std"
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;->access$second(Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
