.class public final Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$CancelPending;
.super Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "CancelPending"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$CancelPending;",
        "Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;",
        "<init>",
        "()V",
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


# static fields
.field public static final INSTANCE:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$CancelPending;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$CancelPending;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$CancelPending;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$CancelPending;->INSTANCE:Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation$CancelPending;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/apple/android/music/playback/player/kotlinlease/lease/LeaseOperation;-><init>(Lkotlin/jvm/internal/g;)V

    .line 3
    .line 4
    .line 5
    return-void
.end method
