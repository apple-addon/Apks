.class public Lcom/apple/mediaservices/amskit/bindings/Error;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/Error$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0011\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0011\u0008\u0014\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004B#\u0008\u0016\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0008\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0003\u0010\nB+\u0008\u0016\u0012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u000c\u0012\u0006\u0010\u0008\u001a\u00020\t\u00a2\u0006\u0004\u0008\u0003\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u000f2\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0008\u001a\u00020\tH\u0082 J\'\u0010\u000e\u001a\u00020\u000f2\u0008\u0008\u0001\u0010\u0005\u001a\u00020\u00002\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0008\u001a\u00020\tH\u0082 J\'\u0010\u000e\u001a\u00020\u000f2\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u000b\u001a\u00020\u000c2\u0008\u0008\u0001\u0010\u0008\u001a\u00020\tH\u0082 J1\u0010\u000e\u001a\u00020\u000f2\u0008\u0008\u0001\u0010\u0005\u001a\u00020\u00002\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u000b\u001a\u00020\u000c2\u0008\u0008\u0001\u0010\u0008\u001a\u00020\tH\u0082 J\t\u0010\u0010\u001a\u00020\tH\u0097 J\t\u0010\u0011\u001a\u00020\tH\u0087 J\t\u0010\u0012\u001a\u00020\tH\u0087 J\t\u0010\u0006\u001a\u00020\u0013H\u0087 J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0000H\u0087 J\t\u0010\u0014\u001a\u00020\tH\u0087 J\t\u0010\u0015\u001a\u00020\u000cH\u0087 J\u0008\u0010\u0016\u001a\u00020\u0017H\u0016\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/Error;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "pointer",
        "<init>",
        "(Lorg/bytedeco/javacpp/Pointer;)V",
        "cause",
        "code",
        "Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;",
        "message",
        "",
        "(Lcom/apple/mediaservices/amskit/bindings/Error;Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;Ljava/lang/String;)V",
        "userInfo",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;",
        "(Lcom/apple/mediaservices/amskit/bindings/Error;Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Ljava/lang/String;)V",
        "allocate",
        "",
        "toString",
        "what",
        "toErrorChainString",
        "",
        "category",
        "getUserInfo",
        "toException",
        "Lcom/apple/mediaservices/amskit/AMSException;",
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

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "AMSCore::Error"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Core/Error Handling/Error.hpp",
        "AMSKit/Android/Java/JNIException.hpp"
    }
.end annotation


# static fields
.field public static final Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/mediaservices/amskit/bindings/Error$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/Error;->Companion:Lcom/apple/mediaservices/amskit/bindings/Error$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/Error;Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Ljava/lang/String;)V
    .locals 1

    const-string v0, "code"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "userInfo"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "message"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    if-nez p1, :cond_0

    .line 6
    invoke-direct {p0, p2, p3, p4}, Lcom/apple/mediaservices/amskit/bindings/Error;->allocate(Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Ljava/lang/String;)V

    return-void

    .line 7
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/apple/mediaservices/amskit/bindings/Error;->allocate(Lcom/apple/mediaservices/amskit/bindings/Error;Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lcom/apple/mediaservices/amskit/bindings/Error;Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;Ljava/lang/String;)V
    .locals 1

    const-string v0, "code"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "message"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    if-nez p1, :cond_0

    .line 3
    invoke-direct {p0, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/Error;->allocate(Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/mediaservices/amskit/bindings/Error;->allocate(Lcom/apple/mediaservices/amskit/bindings/Error;Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/Pointer;)V
    .locals 1

    const-string v0, "pointer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Lorg/bytedeco/javacpp/Pointer;-><init>(Lorg/bytedeco/javacpp/Pointer;)V

    return-void
.end method

.method public static final native accounts()Ljava/lang/String;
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
.end method

.method public static final native ageAssurance()Ljava/lang/String;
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
.end method

.method private final native allocate(Lcom/apple/mediaservices/amskit/bindings/Error;Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Ljava/lang/String;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Error;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p4    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method private final native allocate(Lcom/apple/mediaservices/amskit/bindings/Error;Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;Ljava/lang/String;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Error;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method private final native allocate(Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Ljava/lang/String;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method private final native allocate(Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;Ljava/lang/String;)V
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
        .end annotation
    .end param
.end method

.method public static final native apple()Ljava/lang/String;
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
.end method

.method public static final native bag()Ljava/lang/String;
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
.end method

.method public static final native channelLink()Ljava/lang/String;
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
.end method

.method public static final native compression()Ljava/lang/String;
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
.end method

.method public static final native data()Ljava/lang/String;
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
.end method

.method public static final native dialog()Ljava/lang/String;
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
.end method

.method public static final native exceptionToError(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;
    .param p0    # Ljava/lang/Throwable;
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
.end method

.method public static final native fairplay()Ljava/lang/String;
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
.end method

.method public static final native generic()Ljava/lang/String;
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
.end method

.method public static final native icloud()Ljava/lang/String;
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
.end method

.method public static final native idms()Ljava/lang/String;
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
.end method

.method public static final native jni()Ljava/lang/String;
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
.end method

.method public static final native mediaAPI()Ljava/lang/String;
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
.end method

.method public static final native metrics()Ljava/lang/String;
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
.end method

.method public static final native network()Ljava/lang/String;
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
.end method

.method public static final native purchase()Ljava/lang/String;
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
.end method

.method public static final native webContainer()Ljava/lang/String;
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
.end method


# virtual methods
.method public final native category()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "code().category().name"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public final native cause()Lcom/apple/mediaservices/amskit/bindings/Error;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Optional;
    .end annotation
.end method

.method public final native code()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "int"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "code().value"
        }
    .end annotation
.end method

.method public final native getUserInfo()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public final native toErrorChainString()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
        value = true
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public toException()Lcom/apple/mediaservices/amskit/AMSException;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amskit/bindings/ErrorKt;->access$makeException(Lcom/apple/mediaservices/amskit/bindings/Error;)Lcom/apple/mediaservices/amskit/AMSException;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public native toString()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
        value = true
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method

.method public final native what()Ljava/lang/String;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/NoException;
        value = true
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/StdString;
    .end annotation
.end method
