.class public abstract Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$DRMLicenseChallengeCallback;
.super Lorg/bytedeco/javacpp/FunctionPointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "DRMLicenseChallengeCallback"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\u0008&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0086 J0\u0010\u0006\u001a\u00020\u00072\n\u0008\u0001\u0010\u0008\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u00072\n\u0008\u0001\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000c\u001a\u00020\rH&\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$DRMLicenseChallengeCallback;",
        "Lorg/bytedeco/javacpp/FunctionPointer;",
        "<init>",
        "()V",
        "allocate",
        "",
        "call",
        "",
        "pushBox",
        "Lorg/bytedeco/javacpp/BytePointer;",
        "pushBoxSize",
        "drmLicenseChallenge",
        "drmLicenseChallengeSize",
        "Lorg/bytedeco/javacpp/IntPointer;",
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


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/FunctionPointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$DRMLicenseChallengeCallback;->allocate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final native allocate()V
.end method

.method public abstract call(Lorg/bytedeco/javacpp/BytePointer;ILorg/bytedeco/javacpp/BytePointer;Lorg/bytedeco/javacpp/IntPointer;)I
    .param p1    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "UInt8 *"
            }
        .end annotation
    .end param
    .param p3    # Lorg/bytedeco/javacpp/BytePointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "UInt8 *"
            }
        .end annotation
    .end param
.end method
