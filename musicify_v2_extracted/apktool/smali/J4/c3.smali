.class public final LJ4/c3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZf/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LZf/l<",
        "Ljava/util/List<",
        "Lz3/w;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LJ4/q2$e;

.field public final synthetic b:I

.field public final synthetic c:LJ4/a3;


# direct methods
.method public constructor <init>(LJ4/a3;LJ4/q2$e;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/c3;->c:LJ4/a3;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/c3;->a:LJ4/q2$e;

    .line 7
    .line 8
    iput p3, p0, LJ4/c3;->b:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onSuccess(Ljava/lang/Object;)V
    .locals 5

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    iget-object v0, p0, LJ4/c3;->c:LJ4/a3;

    .line 4
    .line 5
    iget-object v0, v0, LJ4/a3;->f:LJ4/G2;

    .line 6
    .line 7
    iget-object v1, v0, LJ4/G2;->l:Landroid/os/Handler;

    .line 8
    .line 9
    new-instance v2, LJ4/b3;

    .line 10
    .line 11
    iget-object v3, p0, LJ4/c3;->a:LJ4/q2$e;

    .line 12
    .line 13
    iget v4, p0, LJ4/c3;->b:I

    .line 14
    .line 15
    invoke-direct {v2, p0, v4, p1, v3}, LJ4/b3;-><init>(LJ4/c3;ILjava/util/List;LJ4/q2$e;)V

    .line 16
    .line 17
    .line 18
    new-instance p0, LJ4/A2;

    .line 19
    .line 20
    invoke-direct {p0, v0, v3, v2}, LJ4/A2;-><init>(LJ4/G2;LJ4/q2$e;Ljava/lang/Runnable;)V

    .line 21
    .line 22
    .line 23
    invoke-static {v1, p0}, LC3/d0;->S(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
