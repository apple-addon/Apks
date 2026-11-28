.class public final LL3/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LV3/j$a;
.implements LV3/j$e;
.implements LR3/K;
.implements LZ3/p;
.implements LR3/I$c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LL3/m$b;,
        LL3/m$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LV3/j$a<",
        "LS3/b;",
        ">;",
        "LV3/j$e;",
        "LR3/K;",
        "LZ3/p;",
        "LR3/I$c;"
    }
.end annotation


# static fields
.field public static final C0:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public A0:Lz3/p;

.field public B0:LL3/g;

.field public final H:LL3/f$b;

.field public final L:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LL3/g;",
            ">;"
        }
    .end annotation
.end field

.field public final M:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LL3/g;",
            ">;"
        }
    .end annotation
.end field

.field public final Q:LL3/k;

.field public final T:LJ4/p4;

.field public final U:Landroid/os/Handler;

.field public final V:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LL3/j;",
            ">;"
        }
    .end annotation
.end field

.field public final W:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lz3/p;",
            ">;"
        }
    .end annotation
.end field

.field public X:LS3/b;

.field public Y:[LL3/m$b;

.field public Z:[I

.field public final a:Ljava/lang/String;

.field public final a0:Ljava/util/HashSet;

.field public final b:I

.field public final b0:Landroid/util/SparseIntArray;

.field public final c:LL3/i$a;

.field public c0:LL3/m$a;

.field public final d:LL3/f;

.field public d0:I

.field public final e:LV3/b;

.field public e0:I

.field public final f:Lz3/r;

.field public f0:Z

.field public final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz3/r;",
            ">;"
        }
    .end annotation
.end field

.field public g0:Z

.field public final h:Landroidx/media3/exoplayer/drm/k;

.field public h0:I

.field public i0:Lz3/r;

.field public final j:Landroidx/media3/exoplayer/drm/j$a;

.field public j0:Lz3/r;

.field public final k:LV3/h;

.field public k0:Z

.field public final l:LV3/j;

.field public l0:LR3/T;

.field public m0:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lz3/N;",
            ">;"
        }
    .end annotation
.end field

.field public n0:[I

.field public o0:I

.field public p0:Z

.field public q0:[Z

.field public r0:[Z

.field public s0:J

.field public t0:J

.field public u0:Z

.field public v0:Z

.field public w0:Z

.field public final x:LR3/z$a;

.field public x0:J

.field public final y:I

.field public y0:Z

.field public z0:J


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    const/4 v2, 0x2

    .line 9
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const/4 v3, 0x5

    .line 14
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    filled-new-array {v1, v2, v3}, [Ljava/lang/Integer;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sput-object v0, LL3/m;->C0:Ljava/util/Set;

    .line 34
    .line 35
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILL3/i$a;LL3/f;Ljava/util/Map;LV3/b;JLz3/r;Ljava/util/List;Landroidx/media3/exoplayer/drm/k;Landroidx/media3/exoplayer/drm/j$a;LV3/h;LR3/z$a;ILW3/a;)V
    .locals 4

    .line 1
    move-object/from16 v0, p16

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "HlsSampleStreamWrapper() uid: "

    .line 7
    .line 8
    const-string v2, " trackType: "

    .line 9
    .line 10
    const-string v3, " positionUs: "

    .line 11
    .line 12
    invoke-static {v1, p2, p1, v2, v3}, LJ3/G;->c(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1, p7, p8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v1}, LC3/x;->b(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iput-object p1, p0, LL3/m;->a:Ljava/lang/String;

    .line 27
    .line 28
    iput p2, p0, LL3/m;->b:I

    .line 29
    .line 30
    iput-object p3, p0, LL3/m;->c:LL3/i$a;

    .line 31
    .line 32
    iput-object p4, p0, LL3/m;->d:LL3/f;

    .line 33
    .line 34
    iput-object p5, p0, LL3/m;->W:Ljava/util/Map;

    .line 35
    .line 36
    iput-object p6, p0, LL3/m;->e:LV3/b;

    .line 37
    .line 38
    iput-object p9, p0, LL3/m;->f:Lz3/r;

    .line 39
    .line 40
    move-object p1, p10

    .line 41
    iput-object p1, p0, LL3/m;->g:Ljava/util/List;

    .line 42
    .line 43
    move-object p1, p11

    .line 44
    iput-object p1, p0, LL3/m;->h:Landroidx/media3/exoplayer/drm/k;

    .line 45
    .line 46
    move-object/from16 p1, p12

    .line 47
    .line 48
    iput-object p1, p0, LL3/m;->j:Landroidx/media3/exoplayer/drm/j$a;

    .line 49
    .line 50
    move-object/from16 p1, p13

    .line 51
    .line 52
    iput-object p1, p0, LL3/m;->k:LV3/h;

    .line 53
    .line 54
    move-object/from16 p1, p14

    .line 55
    .line 56
    iput-object p1, p0, LL3/m;->x:LR3/z$a;

    .line 57
    .line 58
    move/from16 p1, p15

    .line 59
    .line 60
    iput p1, p0, LL3/m;->y:I

    .line 61
    .line 62
    if-eqz v0, :cond_0

    .line 63
    .line 64
    new-instance p1, LV3/j;

    .line 65
    .line 66
    invoke-direct {p1, v0}, LV3/j;-><init>(LW3/a;)V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_0
    new-instance p1, LV3/j;

    .line 71
    .line 72
    const-string p2, "Loader:HlsSampleStreamWrapper"

    .line 73
    .line 74
    invoke-direct {p1, p2}, LV3/j;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    :goto_0
    iput-object p1, p0, LL3/m;->l:LV3/j;

    .line 78
    .line 79
    new-instance p1, LL3/f$b;

    .line 80
    .line 81
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 82
    .line 83
    .line 84
    const/4 p2, 0x0

    .line 85
    iput-object p2, p1, LL3/f$b;->a:LS3/b;

    .line 86
    .line 87
    const/4 p3, 0x0

    .line 88
    iput-boolean p3, p1, LL3/f$b;->b:Z

    .line 89
    .line 90
    iput-object p2, p1, LL3/f$b;->c:Landroid/net/Uri;

    .line 91
    .line 92
    iput-object p1, p0, LL3/m;->H:LL3/f$b;

    .line 93
    .line 94
    new-array p1, p3, [I

    .line 95
    .line 96
    iput-object p1, p0, LL3/m;->Z:[I

    .line 97
    .line 98
    new-instance p1, Ljava/util/HashSet;

    .line 99
    .line 100
    sget-object p4, LL3/m;->C0:Ljava/util/Set;

    .line 101
    .line 102
    invoke-interface {p4}, Ljava/util/Set;->size()I

    .line 103
    .line 104
    .line 105
    move-result p5

    .line 106
    invoke-direct {p1, p5}, Ljava/util/HashSet;-><init>(I)V

    .line 107
    .line 108
    .line 109
    iput-object p1, p0, LL3/m;->a0:Ljava/util/HashSet;

    .line 110
    .line 111
    new-instance p1, Landroid/util/SparseIntArray;

    .line 112
    .line 113
    invoke-interface {p4}, Ljava/util/Set;->size()I

    .line 114
    .line 115
    .line 116
    move-result p4

    .line 117
    invoke-direct {p1, p4}, Landroid/util/SparseIntArray;-><init>(I)V

    .line 118
    .line 119
    .line 120
    iput-object p1, p0, LL3/m;->b0:Landroid/util/SparseIntArray;

    .line 121
    .line 122
    new-array p1, p3, [LL3/m$b;

    .line 123
    .line 124
    iput-object p1, p0, LL3/m;->Y:[LL3/m$b;

    .line 125
    .line 126
    new-array p1, p3, [Z

    .line 127
    .line 128
    iput-object p1, p0, LL3/m;->r0:[Z

    .line 129
    .line 130
    new-array p1, p3, [Z

    .line 131
    .line 132
    iput-object p1, p0, LL3/m;->q0:[Z

    .line 133
    .line 134
    new-instance p1, Ljava/util/ArrayList;

    .line 135
    .line 136
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 137
    .line 138
    .line 139
    iput-object p1, p0, LL3/m;->L:Ljava/util/ArrayList;

    .line 140
    .line 141
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    iput-object p1, p0, LL3/m;->M:Ljava/util/List;

    .line 146
    .line 147
    new-instance p1, Ljava/util/ArrayList;

    .line 148
    .line 149
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 150
    .line 151
    .line 152
    iput-object p1, p0, LL3/m;->V:Ljava/util/ArrayList;

    .line 153
    .line 154
    new-instance p1, LL3/k;

    .line 155
    .line 156
    invoke-direct {p1, p0}, LL3/k;-><init>(LL3/m;)V

    .line 157
    .line 158
    .line 159
    iput-object p1, p0, LL3/m;->Q:LL3/k;

    .line 160
    .line 161
    new-instance p1, LJ4/p4;

    .line 162
    .line 163
    const/4 p3, 0x1

    .line 164
    invoke-direct {p1, p0, p3}, LJ4/p4;-><init>(Ljava/lang/Object;I)V

    .line 165
    .line 166
    .line 167
    iput-object p1, p0, LL3/m;->T:LJ4/p4;

    .line 168
    .line 169
    invoke-static {p2}, LC3/d0;->p(LX3/i$e;)Landroid/os/Handler;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    iput-object p1, p0, LL3/m;->U:Landroid/os/Handler;

    .line 174
    .line 175
    iput-wide p7, p0, LL3/m;->s0:J

    .line 176
    .line 177
    iput-wide p7, p0, LL3/m;->t0:J

    .line 178
    .line 179
    const-wide/high16 p1, -0x8000000000000000L

    .line 180
    .line 181
    iput-wide p1, p0, LL3/m;->x0:J

    .line 182
    .line 183
    return-void
.end method

.method public static n(II)LZ3/l;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Unmapped track with id "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string p0, " of type "

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    new-instance p0, LZ3/l;

    .line 27
    .line 28
    invoke-direct {p0}, LZ3/l;-><init>()V

    .line 29
    .line 30
    .line 31
    return-object p0
.end method

.method public static p(Lz3/r;Lz3/r;Z)Lz3/r;
    .locals 8

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    return-object p1

    .line 4
    :cond_0
    iget-object v0, p1, Lz3/r;->o:Ljava/lang/String;

    .line 5
    .line 6
    invoke-static {v0}, Lz3/A;->h(Ljava/lang/String;)I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    iget-object v2, p0, Lz3/r;->k:Ljava/lang/String;

    .line 11
    .line 12
    invoke-static {v1, v2}, LC3/d0;->t(ILjava/lang/String;)I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    const/4 v4, 0x1

    .line 17
    if-ne v3, v4, :cond_1

    .line 18
    .line 19
    invoke-static {v2, v1}, LC3/d0;->u(Ljava/lang/String;I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {v0}, Lz3/A;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-static {v2, v0}, Lz3/A;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    move-object v7, v2

    .line 33
    move-object v2, v0

    .line 34
    move-object v0, v7

    .line 35
    :goto_0
    invoke-virtual {p1}, Lz3/r;->a()Lz3/r$a;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    iget-object v5, p0, Lz3/r;->a:Ljava/lang/String;

    .line 40
    .line 41
    iput-object v5, v3, Lz3/r$a;->a:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v5, p0, Lz3/r;->b:Ljava/lang/String;

    .line 44
    .line 45
    iput-object v5, v3, Lz3/r$a;->b:Ljava/lang/String;

    .line 46
    .line 47
    iget-object v5, p0, Lz3/r;->c:LUf/E;

    .line 48
    .line 49
    invoke-static {v5}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    iput-object v5, v3, Lz3/r$a;->c:LUf/E;

    .line 54
    .line 55
    iget-object v5, p0, Lz3/r;->d:Ljava/lang/String;

    .line 56
    .line 57
    iput-object v5, v3, Lz3/r$a;->d:Ljava/lang/String;

    .line 58
    .line 59
    iget v5, p0, Lz3/r;->e:I

    .line 60
    .line 61
    iput v5, v3, Lz3/r$a;->e:I

    .line 62
    .line 63
    iget v5, p0, Lz3/r;->f:I

    .line 64
    .line 65
    iput v5, v3, Lz3/r$a;->f:I

    .line 66
    .line 67
    const/4 v5, -0x1

    .line 68
    if-eqz p2, :cond_2

    .line 69
    .line 70
    iget v6, p0, Lz3/r;->h:I

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    move v6, v5

    .line 74
    :goto_1
    iput v6, v3, Lz3/r$a;->h:I

    .line 75
    .line 76
    if-eqz p2, :cond_3

    .line 77
    .line 78
    iget p2, p0, Lz3/r;->i:I

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_3
    move p2, v5

    .line 82
    :goto_2
    iput p2, v3, Lz3/r$a;->i:I

    .line 83
    .line 84
    iput-object v0, v3, Lz3/r$a;->j:Ljava/lang/String;

    .line 85
    .line 86
    const/4 p2, 0x2

    .line 87
    if-ne v1, p2, :cond_4

    .line 88
    .line 89
    iget p2, p0, Lz3/r;->v:I

    .line 90
    .line 91
    iput p2, v3, Lz3/r$a;->u:I

    .line 92
    .line 93
    iget p2, p0, Lz3/r;->w:I

    .line 94
    .line 95
    iput p2, v3, Lz3/r$a;->v:I

    .line 96
    .line 97
    iget p2, p0, Lz3/r;->z:F

    .line 98
    .line 99
    iput p2, v3, Lz3/r$a;->y:F

    .line 100
    .line 101
    iget-object p2, p0, Lz3/r;->R:Ljava/lang/String;

    .line 102
    .line 103
    iput-object p2, v3, Lz3/r$a;->Q:Ljava/lang/String;

    .line 104
    .line 105
    iget p2, p0, Lz3/r;->T:I

    .line 106
    .line 107
    iput p2, v3, Lz3/r$a;->S:I

    .line 108
    .line 109
    iget-object p2, p0, Lz3/r;->S:Ljava/lang/String;

    .line 110
    .line 111
    iput-object p2, v3, Lz3/r$a;->R:Ljava/lang/String;

    .line 112
    .line 113
    iget-object p2, p0, Lz3/r;->Q:Ljava/lang/String;

    .line 114
    .line 115
    iput-object p2, v3, Lz3/r$a;->P:Ljava/lang/String;

    .line 116
    .line 117
    iget-boolean p2, p0, Lz3/r;->V:Z

    .line 118
    .line 119
    iput-boolean p2, v3, Lz3/r$a;->U:Z

    .line 120
    .line 121
    :cond_4
    if-eqz v2, :cond_5

    .line 122
    .line 123
    invoke-static {v2}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p2

    .line 127
    iput-object p2, v3, Lz3/r$a;->n:Ljava/lang/String;

    .line 128
    .line 129
    :cond_5
    iget p2, p0, Lz3/r;->G:I

    .line 130
    .line 131
    if-eq p2, v5, :cond_6

    .line 132
    .line 133
    if-ne v1, v4, :cond_6

    .line 134
    .line 135
    iput p2, v3, Lz3/r$a;->F:I

    .line 136
    .line 137
    :cond_6
    iget-object p2, p0, Lz3/r;->l:Lz3/z;

    .line 138
    .line 139
    if-eqz p2, :cond_8

    .line 140
    .line 141
    iget-object p1, p1, Lz3/r;->l:Lz3/z;

    .line 142
    .line 143
    if-eqz p1, :cond_7

    .line 144
    .line 145
    invoke-virtual {p1, p2}, Lz3/z;->b(Lz3/z;)Lz3/z;

    .line 146
    .line 147
    .line 148
    move-result-object p2

    .line 149
    :cond_7
    iput-object p2, v3, Lz3/r$a;->k:Lz3/z;

    .line 150
    .line 151
    :cond_8
    iget-object p0, p0, Lz3/r;->U:Ljava/lang/String;

    .line 152
    .line 153
    if-eqz p0, :cond_9

    .line 154
    .line 155
    iput-object p0, v3, Lz3/r$a;->T:Ljava/lang/String;

    .line 156
    .line 157
    :cond_9
    new-instance p0, Lz3/r;

    .line 158
    .line 159
    invoke-direct {p0, v3}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 160
    .line 161
    .line 162
    return-object p0
.end method

.method public static s(I)I
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eq p0, v1, :cond_2

    .line 4
    .line 5
    const/4 v2, 0x3

    .line 6
    if-eq p0, v0, :cond_1

    .line 7
    .line 8
    if-eq p0, v2, :cond_0

    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    return p0

    .line 12
    :cond_0
    return v1

    .line 13
    :cond_1
    return v2

    .line 14
    :cond_2
    return v0
.end method


# virtual methods
.method public final a(Landroidx/media3/exoplayer/f;)Z
    .locals 65

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v2, 0x1

    .line 4
    iget-boolean v3, v0, LL3/m;->w0:Z

    .line 5
    .line 6
    const/4 v4, 0x0

    .line 7
    if-nez v3, :cond_49

    .line 8
    .line 9
    iget-object v3, v0, LL3/m;->l:LV3/j;

    .line 10
    .line 11
    invoke-virtual {v3}, LV3/j;->b()Z

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    if-nez v5, :cond_49

    .line 16
    .line 17
    iget-object v5, v3, LV3/j;->c:Ljava/io/IOException;

    .line 18
    .line 19
    if-eqz v5, :cond_0

    .line 20
    .line 21
    return v4

    .line 22
    :cond_0
    invoke-virtual {v0}, LL3/m;->t()Z

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    if-eqz v5, :cond_2

    .line 32
    .line 33
    sget-object v5, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 34
    .line 35
    iget-wide v8, v0, LL3/m;->t0:J

    .line 36
    .line 37
    iget-object v10, v0, LL3/m;->Y:[LL3/m$b;

    .line 38
    .line 39
    array-length v11, v10

    .line 40
    move v12, v4

    .line 41
    :goto_0
    if-ge v12, v11, :cond_1

    .line 42
    .line 43
    aget-object v13, v10, v12

    .line 44
    .line 45
    iget-wide v14, v0, LL3/m;->t0:J

    .line 46
    .line 47
    iput-wide v14, v13, LR3/I;->t:J

    .line 48
    .line 49
    add-int/2addr v12, v2

    .line 50
    goto :goto_0

    .line 51
    :cond_1
    move/from16 v18, v2

    .line 52
    .line 53
    move-object v12, v5

    .line 54
    move-wide/from16 v16, v6

    .line 55
    .line 56
    move-wide v1, v8

    .line 57
    move-wide v14, v1

    .line 58
    goto :goto_5

    .line 59
    :cond_2
    invoke-virtual {v0}, LL3/m;->r()LL3/g;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    iget-boolean v8, v5, LL3/g;->H:Z

    .line 64
    .line 65
    iget-wide v9, v5, LS3/b;->g:J

    .line 66
    .line 67
    if-eqz v8, :cond_5

    .line 68
    .line 69
    invoke-virtual {v5}, LL3/g;->c()Z

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    if-nez v8, :cond_3

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_3
    iget-wide v11, v5, LL3/g;->K:J

    .line 77
    .line 78
    cmp-long v5, v11, v6

    .line 79
    .line 80
    if-eqz v5, :cond_4

    .line 81
    .line 82
    add-long/2addr v9, v11

    .line 83
    goto :goto_1

    .line 84
    :cond_4
    move-wide v9, v6

    .line 85
    :goto_1
    move-wide v8, v9

    .line 86
    goto :goto_3

    .line 87
    :cond_5
    :goto_2
    iget-wide v11, v0, LL3/m;->s0:J

    .line 88
    .line 89
    invoke-static {v11, v12, v9, v10}, Ljava/lang/Math;->max(JJ)J

    .line 90
    .line 91
    .line 92
    move-result-wide v8

    .line 93
    :goto_3
    iget-wide v10, v0, LL3/m;->s0:J

    .line 94
    .line 95
    iget-boolean v5, v0, LL3/m;->f0:Z

    .line 96
    .line 97
    iget-object v12, v0, LL3/m;->M:Ljava/util/List;

    .line 98
    .line 99
    if-eqz v5, :cond_6

    .line 100
    .line 101
    iget-object v5, v0, LL3/m;->Y:[LL3/m$b;

    .line 102
    .line 103
    array-length v13, v5

    .line 104
    move v14, v4

    .line 105
    :goto_4
    if-ge v14, v13, :cond_6

    .line 106
    .line 107
    aget-object v15, v5, v14

    .line 108
    .line 109
    monitor-enter v15

    .line 110
    move-wide/from16 v16, v6

    .line 111
    .line 112
    :try_start_0
    iget-wide v6, v15, LR3/I;->v:J

    .line 113
    .line 114
    move/from16 v18, v2

    .line 115
    .line 116
    iget v2, v15, LR3/I;->s:I

    .line 117
    .line 118
    invoke-virtual {v15, v2}, LR3/I;->o(I)J

    .line 119
    .line 120
    .line 121
    move-result-wide v1

    .line 122
    invoke-static {v6, v7, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 123
    .line 124
    .line 125
    move-result-wide v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 126
    monitor-exit v15

    .line 127
    invoke-static {v10, v11, v1, v2}, Ljava/lang/Math;->max(JJ)J

    .line 128
    .line 129
    .line 130
    move-result-wide v10

    .line 131
    add-int/lit8 v14, v14, 0x1

    .line 132
    .line 133
    move-wide/from16 v6, v16

    .line 134
    .line 135
    move/from16 v2, v18

    .line 136
    .line 137
    goto :goto_4

    .line 138
    :catchall_0
    move-exception v0

    .line 139
    :try_start_1
    monitor-exit v15
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 140
    throw v0

    .line 141
    :cond_6
    move/from16 v18, v2

    .line 142
    .line 143
    move-wide/from16 v16, v6

    .line 144
    .line 145
    move-wide v1, v8

    .line 146
    move-wide v14, v10

    .line 147
    :goto_5
    iget-object v5, v0, LL3/m;->H:LL3/f$b;

    .line 148
    .line 149
    const/4 v6, 0x0

    .line 150
    iput-object v6, v5, LL3/f$b;->a:LS3/b;

    .line 151
    .line 152
    iput-boolean v4, v5, LL3/f$b;->b:Z

    .line 153
    .line 154
    iput-object v6, v5, LL3/f$b;->c:Landroid/net/Uri;

    .line 155
    .line 156
    iget-boolean v7, v0, LL3/m;->g0:Z

    .line 157
    .line 158
    if-nez v7, :cond_8

    .line 159
    .line 160
    invoke-interface {v12}, Ljava/util/List;->isEmpty()Z

    .line 161
    .line 162
    .line 163
    move-result v7

    .line 164
    if-nez v7, :cond_7

    .line 165
    .line 166
    goto :goto_6

    .line 167
    :cond_7
    move/from16 v28, v4

    .line 168
    .line 169
    goto :goto_7

    .line 170
    :cond_8
    :goto_6
    move/from16 v28, v18

    .line 171
    .line 172
    :goto_7
    iget-object v7, v0, LL3/m;->d:LL3/f;

    .line 173
    .line 174
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 175
    .line 176
    .line 177
    invoke-interface {v12}, Ljava/util/List;->isEmpty()Z

    .line 178
    .line 179
    .line 180
    move-result v8

    .line 181
    if-eqz v8, :cond_9

    .line 182
    .line 183
    move-object v8, v6

    .line 184
    goto :goto_8

    .line 185
    :cond_9
    invoke-static {v12}, LRe/M;->d(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 186
    .line 187
    .line 188
    move-result-object v8

    .line 189
    check-cast v8, LL3/g;

    .line 190
    .line 191
    :goto_8
    if-nez v8, :cond_a

    .line 192
    .line 193
    const/4 v9, -0x1

    .line 194
    :goto_9
    move-object/from16 v10, p1

    .line 195
    .line 196
    goto :goto_a

    .line 197
    :cond_a
    iget-object v9, v7, LL3/f;->h:Lz3/N;

    .line 198
    .line 199
    iget-object v10, v8, LS3/b;->d:Lz3/r;

    .line 200
    .line 201
    invoke-virtual {v9, v10}, Lz3/N;->b(Lz3/r;)I

    .line 202
    .line 203
    .line 204
    move-result v9

    .line 205
    goto :goto_9

    .line 206
    :goto_a
    iget-wide v10, v10, Landroidx/media3/exoplayer/f;->a:J

    .line 207
    .line 208
    sub-long v20, v1, v10

    .line 209
    .line 210
    move-object v13, v5

    .line 211
    iget-wide v4, v7, LL3/f;->s:J

    .line 212
    .line 213
    cmp-long v22, v4, v16

    .line 214
    .line 215
    if-eqz v22, :cond_b

    .line 216
    .line 217
    sub-long/2addr v4, v10

    .line 218
    goto :goto_b

    .line 219
    :cond_b
    move-wide/from16 v4, v16

    .line 220
    .line 221
    :goto_b
    if-eqz v8, :cond_d

    .line 222
    .line 223
    iget-boolean v6, v7, LL3/f;->q:Z

    .line 224
    .line 225
    if-nez v6, :cond_d

    .line 226
    .line 227
    move-wide/from16 v23, v4

    .line 228
    .line 229
    iget-wide v4, v8, LS3/b;->h:J

    .line 230
    .line 231
    move-wide/from16 v25, v4

    .line 232
    .line 233
    iget-wide v4, v8, LS3/b;->g:J

    .line 234
    .line 235
    sub-long v4, v25, v4

    .line 236
    .line 237
    move-wide/from16 v25, v4

    .line 238
    .line 239
    sub-long v4, v20, v25

    .line 240
    .line 241
    move-wide/from16 v30, v10

    .line 242
    .line 243
    const-wide/16 v10, 0x0

    .line 244
    .line 245
    invoke-static {v10, v11, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 246
    .line 247
    .line 248
    move-result-wide v20

    .line 249
    cmp-long v4, v23, v16

    .line 250
    .line 251
    if-eqz v4, :cond_c

    .line 252
    .line 253
    sub-long v4, v23, v25

    .line 254
    .line 255
    invoke-static {v10, v11, v4, v5}, Ljava/lang/Math;->max(JJ)J

    .line 256
    .line 257
    .line 258
    move-result-wide v4

    .line 259
    move-wide v10, v4

    .line 260
    move-object v4, v13

    .line 261
    goto :goto_d

    .line 262
    :cond_c
    :goto_c
    move-object v4, v13

    .line 263
    move-wide/from16 v10, v23

    .line 264
    .line 265
    goto :goto_d

    .line 266
    :cond_d
    move-wide/from16 v23, v4

    .line 267
    .line 268
    move-wide/from16 v30, v10

    .line 269
    .line 270
    goto :goto_c

    .line 271
    :goto_d
    invoke-virtual {v7, v8, v1, v2}, LL3/f;->b(LL3/g;J)[LS3/e;

    .line 272
    .line 273
    .line 274
    move-result-object v13

    .line 275
    const/4 v5, -0x1

    .line 276
    if-eq v9, v5, :cond_e

    .line 277
    .line 278
    iget-object v5, v7, LL3/f;->r:LU3/q;

    .line 279
    .line 280
    invoke-interface {v5, v9}, LU3/u;->indexOf(I)I

    .line 281
    .line 282
    .line 283
    move-result v6

    .line 284
    move-wide/from16 v26, v1

    .line 285
    .line 286
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 287
    .line 288
    .line 289
    move-result-wide v1

    .line 290
    invoke-interface {v5, v6, v1, v2}, LU3/q;->a(IJ)Z

    .line 291
    .line 292
    .line 293
    move-result v1

    .line 294
    if-eqz v1, :cond_f

    .line 295
    .line 296
    move/from16 v1, v18

    .line 297
    .line 298
    goto :goto_e

    .line 299
    :cond_e
    move-wide/from16 v26, v1

    .line 300
    .line 301
    :cond_f
    const/4 v1, 0x0

    .line 302
    :goto_e
    iget-object v5, v7, LL3/f;->r:LU3/q;

    .line 303
    .line 304
    move/from16 p1, v1

    .line 305
    .line 306
    move-object v2, v4

    .line 307
    move-object v1, v7

    .line 308
    move v4, v9

    .line 309
    move-wide/from16 v6, v30

    .line 310
    .line 311
    move-wide/from16 v63, v20

    .line 312
    .line 313
    move-object/from16 v21, v8

    .line 314
    .line 315
    move-wide/from16 v8, v63

    .line 316
    .line 317
    invoke-interface/range {v5 .. v13}, LU3/q;->b(JJJLjava/util/List;[LS3/e;)V

    .line 318
    .line 319
    .line 320
    iget-object v5, v1, LL3/f;->r:LU3/q;

    .line 321
    .line 322
    invoke-interface {v5}, LU3/q;->getSelectedIndexInTrackGroup()I

    .line 323
    .line 324
    .line 325
    move-result v9

    .line 326
    if-eq v4, v9, :cond_10

    .line 327
    .line 328
    move/from16 v22, v18

    .line 329
    .line 330
    goto :goto_f

    .line 331
    :cond_10
    const/16 v22, 0x0

    .line 332
    .line 333
    :goto_f
    iget-object v5, v1, LL3/f;->e:[LM3/m;

    .line 334
    .line 335
    aget-object v6, v5, v9

    .line 336
    .line 337
    invoke-virtual {v6}, LM3/m;->c()Landroid/net/Uri;

    .line 338
    .line 339
    .line 340
    move-result-object v6

    .line 341
    iget-object v7, v1, LL3/f;->g:LM3/b;

    .line 342
    .line 343
    invoke-virtual {v7, v6}, LM3/b;->n(Landroid/net/Uri;)Z

    .line 344
    .line 345
    .line 346
    move-result v8

    .line 347
    if-nez v8, :cond_11

    .line 348
    .line 349
    iput-object v6, v2, LL3/f$b;->c:Landroid/net/Uri;

    .line 350
    .line 351
    iput-object v6, v1, LL3/f;->p:Landroid/net/Uri;

    .line 352
    .line 353
    goto/16 :goto_33

    .line 354
    .line 355
    :cond_11
    move/from16 v8, v18

    .line 356
    .line 357
    invoke-virtual {v7, v6, v8}, LM3/b;->g(Landroid/net/Uri;Z)LM3/d;

    .line 358
    .line 359
    .line 360
    move-result-object v10

    .line 361
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 362
    .line 363
    .line 364
    iget-boolean v8, v10, LM3/g;->c:Z

    .line 365
    .line 366
    iput-boolean v8, v1, LL3/f;->q:Z

    .line 367
    .line 368
    iget-boolean v8, v10, LM3/d;->o:Z

    .line 369
    .line 370
    if-eqz v8, :cond_12

    .line 371
    .line 372
    move-object v8, v5

    .line 373
    move-object v13, v6

    .line 374
    move-wide/from16 v5, v16

    .line 375
    .line 376
    goto :goto_10

    .line 377
    :cond_12
    iget-wide v11, v10, LM3/d;->h:J

    .line 378
    .line 379
    move-object v8, v5

    .line 380
    move-object v13, v6

    .line 381
    iget-wide v5, v10, LM3/d;->u:J

    .line 382
    .line 383
    add-long/2addr v11, v5

    .line 384
    iget-wide v5, v7, LM3/b;->U:J

    .line 385
    .line 386
    sub-long v5, v11, v5

    .line 387
    .line 388
    :goto_10
    iput-wide v5, v1, LL3/f;->s:J

    .line 389
    .line 390
    iget-wide v5, v10, LM3/d;->h:J

    .line 391
    .line 392
    iget-wide v11, v7, LM3/b;->U:J

    .line 393
    .line 394
    sub-long v24, v5, v11

    .line 395
    .line 396
    move-object/from16 v20, v1

    .line 397
    .line 398
    move-object/from16 v23, v10

    .line 399
    .line 400
    invoke-virtual/range {v20 .. v27}, LL3/f;->e(LL3/g;ZLM3/d;JJ)Landroid/util/Pair;

    .line 401
    .line 402
    .line 403
    move-result-object v1

    .line 404
    iget-object v5, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 405
    .line 406
    check-cast v5, Ljava/lang/Long;

    .line 407
    .line 408
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 409
    .line 410
    .line 411
    move-result-wide v5

    .line 412
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 413
    .line 414
    check-cast v1, Ljava/lang/Integer;

    .line 415
    .line 416
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 417
    .line 418
    .line 419
    move-result v1

    .line 420
    if-nez v22, :cond_14

    .line 421
    .line 422
    :cond_13
    :goto_11
    move-object/from16 v11, v20

    .line 423
    .line 424
    move-object/from16 v12, v21

    .line 425
    .line 426
    goto :goto_13

    .line 427
    :cond_14
    if-eqz p1, :cond_15

    .line 428
    .line 429
    goto :goto_11

    .line 430
    :cond_15
    if-nez v21, :cond_16

    .line 431
    .line 432
    goto :goto_11

    .line 433
    :cond_16
    iget-wide v11, v10, LM3/d;->k:J

    .line 434
    .line 435
    cmp-long v11, v5, v11

    .line 436
    .line 437
    if-gez v11, :cond_17

    .line 438
    .line 439
    goto :goto_12

    .line 440
    :cond_17
    invoke-static {v10, v5, v6, v1}, LL3/f;->f(LM3/d;JI)LL3/f$e;

    .line 441
    .line 442
    .line 443
    move-result-object v11

    .line 444
    if-nez v11, :cond_18

    .line 445
    .line 446
    goto :goto_11

    .line 447
    :cond_18
    iget-object v11, v11, LL3/f$e;->a:LM3/d$f;

    .line 448
    .line 449
    iget-wide v11, v11, LM3/d$f;->e:J

    .line 450
    .line 451
    add-long v11, v24, v11

    .line 452
    .line 453
    cmp-long v11, v11, v14

    .line 454
    .line 455
    if-gez v11, :cond_13

    .line 456
    .line 457
    :goto_12
    aget-object v1, v8, v4

    .line 458
    .line 459
    invoke-virtual {v1}, LM3/m;->c()Landroid/net/Uri;

    .line 460
    .line 461
    .line 462
    move-result-object v6

    .line 463
    const/4 v1, 0x1

    .line 464
    invoke-virtual {v7, v6, v1}, LM3/b;->g(Landroid/net/Uri;Z)LM3/d;

    .line 465
    .line 466
    .line 467
    move-result-object v5

    .line 468
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 469
    .line 470
    .line 471
    iget-wide v9, v5, LM3/d;->h:J

    .line 472
    .line 473
    iget-wide v11, v7, LM3/b;->U:J

    .line 474
    .line 475
    sub-long v24, v9, v11

    .line 476
    .line 477
    const/16 v22, 0x0

    .line 478
    .line 479
    move-object/from16 v23, v5

    .line 480
    .line 481
    invoke-virtual/range {v20 .. v27}, LL3/f;->e(LL3/g;ZLM3/d;JJ)Landroid/util/Pair;

    .line 482
    .line 483
    .line 484
    move-result-object v1

    .line 485
    move-object/from16 v11, v20

    .line 486
    .line 487
    move-object/from16 v12, v21

    .line 488
    .line 489
    iget-object v5, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 490
    .line 491
    check-cast v5, Ljava/lang/Long;

    .line 492
    .line 493
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 494
    .line 495
    .line 496
    move-result-wide v9

    .line 497
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 498
    .line 499
    check-cast v1, Ljava/lang/Integer;

    .line 500
    .line 501
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 502
    .line 503
    .line 504
    move-result v1

    .line 505
    move-object v13, v6

    .line 506
    move-wide v5, v9

    .line 507
    move-object/from16 v10, v23

    .line 508
    .line 509
    move v9, v4

    .line 510
    :goto_13
    if-eq v9, v4, :cond_19

    .line 511
    .line 512
    const/4 v14, -0x1

    .line 513
    if-eq v4, v14, :cond_19

    .line 514
    .line 515
    aget-object v4, v8, v4

    .line 516
    .line 517
    invoke-virtual {v4}, LM3/m;->c()Landroid/net/Uri;

    .line 518
    .line 519
    .line 520
    move-result-object v4

    .line 521
    invoke-virtual {v7, v4}, LM3/b;->b(Landroid/net/Uri;)V

    .line 522
    .line 523
    .line 524
    :cond_19
    iget-wide v7, v10, LM3/d;->k:J

    .line 525
    .line 526
    cmp-long v4, v5, v7

    .line 527
    .line 528
    if-gez v4, :cond_1a

    .line 529
    .line 530
    new-instance v1, LR3/b;

    .line 531
    .line 532
    invoke-direct {v1}, Ljava/io/IOException;-><init>()V

    .line 533
    .line 534
    .line 535
    iput-object v1, v11, LL3/f;->n:LR3/b;

    .line 536
    .line 537
    goto/16 :goto_33

    .line 538
    .line 539
    :cond_1a
    invoke-static {v10, v5, v6, v1}, LL3/f;->f(LM3/d;JI)LL3/f$e;

    .line 540
    .line 541
    .line 542
    move-result-object v1

    .line 543
    if-nez v1, :cond_1e

    .line 544
    .line 545
    iget-boolean v1, v10, LM3/d;->o:Z

    .line 546
    .line 547
    if-nez v1, :cond_1b

    .line 548
    .line 549
    iput-object v13, v2, LL3/f$b;->c:Landroid/net/Uri;

    .line 550
    .line 551
    iput-object v13, v11, LL3/f;->p:Landroid/net/Uri;

    .line 552
    .line 553
    goto/16 :goto_33

    .line 554
    .line 555
    :cond_1b
    if-nez v28, :cond_1c

    .line 556
    .line 557
    iget-object v1, v10, LM3/d;->r:LUf/E;

    .line 558
    .line 559
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 560
    .line 561
    .line 562
    move-result v4

    .line 563
    if-eqz v4, :cond_1d

    .line 564
    .line 565
    :cond_1c
    const/4 v1, 0x1

    .line 566
    goto :goto_14

    .line 567
    :cond_1d
    new-instance v4, LL3/f$e;

    .line 568
    .line 569
    invoke-static {v1}, LRe/M;->d(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 570
    .line 571
    .line 572
    move-result-object v5

    .line 573
    check-cast v5, LM3/d$f;

    .line 574
    .line 575
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 576
    .line 577
    .line 578
    move-result v1

    .line 579
    int-to-long v14, v1

    .line 580
    add-long/2addr v7, v14

    .line 581
    const-wide/16 v14, 0x1

    .line 582
    .line 583
    sub-long/2addr v7, v14

    .line 584
    const/4 v14, -0x1

    .line 585
    invoke-direct {v4, v5, v7, v8, v14}, LL3/f$e;-><init>(LM3/d$f;JI)V

    .line 586
    .line 587
    .line 588
    move-object v1, v4

    .line 589
    :cond_1e
    const/4 v4, 0x0

    .line 590
    goto :goto_15

    .line 591
    :goto_14
    iput-boolean v1, v2, LL3/f$b;->b:Z

    .line 592
    .line 593
    goto/16 :goto_33

    .line 594
    .line 595
    :goto_15
    iput-object v4, v11, LL3/f;->p:Landroid/net/Uri;

    .line 596
    .line 597
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 598
    .line 599
    .line 600
    iget-object v4, v1, LL3/f$e;->a:LM3/d$f;

    .line 601
    .line 602
    iget-object v5, v4, LM3/d$f;->b:LM3/d$e;

    .line 603
    .line 604
    if-eqz v5, :cond_20

    .line 605
    .line 606
    iget-object v5, v5, LM3/d$f;->g:Ljava/lang/String;

    .line 607
    .line 608
    if-nez v5, :cond_1f

    .line 609
    .line 610
    goto :goto_17

    .line 611
    :cond_1f
    iget-object v6, v10, LM3/g;->a:Ljava/lang/String;

    .line 612
    .line 613
    invoke-static {v6, v5}, LC3/V;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 614
    .line 615
    .line 616
    move-result-object v6

    .line 617
    :goto_16
    const/4 v8, 0x1

    .line 618
    goto :goto_18

    .line 619
    :cond_20
    :goto_17
    const/4 v6, 0x0

    .line 620
    goto :goto_16

    .line 621
    :goto_18
    invoke-virtual {v11, v6, v9, v8}, LL3/f;->g(Landroid/net/Uri;IZ)LL3/f$a;

    .line 622
    .line 623
    .line 624
    move-result-object v5

    .line 625
    iput-object v5, v2, LL3/f$b;->a:LS3/b;

    .line 626
    .line 627
    if-eqz v5, :cond_21

    .line 628
    .line 629
    goto/16 :goto_33

    .line 630
    .line 631
    :cond_21
    iget-object v5, v4, LM3/d$f;->g:Ljava/lang/String;

    .line 632
    .line 633
    if-nez v5, :cond_22

    .line 634
    .line 635
    const/4 v5, 0x0

    .line 636
    :goto_19
    const/4 v7, 0x0

    .line 637
    goto :goto_1a

    .line 638
    :cond_22
    iget-object v7, v10, LM3/g;->a:Ljava/lang/String;

    .line 639
    .line 640
    invoke-static {v7, v5}, LC3/V;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 641
    .line 642
    .line 643
    move-result-object v5

    .line 644
    goto :goto_19

    .line 645
    :goto_1a
    invoke-virtual {v11, v5, v9, v7}, LL3/f;->g(Landroid/net/Uri;IZ)LL3/f$a;

    .line 646
    .line 647
    .line 648
    move-result-object v8

    .line 649
    iput-object v8, v2, LL3/f$b;->a:LS3/b;

    .line 650
    .line 651
    if-eqz v8, :cond_23

    .line 652
    .line 653
    goto/16 :goto_33

    .line 654
    .line 655
    :cond_23
    instance-of v7, v4, LM3/d$c;

    .line 656
    .line 657
    iget-boolean v8, v10, LM3/g;->c:Z

    .line 658
    .line 659
    if-eqz v7, :cond_26

    .line 660
    .line 661
    move-object v7, v4

    .line 662
    check-cast v7, LM3/d$c;

    .line 663
    .line 664
    iget-boolean v7, v7, LM3/d$c;->x:Z

    .line 665
    .line 666
    if-nez v7, :cond_25

    .line 667
    .line 668
    iget v7, v1, LL3/f$e;->c:I

    .line 669
    .line 670
    if-nez v7, :cond_24

    .line 671
    .line 672
    if-eqz v8, :cond_24

    .line 673
    .line 674
    goto :goto_1b

    .line 675
    :cond_24
    const/16 v61, 0x0

    .line 676
    .line 677
    goto :goto_1c

    .line 678
    :cond_25
    :goto_1b
    const/16 v61, 0x1

    .line 679
    .line 680
    goto :goto_1c

    .line 681
    :cond_26
    move/from16 v61, v8

    .line 682
    .line 683
    :goto_1c
    iget-wide v7, v4, LM3/d$f;->e:J

    .line 684
    .line 685
    if-nez v12, :cond_28

    .line 686
    .line 687
    sget-object v14, LL3/g;->M:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 688
    .line 689
    :cond_27
    :goto_1d
    const/16 v60, 0x0

    .line 690
    .line 691
    goto :goto_1e

    .line 692
    :cond_28
    iget-object v14, v12, LL3/g;->m:Landroid/net/Uri;

    .line 693
    .line 694
    invoke-virtual {v13, v14}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 695
    .line 696
    .line 697
    move-result v14

    .line 698
    if-eqz v14, :cond_29

    .line 699
    .line 700
    iget-boolean v14, v12, LL3/g;->H:Z

    .line 701
    .line 702
    if-eqz v14, :cond_29

    .line 703
    .line 704
    goto :goto_1d

    .line 705
    :cond_29
    add-long v14, v24, v7

    .line 706
    .line 707
    if-eqz v61, :cond_2a

    .line 708
    .line 709
    cmp-long v14, v14, v26

    .line 710
    .line 711
    if-gez v14, :cond_27

    .line 712
    .line 713
    :cond_2a
    const/16 v60, 0x1

    .line 714
    .line 715
    :goto_1e
    iget-boolean v14, v1, LL3/f$e;->d:Z

    .line 716
    .line 717
    if-eqz v60, :cond_2b

    .line 718
    .line 719
    if-eqz v14, :cond_2b

    .line 720
    .line 721
    goto/16 :goto_33

    .line 722
    .line 723
    :cond_2b
    iget-object v15, v11, LL3/f;->f:[Lz3/r;

    .line 724
    .line 725
    aget-object v9, v15, v9

    .line 726
    .line 727
    iget-object v15, v11, LL3/f;->r:LU3/q;

    .line 728
    .line 729
    invoke-interface {v15}, LU3/q;->getSelectionReason()I

    .line 730
    .line 731
    .line 732
    move-result v42

    .line 733
    iget-object v15, v11, LL3/f;->r:LU3/q;

    .line 734
    .line 735
    invoke-interface {v15}, LU3/q;->getSelectionData()Ljava/lang/Object;

    .line 736
    .line 737
    .line 738
    move-result-object v43

    .line 739
    iget-boolean v15, v11, LL3/f;->l:Z

    .line 740
    .line 741
    move-wide/from16 v20, v7

    .line 742
    .line 743
    iget-object v7, v11, LL3/f;->j:LAk/s;

    .line 744
    .line 745
    if-nez v5, :cond_2c

    .line 746
    .line 747
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 748
    .line 749
    .line 750
    const/4 v5, 0x0

    .line 751
    goto :goto_1f

    .line 752
    :cond_2c
    iget-object v8, v7, LAk/s;->a:Ljava/lang/Object;

    .line 753
    .line 754
    check-cast v8, LL3/e;

    .line 755
    .line 756
    invoke-virtual {v8, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 757
    .line 758
    .line 759
    move-result-object v5

    .line 760
    check-cast v5, [B

    .line 761
    .line 762
    :goto_1f
    if-nez v6, :cond_2d

    .line 763
    .line 764
    const/4 v6, 0x0

    .line 765
    goto :goto_20

    .line 766
    :cond_2d
    iget-object v7, v7, LAk/s;->a:Ljava/lang/Object;

    .line 767
    .line 768
    check-cast v7, LL3/e;

    .line 769
    .line 770
    invoke-virtual {v7, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 771
    .line 772
    .line 773
    move-result-object v6

    .line 774
    check-cast v6, [B

    .line 775
    .line 776
    :goto_20
    sget-object v7, LL3/g;->M:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 777
    .line 778
    iget v7, v9, Lz3/r;->f:I

    .line 779
    .line 780
    and-int/lit16 v7, v7, 0x4000

    .line 781
    .line 782
    if-eqz v7, :cond_2e

    .line 783
    .line 784
    const/4 v7, 0x1

    .line 785
    goto :goto_21

    .line 786
    :cond_2e
    const/4 v7, 0x0

    .line 787
    :goto_21
    sget-object v56, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 788
    .line 789
    iget-object v8, v10, LM3/g;->a:Ljava/lang/String;

    .line 790
    .line 791
    move/from16 p1, v7

    .line 792
    .line 793
    iget-object v7, v4, LM3/d$f;->a:Ljava/lang/String;

    .line 794
    .line 795
    invoke-static {v8, v7}, LC3/V;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 796
    .line 797
    .line 798
    move-result-object v7

    .line 799
    if-nez v14, :cond_30

    .line 800
    .line 801
    if-eqz p1, :cond_2f

    .line 802
    .line 803
    goto :goto_23

    .line 804
    :cond_2f
    const/16 v55, 0x0

    .line 805
    .line 806
    :goto_22
    move-object/from16 v35, v9

    .line 807
    .line 808
    goto :goto_24

    .line 809
    :cond_30
    :goto_23
    const/16 v22, 0x8

    .line 810
    .line 811
    move/from16 v55, v22

    .line 812
    .line 813
    goto :goto_22

    .line 814
    :goto_24
    const-string v9, "The uri must be set."

    .line 815
    .line 816
    invoke-static {v7, v9}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 817
    .line 818
    .line 819
    new-instance v34, LF3/n;

    .line 820
    .line 821
    move/from16 v22, v14

    .line 822
    .line 823
    move/from16 v23, v15

    .line 824
    .line 825
    iget-wide v14, v4, LM3/d$f;->j:J

    .line 826
    .line 827
    move-wide/from16 v50, v14

    .line 828
    .line 829
    iget-wide v14, v4, LM3/d$f;->k:J

    .line 830
    .line 831
    const/16 v47, 0x0

    .line 832
    .line 833
    const/16 v54, 0x0

    .line 834
    .line 835
    const-wide/16 v48, 0x0

    .line 836
    .line 837
    const/16 v46, 0x1

    .line 838
    .line 839
    move-object/from16 v45, v7

    .line 840
    .line 841
    move-wide/from16 v52, v14

    .line 842
    .line 843
    move-object/from16 v44, v34

    .line 844
    .line 845
    invoke-direct/range {v44 .. v56}, LF3/n;-><init>(Landroid/net/Uri;I[BJJJLjava/lang/String;ILjava/util/Map;)V

    .line 846
    .line 847
    .line 848
    if-eqz v5, :cond_31

    .line 849
    .line 850
    const/16 v36, 0x1

    .line 851
    .line 852
    goto :goto_25

    .line 853
    :cond_31
    const/16 v36, 0x0

    .line 854
    .line 855
    :goto_25
    if-eqz v36, :cond_32

    .line 856
    .line 857
    iget-object v7, v4, LM3/d$f;->h:Ljava/lang/String;

    .line 858
    .line 859
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 860
    .line 861
    .line 862
    invoke-static {v7}, Lcom/apple/android/music/library3/librarypin/q;->j(Ljava/lang/String;)[B

    .line 863
    .line 864
    .line 865
    move-result-object v7

    .line 866
    goto :goto_26

    .line 867
    :cond_32
    const/4 v7, 0x0

    .line 868
    :goto_26
    iget-object v14, v11, LL3/f;->b:LF3/f;

    .line 869
    .line 870
    if-eqz v5, :cond_33

    .line 871
    .line 872
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 873
    .line 874
    .line 875
    new-instance v15, LL3/a;

    .line 876
    .line 877
    invoke-direct {v15, v14, v5, v7}, LL3/a;-><init>(LF3/f;[B[B)V

    .line 878
    .line 879
    .line 880
    move-object/from16 v33, v15

    .line 881
    .line 882
    goto :goto_27

    .line 883
    :cond_33
    move-object/from16 v33, v14

    .line 884
    .line 885
    :goto_27
    iget-object v5, v4, LM3/d$f;->b:LM3/d$e;

    .line 886
    .line 887
    if-eqz v5, :cond_37

    .line 888
    .line 889
    if-eqz v6, :cond_34

    .line 890
    .line 891
    const/4 v7, 0x1

    .line 892
    goto :goto_28

    .line 893
    :cond_34
    const/4 v7, 0x0

    .line 894
    :goto_28
    if-eqz v7, :cond_35

    .line 895
    .line 896
    iget-object v15, v5, LM3/d$f;->h:Ljava/lang/String;

    .line 897
    .line 898
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 899
    .line 900
    .line 901
    invoke-static {v15}, Lcom/apple/android/music/library3/librarypin/q;->j(Ljava/lang/String;)[B

    .line 902
    .line 903
    .line 904
    move-result-object v15

    .line 905
    :goto_29
    move/from16 p1, v7

    .line 906
    .line 907
    goto :goto_2a

    .line 908
    :cond_35
    const/4 v15, 0x0

    .line 909
    goto :goto_29

    .line 910
    :goto_2a
    iget-object v7, v5, LM3/d$f;->a:Ljava/lang/String;

    .line 911
    .line 912
    invoke-static {v8, v7}, LC3/V;->d(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    .line 913
    .line 914
    .line 915
    move-result-object v7

    .line 916
    invoke-static {v7, v9}, LF3/m;->u(Ljava/lang/Object;Ljava/lang/String;)V

    .line 917
    .line 918
    .line 919
    new-instance v44, LF3/n;

    .line 920
    .line 921
    iget-wide v8, v5, LM3/d$f;->k:J

    .line 922
    .line 923
    move-object/from16 v45, v7

    .line 924
    .line 925
    move-wide/from16 v52, v8

    .line 926
    .line 927
    iget-wide v7, v5, LM3/d$f;->j:J

    .line 928
    .line 929
    const/16 v55, 0x0

    .line 930
    .line 931
    const-wide/16 v48, 0x0

    .line 932
    .line 933
    const/16 v46, 0x1

    .line 934
    .line 935
    const/16 v47, 0x0

    .line 936
    .line 937
    const/16 v54, 0x0

    .line 938
    .line 939
    move-wide/from16 v50, v7

    .line 940
    .line 941
    invoke-direct/range {v44 .. v56}, LF3/n;-><init>(Landroid/net/Uri;I[BJJJLjava/lang/String;ILjava/util/Map;)V

    .line 942
    .line 943
    .line 944
    if-eqz v6, :cond_36

    .line 945
    .line 946
    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 947
    .line 948
    .line 949
    new-instance v5, LL3/a;

    .line 950
    .line 951
    invoke-direct {v5, v14, v6, v15}, LL3/a;-><init>(LF3/f;[B[B)V

    .line 952
    .line 953
    .line 954
    move-object v6, v5

    .line 955
    goto :goto_2b

    .line 956
    :cond_36
    move-object v6, v14

    .line 957
    :goto_2b
    move/from16 v39, p1

    .line 958
    .line 959
    move-object/from16 v37, v6

    .line 960
    .line 961
    move-object/from16 v6, v44

    .line 962
    .line 963
    goto :goto_2c

    .line 964
    :cond_37
    const/4 v6, 0x0

    .line 965
    const/16 v37, 0x0

    .line 966
    .line 967
    const/16 v39, 0x0

    .line 968
    .line 969
    :goto_2c
    add-long v44, v24, v20

    .line 970
    .line 971
    iget-wide v7, v4, LM3/d$f;->c:J

    .line 972
    .line 973
    add-long v46, v44, v7

    .line 974
    .line 975
    iget v5, v10, LM3/d;->j:I

    .line 976
    .line 977
    iget v7, v4, LM3/d$f;->d:I

    .line 978
    .line 979
    add-int/2addr v5, v7

    .line 980
    if-eqz v12, :cond_3c

    .line 981
    .line 982
    iget-object v7, v12, LL3/g;->q:LF3/n;

    .line 983
    .line 984
    if-eq v6, v7, :cond_39

    .line 985
    .line 986
    if-eqz v6, :cond_38

    .line 987
    .line 988
    if-eqz v7, :cond_38

    .line 989
    .line 990
    iget-object v8, v6, LF3/n;->a:Landroid/net/Uri;

    .line 991
    .line 992
    iget-object v9, v7, LF3/n;->a:Landroid/net/Uri;

    .line 993
    .line 994
    invoke-virtual {v8, v9}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 995
    .line 996
    .line 997
    move-result v8

    .line 998
    if-eqz v8, :cond_38

    .line 999
    .line 1000
    iget-wide v8, v6, LF3/n;->f:J

    .line 1001
    .line 1002
    iget-wide v14, v7, LF3/n;->f:J

    .line 1003
    .line 1004
    cmp-long v7, v8, v14

    .line 1005
    .line 1006
    if-nez v7, :cond_38

    .line 1007
    .line 1008
    goto :goto_2d

    .line 1009
    :cond_38
    const/4 v7, 0x0

    .line 1010
    goto :goto_2e

    .line 1011
    :cond_39
    :goto_2d
    const/4 v7, 0x1

    .line 1012
    :goto_2e
    iget-object v8, v12, LL3/g;->m:Landroid/net/Uri;

    .line 1013
    .line 1014
    invoke-virtual {v13, v8}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 1015
    .line 1016
    .line 1017
    move-result v8

    .line 1018
    if-eqz v8, :cond_3a

    .line 1019
    .line 1020
    iget-boolean v8, v12, LL3/g;->H:Z

    .line 1021
    .line 1022
    if-eqz v8, :cond_3a

    .line 1023
    .line 1024
    const/4 v8, 0x1

    .line 1025
    goto :goto_2f

    .line 1026
    :cond_3a
    const/4 v8, 0x0

    .line 1027
    :goto_2f
    if-eqz v7, :cond_3b

    .line 1028
    .line 1029
    if-eqz v8, :cond_3b

    .line 1030
    .line 1031
    iget-boolean v7, v12, LL3/g;->J:Z

    .line 1032
    .line 1033
    if-nez v7, :cond_3b

    .line 1034
    .line 1035
    iget v7, v12, LL3/g;->l:I

    .line 1036
    .line 1037
    if-ne v7, v5, :cond_3b

    .line 1038
    .line 1039
    iget-object v7, v12, LL3/g;->C:LL3/h;

    .line 1040
    .line 1041
    move-object/from16 v30, v7

    .line 1042
    .line 1043
    goto :goto_30

    .line 1044
    :cond_3b
    const/16 v30, 0x0

    .line 1045
    .line 1046
    :goto_30
    iget-object v7, v12, LL3/g;->y:Ln4/g;

    .line 1047
    .line 1048
    iget-object v8, v12, LL3/g;->z:LC3/K;

    .line 1049
    .line 1050
    move-object/from16 v59, v8

    .line 1051
    .line 1052
    move-object/from16 v57, v30

    .line 1053
    .line 1054
    :goto_31
    move-object/from16 v58, v7

    .line 1055
    .line 1056
    goto :goto_32

    .line 1057
    :cond_3c
    new-instance v7, Ln4/g;

    .line 1058
    .line 1059
    const/4 v8, 0x0

    .line 1060
    invoke-direct {v7, v8}, Ln4/g;-><init>(Ln4/g$a;)V

    .line 1061
    .line 1062
    .line 1063
    new-instance v9, LC3/K;

    .line 1064
    .line 1065
    const/16 v10, 0xa

    .line 1066
    .line 1067
    invoke-direct {v9, v10}, LC3/K;-><init>(I)V

    .line 1068
    .line 1069
    .line 1070
    move-object/from16 v57, v8

    .line 1071
    .line 1072
    move-object/from16 v59, v9

    .line 1073
    .line 1074
    goto :goto_31

    .line 1075
    :goto_32
    new-instance v31, LL3/g;

    .line 1076
    .line 1077
    const/16 v18, 0x1

    .line 1078
    .line 1079
    xor-int/lit8 v51, v22, 0x1

    .line 1080
    .line 1081
    iget-object v7, v11, LL3/f;->d:LL3/p;

    .line 1082
    .line 1083
    iget-object v7, v7, LL3/p;->a:Ljava/lang/Object;

    .line 1084
    .line 1085
    check-cast v7, Landroid/util/SparseArray;

    .line 1086
    .line 1087
    invoke-virtual {v7, v5}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v8

    .line 1091
    check-cast v8, LC3/U;

    .line 1092
    .line 1093
    if-nez v8, :cond_3d

    .line 1094
    .line 1095
    new-instance v8, LC3/U;

    .line 1096
    .line 1097
    const-wide v9, 0x7ffffffffffffffeL

    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    invoke-direct {v8, v9, v10}, LC3/U;-><init>(J)V

    .line 1103
    .line 1104
    .line 1105
    invoke-virtual {v7, v5, v8}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 1106
    .line 1107
    .line 1108
    :cond_3d
    move-object/from16 v55, v8

    .line 1109
    .line 1110
    iget-object v7, v4, LM3/d$f;->f:Lz3/p;

    .line 1111
    .line 1112
    iget-object v8, v11, LL3/f;->k:LJ3/R0;

    .line 1113
    .line 1114
    iget-object v9, v11, LL3/f;->a:LL3/d;

    .line 1115
    .line 1116
    iget-object v10, v11, LL3/f;->i:Ljava/util/List;

    .line 1117
    .line 1118
    iget-wide v11, v1, LL3/f$e;->b:J

    .line 1119
    .line 1120
    iget v1, v1, LL3/f$e;->c:I

    .line 1121
    .line 1122
    iget-boolean v4, v4, LM3/d$f;->l:Z

    .line 1123
    .line 1124
    move/from16 v50, v1

    .line 1125
    .line 1126
    move/from16 v53, v4

    .line 1127
    .line 1128
    move/from16 v52, v5

    .line 1129
    .line 1130
    move-object/from16 v38, v6

    .line 1131
    .line 1132
    move-object/from16 v56, v7

    .line 1133
    .line 1134
    move-object/from16 v62, v8

    .line 1135
    .line 1136
    move-object/from16 v32, v9

    .line 1137
    .line 1138
    move-object/from16 v41, v10

    .line 1139
    .line 1140
    move-wide/from16 v48, v11

    .line 1141
    .line 1142
    move-object/from16 v40, v13

    .line 1143
    .line 1144
    move/from16 v54, v23

    .line 1145
    .line 1146
    invoke-direct/range {v31 .. v62}, LL3/g;-><init>(LL3/d;LF3/f;LF3/n;Lz3/r;ZLF3/f;LF3/n;ZLandroid/net/Uri;Ljava/util/List;ILjava/lang/Object;JJJIZIZZLC3/U;Lz3/p;LL3/h;Ln4/g;LC3/K;ZZLJ3/R0;)V

    .line 1147
    .line 1148
    .line 1149
    move-object/from16 v1, v31

    .line 1150
    .line 1151
    iput-object v1, v2, LL3/f$b;->a:LS3/b;

    .line 1152
    .line 1153
    :goto_33
    iget-boolean v1, v2, LL3/f$b;->b:Z

    .line 1154
    .line 1155
    iget-object v4, v2, LL3/f$b;->a:LS3/b;

    .line 1156
    .line 1157
    iget-object v2, v2, LL3/f$b;->c:Landroid/net/Uri;

    .line 1158
    .line 1159
    if-eqz v1, :cond_3e

    .line 1160
    .line 1161
    move-wide/from16 v5, v16

    .line 1162
    .line 1163
    iput-wide v5, v0, LL3/m;->t0:J

    .line 1164
    .line 1165
    const/4 v1, 0x1

    .line 1166
    iput-boolean v1, v0, LL3/m;->w0:Z

    .line 1167
    .line 1168
    return v1

    .line 1169
    :cond_3e
    if-nez v4, :cond_40

    .line 1170
    .line 1171
    if-eqz v2, :cond_3f

    .line 1172
    .line 1173
    iget-object v0, v0, LL3/m;->c:LL3/i$a;

    .line 1174
    .line 1175
    iget-object v0, v0, LL3/i$a;->a:LL3/i;

    .line 1176
    .line 1177
    iget-object v0, v0, LL3/i;->b:LM3/b;

    .line 1178
    .line 1179
    invoke-virtual {v0, v2}, LM3/b;->q(Landroid/net/Uri;)V

    .line 1180
    .line 1181
    .line 1182
    const/16 v29, 0x0

    .line 1183
    .line 1184
    return v29

    .line 1185
    :cond_3f
    const/16 v29, 0x0

    .line 1186
    .line 1187
    goto/16 :goto_3a

    .line 1188
    .line 1189
    :cond_40
    instance-of v1, v4, LL3/g;

    .line 1190
    .line 1191
    if-eqz v1, :cond_48

    .line 1192
    .line 1193
    move-object v1, v4

    .line 1194
    check-cast v1, LL3/g;

    .line 1195
    .line 1196
    iget-object v2, v0, LL3/m;->L:Ljava/util/ArrayList;

    .line 1197
    .line 1198
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1199
    .line 1200
    .line 1201
    move-result v5

    .line 1202
    if-eqz v5, :cond_41

    .line 1203
    .line 1204
    goto :goto_36

    .line 1205
    :cond_41
    invoke-virtual {v0}, LL3/m;->r()LL3/g;

    .line 1206
    .line 1207
    .line 1208
    move-result-object v5

    .line 1209
    invoke-virtual {v5}, LL3/g;->c()Z

    .line 1210
    .line 1211
    .line 1212
    move-result v5

    .line 1213
    if-nez v5, :cond_42

    .line 1214
    .line 1215
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 1216
    .line 1217
    .line 1218
    move-result v5

    .line 1219
    const/16 v18, 0x1

    .line 1220
    .line 1221
    add-int/lit8 v5, v5, -0x1

    .line 1222
    .line 1223
    invoke-virtual {v0, v5}, LL3/m;->q(I)V

    .line 1224
    .line 1225
    .line 1226
    goto :goto_34

    .line 1227
    :cond_42
    const/16 v18, 0x1

    .line 1228
    .line 1229
    :goto_34
    iget-boolean v5, v1, LL3/g;->n:Z

    .line 1230
    .line 1231
    if-eqz v5, :cond_45

    .line 1232
    .line 1233
    iget-boolean v5, v1, LL3/g;->L:Z

    .line 1234
    .line 1235
    if-eqz v5, :cond_45

    .line 1236
    .line 1237
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 1238
    .line 1239
    .line 1240
    move-result v5

    .line 1241
    add-int/lit8 v5, v5, -0x1

    .line 1242
    .line 1243
    :goto_35
    if-ltz v5, :cond_45

    .line 1244
    .line 1245
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1246
    .line 1247
    .line 1248
    move-result-object v6

    .line 1249
    check-cast v6, LL3/g;

    .line 1250
    .line 1251
    iget-wide v6, v6, LS3/b;->g:J

    .line 1252
    .line 1253
    iget-wide v8, v1, LS3/b;->g:J

    .line 1254
    .line 1255
    cmp-long v6, v6, v8

    .line 1256
    .line 1257
    if-gez v6, :cond_43

    .line 1258
    .line 1259
    goto :goto_36

    .line 1260
    :cond_43
    if-nez v6, :cond_44

    .line 1261
    .line 1262
    invoke-virtual {v0, v5}, LL3/m;->m(I)Z

    .line 1263
    .line 1264
    .line 1265
    move-result v6

    .line 1266
    if-eqz v6, :cond_44

    .line 1267
    .line 1268
    invoke-virtual {v0, v5}, LL3/m;->q(I)V

    .line 1269
    .line 1270
    .line 1271
    const/4 v7, 0x0

    .line 1272
    iput-boolean v7, v1, LL3/g;->L:Z

    .line 1273
    .line 1274
    goto :goto_36

    .line 1275
    :cond_44
    const/16 v19, -0x1

    .line 1276
    .line 1277
    add-int/lit8 v5, v5, -0x1

    .line 1278
    .line 1279
    goto :goto_35

    .line 1280
    :cond_45
    :goto_36
    iput-object v1, v0, LL3/m;->B0:LL3/g;

    .line 1281
    .line 1282
    iget-object v5, v1, LS3/b;->d:Lz3/r;

    .line 1283
    .line 1284
    iput-object v5, v0, LL3/m;->i0:Lz3/r;

    .line 1285
    .line 1286
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    iput-wide v5, v0, LL3/m;->t0:J

    .line 1292
    .line 1293
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1294
    .line 1295
    .line 1296
    sget-object v2, LUf/E;->b:LUf/E$b;

    .line 1297
    .line 1298
    new-instance v2, LUf/E$a;

    .line 1299
    .line 1300
    invoke-direct {v2}, LUf/E$a;-><init>()V

    .line 1301
    .line 1302
    .line 1303
    iget-object v5, v0, LL3/m;->Y:[LL3/m$b;

    .line 1304
    .line 1305
    array-length v6, v5

    .line 1306
    const/4 v7, 0x0

    .line 1307
    :goto_37
    if-ge v7, v6, :cond_46

    .line 1308
    .line 1309
    aget-object v8, v5, v7

    .line 1310
    .line 1311
    iget v9, v8, LR3/I;->q:I

    .line 1312
    .line 1313
    iget v8, v8, LR3/I;->p:I

    .line 1314
    .line 1315
    add-int/2addr v9, v8

    .line 1316
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1317
    .line 1318
    .line 1319
    move-result-object v8

    .line 1320
    invoke-virtual {v2, v8}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 1321
    .line 1322
    .line 1323
    const/16 v18, 0x1

    .line 1324
    .line 1325
    add-int/lit8 v7, v7, 0x1

    .line 1326
    .line 1327
    goto :goto_37

    .line 1328
    :cond_46
    invoke-virtual {v2}, LUf/E$a;->g()LUf/l0;

    .line 1329
    .line 1330
    .line 1331
    move-result-object v2

    .line 1332
    iput-object v0, v1, LL3/g;->D:LL3/m;

    .line 1333
    .line 1334
    iput-object v2, v1, LL3/g;->I:LUf/l0;

    .line 1335
    .line 1336
    iget-object v2, v0, LL3/m;->Y:[LL3/m$b;

    .line 1337
    .line 1338
    array-length v5, v2

    .line 1339
    const/4 v6, 0x0

    .line 1340
    :goto_38
    if-ge v6, v5, :cond_48

    .line 1341
    .line 1342
    aget-object v7, v2, v6

    .line 1343
    .line 1344
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1345
    .line 1346
    .line 1347
    iget v8, v1, LL3/g;->k:I

    .line 1348
    .line 1349
    int-to-long v8, v8

    .line 1350
    iput-wide v8, v7, LR3/I;->E:J

    .line 1351
    .line 1352
    iget-boolean v8, v1, LL3/g;->L:Z

    .line 1353
    .line 1354
    if-eqz v8, :cond_47

    .line 1355
    .line 1356
    const/4 v8, 0x1

    .line 1357
    iput-boolean v8, v7, LR3/I;->I:Z

    .line 1358
    .line 1359
    goto :goto_39

    .line 1360
    :cond_47
    const/4 v8, 0x1

    .line 1361
    :goto_39
    add-int/2addr v6, v8

    .line 1362
    goto :goto_38

    .line 1363
    :cond_48
    const/4 v8, 0x1

    .line 1364
    iput-object v4, v0, LL3/m;->X:LS3/b;

    .line 1365
    .line 1366
    iget-object v1, v0, LL3/m;->k:LV3/h;

    .line 1367
    .line 1368
    iget v2, v4, LS3/b;->c:I

    .line 1369
    .line 1370
    invoke-virtual {v1, v2}, LV3/h;->getMinimumLoadableRetryCount(I)I

    .line 1371
    .line 1372
    .line 1373
    move-result v1

    .line 1374
    invoke-virtual {v3, v4, v0, v1}, LV3/j;->d(LV3/j$d;LV3/j$a;I)V

    .line 1375
    .line 1376
    .line 1377
    return v8

    .line 1378
    :cond_49
    move/from16 v29, v4

    .line 1379
    .line 1380
    :goto_3a
    return v29
.end method

.method public final b(LZ3/F;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final c(LV3/j$d;JJZ)V
    .locals 12

    .line 1
    check-cast p1, LS3/b;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, LL3/m;->X:LS3/b;

    .line 5
    .line 6
    new-instance v1, LR3/q;

    .line 7
    .line 8
    iget-wide v2, p1, LS3/b;->a:J

    .line 9
    .line 10
    iget-object v0, p1, LS3/b;->i:LF3/A;

    .line 11
    .line 12
    iget-object v3, v0, LF3/A;->c:Landroid/net/Uri;

    .line 13
    .line 14
    iget-object v4, v0, LF3/A;->d:Ljava/util/Map;

    .line 15
    .line 16
    iget-wide v9, v0, LF3/A;->b:J

    .line 17
    .line 18
    iget-object v2, p1, LS3/b;->b:LF3/n;

    .line 19
    .line 20
    move-wide v5, p2

    .line 21
    move-wide/from16 v7, p4

    .line 22
    .line 23
    invoke-direct/range {v1 .. v10}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, LL3/m;->k:LV3/h;

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    iget-wide v8, p1, LS3/b;->g:J

    .line 32
    .line 33
    iget-wide v10, p1, LS3/b;->h:J

    .line 34
    .line 35
    move-object v2, v1

    .line 36
    iget-object v1, p0, LL3/m;->x:LR3/z$a;

    .line 37
    .line 38
    iget v3, p1, LS3/b;->c:I

    .line 39
    .line 40
    iget v4, p0, LL3/m;->b:I

    .line 41
    .line 42
    iget-object v5, p1, LS3/b;->d:Lz3/r;

    .line 43
    .line 44
    iget v6, p1, LS3/b;->e:I

    .line 45
    .line 46
    iget-object v7, p1, LS3/b;->f:Ljava/lang/Object;

    .line 47
    .line 48
    invoke-virtual/range {v1 .. v11}, LR3/z$a;->b(LR3/q;IILz3/r;ILjava/lang/Object;JJ)V

    .line 49
    .line 50
    .line 51
    if-nez p6, :cond_2

    .line 52
    .line 53
    invoke-virtual {p0}, LL3/m;->t()Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-nez p1, :cond_0

    .line 58
    .line 59
    iget p1, p0, LL3/m;->h0:I

    .line 60
    .line 61
    if-nez p1, :cond_1

    .line 62
    .line 63
    :cond_0
    invoke-virtual {p0}, LL3/m;->x()V

    .line 64
    .line 65
    .line 66
    :cond_1
    iget p1, p0, LL3/m;->h0:I

    .line 67
    .line 68
    if-lez p1, :cond_2

    .line 69
    .line 70
    iget-object p1, p0, LL3/m;->c:LL3/i$a;

    .line 71
    .line 72
    invoke-virtual {p1, p0}, LL3/i$a;->c(LR3/K;)V

    .line 73
    .line 74
    .line 75
    :cond_2
    return-void
.end method

.method public final e(LV3/j$d;JJI)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS3/b;

    .line 6
    .line 7
    if-nez p6, :cond_0

    .line 8
    .line 9
    new-instance v2, LR3/q;

    .line 10
    .line 11
    iget-wide v3, v1, LS3/b;->a:J

    .line 12
    .line 13
    iget-object v3, v1, LS3/b;->b:LF3/n;

    .line 14
    .line 15
    move-wide/from16 v8, p2

    .line 16
    .line 17
    invoke-direct {v2, v3, v8, v9}, LR3/q;-><init>(LF3/n;J)V

    .line 18
    .line 19
    .line 20
    move-object v6, v2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-wide/from16 v8, p2

    .line 23
    .line 24
    new-instance v4, LR3/q;

    .line 25
    .line 26
    iget-wide v2, v1, LS3/b;->a:J

    .line 27
    .line 28
    iget-object v2, v1, LS3/b;->i:LF3/A;

    .line 29
    .line 30
    iget-object v6, v2, LF3/A;->c:Landroid/net/Uri;

    .line 31
    .line 32
    iget-object v7, v2, LF3/A;->d:Ljava/util/Map;

    .line 33
    .line 34
    iget-wide v12, v2, LF3/A;->b:J

    .line 35
    .line 36
    iget-object v5, v1, LS3/b;->b:LF3/n;

    .line 37
    .line 38
    move-wide/from16 v10, p4

    .line 39
    .line 40
    invoke-direct/range {v4 .. v13}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 41
    .line 42
    .line 43
    move-object v6, v4

    .line 44
    :goto_0
    iget v7, v1, LS3/b;->c:I

    .line 45
    .line 46
    iget-wide v12, v1, LS3/b;->g:J

    .line 47
    .line 48
    iget-wide v14, v1, LS3/b;->h:J

    .line 49
    .line 50
    iget-object v5, v0, LL3/m;->x:LR3/z$a;

    .line 51
    .line 52
    iget v8, v0, LL3/m;->b:I

    .line 53
    .line 54
    iget-object v9, v1, LS3/b;->d:Lz3/r;

    .line 55
    .line 56
    iget v10, v1, LS3/b;->e:I

    .line 57
    .line 58
    iget-object v11, v1, LS3/b;->f:Ljava/lang/Object;

    .line 59
    .line 60
    move/from16 v16, p6

    .line 61
    .line 62
    invoke-virtual/range {v5 .. v16}, LR3/z$a;->e(LR3/q;IILz3/r;ILjava/lang/Object;JJI)V

    .line 63
    .line 64
    .line 65
    return-void
.end method

.method public final endTracks()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, LL3/m;->y0:Z

    .line 3
    .line 4
    iget-object v0, p0, LL3/m;->U:Landroid/os/Handler;

    .line 5
    .line 6
    iget-object p0, p0, LL3/m;->T:LJ4/p4;

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final f(LV3/j$d;JJ)V
    .locals 12

    .line 1
    check-cast p1, LS3/b;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, LL3/m;->X:LS3/b;

    .line 5
    .line 6
    iget-object v0, p0, LL3/m;->d:LL3/f;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    instance-of v1, p1, LL3/f$a;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    move-object v1, p1

    .line 16
    check-cast v1, LL3/f$a;

    .line 17
    .line 18
    iget-object v2, v1, LS3/c;->j:[B

    .line 19
    .line 20
    iput-object v2, v0, LL3/f;->m:[B

    .line 21
    .line 22
    iget-object v2, v1, LS3/b;->b:LF3/n;

    .line 23
    .line 24
    iget-object v2, v2, LF3/n;->a:Landroid/net/Uri;

    .line 25
    .line 26
    iget-object v1, v1, LL3/f$a;->l:[B

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    iget-object v0, v0, LL3/f;->j:LAk/s;

    .line 32
    .line 33
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    .line 38
    .line 39
    iget-object v0, v0, LAk/s;->a:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v0, LL3/e;

    .line 42
    .line 43
    invoke-virtual {v0, v2, v1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, [B

    .line 48
    .line 49
    :cond_0
    new-instance v1, LR3/q;

    .line 50
    .line 51
    iget-wide v2, p1, LS3/b;->a:J

    .line 52
    .line 53
    iget-object v0, p1, LS3/b;->i:LF3/A;

    .line 54
    .line 55
    iget-object v3, v0, LF3/A;->c:Landroid/net/Uri;

    .line 56
    .line 57
    iget-object v4, v0, LF3/A;->d:Ljava/util/Map;

    .line 58
    .line 59
    iget-wide v9, v0, LF3/A;->b:J

    .line 60
    .line 61
    iget-object v2, p1, LS3/b;->b:LF3/n;

    .line 62
    .line 63
    move-wide v5, p2

    .line 64
    move-wide/from16 v7, p4

    .line 65
    .line 66
    invoke-direct/range {v1 .. v10}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, LL3/m;->k:LV3/h;

    .line 70
    .line 71
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    iget-wide v8, p1, LS3/b;->g:J

    .line 75
    .line 76
    iget-wide v10, p1, LS3/b;->h:J

    .line 77
    .line 78
    move-object v2, v1

    .line 79
    iget-object v1, p0, LL3/m;->x:LR3/z$a;

    .line 80
    .line 81
    iget v3, p1, LS3/b;->c:I

    .line 82
    .line 83
    iget v4, p0, LL3/m;->b:I

    .line 84
    .line 85
    iget-object v5, p1, LS3/b;->d:Lz3/r;

    .line 86
    .line 87
    iget v6, p1, LS3/b;->e:I

    .line 88
    .line 89
    iget-object v7, p1, LS3/b;->f:Ljava/lang/Object;

    .line 90
    .line 91
    invoke-virtual/range {v1 .. v11}, LR3/z$a;->c(LR3/q;IILz3/r;ILjava/lang/Object;JJ)V

    .line 92
    .line 93
    .line 94
    iget-boolean p1, p0, LL3/m;->g0:Z

    .line 95
    .line 96
    if-nez p1, :cond_1

    .line 97
    .line 98
    new-instance p1, Landroidx/media3/exoplayer/f$a;

    .line 99
    .line 100
    invoke-direct {p1}, Landroidx/media3/exoplayer/f$a;-><init>()V

    .line 101
    .line 102
    .line 103
    iget-wide v0, p0, LL3/m;->s0:J

    .line 104
    .line 105
    iput-wide v0, p1, Landroidx/media3/exoplayer/f$a;->a:J

    .line 106
    .line 107
    new-instance v0, Landroidx/media3/exoplayer/f;

    .line 108
    .line 109
    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/f;-><init>(Landroidx/media3/exoplayer/f$a;)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0, v0}, LL3/m;->a(Landroidx/media3/exoplayer/f;)Z

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :cond_1
    iget-object p1, p0, LL3/m;->c:LL3/i$a;

    .line 117
    .line 118
    invoke-virtual {p1, p0}, LL3/i$a;->c(LR3/K;)V

    .line 119
    .line 120
    .line 121
    return-void
.end method

.method public final getBufferedPositionUs()J
    .locals 7

    .line 1
    iget-boolean v0, p0, LL3/m;->w0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-wide/high16 v0, -0x8000000000000000L

    .line 6
    .line 7
    return-wide v0

    .line 8
    :cond_0
    invoke-virtual {p0}, LL3/m;->t()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-wide v0, p0, LL3/m;->t0:J

    .line 15
    .line 16
    return-wide v0

    .line 17
    :cond_1
    iget-wide v0, p0, LL3/m;->s0:J

    .line 18
    .line 19
    invoke-virtual {p0}, LL3/m;->r()LL3/g;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    iget-boolean v3, v2, LL3/g;->H:Z

    .line 24
    .line 25
    if-eqz v3, :cond_2

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    iget-object v2, p0, LL3/m;->L:Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    const/4 v4, 0x1

    .line 35
    if-le v3, v4, :cond_3

    .line 36
    .line 37
    const/4 v3, 0x2

    .line 38
    invoke-static {v3, v2}, LJ3/c;->b(ILjava/util/ArrayList;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    check-cast v2, LL3/g;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_3
    const/4 v2, 0x0

    .line 46
    :goto_0
    if-eqz v2, :cond_4

    .line 47
    .line 48
    iget-wide v2, v2, LS3/b;->h:J

    .line 49
    .line 50
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    .line 51
    .line 52
    .line 53
    move-result-wide v0

    .line 54
    :cond_4
    iget-boolean v2, p0, LL3/m;->f0:Z

    .line 55
    .line 56
    if-eqz v2, :cond_5

    .line 57
    .line 58
    iget-object p0, p0, LL3/m;->Y:[LL3/m$b;

    .line 59
    .line 60
    array-length v2, p0

    .line 61
    const/4 v3, 0x0

    .line 62
    :goto_1
    if-ge v3, v2, :cond_5

    .line 63
    .line 64
    aget-object v4, p0, v3

    .line 65
    .line 66
    monitor-enter v4

    .line 67
    :try_start_0
    iget-wide v5, v4, LR3/I;->w:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 68
    .line 69
    monitor-exit v4

    .line 70
    invoke-static {v0, v1, v5, v6}, Ljava/lang/Math;->max(JJ)J

    .line 71
    .line 72
    .line 73
    move-result-wide v0

    .line 74
    add-int/lit8 v3, v3, 0x1

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :catchall_0
    move-exception p0

    .line 78
    :try_start_1
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 79
    throw p0

    .line 80
    :cond_5
    return-wide v0
.end method

.method public final getNextLoadPositionUs()J
    .locals 2

    .line 1
    invoke-virtual {p0}, LL3/m;->t()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-wide v0, p0, LL3/m;->t0:J

    .line 8
    .line 9
    return-wide v0

    .line 10
    :cond_0
    iget-boolean v0, p0, LL3/m;->w0:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    const-wide/high16 v0, -0x8000000000000000L

    .line 15
    .line 16
    return-wide v0

    .line 17
    :cond_1
    invoke-virtual {p0}, LL3/m;->r()LL3/g;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    iget-wide v0, p0, LS3/b;->h:J

    .line 22
    .line 23
    return-wide v0
.end method

.method public final isLoading()Z
    .locals 0

    .line 1
    iget-object p0, p0, LL3/m;->l:LV3/j;

    .line 2
    .line 3
    invoke-virtual {p0}, LV3/j;->b()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final j(LV3/j$d;JJLjava/io/IOException;I)LV3/j$b;
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v12, p6

    .line 4
    .line 5
    move-object/from16 v1, p1

    .line 6
    .line 7
    check-cast v1, LS3/b;

    .line 8
    .line 9
    instance-of v2, v1, LL3/g;

    .line 10
    .line 11
    if-eqz v2, :cond_1

    .line 12
    .line 13
    move-object v3, v1

    .line 14
    check-cast v3, LL3/g;

    .line 15
    .line 16
    invoke-virtual {v3}, LL3/g;->c()Z

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    if-nez v3, :cond_1

    .line 21
    .line 22
    instance-of v3, v12, LF3/w;

    .line 23
    .line 24
    if-eqz v3, :cond_1

    .line 25
    .line 26
    move-object v3, v12

    .line 27
    check-cast v3, LF3/w;

    .line 28
    .line 29
    iget v3, v3, LF3/w;->c:I

    .line 30
    .line 31
    const/16 v4, 0x19a

    .line 32
    .line 33
    if-eq v3, v4, :cond_0

    .line 34
    .line 35
    const/16 v4, 0x194

    .line 36
    .line 37
    if-ne v3, v4, :cond_1

    .line 38
    .line 39
    :cond_0
    sget-object v0, LV3/j;->d:LV3/j$b;

    .line 40
    .line 41
    return-object v0

    .line 42
    :cond_1
    iget-object v3, v1, LS3/b;->i:LF3/A;

    .line 43
    .line 44
    iget-wide v3, v3, LF3/A;->b:J

    .line 45
    .line 46
    new-instance v13, LR3/q;

    .line 47
    .line 48
    iget-object v5, v1, LS3/b;->i:LF3/A;

    .line 49
    .line 50
    iget-object v15, v5, LF3/A;->c:Landroid/net/Uri;

    .line 51
    .line 52
    iget-object v5, v5, LF3/A;->d:Ljava/util/Map;

    .line 53
    .line 54
    iget-object v14, v1, LS3/b;->b:LF3/n;

    .line 55
    .line 56
    move-wide/from16 v17, p2

    .line 57
    .line 58
    move-wide/from16 v19, p4

    .line 59
    .line 60
    move-wide/from16 v21, v3

    .line 61
    .line 62
    move-object/from16 v16, v5

    .line 63
    .line 64
    invoke-direct/range {v13 .. v22}, LR3/q;-><init>(LF3/n;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    .line 65
    .line 66
    .line 67
    iget-wide v3, v1, LS3/b;->g:J

    .line 68
    .line 69
    invoke-static {v3, v4}, LC3/d0;->e0(J)J

    .line 70
    .line 71
    .line 72
    iget-wide v3, v1, LS3/b;->h:J

    .line 73
    .line 74
    invoke-static {v3, v4}, LC3/d0;->e0(J)J

    .line 75
    .line 76
    .line 77
    new-instance v3, LV3/i$c;

    .line 78
    .line 79
    move/from16 v4, p7

    .line 80
    .line 81
    invoke-direct {v3, v4, v12}, LV3/i$c;-><init>(ILjava/io/IOException;)V

    .line 82
    .line 83
    .line 84
    iget-object v4, v0, LL3/m;->d:LL3/f;

    .line 85
    .line 86
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    instance-of v5, v1, LL3/g;

    .line 90
    .line 91
    const/4 v6, 0x0

    .line 92
    const/4 v7, 0x1

    .line 93
    if-eqz v5, :cond_2

    .line 94
    .line 95
    move-object v8, v1

    .line 96
    check-cast v8, LL3/g;

    .line 97
    .line 98
    iget-object v8, v8, LL3/g;->m:Landroid/net/Uri;

    .line 99
    .line 100
    invoke-virtual {v4, v8}, LL3/f;->a(Landroid/net/Uri;)LV3/i$a;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    goto :goto_0

    .line 105
    :cond_2
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 106
    .line 107
    .line 108
    move-result-wide v8

    .line 109
    iget-object v10, v4, LL3/f;->r:LU3/q;

    .line 110
    .line 111
    invoke-interface {v10}, LU3/u;->length()I

    .line 112
    .line 113
    .line 114
    move-result v10

    .line 115
    new-instance v11, LV3/i$a;

    .line 116
    .line 117
    invoke-virtual {v4, v8, v9}, LL3/f;->d(J)I

    .line 118
    .line 119
    .line 120
    move-result v8

    .line 121
    invoke-direct {v11, v7, v6, v10, v8}, LV3/i$a;-><init>(IIII)V

    .line 122
    .line 123
    .line 124
    move-object v8, v11

    .line 125
    :goto_0
    iget-object v9, v0, LL3/m;->k:LV3/h;

    .line 126
    .line 127
    invoke-virtual {v9, v8, v3}, LV3/h;->b(LV3/i$a;LV3/i$c;)LV3/i$b;

    .line 128
    .line 129
    .line 130
    move-result-object v8

    .line 131
    if-nez v8, :cond_4

    .line 132
    .line 133
    :cond_3
    :goto_1
    move v14, v6

    .line 134
    goto :goto_3

    .line 135
    :cond_4
    iget v10, v8, LV3/i$b;->a:I

    .line 136
    .line 137
    iget-wide v14, v8, LV3/i$b;->b:J

    .line 138
    .line 139
    if-eq v10, v7, :cond_8

    .line 140
    .line 141
    const/4 v5, 0x2

    .line 142
    if-ne v10, v5, :cond_7

    .line 143
    .line 144
    iget-object v5, v4, LL3/f;->h:Lz3/N;

    .line 145
    .line 146
    iget-object v8, v1, LS3/b;->d:Lz3/r;

    .line 147
    .line 148
    invoke-virtual {v5, v8}, Lz3/N;->b(Lz3/r;)I

    .line 149
    .line 150
    .line 151
    move-result v5

    .line 152
    const/4 v8, -0x1

    .line 153
    if-ne v5, v8, :cond_5

    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_5
    iget-object v10, v4, LL3/f;->r:LU3/q;

    .line 157
    .line 158
    invoke-interface {v10, v5}, LU3/u;->indexOf(I)I

    .line 159
    .line 160
    .line 161
    move-result v5

    .line 162
    if-ne v5, v8, :cond_6

    .line 163
    .line 164
    goto :goto_1

    .line 165
    :cond_6
    iget-object v4, v4, LL3/f;->r:LU3/q;

    .line 166
    .line 167
    invoke-interface {v4, v5, v14, v15}, LU3/q;->c(IJ)Z

    .line 168
    .line 169
    .line 170
    move-result v4

    .line 171
    :goto_2
    move v14, v4

    .line 172
    goto :goto_3

    .line 173
    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 174
    .line 175
    const-string v1, "Invalid fallback selection type: "

    .line 176
    .line 177
    invoke-static {v10, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v1

    .line 181
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    throw v0

    .line 185
    :cond_8
    if-eqz v5, :cond_3

    .line 186
    .line 187
    move-object v5, v1

    .line 188
    check-cast v5, LL3/g;

    .line 189
    .line 190
    iget-object v4, v4, LL3/f;->g:LM3/b;

    .line 191
    .line 192
    iget-object v5, v5, LL3/g;->m:Landroid/net/Uri;

    .line 193
    .line 194
    invoke-virtual {v4, v5, v14, v15}, LM3/b;->d(Landroid/net/Uri;J)Z

    .line 195
    .line 196
    .line 197
    move-result v4

    .line 198
    goto :goto_2

    .line 199
    :goto_3
    if-eqz v14, :cond_c

    .line 200
    .line 201
    if-eqz v2, :cond_b

    .line 202
    .line 203
    const-wide/16 v2, 0x0

    .line 204
    .line 205
    cmp-long v2, v21, v2

    .line 206
    .line 207
    if-nez v2, :cond_b

    .line 208
    .line 209
    iget-object v2, v0, LL3/m;->L:Ljava/util/ArrayList;

    .line 210
    .line 211
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 212
    .line 213
    .line 214
    move-result v3

    .line 215
    sub-int/2addr v3, v7

    .line 216
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v3

    .line 220
    check-cast v3, LL3/g;

    .line 221
    .line 222
    if-ne v3, v1, :cond_9

    .line 223
    .line 224
    move v3, v7

    .line 225
    goto :goto_4

    .line 226
    :cond_9
    move v3, v6

    .line 227
    :goto_4
    invoke-static {v3}, LF3/m;->y(Z)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 231
    .line 232
    .line 233
    move-result v3

    .line 234
    if-eqz v3, :cond_a

    .line 235
    .line 236
    iget-wide v2, v0, LL3/m;->s0:J

    .line 237
    .line 238
    iput-wide v2, v0, LL3/m;->t0:J

    .line 239
    .line 240
    goto :goto_5

    .line 241
    :cond_a
    invoke-static {v2}, LRe/M;->d(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 242
    .line 243
    .line 244
    move-result-object v2

    .line 245
    check-cast v2, LL3/g;

    .line 246
    .line 247
    iput-boolean v7, v2, LL3/g;->J:Z

    .line 248
    .line 249
    :cond_b
    :goto_5
    sget-object v2, LV3/j;->e:LV3/j$b;

    .line 250
    .line 251
    :goto_6
    move-object v15, v2

    .line 252
    goto :goto_7

    .line 253
    :cond_c
    invoke-virtual {v9, v3}, LV3/h;->a(LV3/i$c;)J

    .line 254
    .line 255
    .line 256
    move-result-wide v2

    .line 257
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    cmp-long v4, v2, v4

    .line 263
    .line 264
    if-eqz v4, :cond_d

    .line 265
    .line 266
    new-instance v4, LV3/j$b;

    .line 267
    .line 268
    invoke-direct {v4, v6, v2, v3}, LV3/j$b;-><init>(IJ)V

    .line 269
    .line 270
    .line 271
    move-object v2, v4

    .line 272
    goto :goto_6

    .line 273
    :cond_d
    sget-object v2, LV3/j;->f:LV3/j$b;

    .line 274
    .line 275
    goto :goto_6

    .line 276
    :goto_7
    iget v2, v15, LV3/j$b;->a:I

    .line 277
    .line 278
    if-eqz v2, :cond_f

    .line 279
    .line 280
    if-ne v2, v7, :cond_e

    .line 281
    .line 282
    goto :goto_8

    .line 283
    :cond_e
    move/from16 v16, v6

    .line 284
    .line 285
    goto :goto_9

    .line 286
    :cond_f
    :goto_8
    move/from16 v16, v7

    .line 287
    .line 288
    :goto_9
    move-object v2, v13

    .line 289
    xor-int/lit8 v13, v16, 0x1

    .line 290
    .line 291
    iget-wide v8, v1, LS3/b;->g:J

    .line 292
    .line 293
    iget-wide v10, v1, LS3/b;->h:J

    .line 294
    .line 295
    iget-object v3, v0, LL3/m;->x:LR3/z$a;

    .line 296
    .line 297
    move-object v4, v3

    .line 298
    iget v3, v1, LS3/b;->c:I

    .line 299
    .line 300
    move-object v5, v4

    .line 301
    iget v4, v0, LL3/m;->b:I

    .line 302
    .line 303
    move-object v6, v5

    .line 304
    iget-object v5, v1, LS3/b;->d:Lz3/r;

    .line 305
    .line 306
    move-object v7, v6

    .line 307
    iget v6, v1, LS3/b;->e:I

    .line 308
    .line 309
    iget-object v1, v1, LS3/b;->f:Ljava/lang/Object;

    .line 310
    .line 311
    move-object/from16 v23, v7

    .line 312
    .line 313
    move-object v7, v1

    .line 314
    move-object/from16 v1, v23

    .line 315
    .line 316
    invoke-virtual/range {v1 .. v13}, LR3/z$a;->d(LR3/q;IILz3/r;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    .line 317
    .line 318
    .line 319
    if-nez v16, :cond_10

    .line 320
    .line 321
    const/4 v1, 0x0

    .line 322
    iput-object v1, v0, LL3/m;->X:LS3/b;

    .line 323
    .line 324
    :cond_10
    if-eqz v14, :cond_12

    .line 325
    .line 326
    iget-boolean v1, v0, LL3/m;->g0:Z

    .line 327
    .line 328
    if-nez v1, :cond_11

    .line 329
    .line 330
    new-instance v1, Landroidx/media3/exoplayer/f$a;

    .line 331
    .line 332
    invoke-direct {v1}, Landroidx/media3/exoplayer/f$a;-><init>()V

    .line 333
    .line 334
    .line 335
    iget-wide v2, v0, LL3/m;->s0:J

    .line 336
    .line 337
    iput-wide v2, v1, Landroidx/media3/exoplayer/f$a;->a:J

    .line 338
    .line 339
    new-instance v2, Landroidx/media3/exoplayer/f;

    .line 340
    .line 341
    invoke-direct {v2, v1}, Landroidx/media3/exoplayer/f;-><init>(Landroidx/media3/exoplayer/f$a;)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v0, v2}, LL3/m;->a(Landroidx/media3/exoplayer/f;)Z

    .line 345
    .line 346
    .line 347
    return-object v15

    .line 348
    :cond_11
    iget-object v1, v0, LL3/m;->c:LL3/i$a;

    .line 349
    .line 350
    invoke-virtual {v1, v0}, LL3/i$a;->c(LR3/K;)V

    .line 351
    .line 352
    .line 353
    :cond_12
    return-object v15
.end method

.method public final k()V
    .locals 1

    .line 1
    iget-object v0, p0, LL3/m;->U:Landroid/os/Handler;

    .line 2
    .line 3
    iget-object p0, p0, LL3/m;->Q:LL3/k;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final l()V
    .locals 1

    .line 1
    iget-boolean v0, p0, LL3/m;->g0:Z

    .line 2
    .line 3
    invoke-static {v0}, LF3/m;->y(Z)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LL3/m;->l0:LR3/T;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LL3/m;->m0:Ljava/util/Set;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final m(I)Z
    .locals 4

    .line 1
    move v0, p1

    .line 2
    :goto_0
    iget-object v1, p0, LL3/m;->L:Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    const/4 v3, 0x0

    .line 9
    if-ge v0, v2, :cond_1

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    check-cast v1, LL3/g;

    .line 16
    .line 17
    iget-boolean v1, v1, LL3/g;->L:Z

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    return v3

    .line 22
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    check-cast p1, LL3/g;

    .line 30
    .line 31
    move v0, v3

    .line 32
    :goto_1
    iget-object v1, p0, LL3/m;->Y:[LL3/m$b;

    .line 33
    .line 34
    array-length v1, v1

    .line 35
    if-ge v0, v1, :cond_3

    .line 36
    .line 37
    invoke-virtual {p1, v0}, LL3/g;->b(I)I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    iget-object v2, p0, LL3/m;->Y:[LL3/m$b;

    .line 42
    .line 43
    aget-object v2, v2, v0

    .line 44
    .line 45
    invoke-virtual {v2}, LR3/I;->p()I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-le v2, v1, :cond_2

    .line 50
    .line 51
    return v3

    .line 52
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_3
    const/4 p0, 0x1

    .line 56
    return p0
.end method

.method public final o([Lz3/N;)LR3/T;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    array-length v2, p1

    .line 4
    if-ge v1, v2, :cond_1

    .line 5
    .line 6
    aget-object v2, p1, v1

    .line 7
    .line 8
    iget v3, v2, Lz3/N;->a:I

    .line 9
    .line 10
    new-array v3, v3, [Lz3/r;

    .line 11
    .line 12
    move v4, v0

    .line 13
    :goto_1
    iget v5, v2, Lz3/N;->a:I

    .line 14
    .line 15
    if-ge v4, v5, :cond_0

    .line 16
    .line 17
    iget-object v5, v2, Lz3/N;->d:[Lz3/r;

    .line 18
    .line 19
    aget-object v5, v5, v4

    .line 20
    .line 21
    iget-object v6, p0, LL3/m;->h:Landroidx/media3/exoplayer/drm/k;

    .line 22
    .line 23
    invoke-interface {v6, v5}, Landroidx/media3/exoplayer/drm/k;->a(Lz3/r;)I

    .line 24
    .line 25
    .line 26
    move-result v6

    .line 27
    invoke-virtual {v5}, Lz3/r;->a()Lz3/r$a;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    iput v6, v5, Lz3/r$a;->O:I

    .line 32
    .line 33
    new-instance v6, Lz3/r;

    .line 34
    .line 35
    invoke-direct {v6, v5}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 36
    .line 37
    .line 38
    aput-object v6, v3, v4

    .line 39
    .line 40
    add-int/lit8 v4, v4, 0x1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_0
    new-instance v4, Lz3/N;

    .line 44
    .line 45
    iget-object v2, v2, Lz3/N;->b:Ljava/lang/String;

    .line 46
    .line 47
    invoke-direct {v4, v2, v3}, Lz3/N;-><init>(Ljava/lang/String;[Lz3/r;)V

    .line 48
    .line 49
    .line 50
    aput-object v4, p1, v1

    .line 51
    .line 52
    add-int/lit8 v1, v1, 0x1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    new-instance p0, LR3/T;

    .line 56
    .line 57
    invoke-direct {p0, p1}, LR3/T;-><init>([Lz3/N;)V

    .line 58
    .line 59
    .line 60
    return-object p0
.end method

.method public final onLoaderReleased()V
    .locals 5

    .line 1
    iget-object p0, p0, LL3/m;->Y:[LL3/m$b;

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    if-ge v1, v0, :cond_1

    .line 6
    .line 7
    aget-object v2, p0, v1

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    invoke-virtual {v2, v3}, LR3/I;->y(Z)V

    .line 11
    .line 12
    .line 13
    iget-object v3, v2, LR3/I;->h:Landroidx/media3/exoplayer/drm/f;

    .line 14
    .line 15
    if-eqz v3, :cond_0

    .line 16
    .line 17
    iget-object v4, v2, LR3/I;->e:Landroidx/media3/exoplayer/drm/j$a;

    .line 18
    .line 19
    invoke-interface {v3, v4}, Landroidx/media3/exoplayer/drm/f;->d(Landroidx/media3/exoplayer/drm/j$a;)V

    .line 20
    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    iput-object v3, v2, LR3/I;->h:Landroidx/media3/exoplayer/drm/f;

    .line 24
    .line 25
    iput-object v3, v2, LR3/I;->g:Lz3/r;

    .line 26
    .line 27
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return-void
.end method

.method public final q(I)V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-object v2, v0, LL3/m;->l:LV3/j;

    .line 5
    .line 6
    invoke-virtual {v2}, LV3/j;->b()Z

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    xor-int/2addr v2, v1

    .line 11
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 12
    .line 13
    .line 14
    move/from16 v2, p1

    .line 15
    .line 16
    :goto_0
    iget-object v3, v0, LL3/m;->L:Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    const/4 v5, -0x1

    .line 23
    if-ge v2, v4, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0, v2}, LL3/m;->m(I)Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-eqz v4, :cond_0

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    add-int/2addr v2, v1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    move v2, v5

    .line 35
    :goto_1
    if-ne v2, v5, :cond_2

    .line 36
    .line 37
    return-void

    .line 38
    :cond_2
    invoke-virtual {v0}, LL3/m;->r()LL3/g;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    iget-wide v4, v4, LS3/b;->h:J

    .line 43
    .line 44
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v6

    .line 48
    check-cast v6, LL3/g;

    .line 49
    .line 50
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 51
    .line 52
    .line 53
    move-result v7

    .line 54
    sget v8, LC3/d0;->a:I

    .line 55
    .line 56
    if-ltz v2, :cond_e

    .line 57
    .line 58
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 59
    .line 60
    .line 61
    move-result v8

    .line 62
    if-gt v7, v8, :cond_e

    .line 63
    .line 64
    if-gt v2, v7, :cond_e

    .line 65
    .line 66
    if-eq v2, v7, :cond_3

    .line 67
    .line 68
    invoke-virtual {v3, v2, v7}, Ljava/util/ArrayList;->subList(II)Ljava/util/List;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 73
    .line 74
    .line 75
    :cond_3
    const/4 v7, 0x0

    .line 76
    :goto_2
    iget-object v8, v0, LL3/m;->Y:[LL3/m$b;

    .line 77
    .line 78
    array-length v8, v8

    .line 79
    if-ge v7, v8, :cond_c

    .line 80
    .line 81
    invoke-virtual {v6, v7}, LL3/g;->b(I)I

    .line 82
    .line 83
    .line 84
    move-result v8

    .line 85
    iget-object v9, v0, LL3/m;->Y:[LL3/m$b;

    .line 86
    .line 87
    aget-object v9, v9, v7

    .line 88
    .line 89
    invoke-virtual {v9, v8}, LR3/I;->k(I)J

    .line 90
    .line 91
    .line 92
    move-result-wide v10

    .line 93
    iget-object v8, v9, LR3/I;->a:LR3/H;

    .line 94
    .line 95
    iget-wide v12, v8, LR3/H;->g:J

    .line 96
    .line 97
    cmp-long v9, v10, v12

    .line 98
    .line 99
    if-gtz v9, :cond_4

    .line 100
    .line 101
    move v9, v1

    .line 102
    goto :goto_3

    .line 103
    :cond_4
    const/4 v9, 0x0

    .line 104
    :goto_3
    invoke-static {v9}, LF3/m;->n(Z)V

    .line 105
    .line 106
    .line 107
    iput-wide v10, v8, LR3/H;->g:J

    .line 108
    .line 109
    const-wide/16 v12, 0x0

    .line 110
    .line 111
    cmp-long v9, v10, v12

    .line 112
    .line 113
    const/4 v12, 0x0

    .line 114
    iget-object v13, v8, LR3/H;->a:LV3/b;

    .line 115
    .line 116
    iget v14, v8, LR3/H;->b:I

    .line 117
    .line 118
    if-eqz v9, :cond_9

    .line 119
    .line 120
    iget-object v9, v8, LR3/H;->d:LR3/H$a;

    .line 121
    .line 122
    move-object/from16 p1, v3

    .line 123
    .line 124
    iget-wide v2, v9, LR3/H$a;->a:J

    .line 125
    .line 126
    cmp-long v2, v10, v2

    .line 127
    .line 128
    if-nez v2, :cond_5

    .line 129
    .line 130
    goto :goto_6

    .line 131
    :cond_5
    :goto_4
    iget-wide v2, v8, LR3/H;->g:J

    .line 132
    .line 133
    iget-wide v10, v9, LR3/H$a;->b:J

    .line 134
    .line 135
    cmp-long v2, v2, v10

    .line 136
    .line 137
    if-lez v2, :cond_6

    .line 138
    .line 139
    iget-object v9, v9, LR3/H$a;->d:LR3/H$a;

    .line 140
    .line 141
    goto :goto_4

    .line 142
    :cond_6
    iget-object v2, v9, LR3/H$a;->d:LR3/H$a;

    .line 143
    .line 144
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 145
    .line 146
    .line 147
    iget-object v3, v2, LR3/H$a;->c:LV3/a;

    .line 148
    .line 149
    if-nez v3, :cond_7

    .line 150
    .line 151
    goto :goto_5

    .line 152
    :cond_7
    invoke-interface {v13, v2}, LV3/b;->b(LR3/H$a;)V

    .line 153
    .line 154
    .line 155
    iput-object v12, v2, LR3/H$a;->c:LV3/a;

    .line 156
    .line 157
    iput-object v12, v2, LR3/H$a;->d:LR3/H$a;

    .line 158
    .line 159
    :goto_5
    new-instance v3, LR3/H$a;

    .line 160
    .line 161
    iget-wide v10, v9, LR3/H$a;->b:J

    .line 162
    .line 163
    invoke-direct {v3, v10, v11, v14}, LR3/H$a;-><init>(JI)V

    .line 164
    .line 165
    .line 166
    iput-object v3, v9, LR3/H$a;->d:LR3/H$a;

    .line 167
    .line 168
    iget-wide v10, v8, LR3/H;->g:J

    .line 169
    .line 170
    iget-wide v12, v9, LR3/H$a;->b:J

    .line 171
    .line 172
    cmp-long v10, v10, v12

    .line 173
    .line 174
    if-nez v10, :cond_8

    .line 175
    .line 176
    move-object v9, v3

    .line 177
    :cond_8
    iput-object v9, v8, LR3/H;->f:LR3/H$a;

    .line 178
    .line 179
    iget-object v9, v8, LR3/H;->e:LR3/H$a;

    .line 180
    .line 181
    if-ne v9, v2, :cond_b

    .line 182
    .line 183
    iput-object v3, v8, LR3/H;->e:LR3/H$a;

    .line 184
    .line 185
    goto :goto_8

    .line 186
    :cond_9
    move-object/from16 p1, v3

    .line 187
    .line 188
    :goto_6
    iget-object v2, v8, LR3/H;->d:LR3/H$a;

    .line 189
    .line 190
    iget-object v3, v2, LR3/H$a;->c:LV3/a;

    .line 191
    .line 192
    if-nez v3, :cond_a

    .line 193
    .line 194
    goto :goto_7

    .line 195
    :cond_a
    invoke-interface {v13, v2}, LV3/b;->b(LR3/H$a;)V

    .line 196
    .line 197
    .line 198
    iput-object v12, v2, LR3/H$a;->c:LV3/a;

    .line 199
    .line 200
    iput-object v12, v2, LR3/H$a;->d:LR3/H$a;

    .line 201
    .line 202
    :goto_7
    new-instance v2, LR3/H$a;

    .line 203
    .line 204
    iget-wide v9, v8, LR3/H;->g:J

    .line 205
    .line 206
    invoke-direct {v2, v9, v10, v14}, LR3/H$a;-><init>(JI)V

    .line 207
    .line 208
    .line 209
    iput-object v2, v8, LR3/H;->d:LR3/H$a;

    .line 210
    .line 211
    iput-object v2, v8, LR3/H;->e:LR3/H$a;

    .line 212
    .line 213
    iput-object v2, v8, LR3/H;->f:LR3/H$a;

    .line 214
    .line 215
    :cond_b
    :goto_8
    add-int/2addr v7, v1

    .line 216
    move-object/from16 v3, p1

    .line 217
    .line 218
    goto/16 :goto_2

    .line 219
    .line 220
    :cond_c
    move-object/from16 p1, v3

    .line 221
    .line 222
    invoke-virtual/range {p1 .. p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 223
    .line 224
    .line 225
    move-result v2

    .line 226
    if-eqz v2, :cond_d

    .line 227
    .line 228
    iget-wide v1, v0, LL3/m;->s0:J

    .line 229
    .line 230
    iput-wide v1, v0, LL3/m;->t0:J

    .line 231
    .line 232
    :goto_9
    const/4 v15, 0x0

    .line 233
    goto :goto_a

    .line 234
    :cond_d
    invoke-static/range {p1 .. p1}, LRe/M;->d(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    check-cast v2, LL3/g;

    .line 239
    .line 240
    iput-boolean v1, v2, LL3/g;->J:Z

    .line 241
    .line 242
    goto :goto_9

    .line 243
    :goto_a
    iput-boolean v15, v0, LL3/m;->w0:Z

    .line 244
    .line 245
    iget v1, v0, LL3/m;->d0:I

    .line 246
    .line 247
    iget-wide v2, v6, LS3/b;->g:J

    .line 248
    .line 249
    iget-object v0, v0, LL3/m;->x:LR3/z$a;

    .line 250
    .line 251
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 252
    .line 253
    .line 254
    new-instance v16, LR3/t;

    .line 255
    .line 256
    invoke-static {v2, v3}, LC3/d0;->e0(J)J

    .line 257
    .line 258
    .line 259
    move-result-wide v22

    .line 260
    invoke-static {v4, v5}, LC3/d0;->e0(J)J

    .line 261
    .line 262
    .line 263
    move-result-wide v24

    .line 264
    const/16 v17, 0x1

    .line 265
    .line 266
    const/16 v19, 0x0

    .line 267
    .line 268
    const/16 v20, 0x3

    .line 269
    .line 270
    const/16 v21, 0x0

    .line 271
    .line 272
    move/from16 v18, v1

    .line 273
    .line 274
    invoke-direct/range {v16 .. v25}, LR3/t;-><init>(IILz3/r;ILjava/lang/Object;JJ)V

    .line 275
    .line 276
    .line 277
    move-object/from16 v1, v16

    .line 278
    .line 279
    iget-object v2, v0, LR3/z$a;->b:LR3/v$b;

    .line 280
    .line 281
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 282
    .line 283
    .line 284
    new-instance v3, LR3/y;

    .line 285
    .line 286
    invoke-direct {v3, v0, v2, v1}, LR3/y;-><init>(LR3/z$a;LR3/v$b;LR3/t;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v0, v3}, LR3/z$a;->a(LC3/o;)V

    .line 290
    .line 291
    .line 292
    return-void

    .line 293
    :cond_e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 294
    .line 295
    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 296
    .line 297
    .line 298
    throw v0
.end method

.method public final r()LL3/g;
    .locals 1

    .line 1
    iget-object p0, p0, LL3/m;->L:Ljava/util/ArrayList;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-static {v0, p0}, LJ3/c;->b(ILjava/util/ArrayList;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    check-cast p0, LL3/g;

    .line 9
    .line 10
    return-object p0
.end method

.method public final reevaluateBuffer(J)V
    .locals 6

    .line 1
    iget-object v0, p0, LL3/m;->l:LV3/j;

    .line 2
    .line 3
    iget-object v1, v0, LV3/j;->c:Ljava/io/IOException;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, LL3/m;->t()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    goto/16 :goto_8

    .line 15
    .line 16
    :cond_1
    invoke-virtual {v0}, LV3/j;->b()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iget-object v2, p0, LL3/m;->d:LL3/f;

    .line 21
    .line 22
    iget-object v3, p0, LL3/m;->M:Ljava/util/List;

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    if-eqz v1, :cond_3

    .line 26
    .line 27
    iget-object v1, p0, LL3/m;->X:LS3/b;

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, LL3/m;->X:LS3/b;

    .line 33
    .line 34
    iget-object v1, v2, LL3/f;->n:LR3/b;

    .line 35
    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_2
    iget-object v1, v2, LL3/f;->r:LU3/q;

    .line 40
    .line 41
    invoke-interface {v1, p1, p2, p0, v3}, LU3/q;->d(JLS3/b;Ljava/util/List;)Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    :goto_0
    if-eqz v4, :cond_f

    .line 46
    .line 47
    invoke-virtual {v0}, LV3/j;->a()V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_3
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    :goto_1
    const/4 v1, 0x2

    .line 56
    if-lez v0, :cond_4

    .line 57
    .line 58
    add-int/lit8 v5, v0, -0x1

    .line 59
    .line 60
    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    check-cast v5, LL3/g;

    .line 65
    .line 66
    invoke-virtual {v2, v5}, LL3/f;->c(LL3/g;)I

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    if-ne v5, v1, :cond_4

    .line 71
    .line 72
    add-int/lit8 v0, v0, -0x1

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_4
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    if-ge v0, v5, :cond_5

    .line 80
    .line 81
    invoke-virtual {p0, v0}, LL3/m;->q(I)V

    .line 82
    .line 83
    .line 84
    :cond_5
    iget-object v0, v2, LL3/f;->n:LR3/b;

    .line 85
    .line 86
    if-nez v0, :cond_7

    .line 87
    .line 88
    iget-object v0, v2, LL3/f;->r:LU3/q;

    .line 89
    .line 90
    invoke-interface {v0}, LU3/u;->length()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-ge v0, v1, :cond_6

    .line 95
    .line 96
    goto :goto_2

    .line 97
    :cond_6
    iget-object v0, v2, LL3/f;->r:LU3/q;

    .line 98
    .line 99
    invoke-interface {v0, p1, p2, v3}, LU3/q;->evaluateQueueSize(JLjava/util/List;)I

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    goto :goto_3

    .line 104
    :cond_7
    :goto_2
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    :goto_3
    iget-object p2, p0, LL3/m;->L:Ljava/util/ArrayList;

    .line 109
    .line 110
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 111
    .line 112
    .line 113
    move-result p2

    .line 114
    if-ge p1, p2, :cond_8

    .line 115
    .line 116
    invoke-virtual {p0, p1}, LL3/m;->q(I)V

    .line 117
    .line 118
    .line 119
    :cond_8
    iget-boolean p1, p0, LL3/m;->f0:Z

    .line 120
    .line 121
    const/4 p2, 0x1

    .line 122
    if-eqz p1, :cond_e

    .line 123
    .line 124
    iget-wide v0, p0, LL3/m;->x0:J

    .line 125
    .line 126
    const-wide/high16 v2, -0x8000000000000000L

    .line 127
    .line 128
    cmp-long p1, v0, v2

    .line 129
    .line 130
    if-nez p1, :cond_9

    .line 131
    .line 132
    goto :goto_7

    .line 133
    :cond_9
    move v0, p2

    .line 134
    move p1, v4

    .line 135
    :goto_4
    iget-object v1, p0, LL3/m;->Y:[LL3/m$b;

    .line 136
    .line 137
    array-length v2, v1

    .line 138
    if-ge p1, v2, :cond_d

    .line 139
    .line 140
    iget-object v2, p0, LL3/m;->q0:[Z

    .line 141
    .line 142
    aget-boolean v2, v2, p1

    .line 143
    .line 144
    if-eqz v2, :cond_c

    .line 145
    .line 146
    iget-object v2, p0, LL3/m;->r0:[Z

    .line 147
    .line 148
    aget-boolean v2, v2, p1

    .line 149
    .line 150
    if-nez v2, :cond_a

    .line 151
    .line 152
    iget-boolean v2, p0, LL3/m;->p0:Z

    .line 153
    .line 154
    if-nez v2, :cond_c

    .line 155
    .line 156
    :cond_a
    aget-object v1, v1, p1

    .line 157
    .line 158
    monitor-enter v1

    .line 159
    :try_start_0
    iget v2, v1, LR3/I;->x:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 160
    .line 161
    const/4 v3, -0x1

    .line 162
    if-eq v2, v3, :cond_b

    .line 163
    .line 164
    move v2, p2

    .line 165
    goto :goto_5

    .line 166
    :cond_b
    move v2, v4

    .line 167
    :goto_5
    monitor-exit v1

    .line 168
    and-int/2addr v0, v2

    .line 169
    goto :goto_6

    .line 170
    :catchall_0
    move-exception p0

    .line 171
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 172
    throw p0

    .line 173
    :cond_c
    :goto_6
    add-int/lit8 p1, p1, 0x1

    .line 174
    .line 175
    goto :goto_4

    .line 176
    :cond_d
    move v4, v0

    .line 177
    :cond_e
    :goto_7
    if-eqz v4, :cond_f

    .line 178
    .line 179
    iput-boolean p2, p0, LL3/m;->w0:Z

    .line 180
    .line 181
    :cond_f
    :goto_8
    return-void
.end method

.method public final t()Z
    .locals 4

    .line 1
    iget-wide v0, p0, LL3/m;->t0:J

    .line 2
    .line 3
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    cmp-long p0, v0, v2

    .line 9
    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method

.method public final track(II)LZ3/M;
    .locals 11

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    sget-object v2, LL3/m;->C0:Ljava/util/Set;

    .line 7
    .line 8
    invoke-interface {v2, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iget-object v3, p0, LL3/m;->a0:Ljava/util/HashSet;

    .line 13
    .line 14
    iget-object v4, p0, LL3/m;->b0:Landroid/util/SparseIntArray;

    .line 15
    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v6, 0x0

    .line 18
    if-eqz v1, :cond_3

    .line 19
    .line 20
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v2, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    invoke-static {v1}, LF3/m;->n(Z)V

    .line 29
    .line 30
    .line 31
    const/4 v1, -0x1

    .line 32
    invoke-virtual {v4, p2, v1}, Landroid/util/SparseIntArray;->get(II)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-ne v2, v1, :cond_0

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v3, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_1

    .line 48
    .line 49
    iget-object v1, p0, LL3/m;->Z:[I

    .line 50
    .line 51
    aput p1, v1, v2

    .line 52
    .line 53
    :cond_1
    iget-object v1, p0, LL3/m;->Z:[I

    .line 54
    .line 55
    aget v1, v1, v2

    .line 56
    .line 57
    if-ne v1, p1, :cond_2

    .line 58
    .line 59
    iget-object v1, p0, LL3/m;->Y:[LL3/m$b;

    .line 60
    .line 61
    aget-object v6, v1, v2

    .line 62
    .line 63
    goto :goto_1

    .line 64
    :cond_2
    invoke-static {p1, p2}, LL3/m;->n(II)LZ3/l;

    .line 65
    .line 66
    .line 67
    move-result-object v6

    .line 68
    goto :goto_1

    .line 69
    :cond_3
    move v1, v5

    .line 70
    :goto_0
    iget-object v2, p0, LL3/m;->Y:[LL3/m$b;

    .line 71
    .line 72
    array-length v7, v2

    .line 73
    if-ge v1, v7, :cond_5

    .line 74
    .line 75
    iget-object v7, p0, LL3/m;->Z:[I

    .line 76
    .line 77
    aget v7, v7, v1

    .line 78
    .line 79
    if-ne v7, p1, :cond_4

    .line 80
    .line 81
    aget-object v6, v2, v1

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_4
    add-int/2addr v1, v0

    .line 85
    goto :goto_0

    .line 86
    :cond_5
    :goto_1
    if-nez v6, :cond_d

    .line 87
    .line 88
    iget-boolean v1, p0, LL3/m;->y0:Z

    .line 89
    .line 90
    if-eqz v1, :cond_6

    .line 91
    .line 92
    invoke-static {p1, p2}, LL3/m;->n(II)LZ3/l;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0

    .line 97
    :cond_6
    iget-object v1, p0, LL3/m;->Y:[LL3/m$b;

    .line 98
    .line 99
    array-length v1, v1

    .line 100
    if-eq p2, v0, :cond_7

    .line 101
    .line 102
    const/4 v2, 0x2

    .line 103
    if-ne p2, v2, :cond_8

    .line 104
    .line 105
    :cond_7
    move v5, v0

    .line 106
    :cond_8
    new-instance v6, LL3/m$b;

    .line 107
    .line 108
    iget-object v2, p0, LL3/m;->e:LV3/b;

    .line 109
    .line 110
    iget-object v7, p0, LL3/m;->W:Ljava/util/Map;

    .line 111
    .line 112
    iget-object v8, p0, LL3/m;->h:Landroidx/media3/exoplayer/drm/k;

    .line 113
    .line 114
    iget-object v9, p0, LL3/m;->j:Landroidx/media3/exoplayer/drm/j$a;

    .line 115
    .line 116
    invoke-direct {v6, v2, v8, v9, v7}, LL3/m$b;-><init>(LV3/b;Landroidx/media3/exoplayer/drm/k;Landroidx/media3/exoplayer/drm/j$a;Ljava/util/Map;)V

    .line 117
    .line 118
    .line 119
    iget-wide v7, p0, LL3/m;->s0:J

    .line 120
    .line 121
    iput-wide v7, v6, LR3/I;->t:J

    .line 122
    .line 123
    if-eqz v5, :cond_9

    .line 124
    .line 125
    iget-object v2, p0, LL3/m;->A0:Lz3/p;

    .line 126
    .line 127
    iput-object v2, v6, LL3/m$b;->K:Lz3/p;

    .line 128
    .line 129
    iput-boolean v0, v6, LR3/I;->B:Z

    .line 130
    .line 131
    :cond_9
    iget-wide v7, p0, LL3/m;->z0:J

    .line 132
    .line 133
    iget-wide v9, v6, LR3/I;->H:J

    .line 134
    .line 135
    cmp-long v2, v9, v7

    .line 136
    .line 137
    if-eqz v2, :cond_a

    .line 138
    .line 139
    iput-wide v7, v6, LR3/I;->H:J

    .line 140
    .line 141
    iput-boolean v0, v6, LR3/I;->B:Z

    .line 142
    .line 143
    :cond_a
    iget-object v2, p0, LL3/m;->B0:LL3/g;

    .line 144
    .line 145
    if-eqz v2, :cond_b

    .line 146
    .line 147
    iget v2, v2, LL3/g;->k:I

    .line 148
    .line 149
    int-to-long v7, v2

    .line 150
    iput-wide v7, v6, LR3/I;->E:J

    .line 151
    .line 152
    :cond_b
    iput-object p0, v6, LR3/I;->f:Ljava/lang/Object;

    .line 153
    .line 154
    iget-object v2, p0, LL3/m;->Z:[I

    .line 155
    .line 156
    add-int/lit8 v7, v1, 0x1

    .line 157
    .line 158
    invoke-static {v2, v7}, Ljava/util/Arrays;->copyOf([II)[I

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    iput-object v2, p0, LL3/m;->Z:[I

    .line 163
    .line 164
    aput p1, v2, v1

    .line 165
    .line 166
    iget-object p1, p0, LL3/m;->Y:[LL3/m$b;

    .line 167
    .line 168
    sget v2, LC3/d0;->a:I

    .line 169
    .line 170
    array-length v2, p1

    .line 171
    add-int/2addr v2, v0

    .line 172
    invoke-static {p1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    array-length p1, p1

    .line 177
    aput-object v6, v0, p1

    .line 178
    .line 179
    check-cast v0, [LL3/m$b;

    .line 180
    .line 181
    iput-object v0, p0, LL3/m;->Y:[LL3/m$b;

    .line 182
    .line 183
    iget-object p1, p0, LL3/m;->r0:[Z

    .line 184
    .line 185
    invoke-static {p1, v7}, Ljava/util/Arrays;->copyOf([ZI)[Z

    .line 186
    .line 187
    .line 188
    move-result-object p1

    .line 189
    iput-object p1, p0, LL3/m;->r0:[Z

    .line 190
    .line 191
    aput-boolean v5, p1, v1

    .line 192
    .line 193
    iget-boolean p1, p0, LL3/m;->p0:Z

    .line 194
    .line 195
    or-int/2addr p1, v5

    .line 196
    iput-boolean p1, p0, LL3/m;->p0:Z

    .line 197
    .line 198
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 199
    .line 200
    .line 201
    move-result-object p1

    .line 202
    invoke-virtual {v3, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    invoke-virtual {v4, p2, v1}, Landroid/util/SparseIntArray;->append(II)V

    .line 206
    .line 207
    .line 208
    invoke-static {p2}, LL3/m;->s(I)I

    .line 209
    .line 210
    .line 211
    move-result p1

    .line 212
    iget v0, p0, LL3/m;->d0:I

    .line 213
    .line 214
    invoke-static {v0}, LL3/m;->s(I)I

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    if-le p1, v0, :cond_c

    .line 219
    .line 220
    iput v1, p0, LL3/m;->e0:I

    .line 221
    .line 222
    iput p2, p0, LL3/m;->d0:I

    .line 223
    .line 224
    :cond_c
    iget-object p1, p0, LL3/m;->q0:[Z

    .line 225
    .line 226
    invoke-static {p1, v7}, Ljava/util/Arrays;->copyOf([ZI)[Z

    .line 227
    .line 228
    .line 229
    move-result-object p1

    .line 230
    iput-object p1, p0, LL3/m;->q0:[Z

    .line 231
    .line 232
    :cond_d
    const/4 p1, 0x5

    .line 233
    if-ne p2, p1, :cond_f

    .line 234
    .line 235
    iget-object p1, p0, LL3/m;->c0:LL3/m$a;

    .line 236
    .line 237
    if-nez p1, :cond_e

    .line 238
    .line 239
    new-instance p1, LL3/m$a;

    .line 240
    .line 241
    iget p2, p0, LL3/m;->y:I

    .line 242
    .line 243
    invoke-direct {p1, v6, p2}, LL3/m$a;-><init>(LZ3/M;I)V

    .line 244
    .line 245
    .line 246
    iput-object p1, p0, LL3/m;->c0:LL3/m$a;

    .line 247
    .line 248
    :cond_e
    iget-object p0, p0, LL3/m;->c0:LL3/m$a;

    .line 249
    .line 250
    return-object p0

    .line 251
    :cond_f
    return-object v6
.end method

.method public final u()V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-boolean v1, v0, LL3/m;->k0:Z

    .line 4
    .line 5
    if-nez v1, :cond_1d

    .line 6
    .line 7
    iget-object v1, v0, LL3/m;->n0:[I

    .line 8
    .line 9
    if-nez v1, :cond_1d

    .line 10
    .line 11
    iget-boolean v1, v0, LL3/m;->f0:Z

    .line 12
    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    goto/16 :goto_12

    .line 16
    .line 17
    :cond_0
    iget-object v1, v0, LL3/m;->Y:[LL3/m$b;

    .line 18
    .line 19
    array-length v2, v1

    .line 20
    const/4 v3, 0x0

    .line 21
    move v4, v3

    .line 22
    :goto_0
    if-ge v4, v2, :cond_2

    .line 23
    .line 24
    aget-object v5, v1, v4

    .line 25
    .line 26
    invoke-virtual {v5}, LR3/I;->s()Lz3/r;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    if-nez v5, :cond_1

    .line 31
    .line 32
    goto/16 :goto_12

    .line 33
    .line 34
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    iget-object v1, v0, LL3/m;->l0:LR3/T;

    .line 38
    .line 39
    const/4 v2, 0x3

    .line 40
    const/4 v4, -0x1

    .line 41
    if-eqz v1, :cond_c

    .line 42
    .line 43
    iget v1, v1, LR3/T;->a:I

    .line 44
    .line 45
    new-array v5, v1, [I

    .line 46
    .line 47
    iput-object v5, v0, LL3/m;->n0:[I

    .line 48
    .line 49
    invoke-static {v5, v4}, Ljava/util/Arrays;->fill([II)V

    .line 50
    .line 51
    .line 52
    move v4, v3

    .line 53
    :goto_1
    if-ge v4, v1, :cond_b

    .line 54
    .line 55
    move v5, v3

    .line 56
    :goto_2
    iget-object v6, v0, LL3/m;->Y:[LL3/m$b;

    .line 57
    .line 58
    array-length v7, v6

    .line 59
    if-ge v5, v7, :cond_a

    .line 60
    .line 61
    aget-object v6, v6, v5

    .line 62
    .line 63
    invoke-virtual {v6}, LR3/I;->s()Lz3/r;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    iget-object v7, v0, LL3/m;->l0:LR3/T;

    .line 71
    .line 72
    invoke-virtual {v7, v4}, LR3/T;->a(I)Lz3/N;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    iget-object v7, v7, Lz3/N;->d:[Lz3/r;

    .line 77
    .line 78
    aget-object v7, v7, v3

    .line 79
    .line 80
    iget-object v8, v7, Lz3/r;->o:Ljava/lang/String;

    .line 81
    .line 82
    iget-object v9, v6, Lz3/r;->o:Ljava/lang/String;

    .line 83
    .line 84
    invoke-static {v9}, Lz3/A;->h(Ljava/lang/String;)I

    .line 85
    .line 86
    .line 87
    move-result v10

    .line 88
    if-eq v10, v2, :cond_3

    .line 89
    .line 90
    invoke-static {v8}, Lz3/A;->h(Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    if-ne v10, v6, :cond_9

    .line 95
    .line 96
    goto :goto_4

    .line 97
    :cond_3
    invoke-static {v9, v8}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v10

    .line 101
    const-string v11, "application/cea-608"

    .line 102
    .line 103
    const-string v12, "application/x-mp4-cea-608"

    .line 104
    .line 105
    if-eqz v10, :cond_4

    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_4
    invoke-virtual {v12, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v10

    .line 112
    if-nez v10, :cond_5

    .line 113
    .line 114
    invoke-virtual {v11, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v10

    .line 118
    if-eqz v10, :cond_9

    .line 119
    .line 120
    :cond_5
    invoke-virtual {v12, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v10

    .line 124
    if-nez v10, :cond_6

    .line 125
    .line 126
    invoke-virtual {v11, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 127
    .line 128
    .line 129
    move-result v8

    .line 130
    if-eqz v8, :cond_9

    .line 131
    .line 132
    :cond_6
    :goto_3
    invoke-virtual {v11, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    move-result v8

    .line 136
    if-nez v8, :cond_7

    .line 137
    .line 138
    invoke-virtual {v12, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result v8

    .line 142
    if-nez v8, :cond_7

    .line 143
    .line 144
    const-string v8, "application/cea-708"

    .line 145
    .line 146
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v8

    .line 150
    if-eqz v8, :cond_8

    .line 151
    .line 152
    :cond_7
    iget v6, v6, Lz3/r;->L:I

    .line 153
    .line 154
    iget v7, v7, Lz3/r;->L:I

    .line 155
    .line 156
    if-ne v6, v7, :cond_9

    .line 157
    .line 158
    :cond_8
    :goto_4
    iget-object v6, v0, LL3/m;->n0:[I

    .line 159
    .line 160
    aput v5, v6, v4

    .line 161
    .line 162
    goto :goto_5

    .line 163
    :cond_9
    add-int/lit8 v5, v5, 0x1

    .line 164
    .line 165
    goto :goto_2

    .line 166
    :cond_a
    :goto_5
    add-int/lit8 v4, v4, 0x1

    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_b
    iget-object v0, v0, LL3/m;->V:Ljava/util/ArrayList;

    .line 170
    .line 171
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    if-eqz v1, :cond_1d

    .line 180
    .line 181
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    check-cast v1, LL3/j;

    .line 186
    .line 187
    invoke-virtual {v1}, LL3/j;->b()V

    .line 188
    .line 189
    .line 190
    goto :goto_6

    .line 191
    :cond_c
    iget-object v1, v0, LL3/m;->Y:[LL3/m$b;

    .line 192
    .line 193
    array-length v1, v1

    .line 194
    const/4 v5, -0x2

    .line 195
    move v6, v3

    .line 196
    move v8, v4

    .line 197
    move v7, v5

    .line 198
    :goto_7
    const/4 v9, 0x1

    .line 199
    const/4 v10, 0x2

    .line 200
    if-ge v6, v1, :cond_12

    .line 201
    .line 202
    iget-object v11, v0, LL3/m;->Y:[LL3/m$b;

    .line 203
    .line 204
    aget-object v11, v11, v6

    .line 205
    .line 206
    invoke-virtual {v11}, LR3/I;->s()Lz3/r;

    .line 207
    .line 208
    .line 209
    move-result-object v11

    .line 210
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 211
    .line 212
    .line 213
    iget-object v11, v11, Lz3/r;->o:Ljava/lang/String;

    .line 214
    .line 215
    invoke-static {v11}, Lz3/A;->m(Ljava/lang/String;)Z

    .line 216
    .line 217
    .line 218
    move-result v12

    .line 219
    if-eqz v12, :cond_d

    .line 220
    .line 221
    move v9, v10

    .line 222
    goto :goto_8

    .line 223
    :cond_d
    invoke-static {v11}, Lz3/A;->i(Ljava/lang/String;)Z

    .line 224
    .line 225
    .line 226
    move-result v10

    .line 227
    if-eqz v10, :cond_e

    .line 228
    .line 229
    goto :goto_8

    .line 230
    :cond_e
    invoke-static {v11}, Lz3/A;->l(Ljava/lang/String;)Z

    .line 231
    .line 232
    .line 233
    move-result v9

    .line 234
    if-eqz v9, :cond_f

    .line 235
    .line 236
    move v9, v2

    .line 237
    goto :goto_8

    .line 238
    :cond_f
    move v9, v5

    .line 239
    :goto_8
    invoke-static {v9}, LL3/m;->s(I)I

    .line 240
    .line 241
    .line 242
    move-result v10

    .line 243
    invoke-static {v7}, LL3/m;->s(I)I

    .line 244
    .line 245
    .line 246
    move-result v11

    .line 247
    if-le v10, v11, :cond_10

    .line 248
    .line 249
    move v8, v6

    .line 250
    move v7, v9

    .line 251
    goto :goto_9

    .line 252
    :cond_10
    if-ne v9, v7, :cond_11

    .line 253
    .line 254
    if-eq v8, v4, :cond_11

    .line 255
    .line 256
    move v8, v4

    .line 257
    :cond_11
    :goto_9
    add-int/lit8 v6, v6, 0x1

    .line 258
    .line 259
    goto :goto_7

    .line 260
    :cond_12
    iget-object v2, v0, LL3/m;->d:LL3/f;

    .line 261
    .line 262
    iget-object v2, v2, LL3/f;->h:Lz3/N;

    .line 263
    .line 264
    iget v5, v2, Lz3/N;->a:I

    .line 265
    .line 266
    iput v4, v0, LL3/m;->o0:I

    .line 267
    .line 268
    new-array v4, v1, [I

    .line 269
    .line 270
    iput-object v4, v0, LL3/m;->n0:[I

    .line 271
    .line 272
    move v4, v3

    .line 273
    :goto_a
    if-ge v4, v1, :cond_13

    .line 274
    .line 275
    iget-object v6, v0, LL3/m;->n0:[I

    .line 276
    .line 277
    aput v4, v6, v4

    .line 278
    .line 279
    add-int/lit8 v4, v4, 0x1

    .line 280
    .line 281
    goto :goto_a

    .line 282
    :cond_13
    new-array v4, v1, [Lz3/N;

    .line 283
    .line 284
    move v6, v3

    .line 285
    :goto_b
    if-ge v6, v1, :cond_1b

    .line 286
    .line 287
    iget-object v11, v0, LL3/m;->Y:[LL3/m$b;

    .line 288
    .line 289
    aget-object v11, v11, v6

    .line 290
    .line 291
    invoke-virtual {v11}, LR3/I;->s()Lz3/r;

    .line 292
    .line 293
    .line 294
    move-result-object v11

    .line 295
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 296
    .line 297
    .line 298
    iget-object v12, v0, LL3/m;->f:Lz3/r;

    .line 299
    .line 300
    iget-object v13, v0, LL3/m;->a:Ljava/lang/String;

    .line 301
    .line 302
    if-ne v6, v8, :cond_17

    .line 303
    .line 304
    new-array v14, v5, [Lz3/r;

    .line 305
    .line 306
    move v15, v3

    .line 307
    :goto_c
    if-ge v15, v5, :cond_16

    .line 308
    .line 309
    iget-object v3, v2, Lz3/N;->d:[Lz3/r;

    .line 310
    .line 311
    aget-object v3, v3, v15

    .line 312
    .line 313
    if-ne v7, v9, :cond_14

    .line 314
    .line 315
    if-eqz v12, :cond_14

    .line 316
    .line 317
    invoke-virtual {v3, v12}, Lz3/r;->d(Lz3/r;)Lz3/r;

    .line 318
    .line 319
    .line 320
    move-result-object v3

    .line 321
    :cond_14
    if-ne v5, v9, :cond_15

    .line 322
    .line 323
    invoke-virtual {v11, v3}, Lz3/r;->d(Lz3/r;)Lz3/r;

    .line 324
    .line 325
    .line 326
    move-result-object v3

    .line 327
    goto :goto_d

    .line 328
    :cond_15
    invoke-static {v3, v11, v9}, LL3/m;->p(Lz3/r;Lz3/r;Z)Lz3/r;

    .line 329
    .line 330
    .line 331
    move-result-object v3

    .line 332
    :goto_d
    aput-object v3, v14, v15

    .line 333
    .line 334
    add-int/lit8 v15, v15, 0x1

    .line 335
    .line 336
    const/4 v3, 0x0

    .line 337
    goto :goto_c

    .line 338
    :cond_16
    new-instance v3, Lz3/N;

    .line 339
    .line 340
    invoke-direct {v3, v13, v14}, Lz3/N;-><init>(Ljava/lang/String;[Lz3/r;)V

    .line 341
    .line 342
    .line 343
    aput-object v3, v4, v6

    .line 344
    .line 345
    iput v6, v0, LL3/m;->o0:I

    .line 346
    .line 347
    const/4 v14, 0x0

    .line 348
    goto :goto_10

    .line 349
    :cond_17
    iget-object v3, v11, Lz3/r;->o:Ljava/lang/String;

    .line 350
    .line 351
    if-ne v7, v10, :cond_18

    .line 352
    .line 353
    invoke-static {v3}, Lz3/A;->i(Ljava/lang/String;)Z

    .line 354
    .line 355
    .line 356
    move-result v14

    .line 357
    if-eqz v14, :cond_18

    .line 358
    .line 359
    goto :goto_e

    .line 360
    :cond_18
    const/4 v12, 0x0

    .line 361
    if-ne v7, v10, :cond_19

    .line 362
    .line 363
    invoke-static {v3}, Lz3/A;->l(Ljava/lang/String;)Z

    .line 364
    .line 365
    .line 366
    move-result v3

    .line 367
    if-eqz v3, :cond_19

    .line 368
    .line 369
    iget-object v3, v0, LL3/m;->g:Ljava/util/List;

    .line 370
    .line 371
    if-eqz v3, :cond_19

    .line 372
    .line 373
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 374
    .line 375
    .line 376
    move-result v14

    .line 377
    if-ne v14, v9, :cond_19

    .line 378
    .line 379
    const/4 v14, 0x0

    .line 380
    invoke-interface {v3, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object v3

    .line 384
    move-object v12, v3

    .line 385
    check-cast v12, Lz3/r;

    .line 386
    .line 387
    :cond_19
    :goto_e
    const-string v3, ":muxed:"

    .line 388
    .line 389
    invoke-static {v13, v3}, LA/e;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 390
    .line 391
    .line 392
    move-result-object v3

    .line 393
    if-ge v6, v8, :cond_1a

    .line 394
    .line 395
    move v14, v6

    .line 396
    goto :goto_f

    .line 397
    :cond_1a
    add-int/lit8 v14, v6, -0x1

    .line 398
    .line 399
    :goto_f
    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 400
    .line 401
    .line 402
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v3

    .line 406
    const/4 v14, 0x0

    .line 407
    invoke-static {v12, v11, v14}, LL3/m;->p(Lz3/r;Lz3/r;Z)Lz3/r;

    .line 408
    .line 409
    .line 410
    move-result-object v11

    .line 411
    invoke-virtual {v11}, Lz3/r;->a()Lz3/r$a;

    .line 412
    .line 413
    .line 414
    move-result-object v11

    .line 415
    iput-object v13, v11, Lz3/r$a;->l:Ljava/lang/String;

    .line 416
    .line 417
    new-instance v12, Lz3/r;

    .line 418
    .line 419
    invoke-direct {v12, v11}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 420
    .line 421
    .line 422
    new-instance v11, Lz3/N;

    .line 423
    .line 424
    filled-new-array {v12}, [Lz3/r;

    .line 425
    .line 426
    .line 427
    move-result-object v12

    .line 428
    invoke-direct {v11, v3, v12}, Lz3/N;-><init>(Ljava/lang/String;[Lz3/r;)V

    .line 429
    .line 430
    .line 431
    aput-object v11, v4, v6

    .line 432
    .line 433
    :goto_10
    add-int/lit8 v6, v6, 0x1

    .line 434
    .line 435
    move v3, v14

    .line 436
    goto/16 :goto_b

    .line 437
    .line 438
    :cond_1b
    move v14, v3

    .line 439
    invoke-virtual {v0, v4}, LL3/m;->o([Lz3/N;)LR3/T;

    .line 440
    .line 441
    .line 442
    move-result-object v1

    .line 443
    iput-object v1, v0, LL3/m;->l0:LR3/T;

    .line 444
    .line 445
    iget-object v1, v0, LL3/m;->m0:Ljava/util/Set;

    .line 446
    .line 447
    if-nez v1, :cond_1c

    .line 448
    .line 449
    move v3, v9

    .line 450
    goto :goto_11

    .line 451
    :cond_1c
    move v3, v14

    .line 452
    :goto_11
    invoke-static {v3}, LF3/m;->y(Z)V

    .line 453
    .line 454
    .line 455
    sget-object v1, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 456
    .line 457
    iput-object v1, v0, LL3/m;->m0:Ljava/util/Set;

    .line 458
    .line 459
    iput-boolean v9, v0, LL3/m;->g0:Z

    .line 460
    .line 461
    iget-object v0, v0, LL3/m;->c:LL3/i$a;

    .line 462
    .line 463
    invoke-virtual {v0}, LL3/i$a;->a()V

    .line 464
    .line 465
    .line 466
    :cond_1d
    :goto_12
    return-void
.end method

.method public final v()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LL3/m;->l:LV3/j;

    .line 2
    .line 3
    iget-object v1, v0, LV3/j;->c:Ljava/io/IOException;

    .line 4
    .line 5
    if-nez v1, :cond_4

    .line 6
    .line 7
    iget-object v0, v0, LV3/j;->b:LV3/j$c;

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    iget-object v1, v0, LV3/j$c;->e:Ljava/io/IOException;

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    iget v2, v0, LV3/j$c;->f:I

    .line 16
    .line 17
    iget v0, v0, LV3/j$c;->a:I

    .line 18
    .line 19
    if-gt v2, v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    throw v1

    .line 23
    :cond_1
    :goto_0
    iget-object p0, p0, LL3/m;->d:LL3/f;

    .line 24
    .line 25
    iget-object v0, p0, LL3/f;->n:LR3/b;

    .line 26
    .line 27
    if-nez v0, :cond_3

    .line 28
    .line 29
    iget-object v0, p0, LL3/f;->o:Landroid/net/Uri;

    .line 30
    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    iget-object v1, p0, LL3/f;->p:Landroid/net/Uri;

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    iget-object v0, p0, LL3/f;->g:LM3/b;

    .line 42
    .line 43
    iget-object p0, p0, LL3/f;->o:Landroid/net/Uri;

    .line 44
    .line 45
    invoke-virtual {v0, p0}, LM3/b;->p(Landroid/net/Uri;)V

    .line 46
    .line 47
    .line 48
    :cond_2
    return-void

    .line 49
    :cond_3
    throw v0

    .line 50
    :cond_4
    throw v1
.end method

.method public final varargs w([Lz3/N;[I)V
    .locals 5

    .line 1
    invoke-virtual {p0, p1}, LL3/m;->o([Lz3/N;)LR3/T;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iput-object p1, p0, LL3/m;->l0:LR3/T;

    .line 6
    .line 7
    new-instance p1, Ljava/util/HashSet;

    .line 8
    .line 9
    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, LL3/m;->m0:Ljava/util/Set;

    .line 13
    .line 14
    array-length p1, p2

    .line 15
    const/4 v0, 0x0

    .line 16
    move v1, v0

    .line 17
    :goto_0
    if-ge v1, p1, :cond_0

    .line 18
    .line 19
    aget v2, p2, v1

    .line 20
    .line 21
    iget-object v3, p0, LL3/m;->m0:Ljava/util/Set;

    .line 22
    .line 23
    iget-object v4, p0, LL3/m;->l0:LR3/T;

    .line 24
    .line 25
    invoke-virtual {v4, v2}, LR3/T;->a(I)Lz3/N;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v3, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    add-int/lit8 v1, v1, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iput v0, p0, LL3/m;->o0:I

    .line 36
    .line 37
    iget-object p1, p0, LL3/m;->U:Landroid/os/Handler;

    .line 38
    .line 39
    iget-object p2, p0, LL3/m;->c:LL3/i$a;

    .line 40
    .line 41
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    new-instance v0, LL3/l;

    .line 45
    .line 46
    invoke-direct {v0, p2}, LL3/l;-><init>(LL3/i$a;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 50
    .line 51
    .line 52
    const/4 p1, 0x1

    .line 53
    iput-boolean p1, p0, LL3/m;->g0:Z

    .line 54
    .line 55
    return-void
.end method

.method public final x()V
    .locals 6

    .line 1
    iget-object v0, p0, LL3/m;->Y:[LL3/m$b;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v3, v1, :cond_0

    .line 7
    .line 8
    aget-object v4, v0, v3

    .line 9
    .line 10
    iget-boolean v5, p0, LL3/m;->u0:Z

    .line 11
    .line 12
    invoke-virtual {v4, v5}, LR3/I;->y(Z)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 v3, v3, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iput-boolean v2, p0, LL3/m;->u0:Z

    .line 19
    .line 20
    return-void
.end method

.method public final y(JZ)Z
    .locals 11

    .line 1
    iput-wide p1, p0, LL3/m;->s0:J

    .line 2
    .line 3
    invoke-virtual {p0}, LL3/m;->t()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iput-wide p1, p0, LL3/m;->t0:J

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    iget-object v0, p0, LL3/m;->d:LL3/f;

    .line 14
    .line 15
    iget-boolean v0, v0, LL3/f;->q:Z

    .line 16
    .line 17
    iget-object v2, p0, LL3/m;->L:Ljava/util/ArrayList;

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v4, 0x0

    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    move v0, v4

    .line 24
    :goto_0
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    if-ge v0, v5, :cond_2

    .line 29
    .line 30
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    check-cast v5, LL3/g;

    .line 35
    .line 36
    iget-wide v6, v5, LS3/b;->g:J

    .line 37
    .line 38
    cmp-long v6, v6, p1

    .line 39
    .line 40
    if-nez v6, :cond_1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    move-object v5, v3

    .line 47
    :goto_1
    iget-boolean v0, p0, LL3/m;->f0:Z

    .line 48
    .line 49
    if-eqz v0, :cond_9

    .line 50
    .line 51
    if-nez p3, :cond_9

    .line 52
    .line 53
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 54
    .line 55
    .line 56
    move-result p3

    .line 57
    if-nez p3, :cond_9

    .line 58
    .line 59
    iget-object p3, p0, LL3/m;->Y:[LL3/m$b;

    .line 60
    .line 61
    array-length p3, p3

    .line 62
    move v0, v4

    .line 63
    :goto_2
    if-ge v0, p3, :cond_8

    .line 64
    .line 65
    iget-object v6, p0, LL3/m;->Y:[LL3/m$b;

    .line 66
    .line 67
    aget-object v6, v6, v0

    .line 68
    .line 69
    if-eqz v5, :cond_3

    .line 70
    .line 71
    invoke-virtual {v5, v0}, LL3/g;->b(I)I

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    invoke-virtual {v6, v7}, LR3/I;->z(I)Z

    .line 76
    .line 77
    .line 78
    move-result v6

    .line 79
    goto :goto_5

    .line 80
    :cond_3
    invoke-virtual {p0}, LL3/m;->getNextLoadPositionUs()J

    .line 81
    .line 82
    .line 83
    move-result-wide v7

    .line 84
    const-wide/high16 v9, -0x8000000000000000L

    .line 85
    .line 86
    cmp-long v9, v7, v9

    .line 87
    .line 88
    if-eqz v9, :cond_5

    .line 89
    .line 90
    cmp-long v7, p1, v7

    .line 91
    .line 92
    if-gez v7, :cond_4

    .line 93
    .line 94
    goto :goto_3

    .line 95
    :cond_4
    move v7, v4

    .line 96
    goto :goto_4

    .line 97
    :cond_5
    :goto_3
    move v7, v1

    .line 98
    :goto_4
    invoke-virtual {v6, p1, p2, v7}, LR3/I;->A(JZ)Z

    .line 99
    .line 100
    .line 101
    move-result v6

    .line 102
    :goto_5
    if-nez v6, :cond_7

    .line 103
    .line 104
    iget-object v6, p0, LL3/m;->r0:[Z

    .line 105
    .line 106
    aget-boolean v6, v6, v0

    .line 107
    .line 108
    if-nez v6, :cond_6

    .line 109
    .line 110
    iget-boolean v6, p0, LL3/m;->p0:Z

    .line 111
    .line 112
    if-nez v6, :cond_7

    .line 113
    .line 114
    :cond_6
    move p3, v4

    .line 115
    goto :goto_6

    .line 116
    :cond_7
    add-int/lit8 v0, v0, 0x1

    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_8
    move p3, v1

    .line 120
    :goto_6
    if-eqz p3, :cond_9

    .line 121
    .line 122
    return v4

    .line 123
    :cond_9
    iput-wide p1, p0, LL3/m;->t0:J

    .line 124
    .line 125
    iput-boolean v4, p0, LL3/m;->w0:Z

    .line 126
    .line 127
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 128
    .line 129
    .line 130
    iget-object p1, p0, LL3/m;->l:LV3/j;

    .line 131
    .line 132
    invoke-virtual {p1}, LV3/j;->b()Z

    .line 133
    .line 134
    .line 135
    move-result p2

    .line 136
    if-eqz p2, :cond_b

    .line 137
    .line 138
    iget-boolean p2, p0, LL3/m;->f0:Z

    .line 139
    .line 140
    if-eqz p2, :cond_a

    .line 141
    .line 142
    iget-object p0, p0, LL3/m;->Y:[LL3/m$b;

    .line 143
    .line 144
    array-length p2, p0

    .line 145
    :goto_7
    if-ge v4, p2, :cond_a

    .line 146
    .line 147
    aget-object p3, p0, v4

    .line 148
    .line 149
    invoke-virtual {p3}, LR3/I;->j()V

    .line 150
    .line 151
    .line 152
    add-int/lit8 v4, v4, 0x1

    .line 153
    .line 154
    goto :goto_7

    .line 155
    :cond_a
    invoke-virtual {p1}, LV3/j;->a()V

    .line 156
    .line 157
    .line 158
    return v1

    .line 159
    :cond_b
    iput-object v3, p1, LV3/j;->c:Ljava/io/IOException;

    .line 160
    .line 161
    invoke-virtual {p0}, LL3/m;->x()V

    .line 162
    .line 163
    .line 164
    return v1
.end method
