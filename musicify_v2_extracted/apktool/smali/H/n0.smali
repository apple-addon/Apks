.class final LH/n0;
.super Lo1/Y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lo1/Y<",
        "LH/L0;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "LH/n0;",
        "Lo1/Y;",
        "LH/L0;",
        "animation"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final a:LI/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/C0<",
            "LH/m0;",
            ">;"
        }
    .end annotation
.end field

.field public final b:LI/C0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/C0<",
            "LH/m0;",
            ">.a<",
            "LO1/l;",
            "LI/p;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LI/C0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/C0<",
            "LH/m0;",
            ">.a<",
            "LO1/j;",
            "LI/p;",
            ">;"
        }
    .end annotation
.end field

.field public final d:LI/C0$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/C0<",
            "LH/m0;",
            ">.a<",
            "LO1/j;",
            "LI/p;",
            ">;"
        }
    .end annotation
.end field

.field public final e:LH/M0;

.field public final f:LH/O0;

.field public final g:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final h:LH/T0;


# direct methods
.method public constructor <init>(LI/C0;LI/C0$a;LI/C0$a;LI/C0$a;LH/M0;LH/O0;Loi/a;LH/T0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI/C0<",
            "LH/m0;",
            ">;",
            "LI/C0<",
            "LH/m0;",
            ">.a<",
            "LO1/l;",
            "LI/p;",
            ">;",
            "LI/C0<",
            "LH/m0;",
            ">.a<",
            "LO1/j;",
            "LI/p;",
            ">;",
            "LI/C0<",
            "LH/m0;",
            ">.a<",
            "LO1/j;",
            "LI/p;",
            ">;",
            "LH/M0;",
            "LH/O0;",
            "Loi/a<",
            "Ljava/lang/Boolean;",
            ">;",
            "LH/T0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lo1/Y;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH/n0;->a:LI/C0;

    .line 5
    .line 6
    iput-object p2, p0, LH/n0;->b:LI/C0$a;

    .line 7
    .line 8
    iput-object p3, p0, LH/n0;->c:LI/C0$a;

    .line 9
    .line 10
    iput-object p4, p0, LH/n0;->d:LI/C0$a;

    .line 11
    .line 12
    iput-object p5, p0, LH/n0;->e:LH/M0;

    .line 13
    .line 14
    iput-object p6, p0, LH/n0;->f:LH/O0;

    .line 15
    .line 16
    iput-object p7, p0, LH/n0;->g:Loi/a;

    .line 17
    .line 18
    iput-object p8, p0, LH/n0;->h:LH/T0;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a()LO0/i$c;
    .locals 9

    .line 1
    new-instance v0, LH/L0;

    .line 2
    .line 3
    iget-object v5, p0, LH/n0;->e:LH/M0;

    .line 4
    .line 5
    iget-object v6, p0, LH/n0;->f:LH/O0;

    .line 6
    .line 7
    iget-object v2, p0, LH/n0;->b:LI/C0$a;

    .line 8
    .line 9
    iget-object v3, p0, LH/n0;->c:LI/C0$a;

    .line 10
    .line 11
    iget-object v4, p0, LH/n0;->d:LI/C0$a;

    .line 12
    .line 13
    iget-object v7, p0, LH/n0;->g:Loi/a;

    .line 14
    .line 15
    iget-object v8, p0, LH/n0;->h:LH/T0;

    .line 16
    .line 17
    iget-object v1, p0, LH/n0;->a:LI/C0;

    .line 18
    .line 19
    invoke-direct/range {v0 .. v8}, LH/L0;-><init>(LI/C0;LI/C0$a;LI/C0$a;LI/C0$a;LH/M0;LH/O0;Loi/a;LH/T0;)V

    .line 20
    .line 21
    .line 22
    return-object v0
.end method

.method public final c(LO0/i$c;)V
    .locals 1

    .line 1
    check-cast p1, LH/L0;

    .line 2
    .line 3
    iget-object v0, p0, LH/n0;->a:LI/C0;

    .line 4
    .line 5
    iput-object v0, p1, LH/L0;->L:LI/C0;

    .line 6
    .line 7
    iget-object v0, p0, LH/n0;->b:LI/C0$a;

    .line 8
    .line 9
    iput-object v0, p1, LH/L0;->M:LI/C0$a;

    .line 10
    .line 11
    iget-object v0, p0, LH/n0;->c:LI/C0$a;

    .line 12
    .line 13
    iput-object v0, p1, LH/L0;->Q:LI/C0$a;

    .line 14
    .line 15
    iget-object v0, p0, LH/n0;->d:LI/C0$a;

    .line 16
    .line 17
    iput-object v0, p1, LH/L0;->T:LI/C0$a;

    .line 18
    .line 19
    iget-object v0, p0, LH/n0;->e:LH/M0;

    .line 20
    .line 21
    iput-object v0, p1, LH/L0;->U:LH/M0;

    .line 22
    .line 23
    iget-object v0, p0, LH/n0;->f:LH/O0;

    .line 24
    .line 25
    iput-object v0, p1, LH/L0;->V:LH/O0;

    .line 26
    .line 27
    iget-object v0, p0, LH/n0;->g:Loi/a;

    .line 28
    .line 29
    iput-object v0, p1, LH/L0;->W:Loi/a;

    .line 30
    .line 31
    iget-object p0, p0, LH/n0;->h:LH/T0;

    .line 32
    .line 33
    iput-object p0, p1, LH/L0;->X:LH/T0;

    .line 34
    .line 35
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, LH/n0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, LH/n0;

    .line 6
    .line 7
    iget-object v0, p1, LH/n0;->a:LI/C0;

    .line 8
    .line 9
    iget-object v1, p0, LH/n0;->a:LI/C0;

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p1, LH/n0;->b:LI/C0$a;

    .line 18
    .line 19
    iget-object v1, p0, LH/n0;->b:LI/C0$a;

    .line 20
    .line 21
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    iget-object v0, p1, LH/n0;->c:LI/C0$a;

    .line 28
    .line 29
    iget-object v1, p0, LH/n0;->c:LI/C0$a;

    .line 30
    .line 31
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_0

    .line 36
    .line 37
    iget-object v0, p1, LH/n0;->d:LI/C0$a;

    .line 38
    .line 39
    iget-object v1, p0, LH/n0;->d:LI/C0$a;

    .line 40
    .line 41
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_0

    .line 46
    .line 47
    iget-object v0, p1, LH/n0;->e:LH/M0;

    .line 48
    .line 49
    iget-object v1, p0, LH/n0;->e:LH/M0;

    .line 50
    .line 51
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-eqz v0, :cond_0

    .line 56
    .line 57
    iget-object v0, p1, LH/n0;->f:LH/O0;

    .line 58
    .line 59
    iget-object v1, p0, LH/n0;->f:LH/O0;

    .line 60
    .line 61
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-eqz v0, :cond_0

    .line 66
    .line 67
    iget-object v0, p1, LH/n0;->g:Loi/a;

    .line 68
    .line 69
    iget-object v1, p0, LH/n0;->g:Loi/a;

    .line 70
    .line 71
    if-ne v0, v1, :cond_0

    .line 72
    .line 73
    iget-object p1, p1, LH/n0;->h:LH/T0;

    .line 74
    .line 75
    iget-object p0, p0, LH/n0;->h:LH/T0;

    .line 76
    .line 77
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    if-eqz p0, :cond_0

    .line 82
    .line 83
    const/4 p0, 0x1

    .line 84
    return p0

    .line 85
    :cond_0
    const/4 p0, 0x0

    .line 86
    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, LH/n0;->a:LI/C0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    iget-object v2, p0, LH/n0;->b:LI/C0$a;

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v2, v1

    .line 20
    :goto_0
    add-int/2addr v0, v2

    .line 21
    mul-int/lit8 v0, v0, 0x1f

    .line 22
    .line 23
    iget-object v2, p0, LH/n0;->c:LI/C0$a;

    .line 24
    .line 25
    if-eqz v2, :cond_1

    .line 26
    .line 27
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move v2, v1

    .line 33
    :goto_1
    add-int/2addr v0, v2

    .line 34
    mul-int/lit8 v0, v0, 0x1f

    .line 35
    .line 36
    iget-object v2, p0, LH/n0;->d:LI/C0$a;

    .line 37
    .line 38
    if-eqz v2, :cond_2

    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    :cond_2
    add-int/2addr v0, v1

    .line 45
    mul-int/lit8 v0, v0, 0x1f

    .line 46
    .line 47
    iget-object v1, p0, LH/n0;->e:LH/M0;

    .line 48
    .line 49
    invoke-virtual {v1}, LH/M0;->hashCode()I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    add-int/2addr v1, v0

    .line 54
    mul-int/lit8 v1, v1, 0x1f

    .line 55
    .line 56
    iget-object v0, p0, LH/n0;->f:LH/O0;

    .line 57
    .line 58
    invoke-virtual {v0}, LH/O0;->hashCode()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    add-int/2addr v0, v1

    .line 63
    mul-int/lit8 v0, v0, 0x1f

    .line 64
    .line 65
    iget-object v1, p0, LH/n0;->g:Loi/a;

    .line 66
    .line 67
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    add-int/2addr v1, v0

    .line 72
    mul-int/lit8 v1, v1, 0x1f

    .line 73
    .line 74
    iget-object p0, p0, LH/n0;->h:LH/T0;

    .line 75
    .line 76
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 77
    .line 78
    .line 79
    move-result p0

    .line 80
    add-int/2addr p0, v1

    .line 81
    return p0
.end method
