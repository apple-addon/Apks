.class public final Lo0/g;
.super Lo1/Y;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lo1/Y<",
        "Lo0/h;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"
    }
    d2 = {
        "Lo0/g;",
        "Lo1/Y;",
        "Lo0/h;",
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
.field public final a:Lz1/c;

.field public final b:Lz1/X;

.field public final c:LD1/f$a;

.field public final d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lz1/Q;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final e:I

.field public final f:Z

.field public final g:I

.field public final h:I

.field public final j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz1/c$d<",
            "Lz1/A;",
            ">;>;"
        }
    .end annotation
.end field

.field public final k:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/util/List<",
            "LU0/d;",
            ">;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final l:Lo0/i;

.field public final x:LV0/C;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Lz1/c;Lz1/X;LD1/f$a;Loi/l;IZIILjava/util/List;Loi/l;Lo0/i;LV0/C;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lo1/Y;-><init>()V

    .line 2
    iput-object p1, p0, Lo0/g;->a:Lz1/c;

    .line 3
    iput-object p2, p0, Lo0/g;->b:Lz1/X;

    .line 4
    iput-object p3, p0, Lo0/g;->c:LD1/f$a;

    .line 5
    iput-object p4, p0, Lo0/g;->d:Loi/l;

    .line 6
    iput p5, p0, Lo0/g;->e:I

    .line 7
    iput-boolean p6, p0, Lo0/g;->f:Z

    .line 8
    iput p7, p0, Lo0/g;->g:I

    .line 9
    iput p8, p0, Lo0/g;->h:I

    .line 10
    iput-object p9, p0, Lo0/g;->j:Ljava/util/List;

    .line 11
    iput-object p10, p0, Lo0/g;->k:Loi/l;

    .line 12
    iput-object p11, p0, Lo0/g;->l:Lo0/i;

    .line 13
    iput-object p12, p0, Lo0/g;->x:LV0/C;

    return-void
.end method


# virtual methods
.method public final a()LO0/i$c;
    .locals 13

    .line 1
    new-instance v0, Lo0/h;

    .line 2
    .line 3
    iget-object v11, p0, Lo0/g;->l:Lo0/i;

    .line 4
    .line 5
    iget-object v12, p0, Lo0/g;->x:LV0/C;

    .line 6
    .line 7
    iget-object v1, p0, Lo0/g;->a:Lz1/c;

    .line 8
    .line 9
    iget-object v2, p0, Lo0/g;->b:Lz1/X;

    .line 10
    .line 11
    iget-object v3, p0, Lo0/g;->c:LD1/f$a;

    .line 12
    .line 13
    iget-object v4, p0, Lo0/g;->d:Loi/l;

    .line 14
    .line 15
    iget v5, p0, Lo0/g;->e:I

    .line 16
    .line 17
    iget-boolean v6, p0, Lo0/g;->f:Z

    .line 18
    .line 19
    iget v7, p0, Lo0/g;->g:I

    .line 20
    .line 21
    iget v8, p0, Lo0/g;->h:I

    .line 22
    .line 23
    iget-object v9, p0, Lo0/g;->j:Ljava/util/List;

    .line 24
    .line 25
    iget-object v10, p0, Lo0/g;->k:Loi/l;

    .line 26
    .line 27
    invoke-direct/range {v0 .. v12}, Lo0/h;-><init>(Lz1/c;Lz1/X;LD1/f$a;Loi/l;IZIILjava/util/List;Loi/l;Lo0/i;LV0/C;)V

    .line 28
    .line 29
    .line 30
    return-object v0
.end method

.method public final c(LO0/i$c;)V
    .locals 11

    .line 1
    check-cast p1, Lo0/h;

    .line 2
    .line 3
    iget-object v0, p1, Lo0/h;->T:Lo0/o;

    .line 4
    .line 5
    iget-object v1, v0, Lo0/o;->b0:LV0/C;

    .line 6
    .line 7
    iget-object v2, p0, Lo0/g;->x:LV0/C;

    .line 8
    .line 9
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    iput-object v2, v0, Lo0/o;->b0:LV0/C;

    .line 14
    .line 15
    iget-object v4, p0, Lo0/g;->b:Lz1/X;

    .line 16
    .line 17
    if-eqz v1, :cond_1

    .line 18
    .line 19
    iget-object v1, v0, Lo0/o;->M:Lz1/X;

    .line 20
    .line 21
    if-eq v4, v1, :cond_0

    .line 22
    .line 23
    iget-object v2, v4, Lz1/X;->a:Lz1/L;

    .line 24
    .line 25
    iget-object v1, v1, Lz1/X;->a:Lz1/L;

    .line 26
    .line 27
    invoke-virtual {v2, v1}, Lz1/L;->b(Lz1/L;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    :goto_0
    const/4 v1, 0x0

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    const/4 v1, 0x1

    .line 40
    :goto_1
    iget-object v2, p0, Lo0/g;->a:Lz1/c;

    .line 41
    .line 42
    invoke-virtual {v0, v2}, Lo0/o;->w2(Lz1/c;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    iget-boolean v8, p0, Lo0/g;->f:Z

    .line 47
    .line 48
    iget-object v9, p0, Lo0/g;->c:LD1/f$a;

    .line 49
    .line 50
    iget-object v3, p1, Lo0/h;->T:Lo0/o;

    .line 51
    .line 52
    iget-object v5, p0, Lo0/g;->j:Ljava/util/List;

    .line 53
    .line 54
    iget v6, p0, Lo0/g;->h:I

    .line 55
    .line 56
    iget v7, p0, Lo0/g;->g:I

    .line 57
    .line 58
    iget v10, p0, Lo0/g;->e:I

    .line 59
    .line 60
    invoke-virtual/range {v3 .. v10}, Lo0/o;->v2(Lz1/X;Ljava/util/List;IIZLD1/f$a;I)Z

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    const/4 v4, 0x0

    .line 65
    iget-object v5, p0, Lo0/g;->d:Loi/l;

    .line 66
    .line 67
    iget-object v6, p0, Lo0/g;->k:Loi/l;

    .line 68
    .line 69
    iget-object p0, p0, Lo0/g;->l:Lo0/i;

    .line 70
    .line 71
    invoke-virtual {v0, v5, v6, p0, v4}, Lo0/o;->u2(Loi/l;Loi/l;Lo0/i;Loi/l;)Z

    .line 72
    .line 73
    .line 74
    move-result v4

    .line 75
    invoke-virtual {v0, v1, v2, v3, v4}, Lo0/o;->r2(ZZZZ)V

    .line 76
    .line 77
    .line 78
    iput-object p0, p1, Lo0/h;->Q:Lo0/i;

    .line 79
    .line 80
    invoke-static {p1}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-virtual {p0}, Lo1/E;->P()V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lo0/g;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lo0/g;

    .line 12
    .line 13
    iget-object v1, p1, Lo0/g;->x:LV0/C;

    .line 14
    .line 15
    iget-object v3, p0, Lo0/g;->x:LV0/C;

    .line 16
    .line 17
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    iget-object v1, p0, Lo0/g;->a:Lz1/c;

    .line 25
    .line 26
    iget-object v3, p1, Lo0/g;->a:Lz1/c;

    .line 27
    .line 28
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    iget-object v1, p0, Lo0/g;->b:Lz1/X;

    .line 36
    .line 37
    iget-object v3, p1, Lo0/g;->b:Lz1/X;

    .line 38
    .line 39
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    if-nez v1, :cond_4

    .line 44
    .line 45
    return v2

    .line 46
    :cond_4
    iget-object v1, p0, Lo0/g;->j:Ljava/util/List;

    .line 47
    .line 48
    iget-object v3, p1, Lo0/g;->j:Ljava/util/List;

    .line 49
    .line 50
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_5

    .line 55
    .line 56
    return v2

    .line 57
    :cond_5
    iget-object v1, p0, Lo0/g;->c:LD1/f$a;

    .line 58
    .line 59
    iget-object v3, p1, Lo0/g;->c:LD1/f$a;

    .line 60
    .line 61
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_6

    .line 66
    .line 67
    return v2

    .line 68
    :cond_6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 69
    .line 70
    .line 71
    iget-object v1, p0, Lo0/g;->d:Loi/l;

    .line 72
    .line 73
    iget-object v3, p1, Lo0/g;->d:Loi/l;

    .line 74
    .line 75
    if-eq v1, v3, :cond_7

    .line 76
    .line 77
    return v2

    .line 78
    :cond_7
    iget v1, p1, Lo0/g;->e:I

    .line 79
    .line 80
    iget v3, p0, Lo0/g;->e:I

    .line 81
    .line 82
    if-ne v3, v1, :cond_d

    .line 83
    .line 84
    iget-boolean v1, p0, Lo0/g;->f:Z

    .line 85
    .line 86
    iget-boolean v3, p1, Lo0/g;->f:Z

    .line 87
    .line 88
    if-eq v1, v3, :cond_8

    .line 89
    .line 90
    return v2

    .line 91
    :cond_8
    iget v1, p0, Lo0/g;->g:I

    .line 92
    .line 93
    iget v3, p1, Lo0/g;->g:I

    .line 94
    .line 95
    if-eq v1, v3, :cond_9

    .line 96
    .line 97
    return v2

    .line 98
    :cond_9
    iget v1, p0, Lo0/g;->h:I

    .line 99
    .line 100
    iget v3, p1, Lo0/g;->h:I

    .line 101
    .line 102
    if-eq v1, v3, :cond_a

    .line 103
    .line 104
    return v2

    .line 105
    :cond_a
    iget-object v1, p0, Lo0/g;->k:Loi/l;

    .line 106
    .line 107
    iget-object v3, p1, Lo0/g;->k:Loi/l;

    .line 108
    .line 109
    if-eq v1, v3, :cond_b

    .line 110
    .line 111
    return v2

    .line 112
    :cond_b
    iget-object p0, p0, Lo0/g;->l:Lo0/i;

    .line 113
    .line 114
    iget-object p1, p1, Lo0/g;->l:Lo0/i;

    .line 115
    .line 116
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result p0

    .line 120
    if-nez p0, :cond_c

    .line 121
    .line 122
    return v2

    .line 123
    :cond_c
    return v0

    .line 124
    :cond_d
    return v2
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Lo0/g;->a:Lz1/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lz1/c;->hashCode()I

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
    iget-object v2, p0, Lo0/g;->b:Lz1/X;

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, LJ3/C;->c(IILz1/X;)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v2, p0, Lo0/g;->c:LD1/f$a;

    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    add-int/2addr v2, v0

    .line 23
    mul-int/2addr v2, v1

    .line 24
    const/4 v0, 0x0

    .line 25
    iget-object v3, p0, Lo0/g;->d:Loi/l;

    .line 26
    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    move v3, v0

    .line 35
    :goto_0
    add-int/2addr v2, v3

    .line 36
    mul-int/2addr v2, v1

    .line 37
    iget v3, p0, Lo0/g;->e:I

    .line 38
    .line 39
    invoke-static {v3, v2, v1}, LI/W;->a(III)I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    iget-boolean v3, p0, Lo0/g;->f:Z

    .line 44
    .line 45
    invoke-static {v2, v1, v3}, LF9/j;->b(IIZ)I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    iget v3, p0, Lo0/g;->g:I

    .line 50
    .line 51
    add-int/2addr v2, v3

    .line 52
    mul-int/2addr v2, v1

    .line 53
    iget v3, p0, Lo0/g;->h:I

    .line 54
    .line 55
    add-int/2addr v2, v3

    .line 56
    mul-int/2addr v2, v1

    .line 57
    iget-object v3, p0, Lo0/g;->j:Ljava/util/List;

    .line 58
    .line 59
    if-eqz v3, :cond_1

    .line 60
    .line 61
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    goto :goto_1

    .line 66
    :cond_1
    move v3, v0

    .line 67
    :goto_1
    add-int/2addr v2, v3

    .line 68
    mul-int/2addr v2, v1

    .line 69
    iget-object v3, p0, Lo0/g;->k:Loi/l;

    .line 70
    .line 71
    if-eqz v3, :cond_2

    .line 72
    .line 73
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    goto :goto_2

    .line 78
    :cond_2
    move v3, v0

    .line 79
    :goto_2
    add-int/2addr v2, v3

    .line 80
    mul-int/2addr v2, v1

    .line 81
    iget-object v1, p0, Lo0/g;->l:Lo0/i;

    .line 82
    .line 83
    if-eqz v1, :cond_3

    .line 84
    .line 85
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    goto :goto_3

    .line 90
    :cond_3
    move v1, v0

    .line 91
    :goto_3
    add-int/2addr v2, v1

    .line 92
    mul-int/lit16 v2, v2, 0x3c1

    .line 93
    .line 94
    iget-object p0, p0, Lo0/g;->x:LV0/C;

    .line 95
    .line 96
    if-eqz p0, :cond_4

    .line 97
    .line 98
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    :cond_4
    add-int/2addr v2, v0

    .line 103
    return v2
.end method
