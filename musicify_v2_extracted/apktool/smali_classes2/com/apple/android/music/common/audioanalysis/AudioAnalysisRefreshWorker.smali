.class public final Lcom/apple/android/music/common/audioanalysis/AudioAnalysisRefreshWorker;
.super Landroidx/work/Worker;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/apple/android/music/common/audioanalysis/AudioAnalysisRefreshWorker;",
        "Landroidx/work/Worker;",
        "Landroid/content/Context;",
        "context",
        "Landroidx/work/WorkerParameters;",
        "workerParameters",
        "<init>",
        "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V",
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


# instance fields
.field public final a:LUj/d;


# direct methods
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
    invoke-direct {p0, p1, p2}, Landroidx/work/Worker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    .line 12
    .line 13
    .line 14
    sget-object p1, LNj/Y;->a:LXj/c;

    .line 15
    .line 16
    sget-object p1, LXj/b;->b:LXj/b;

    .line 17
    .line 18
    invoke-static {p1}, LNj/H;->a(Lei/e;)LUj/d;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, Lcom/apple/android/music/common/audioanalysis/AudioAnalysisRefreshWorker;->a:LUj/d;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final doWork()Landroidx/work/c$a;
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/common/audioanalysis/AudioAnalysisRefreshWorker;->a:LUj/d;

    .line 2
    .line 3
    new-instance v0, LP7/a;

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-direct {v0, v1, v2}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x3

    .line 11
    invoke-static {p0, v2, v2, v0, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 12
    .line 13
    .line 14
    new-instance p0, Landroidx/work/c$a$c;

    .line 15
    .line 16
    invoke-direct {p0}, Landroidx/work/c$a$c;-><init>()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method
