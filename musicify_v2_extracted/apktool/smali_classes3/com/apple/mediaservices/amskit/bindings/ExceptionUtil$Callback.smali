.class public final Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil$Callback;
.super Lorg/bytedeco/javacpp/FunctionPointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Callback"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\u0008\u001a\u00020\u00052\u0008\u0008\u0001\u0010\t\u001a\u00020\nH\u0007\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil$Callback;",
        "Lorg/bytedeco/javacpp/FunctionPointer;",
        "<init>",
        "()V",
        "convert",
        "Lcom/apple/mediaservices/amskit/bindings/Error;",
        "t",
        "",
        "call",
        "wrapper",
        "Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil$ThrowableWrapper;",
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

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/FunctionPointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final call(Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil$ThrowableWrapper;)Lcom/apple/mediaservices/amskit/bindings/Error;
    .locals 1
    .param p1    # Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil$ThrowableWrapper;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "exceptionToErrorChain"
        }
    .end annotation

    .line 1
    const-string v0, "wrapper"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil$ThrowableWrapper;->getThrowable()Ljava/lang/Throwable;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil$Callback;->convert(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method public final convert(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;
    .locals 4

    .line 1
    const-string v0, "t"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil$Callback;->convert(Ljava/lang/Throwable;)Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    :goto_0
    instance-of v0, p1, Landroid/system/ErrnoException;

    .line 19
    .line 20
    const-string v1, ""

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    new-instance v0, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;

    .line 25
    .line 26
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore;->AndroidErrnoCode()Lorg/bytedeco/javacpp/BytePointer;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v2}, Lorg/bytedeco/javacpp/BytePointer;->getString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    const-string v3, "getString(...)"

    .line 38
    .line 39
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    check-cast p1, Landroid/system/ErrnoException;

    .line 43
    .line 44
    iget v3, p1, Landroid/system/ErrnoException;->errno:I

    .line 45
    .line 46
    invoke-virtual {v0, v2, v3}, Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;->emplace(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    sget-object v2, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$JNIErrorCode;->androidErrnoException:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$JNIErrorCode;

    .line 50
    .line 51
    invoke-static {v2}, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtilKt;->toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$JNIErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 52
    .line 53
    .line 54
    move-result-object v2

    .line 55
    new-instance v3, Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 56
    .line 57
    invoke-virtual {p1}, Landroid/system/ErrnoException;->getMessage()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-nez p1, :cond_1

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_1
    move-object v1, p1

    .line 65
    :goto_1
    invoke-direct {v3, p0, v2, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/Error;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return-object v3

    .line 69
    :cond_2
    instance-of v0, p1, Ljava/net/ConnectException;

    .line 70
    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->failedToConnect:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 74
    .line 75
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtilKt;->toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    goto :goto_2

    .line 80
    :cond_3
    instance-of v0, p1, Ljava/io/IOException;

    .line 81
    .line 82
    if-eqz v0, :cond_4

    .line 83
    .line 84
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;->failedToConnect:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;

    .line 85
    .line 86
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtilKt;->toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$NetworkErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    goto :goto_2

    .line 91
    :cond_4
    instance-of v0, p1, Ljava/util/concurrent/CancellationException;

    .line 92
    .line 93
    if-eqz v0, :cond_5

    .line 94
    .line 95
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;->cancelled:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;

    .line 96
    .line 97
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtilKt;->toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$ErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 98
    .line 99
    .line 100
    move-result-object v0

    .line 101
    goto :goto_2

    .line 102
    :cond_5
    instance-of v0, p1, Lcom/apple/mediaservices/amskit/AMSException;

    .line 103
    .line 104
    if-eqz v0, :cond_6

    .line 105
    .line 106
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;->Companion:Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;

    .line 107
    .line 108
    move-object v2, p1

    .line 109
    check-cast v2, Lcom/apple/mediaservices/amskit/AMSException;

    .line 110
    .line 111
    invoke-virtual {v0, v2}, Lcom/apple/mediaservices/amskit/bindings/StdErrorCode$Companion;->fromAMSException(Lcom/apple/mediaservices/amskit/AMSException;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    goto :goto_2

    .line 116
    :cond_6
    sget-object v0, Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$JNIErrorCode;->jniError:Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$JNIErrorCode;

    .line 117
    .line 118
    invoke-static {v0}, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtilKt;->toStdErrorCode(Lcom/apple/mediaservices/amskit/bindings/AppleMediaServicesCore$JNIErrorCode;)Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    :goto_2
    new-instance v2, Lcom/apple/mediaservices/amskit/bindings/Error;

    .line 123
    .line 124
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    if-nez p1, :cond_7

    .line 129
    .line 130
    goto :goto_3

    .line 131
    :cond_7
    move-object v1, p1

    .line 132
    :goto_3
    invoke-direct {v2, p0, v0, v1}, Lcom/apple/mediaservices/amskit/bindings/Error;-><init>(Lcom/apple/mediaservices/amskit/bindings/Error;Lcom/apple/mediaservices/amskit/bindings/StdErrorCode;Ljava/lang/String;)V

    .line 133
    .line 134
    .line 135
    return-object v2
.end method
