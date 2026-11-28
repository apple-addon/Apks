.class public final Lxa/Z;
.super Lxa/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lxa/Z$a;,
        Lxa/Z$b;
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
.field public final c:Lra/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lra/r<",
            "-TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lja/l;Lra/r;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lja/l<",
            "TT;>;",
            "Lra/r<",
            "-TT;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lxa/a;-><init>(Lja/l;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lxa/Z;->c:Lra/r;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public e6(Lorg/reactivestreams/Subscriber;)V
    .locals 3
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
    iget-object v0, p0, Lxa/a;->b:Lja/l;

    .line 6
    .line 7
    new-instance v1, Lxa/Z$a;

    .line 8
    .line 9
    check-cast p1, Lua/a;

    .line 10
    .line 11
    iget-object v2, p0, Lxa/Z;->c:Lra/r;

    .line 12
    .line 13
    invoke-direct {v1, p1, v2}, Lxa/Z$a;-><init>(Lua/a;Lra/r;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lja/l;->d6(Lja/q;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object v0, p0, Lxa/a;->b:Lja/l;

    .line 21
    .line 22
    new-instance v1, Lxa/Z$b;

    .line 23
    .line 24
    iget-object v2, p0, Lxa/Z;->c:Lra/r;

    .line 25
    .line 26
    invoke-direct {v1, p1, v2}, Lxa/Z$b;-><init>(Lorg/reactivestreams/Subscriber;Lra/r;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lja/l;->d6(Lja/q;)V

    .line 30
    .line 31
    .line 32
    :goto_0
    return-void
.end method
