.class public final Lxa/U1;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/U1$a;,
        Lxa/U1$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "B:",
        "Ljava/lang/Object;",
        ">",
        "Lxa/a<",
        "TT;",
        "Lja/l<",
        "TT;>;>;"
    }
.end annotation


# instance fields
.field public final c:Lorg/reactivestreams/Publisher;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/Publisher<",
            "TB;>;"
        }
    .end annotation
.end field

.field public final d:I


# direct methods
.method public constructor <init>(Lja/l;Lorg/reactivestreams/Publisher;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;",
            "Lorg/reactivestreams/Publisher<",
            "TB;>;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lxa/U1;->c:Lorg/reactivestreams/Publisher;

    .line 5
    .line 6
    iput p3, p0, Lxa/U1;->d:I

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
            "-",
            "Lja/l<",
            "TT;>;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/U1$b;

    .line 2
    .line 3
    iget v1, p0, Lxa/U1;->d:I

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Lxa/U1$b;-><init>(Lorg/reactivestreams/Subscriber;I)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lorg/reactivestreams/Subscriber;->onSubscribe(Lorg/reactivestreams/Subscription;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Lxa/U1$b;->d()V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lxa/U1;->c:Lorg/reactivestreams/Publisher;

    .line 15
    .line 16
    iget-object v1, v0, Lxa/U1$b;->c:Lxa/U1$a;

    .line 17
    .line 18
    invoke-interface {p1, v1}, Lorg/reactivestreams/Publisher;->subscribe(Lorg/reactivestreams/Subscriber;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lxa/a;->b:Lja/l;

    .line 22
    .line 23
    invoke-virtual {p1, v0}, Lja/l;->d6(Lja/q;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
