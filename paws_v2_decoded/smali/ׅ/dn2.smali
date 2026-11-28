.class public final Lׅ/dn2;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static К:Z

.field public static final у:Lׅ/zm0;


# instance fields
.field public final A:Ljava/lang/String;

.field public final B:Lׅ/zh2;

.field public X:Lׅ/mm;

.field public x:Lׅ/oi2;

.field public y:I

.field public final А:Lׅ/ie2;

.field public final В:Lׅ/ao1;

.field public final Х:Ljava/util/concurrent/ExecutorService;

.field public х:Ljava/lang/Long;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/zm0;

    .line 2
    .line 3
    const-string v1, "ClientCastAnalytics"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/zm0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/dn2;->у:Lׅ/zm0;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    sput-boolean v0, Lׅ/dn2;->К:Z

    .line 13
    .line 14
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lׅ/jd2;Lׅ/ao1;Lׅ/zh2;Lׅ/ie2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lׅ/dn2;->В:Lׅ/ao1;

    .line 5
    .line 6
    iput-object p4, p0, Lׅ/dn2;->B:Lׅ/zh2;

    .line 7
    .line 8
    iput-object p5, p0, Lׅ/dn2;->А:Lׅ/ie2;

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    iput p1, p0, Lׅ/dn2;->y:I

    .line 12
    .line 13
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iput-object p1, p0, Lׅ/dn2;->A:Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {}, Ljava/util/concurrent/Executors;->newCachedThreadPool()Ljava/util/concurrent/ExecutorService;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-static {p1}, Ljava/util/concurrent/Executors;->unconfigurableExecutorService(Ljava/util/concurrent/ExecutorService;)Ljava/util/concurrent/ExecutorService;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lׅ/dn2;->Х:Ljava/util/concurrent/ExecutorService;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final В(Lׅ/vq2;I)V
    .locals 2

    .line 1
    new-instance v0, Lׅ/h2;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, p2, v1, p0, p1}, Lׅ/h2;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object p1, p0, Lׅ/dn2;->Х:Ljava/util/concurrent/ExecutorService;

    .line 8
    .line 9
    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
