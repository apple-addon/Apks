.class public final Lxa/x;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/x$a;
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

.field public final e:I

.field public final f:LHa/j;


# direct methods
.method public constructor <init>(Lja/l;Lra/o;IILHa/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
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
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lxa/x;->c:Lra/o;

    .line 5
    .line 6
    iput p3, p0, Lxa/x;->d:I

    .line 7
    .line 8
    iput p4, p0, Lxa/x;->e:I

    .line 9
    .line 10
    iput-object p5, p0, Lxa/x;->f:LHa/j;

    .line 11
    .line 12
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
    iget-object v0, p0, Lxa/a;->b:Lja/l;

    .line 2
    .line 3
    new-instance v7, Lxa/x$a;

    .line 4
    .line 5
    iget-object v3, p0, Lxa/x;->c:Lra/o;

    .line 6
    .line 7
    iget v4, p0, Lxa/x;->d:I

    .line 8
    .line 9
    iget v5, p0, Lxa/x;->e:I

    .line 10
    .line 11
    iget-object v6, p0, Lxa/x;->f:LHa/j;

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
    invoke-virtual {v0, v7}, Lja/l;->d6(Lja/q;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
