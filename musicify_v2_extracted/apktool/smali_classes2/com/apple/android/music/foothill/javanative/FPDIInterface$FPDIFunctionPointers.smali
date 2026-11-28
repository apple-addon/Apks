.class public final Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/foothill/javanative/FPDIInterface;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "FPDIFunctionPointers"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$DRMLicenseChallengeCallback;,
        Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$PlatformIDCallback;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001:\u0002\u000b\u000cB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\u0013\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u0007\u001a\u00020\u0008H\u0087 J\u0013\u0010\t\u001a\u00020\u00052\u0008\u0008\u0001\u0010\u0007\u001a\u00020\nH\u0087 \u00a8\u0006\r"
    }
    d2 = {
        "Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "allocate",
        "",
        "getPlatformID",
        "value",
        "Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$PlatformIDCallback;",
        "getDRMLicenseChallenge",
        "Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$DRMLicenseChallengeCallback;",
        "PlatformIDCallback",
        "DRMLicenseChallengeCallback",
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

.annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
    value = {
        "FPDIFunctionPointers"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = ""
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "FPDI3PLibraryInterface.h"
    }
    link = {
        "storeapi"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers;->allocate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private final native allocate()V
.end method


# virtual methods
.method public final native getDRMLicenseChallenge(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$DRMLicenseChallengeCallback;)V
    .param p1    # Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$DRMLicenseChallengeCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "fpdi_function_pointer_get_drm_license_challenge*"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberSetter;
    .end annotation
.end method

.method public final native getPlatformID(Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$PlatformIDCallback;)V
    .param p1    # Lcom/apple/android/music/foothill/javanative/FPDIInterface$FPDIFunctionPointers$PlatformIDCallback;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "fpdi_function_pointer_get_platform_id*"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberSetter;
    .end annotation
.end method
