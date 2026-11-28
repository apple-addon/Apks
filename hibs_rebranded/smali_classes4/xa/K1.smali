.class public final Lxa/K1;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/K1$a;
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
    iput-wide p2, p0, Lxa/K1;->c:J

    .line 5
    .line 6
    iput-object p4, p0, Lxa/K1;->d:Ljava/util/concurrent/TimeUnit;

    .line 7
    .line 8
    iput-object p5, p0, Lxa/K1;->e:Lja/J;

    .line 9
    .line 10
    iput-boolean p6, p0, Lxa/K1;->f:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxa/a;->b:Lja/l;

    .line 2
    .line 3
    new-instance v8, Lxa/K1$a;

    .line 4
    .line 5
    iget-wide v3, p0, Lxa/K1;->c:J

    .line 6
    .line 7
    iget-object v5, p0, Lxa/K1;->d:Ljava/util/concurrent/TimeUnit;

    .line 8
    .line 9
    iget-object v1, p0, Lxa/K1;->e:Lja/J;

    .line 10
    .line 11
    invoke-virtual {v1}, Lja/J;->c()Lja/J$c;

    .line 12
    .line 13
    .line 14
    move-result-object v6

    .line 15
    iget-boolean v7, p0, Lxa/K1;->f:Z

    .line 16
    .line 17
    move-object v1, v8

    .line 18
    move-object v2, p1

    .line 19
    invoke-direct/range {v1 .. v7}, Lxa/K1$a;-><init>(Lorg/reactivestreams/Subscriber;JLjava/util/concurrent/TimeUnit;Lja/J$c;Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v8}, Lja/l;->d6(Lja/q;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
