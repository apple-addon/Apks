.class public final Lxa/p0;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/p0$c;,
        Lxa/p0$d;,
        Lxa/p0$a;,
        Lxa/p0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T",
        "Left:Ljava/lang/Object;",
        "TRight:",
        "Ljava/lang/Object;",
        "T",
        "LeftEnd:Ljava/lang/Object;",
        "TRightEnd:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lxa/a<",
        "TT",
        "Left;",
        "TR;>;"
    }
.end annotation


# instance fields
.field public final c:Lorg/reactivestreams/Publisher;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/Publisher<",
            "+TTRight;>;"
        }
    .end annotation
.end field

.field public final d:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TT",
            "Left;",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "TT",
            "LeftEnd;",
            ">;>;"
        }
    .end annotation
.end field

.field public final e:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TTRight;+",
            "Lorg/reactivestreams/Publisher<",
            "TTRightEnd;>;>;"
        }
    .end annotation
.end field

.field public final f:Lra/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/c<",
            "-TT",
            "Left;",
            "-",
            "Lja/l<",
            "TTRight;>;+TR;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/l;Lorg/reactivestreams/Publisher;Lra/o;Lra/o;Lra/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT",
            "Left;",
            ">;",
            "Lorg/reactivestreams/Publisher<",
            "+TTRight;>;",
            "Lra/o<",
            "-TT",
            "Left;",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "TT",
            "LeftEnd;",
            ">;>;",
            "Lra/o<",
            "-TTRight;+",
            "Lorg/reactivestreams/Publisher<",
            "TTRightEnd;>;>;",
            "Lra/c<",
            "-TT",
            "Left;",
            "-",
            "Lja/l<",
            "TTRight;>;+TR;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lxa/p0;->c:Lorg/reactivestreams/Publisher;

    .line 5
    .line 6
    iput-object p3, p0, Lxa/p0;->d:Lra/o;

    .line 7
    .line 8
    iput-object p4, p0, Lxa/p0;->e:Lra/o;

    .line 9
    .line 10
    iput-object p5, p0, Lxa/p0;->f:Lra/c;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TR;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/p0$a;

    .line 2
    .line 3
    iget-object v1, p0, Lxa/p0;->d:Lra/o;

    .line 4
    .line 5
    iget-object v2, p0, Lxa/p0;->e:Lra/o;

    .line 6
    .line 7
    iget-object v3, p0, Lxa/p0;->f:Lra/c;

    .line 8
    .line 9
    invoke-direct {v0, p1, v1, v2, v3}, Lxa/p0$a;-><init>(Lorg/reactivestreams/Subscriber;Lra/o;Lra/o;Lra/c;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {p1, v0}, Lorg/reactivestreams/Subscriber;->onSubscribe(Lorg/reactivestreams/Subscription;)V

    .line 13
    .line 14
    .line 15
    new-instance p1, Lxa/p0$d;

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-direct {p1, v0, v1}, Lxa/p0$d;-><init>(Lxa/p0$b;Z)V

    .line 19
    .line 20
    .line 21
    iget-object v1, v0, Lxa/p0$a;->d:Loa/b;

    .line 22
    .line 23
    invoke-virtual {v1, p1}, Loa/b;->c(Loa/c;)Z

    .line 24
    .line 25
    .line 26
    new-instance v1, Lxa/p0$d;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    invoke-direct {v1, v0, v2}, Lxa/p0$d;-><init>(Lxa/p0$b;Z)V

    .line 30
    .line 31
    .line 32
    iget-object v0, v0, Lxa/p0$a;->d:Loa/b;

    .line 33
    .line 34
    invoke-virtual {v0, v1}, Loa/b;->c(Loa/c;)Z

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lxa/a;->b:Lja/l;

    .line 38
    .line 39
    invoke-virtual {v0, p1}, Lja/l;->d6(Lja/q;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, Lxa/p0;->c:Lorg/reactivestreams/Publisher;

    .line 43
    .line 44
    invoke-interface {p1, v1}, Lorg/reactivestreams/Publisher;->subscribe(Lorg/reactivestreams/Subscriber;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method
