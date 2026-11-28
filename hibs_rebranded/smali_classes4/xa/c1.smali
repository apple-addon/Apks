.class public final Lxa/c1;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/c1$a;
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
.field public final c:Lra/e;


# direct methods
.method public constructor <init>(Lja/l;Lra/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;",
            "Lra/e;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lxa/c1;->c:Lra/e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LGa/i;

    .line 2
    .line 3
    invoke-direct {v0}, LGa/i;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lorg/reactivestreams/Subscriber;->onSubscribe(Lorg/reactivestreams/Subscription;)V

    .line 7
    .line 8
    .line 9
    new-instance v1, Lxa/c1$a;

    .line 10
    .line 11
    iget-object v2, p0, Lxa/c1;->c:Lra/e;

    .line 12
    .line 13
    iget-object v3, p0, Lxa/a;->b:Lja/l;

    .line 14
    .line 15
    invoke-direct {v1, p1, v2, v0, v3}, Lxa/c1$a;-><init>(Lorg/reactivestreams/Subscriber;Lra/e;LGa/i;Lorg/reactivestreams/Publisher;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Lxa/c1$a;->a()V

    .line 19
    .line 20
    .line 21
    return-void
.end method
