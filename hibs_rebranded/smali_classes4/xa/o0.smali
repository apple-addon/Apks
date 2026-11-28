.class public final Lxa/o0;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/o0$d;,
        Lxa/o0$c;,
        Lxa/o0$a;,
        Lxa/o0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lxa/a<",
        "TT;",
        "Lqa/b<",
        "TK;TV;>;>;"
    }
.end annotation


# instance fields
.field public final c:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TT;+TK;>;"
        }
    .end annotation
.end field

.field public final d:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TT;+TV;>;"
        }
    .end annotation
.end field

.field public final e:I

.field public final f:Z

.field public final g:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-",
            "Lra/g<",
            "Ljava/lang/Object;",
            ">;+",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/l;Lra/o;Lra/o;IZLra/o;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;",
            "Lra/o<",
            "-TT;+TK;>;",
            "Lra/o<",
            "-TT;+TV;>;IZ",
            "Lra/o<",
            "-",
            "Lra/g<",
            "Ljava/lang/Object;",
            ">;+",
            "Ljava/util/Map<",
            "TK;",
            "Ljava/lang/Object;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lxa/o0;->c:Lra/o;

    .line 5
    .line 6
    iput-object p3, p0, Lxa/o0;->d:Lra/o;

    .line 7
    .line 8
    iput p4, p0, Lxa/o0;->e:I

    .line 9
    .line 10
    iput-boolean p5, p0, Lxa/o0;->f:Z

    .line 11
    .line 12
    iput-object p6, p0, Lxa/o0;->g:Lra/o;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-",
            "Lqa/b<",
            "TK;TV;>;>;)V"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Lxa/o0;->g:Lra/o;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    move-object v8, v0

    .line 12
    move-object v9, v1

    .line 13
    goto :goto_1

    .line 14
    :catch_0
    move-exception v0

    .line 15
    goto :goto_2

    .line 16
    :cond_0
    new-instance v1, Ljava/util/concurrent/ConcurrentLinkedQueue;

    .line 17
    .line 18
    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentLinkedQueue;-><init>()V

    .line 19
    .line 20
    .line 21
    new-instance v0, Lxa/o0$a;

    .line 22
    .line 23
    invoke-direct {v0, v1}, Lxa/o0$a;-><init>(Ljava/util/Queue;)V

    .line 24
    .line 25
    .line 26
    iget-object v2, p0, Lxa/o0;->g:Lra/o;

    .line 27
    .line 28
    invoke-interface {v2, v0}, Lra/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Ljava/util/Map;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :goto_1
    new-instance v0, Lxa/o0$b;

    .line 36
    .line 37
    iget-object v4, p0, Lxa/o0;->c:Lra/o;

    .line 38
    .line 39
    iget-object v5, p0, Lxa/o0;->d:Lra/o;

    .line 40
    .line 41
    iget v6, p0, Lxa/o0;->e:I

    .line 42
    .line 43
    iget-boolean v7, p0, Lxa/o0;->f:Z

    .line 44
    .line 45
    move-object v2, v0

    .line 46
    move-object v3, p1

    .line 47
    invoke-direct/range {v2 .. v9}, Lxa/o0$b;-><init>(Lorg/reactivestreams/Subscriber;Lra/o;Lra/o;IZLjava/util/Map;Ljava/util/Queue;)V

    .line 48
    .line 49
    .line 50
    iget-object p1, p0, Lxa/a;->b:Lja/l;

    .line 51
    .line 52
    invoke-virtual {p1, v0}, Lja/l;->d6(Lja/q;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :goto_2
    invoke-static {v0}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    sget-object v1, LHa/h;->a:LHa/h;

    .line 60
    .line 61
    invoke-interface {p1, v1}, Lorg/reactivestreams/Subscriber;->onSubscribe(Lorg/reactivestreams/Subscription;)V

    .line 62
    .line 63
    .line 64
    invoke-interface {p1, v0}, Lorg/reactivestreams/Subscriber;->onError(Ljava/lang/Throwable;)V

    .line 65
    .line 66
    .line 67
    return-void
.end method
