.class public final Lua/a;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final d:Ljava/util/concurrent/atomic/AtomicInteger;


# instance fields
.field public a:Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

.field public b:I

.field public final c:Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    new-instance v1, Ljava/util/Random;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    .line 6
    .line 7
    .line 8
    const/16 v2, 0x320

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/util/Random;->nextInt(I)I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    add-int/lit8 v1, v1, 0x64

    .line 15
    .line 16
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, Lua/a;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>(Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lua/a;->b:I

    .line 6
    .line 7
    sget-object v0, Lua/a;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    iput v0, p0, Lua/a;->b:I

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lua/a;->a:Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 18
    .line 19
    iput-object p1, p0, Lua/a;->c:Lcom/apple/android/music/playback/renderer/SVAudioRendererObserver;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget-object p0, p0, Lua/a;->a:Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    const/4 p0, -0x1

    .line 6
    return p0

    .line 7
    :cond_0
    invoke-virtual {p0}, Lcom/apple/android/music/playback/renderer/SVAudioRendererV2;->getAudioSessionId()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method
