.class public final Lxa/K$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxa/K;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/K$a$b;,
        Lxa/K$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/q<",
        "TU;>;"
    }
.end annotation


# instance fields
.field public final a:LGa/i;

.field public final b:Lorg/reactivestreams/Subscriber;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;"
        }
    .end annotation
.end field

.field public c:Z

.field public final synthetic d:Lxa/K;


# direct methods
.method public constructor <init>(Lxa/K;LGa/i;Lorg/reactivestreams/Subscriber;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LGa/i;",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lxa/K$a;->d:Lxa/K;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lxa/K$a;->a:LGa/i;

    .line 7
    .line 8
    iput-object p3, p0, Lxa/K$a;->b:Lorg/reactivestreams/Subscriber;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lxa/K$a;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lxa/K$a;->c:Z

    .line 8
    .line 9
    iget-object v0, p0, Lxa/K$a;->d:Lxa/K;

    .line 10
    .line 11
    iget-object v0, v0, Lxa/K;->b:Lorg/reactivestreams/Publisher;

    .line 12
    .line 13
    new-instance v1, Lxa/K$a$b;

    .line 14
    .line 15
    invoke-direct {v1, p0}, Lxa/K$a$b;-><init>(Lxa/K$a;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Lorg/reactivestreams/Publisher;->subscribe(Lorg/reactivestreams/Subscriber;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lxa/K$a;->c:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, LLa/a;->Y(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lxa/K$a;->c:Z

    .line 11
    .line 12
    iget-object v0, p0, Lxa/K$a;->b:Lorg/reactivestreams/Subscriber;

    .line 13
    .line 14
    invoke-interface {v0, p1}, Lorg/reactivestreams/Subscriber;->onError(Ljava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TU;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lxa/K$a;->onComplete()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/Subscription;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lxa/K$a;->a:LGa/i;

    .line 2
    .line 3
    new-instance v1, Lxa/K$a$a;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lxa/K$a$a;-><init>(Lxa/K$a;Lorg/reactivestreams/Subscription;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, LGa/i;->i(Lorg/reactivestreams/Subscription;)V

    .line 9
    .line 10
    .line 11
    const-wide v0, 0x7fffffffffffffffL

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/Subscription;->request(J)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
