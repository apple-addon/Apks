.class public final Lxa/g1;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/g1$a;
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
.field public final c:Lra/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field public final d:J


# direct methods
.method public constructor <init>(Lja/l;JLra/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;J",
            "Lra/r<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, Lxa/g1;->c:Lra/r;

    .line 5
    .line 6
    iput-wide p2, p0, Lxa/g1;->d:J

    .line 7
    .line 8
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
    new-instance v5, LGa/i;

    .line 2
    .line 3
    invoke-direct {v5}, LGa/i;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v5}, Lorg/reactivestreams/Subscriber;->onSubscribe(Lorg/reactivestreams/Subscription;)V

    .line 7
    .line 8
    .line 9
    new-instance v7, Lxa/g1$a;

    .line 10
    .line 11
    iget-wide v2, p0, Lxa/g1;->d:J

    .line 12
    .line 13
    iget-object v4, p0, Lxa/g1;->c:Lra/r;

    .line 14
    .line 15
    iget-object v6, p0, Lxa/a;->b:Lja/l;

    .line 16
    .line 17
    move-object v0, v7

    .line 18
    move-object v1, p1

    .line 19
    invoke-direct/range {v0 .. v6}, Lxa/g1$a;-><init>(Lorg/reactivestreams/Subscriber;JLra/r;LGa/i;Lorg/reactivestreams/Publisher;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v7}, Lxa/g1$a;->a()V

    .line 23
    .line 24
    .line 25
    return-void
.end method
