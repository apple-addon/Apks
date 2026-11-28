.class public final Lo9/d;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static a:Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache;

.field public static final b:Lo9/d$a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lo9/d$a;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x4

    .line 5
    invoke-direct {v0, v1, v2}, Lh5/a;-><init>(II)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lo9/d;->b:Lo9/d$a;

    .line 9
    .line 10
    return-void
.end method

.method public static final a()Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache;
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const-class v2, Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache;

    .line 4
    .line 5
    sget-object v3, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 6
    .line 7
    invoke-virtual {v3, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    monitor-enter v2

    .line 12
    :try_start_0
    sget-object v3, Lo9/d;->a:Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache;

    .line 13
    .line 14
    if-nez v3, :cond_0

    .line 15
    .line 16
    invoke-static {}, LOc/c;->h()Llb/a;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v3}, Llb/a;->a()LCk/b0;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    iget-object v3, v3, LCk/b0;->a:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v3, Landroid/content/Context;

    .line 27
    .line 28
    const-class v4, Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache;

    .line 29
    .line 30
    const-string v5, "AudioAnalysisDB"

    .line 31
    .line 32
    invoke-static {v3, v4, v5}, Landroidx/room/t;->a(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)Landroidx/room/w$a;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    new-array v4, v1, [Lh5/a;

    .line 37
    .line 38
    sget-object v5, Lo9/d;->b:Lo9/d$a;

    .line 39
    .line 40
    aput-object v5, v4, v0

    .line 41
    .line 42
    invoke-virtual {v3, v4}, Landroidx/room/w$a;->a([Lh5/a;)V

    .line 43
    .line 44
    .line 45
    iput-boolean v0, v3, Landroidx/room/w$a;->p:Z

    .line 46
    .line 47
    iput-boolean v1, v3, Landroidx/room/w$a;->q:Z

    .line 48
    .line 49
    invoke-virtual {v3}, Landroidx/room/w$a;->b()Landroidx/room/w;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache;

    .line 54
    .line 55
    sput-object v0, Lo9/d;->a:Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache;

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :catchall_0
    move-exception v0

    .line 59
    goto :goto_1

    .line 60
    :cond_0
    :goto_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    .line 62
    monitor-exit v2

    .line 63
    sget-object v0, Lo9/d;->a:Lcom/apple/android/music/mediaapi/audioanalysis/cache/AudioAnalysisCache;

    .line 64
    .line 65
    if-eqz v0, :cond_1

    .line 66
    .line 67
    return-object v0

    .line 68
    :cond_1
    const-string v0, "INSTANCE"

    .line 69
    .line 70
    invoke-static {v0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    const/4 v0, 0x0

    .line 74
    throw v0

    .line 75
    :goto_1
    monitor-exit v2

    .line 76
    throw v0
.end method
