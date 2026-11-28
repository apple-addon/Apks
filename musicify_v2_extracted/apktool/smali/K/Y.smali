.class final LK/Y;
.super Lo1/Y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lo1/Y<",
        "LK/Z;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "LK/Y;",
        "Lo1/Y;",
        "LK/Z;",
        "foundation"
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
.field public final a:LQ/k;

.field public final b:LK/I0;

.field public final c:Z

.field public final d:Z

.field public final e:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(LQ/k;LK/I0;ZZLoi/a;Loi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lo1/Y;-><init>()V

    .line 2
    iput-object p1, p0, LK/Y;->a:LQ/k;

    .line 3
    iput-object p2, p0, LK/Y;->b:LK/I0;

    .line 4
    iput-boolean p3, p0, LK/Y;->c:Z

    .line 5
    iput-boolean p4, p0, LK/Y;->d:Z

    .line 6
    iput-object p5, p0, LK/Y;->e:Loi/a;

    .line 7
    iput-object p6, p0, LK/Y;->f:Loi/a;

    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, LK/Y;->g:Z

    return-void
.end method


# virtual methods
.method public final a()LO0/i$c;
    .locals 8

    .line 1
    new-instance v0, LK/Z;

    .line 2
    .line 3
    iget-object v5, p0, LK/Y;->b:LK/I0;

    .line 4
    .line 5
    iget-boolean v6, p0, LK/Y;->c:Z

    .line 6
    .line 7
    iget-object v1, p0, LK/Y;->e:Loi/a;

    .line 8
    .line 9
    iget-object v2, p0, LK/Y;->f:Loi/a;

    .line 10
    .line 11
    iget-boolean v3, p0, LK/Y;->g:Z

    .line 12
    .line 13
    iget-object v4, p0, LK/Y;->a:LQ/k;

    .line 14
    .line 15
    iget-boolean v7, p0, LK/Y;->d:Z

    .line 16
    .line 17
    invoke-direct/range {v0 .. v7}, LK/Z;-><init>(Loi/a;Loi/a;ZLQ/k;LK/I0;ZZ)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public final c(LO0/i$c;)V
    .locals 8

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LK/Z;

    .line 3
    .line 4
    iget-boolean p1, p0, LK/Y;->g:Z

    .line 5
    .line 6
    iput-boolean p1, v0, LK/Z;->p0:Z

    .line 7
    .line 8
    iget-object p1, v0, LK/Z;->o0:Loi/a;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez p1, :cond_0

    .line 13
    .line 14
    move p1, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move p1, v2

    .line 17
    :goto_0
    iget-object v3, p0, LK/Y;->f:Loi/a;

    .line 18
    .line 19
    if-nez v3, :cond_1

    .line 20
    .line 21
    move v4, v1

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v4, v2

    .line 24
    :goto_1
    if-eq p1, v4, :cond_2

    .line 25
    .line 26
    invoke-virtual {v0}, LK/c;->x2()V

    .line 27
    .line 28
    .line 29
    invoke-static {v0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Lo1/E;->Q()V

    .line 34
    .line 35
    .line 36
    move v2, v1

    .line 37
    :cond_2
    iput-object v3, v0, LK/Z;->o0:Loi/a;

    .line 38
    .line 39
    iget-boolean p1, v0, LK/c;->X:Z

    .line 40
    .line 41
    iget-boolean v4, p0, LK/Y;->d:Z

    .line 42
    .line 43
    if-eq p1, v4, :cond_3

    .line 44
    .line 45
    move p1, v1

    .line 46
    goto :goto_2

    .line 47
    :cond_3
    move p1, v2

    .line 48
    :goto_2
    iget-boolean v3, p0, LK/Y;->c:Z

    .line 49
    .line 50
    const/4 v5, 0x0

    .line 51
    iget-object v1, p0, LK/Y;->a:LQ/k;

    .line 52
    .line 53
    iget-object v2, p0, LK/Y;->b:LK/I0;

    .line 54
    .line 55
    const/4 v6, 0x0

    .line 56
    iget-object v7, p0, LK/Y;->e:Loi/a;

    .line 57
    .line 58
    invoke-virtual/range {v0 .. v7}, LK/c;->F2(LQ/k;LK/I0;ZZLjava/lang/String;Lw1/l;Loi/a;)V

    .line 59
    .line 60
    .line 61
    if-eqz p1, :cond_4

    .line 62
    .line 63
    iget-object p0, v0, LK/c;->b0:Li1/O;

    .line 64
    .line 65
    if-eqz p0, :cond_4

    .line 66
    .line 67
    invoke-interface {p0}, Li1/O;->M0()V

    .line 68
    .line 69
    .line 70
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 71
    .line 72
    :cond_4
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    if-nez p1, :cond_1

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-class v1, LK/Y;

    .line 12
    .line 13
    if-eq v1, v0, :cond_2

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_2
    check-cast p1, LK/Y;

    .line 17
    .line 18
    iget-object v0, p0, LK/Y;->a:LQ/k;

    .line 19
    .line 20
    iget-object v1, p1, LK/Y;->a:LQ/k;

    .line 21
    .line 22
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_3

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_3
    iget-object v0, p0, LK/Y;->b:LK/I0;

    .line 30
    .line 31
    iget-object v1, p1, LK/Y;->b:LK/I0;

    .line 32
    .line 33
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_4

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_4
    iget-boolean v0, p0, LK/Y;->c:Z

    .line 41
    .line 42
    iget-boolean v1, p1, LK/Y;->c:Z

    .line 43
    .line 44
    if-eq v0, v1, :cond_5

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_5
    iget-boolean v0, p0, LK/Y;->d:Z

    .line 48
    .line 49
    iget-boolean v1, p1, LK/Y;->d:Z

    .line 50
    .line 51
    if-eq v0, v1, :cond_6

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_6
    iget-object v0, p0, LK/Y;->e:Loi/a;

    .line 55
    .line 56
    iget-object v1, p1, LK/Y;->e:Loi/a;

    .line 57
    .line 58
    if-eq v0, v1, :cond_7

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_7
    iget-object v0, p0, LK/Y;->f:Loi/a;

    .line 62
    .line 63
    iget-object v1, p1, LK/Y;->f:Loi/a;

    .line 64
    .line 65
    if-eq v0, v1, :cond_8

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_8
    iget-boolean p0, p0, LK/Y;->g:Z

    .line 69
    .line 70
    iget-boolean p1, p1, LK/Y;->g:Z

    .line 71
    .line 72
    if-eq p0, p1, :cond_9

    .line 73
    .line 74
    :goto_0
    const/4 p0, 0x0

    .line 75
    return p0

    .line 76
    :cond_9
    :goto_1
    const/4 p0, 0x1

    .line 77
    return p0
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LK/Y;->a:LQ/k;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v1, v0

    .line 12
    :goto_0
    const/16 v2, 0x1f

    .line 13
    .line 14
    mul-int/2addr v1, v2

    .line 15
    iget-object v3, p0, LK/Y;->b:LK/I0;

    .line 16
    .line 17
    if-eqz v3, :cond_1

    .line 18
    .line 19
    invoke-interface {v3}, LK/I0;->hashCode()I

    .line 20
    .line 21
    .line 22
    move-result v3

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    move v3, v0

    .line 25
    :goto_1
    add-int/2addr v1, v3

    .line 26
    mul-int/2addr v1, v2

    .line 27
    iget-boolean v3, p0, LK/Y;->c:Z

    .line 28
    .line 29
    invoke-static {v1, v2, v3}, LF9/j;->b(IIZ)I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    iget-boolean v2, p0, LK/Y;->d:Z

    .line 34
    .line 35
    const/16 v3, 0x745f

    .line 36
    .line 37
    invoke-static {v1, v3, v2}, LF9/j;->b(IIZ)I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    iget-object v2, p0, LK/Y;->e:Loi/a;

    .line 42
    .line 43
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    add-int/2addr v2, v1

    .line 48
    mul-int/lit16 v2, v2, 0x3c1

    .line 49
    .line 50
    iget-object v1, p0, LK/Y;->f:Loi/a;

    .line 51
    .line 52
    if-eqz v1, :cond_2

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    :cond_2
    add-int/2addr v2, v0

    .line 59
    mul-int/lit16 v2, v2, 0x3c1

    .line 60
    .line 61
    iget-boolean p0, p0, LK/Y;->g:Z

    .line 62
    .line 63
    invoke-static {p0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    add-int/2addr p0, v2

    .line 68
    return p0
.end method
