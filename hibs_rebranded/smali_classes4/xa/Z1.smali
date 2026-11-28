.class public final Lxa/Z1;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/Z1$a;,
        Lxa/Z1$c;,
        Lxa/Z1$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lxa/a<",
        "TT;TR;>;"
    }
.end annotation


# instance fields
.field public final c:[Lorg/reactivestreams/Publisher;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lorg/reactivestreams/Publisher<",
            "*>;"
        }
    .end annotation

    .annotation build Lna/g;
    .end annotation
.end field

.field public final d:Ljava/lang/Iterable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Iterable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "*>;>;"
        }
    .end annotation

    .annotation build Lna/g;
    .end annotation
.end field

.field public final e:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/l;Ljava/lang/Iterable;Lra/o;)V
    .locals 0
    .param p1    # Lja/l;
        .annotation build Lna/f;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Iterable;
        .annotation build Lna/f;
        .end annotation
    .end param
    .param p3    # Lra/o;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;",
            "Ljava/lang/Iterable<",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "*>;>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "TR;>;)V"
        }
    .end annotation

    .line 5
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lxa/Z1;->c:[Lorg/reactivestreams/Publisher;

    .line 7
    iput-object p2, p0, Lxa/Z1;->d:Ljava/lang/Iterable;

    .line 8
    iput-object p3, p0, Lxa/Z1;->e:Lra/o;

    return-void
.end method

.method public constructor <init>(Lja/l;[Lorg/reactivestreams/Publisher;Lra/o;)V
    .locals 0
    .param p1    # Lja/l;
        .annotation build Lna/f;
        .end annotation
    .end param
    .param p2    # [Lorg/reactivestreams/Publisher;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;[",
            "Lorg/reactivestreams/Publisher<",
            "*>;",
            "Lra/o<",
            "-[",
            "Ljava/lang/Object;",
            "TR;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    iput-object p2, p0, Lxa/Z1;->c:[Lorg/reactivestreams/Publisher;

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Lxa/Z1;->d:Ljava/lang/Iterable;

    .line 4
    iput-object p3, p0, Lxa/Z1;->e:Lra/o;

    return-void
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TR;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxa/Z1;->c:[Lorg/reactivestreams/Publisher;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    const/16 v0, 0x8

    .line 6
    .line 7
    new-array v0, v0, [Lorg/reactivestreams/Publisher;

    .line 8
    .line 9
    :try_start_0
    iget-object v1, p0, Lxa/Z1;->d:Ljava/lang/Iterable;

    .line 10
    .line 11
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-eqz v3, :cond_2

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    check-cast v3, Lorg/reactivestreams/Publisher;

    .line 27
    .line 28
    array-length v4, v0

    .line 29
    if-ne v2, v4, :cond_0

    .line 30
    .line 31
    shr-int/lit8 v4, v2, 0x1

    .line 32
    .line 33
    add-int/2addr v4, v2

    .line 34
    invoke-static {v0, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, [Lorg/reactivestreams/Publisher;

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :catchall_0
    move-exception v0

    .line 42
    goto :goto_2

    .line 43
    :cond_0
    :goto_1
    add-int/lit8 v4, v2, 0x1

    .line 44
    .line 45
    aput-object v3, v0, v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    move v2, v4

    .line 48
    goto :goto_0

    .line 49
    :goto_2
    invoke-static {v0}, Lpa/b;->b(Ljava/lang/Throwable;)V

    .line 50
    .line 51
    .line 52
    invoke-static {v0, p1}, LGa/g;->b(Ljava/lang/Throwable;Lorg/reactivestreams/Subscriber;)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_1
    array-length v2, v0

    .line 57
    :cond_2
    if-nez v2, :cond_3

    .line 58
    .line 59
    new-instance v0, Lxa/C0;

    .line 60
    .line 61
    iget-object v1, p0, Lxa/a;->b:Lja/l;

    .line 62
    .line 63
    new-instance v2, Lxa/Z1$a;

    .line 64
    .line 65
    invoke-direct {v2, p0}, Lxa/Z1$a;-><init>(Lxa/Z1;)V

    .line 66
    .line 67
    .line 68
    invoke-direct {v0, v1, v2}, Lxa/C0;-><init>(Lja/l;Lra/o;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, p1}, Lxa/C0;->e6(Lorg/reactivestreams/Subscriber;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_3
    new-instance v1, Lxa/Z1$b;

    .line 76
    .line 77
    iget-object v3, p0, Lxa/Z1;->e:Lra/o;

    .line 78
    .line 79
    invoke-direct {v1, p1, v3, v2}, Lxa/Z1$b;-><init>(Lorg/reactivestreams/Subscriber;Lra/o;I)V

    .line 80
    .line 81
    .line 82
    invoke-interface {p1, v1}, Lorg/reactivestreams/Subscriber;->onSubscribe(Lorg/reactivestreams/Subscription;)V

    .line 83
    .line 84
    .line 85
    invoke-virtual {v1, v0, v2}, Lxa/Z1$b;->e([Lorg/reactivestreams/Publisher;I)V

    .line 86
    .line 87
    .line 88
    iget-object p1, p0, Lxa/a;->b:Lja/l;

    .line 89
    .line 90
    invoke-virtual {p1, v1}, Lja/l;->d6(Lja/q;)V

    .line 91
    .line 92
    .line 93
    return-void
.end method
