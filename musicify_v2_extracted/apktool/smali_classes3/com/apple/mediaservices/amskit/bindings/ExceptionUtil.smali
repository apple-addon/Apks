.class public final Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil$Callback;,
        Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil$ThrowableWrapper;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c1\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "ThrowableWrapper",
        "Callback",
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
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil;->INSTANCE:Lcom/apple/mediaservices/amskit/bindings/ExceptionUtil;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/bytedeco/javacpp/Pointer;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
