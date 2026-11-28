.class public final Lxa/A1;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/A1$a;,
        Lxa/A1$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lxa/a<",
        "TT;TR;>;"
    }
.end annotation


# instance fields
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

.field public final e:Z


# direct methods
.method public constructor <init>(Lja/l;Lra/o;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;IZ)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lxa/A1;->c:Lra/o;

    .line 5
    .line 6
    iput p3, p0, Lxa/A1;->d:I

    .line 7
    .line 8
    iput-boolean p4, p0, Lxa/A1;->e:Z

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/Subscriber<",
            "-TR;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxa/a;->b:Lja/l;

    .line 2
    .line 3
    iget-object v1, p0, Lxa/A1;->c:Lra/o;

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
    iget-object v0, p0, Lxa/a;->b:Lja/l;

    .line 13
    .line 14
    new-instance v1, Lxa/A1$b;

    .line 15
    .line 16
    iget-object v2, p0, Lxa/A1;->c:Lra/o;

    .line 17
    .line 18
    iget v3, p0, Lxa/A1;->d:I

    .line 19
    .line 20
    iget-boolean v4, p0, Lxa/A1;->e:Z

    .line 21
    .line 22
    invoke-direct {v1, p1, v2, v3, v4}, Lxa/A1$b;-><init>(Lorg/reactivestreams/Subscriber;Lra/o;IZ)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, v1}, Lja/l;->d6(Lja/q;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
