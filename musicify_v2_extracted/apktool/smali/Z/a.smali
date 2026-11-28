.class final LZ/a;
.super Lo1/Y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lo1/Y<",
        "LZ/d;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "LZ/a;",
        "Lo1/Y;",
        "LZ/d;",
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
.field public final a:Z

.field public final b:LQ/k;

.field public final c:LK/I0;

.field public final d:Z

.field public final e:Z

.field public final f:Lw1/l;

.field public final g:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(ZLQ/k;LK/I0;ZZLw1/l;Loi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lo1/Y;-><init>()V

    .line 2
    iput-boolean p1, p0, LZ/a;->a:Z

    .line 3
    iput-object p2, p0, LZ/a;->b:LQ/k;

    .line 4
    iput-object p3, p0, LZ/a;->c:LK/I0;

    .line 5
    iput-boolean p4, p0, LZ/a;->d:Z

    .line 6
    iput-boolean p5, p0, LZ/a;->e:Z

    .line 7
    iput-object p6, p0, LZ/a;->f:Lw1/l;

    .line 8
    iput-object p7, p0, LZ/a;->g:Loi/a;

    return-void
.end method


# virtual methods
.method public final a()LO0/i$c;
    .locals 8

    .line 1
    new-instance v0, LZ/d;

    .line 2
    .line 3
    iget-object v1, p0, LZ/a;->b:LQ/k;

    .line 4
    .line 5
    iget-object v2, p0, LZ/a;->c:LK/I0;

    .line 6
    .line 7
    iget-boolean v3, p0, LZ/a;->d:Z

    .line 8
    .line 9
    iget-boolean v4, p0, LZ/a;->e:Z

    .line 10
    .line 11
    const/4 v5, 0x0

    .line 12
    iget-object v6, p0, LZ/a;->f:Lw1/l;

    .line 13
    .line 14
    iget-object v7, p0, LZ/a;->g:Loi/a;

    .line 15
    .line 16
    invoke-direct/range {v0 .. v7}, LK/c;-><init>(LQ/k;LK/I0;ZZLjava/lang/String;Lw1/l;Loi/a;)V

    .line 17
    .line 18
    .line 19
    iget-boolean p0, p0, LZ/a;->a:Z

    .line 20
    .line 21
    iput-boolean p0, v0, LZ/d;->p0:Z

    .line 22
    .line 23
    return-object v0
.end method

.method public final c(LO0/i$c;)V
    .locals 8

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LZ/d;

    .line 3
    .line 4
    iget-boolean p1, v0, LZ/d;->p0:Z

    .line 5
    .line 6
    iget-boolean v1, p0, LZ/a;->a:Z

    .line 7
    .line 8
    if-eq p1, v1, :cond_0

    .line 9
    .line 10
    iput-boolean v1, v0, LZ/d;->p0:Z

    .line 11
    .line 12
    invoke-static {v0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Lo1/E;->Q()V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-boolean v4, p0, LZ/a;->e:Z

    .line 20
    .line 21
    const/4 v5, 0x0

    .line 22
    iget-object v1, p0, LZ/a;->b:LQ/k;

    .line 23
    .line 24
    iget-object v2, p0, LZ/a;->c:LK/I0;

    .line 25
    .line 26
    iget-boolean v3, p0, LZ/a;->d:Z

    .line 27
    .line 28
    iget-object v6, p0, LZ/a;->f:Lw1/l;

    .line 29
    .line 30
    iget-object v7, p0, LZ/a;->g:Loi/a;

    .line 31
    .line 32
    invoke-virtual/range {v0 .. v7}, LK/c;->F2(LQ/k;LK/I0;ZZLjava/lang/String;Lw1/l;Loi/a;)V

    .line 33
    .line 34
    .line 35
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
    const-class v1, LZ/a;

    .line 12
    .line 13
    if-eq v1, v0, :cond_2

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_2
    check-cast p1, LZ/a;

    .line 17
    .line 18
    iget-boolean v0, p0, LZ/a;->a:Z

    .line 19
    .line 20
    iget-boolean v1, p1, LZ/a;->a:Z

    .line 21
    .line 22
    if-eq v0, v1, :cond_3

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_3
    iget-object v0, p0, LZ/a;->b:LQ/k;

    .line 26
    .line 27
    iget-object v1, p1, LZ/a;->b:LQ/k;

    .line 28
    .line 29
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_4

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_4
    iget-object v0, p0, LZ/a;->c:LK/I0;

    .line 37
    .line 38
    iget-object v1, p1, LZ/a;->c:LK/I0;

    .line 39
    .line 40
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_5

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_5
    iget-boolean v0, p0, LZ/a;->d:Z

    .line 48
    .line 49
    iget-boolean v1, p1, LZ/a;->d:Z

    .line 50
    .line 51
    if-eq v0, v1, :cond_6

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_6
    iget-boolean v0, p0, LZ/a;->e:Z

    .line 55
    .line 56
    iget-boolean v1, p1, LZ/a;->e:Z

    .line 57
    .line 58
    if-eq v0, v1, :cond_7

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_7
    iget-object v0, p0, LZ/a;->f:Lw1/l;

    .line 62
    .line 63
    iget-object v1, p1, LZ/a;->f:Lw1/l;

    .line 64
    .line 65
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_8

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_8
    iget-object p0, p0, LZ/a;->g:Loi/a;

    .line 73
    .line 74
    iget-object p1, p1, LZ/a;->g:Loi/a;

    .line 75
    .line 76
    if-eq p0, p1, :cond_9

    .line 77
    .line 78
    :goto_0
    const/4 p0, 0x0

    .line 79
    return p0

    .line 80
    :cond_9
    :goto_1
    const/4 p0, 0x1

    .line 81
    return p0
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    iget-boolean v0, p0, LZ/a;->a:Z

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    const/4 v2, 0x0

    .line 11
    iget-object v3, p0, LZ/a;->b:LQ/k;

    .line 12
    .line 13
    if-eqz v3, :cond_0

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v3, v2

    .line 21
    :goto_0
    add-int/2addr v0, v3

    .line 22
    mul-int/2addr v0, v1

    .line 23
    iget-object v3, p0, LZ/a;->c:LK/I0;

    .line 24
    .line 25
    if-eqz v3, :cond_1

    .line 26
    .line 27
    invoke-interface {v3}, LK/I0;->hashCode()I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    move v3, v2

    .line 33
    :goto_1
    add-int/2addr v0, v3

    .line 34
    mul-int/2addr v0, v1

    .line 35
    iget-boolean v3, p0, LZ/a;->d:Z

    .line 36
    .line 37
    invoke-static {v0, v1, v3}, LF9/j;->b(IIZ)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    iget-boolean v3, p0, LZ/a;->e:Z

    .line 42
    .line 43
    invoke-static {v0, v1, v3}, LF9/j;->b(IIZ)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    iget-object v3, p0, LZ/a;->f:Lw1/l;

    .line 48
    .line 49
    if-eqz v3, :cond_2

    .line 50
    .line 51
    iget v2, v3, Lw1/l;->a:I

    .line 52
    .line 53
    invoke-static {v2}, Ljava/lang/Integer;->hashCode(I)I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    :cond_2
    add-int/2addr v0, v2

    .line 58
    mul-int/2addr v0, v1

    .line 59
    iget-object p0, p0, LZ/a;->g:Loi/a;

    .line 60
    .line 61
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    add-int/2addr p0, v0

    .line 66
    return p0
.end method
