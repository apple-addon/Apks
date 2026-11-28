.class public final Lxa/w;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/w$e;,
        Lxa/w$f;,
        Lxa/w$c;,
        Lxa/w$g;,
        Lxa/w$d;,
        Lxa/w$b;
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

.field public final e:LHa/j;


# direct methods
.method public constructor <init>(Lja/l;Lra/o;ILHa/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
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
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lxa/w;->c:Lra/o;

    .line 5
    .line 6
    iput p3, p0, Lxa/w;->d:I

    .line 7
    .line 8
    iput-object p4, p0, Lxa/w;->e:LHa/j;

    .line 9
    .line 10
    return-void
.end method

.method public static G8(Lorg/reactivestreams/Subscriber;Lra/o;ILHa/j;)Lorg/reactivestreams/Subscriber;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Lorg/reactivestreams/Subscriber<",
            "-TR;>;",
            "Lra/o<",
            "-TT;+",
            "Lorg/reactivestreams/Publisher<",
            "+TR;>;>;I",
            "LHa/j;",
            ")",
            "Lorg/reactivestreams/Subscriber<",
            "TT;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lxa/w$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p3}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p3

    .line 7
    aget p3, v0, p3

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    if-eq p3, v0, :cond_1

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq p3, v1, :cond_0

    .line 14
    .line 15
    new-instance p3, Lxa/w$d;

    .line 16
    .line 17
    invoke-direct {p3, p0, p1, p2}, Lxa/w$d;-><init>(Lorg/reactivestreams/Subscriber;Lra/o;I)V

    .line 18
    .line 19
    .line 20
    return-object p3

    .line 21
    :cond_0
    new-instance p3, Lxa/w$c;

    .line 22
    .line 23
    invoke-direct {p3, p0, p1, p2, v0}, Lxa/w$c;-><init>(Lorg/reactivestreams/Subscriber;Lra/o;IZ)V

    .line 24
    .line 25
    .line 26
    return-object p3

    .line 27
    :cond_1
    new-instance p3, Lxa/w$c;

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-direct {p3, p0, p1, p2, v0}, Lxa/w$c;-><init>(Lorg/reactivestreams/Subscriber;Lra/o;IZ)V

    .line 31
    .line 32
    .line 33
    return-object p3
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
    iget-object v0, p0, Lxa/a;->b:Lja/l;

    .line 2
    .line 3
    iget-object v1, p0, Lxa/w;->c:Lra/o;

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
    iget-object v1, p0, Lxa/w;->c:Lra/o;

    .line 15
    .line 16
    iget v2, p0, Lxa/w;->d:I

    .line 17
    .line 18
    iget-object v3, p0, Lxa/w;->e:LHa/j;

    .line 19
    .line 20
    invoke-static {p1, v1, v2, v3}, Lxa/w;->G8(Lorg/reactivestreams/Subscriber;Lra/o;ILHa/j;)Lorg/reactivestreams/Subscriber;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {v0, p1}, Lja/l;->subscribe(Lorg/reactivestreams/Subscriber;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
