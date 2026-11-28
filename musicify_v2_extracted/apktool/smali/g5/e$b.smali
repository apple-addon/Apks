.class public final Lg5/e$b;
.super Lg5/e;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lg5/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final d:Lp5/f;


# direct methods
.method public constructor <init>(Lp5/b;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "db"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "sql"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1, p2}, Lg5/e;-><init>(Lp5/b;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p1, p2}, Lp5/b;->g0(Ljava/lang/String;)Lp5/f;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lg5/e$b;->d:Lp5/f;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final A(I[B)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lg5/e;->a()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lg5/e$b;->d:Lp5/f;

    .line 5
    .line 6
    invoke-interface {p0, p1, p2}, Lp5/d;->A(I[B)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final B(I)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lg5/e;->a()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lg5/e$b;->d:Lp5/f;

    .line 5
    .line 6
    invoke-interface {p0, p1}, Lp5/d;->B(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final H0()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lg5/e;->a()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lg5/e$b;->d:Lp5/f;

    .line 5
    .line 6
    invoke-interface {p0}, Lp5/f;->d()V

    .line 7
    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public final J(ILjava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lg5/e;->a()V

    .line 7
    .line 8
    .line 9
    iget-object p0, p0, Lg5/e$b;->d:Lp5/f;

    .line 10
    .line 11
    invoke-interface {p0, p1, p2}, Lp5/d;->b0(ILjava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final N(I)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lg5/e;->a()V

    .line 2
    .line 3
    .line 4
    const/16 p0, 0x15

    .line 5
    .line 6
    const-string p1, "no row"

    .line 7
    .line 8
    invoke-static {p0, p1}, LH1/a;->o(ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final R()I
    .locals 0

    .line 1
    invoke-virtual {p0}, Lg5/e;->a()V

    .line 2
    .line 3
    .line 4
    const/4 p0, 0x0

    .line 5
    return p0
.end method

.method public final close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lg5/e$b;->d:Lp5/f;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/io/Closeable;->close()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lg5/e;->c:Z

    .line 8
    .line 9
    return-void
.end method

.method public final f(ID)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lg5/e;->a()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lg5/e$b;->d:Lp5/f;

    .line 5
    .line 6
    invoke-interface {p0, p1, p2, p3}, Lp5/d;->f(ID)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final i0(I)[B
    .locals 0

    .line 1
    invoke-virtual {p0}, Lg5/e;->a()V

    .line 2
    .line 3
    .line 4
    const/16 p0, 0x15

    .line 5
    .line 6
    const-string p1, "no row"

    .line 7
    .line 8
    invoke-static {p0, p1}, LH1/a;->o(ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final n0(I)J
    .locals 0

    .line 1
    invoke-virtual {p0}, Lg5/e;->a()V

    .line 2
    .line 3
    .line 4
    const/16 p0, 0x15

    .line 5
    .line 6
    const-string p1, "no row"

    .line 7
    .line 8
    invoke-static {p0, p1}, LH1/a;->o(ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final reset()V
    .locals 0

    .line 1
    return-void
.end method

.method public final s0(I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lg5/e;->a()V

    .line 2
    .line 3
    .line 4
    const/16 p0, 0x15

    .line 5
    .line 6
    const-string p1, "no row"

    .line 7
    .line 8
    invoke-static {p0, p1}, LH1/a;->o(ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final y(IJ)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lg5/e;->a()V

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lg5/e$b;->d:Lp5/f;

    .line 5
    .line 6
    invoke-interface {p0, p1, p2, p3}, Lp5/d;->y(IJ)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public final y0(I)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lg5/e;->a()V

    .line 2
    .line 3
    .line 4
    const/16 p0, 0x15

    .line 5
    .line 6
    const-string p1, "no row"

    .line 7
    .line 8
    invoke-static {p0, p1}, LH1/a;->o(ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method
