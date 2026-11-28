.class public final Lcom/apple/mediaservices/amskit/bindings/ErrorConversionCallback;
.super Lorg/bytedeco/javacpp/FunctionPointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/ErrorConversionCallback$Wrapper;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u00c1\u0002\u0018\u00002\u00020\u0001:\u0001\u0008B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u0006\u001a\u00020\u0007H\u0007\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/ErrorConversionCallback;",
        "Lorg/bytedeco/javacpp/FunctionPointer;",
        "<init>",
        "()V",
        "call",
        "Lcom/apple/mediaservices/amskit/bindings/ErrorConversionCallback$Wrapper;",
        "error",
        "Lcom/apple/mediaservices/amskit/bindings/Error;",
        "Wrapper",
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

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/bindings/ErrorConversionCallback;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ErrorConversionCallback;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/ErrorConversionCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/ErrorConversionCallback;->INSTANCE:Lcom/apple/mediaservices/amskit/bindings/ErrorConversionCallback;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/FunctionPointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final call(Lcom/apple/mediaservices/amskit/bindings/Error;)Lcom/apple/mediaservices/amskit/bindings/ErrorConversionCallback$Wrapper;
    .locals 0
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/Error;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "errorToAMSException"
        }
    .end annotation

    .line 1
    const-string p0, "error"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Lcom/apple/mediaservices/amskit/bindings/ErrorConversionCallback$Wrapper;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/apple/mediaservices/amskit/bindings/ErrorKt;->access$makeException(Lcom/apple/mediaservices/amskit/bindings/Error;)Lcom/apple/mediaservices/amskit/AMSException;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-direct {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ErrorConversionCallback$Wrapper;-><init>(Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    return-object p0
.end method
