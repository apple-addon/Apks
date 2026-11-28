.class public final synthetic LJ4/W0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;


# instance fields
.field public final synthetic a:LJ4/e1;

.field public final synthetic b:I

.field public final synthetic c:Lz3/w;


# direct methods
.method public synthetic constructor <init>(LJ4/e1;ILz3/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/W0;->a:LJ4/e1;

    .line 5
    .line 6
    iput p2, p0, LJ4/W0;->b:I

    .line 7
    .line 8
    iput-object p3, p0, LJ4/W0;->c:Lz3/w;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final e(LJ4/r;I)V
    .locals 6

    .line 1
    iget-object v0, p0, LJ4/W0;->a:LJ4/e1;

    .line 2
    .line 3
    invoke-virtual {v0}, LJ4/e1;->x0()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x1

    .line 8
    iget v3, p0, LJ4/W0;->b:I

    .line 9
    .line 10
    iget-object p0, p0, LJ4/W0;->c:Lz3/w;

    .line 11
    .line 12
    const/4 v4, 0x2

    .line 13
    iget-object v5, v0, LJ4/e1;->c:LJ4/z1;

    .line 14
    .line 15
    if-lt v1, v4, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, LJ4/e1;->x0()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p0, v0, v2}, Lz3/w;->d(IZ)Landroid/os/Bundle;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-interface {p1, v5, p2, v3, p0}, LJ4/r;->T2(LJ4/q;IILandroid/os/Bundle;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    add-int/lit8 v1, v3, 0x1

    .line 30
    .line 31
    invoke-virtual {v0}, LJ4/e1;->x0()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-virtual {p0, v0, v2}, Lz3/w;->d(IZ)Landroid/os/Bundle;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-interface {p1, v5, p2, v1, p0}, LJ4/r;->B1(LJ4/q;IILandroid/os/Bundle;)V

    .line 40
    .line 41
    .line 42
    invoke-interface {p1, v5, p2, v3}, LJ4/r;->F(LJ4/q;II)V

    .line 43
    .line 44
    .line 45
    return-void
.end method
