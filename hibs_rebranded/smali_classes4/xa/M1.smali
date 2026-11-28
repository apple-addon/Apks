.class public final Lxa/M1;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/M1$a;,
        Lxa/M1$b;,
        Lxa/M1$d;,
        Lxa/M1$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lxa/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final c:Lorg/reactivestreams/Publisher;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/Publisher<",
            "TU;>;"
        }
    .end annotation
.end field

.field public final d:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "TV;>;>;"
        }
    .end annotation
.end field

.field public final e:Lorg/reactivestreams/Publisher;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/l;Lorg/reactivestreams/Publisher;Lra/o;Lorg/reactivestreams/Publisher;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "TV;>;>;",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lxa/M1;->c:Lorg/reactivestreams/Publisher;

    .line 5
    .line 6
    iput-object p3, p0, Lxa/M1;->d:Lra/o;

    .line 7
    .line 8
    iput-object p4, p0, Lxa/M1;->e:Lorg/reactivestreams/Publisher;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxa/M1;->e:Lorg/reactivestreams/Publisher;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lxa/M1$d;

    .line 6
    .line 7
    iget-object v1, p0, Lxa/M1;->d:Lra/o;

    .line 8
    .line 9
    invoke-direct {v0, p1, v1}, Lxa/M1$d;-><init>(Lorg/reactivestreams/Subscriber;Lra/o;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p1, v0}, Lorg/reactivestreams/Subscriber;->onSubscribe(Lorg/reactivestreams/Subscription;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lxa/M1;->c:Lorg/reactivestreams/Publisher;

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Lxa/M1$d;->c(Lorg/reactivestreams/Publisher;)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Lxa/a;->b:Lja/l;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Lja/l;->d6(Lja/q;)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v0, Lxa/M1$b;

    .line 27
    .line 28
    iget-object v1, p0, Lxa/M1;->d:Lra/o;

    .line 29
    .line 30
    iget-object v2, p0, Lxa/M1;->e:Lorg/reactivestreams/Publisher;

    .line 31
    .line 32
    invoke-direct {v0, p1, v1, v2}, Lxa/M1$b;-><init>(Lorg/reactivestreams/Subscriber;Lra/o;Lorg/reactivestreams/Publisher;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p1, v0}, Lorg/reactivestreams/Subscriber;->onSubscribe(Lorg/reactivestreams/Subscription;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Lxa/M1;->c:Lorg/reactivestreams/Publisher;

    .line 39
    .line 40
    invoke-virtual {v0, p1}, Lxa/M1$b;->j(Lorg/reactivestreams/Publisher;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lxa/a;->b:Lja/l;

    .line 44
    .line 45
    invoke-virtual {p1, v0}, Lja/l;->d6(Lja/q;)V

    .line 46
    .line 47
    .line 48
    :goto_0
    return-void
.end method
