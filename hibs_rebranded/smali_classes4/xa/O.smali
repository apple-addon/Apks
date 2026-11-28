.class public final Lxa/O;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/O$a;,
        Lxa/O$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "K:",
        "Ljava/lang/Object;",
        ">",
        "Lxa/a<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field public final c:Lra/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/o<",
            "-TT;TK;>;"
        }
    .end annotation
.end field

.field public final d:Lra/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/d<",
            "-TK;-TK;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/l;Lra/o;Lra/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;",
            "Lra/o<",
            "-TT;TK;>;",
            "Lra/d<",
            "-TK;-TK;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lxa/O;->c:Lra/o;

    .line 5
    .line 6
    iput-object p3, p0, Lxa/O;->d:Lra/d;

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
    instance-of v0, p1, Lua/a;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lua/a;

    .line 6
    .line 7
    iget-object v0, p0, Lxa/a;->b:Lja/l;

    .line 8
    .line 9
    new-instance v1, Lxa/O$a;

    .line 10
    .line 11
    iget-object v2, p0, Lxa/O;->c:Lra/o;

    .line 12
    .line 13
    iget-object v3, p0, Lxa/O;->d:Lra/d;

    .line 14
    .line 15
    invoke-direct {v1, p1, v2, v3}, Lxa/O$a;-><init>(Lua/a;Lra/o;Lra/d;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lja/l;->d6(Lja/q;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Lxa/a;->b:Lja/l;

    .line 23
    .line 24
    new-instance v1, Lxa/O$b;

    .line 25
    .line 26
    iget-object v2, p0, Lxa/O;->c:Lra/o;

    .line 27
    .line 28
    iget-object v3, p0, Lxa/O;->d:Lra/d;

    .line 29
    .line 30
    invoke-direct {v1, p1, v2, v3}, Lxa/O$b;-><init>(Lorg/reactivestreams/Subscriber;Lra/o;Lra/d;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lja/l;->d6(Lja/q;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    return-void
.end method
