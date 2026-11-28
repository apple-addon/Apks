.class public final Lxa/z;
.super Lja/l;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lja/l<",
        "TR;>;"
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
            "+TR;>;>;"
        }
    .end annotation
.end field

.field public final d:I

.field public final e:LHa/j;


# direct methods
.method public constructor <init>(Lorg/reactivestreams/Publisher;Lra/o;ILHa/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Publisher<",
            "TT;>;",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;I",
            "LHa/j;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxa/z;->b:Lorg/reactivestreams/Publisher;

    .line 5
    .line 6
    iput-object p2, p0, Lxa/z;->c:Lra/o;

    .line 7
    .line 8
    iput p3, p0, Lxa/z;->d:I

    .line 9
    .line 10
    iput-object p4, p0, Lxa/z;->e:LHa/j;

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
    iget-object v0, p0, Lxa/z;->b:Lorg/reactivestreams/Publisher;

    .line 2
    .line 3
    iget-object v1, p0, Lxa/z;->c:Lra/o;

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
    iget-object v0, p0, Lxa/z;->b:Lorg/reactivestreams/Publisher;

    .line 13
    .line 14
    iget-object v1, p0, Lxa/z;->c:Lra/o;

    .line 15
    .line 16
    iget v2, p0, Lxa/z;->d:I

    .line 17
    .line 18
    iget-object v3, p0, Lxa/z;->e:LHa/j;

    .line 19
    .line 20
    invoke-static {p1, v1, v2, v3}, Lxa/w;->G8(Lorg/reactivestreams/Subscriber;Lra/o;ILHa/j;)Lorg/reactivestreams/Subscriber;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-interface {v0, p1}, Lorg/reactivestreams/Publisher;->subscribe(Lorg/reactivestreams/Subscriber;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
