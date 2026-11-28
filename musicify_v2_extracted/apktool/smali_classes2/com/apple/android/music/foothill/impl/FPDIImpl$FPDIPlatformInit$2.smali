.class public final Lcom/apple/android/music/foothill/impl/FPDIImpl$FPDIPlatformInit$2;
.super Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$DRMLicenseChallengeCallback;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\n\u0018\u00002\u00020\u0001J3\u0010\t\u001a\u00020\u00042\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "com/apple/android/music/foothill/impl/FPDIImpl$FPDIPlatformInit$2",
        "Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$DRMLicenseChallengeCallback;",
        "Lorg/bytedeco/javacpp/BytePointer;",
        "pushBox",
        "",
        "pushBoxSize",
        "drmLicenseChallenge",
        "Lorg/bytedeco/javacpp/IntPointer;",
        "drmLicenseChallengeSize",
        "call",
        "(Lorg/bytedeco/javacpp/BytePointer;ILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I",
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
    iput-object p1, p0, Lcom/apple/android/music/foothill/impl/FPDIImpl$FPDIPlatformInit$2;->this$0:Lcom/apple/android/music/foothill/impl/b;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$DRMLicenseChallengeCallback;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public call(Lorg/bytedeco/javacpp/BytePointer;ILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I
    .locals 6

    .line 1
    const-string v0, "drmLicenseChallengeSize"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/foothill/impl/FPDIImpl$FPDIPlatformInit$2;->this$0:Lcom/apple/android/music/foothill/impl/b;

    .line 7
    .line 8
    iget-object v1, v0, Lcom/apple/android/music/foothill/impl/b;->c:Ljava/lang/String;

    .line 9
    .line 10
    int-to-long v1, p2

    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    :try_start_0
    iget-object p2, v0, Lcom/apple/android/music/foothill/impl/b;->b:Lee/j;

    .line 14
    .line 15
    invoke-static {p1, v1, v2}, LPb/e;->f(Lorg/bytedeco/javacpp/BytePointer;J)[B

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-virtual {p2, p1}, Lee/j;->a([B)[B

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const/4 p2, 0x0

    .line 24
    if-eqz p3, :cond_0

    .line 25
    .line 26
    array-length v0, p1

    .line 27
    invoke-virtual {p3, p1, p2, v0}, Lorg/bytedeco/javacpp/BytePointer;->put([BII)Lorg/bytedeco/javacpp/BytePointer;

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catch_0
    move-exception v0

    .line 32
    move-object p1, v0

    .line 33
    move-object v4, p1

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    :goto_0
    array-length p1, p1

    .line 36
    invoke-virtual {p4, p1}, Lorg/bytedeco/javacpp/IntPointer;->put(I)Lorg/bytedeco/javacpp/IntPointer;

    .line 37
    .line 38
    .line 39
    goto :goto_3

    .line 40
    :cond_1
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    new-instance v0, LR8/b;

    .line 45
    .line 46
    sget-object v1, LR8/a;->Failed:LR8/a;

    .line 47
    .line 48
    const-string v2, "Null PSSH Box"

    .line 49
    .line 50
    const/16 v5, 0xc

    .line 51
    .line 52
    const/4 v3, 0x0

    .line 53
    const/4 v4, 0x0

    .line 54
    invoke-direct/range {v0 .. v5}, LR8/b;-><init>(LR8/a;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Exception;I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, v0}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 58
    .line 59
    .line 60
    goto :goto_2

    .line 61
    :goto_1
    iget-object p1, p0, Lcom/apple/android/music/foothill/impl/FPDIImpl$FPDIPlatformInit$2;->this$0:Lcom/apple/android/music/foothill/impl/b;

    .line 62
    .line 63
    iget-object p1, p1, Lcom/apple/android/music/foothill/impl/b;->c:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {v4}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    invoke-static {}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->getInstance()Lcom/google/firebase/crashlytics/FirebaseCrashlytics;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    new-instance v0, LR8/b;

    .line 73
    .line 74
    sget-object v1, LR8/a;->Failed:LR8/a;

    .line 75
    .line 76
    const-string v2, "License request failed"

    .line 77
    .line 78
    const/4 v3, 0x0

    .line 79
    const/4 v5, 0x4

    .line 80
    invoke-direct/range {v0 .. v5}, LR8/b;-><init>(LR8/a;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Exception;I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1, v0}, Lcom/google/firebase/crashlytics/FirebaseCrashlytics;->recordException(Ljava/lang/Throwable;)V

    .line 84
    .line 85
    .line 86
    :goto_2
    const/4 p2, -0x1

    .line 87
    :goto_3
    iget-object p0, p0, Lcom/apple/android/music/foothill/impl/FPDIImpl$FPDIPlatformInit$2;->this$0:Lcom/apple/android/music/foothill/impl/b;

    .line 88
    .line 89
    iget-object p0, p0, Lcom/apple/android/music/foothill/impl/b;->c:Ljava/lang/String;

    .line 90
    .line 91
    return p2
.end method
