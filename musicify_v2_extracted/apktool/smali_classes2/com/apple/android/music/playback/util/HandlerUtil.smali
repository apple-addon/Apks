.class public final Lcom/apple/android/music/playback/util/HandlerUtil;
.super Ljava/lang/Object;
.source "MusicApp"


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static packLongIntoMessageArgs(Landroid/os/Message;J)Landroid/os/Message;
    .locals 2

    .line 1
    const/16 v0, 0x20

    .line 2
    .line 3
    shr-long v0, p1, v0

    .line 4
    .line 5
    long-to-int v0, v0

    .line 6
    iput v0, p0, Landroid/os/Message;->arg1:I

    .line 7
    .line 8
    const-wide v0, 0xffffffffL

    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    and-long/2addr p1, v0

    .line 14
    long-to-int p1, p1

    .line 15
    iput p1, p0, Landroid/os/Message;->arg2:I

    .line 16
    .line 17
    return-object p0
.end method

.method public static unpackLongFromMessageArgs(Landroid/os/Message;)J
    .locals 6

    .line 1
    iget v0, p0, Landroid/os/Message;->arg1:I

    .line 2
    .line 3
    int-to-long v0, v0

    .line 4
    const/16 v2, 0x20

    .line 5
    .line 6
    shl-long/2addr v0, v2

    .line 7
    iget p0, p0, Landroid/os/Message;->arg2:I

    .line 8
    .line 9
    int-to-long v2, p0

    .line 10
    const-wide v4, 0xffffffffL

    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    and-long/2addr v2, v4

    .line 16
    or-long/2addr v0, v2

    .line 17
    return-wide v0
.end method
