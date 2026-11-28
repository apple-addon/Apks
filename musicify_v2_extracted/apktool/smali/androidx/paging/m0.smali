.class public final Landroidx/paging/m0;
.super Landroidx/paging/T;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/paging/T<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final l:Landroidx/paging/T;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/T<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final x:Z

.field public final y:Z


# direct methods
.method public constructor <init>(Landroidx/paging/T;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/T<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "pagedList"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroidx/paging/T;->n()Landroidx/paging/b0;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    iget-object v3, p1, Landroidx/paging/T;->b:LNj/G;

    .line 11
    .line 12
    iget-object v4, p1, Landroidx/paging/T;->c:LNj/C;

    .line 13
    .line 14
    iget-object v0, p1, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    new-instance v5, Landroidx/paging/V;

    .line 20
    .line 21
    invoke-direct {v5, v0}, Landroidx/paging/V;-><init>(Landroidx/paging/V;)V

    .line 22
    .line 23
    .line 24
    iget-object v6, p1, Landroidx/paging/T;->e:Landroidx/paging/T$d;

    .line 25
    .line 26
    move-object v1, p0

    .line 27
    invoke-direct/range {v1 .. v6}, Landroidx/paging/T;-><init>(Landroidx/paging/b0;LNj/G;LNj/C;Landroidx/paging/V;Landroidx/paging/T$d;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, v1, Landroidx/paging/m0;->l:Landroidx/paging/T;

    .line 31
    .line 32
    const/4 p0, 0x1

    .line 33
    iput-boolean p0, v1, Landroidx/paging/m0;->x:Z

    .line 34
    .line 35
    iput-boolean p0, v1, Landroidx/paging/m0;->y:Z

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final e(Landroidx/paging/b;)V
    .locals 0

    .line 1
    const-string p0, "callback"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final g()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/paging/m0;->l:Landroidx/paging/T;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/paging/T;->g()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final q()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Landroidx/paging/m0;->y:Z

    .line 2
    .line 3
    return p0
.end method

.method public final r()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Landroidx/paging/m0;->x:Z

    .line 2
    .line 3
    return p0
.end method

.method public final u(I)V
    .locals 0

    .line 1
    return-void
.end method
