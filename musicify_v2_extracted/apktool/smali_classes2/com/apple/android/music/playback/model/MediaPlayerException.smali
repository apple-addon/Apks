.class public final Lcom/apple/android/music/playback/model/MediaPlayerException;
.super Ljava/io/IOException;
.source "MusicApp"

# interfaces
.implements Ljava/io/Externalizable;


# static fields
.field public static final TYPE_CHROMECAST_ERROR:I = 0x5

.field public static final TYPE_CHROMECAST_NEW_DEVICE_CONNECTED:I = 0x7

.field public static final TYPE_CHROMECAST_QUEUE_OVERWRITE:I = 0x9

.field public static final TYPE_DOWNLOAD_LIMIT_EXCEEDED:I = 0x8

.field public static final TYPE_DRM:I = 0x2

.field public static final TYPE_EXPLICIT_VERIFY_AGE:I = 0x6

.field public static final TYPE_FAILED_CONNECTION:I = 0xe

.field public static final TYPE_IO:I = 0x1

.field public static final TYPE_MUSIC_USER_TOKEN_ERROR:I = 0xb

.field public static final TYPE_PLAYBACK_LEASE:I = 0x4

.field public static final TYPE_PLAYBACK_QUEUE:I = 0x3

.field public static final TYPE_REMOTE_PLAY_ERROR:I = 0xc

.field public static final TYPE_UNHANDLED_DIALOG:I = 0xd

.field public static final TYPE_UNKNOWN:I = 0x0

.field public static final TYPE_USER_SUBSCRIPTION_INVALID:I = 0xa


# instance fields
.field private canSuppressSequential:Z

.field private extraParams:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private type:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/io/IOException;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/apple/android/music/playback/model/MediaPlayerException;->canSuppressSequential:Z

    const/4 v0, 0x0

    .line 3
    iput v0, p0, Lcom/apple/android/music/playback/model/MediaPlayerException;->type:I

    return-void
.end method

.method public constructor <init>(ILjava/lang/Throwable;)V
    .locals 0

    .line 4
    invoke-direct {p0, p2}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    const/4 p2, 0x1

    .line 5
    iput-boolean p2, p0, Lcom/apple/android/music/playback/model/MediaPlayerException;->canSuppressSequential:Z

    .line 6
    iput p1, p0, Lcom/apple/android/music/playback/model/MediaPlayerException;->type:I

    return-void
.end method


# virtual methods
.method public getCanSuppressSequential()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/model/MediaPlayerException;->canSuppressSequential:Z

    .line 2
    .line 3
    return p0
.end method

.method public getExtraParams()Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaPlayerException;->extraParams:Ljava/util/Map;

    .line 2
    .line 3
    return-object p0
.end method

.method public getType()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/playback/model/MediaPlayerException;->type:I

    .line 2
    .line 3
    return p0
.end method

.method public readExternal(Ljava/io/ObjectInput;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/ClassNotFoundException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/io/DataInput;->readInt()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/apple/android/music/playback/model/MediaPlayerException;->type:I

    .line 6
    .line 7
    :try_start_0
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/lang/Throwable;

    .line 12
    .line 13
    invoke-interface {p1}, Ljava/io/ObjectInput;->readObject()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Ljava/util/HashMap;

    .line 18
    .line 19
    iput-object v1, p0, Lcom/apple/android/music/playback/model/MediaPlayerException;->extraParams:Ljava/util/Map;

    .line 20
    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 24
    .line 25
    .line 26
    :cond_0
    invoke-interface {p1}, Ljava/io/DataInput;->readBoolean()Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    iput-boolean p1, p0, Lcom/apple/android/music/playback/model/MediaPlayerException;->canSuppressSequential:Z
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    return-void

    .line 33
    :catch_0
    move-exception p0

    .line 34
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method public setCanSuppressSequential(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/apple/android/music/playback/model/MediaPlayerException;->canSuppressSequential:Z

    .line 2
    .line 3
    return-void
.end method

.method public setParams(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/MediaPlayerException;->extraParams:Ljava/util/Map;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/HashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/apple/android/music/playback/model/MediaPlayerException;->extraParams:Ljava/util/Map;

    .line 11
    .line 12
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/playback/model/MediaPlayerException;->extraParams:Ljava/util/Map;

    .line 13
    .line 14
    invoke-interface {p0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public writeExternal(Ljava/io/ObjectOutput;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget v0, p0, Lcom/apple/android/music/playback/model/MediaPlayerException;->type:I

    .line 2
    .line 3
    invoke-interface {p1, v0}, Ljava/io/DataOutput;->writeInt(I)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/playback/model/MediaPlayerException;->extraParams:Ljava/util/Map;

    .line 14
    .line 15
    invoke-interface {p1, v0}, Ljava/io/ObjectOutput;->writeObject(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-boolean p0, p0, Lcom/apple/android/music/playback/model/MediaPlayerException;->canSuppressSequential:Z

    .line 19
    .line 20
    invoke-interface {p1, p0}, Ljava/io/DataOutput;->writeBoolean(Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :catch_0
    move-exception p0

    .line 25
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 26
    .line 27
    .line 28
    return-void
.end method
