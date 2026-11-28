.class public final Lxa/K$a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lxa/K$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/q<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lxa/K$a;


# direct methods
.method public constructor <init>(Lxa/K$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lxa/K$a$b;->a:Lxa/K$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lxa/K$a$b;->a:Lxa/K$a;

    .line 2
    .line 3
    iget-object v0, v0, Lxa/K$a;->b:Lorg/reactivestreams/Subscriber;

    .line 4
    .line 5
    invoke-interface {v0}, Lorg/reactivestreams/Subscriber;->onComplete()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lxa/K$a$b;->a:Lxa/K$a;

    .line 2
    .line 3
    iget-object v0, v0, Lxa/K$a;->b:Lorg/reactivestreams/Subscriber;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lorg/reactivestreams/Subscriber;->onError(Ljava/lang/Throwable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxa/K$a$b;->a:Lxa/K$a;

    .line 2
    .line 3
    iget-object v0, v0, Lxa/K$a;->b:Lorg/reactivestreams/Subscriber;

    .line 4
    .line 5
    invoke-interface {v0, p1}, Lorg/reactivestreams/Subscriber;->onNext(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/Subscription;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lxa/K$a$b;->a:Lxa/K$a;

    .line 2
    .line 3
    iget-object v0, v0, Lxa/K$a;->a:LGa/i;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LGa/i;->i(Lorg/reactivestreams/Subscription;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
