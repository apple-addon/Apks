.class public final synthetic LJ4/b1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;


# instance fields
.field public final synthetic a:LJ4/e1;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:I

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(LJ4/e1;Ljava/util/List;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/b1;->a:LJ4/e1;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/b1;->b:Ljava/util/List;

    .line 7
    .line 8
    iput p3, p0, LJ4/b1;->c:I

    .line 9
    .line 10
    iput p4, p0, LJ4/b1;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final e(LJ4/r;I)V
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, LJ4/b1;->a:LJ4/e1;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    .line 6
    .line 7
    new-instance v7, Lz3/i;

    .line 8
    .line 9
    sget-object v2, LUf/E;->b:LUf/E$b;

    .line 10
    .line 11
    new-instance v2, LUf/E$a;

    .line 12
    .line 13
    invoke-direct {v2}, LUf/E$a;-><init>()V

    .line 14
    .line 15
    .line 16
    const/4 v3, 0x0

    .line 17
    :goto_0
    iget-object v4, p0, LJ4/b1;->b:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    if-ge v3, v5, :cond_0

    .line 24
    .line 25
    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    check-cast v4, Lz3/w;

    .line 30
    .line 31
    invoke-virtual {v1}, LJ4/e1;->x0()I

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    invoke-virtual {v4, v5, v0}, Lz3/w;->d(IZ)Landroid/os/Bundle;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v2, v4}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    add-int/2addr v3, v0

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-virtual {v2}, LUf/E$a;->g()LUf/l0;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-direct {v7, v0}, Lz3/i;-><init>(Ljava/util/List;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v1}, LJ4/e1;->x0()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    const/4 v2, 0x2

    .line 56
    iget v5, p0, LJ4/b1;->c:I

    .line 57
    .line 58
    iget v6, p0, LJ4/b1;->d:I

    .line 59
    .line 60
    if-lt v0, v2, :cond_1

    .line 61
    .line 62
    iget-object v3, v1, LJ4/e1;->c:LJ4/z1;

    .line 63
    .line 64
    move-object v2, p1

    .line 65
    move v4, p2

    .line 66
    invoke-interface/range {v2 .. v7}, LJ4/r;->J1(LJ4/q;IIILandroid/os/IBinder;)V

    .line 67
    .line 68
    .line 69
    return-void

    .line 70
    :cond_1
    move-object v2, p1

    .line 71
    move v4, p2

    .line 72
    iget-object p0, v1, LJ4/e1;->c:LJ4/z1;

    .line 73
    .line 74
    invoke-interface {v2, p0, v4, v6, v7}, LJ4/r;->q1(LJ4/q;IILandroid/os/IBinder;)V

    .line 75
    .line 76
    .line 77
    invoke-interface {v2, p0, v4, v5, v6}, LJ4/r;->H1(LJ4/q;III)V

    .line 78
    .line 79
    .line 80
    return-void
.end method
