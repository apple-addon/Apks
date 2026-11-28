.class public final Lxa/y;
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

.field public final e:I

.field public final f:LHa/j;


# direct methods
.method public constructor <init>(Lorg/reactivestreams/Publisher;Lra/o;IILHa/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Publisher<",
            "TT;>;",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;II",
            "LHa/j;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lja/l;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lxa/y;->b:Lorg/reactivestreams/Publisher;

    .line 5
    .line 6
    iput-object p2, p0, Lxa/y;->c:Lra/o;

    .line 7
    .line 8
    iput p3, p0, Lxa/y;->d:I

    .line 9
    .line 10
    iput p4, p0, Lxa/y;->e:I

    .line 11
    .line 12
    iput-object p5, p0, Lxa/y;->f:LHa/j;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TR;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxa/y;->b:Lorg/reactivestreams/Publisher;

    .line 2
    .line 3
    new-instance v7, Lxa/x$a;

    .line 4
    .line 5
    iget-object v3, p0, Lxa/y;->c:Lra/o;

    .line 6
    .line 7
    iget v4, p0, Lxa/y;->d:I

    .line 8
    .line 9
    iget v5, p0, Lxa/y;->e:I

    .line 10
    .line 11
    iget-object v6, p0, Lxa/y;->f:LHa/j;

    .line 12
    .line 13
    move-object v1, v7

    .line 14
    move-object v2, p1

    .line 15
    invoke-direct/range {v1 .. v6}, Lxa/x$a;-><init>(Lorg/reactivestreams/Subscriber;Lra/o;IILHa/j;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v7}, Lorg/reactivestreams/Publisher;->subscribe(Lorg/reactivestreams/Subscriber;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
