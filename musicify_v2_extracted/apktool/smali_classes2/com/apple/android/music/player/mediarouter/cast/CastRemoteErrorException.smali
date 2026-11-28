.class public Lcom/apple/android/music/player/mediarouter/cast/CastRemoteErrorException;
.super Ljava/lang/Exception;
.source "MusicApp"


# instance fields
.field private errorCode:I

.field private message:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteErrorException;->message:Ljava/lang/String;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteErrorException;->errorCode:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getErrorCode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteErrorException;->errorCode:I

    .line 2
    .line 3
    return p0
.end method

.method public getMessage()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteErrorException;->message:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
