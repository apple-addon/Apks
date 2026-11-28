.class public final Lxa/J;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/J$a;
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
    iput-wide p2, p0, Lxa/J;->c:J

    .line 5
    .line 6
    iput-object p4, p0, Lxa/J;->d:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    iput-object p5, p0, Lxa/J;->e:Lja/J;

    .line 9
    .line 10
    iput-boolean p6, p0, Lxa/J;->f:Z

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
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lxa/J;->f:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v2, p1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, LPa/e;

    .line 8
    .line 9
    invoke-direct {v0, p1}, LPa/e;-><init>(Lorg/reactivestreams/Subscriber;)V

    .line 10
    .line 11
    .line 12
    move-object v2, v0

    .line 13
    :goto_0
    iget-object p1, p0, Lxa/J;->e:Lja/J;

    .line 14
    .line 15
    invoke-virtual {p1}, Lja/J;->c()Lja/J$c;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    iget-object p1, p0, Lxa/a;->b:Lja/l;

    .line 20
    .line 21
    new-instance v0, Lxa/J$a;

    .line 22
    .line 23
    iget-wide v3, p0, Lxa/J;->c:J

    .line 24
    .line 25
    iget-object v5, p0, Lxa/J;->d:Ljava/util/concurrent/TimeUnit;

    .line 26
    .line 27
    iget-boolean v7, p0, Lxa/J;->f:Z

    .line 28
    .line 29
    move-object v1, v0

    .line 30
    invoke-direct/range {v1 .. v7}, Lxa/J$a;-><init>(Lorg/reactivestreams/Subscriber;JLjava/util/concurrent/TimeUnit;Lja/J$c;Z)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v0}, Lja/l;->d6(Lja/q;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
