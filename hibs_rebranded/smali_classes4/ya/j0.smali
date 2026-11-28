.class public final Lya/j0;
.super Lya/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lya/j0$a;,
        Lya/j0$c;,
        Lya/j0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        ">",
        "Lya/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final b:Lorg/reactivestreams/Publisher;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/Publisher<",
            "TU;>;"
        }
    .end annotation
.end field

.field public final c:Lja/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/y<",
            "+TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/y;Lorg/reactivestreams/Publisher;Lja/y;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/y<",
            "TT;>;",
            "Lorg/reactivestreams/Publisher<",
            "TU;>;",
            "Lja/y<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lya/a;-><init>(Lja/y;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lya/j0;->b:Lorg/reactivestreams/Publisher;

    .line 5
    .line 6
    iput-object p3, p0, Lya/j0;->c:Lja/y;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public p1(Lja/v;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/v<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lya/j0$b;

    .line 2
    .line 3
    iget-object v1, p0, Lya/j0;->c:Lja/y;

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Lya/j0$b;-><init>(Lja/v;Lja/y;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {p1, v0}, Lja/v;->onSubscribe(Loa/c;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, Lya/j0;->b:Lorg/reactivestreams/Publisher;

    .line 12
    .line 13
    iget-object v1, v0, Lya/j0$b;->b:Lya/j0$c;

    .line 14
    .line 15
    invoke-interface {p1, v1}, Lorg/reactivestreams/Publisher;->subscribe(Lorg/reactivestreams/Subscriber;)V

    .line 16
    .line 17
    .line 18
    iget-object p1, p0, Lya/a;->a:Lja/y;

    .line 19
    .line 20
    invoke-interface {p1, v0}, Lja/y;->a(Lja/v;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
