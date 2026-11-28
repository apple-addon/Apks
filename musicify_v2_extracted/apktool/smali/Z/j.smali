.class final LZ/j;
.super Lo1/Y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lo1/Y<",
        "LZ/l;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "LZ/j;",
        "Lo1/Y;",
        "LZ/l;",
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
.field public final a:Ly1/a;

.field public final b:LQ/k;

.field public final c:LK/I0;

.field public final d:Z

.field public final e:Lw1/l;

.field public final f:Loi/a;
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

.method public constructor <init>(Ly1/a;LQ/k;LK/I0;ZLw1/l;Loi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lo1/Y;-><init>()V

    .line 2
    iput-object p1, p0, LZ/j;->a:Ly1/a;

    .line 3
    iput-object p2, p0, LZ/j;->b:LQ/k;

    .line 4
    iput-object p3, p0, LZ/j;->c:LK/I0;

    .line 5
    iput-boolean p4, p0, LZ/j;->d:Z

    .line 6
    iput-object p5, p0, LZ/j;->e:Lw1/l;

    .line 7
    iput-object p6, p0, LZ/j;->f:Loi/a;

    return-void
.end method


# virtual methods
.method public final a()LO0/i$c;
    .locals 8

    .line 1
    new-instance v0, LZ/l;

    .line 2
    .line 3
    iget-object v1, p0, LZ/j;->b:LQ/k;

    .line 4
    .line 5
    iget-object v2, p0, LZ/j;->c:LK/I0;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    iget-boolean v4, p0, LZ/j;->d:Z

    .line 9
    .line 10
    const/4 v5, 0x0

    .line 11
    iget-object v6, p0, LZ/j;->e:Lw1/l;

    .line 12
    .line 13
    iget-object v7, p0, LZ/j;->f:Loi/a;

    .line 14
    .line 15
    invoke-direct/range {v0 .. v7}, LK/c;-><init>(LQ/k;LK/I0;ZZLjava/lang/String;Lw1/l;Loi/a;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, LZ/j;->a:Ly1/a;

    .line 19
    .line 20
    iput-object p0, v0, LZ/l;->p0:Ly1/a;

    .line 21
    .line 22
    return-object v0
.end method

.method public final c(LO0/i$c;)V
    .locals 8

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, LZ/l;

    .line 3
    .line 4
    iget-object p1, v0, LZ/l;->p0:Ly1/a;

    .line 5
    .line 6
    iget-object v1, p0, LZ/j;->a:Ly1/a;

    .line 7
    .line 8
    if-eq p1, v1, :cond_0

    .line 9
    .line 10
    iput-object v1, v0, LZ/l;->p0:Ly1/a;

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
    iget-boolean v4, p0, LZ/j;->d:Z

    .line 20
    .line 21
    const/4 v5, 0x0

    .line 22
    iget-object v1, p0, LZ/j;->b:LQ/k;

    .line 23
    .line 24
    iget-object v2, p0, LZ/j;->c:LK/I0;

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    iget-object v6, p0, LZ/j;->e:Lw1/l;

    .line 28
    .line 29
    iget-object v7, p0, LZ/j;->f:Loi/a;

    .line 30
    .line 31
    invoke-virtual/range {v0 .. v7}, LK/c;->F2(LQ/k;LK/I0;ZZLjava/lang/String;Lw1/l;Loi/a;)V

    .line 32
    .line 33
    .line 34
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
    const-class v1, LZ/j;

    .line 12
    .line 13
    if-eq v1, v0, :cond_2

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_2
    check-cast p1, LZ/j;

    .line 17
    .line 18
    iget-object v0, p0, LZ/j;->a:Ly1/a;

    .line 19
    .line 20
    iget-object v1, p1, LZ/j;->a:Ly1/a;

    .line 21
    .line 22
    if-eq v0, v1, :cond_3

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_3
    iget-object v0, p0, LZ/j;->b:LQ/k;

    .line 26
    .line 27
    iget-object v1, p1, LZ/j;->b:LQ/k;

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
    iget-object v0, p0, LZ/j;->c:LK/I0;

    .line 37
    .line 38
    iget-object v1, p1, LZ/j;->c:LK/I0;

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
    iget-boolean v0, p0, LZ/j;->d:Z

    .line 48
    .line 49
    iget-boolean v1, p1, LZ/j;->d:Z

    .line 50
    .line 51
    if-eq v0, v1, :cond_6

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_6
    iget-object v0, p0, LZ/j;->e:Lw1/l;

    .line 55
    .line 56
    iget-object v1, p1, LZ/j;->e:Lw1/l;

    .line 57
    .line 58
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-nez v0, :cond_7

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_7
    iget-object p0, p0, LZ/j;->f:Loi/a;

    .line 66
    .line 67
    iget-object p1, p1, LZ/j;->f:Loi/a;

    .line 68
    .line 69
    if-eq p0, p1, :cond_8

    .line 70
    .line 71
    :goto_0
    const/4 p0, 0x0

    .line 72
    return p0

    .line 73
    :cond_8
    :goto_1
    const/4 p0, 0x1

    .line 74
    return p0
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, LZ/j;->a:Ly1/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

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
    iget-object v3, p0, LZ/j;->b:LQ/k;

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
    iget-object v3, p0, LZ/j;->c:LK/I0;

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
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iget-boolean v3, p0, LZ/j;->d:Z

    .line 40
    .line 41
    invoke-static {v0, v1, v3}, LF9/j;->b(IIZ)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    iget-object v3, p0, LZ/j;->e:Lw1/l;

    .line 46
    .line 47
    if-eqz v3, :cond_2

    .line 48
    .line 49
    iget v2, v3, Lw1/l;->a:I

    .line 50
    .line 51
    invoke-static {v2}, Ljava/lang/Integer;->hashCode(I)I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    :cond_2
    add-int/2addr v0, v2

    .line 56
    mul-int/2addr v0, v1

    .line 57
    iget-object p0, p0, LZ/j;->f:Loi/a;

    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    add-int/2addr p0, v0

    .line 64
    return p0
.end method
