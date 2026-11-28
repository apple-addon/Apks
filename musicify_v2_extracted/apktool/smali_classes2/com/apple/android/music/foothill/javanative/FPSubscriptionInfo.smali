.class public final Lcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;
.super Lorg/bytedeco/javacpp/Pointer;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0007\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\t\u0010\u0006\u001a\u00020\u0007H\u0083 J\t\u0010\u0008\u001a\u00020\tH\u0083 R\u0011\u0010\n\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008\u000b\u0010\u000cR\u0011\u0010\r\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;",
        "Lorg/bytedeco/javacpp/Pointer;",
        "<init>",
        "()V",
        "allocate",
        "",
        "accountIDRaw",
        "",
        "stateRaw",
        "",
        "accountID",
        "getAccountID",
        "()J",
        "state",
        "getState",
        "()I",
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
        "FPSubscriptionInfo"
    }
.end annotation

.annotation runtime Lorg/bytedeco/javacpp/annotation/Platform;
    include = {
        "FairPlayStructuresPublic.h",
        "PlatformTypes.h"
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
    invoke-direct {p0}, Lcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;->allocate()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method private final native accountIDRaw()J
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "accountID"
        }
    .end annotation
.end method

.method private final native allocate()V
.end method

.method private final native stateRaw()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/MemberGetter;
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "state"
        }
    .end annotation
.end method


# virtual methods
.method public final getAccountID()J
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;->accountIDRaw()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public final getState()I
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;->stateRaw()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method
