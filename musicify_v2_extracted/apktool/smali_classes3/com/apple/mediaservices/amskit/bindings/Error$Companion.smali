.class public final Lcom/apple/mediaservices/amskit/bindings/Error$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/Error;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0005H\u0087 J\t\u0010\u0007\u001a\u00020\u0005H\u0087 J\t\u0010\u0008\u001a\u00020\u0005H\u0087 J\t\u0010\t\u001a\u00020\u0005H\u0087 J\t\u0010\n\u001a\u00020\u0005H\u0087 J\t\u0010\u000b\u001a\u00020\u0005H\u0087 J\t\u0010\u000c\u001a\u00020\u0005H\u0087 J\t\u0010\r\u001a\u00020\u0005H\u0087 J\t\u0010\u000e\u001a\u00020\u0005H\u0087 J\t\u0010\u000f\u001a\u00020\u0005H\u0087 J\t\u0010\u0010\u001a\u00020\u0005H\u0087 J\t\u0010\u0011\u001a\u00020\u0005H\u0087 J\t\u0010\u0012\u001a\u00020\u0005H\u0087 J\t\u0010\u0013\u001a\u00020\u0005H\u0087 J\t\u0010\u0014\u001a\u00020\u0005H\u0087 J\t\u0010\u0015\u001a\u00020\u0005H\u0087 J\t\u0010\u0016\u001a\u00020\u0005H\u0087 J\u0013\u0010\u0017\u001a\u00020\u00182\u0008\u0008\u0001\u0010\u0019\u001a\u00020\u001aH\u0087 \u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/Error$Companion;",
        "",
        "<init>",
        "()V",
        "generic",
        "",
        "bag",
        "channelLink",
        "webContainer",
        "network",
        "accounts",
        "mediaAPI",
        "jni",
        "fairplay",
        "dialog",
        "compression",
        "data",
        "metrics",
        "apple",
        "idms",
        "purchase",
        "icloud",
        "ageAssurance",
        "exceptionToError",
        "Lcom/apple/mediaservices/amskit/bindings/Error;",
        "throwable",
        "",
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
    invoke-direct {p0}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final accounts()Ljava/lang/String;
    .locals 0
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Error::Category::accounts",
            "",
            ".name()"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Error;->accounts()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final ageAssurance()Ljava/lang/String;
    .locals 0
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Error::Category::ageAssurance",
            "",
            ".name()"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Error;->ageAssurance()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final apple()Ljava/lang/String;
    .locals 0
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Error::Category::apple",
            "",
            ".name()"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Error;->apple()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final bag()Ljava/lang/String;
    .locals 0
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Error::Category::bag",
            "",
            ".name()"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Error;->bag()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final channelLink()Ljava/lang/String;
    .locals 0
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Error::Category::channelLink",
            "",
            ".name()"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Error;->channelLink()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final compression()Ljava/lang/String;
    .locals 0
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Error::Category::compression",
            "",
            ".name()"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Error;->compression()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final data()Ljava/lang/String;
    .locals 0
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Error::Category::data",
            "",
            ".name()"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Error;->data()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final dialog()Ljava/lang/String;
    .locals 0
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Error::Category::dialog",
            "",
            ".name()"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Error;->dialog()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;
    .locals 0
    .param p1    # Ljava/lang/Throwable;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "jthrowable"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "toError"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore::jni"
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/Error;->exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final fairplay()Ljava/lang/String;
    .locals 0
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Error::Category::fairplay",
            "",
            ".name()"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Error;->fairplay()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final generic()Ljava/lang/String;
    .locals 0
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Error::Category::generic",
            "",
            ".name()"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Error;->generic()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final icloud()Ljava/lang/String;
    .locals 0
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Error::Category::icloud",
            "",
            ".name()"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Error;->icloud()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final idms()Ljava/lang/String;
    .locals 0
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Error::Category::idms",
            "",
            ".name()"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Error;->idms()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final jni()Ljava/lang/String;
    .locals 0
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Error::Category::jni",
            "",
            ".name()"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Error;->jni()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final mediaAPI()Ljava/lang/String;
    .locals 0
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Error::Category::mediaAPI",
            "",
            ".name()"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Error;->mediaAPI()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final metrics()Ljava/lang/String;
    .locals 0
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Error::Category::metrics",
            "",
            ".name()"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Error;->metrics()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final network()Ljava/lang/String;
    .locals 0
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Error::Category::network",
            "",
            ".name()"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Error;->network()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final purchase()Ljava/lang/String;
    .locals 0
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Error::Category::purchase",
            "",
            ".name()"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Error;->purchase()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final webContainer()Ljava/lang/String;
    .locals 0
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "Error::Category::webContainer",
            "",
            ".name()"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
        value = "::AMSCore"
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/Error;->webContainer()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
