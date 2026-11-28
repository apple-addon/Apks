.class public final Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "BagProfile"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0006\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\u0008\u0006\u0010\u0007R\u0011\u0010\u0008\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\u0008\t\u0010\u0007\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "name",
        "",
        "getName",
        "()Ljava/lang/String;",
        "version",
        "getVersion",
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


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;->Companion:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final synthetic access$first(Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;->first(Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$second(Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;->second(Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final native first(Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;)Ljava/lang/String;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;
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
.end method

.method private static final native second(Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;)Ljava/lang/String;
    .param p0    # Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;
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
.end method


# virtual methods
.method public final getName()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;->Companion:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile$Companion;

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile$Companion;->access$first(Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile$Companion;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final getVersion()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;->Companion:Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile$Companion;

    .line 2
    .line 3
    invoke-static {v0, p0}, Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile$Companion;->access$second(Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile$Companion;Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
