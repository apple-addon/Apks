.class public final Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;
.super Landroidx/work/CoroutineWorker;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\u0008H\u0096@\u00a2\u0006\u0004\u0008\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0003\u0010\u000b\u001a\u0004\u0008\u000c\u0010\r\"\u0004\u0008\u000e\u0010\u000fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012\"\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;",
        "Landroidx/work/CoroutineWorker;",
        "Landroid/content/Context;",
        "context",
        "Landroidx/work/WorkerParameters;",
        "workerParameters",
        "<init>",
        "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V",
        "Landroidx/work/c$a;",
        "doWork",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroid/content/Context;",
        "getContext",
        "()Landroid/content/Context;",
        "setContext",
        "(Landroid/content/Context;)V",
        "Landroidx/work/WorkerParameters;",
        "getWorkerParameters",
        "()Landroidx/work/WorkerParameters;",
        "setWorkerParameters",
        "(Landroidx/work/WorkerParameters;)V",
        "Companion",
        "app_fuseRelease"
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
.field public static final $stable:I

.field public static final Companion:Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker$Companion;

.field private static REPEAT_DOWNLOAD_DAYS:J

.field private static TAG:Ljava/lang/String;


# instance fields
.field private context:Landroid/content/Context;

.field private workerParameters:Landroidx/work/WorkerParameters;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;->Companion:Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker$Companion;

    .line 8
    .line 9
    const/16 v0, 0x8

    .line 10
    .line 11
    sput v0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;->$stable:I

    .line 12
    .line 13
    const-string v0, "EmojiWebCollectorWorker"

    .line 14
    .line 15
    sput-object v0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;->TAG:Ljava/lang/String;

    .line 16
    .line 17
    const-wide/16 v0, 0x1e

    .line 18
    .line 19
    sput-wide v0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;->REPEAT_DOWNLOAD_DAYS:J

    .line 20
    .line 21
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 1

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "workerParameters"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;->context:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;->workerParameters:Landroidx/work/WorkerParameters;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic access$getREPEAT_DOWNLOAD_DAYS$cp()J
    .locals 2

    .line 1
    sget-wide v0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;->REPEAT_DOWNLOAD_DAYS:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public static final synthetic access$getTAG$cp()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$setREPEAT_DOWNLOAD_DAYS$cp(J)V
    .locals 0

    .line 1
    sput-wide p0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;->REPEAT_DOWNLOAD_DAYS:J

    .line 2
    .line 3
    return-void
.end method

.method public static final synthetic access$setTAG$cp(Ljava/lang/String;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;->TAG:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public doWork(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/work/c$a;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker$doWork$1;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker$doWork$1;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker$doWork$1;->label:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker$doWork$1;->label:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker$doWork$1;

    .line 21
    .line 22
    invoke-direct {v0, p0, p1}, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker$doWork$1;-><init>(Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p1, v0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker$doWork$1;->result:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker$doWork$1;->label:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance p1, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;

    .line 52
    .line 53
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;->context:Landroid/content/Context;

    .line 54
    .line 55
    const/4 v2, 0x2

    .line 56
    const/4 v4, 0x0

    .line 57
    invoke-direct {p1, p0, v4, v2, v4}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;-><init>(Landroid/content/Context;Lcom/apple/android/music/data/emoji/remote/EmojiCollector;ILkotlin/jvm/internal/g;)V

    .line 58
    .line 59
    .line 60
    :try_start_1
    sget-object p0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;->TAG:Ljava/lang/String;

    .line 61
    .line 62
    const-string v2, "EmojiWebCollectorWorker::doWork() Importing emoji from worker"

    .line 63
    .line 64
    invoke-static {p0, v2}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    iput v3, v0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker$doWork$1;->label:I

    .line 68
    .line 69
    const/4 p0, 0x0

    .line 70
    invoke-virtual {p1, p0, v0}, Lcom/apple/android/music/data/emoji/repository/EmojiRepositoryImpl;->importEmojis(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    if-ne p0, v1, :cond_3

    .line 75
    .line 76
    return-object v1

    .line 77
    :cond_3
    :goto_1
    new-instance p0, Landroidx/work/c$a$c;

    .line 78
    .line 79
    invoke-direct {p0}, Landroidx/work/c$a$c;-><init>()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 80
    .line 81
    .line 82
    return-object p0

    .line 83
    :catch_0
    move-exception p0

    .line 84
    sget-object p1, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;->TAG:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    new-instance v0, Ljava/lang/StringBuilder;

    .line 91
    .line 92
    const-string v1, "EmojiWebCollectorWorker::doWork() error while importing emoji in worker, "

    .line 93
    .line 94
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object p0

    .line 104
    invoke-static {p1, p0}, Lcom/google/android/exoplayer2/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    new-instance p0, Landroidx/work/c$a$b;

    .line 108
    .line 109
    invoke-direct {p0}, Landroidx/work/c$a$b;-><init>()V

    .line 110
    .line 111
    .line 112
    return-object p0
.end method

.method public final getContext()Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;->context:Landroid/content/Context;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getWorkerParameters()Landroidx/work/WorkerParameters;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;->workerParameters:Landroidx/work/WorkerParameters;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setContext(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;->context:Landroid/content/Context;

    .line 7
    .line 8
    return-void
.end method

.method public final setWorkerParameters(Landroidx/work/WorkerParameters;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/data/emoji/worker/EmojiWebCollectorWorker;->workerParameters:Landroidx/work/WorkerParameters;

    .line 7
    .line 8
    return-void
.end method
