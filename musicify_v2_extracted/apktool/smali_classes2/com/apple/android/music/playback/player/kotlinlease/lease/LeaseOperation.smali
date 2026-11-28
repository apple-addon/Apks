.class public abstract Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$CancelPending;,
        Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$EndLease;,
        Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$GetLeaseInfo;,
        Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;,
        Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RefreshNow;,
        Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$Release;,
        Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;,
        Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;,
        Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$SetAutoRefresh;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u00086\u0018\u00002\u00020\u0001:\t\u0004\u0005\u0006\u0007\u0008\t\n\u000b\u000cB\t\u0008\u0004\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u0082\u0001\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;",
        "",
        "<init>",
        "()V",
        "RequestAsset",
        "RequestLease",
        "GetLeaseInfo",
        "IsLeaseExpired",
        "SetAutoRefresh",
        "RefreshNow",
        "EndLease",
        "CancelPending",
        "Release",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$CancelPending;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$EndLease;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$GetLeaseInfo;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$IsLeaseExpired;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RefreshNow;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$Release;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestAsset;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$RequestLease;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$SetAutoRefresh;",
        "SV_MediaPlayback_fuseRelease"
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

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;-><init>()V

    return-void
.end method
