.class public final Lcom/apple/android/music/utils/s$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/utils/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# virtual methods
.method public final a()Lcom/apple/android/music/utils/s;
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/utils/s;->e:Lcom/apple/android/music/utils/s;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    monitor-enter p0

    .line 6
    :try_start_0
    sget-object v0, Lcom/apple/android/music/utils/s;->e:Lcom/apple/android/music/utils/s;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    new-instance v0, Lcom/apple/android/music/utils/s;

    .line 11
    .line 12
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    sget-object v1, Lcom/apple/android/music/utils/s$c;->IDLE:Lcom/apple/android/music/utils/s$c;

    .line 16
    .line 17
    iput-object v1, v0, Lcom/apple/android/music/utils/s;->b:Lcom/apple/android/music/utils/s$c;

    .line 18
    .line 19
    sput-object v0, Lcom/apple/android/music/utils/s;->e:Lcom/apple/android/music/utils/s;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    :goto_0
    monitor-exit p0

    .line 25
    return-object v0

    .line 26
    :goto_1
    monitor-exit p0

    .line 27
    throw v0

    .line 28
    :cond_1
    return-object v0
.end method
