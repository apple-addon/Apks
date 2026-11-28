.class public final Lxa/Y1;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/Y1$a;,
        Lxa/Y1$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lxa/a<",
        "TT;TR;>;"
    }
.end annotation


# instance fields
.field public final c:Lra/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/c<",
            "-TT;-TU;+TR;>;"
        }
    .end annotation
.end field

.field public final d:Lorg/reactivestreams/Publisher;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/Publisher<",
            "+TU;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/l;Lra/c;Lorg/reactivestreams/Publisher;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;",
            "Lra/c<",
            "-TT;-TU;+TR;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TU;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lxa/Y1;->c:Lra/c;

    .line 5
    .line 6
    iput-object p3, p0, Lxa/Y1;->d:Lorg/reactivestreams/Publisher;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TR;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LPa/e;

    .line 2
    .line 3
    invoke-direct {v0, p1}, LPa/e;-><init>(Lorg/reactivestreams/Subscriber;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Lxa/Y1$b;

    .line 7
    .line 8
    iget-object v1, p0, Lxa/Y1;->c:Lra/c;

    .line 9
    .line 10
    invoke-direct {p1, v0, v1}, Lxa/Y1$b;-><init>(Lorg/reactivestreams/Subscriber;Lra/c;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p1}, LPa/e;->onSubscribe(Lorg/reactivestreams/Subscription;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lxa/Y1;->d:Lorg/reactivestreams/Publisher;

    .line 17
    .line 18
    new-instance v1, Lxa/Y1$a;

    .line 19
    .line 20
    invoke-direct {v1, p0, p1}, Lxa/Y1$a;-><init>(Lxa/Y1;Lxa/Y1$b;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, v1}, Lorg/reactivestreams/Publisher;->subscribe(Lorg/reactivestreams/Subscriber;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lxa/a;->b:Lja/l;

    .line 27
    .line 28
    invoke-virtual {v0, p1}, Lja/l;->d6(Lja/q;)V

    .line 29
    .line 30
    .line 31
    return-void
.end method
