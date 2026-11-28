.class public abstract Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connected;,
        Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connecting;,
        Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnected;,
        Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnecting;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00087\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\u0008\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u0082\u0001\u0004\u0008\t\n\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;",
        "",
        "<init>",
        "()V",
        "Connecting",
        "Connected",
        "Disconnecting",
        "Disconnected",
        "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connected;",
        "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Connecting;",
        "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnected;",
        "Lcom/apple/android/music/player/mediarouter/cast/CastSessionState$Disconnecting;",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/player/mediarouter/cast/CastSessionState;-><init>()V

    return-void
.end method
