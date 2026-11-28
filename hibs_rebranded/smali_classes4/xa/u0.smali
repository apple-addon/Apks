.class public final Lxa/u0;
.super Lja/l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/u0$a;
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

.field public final e:Ljava/util/concurrent/TimeUnit;


# direct methods
.method public constructor <init>(JJLjava/util/concurrent/TimeUnit;Lja/J;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lja/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lxa/u0;->c:J

    .line 5
    .line 6
    iput-wide p3, p0, Lxa/u0;->d:J

    .line 7
    .line 8
    iput-object p5, p0, Lxa/u0;->e:Ljava/util/concurrent/TimeUnit;

    .line 9
    .line 10
    iput-object p6, p0, Lxa/u0;->b:Lja/J;

    .line 11
    .line 12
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
    new-instance v7, Lxa/u0$a;

    .line 2
    .line 3
    invoke-direct {v7, p1}, Lxa/u0$a;-><init>(Lorg/reactivestreams/Subscriber;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v7}, Lorg/reactivestreams/Subscriber;->onSubscribe(Lorg/reactivestreams/Subscription;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lxa/u0;->b:Lja/J;

    .line 10
    .line 11
    instance-of p1, v0, LEa/s;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lja/J;->c()Lja/J$c;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v7, v0}, Lxa/u0$a;->a(Loa/c;)V

    .line 20
    .line 21
    .line 22
    iget-wide v2, p0, Lxa/u0;->c:J

    .line 23
    .line 24
    iget-wide v4, p0, Lxa/u0;->d:J

    .line 25
    .line 26
    iget-object v6, p0, Lxa/u0;->e:Ljava/util/concurrent/TimeUnit;

    .line 27
    .line 28
    move-object v1, v7

    .line 29
    invoke-virtual/range {v0 .. v6}, Lja/J$c;->d(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Loa/c;

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-wide v2, p0, Lxa/u0;->c:J

    .line 34
    .line 35
    iget-wide v4, p0, Lxa/u0;->d:J

    .line 36
    .line 37
    iget-object v6, p0, Lxa/u0;->e:Ljava/util/concurrent/TimeUnit;

    .line 38
    .line 39
    move-object v1, v7

    .line 40
    invoke-virtual/range {v0 .. v6}, Lja/J;->g(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Loa/c;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {v7, p1}, Lxa/u0$a;->a(Loa/c;)V

    .line 45
    .line 46
    .line 47
    :goto_0
    return-void
.end method
