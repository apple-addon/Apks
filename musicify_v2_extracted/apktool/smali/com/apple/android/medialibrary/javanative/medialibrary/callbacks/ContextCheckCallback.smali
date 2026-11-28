.class public Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ContextCheckCallback;
.super Lorg/bytedeco/javacpp/FunctionPointer;
.source "MusicApp"


# annotations
.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    link = {
        "androidappmusic"
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "ContextCheckCallback"


# instance fields
.field private final disposable:LAh/b;

.field private final observer:Lzh/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lzh/o<",
            "-",
            "Lv6/b;",
            ">;"
        }
    .end annotation
.end field

.field private final stateProvider:LG6/g;


# direct methods
.method public constructor <init>(Lzh/o;LAh/b;LG6/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-",
            "Lv6/b;",
            ">;",
            "LAh/b;",
            "LG6/g;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/FunctionPointer;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ContextCheckCallback;->observer:Lzh/o;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ContextCheckCallback;->disposable:LAh/b;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ContextCheckCallback;->stateProvider:LG6/g;

    .line 9
    .line 10
    invoke-direct {p0}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ContextCheckCallback;->allocate()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private native allocate()V
.end method


# virtual methods
.method public call(Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;)V
    .locals 5
    .param p1    # Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByRef;
        .end annotation

        .annotation runtime Lorg/bytedeco/javacpp/annotation/Const;
        .end annotation
    .end param
    .param p2    # Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;->getMediaErrorCode()Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    new-array v0, v0, [B

    .line 10
    .line 11
    if-eqz p2, :cond_0

    .line 12
    .line 13
    invoke-virtual {p2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->getLength()J

    .line 24
    .line 25
    .line 26
    invoke-virtual {p2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {v0}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->getLength()J

    .line 31
    .line 32
    .line 33
    move-result-wide v0

    .line 34
    long-to-int v0, v0

    .line 35
    new-array v1, v0, [B

    .line 36
    .line 37
    invoke-virtual {p2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataPtr;->get()Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v2}, Lcom/apple/android/mediaservices/javanative/common/Data$DataNative;->getBytes()Lorg/bytedeco/javacpp/Pointer;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    const-wide/16 v3, 0x0

    .line 46
    .line 47
    invoke-virtual {v2, v3, v4}, Lorg/bytedeco/javacpp/Pointer;->position(J)Lorg/bytedeco/javacpp/Pointer;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    int-to-long v3, v0

    .line 52
    invoke-virtual {v2, v3, v4}, Lorg/bytedeco/javacpp/Pointer;->limit(J)Lorg/bytedeco/javacpp/Pointer;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->asByteBuffer()Ljava/nio/ByteBuffer;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 61
    .line 62
    .line 63
    invoke-virtual {p2}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 64
    .line 65
    .line 66
    move-object v0, v1

    .line 67
    :cond_0
    iget-object p2, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ContextCheckCallback;->disposable:LAh/b;

    .line 68
    .line 69
    if-eqz p2, :cond_1

    .line 70
    .line 71
    invoke-interface {p2}, LAh/b;->e()Z

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    if-eqz p2, :cond_1

    .line 76
    .line 77
    return-void

    .line 78
    :cond_1
    iget-object p2, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ContextCheckCallback;->stateProvider:LG6/g;

    .line 79
    .line 80
    invoke-interface {p2}, LG6/g;->J()Z

    .line 81
    .line 82
    .line 83
    move-result p2

    .line 84
    if-eqz p2, :cond_2

    .line 85
    .line 86
    new-instance p2, Lv6/b;

    .line 87
    .line 88
    new-instance v1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 89
    .line 90
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/javanative/medialibrary/editLibrary/MediaErr$MediaError;->errorCode()I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    invoke-direct {v1, p1}, Lcom/apple/android/medialibrary/results/SVMediaError;-><init>(I)V

    .line 95
    .line 96
    .line 97
    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    .line 98
    .line 99
    .line 100
    iput-object v1, p2, Lv6/b;->a:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 101
    .line 102
    iput-object v0, p2, Lv6/b;->b:[B

    .line 103
    .line 104
    iget-object p0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ContextCheckCallback;->observer:Lzh/o;

    .line 105
    .line 106
    invoke-interface {p0, p2}, Lzh/o;->onSuccess(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :cond_2
    iget-object p0, p0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ContextCheckCallback;->observer:Lzh/o;

    .line 111
    .line 112
    new-instance p1, LA6/b;

    .line 113
    .line 114
    const-string p2, "ERROR could not report the results canNotifyResult: false"

    .line 115
    .line 116
    invoke-direct {p1, p2}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    invoke-interface {p0, p1}, Lzh/o;->onError(Ljava/lang/Throwable;)V

    .line 120
    .line 121
    .line 122
    return-void
.end method
