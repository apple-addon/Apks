.class public final Lwg/i;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lwg/i$a;
    }
.end annotation


# static fields
.field public static final d:Lwg/i$a;


# instance fields
.field public final a:Lwg/b;

.field public final b:Lwg/b;

.field public final c:Lwg/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lwg/i$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lwg/i$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lwg/i;->d:Lwg/i$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;)V
    .locals 1

    .line 1
    const-string v0, "backgroundExecutorService"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "blockingExecutorService"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    new-instance v0, Lwg/b;

    .line 15
    .line 16
    invoke-direct {v0, p1}, Lwg/b;-><init>(Ljava/util/concurrent/ExecutorService;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lwg/i;->a:Lwg/b;

    .line 20
    .line 21
    new-instance v0, Lwg/b;

    .line 22
    .line 23
    invoke-direct {v0, p1}, Lwg/b;-><init>(Ljava/util/concurrent/ExecutorService;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lwg/i;->b:Lwg/b;

    .line 27
    .line 28
    const/4 p1, 0x0

    .line 29
    invoke-static {p1}, LVe/n;->e(Ljava/lang/Object;)LVe/F;

    .line 30
    .line 31
    .line 32
    new-instance p1, Lwg/b;

    .line 33
    .line 34
    invoke-direct {p1, p2}, Lwg/b;-><init>(Ljava/util/concurrent/ExecutorService;)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, Lwg/i;->c:Lwg/b;

    .line 38
    .line 39
    return-void
.end method

.method public static final a()V
    .locals 7

    .line 1
    sget-object v2, Lwg/i;->d:Lwg/i$a;

    .line 2
    .line 3
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v0, Lwg/c;

    .line 7
    .line 8
    const-string v5, "isBackgroundThread()Z"

    .line 9
    .line 10
    const/4 v6, 0x0

    .line 11
    const/4 v1, 0x0

    .line 12
    const-class v3, Lwg/i$a;

    .line 13
    .line 14
    const-string v4, "isBackgroundThread"

    .line 15
    .line 16
    invoke-direct/range {v0 .. v6}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sget-object v1, Lwg/d;->a:Lwg/d;

    .line 20
    .line 21
    invoke-static {v0, v1}, Lwg/i$a;->a(Loi/a;Loi/a;)V

    .line 22
    .line 23
    .line 24
    return-void
.end method
