.class public final Lua/c;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final d:Lua/c;


# instance fields
.field public a:Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;

.field public b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lua/a;",
            ">;"
        }
    .end annotation
.end field

.field public c:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lua/c;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-object v1, v0, Lua/c;->b:Ljava/util/ArrayList;

    .line 8
    .line 9
    iput-object v1, v0, Lua/c;->a:Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput v1, v0, Lua/c;->c:I

    .line 13
    .line 14
    sput-object v0, Lua/c;->d:Lua/c;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final declared-synchronized a()Lua/a;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lua/c;->b()V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lua/c;->b:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lua/c;->b:Ljava/util/ArrayList;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lua/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    .line 19
    monitor-exit p0

    .line 20
    return-object v0

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    throw v0
.end method

.method public final declared-synchronized b()V
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lua/c;->b:Ljava/util/ArrayList;

    .line 3
    .line 4
    if-nez v0, :cond_1

    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lua/c;->b:Ljava/util/ArrayList;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    :goto_0
    const/4 v1, 0x2

    .line 15
    if-ge v0, v1, :cond_1

    .line 16
    .line 17
    iget-object v1, p0, Lua/c;->b:Ljava/util/ArrayList;

    .line 18
    .line 19
    new-instance v2, Lua/a;

    .line 20
    .line 21
    monitor-enter p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 22
    :try_start_1
    iget-object v3, p0, Lua/c;->a:Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;

    .line 23
    .line 24
    if-nez v3, :cond_0

    .line 25
    .line 26
    new-instance v3, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;

    .line 27
    .line 28
    invoke-direct {v3}, Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v3, p0, Lua/c;->a:Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;

    .line 32
    .line 33
    goto :goto_1

    .line 34
    :catchall_0
    move-exception v0

    .line 35
    goto :goto_2

    .line 36
    :cond_0
    :goto_1
    iget-object v3, p0, Lua/c;->a:Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    .line 38
    :try_start_2
    monitor-exit p0

    .line 39
    invoke-direct {v2, v3}, Lua/a;-><init>(Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v1, v0, v2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 43
    .line 44
    .line 45
    add-int/lit8 v0, v0, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catchall_1
    move-exception v0

    .line 49
    goto :goto_3

    .line 50
    :goto_2
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 51
    :try_start_4
    throw v0

    .line 52
    :cond_1
    iget v0, p0, Lua/c;->c:I

    .line 53
    .line 54
    add-int/lit8 v0, v0, 0x1

    .line 55
    .line 56
    iput v0, p0, Lua/c;->c:I

    .line 57
    .line 58
    iget-object v0, p0, Lua/c;->b:Ljava/util/ArrayList;

    .line 59
    .line 60
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 61
    .line 62
    .line 63
    monitor-exit p0

    .line 64
    return-void

    .line 65
    :goto_3
    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 66
    throw v0
.end method
