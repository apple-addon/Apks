.class public final Lvj/i;
.super Luj/H;
.source "MusicApp"

# interfaces
.implements Lxj/c;


# instance fields
.field public final b:Lxj/b;

.field public final c:Lvj/m;

.field public final d:Luj/o0;

.field public final e:Luj/W;

.field public final f:Z

.field public final g:Z


# direct methods
.method public constructor <init>(Lxj/b;Lvj/m;Luj/o0;Luj/W;ZI)V
    .locals 7

    and-int/lit8 v0, p6, 0x8

    if-eqz v0, :cond_0

    .line 1
    sget-object p4, Luj/W;->b:Luj/W$a;

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    sget-object p4, Luj/W;->c:Luj/W;

    :cond_0
    move-object v4, p4

    and-int/lit8 p4, p6, 0x10

    if-eqz p4, :cond_1

    const/4 p5, 0x0

    :cond_1
    move v5, p5

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    .line 3
    invoke-direct/range {v0 .. v6}, Lvj/i;-><init>(Lxj/b;Lvj/m;Luj/o0;Luj/W;ZZ)V

    return-void
.end method

.method public constructor <init>(Lxj/b;Lvj/m;Luj/o0;Luj/W;ZZ)V
    .locals 1

    const-string v0, "captureStatus"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "constructor"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "attributes"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0}, Luj/H;-><init>()V

    .line 5
    iput-object p1, p0, Lvj/i;->b:Lxj/b;

    .line 6
    iput-object p2, p0, Lvj/i;->c:Lvj/m;

    .line 7
    iput-object p3, p0, Lvj/i;->d:Luj/o0;

    .line 8
    iput-object p4, p0, Lvj/i;->e:Luj/W;

    .line 9
    iput-boolean p5, p0, Lvj/i;->f:Z

    .line 10
    iput-boolean p6, p0, Lvj/i;->g:Z

    return-void
.end method


# virtual methods
.method public final I0()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lvj/i;->f:Z

    .line 2
    .line 3
    return p0
.end method

.method public final bridge synthetic J0(Lvj/g;)Luj/z;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lvj/i;->Q0(Lvj/g;)Lvj/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final L0(Z)Luj/o0;
    .locals 7

    .line 1
    new-instance v0, Lvj/i;

    .line 2
    .line 3
    iget-object v2, p0, Lvj/i;->c:Lvj/m;

    .line 4
    .line 5
    const/16 v6, 0x20

    .line 6
    .line 7
    iget-object v1, p0, Lvj/i;->b:Lxj/b;

    .line 8
    .line 9
    iget-object v3, p0, Lvj/i;->d:Luj/o0;

    .line 10
    .line 11
    iget-object v4, p0, Lvj/i;->e:Luj/W;

    .line 12
    .line 13
    move v5, p1

    .line 14
    invoke-direct/range {v0 .. v6}, Lvj/i;-><init>(Lxj/b;Lvj/m;Luj/o0;Luj/W;ZI)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final bridge synthetic M0(Lvj/g;)Luj/o0;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lvj/i;->Q0(Lvj/g;)Lvj/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final O0(Z)Luj/H;
    .locals 7

    .line 1
    new-instance v0, Lvj/i;

    .line 2
    .line 3
    iget-object v2, p0, Lvj/i;->c:Lvj/m;

    .line 4
    .line 5
    const/16 v6, 0x20

    .line 6
    .line 7
    iget-object v1, p0, Lvj/i;->b:Lxj/b;

    .line 8
    .line 9
    iget-object v3, p0, Lvj/i;->d:Luj/o0;

    .line 10
    .line 11
    iget-object v4, p0, Lvj/i;->e:Luj/W;

    .line 12
    .line 13
    move v5, p1

    .line 14
    invoke-direct/range {v0 .. v6}, Lvj/i;-><init>(Lxj/b;Lvj/m;Luj/o0;Luj/W;ZI)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final P0(Luj/W;)Luj/H;
    .locals 8

    .line 1
    const-string v0, "newAttributes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lvj/i;

    .line 7
    .line 8
    iget-object v4, p0, Lvj/i;->d:Luj/o0;

    .line 9
    .line 10
    iget-boolean v6, p0, Lvj/i;->f:Z

    .line 11
    .line 12
    iget-object v2, p0, Lvj/i;->b:Lxj/b;

    .line 13
    .line 14
    iget-object v3, p0, Lvj/i;->c:Lvj/m;

    .line 15
    .line 16
    iget-boolean v7, p0, Lvj/i;->g:Z

    .line 17
    .line 18
    move-object v5, p1

    .line 19
    invoke-direct/range {v1 .. v7}, Lvj/i;-><init>(Lxj/b;Lvj/m;Luj/o0;Luj/W;ZZ)V

    .line 20
    .line 21
    .line 22
    return-object v1
.end method

.method public final Q0(Lvj/g;)Lvj/i;
    .locals 11

    .line 1
    const-string v0, "kotlinTypeRefiner"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lvj/i;->c:Lvj/m;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    const-string v1, "kotlinTypeRefiner"

    .line 12
    .line 13
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, v0, Lvj/m;->a:Luj/d0;

    .line 17
    .line 18
    invoke-interface {v1, p1}, Luj/d0;->a(Lvj/g;)Luj/d0;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    iget-object v2, v0, Lvj/m;->b:Loi/a;

    .line 23
    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    new-instance v2, LXa/l;

    .line 27
    .line 28
    const/4 v3, 0x1

    .line 29
    invoke-direct {v2, v0, v3, p1}, LXa/l;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 v2, 0x0

    .line 34
    :goto_0
    iget-object v3, v0, Lvj/m;->c:Lvj/m;

    .line 35
    .line 36
    if-nez v3, :cond_1

    .line 37
    .line 38
    move-object v3, v0

    .line 39
    :cond_1
    new-instance v6, Lvj/m;

    .line 40
    .line 41
    iget-object v0, v0, Lvj/m;->d:LEi/g0;

    .line 42
    .line 43
    invoke-direct {v6, v1, v2, v3, v0}, Lvj/m;-><init>(Luj/d0;Loi/a;Lvj/m;LEi/g0;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lvj/i;->d:Luj/o0;

    .line 47
    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    invoke-virtual {p1, v0}, Lvj/g;->h(Lxj/f;)Luj/z;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    invoke-virtual {p1}, Luj/z;->K0()Luj/o0;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    :goto_1
    move-object v7, p1

    .line 59
    goto :goto_2

    .line 60
    :cond_2
    const/4 p1, 0x0

    .line 61
    goto :goto_1

    .line 62
    :goto_2
    new-instance v4, Lvj/i;

    .line 63
    .line 64
    iget-boolean v9, p0, Lvj/i;->f:Z

    .line 65
    .line 66
    const/16 v10, 0x20

    .line 67
    .line 68
    iget-object v5, p0, Lvj/i;->b:Lxj/b;

    .line 69
    .line 70
    iget-object v8, p0, Lvj/i;->e:Luj/W;

    .line 71
    .line 72
    invoke-direct/range {v4 .. v10}, Lvj/i;-><init>(Lxj/b;Lvj/m;Luj/o0;Luj/W;ZI)V

    .line 73
    .line 74
    .line 75
    return-object v4
.end method

.method public final U()Luj/W;
    .locals 0

    .line 1
    iget-object p0, p0, Lvj/i;->e:Luj/W;

    .line 2
    .line 3
    return-object p0
.end method

.method public final l()Lnj/l;
    .locals 2

    .line 1
    sget-object p0, Lwj/h;->CAPTURED_TYPE_SCOPE:Lwj/h;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    new-array v0, v0, [Ljava/lang/String;

    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    invoke-static {p0, v1, v0}, Lwj/l;->a(Lwj/h;Z[Ljava/lang/String;)Lwj/g;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final n0()Luj/Y;
    .locals 0

    .line 1
    iget-object p0, p0, Lvj/i;->c:Lvj/m;

    .line 2
    .line 3
    return-object p0
.end method

.method public final y()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Luj/d0;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 2
    .line 3
    return-object p0
.end method
