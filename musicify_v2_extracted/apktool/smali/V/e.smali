.class public final LV/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LW/p;


# instance fields
.field public final a:LV/Z;


# direct methods
.method public constructor <init>(LV/Z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LV/e;->a:LV/Z;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 4

    .line 1
    iget-object p0, p0, LV/e;->a:LV/Z;

    .line 2
    .line 3
    invoke-virtual {p0}, LV/Z;->i()LV/E;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, LV/E;->h()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    return p0

    .line 19
    :cond_0
    invoke-virtual {p0}, LV/Z;->i()LV/E;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-interface {v0}, LV/E;->a()LO/D0;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    sget-object v2, LO/D0;->Vertical:LO/D0;

    .line 28
    .line 29
    if-ne v1, v2, :cond_1

    .line 30
    .line 31
    invoke-interface {v0}, LV/E;->c()J

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    const-wide v2, 0xffffffffL

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    and-long/2addr v0, v2

    .line 41
    :goto_0
    long-to-int v0, v0

    .line 42
    goto :goto_1

    .line 43
    :cond_1
    invoke-interface {v0}, LV/E;->c()J

    .line 44
    .line 45
    .line 46
    move-result-wide v0

    .line 47
    const/16 v2, 0x20

    .line 48
    .line 49
    shr-long/2addr v0, v2

    .line 50
    goto :goto_0

    .line 51
    :goto_1
    invoke-virtual {p0}, LV/Z;->i()LV/E;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-static {p0}, Lcom/apple/android/music/library3/X0;->i(LV/E;)I

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    const/4 v1, 0x1

    .line 60
    if-nez p0, :cond_2

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_2
    div-int/2addr v0, p0

    .line 64
    if-ge v0, v1, :cond_3

    .line 65
    .line 66
    :goto_2
    return v1

    .line 67
    :cond_3
    return v0
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, LV/e;->a:LV/Z;

    .line 2
    .line 3
    invoke-virtual {p0}, LV/Z;->i()LV/E;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, LV/E;->h()Ljava/util/List;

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
    .locals 0

    .line 1
    iget-object p0, p0, LV/e;->a:LV/Z;

    .line 2
    .line 3
    invoke-virtual {p0}, LV/Z;->g()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final d()I
    .locals 0

    .line 1
    iget-object p0, p0, LV/e;->a:LV/Z;

    .line 2
    .line 3
    invoke-virtual {p0}, LV/Z;->i()LV/E;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, LV/E;->h()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, LV/n;

    .line 16
    .line 17
    invoke-interface {p0}, LV/n;->getIndex()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public final getItemCount()I
    .locals 0

    .line 1
    iget-object p0, p0, LV/e;->a:LV/Z;

    .line 2
    .line 3
    invoke-virtual {p0}, LV/Z;->i()LV/E;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p0}, LV/E;->k()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method
