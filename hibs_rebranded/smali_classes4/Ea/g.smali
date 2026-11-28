.class public final LEa/g;
.super Lja/J;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LEa/g$c;,
        LEa/g$b;,
        LEa/g$a;
    }
.end annotation


# static fields
.field public static final d:Ljava/lang/String; = "RxCachedThreadScheduler"

.field public static final e:LEa/k;

.field public static final f:Ljava/lang/String; = "RxCachedWorkerPoolEvictor"

.field public static final g:LEa/k;

.field public static final h:J = 0x3cL

.field public static final i:Ljava/util/concurrent/TimeUnit;

.field public static final j:LEa/g$c;

.field public static final k:Ljava/lang/String; = "rx2.io-priority"

.field public static final l:LEa/g$a;


# instance fields
.field public final b:Ljava/util/concurrent/ThreadFactory;

.field public final c:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "LEa/g$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 2
    .line 3
    sput-object v0, LEa/g;->i:Ljava/util/concurrent/TimeUnit;

    .line 4
    .line 5
    new-instance v0, LEa/g$c;

    .line 6
    .line 7
    new-instance v1, LEa/k;

    .line 8
    .line 9
    const-string v2, "RxCachedThreadSchedulerShutdown"

    .line 10
    .line 11
    invoke-direct {v1, v2}, LEa/k;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-direct {v0, v1}, LEa/g$c;-><init>(Ljava/util/concurrent/ThreadFactory;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LEa/g;->j:LEa/g$c;

    .line 18
    .line 19
    invoke-virtual {v0}, LEa/i;->dispose()V

    .line 20
    .line 21
    .line 22
    const-string v0, "rx2.io-priority"

    .line 23
    .line 24
    const/4 v1, 0x5

    .line 25
    invoke-static {v0, v1}, Ljava/lang/Integer;->getInteger(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const/16 v1, 0xa

    .line 34
    .line 35
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    const/4 v1, 0x1

    .line 40
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    new-instance v1, LEa/k;

    .line 45
    .line 46
    const-string v2, "RxCachedThreadScheduler"

    .line 47
    .line 48
    invoke-direct {v1, v2, v0}, LEa/k;-><init>(Ljava/lang/String;I)V

    .line 49
    .line 50
    .line 51
    sput-object v1, LEa/g;->e:LEa/k;

    .line 52
    .line 53
    new-instance v2, LEa/k;

    .line 54
    .line 55
    const-string v3, "RxCachedWorkerPoolEvictor"

    .line 56
    .line 57
    invoke-direct {v2, v3, v0}, LEa/k;-><init>(Ljava/lang/String;I)V

    .line 58
    .line 59
    .line 60
    sput-object v2, LEa/g;->g:LEa/k;

    .line 61
    .line 62
    new-instance v0, LEa/g$a;

    .line 63
    .line 64
    const-wide/16 v2, 0x0

    .line 65
    .line 66
    const/4 v4, 0x0

    .line 67
    invoke-direct {v0, v2, v3, v4, v1}, LEa/g$a;-><init>(JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ThreadFactory;)V

    .line 68
    .line 69
    .line 70
    sput-object v0, LEa/g;->l:LEa/g$a;

    .line 71
    .line 72
    invoke-virtual {v0}, LEa/g$a;->e()V

    .line 73
    .line 74
    .line 75
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    sget-object v0, LEa/g;->e:LEa/k;

    invoke-direct {p0, v0}, LEa/g;-><init>(Ljava/util/concurrent/ThreadFactory;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/ThreadFactory;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Lja/J;-><init>()V

    .line 3
    iput-object p1, p0, LEa/g;->b:Ljava/util/concurrent/ThreadFactory;

    .line 4
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v0, LEa/g;->l:LEa/g$a;

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, LEa/g;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 5
    invoke-virtual {p0}, LEa/g;->i()V

    return-void
.end method


# virtual methods
.method public c()Lja/J$c;
    .locals 2
    .annotation build Lna/f;
    .end annotation

    .line 1
    new-instance v0, LEa/g$b;

    .line 2
    .line 3
    iget-object v1, p0, LEa/g;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, LEa/g$a;

    .line 10
    .line 11
    invoke-direct {v0, v1}, LEa/g$b;-><init>(LEa/g$a;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public h()V
    .locals 3

    .line 1
    :cond_0
    iget-object v0, p0, LEa/g;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LEa/g$a;

    .line 8
    .line 9
    sget-object v1, LEa/g;->l:LEa/g$a;

    .line 10
    .line 11
    if-ne v0, v1, :cond_1

    .line 12
    .line 13
    return-void

    .line 14
    :cond_1
    iget-object v2, p0, LEa/g;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 15
    .line 16
    invoke-static {v2, v0, v1}, Landroidx/lifecycle/v;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, LEa/g$a;->e()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public i()V
    .locals 5

    .line 1
    new-instance v0, LEa/g$a;

    .line 2
    .line 3
    sget-object v1, LEa/g;->i:Ljava/util/concurrent/TimeUnit;

    .line 4
    .line 5
    iget-object v2, p0, LEa/g;->b:Ljava/util/concurrent/ThreadFactory;

    .line 6
    .line 7
    const-wide/16 v3, 0x3c

    .line 8
    .line 9
    invoke-direct {v0, v3, v4, v1, v2}, LEa/g$a;-><init>(JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ThreadFactory;)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, LEa/g;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 13
    .line 14
    sget-object v2, LEa/g;->l:LEa/g$a;

    .line 15
    .line 16
    invoke-static {v1, v2, v0}, Landroidx/lifecycle/v;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, LEa/g$a;->e()V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public k()I
    .locals 1

    .line 1
    iget-object v0, p0, LEa/g;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LEa/g$a;

    .line 8
    .line 9
    iget-object v0, v0, LEa/g$a;->c:Loa/b;

    .line 10
    .line 11
    invoke-virtual {v0}, Loa/b;->g()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    return v0
.end method
