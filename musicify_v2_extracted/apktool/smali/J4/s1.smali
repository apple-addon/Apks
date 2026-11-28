.class public final synthetic LJ4/s1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/z1$a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LUf/l0;


# direct methods
.method public synthetic constructor <init>(ILUf/l0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LJ4/s1;->a:I

    .line 5
    .line 6
    iput-object p2, p0, LJ4/s1;->b:LUf/l0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final f(LJ4/e1;)V
    .locals 8

    .line 1
    invoke-virtual {p1}, LJ4/e1;->k()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p1, LJ4/e1;->u:LUf/l0;

    .line 9
    .line 10
    iget-object v1, p1, LJ4/e1;->v:LUf/l0;

    .line 11
    .line 12
    iget-object v3, p0, LJ4/s1;->b:LUf/l0;

    .line 13
    .line 14
    invoke-static {v3}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    iput-object v2, p1, LJ4/e1;->s:LUf/E;

    .line 19
    .line 20
    iget-object v2, p1, LJ4/e1;->t:LUf/E;

    .line 21
    .line 22
    iget-object v4, p1, LJ4/e1;->w:LJ4/s4;

    .line 23
    .line 24
    iget-object v5, p1, LJ4/e1;->z:Lz3/F$a;

    .line 25
    .line 26
    iget-object v6, p1, LJ4/e1;->I:Landroid/os/Bundle;

    .line 27
    .line 28
    invoke-static {v2, v3, v4, v5, v6}, LJ4/e1;->L0(Ljava/util/List;Ljava/util/List;LJ4/s4;Lz3/F$a;Landroid/os/Bundle;)LUf/l0;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    iput-object v2, p1, LJ4/e1;->u:LUf/l0;

    .line 33
    .line 34
    iget-object v4, p1, LJ4/e1;->I:Landroid/os/Bundle;

    .line 35
    .line 36
    iget-object v5, p1, LJ4/e1;->w:LJ4/s4;

    .line 37
    .line 38
    iget-object v6, p1, LJ4/e1;->z:Lz3/F$a;

    .line 39
    .line 40
    invoke-virtual {p1}, LJ4/e1;->x0()I

    .line 41
    .line 42
    .line 43
    move-result v7

    .line 44
    invoke-static/range {v2 .. v7}, LJ4/e1;->K0(LUf/l0;Ljava/util/List;Landroid/os/Bundle;LJ4/s4;Lz3/F$a;I)LUf/l0;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    iput-object v2, p1, LJ4/e1;->v:LUf/l0;

    .line 49
    .line 50
    iget-object v2, p1, LJ4/e1;->u:LUf/l0;

    .line 51
    .line 52
    invoke-virtual {v2, v0}, LUf/E;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    xor-int/lit8 v0, v0, 0x1

    .line 57
    .line 58
    iget-object v2, p1, LJ4/e1;->v:LUf/l0;

    .line 59
    .line 60
    invoke-virtual {v2, v1}, LUf/E;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    xor-int/lit8 v1, v1, 0x1

    .line 65
    .line 66
    invoke-virtual {p1}, LJ4/e1;->t0()LJ4/B;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    new-instance v3, LJ4/J;

    .line 71
    .line 72
    iget p0, p0, LJ4/s1;->a:I

    .line 73
    .line 74
    invoke-direct {v3, p1, v1, v0, p0}, LJ4/J;-><init>(LJ4/e1;ZZI)V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v2, v3}, LJ4/B;->n0(LC3/o;)V

    .line 78
    .line 79
    .line 80
    return-void
.end method
