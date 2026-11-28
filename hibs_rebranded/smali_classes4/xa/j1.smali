.class public final Lxa/j1;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/j1$a;,
        Lxa/j1$b;,
        Lxa/j1$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lxa/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final c:J

.field public final d:Ljava/util/concurrent/TimeUnit;

.field public final e:Lja/J;

.field public final f:Z


# direct methods
.method public constructor <init>(Lja/l;JLjava/util/concurrent/TimeUnit;Lja/J;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lja/J;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, Lxa/j1;->c:J

    .line 5
    .line 6
    iput-object p4, p0, Lxa/j1;->d:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    iput-object p5, p0, Lxa/j1;->e:Lja/J;

    .line 9
    .line 10
    iput-boolean p6, p0, Lxa/j1;->f:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v1, LPa/e;

    .line 2
    .line 3
    invoke-direct {v1, p1}, LPa/e;-><init>(Lorg/reactivestreams/Subscriber;)V

    .line 4
    .line 5
    .line 6
    iget-boolean p1, p0, Lxa/j1;->f:Z

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    iget-object p1, p0, Lxa/a;->b:Lja/l;

    .line 11
    .line 12
    new-instance v6, Lxa/j1$a;

    .line 13
    .line 14
    iget-wide v2, p0, Lxa/j1;->c:J

    .line 15
    .line 16
    iget-object v4, p0, Lxa/j1;->d:Ljava/util/concurrent/TimeUnit;

    .line 17
    .line 18
    iget-object v5, p0, Lxa/j1;->e:Lja/J;

    .line 19
    .line 20
    move-object v0, v6

    .line 21
    invoke-direct/range {v0 .. v5}, Lxa/j1$a;-><init>(Lorg/reactivestreams/Subscriber;JLjava/util/concurrent/TimeUnit;Lja/J;)V

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v6}, Lja/l;->d6(Lja/q;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object p1, p0, Lxa/a;->b:Lja/l;

    .line 29
    .line 30
    new-instance v6, Lxa/j1$b;

    .line 31
    .line 32
    iget-wide v2, p0, Lxa/j1;->c:J

    .line 33
    .line 34
    iget-object v4, p0, Lxa/j1;->d:Ljava/util/concurrent/TimeUnit;

    .line 35
    .line 36
    iget-object v5, p0, Lxa/j1;->e:Lja/J;

    .line 37
    .line 38
    move-object v0, v6

    .line 39
    invoke-direct/range {v0 .. v5}, Lxa/j1$b;-><init>(Lorg/reactivestreams/Subscriber;JLjava/util/concurrent/TimeUnit;Lja/J;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v6}, Lja/l;->d6(Lja/q;)V

    .line 43
    .line 44
    .line 45
    :goto_0
    return-void
.end method
