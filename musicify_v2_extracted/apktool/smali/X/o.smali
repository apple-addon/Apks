.class public final LX/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LW/p;


# instance fields
.field public final a:LX/d;

.field public final b:I


# direct methods
.method public constructor <init>(LX/d;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LX/o;->a:LX/d;

    .line 5
    .line 6
    iput p2, p0, LX/o;->b:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 2

    .line 1
    iget-object p0, p0, LX/o;->a:LX/d;

    .line 2
    .line 3
    invoke-virtual {p0}, LX/U;->n()LX/B;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LX/B;->i()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :cond_0
    invoke-virtual {p0}, LX/U;->n()LX/B;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Lcom/apple/android/music/library3/N0;->g(LX/B;)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-virtual {p0}, LX/U;->n()LX/B;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-interface {v1}, LX/B;->h()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-virtual {p0}, LX/U;->n()LX/B;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-interface {p0}, LX/B;->k()I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    add-int/2addr p0, v1

    .line 44
    const/4 v1, 0x1

    .line 45
    if-nez p0, :cond_1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    div-int/2addr v0, p0

    .line 49
    if-ge v0, v1, :cond_2

    .line 50
    .line 51
    :goto_0
    return v1

    .line 52
    :cond_2
    return v0
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, LX/o;->a:LX/d;

    .line 2
    .line 3
    invoke-virtual {p0}, LX/U;->n()LX/B;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, LX/B;->i()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/util/Collection;

    .line 12
    .line 13
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    xor-int/lit8 p0, p0, 0x1

    .line 18
    .line 19
    return p0
.end method

.method public final c()I
    .locals 1

    .line 1
    iget-object v0, p0, LX/o;->a:LX/d;

    .line 2
    .line 3
    iget v0, v0, LX/U;->e:I

    .line 4
    .line 5
    iget p0, p0, LX/o;->b:I

    .line 6
    .line 7
    sub-int/2addr v0, p0

    .line 8
    const/4 p0, 0x0

    .line 9
    invoke-static {p0, v0}, Ljava/lang/Math;->max(II)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final d()I
    .locals 2

    .line 1
    iget-object v0, p0, LX/o;->a:LX/d;

    .line 2
    .line 3
    invoke-virtual {v0}, LX/d;->o()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 8
    .line 9
    invoke-virtual {v0}, LX/U;->n()LX/B;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v0}, LX/B;->i()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, LX/m;

    .line 22
    .line 23
    invoke-interface {v0}, LX/m;->getIndex()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    iget p0, p0, LX/o;->b:I

    .line 28
    .line 29
    add-int/2addr v0, p0

    .line 30
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    return p0
.end method

.method public final getItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, LX/o;->a:LX/d;

    .line 2
    .line 3
    invoke-virtual {p0}, LX/d;->o()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
