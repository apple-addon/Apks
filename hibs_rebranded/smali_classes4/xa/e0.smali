.class public final Lxa/e0;
.super Lja/l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        ">",
        "Lja/l<",
        "TU;>;"
    }
.end annotation


# instance fields
.field public final b:Lorg/reactivestreams/Publisher;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/Publisher<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final c:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TU;>;>;"
        }
    .end annotation
.end field

.field public final d:Z

.field public final e:I

.field public final f:I


# direct methods
.method public constructor <init>(Lorg/reactivestreams/Publisher;Lra/o;ZII)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Publisher<",
            "TT;>;",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TU;>;>;ZII)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxa/e0;->b:Lorg/reactivestreams/Publisher;

    .line 5
    .line 6
    iput-object p2, p0, Lxa/e0;->c:Lra/o;

    .line 7
    .line 8
    iput-boolean p3, p0, Lxa/e0;->d:Z

    .line 9
    .line 10
    iput p4, p0, Lxa/e0;->e:I

    .line 11
    .line 12
    iput p5, p0, Lxa/e0;->f:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TU;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxa/e0;->b:Lorg/reactivestreams/Publisher;

    .line 2
    .line 3
    iget-object v1, p0, Lxa/e0;->c:Lra/o;

    .line 4
    .line 5
    invoke-static {v0, p1, v1}, Lxa/k1;->b(Lorg/reactivestreams/Publisher;Lorg/reactivestreams/Subscriber;Lra/o;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    iget-object v0, p0, Lxa/e0;->b:Lorg/reactivestreams/Publisher;

    .line 13
    .line 14
    iget-object v1, p0, Lxa/e0;->c:Lra/o;

    .line 15
    .line 16
    iget-boolean v2, p0, Lxa/e0;->d:Z

    .line 17
    .line 18
    iget v3, p0, Lxa/e0;->e:I

    .line 19
    .line 20
    iget v4, p0, Lxa/e0;->f:I

    .line 21
    .line 22
    invoke-static {p1, v1, v2, v3, v4}, Lxa/a0;->G8(Lorg/reactivestreams/Subscriber;Lra/o;ZII)Lja/q;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-interface {v0, p1}, Lorg/reactivestreams/Publisher;->subscribe(Lorg/reactivestreams/Subscriber;)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
