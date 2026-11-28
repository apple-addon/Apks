.class public Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackNotSupportedException;
.super Ljava/lang/Exception;
.source "MusicApp"


# static fields
.field public static final REASON_CONTENT_NOT_SUPPORTED:I = 0x3

.field public static final REASON_RADIO_NOT_SUPPORTED:I = 0x2

.field public static final REASON_VIDEO_NOT_SUPPORTED:I = 0x1


# instance fields
.field private reason:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackNotSupportedException;->reason:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getReason()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastPlaybackNotSupportedException;->reason:I

    .line 2
    .line 3
    return p0
.end method
