.class public final Lxa/I0;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/I0$a;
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
.field public final c:Lja/Q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lja/Q<",
            "+TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/l;Lja/Q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;",
            "Lja/Q<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lxa/I0;->c:Lja/Q;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lxa/I0$a;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lxa/I0$a;-><init>(Lorg/reactivestreams/Subscriber;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1, v0}, Lorg/reactivestreams/Subscriber;->onSubscribe(Lorg/reactivestreams/Subscription;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lxa/a;->b:Lja/l;

    .line 10
    .line 11
    invoke-virtual {p1, v0}, Lja/l;->d6(Lja/q;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lxa/I0;->c:Lja/Q;

    .line 15
    .line 16
    iget-object v0, v0, Lxa/I0$a;->c:Lxa/I0$a$a;

    .line 17
    .line 18
    invoke-interface {p1, v0}, Lja/Q;->a(Lja/N;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
