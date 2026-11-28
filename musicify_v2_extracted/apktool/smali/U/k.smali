.class public final LU/k;
.super LW/r;
.source "MusicApp"

# interfaces
.implements LU/E;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LW/r<",
        "LU/h;",
        ">;",
        "LU/E;"
    }
.end annotation


# instance fields
.field public final a:LW/y0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LW/y0<",
            "LU/h;",
            ">;"
        }
    .end annotation
.end field

.field public b:LF/A;


# direct methods
.method public constructor <init>(Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "LU/E;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LW/r;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LW/y0;

    .line 5
    .line 6
    invoke-direct {v0}, LW/y0;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LU/k;->a:LW/y0;

    .line 10
    .line 11
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final b(ILoi/l;Loi/l;LH0/h;)V
    .locals 1

    .line 1
    new-instance v0, LU/h;

    .line 2
    .line 3
    invoke-direct {v0, p2, p3, p4}, LU/h;-><init>(Loi/l;Loi/l;LH0/h;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, LU/k;->a:LW/y0;

    .line 7
    .line 8
    invoke-virtual {p0, p1, v0}, LW/y0;->a(ILW/r$a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final e(Ljava/lang/String;LH0/h;)V
    .locals 3

    .line 1
    iget-object v0, p0, LU/k;->b:LF/A;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LF/A;

    .line 6
    .line 7
    invoke-direct {v0}, LF/A;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, LU/k;->b:LF/A;

    .line 11
    .line 12
    :cond_0
    iget-object v1, p0, LU/k;->a:LW/y0;

    .line 13
    .line 14
    iget v2, v1, LW/y0;->b:I

    .line 15
    .line 16
    invoke-virtual {v0, v2}, LF/A;->e(I)V

    .line 17
    .line 18
    .line 19
    iget v0, v1, LW/y0;->b:I

    .line 20
    .line 21
    new-instance v1, LU/j;

    .line 22
    .line 23
    invoke-direct {v1, p2, v0}, LU/j;-><init>(LH0/h;I)V

    .line 24
    .line 25
    .line 26
    new-instance p2, LH0/h;

    .line 27
    .line 28
    const v0, -0x5eb1942e

    .line 29
    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    invoke-direct {p2, v0, v1, v2}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 33
    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    invoke-virtual {p0, p1, v0, p2}, LU/k;->g(Ljava/lang/Object;Ljava/lang/String;Loi/q;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final g(Ljava/lang/Object;Ljava/lang/String;Loi/q;)V
    .locals 4

    .line 1
    new-instance v0, LU/h;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    new-instance v1, LD0/b;

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    invoke-direct {v1, p1, v2}, LD0/b;-><init>(Ljava/lang/Object;I)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    :goto_0
    new-instance p1, LK/b0;

    .line 14
    .line 15
    const/4 v2, 0x2

    .line 16
    invoke-direct {p1, p2, v2}, LK/b0;-><init>(Ljava/lang/Object;I)V

    .line 17
    .line 18
    .line 19
    new-instance p2, LU/i;

    .line 20
    .line 21
    invoke-direct {p2, p3}, LU/i;-><init>(Loi/q;)V

    .line 22
    .line 23
    .line 24
    new-instance p3, LH0/h;

    .line 25
    .line 26
    const v2, -0x331bf287

    .line 27
    .line 28
    .line 29
    const/4 v3, 0x1

    .line 30
    invoke-direct {p3, v2, p2, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 31
    .line 32
    .line 33
    invoke-direct {v0, v1, p1, p3}, LU/h;-><init>(Loi/l;Loi/l;LH0/h;)V

    .line 34
    .line 35
    .line 36
    iget-object p0, p0, LU/k;->a:LW/y0;

    .line 37
    .line 38
    invoke-virtual {p0, v3, v0}, LW/y0;->a(ILW/r$a;)V

    .line 39
    .line 40
    .line 41
    return-void
.end method

.method public final i()LW/y0;
    .locals 0

    .line 1
    iget-object p0, p0, LU/k;->a:LW/y0;

    .line 2
    .line 3
    return-object p0
.end method
