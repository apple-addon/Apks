.class public final Lxa/v0;
.super Lja/l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/v0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lja/l<",
        "Ljava/lang/Long;",
        ">;"
    }
.end annotation


# instance fields
.field public final b:Lja/J;

.field public final c:J

.field public final d:J

.field public final e:J

.field public final f:J

.field public final g:Ljava/util/concurrent/TimeUnit;


# direct methods
.method public constructor <init>(JJJJLjava/util/concurrent/TimeUnit;Lja/J;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lja/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p5, p0, Lxa/v0;->e:J

    .line 5
    .line 6
    iput-wide p7, p0, Lxa/v0;->f:J

    .line 7
    .line 8
    iput-object p9, p0, Lxa/v0;->g:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p10, p0, Lxa/v0;->b:Lja/J;

    .line 11
    .line 12
    iput-wide p1, p0, Lxa/v0;->c:J

    .line 13
    .line 14
    iput-wide p3, p0, Lxa/v0;->d:J

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v7, Lxa/v0$a;

    .line 2
    .line 3
    iget-wide v2, p0, Lxa/v0;->c:J

    .line 4
    .line 5
    iget-wide v4, p0, Lxa/v0;->d:J

    .line 6
    .line 7
    move-object v0, v7

    .line 8
    move-object v1, p1

    .line 9
    invoke-direct/range {v0 .. v5}, Lxa/v0$a;-><init>(Lorg/reactivestreams/Subscriber;JJ)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p1, v7}, Lorg/reactivestreams/Subscriber;->onSubscribe(Lorg/reactivestreams/Subscription;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lxa/v0;->b:Lja/J;

    .line 16
    .line 17
    instance-of p1, v0, LEa/s;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Lja/J;->c()Lja/J$c;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v7, v0}, Lxa/v0$a;->a(Loa/c;)V

    .line 26
    .line 27
    .line 28
    iget-wide v2, p0, Lxa/v0;->e:J

    .line 29
    .line 30
    iget-wide v4, p0, Lxa/v0;->f:J

    .line 31
    .line 32
    iget-object v6, p0, Lxa/v0;->g:Ljava/util/concurrent/TimeUnit;

    .line 33
    .line 34
    move-object v1, v7

    .line 35
    invoke-virtual/range {v0 .. v6}, Lja/J$c;->d(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Loa/c;

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    iget-wide v2, p0, Lxa/v0;->e:J

    .line 40
    .line 41
    iget-wide v4, p0, Lxa/v0;->f:J

    .line 42
    .line 43
    iget-object v6, p0, Lxa/v0;->g:Ljava/util/concurrent/TimeUnit;

    .line 44
    .line 45
    move-object v1, v7

    .line 46
    invoke-virtual/range {v0 .. v6}, Lja/J;->g(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Loa/c;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {v7, p1}, Lxa/v0$a;->a(Loa/c;)V

    .line 51
    .line 52
    .line 53
    :goto_0
    return-void
.end method
