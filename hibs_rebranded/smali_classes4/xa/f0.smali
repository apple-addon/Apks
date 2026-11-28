.class public final Lxa/f0;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/f0$a;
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
            "Lja/Q<",
            "+TR;>;>;"
        }
    .end annotation
.end field

.field public final d:Z

.field public final e:I


# direct methods
.method public constructor <init>(Lja/l;Lra/o;ZI)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;",
            "Lra/o<",
            "-TT;+",
            "Lja/Q<",
            "+TR;>;>;ZI)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lxa/f0;->c:Lra/o;

    .line 5
    .line 6
    iput-boolean p3, p0, Lxa/f0;->d:Z

    .line 7
    .line 8
    iput p4, p0, Lxa/f0;->e:I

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
    new-instance v1, Lxa/f0$a;

    .line 4
    .line 5
    iget-object v2, p0, Lxa/f0;->c:Lra/o;

    .line 6
    .line 7
    iget-boolean v3, p0, Lxa/f0;->d:Z

    .line 8
    .line 9
    iget v4, p0, Lxa/f0;->e:I

    .line 10
    .line 11
    invoke-direct {v1, p1, v2, v3, v4}, Lxa/f0$a;-><init>(Lorg/reactivestreams/Subscriber;Lra/o;ZI)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lja/l;->d6(Lja/q;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
