.class public final Lcom/apple/mediaservices/amskit/bindings/BagUtils;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/bindings/BagUtils$Callback;,
        Lcom/apple/mediaservices/amskit/bindings/BagUtils$ChangeObserver;,
        Lcom/apple/mediaservices/amskit/bindings/BagUtils$ChangeObserverToken;,
        Lcom/apple/mediaservices/amskit/bindings/BagUtils$Changes;,
        Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidateCallback;,
        Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserver;,
        Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserverToken;,
        Lcom/apple/mediaservices/amskit/bindings/BagUtils$StringSet;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u00c7\u0002\u0018\u00002\u00020\u0001:\u0008\u000b\u000c\r\u000e\u000f\u0010\u0011\u0012B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0087 J\u0011\u0010\u0008\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0087 \u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/bindings/BagUtils;",
        "",
        "<init>",
        "()V",
        "createChangeObserver",
        "Lcom/apple/mediaservices/amskit/bindings/BagUtils$ChangeObserver;",
        "callback",
        "Lcom/apple/mediaservices/amskit/bindings/BagUtils$Callback;",
        "createInvalidateObserver",
        "Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserver;",
        "Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidateCallback;",
        "StringSet",
        "Changes",
        "Callback",
        "ChangeObserver",
        "ChangeObserverToken",
        "InvalidateCallback",
        "InvalidatedObserver",
        "InvalidatedObserverToken",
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

.annotation runtime Lorg/bytedeco/javacpp/annotation/Namespace;
    value = "::AMSCore"
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "AMSKit/Android/library/src/main/cpp/BagUtils.hpp"
    }
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/bindings/BagUtils;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/bindings/BagUtils;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/bindings/BagUtils;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/bindings/BagUtils;->INSTANCE:Lcom/apple/mediaservices/amskit/bindings/BagUtils;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final native createChangeObserver(Lcom/apple/mediaservices/amskit/bindings/BagUtils$Callback;)Lcom/apple/mediaservices/amskit/bindings/BagUtils$ChangeObserver;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method

.method public static final native createInvalidateObserver(Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidateCallback;)Lcom/apple/mediaservices/amskit/bindings/BagUtils$InvalidatedObserver;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/ByVal;
    .end annotation
.end method
