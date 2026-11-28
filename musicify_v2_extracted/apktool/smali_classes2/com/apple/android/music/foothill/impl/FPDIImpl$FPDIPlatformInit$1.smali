.class public final Lcom/apple/android/music/foothill/impl/FPDIImpl$FPDIPlatformInit$1;
.super Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$PlatformIDCallback;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u0008\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\n\u0008\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "com/apple/android/music/foothill/impl/FPDIImpl$FPDIPlatformInit$1",
        "Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$PlatformIDCallback;",
        "Lorg/bytedeco/javacpp/BytePointer;",
        "uniqueId",
        "Lorg/bytedeco/javacpp/IntPointer;",
        "uniqueIdLength",
        "",
        "call",
        "(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I",
        "StoreApi_musicRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/foothill/impl/b;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/foothill/impl/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/foothill/impl/FPDIImpl$FPDIPlatformInit$1;->this$0:Lcom/apple/android/music/foothill/impl/b;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$PlatformIDCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public call(Lorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I
    .locals 6
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "UInt8 *"
            }
        .end annotation
    .end param

    .line 1
    const-string v0, "uniqueIdLength"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/foothill/impl/FPDIImpl$FPDIPlatformInit$1;->this$0:Lcom/apple/android/music/foothill/impl/b;

    .line 7
    .line 8
    iget-object v1, v0, Lcom/apple/android/music/foothill/impl/b;->c:Ljava/lang/String;

    .line 9
    .line 10
    :try_start_0
    iget-object v0, v0, Lcom/apple/android/music/foothill/impl/b;->a:Lg7/d;

    .line 11
    .line 12
    invoke-virtual {v0}, Lg7/d;->a()[B

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x0

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    array-length v2, v0

    .line 20
    invoke-virtual {p1, v0, v1, v2}, Lorg/bytedeco/javacpp/BytePointer;->put([BII)Lorg/bytedeco/javacpp/BytePointer;

    .line 21
    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catch_0
    move-exception v0

    .line 25
    move-object p1, v0

    .line 26
    move-object v4, p1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    :goto_0
    array-length p1, v0

    .line 29
    invoke-virtual {p2, p1}, Lorg/bytedeco/javacpp/IntPointer;->put(I)Lorg/bytedeco/javacpp/IntPointer;

    .line 30
    .line 31
    .line 32
    iget-object p1, p0, Lcom/apple/android/music/foothill/impl/FPDIImpl$FPDIPlatformInit$1;->this$0:Lcom/apple/android/music/foothill/impl/b;

    .line 33
    .line 34
    iget-object p1, p1, Lcom/apple/android/music/foothill/impl/b;->c:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    .line 36
    goto :goto_2

    .line 37
    :goto_1
    iget-object p1, p0, Lcom/apple/android/music/foothill/impl/FPDIImpl$FPDIPlatformInit$1;->this$0:Lcom/apple/android/music/foothill/impl/b;

    .line 38
    .line 39
    iget-object p1, p1, Lcom/apple/android/music/foothill/impl/b;->c:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v4}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    new-instance v0, LR8/b;

    .line 49
    .line 50
    sget-object v1, LR8/a;->Failed:LR8/a;

    .line 51
    .line 52
    const-string v2, "Failed to get platform ID"

    .line 53
    .line 54
    const/4 v3, 0x0

    .line 55
    const/4 v5, 0x4

    .line 56
    invoke-direct/range {v0 .. v5}, LR8/b;-><init>(LR8/a;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Exception;I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v0}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    const/4 v1, -0x1

    .line 63
    :goto_2
    iget-object p0, p0, Lcom/apple/android/music/foothill/impl/FPDIImpl$FPDIPlatformInit$1;->this$0:Lcom/apple/android/music/foothill/impl/b;

    .line 64
    .line 65
    iget-object p0, p0, Lcom/apple/android/music/foothill/impl/b;->c:Ljava/lang/String;

    .line 66
    .line 67
    return v1
.end method
