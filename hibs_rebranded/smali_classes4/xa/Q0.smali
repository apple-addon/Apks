.class public final Lxa/Q0;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/Q0$a;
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
.field public final c:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;>;"
        }
    .end annotation
.end field

.field public final d:Z


# direct methods
.method public constructor <init>(Lja/l;Lra/o;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;",
            "Lra/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Lorg/reactivestreams/Publisher<",
            "+TT;>;>;Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lxa/Q0;->c:Lra/o;

    .line 5
    .line 6
    iput-boolean p3, p0, Lxa/Q0;->d:Z

    .line 7
    .line 8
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
    new-instance v0, Lxa/Q0$a;

    .line 2
    .line 3
    iget-object v1, p0, Lxa/Q0;->c:Lra/o;

    .line 4
    .line 5
    iget-boolean v2, p0, Lxa/Q0;->d:Z

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2}, Lxa/Q0$a;-><init>(Lorg/reactivestreams/Subscriber;Lra/o;Z)V

    .line 8
    .line 9
    .line 10
    iget-object v1, v0, Lxa/Q0$a;->d:LGa/i;

    .line 11
    .line 12
    invoke-interface {p1, v1}, Lorg/reactivestreams/Subscriber;->onSubscribe(Lorg/reactivestreams/Subscription;)V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lxa/a;->b:Lja/l;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, Lja/l;->d6(Lja/q;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
