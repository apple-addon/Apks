.class public final Lxa/y1;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/y1$a;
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
.field public final c:Lja/J;

.field public final d:Z


# direct methods
.method public constructor <init>(Lja/l;Lja/J;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;",
            "Lja/J;",
            "Z)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lxa/y1;->c:Lja/J;

    .line 5
    .line 6
    iput-boolean p3, p0, Lxa/y1;->d:Z

    .line 7
    .line 8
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
    iget-object v0, p0, Lxa/y1;->c:Lja/J;

    .line 2
    .line 3
    invoke-virtual {v0}, Lja/J;->c()Lja/J$c;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lxa/y1$a;

    .line 8
    .line 9
    iget-object v2, p0, Lxa/a;->b:Lja/l;

    .line 10
    .line 11
    iget-boolean v3, p0, Lxa/y1;->d:Z

    .line 12
    .line 13
    invoke-direct {v1, p1, v0, v2, v3}, Lxa/y1$a;-><init>(Lorg/reactivestreams/Subscriber;Lja/J$c;Lorg/reactivestreams/Publisher;Z)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1, v1}, Lorg/reactivestreams/Subscriber;->onSubscribe(Lorg/reactivestreams/Subscription;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lja/J$c;->b(Ljava/lang/Runnable;)Loa/c;

    .line 20
    .line 21
    .line 22
    return-void
.end method
