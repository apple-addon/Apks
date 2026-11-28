.class public final Lxa/V1;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/V1$a;,
        Lxa/V1$b;,
        Lxa/V1$d;,
        Lxa/V1$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "B:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lxa/a<",
        "TT;",
        "Lja/l<",
        "TT;>;>;"
    }
.end annotation


# instance fields
.field public final c:Lorg/reactivestreams/Publisher;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/Publisher<",
            "TB;>;"
        }
    .end annotation
.end field

.field public final d:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TB;+",
            "Lorg/reactivestreams/Publisher<",
            "TV;>;>;"
        }
    .end annotation
.end field

.field public final e:I


# direct methods
.method public constructor <init>(Lja/l;Lorg/reactivestreams/Publisher;Lra/o;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;",
            "Lorg/reactivestreams/Publisher<",
            "TB;>;",
            "Lra/o<",
            "-TB;+",
            "Lorg/reactivestreams/Publisher<",
            "TV;>;>;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lxa/V1;->c:Lorg/reactivestreams/Publisher;

    .line 5
    .line 6
    iput-object p3, p0, Lxa/V1;->d:Lra/o;

    .line 7
    .line 8
    iput p4, p0, Lxa/V1;->e:I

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
            "-",
            "Lja/l<",
            "TT;>;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lxa/a;->b:Lja/l;

    .line 2
    .line 3
    new-instance v1, Lxa/V1$c;

    .line 4
    .line 5
    new-instance v2, LPa/e;

    .line 6
    .line 7
    invoke-direct {v2, p1}, LPa/e;-><init>(Lorg/reactivestreams/Subscriber;)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lxa/V1;->c:Lorg/reactivestreams/Publisher;

    .line 11
    .line 12
    iget-object v3, p0, Lxa/V1;->d:Lra/o;

    .line 13
    .line 14
    iget v4, p0, Lxa/V1;->e:I

    .line 15
    .line 16
    invoke-direct {v1, v2, p1, v3, v4}, Lxa/V1$c;-><init>(Lorg/reactivestreams/Subscriber;Lorg/reactivestreams/Publisher;Lra/o;I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Lja/l;->d6(Lja/q;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method
