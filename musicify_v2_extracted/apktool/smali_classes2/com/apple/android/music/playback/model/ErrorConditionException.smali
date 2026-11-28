.class public Lcom/apple/android/music/playback/model/ErrorConditionException;
.super Ljava/io/IOException;
.source "MusicApp"


# instance fields
.field private errorCode:I

.field private ignorableForPlayback:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, Lcom/apple/android/music/playback/model/ErrorConditionException;-><init>(Ljava/lang/String;IZ)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IZ)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 3
    iput p2, p0, Lcom/apple/android/music/playback/model/ErrorConditionException;->errorCode:I

    .line 4
    iput-boolean p3, p0, Lcom/apple/android/music/playback/model/ErrorConditionException;->ignorableForPlayback:Z

    return-void
.end method


# virtual methods
.method public getErrorCode()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/ErrorConditionException;->errorCode:I

    .line 2
    .line 3
    return p0
.end method

.method public ignorableForPlayback()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/model/ErrorConditionException;->ignorableForPlayback:Z

    .line 2
    .line 3
    return p0
.end method
