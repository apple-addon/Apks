.class public final LL3/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LR3/u;
.implements LM3/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LL3/i$a;
    }
.end annotation


# static fields
.field public static final synthetic c0:I


# instance fields
.field public final H:Z

.field public final L:I

.field public final M:LJ3/R0;

.field public final Q:LL3/i$a;

.field public T:LR3/u$a;

.field public U:I

.field public V:LR3/T;

.field public W:[LL3/m;

.field public X:[LL3/m;

.field public Y:I

.field public Z:LR3/h;

.field public final a:LL3/d;

.field public final a0:J

.field public final b:LM3/b;

.field public b0:Z

.field public final c:LL3/c;

.field public final d:LF3/C;

.field public final e:Landroidx/media3/exoplayer/drm/k;

.field public final f:Landroidx/media3/exoplayer/drm/j$a;

.field public final g:LV3/h;

.field public final h:LR3/z$a;

.field public final j:LV3/b;

.field public final k:Ljava/util/IdentityHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/IdentityHashMap<",
            "LR3/J;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public final l:LL3/p;

.field public final x:Lcom/apple/android/music/library3/W;

.field public final y:Z


# direct methods
.method public constructor <init>(LL3/d;LM3/b;LL3/c;LF3/C;Landroidx/media3/exoplayer/drm/k;Landroidx/media3/exoplayer/drm/j$a;LV3/h;LR3/z$a;LV3/b;Lcom/apple/android/music/library3/W;ZZILJ3/R0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LL3/i;->a:LL3/d;

    .line 5
    .line 6
    iput-object p2, p0, LL3/i;->b:LM3/b;

    .line 7
    .line 8
    iput-object p3, p0, LL3/i;->c:LL3/c;

    .line 9
    .line 10
    iput-object p4, p0, LL3/i;->d:LF3/C;

    .line 11
    .line 12
    iput-object p5, p0, LL3/i;->e:Landroidx/media3/exoplayer/drm/k;

    .line 13
    .line 14
    iput-object p6, p0, LL3/i;->f:Landroidx/media3/exoplayer/drm/j$a;

    .line 15
    .line 16
    iput-object p7, p0, LL3/i;->g:LV3/h;

    .line 17
    .line 18
    iput-object p8, p0, LL3/i;->h:LR3/z$a;

    .line 19
    .line 20
    iput-object p9, p0, LL3/i;->j:LV3/b;

    .line 21
    .line 22
    iput-object p10, p0, LL3/i;->x:Lcom/apple/android/music/library3/W;

    .line 23
    .line 24
    iput-boolean p11, p0, LL3/i;->y:Z

    .line 25
    .line 26
    iput-boolean p12, p0, LL3/i;->H:Z

    .line 27
    .line 28
    iput p13, p0, LL3/i;->L:I

    .line 29
    .line 30
    iput-object p14, p0, LL3/i;->M:LJ3/R0;

    .line 31
    .line 32
    new-instance p1, LL3/i$a;

    .line 33
    .line 34
    invoke-direct {p1, p0}, LL3/i$a;-><init>(LL3/i;)V

    .line 35
    .line 36
    .line 37
    iput-object p1, p0, LL3/i;->Q:LL3/i$a;

    .line 38
    .line 39
    invoke-virtual {p10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    new-instance p1, LR3/h;

    .line 43
    .line 44
    sget-object p2, LUf/E;->b:LUf/E$b;

    .line 45
    .line 46
    sget-object p2, LUf/l0;->e:LUf/l0;

    .line 47
    .line 48
    invoke-direct {p1, p2, p2}, LR3/h;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 49
    .line 50
    .line 51
    iput-object p1, p0, LL3/i;->Z:LR3/h;

    .line 52
    .line 53
    new-instance p1, Ljava/util/IdentityHashMap;

    .line 54
    .line 55
    invoke-direct {p1}, Ljava/util/IdentityHashMap;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object p1, p0, LL3/i;->k:Ljava/util/IdentityHashMap;

    .line 59
    .line 60
    new-instance p1, LL3/p;

    .line 61
    .line 62
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 63
    .line 64
    .line 65
    new-instance p2, Landroid/util/SparseArray;

    .line 66
    .line 67
    invoke-direct {p2}, Landroid/util/SparseArray;-><init>()V

    .line 68
    .line 69
    .line 70
    iput-object p2, p1, LL3/p;->a:Ljava/lang/Object;

    .line 71
    .line 72
    iput-object p1, p0, LL3/i;->l:LL3/p;

    .line 73
    .line 74
    const/4 p1, 0x0

    .line 75
    new-array p2, p1, [LL3/m;

    .line 76
    .line 77
    iput-object p2, p0, LL3/i;->W:[LL3/m;

    .line 78
    .line 79
    new-array p1, p1, [LL3/m;

    .line 80
    .line 81
    iput-object p1, p0, LL3/i;->X:[LL3/m;

    .line 82
    .line 83
    const-wide/high16 p1, -0x8000000000000000L

    .line 84
    .line 85
    iput-wide p1, p0, LL3/i;->a0:J

    .line 86
    .line 87
    return-void
.end method

.method public static e(Lz3/r;Lz3/r;Z)Lz3/r;
    .locals 12

    .line 1
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 2
    .line 3
    sget-object v0, LUf/l0;->e:LUf/l0;

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object v0, p1, Lz3/r;->k:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v2, p1, Lz3/r;->l:Lz3/z;

    .line 11
    .line 12
    iget v3, p1, Lz3/r;->G:I

    .line 13
    .line 14
    iget v4, p1, Lz3/r;->e:I

    .line 15
    .line 16
    iget v5, p1, Lz3/r;->f:I

    .line 17
    .line 18
    iget-object v6, p1, Lz3/r;->d:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v7, p1, Lz3/r;->b:Ljava/lang/String;

    .line 21
    .line 22
    iget-object p1, p1, Lz3/r;->c:LUf/E;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object p1, p0, Lz3/r;->k:Ljava/lang/String;

    .line 26
    .line 27
    const/4 v2, 0x1

    .line 28
    invoke-static {p1, v2}, LC3/d0;->u(Ljava/lang/String;I)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object v2, p0, Lz3/r;->l:Lz3/z;

    .line 33
    .line 34
    if-eqz p2, :cond_1

    .line 35
    .line 36
    iget v3, p0, Lz3/r;->G:I

    .line 37
    .line 38
    iget v4, p0, Lz3/r;->e:I

    .line 39
    .line 40
    iget v5, p0, Lz3/r;->f:I

    .line 41
    .line 42
    iget-object v6, p0, Lz3/r;->d:Ljava/lang/String;

    .line 43
    .line 44
    iget-object v7, p0, Lz3/r;->b:Ljava/lang/String;

    .line 45
    .line 46
    iget-object v0, p0, Lz3/r;->c:LUf/E;

    .line 47
    .line 48
    move-object v11, v0

    .line 49
    move-object v0, p1

    .line 50
    move-object p1, v11

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    const/4 v4, 0x0

    .line 53
    const/4 v6, 0x0

    .line 54
    move-object v3, v0

    .line 55
    move-object v0, p1

    .line 56
    move-object p1, v3

    .line 57
    move v3, v1

    .line 58
    move v5, v4

    .line 59
    move-object v7, v6

    .line 60
    :goto_0
    invoke-static {v0}, Lz3/A;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v8

    .line 64
    if-eqz p2, :cond_2

    .line 65
    .line 66
    iget v9, p0, Lz3/r;->h:I

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_2
    move v9, v1

    .line 70
    :goto_1
    if-eqz p2, :cond_3

    .line 71
    .line 72
    iget v1, p0, Lz3/r;->i:I

    .line 73
    .line 74
    :cond_3
    new-instance p2, Lz3/r$a;

    .line 75
    .line 76
    invoke-direct {p2}, Lz3/r$a;-><init>()V

    .line 77
    .line 78
    .line 79
    iget-object v10, p0, Lz3/r;->a:Ljava/lang/String;

    .line 80
    .line 81
    iput-object v10, p2, Lz3/r$a;->a:Ljava/lang/String;

    .line 82
    .line 83
    iput-object v7, p2, Lz3/r$a;->b:Ljava/lang/String;

    .line 84
    .line 85
    invoke-static {p1}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    iput-object p1, p2, Lz3/r$a;->c:LUf/E;

    .line 90
    .line 91
    iget-object p0, p0, Lz3/r;->n:Ljava/lang/String;

    .line 92
    .line 93
    invoke-static {p0}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    iput-object p0, p2, Lz3/r$a;->m:Ljava/lang/String;

    .line 98
    .line 99
    invoke-static {v8}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    iput-object p0, p2, Lz3/r$a;->n:Ljava/lang/String;

    .line 104
    .line 105
    iput-object v0, p2, Lz3/r$a;->j:Ljava/lang/String;

    .line 106
    .line 107
    iput-object v2, p2, Lz3/r$a;->k:Lz3/z;

    .line 108
    .line 109
    iput v9, p2, Lz3/r$a;->h:I

    .line 110
    .line 111
    iput v1, p2, Lz3/r$a;->i:I

    .line 112
    .line 113
    iput v3, p2, Lz3/r$a;->F:I

    .line 114
    .line 115
    iput v4, p2, Lz3/r$a;->e:I

    .line 116
    .line 117
    iput v5, p2, Lz3/r$a;->f:I

    .line 118
    .line 119
    iput-object v6, p2, Lz3/r$a;->d:Ljava/lang/String;

    .line 120
    .line 121
    new-instance p0, Lz3/r;

    .line 122
    .line 123
    invoke-direct {p0, p2}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 124
    .line 125
    .line 126
    return-object p0
.end method


# virtual methods
.method public final a(Landroidx/media3/exoplayer/f;)Z
    .locals 6

    .line 1
    iget-object v0, p0, LL3/i;->V:LR3/T;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-object p0, p0, LL3/i;->W:[LL3/m;

    .line 6
    .line 7
    array-length p1, p0

    .line 8
    const/4 v0, 0x0

    .line 9
    move v1, v0

    .line 10
    :goto_0
    if-ge v1, p1, :cond_1

    .line 11
    .line 12
    aget-object v2, p0, v1

    .line 13
    .line 14
    iget-boolean v3, v2, LL3/m;->g0:Z

    .line 15
    .line 16
    if-nez v3, :cond_0

    .line 17
    .line 18
    new-instance v3, Landroidx/media3/exoplayer/f$a;

    .line 19
    .line 20
    invoke-direct {v3}, Landroidx/media3/exoplayer/f$a;-><init>()V

    .line 21
    .line 22
    .line 23
    iget-wide v4, v2, LL3/m;->s0:J

    .line 24
    .line 25
    iput-wide v4, v3, Landroidx/media3/exoplayer/f$a;->a:J

    .line 26
    .line 27
    new-instance v4, Landroidx/media3/exoplayer/f;

    .line 28
    .line 29
    invoke-direct {v4, v3}, Landroidx/media3/exoplayer/f;-><init>(Landroidx/media3/exoplayer/f$a;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v2, v4}, LL3/m;->a(Landroidx/media3/exoplayer/f;)Z

    .line 33
    .line 34
    .line 35
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    return v0

    .line 39
    :cond_2
    iget-object p0, p0, LL3/i;->Z:LR3/h;

    .line 40
    .line 41
    invoke-virtual {p0, p1}, LR3/h;->a(Landroidx/media3/exoplayer/f;)Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    return p0
.end method

.method public final b(Landroid/net/Uri;LV3/i$c;Z)Z
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, LL3/i;->W:[LL3/m;

    .line 6
    .line 7
    array-length v3, v2

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v6, 0x0

    .line 10
    :goto_0
    if-ge v5, v3, :cond_b

    .line 11
    .line 12
    aget-object v7, v2, v5

    .line 13
    .line 14
    iget-object v8, v7, LL3/m;->d:LL3/f;

    .line 15
    .line 16
    iget-object v9, v8, LL3/f;->e:[LM3/m;

    .line 17
    .line 18
    array-length v10, v9

    .line 19
    const/4 v11, 0x0

    .line 20
    :goto_1
    if-ge v11, v10, :cond_a

    .line 21
    .line 22
    aget-object v12, v9, v11

    .line 23
    .line 24
    iget-object v13, v8, LL3/f;->g:LM3/b;

    .line 25
    .line 26
    invoke-virtual {v13, v1}, LM3/b;->h(Landroid/net/Uri;)LM3/m;

    .line 27
    .line 28
    .line 29
    move-result-object v14

    .line 30
    invoke-virtual {v12, v14}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v12

    .line 34
    if-eqz v12, :cond_9

    .line 35
    .line 36
    if-nez p3, :cond_0

    .line 37
    .line 38
    invoke-virtual {v8, v1}, LL3/f;->a(Landroid/net/Uri;)LV3/i$a;

    .line 39
    .line 40
    .line 41
    move-result-object v9

    .line 42
    iget-object v7, v7, LL3/m;->k:LV3/h;

    .line 43
    .line 44
    move-object/from16 v12, p2

    .line 45
    .line 46
    invoke-virtual {v7, v9, v12}, LV3/h;->b(LV3/i$a;LV3/i$c;)LV3/i$b;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    goto :goto_2

    .line 51
    :cond_0
    move-object/from16 v12, p2

    .line 52
    .line 53
    const/4 v7, 0x0

    .line 54
    :goto_2
    iput-object v1, v8, LL3/f;->o:Landroid/net/Uri;

    .line 55
    .line 56
    if-nez v7, :cond_1

    .line 57
    .line 58
    goto :goto_5

    .line 59
    :cond_1
    const/4 v9, 0x1

    .line 60
    iget v10, v7, LV3/i$b;->a:I

    .line 61
    .line 62
    iget-wide v14, v7, LV3/i$b;->b:J

    .line 63
    .line 64
    if-eq v10, v9, :cond_8

    .line 65
    .line 66
    const/4 v7, 0x2

    .line 67
    if-ne v10, v7, :cond_7

    .line 68
    .line 69
    const/4 v7, 0x0

    .line 70
    :goto_3
    iget-object v10, v8, LL3/f;->e:[LM3/m;

    .line 71
    .line 72
    array-length v11, v10

    .line 73
    const/4 v4, -0x1

    .line 74
    if-ge v7, v11, :cond_3

    .line 75
    .line 76
    aget-object v10, v10, v7

    .line 77
    .line 78
    invoke-virtual {v13, v1}, LM3/b;->h(Landroid/net/Uri;)LM3/m;

    .line 79
    .line 80
    .line 81
    move-result-object v11

    .line 82
    invoke-virtual {v10, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v10

    .line 86
    if-eqz v10, :cond_2

    .line 87
    .line 88
    goto :goto_4

    .line 89
    :cond_2
    add-int/lit8 v7, v7, 0x1

    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_3
    move v7, v4

    .line 93
    :goto_4
    if-ne v7, v4, :cond_4

    .line 94
    .line 95
    goto :goto_5

    .line 96
    :cond_4
    iget-object v10, v8, LL3/f;->r:LU3/q;

    .line 97
    .line 98
    invoke-interface {v10, v7}, LU3/u;->indexOf(I)I

    .line 99
    .line 100
    .line 101
    move-result v7

    .line 102
    if-ne v7, v4, :cond_5

    .line 103
    .line 104
    goto :goto_5

    .line 105
    :cond_5
    iget-object v4, v8, LL3/f;->r:LU3/q;

    .line 106
    .line 107
    invoke-interface {v4, v7, v14, v15}, LU3/q;->c(IJ)Z

    .line 108
    .line 109
    .line 110
    move-result v4

    .line 111
    if-eqz v4, :cond_6

    .line 112
    .line 113
    invoke-virtual {v13, v1, v14, v15}, LM3/b;->d(Landroid/net/Uri;J)Z

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    if-eqz v4, :cond_6

    .line 118
    .line 119
    goto :goto_6

    .line 120
    :cond_6
    :goto_5
    const/4 v9, 0x0

    .line 121
    goto :goto_6

    .line 122
    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 123
    .line 124
    const-string v1, "Invalid fallback selection type: "

    .line 125
    .line 126
    invoke-static {v10, v1}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    throw v0

    .line 134
    :cond_8
    invoke-virtual {v13, v1, v14, v15}, LM3/b;->d(Landroid/net/Uri;J)Z

    .line 135
    .line 136
    .line 137
    move-result v9

    .line 138
    goto :goto_6

    .line 139
    :cond_9
    move-object/from16 v12, p2

    .line 140
    .line 141
    add-int/lit8 v11, v11, 0x1

    .line 142
    .line 143
    goto :goto_1

    .line 144
    :cond_a
    move-object/from16 v12, p2

    .line 145
    .line 146
    goto :goto_5

    .line 147
    :goto_6
    or-int/2addr v6, v9

    .line 148
    add-int/lit8 v5, v5, 0x1

    .line 149
    .line 150
    goto/16 :goto_0

    .line 151
    .line 152
    :cond_b
    iget-object v1, v0, LL3/i;->T:LR3/u$a;

    .line 153
    .line 154
    invoke-interface {v1, v0}, LR3/K$a;->c(LR3/K;)V

    .line 155
    .line 156
    .line 157
    return v6
.end method

.method public final c(Ljava/lang/String;I[LM3/m;[Lz3/r;Lz3/r;Ljava/util/List;Ljava/util/Map;J)LL3/m;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I[",
            "LM3/m;",
            "[",
            "Lz3/r;",
            "Lz3/r;",
            "Ljava/util/List<",
            "Lz3/r;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lz3/p;",
            ">;J)",
            "LL3/m;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v4, p3

    .line 4
    .line 5
    array-length v1, v4

    .line 6
    move-object/from16 v5, p4

    .line 7
    .line 8
    array-length v1, v5

    .line 9
    if-eqz p6, :cond_0

    .line 10
    .line 11
    invoke-interface/range {p6 .. p6}, Ljava/util/List;->size()I

    .line 12
    .line 13
    .line 14
    :cond_0
    new-instance v6, LL3/f;

    .line 15
    .line 16
    iget-object v7, v0, LL3/i;->d:LF3/C;

    .line 17
    .line 18
    iget-object v8, v0, LL3/i;->l:LL3/p;

    .line 19
    .line 20
    iget-object v2, v0, LL3/i;->a:LL3/d;

    .line 21
    .line 22
    iget-object v3, v0, LL3/i;->b:LM3/b;

    .line 23
    .line 24
    move-object v1, v6

    .line 25
    iget-object v6, v0, LL3/i;->c:LL3/c;

    .line 26
    .line 27
    iget-object v10, v0, LL3/i;->M:LJ3/R0;

    .line 28
    .line 29
    move-object/from16 v9, p6

    .line 30
    .line 31
    invoke-direct/range {v1 .. v10}, LL3/f;-><init>(LL3/d;LM3/b;[LM3/m;[Lz3/r;LL3/c;LF3/C;LL3/p;Ljava/util/List;LJ3/R0;)V

    .line 32
    .line 33
    .line 34
    new-instance v2, LL3/m;

    .line 35
    .line 36
    iget-object v5, v0, LL3/i;->Q:LL3/i$a;

    .line 37
    .line 38
    iget-object v14, v0, LL3/i;->f:Landroidx/media3/exoplayer/drm/j$a;

    .line 39
    .line 40
    iget-object v3, v0, LL3/i;->h:LR3/z$a;

    .line 41
    .line 42
    iget v4, v0, LL3/i;->L:I

    .line 43
    .line 44
    iget-object v8, v0, LL3/i;->j:LV3/b;

    .line 45
    .line 46
    iget-object v13, v0, LL3/i;->e:Landroidx/media3/exoplayer/drm/k;

    .line 47
    .line 48
    iget-object v15, v0, LL3/i;->g:LV3/h;

    .line 49
    .line 50
    const/16 v18, 0x0

    .line 51
    .line 52
    move-object/from16 v11, p5

    .line 53
    .line 54
    move-object/from16 v12, p6

    .line 55
    .line 56
    move-object/from16 v7, p7

    .line 57
    .line 58
    move-wide/from16 v9, p8

    .line 59
    .line 60
    move-object v6, v1

    .line 61
    move-object/from16 v16, v3

    .line 62
    .line 63
    move/from16 v17, v4

    .line 64
    .line 65
    move-object/from16 v3, p1

    .line 66
    .line 67
    move/from16 v4, p2

    .line 68
    .line 69
    invoke-direct/range {v2 .. v18}, LL3/m;-><init>(Ljava/lang/String;ILL3/i$a;LL3/f;Ljava/util/Map;LV3/b;JLz3/r;Ljava/util/List;Landroidx/media3/exoplayer/drm/k;Landroidx/media3/exoplayer/drm/j$a;LV3/h;LR3/z$a;ILW3/a;)V

    .line 70
    .line 71
    .line 72
    iget-wide v0, v0, LL3/i;->a0:J

    .line 73
    .line 74
    iput-wide v0, v2, LL3/m;->x0:J

    .line 75
    .line 76
    iget-boolean v3, v2, LL3/m;->f0:Z

    .line 77
    .line 78
    if-eqz v3, :cond_1

    .line 79
    .line 80
    iget-object v3, v2, LL3/m;->Y:[LL3/m$b;

    .line 81
    .line 82
    array-length v4, v3

    .line 83
    const/4 v5, 0x0

    .line 84
    :goto_0
    if-ge v5, v4, :cond_1

    .line 85
    .line 86
    aget-object v6, v3, v5

    .line 87
    .line 88
    invoke-virtual {v6, v0, v1}, LR3/I;->B(J)V

    .line 89
    .line 90
    .line 91
    add-int/lit8 v5, v5, 0x1

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_1
    return-object v2
.end method

.method public final d(LR3/u$a;J)V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iput-object v1, v0, LL3/i;->T:LR3/u$a;

    .line 6
    .line 7
    iget-object v1, v0, LL3/i;->b:LM3/b;

    .line 8
    .line 9
    iget-object v2, v1, LM3/b;->e:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 10
    .line 11
    invoke-virtual {v2, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    iget-object v2, v1, LM3/b;->k:LM3/f;

    .line 15
    .line 16
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    sget-object v7, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 20
    .line 21
    iget-object v3, v2, LM3/f;->e:Ljava/util/List;

    .line 22
    .line 23
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 24
    .line 25
    .line 26
    const/4 v11, 0x0

    .line 27
    invoke-virtual {v1, v11}, LM3/b;->i(I)LUf/E;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    const/4 v12, 0x2

    .line 35
    invoke-virtual {v1, v12}, LM3/b;->i(I)LUf/E;

    .line 36
    .line 37
    .line 38
    move-result-object v13

    .line 39
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    invoke-interface {v13}, Ljava/util/List;->size()I

    .line 43
    .line 44
    .line 45
    const/4 v4, 0x3

    .line 46
    invoke-virtual {v1, v4}, LM3/b;->i(I)LUf/E;

    .line 47
    .line 48
    .line 49
    move-result-object v14

    .line 50
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 51
    .line 52
    .line 53
    invoke-interface {v14}, Ljava/util/List;->size()I

    .line 54
    .line 55
    .line 56
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    iput v11, v0, LL3/i;->U:I

    .line 61
    .line 62
    new-instance v15, Ljava/util/ArrayList;

    .line 63
    .line 64
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 65
    .line 66
    .line 67
    new-instance v4, Ljava/util/ArrayList;

    .line 68
    .line 69
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 70
    .line 71
    .line 72
    const-string v16, "application/id3"

    .line 73
    .line 74
    const-string v5, "ID3"

    .line 75
    .line 76
    iget-object v6, v0, LL3/i;->a:LL3/d;

    .line 77
    .line 78
    iget-boolean v8, v0, LL3/i;->y:Z

    .line 79
    .line 80
    if-nez v1, :cond_14

    .line 81
    .line 82
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    new-array v9, v1, [I

    .line 87
    .line 88
    move/from16 p1, v11

    .line 89
    .line 90
    move/from16 v17, p1

    .line 91
    .line 92
    move/from16 v18, v17

    .line 93
    .line 94
    :goto_0
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 95
    .line 96
    .line 97
    move-result v10

    .line 98
    if-ge v11, v10, :cond_3

    .line 99
    .line 100
    invoke-interface {v3, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v10

    .line 104
    check-cast v10, LM3/m;

    .line 105
    .line 106
    iget-object v10, v10, LM3/m;->a:LM3/m$a;

    .line 107
    .line 108
    iget-object v10, v10, LM3/m$a;->a:Lz3/r;

    .line 109
    .line 110
    iget v12, v10, Lz3/r;->w:I

    .line 111
    .line 112
    if-gtz v12, :cond_0

    .line 113
    .line 114
    iget-object v10, v10, Lz3/r;->k:Ljava/lang/String;

    .line 115
    .line 116
    const/4 v12, 0x2

    .line 117
    invoke-static {v10, v12}, LC3/d0;->u(Ljava/lang/String;I)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v21

    .line 121
    if-eqz v21, :cond_1

    .line 122
    .line 123
    :cond_0
    move/from16 v10, v18

    .line 124
    .line 125
    const/4 v12, 0x1

    .line 126
    const/16 v20, 0x2

    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_1
    const/4 v12, 0x1

    .line 130
    invoke-static {v10, v12}, LC3/d0;->u(Ljava/lang/String;I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v10

    .line 134
    if-eqz v10, :cond_2

    .line 135
    .line 136
    aput v12, v9, v11

    .line 137
    .line 138
    move/from16 v10, v18

    .line 139
    .line 140
    add-int/lit8 v18, v10, 0x1

    .line 141
    .line 142
    goto :goto_3

    .line 143
    :cond_2
    move/from16 v10, v18

    .line 144
    .line 145
    const/16 v18, -0x1

    .line 146
    .line 147
    aput v18, v9, v11

    .line 148
    .line 149
    :goto_1
    move/from16 v18, v10

    .line 150
    .line 151
    goto :goto_3

    .line 152
    :goto_2
    aput v20, v9, v11

    .line 153
    .line 154
    add-int/lit8 v17, v17, 0x1

    .line 155
    .line 156
    goto :goto_1

    .line 157
    :goto_3
    add-int/2addr v11, v12

    .line 158
    const/4 v12, 0x2

    .line 159
    goto :goto_0

    .line 160
    :cond_3
    move/from16 v10, v18

    .line 161
    .line 162
    if-lez v17, :cond_4

    .line 163
    .line 164
    move/from16 v10, p1

    .line 165
    .line 166
    move/from16 v11, v17

    .line 167
    .line 168
    const/4 v1, 0x1

    .line 169
    goto :goto_4

    .line 170
    :cond_4
    if-ge v10, v1, :cond_5

    .line 171
    .line 172
    sub-int/2addr v1, v10

    .line 173
    move v11, v1

    .line 174
    const/4 v10, 0x1

    .line 175
    move/from16 v1, p1

    .line 176
    .line 177
    goto :goto_4

    .line 178
    :cond_5
    move/from16 v10, p1

    .line 179
    .line 180
    move v11, v1

    .line 181
    move v1, v10

    .line 182
    :goto_4
    new-array v12, v11, [LM3/m;

    .line 183
    .line 184
    move-object/from16 v17, v4

    .line 185
    .line 186
    new-array v4, v11, [Lz3/r;

    .line 187
    .line 188
    move/from16 v18, v10

    .line 189
    .line 190
    new-array v10, v11, [I

    .line 191
    .line 192
    move/from16 v0, p1

    .line 193
    .line 194
    move/from16 v21, v0

    .line 195
    .line 196
    move/from16 v22, v1

    .line 197
    .line 198
    :goto_5
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 199
    .line 200
    .line 201
    move-result v1

    .line 202
    if-ge v0, v1, :cond_9

    .line 203
    .line 204
    if-eqz v22, :cond_6

    .line 205
    .line 206
    aget v1, v9, v0

    .line 207
    .line 208
    move-object/from16 v23, v4

    .line 209
    .line 210
    const/4 v4, 0x2

    .line 211
    if-ne v1, v4, :cond_7

    .line 212
    .line 213
    goto :goto_6

    .line 214
    :cond_6
    move-object/from16 v23, v4

    .line 215
    .line 216
    :goto_6
    if-eqz v18, :cond_8

    .line 217
    .line 218
    aget v1, v9, v0

    .line 219
    .line 220
    const/4 v4, 0x1

    .line 221
    if-eq v1, v4, :cond_7

    .line 222
    .line 223
    goto :goto_7

    .line 224
    :cond_7
    const/4 v4, 0x1

    .line 225
    goto :goto_8

    .line 226
    :cond_8
    :goto_7
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    check-cast v1, LM3/m;

    .line 231
    .line 232
    iget-object v4, v1, LM3/m;->a:LM3/m$a;

    .line 233
    .line 234
    iget-object v4, v4, LM3/m$a;->a:Lz3/r;

    .line 235
    .line 236
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    aput-object v1, v12, v21

    .line 240
    .line 241
    iget-object v1, v1, LM3/m;->a:LM3/m$a;

    .line 242
    .line 243
    iget-object v1, v1, LM3/m$a;->a:Lz3/r;

    .line 244
    .line 245
    aput-object v1, v23, v21

    .line 246
    .line 247
    const/4 v4, 0x1

    .line 248
    add-int/lit8 v1, v21, 0x1

    .line 249
    .line 250
    aput v0, v10, v21

    .line 251
    .line 252
    move/from16 v21, v1

    .line 253
    .line 254
    :goto_8
    add-int/2addr v0, v4

    .line 255
    move-object/from16 v4, v23

    .line 256
    .line 257
    goto :goto_5

    .line 258
    :cond_9
    move-object/from16 v23, v4

    .line 259
    .line 260
    const/4 v4, 0x1

    .line 261
    aget-object v0, v23, p1

    .line 262
    .line 263
    iget-object v0, v0, Lz3/r;->k:Ljava/lang/String;

    .line 264
    .line 265
    const/4 v1, 0x2

    .line 266
    invoke-static {v1, v0}, LC3/d0;->t(ILjava/lang/String;)I

    .line 267
    .line 268
    .line 269
    move-result v3

    .line 270
    invoke-static {v4, v0}, LC3/d0;->t(ILjava/lang/String;)I

    .line 271
    .line 272
    .line 273
    move-result v0

    .line 274
    if-eq v0, v4, :cond_a

    .line 275
    .line 276
    if-nez v0, :cond_b

    .line 277
    .line 278
    invoke-interface {v13}, Ljava/util/List;->isEmpty()Z

    .line 279
    .line 280
    .line 281
    move-result v1

    .line 282
    if-eqz v1, :cond_b

    .line 283
    .line 284
    :cond_a
    if-gt v3, v4, :cond_b

    .line 285
    .line 286
    add-int v1, v0, v3

    .line 287
    .line 288
    if-lez v1, :cond_b

    .line 289
    .line 290
    const/16 v18, 0x1

    .line 291
    .line 292
    goto :goto_9

    .line 293
    :cond_b
    move/from16 v18, p1

    .line 294
    .line 295
    :goto_9
    if-nez v22, :cond_c

    .line 296
    .line 297
    if-lez v0, :cond_c

    .line 298
    .line 299
    const/4 v1, 0x1

    .line 300
    goto :goto_a

    .line 301
    :cond_c
    move/from16 v1, p1

    .line 302
    .line 303
    :goto_a
    const-string v4, "main"

    .line 304
    .line 305
    move-object v9, v5

    .line 306
    iget-object v5, v2, LM3/f;->j:Lz3/r;

    .line 307
    .line 308
    iget-object v2, v2, LM3/f;->k:Ljava/util/List;

    .line 309
    .line 310
    move/from16 v24, v0

    .line 311
    .line 312
    move/from16 v22, v8

    .line 313
    .line 314
    move-object/from16 v21, v13

    .line 315
    .line 316
    move-object/from16 v0, p0

    .line 317
    .line 318
    move-object v13, v6

    .line 319
    move-object v6, v2

    .line 320
    move v2, v1

    .line 321
    move-object v1, v4

    .line 322
    move-object/from16 v4, v23

    .line 323
    .line 324
    move/from16 v23, v3

    .line 325
    .line 326
    move-object v3, v12

    .line 327
    move-object/from16 v12, v17

    .line 328
    .line 329
    move-object/from16 v17, v14

    .line 330
    .line 331
    move-object v14, v9

    .line 332
    move-wide/from16 v8, p2

    .line 333
    .line 334
    invoke-virtual/range {v0 .. v9}, LL3/i;->c(Ljava/lang/String;I[LM3/m;[Lz3/r;Lz3/r;Ljava/util/List;Ljava/util/Map;J)LL3/m;

    .line 335
    .line 336
    .line 337
    move-result-object v2

    .line 338
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    invoke-virtual {v12, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    if-eqz v22, :cond_13

    .line 345
    .line 346
    if-eqz v18, :cond_13

    .line 347
    .line 348
    new-instance v0, Ljava/util/ArrayList;

    .line 349
    .line 350
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 351
    .line 352
    .line 353
    if-lez v23, :cond_11

    .line 354
    .line 355
    new-array v3, v11, [Lz3/r;

    .line 356
    .line 357
    move/from16 v8, p1

    .line 358
    .line 359
    :goto_b
    if-ge v8, v11, :cond_d

    .line 360
    .line 361
    aget-object v9, v4, v8

    .line 362
    .line 363
    iget-object v10, v9, Lz3/r;->k:Ljava/lang/String;

    .line 364
    .line 365
    move-object/from16 v23, v4

    .line 366
    .line 367
    const/4 v4, 0x2

    .line 368
    invoke-static {v10, v4}, LC3/d0;->u(Ljava/lang/String;I)Ljava/lang/String;

    .line 369
    .line 370
    .line 371
    move-result-object v10

    .line 372
    invoke-static {v10}, Lz3/A;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v18

    .line 376
    new-instance v4, Lz3/r$a;

    .line 377
    .line 378
    invoke-direct {v4}, Lz3/r$a;-><init>()V

    .line 379
    .line 380
    .line 381
    move-object/from16 v25, v7

    .line 382
    .line 383
    iget-object v7, v9, Lz3/r;->a:Ljava/lang/String;

    .line 384
    .line 385
    iput-object v7, v4, Lz3/r$a;->a:Ljava/lang/String;

    .line 386
    .line 387
    iget-object v7, v9, Lz3/r;->b:Ljava/lang/String;

    .line 388
    .line 389
    iput-object v7, v4, Lz3/r$a;->b:Ljava/lang/String;

    .line 390
    .line 391
    iget-object v7, v9, Lz3/r;->c:LUf/E;

    .line 392
    .line 393
    invoke-static {v7}, LUf/E;->y(Ljava/util/Collection;)LUf/E;

    .line 394
    .line 395
    .line 396
    move-result-object v7

    .line 397
    iput-object v7, v4, Lz3/r$a;->c:LUf/E;

    .line 398
    .line 399
    iget-object v7, v9, Lz3/r;->n:Ljava/lang/String;

    .line 400
    .line 401
    invoke-static {v7}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 402
    .line 403
    .line 404
    move-result-object v7

    .line 405
    iput-object v7, v4, Lz3/r$a;->m:Ljava/lang/String;

    .line 406
    .line 407
    invoke-static/range {v18 .. v18}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 408
    .line 409
    .line 410
    move-result-object v7

    .line 411
    iput-object v7, v4, Lz3/r$a;->n:Ljava/lang/String;

    .line 412
    .line 413
    iput-object v10, v4, Lz3/r$a;->j:Ljava/lang/String;

    .line 414
    .line 415
    iget-object v7, v9, Lz3/r;->l:Lz3/z;

    .line 416
    .line 417
    iput-object v7, v4, Lz3/r$a;->k:Lz3/z;

    .line 418
    .line 419
    iget v7, v9, Lz3/r;->h:I

    .line 420
    .line 421
    iput v7, v4, Lz3/r$a;->h:I

    .line 422
    .line 423
    iget v7, v9, Lz3/r;->i:I

    .line 424
    .line 425
    iput v7, v4, Lz3/r$a;->i:I

    .line 426
    .line 427
    iget v7, v9, Lz3/r;->v:I

    .line 428
    .line 429
    iput v7, v4, Lz3/r$a;->u:I

    .line 430
    .line 431
    iget v7, v9, Lz3/r;->w:I

    .line 432
    .line 433
    iput v7, v4, Lz3/r$a;->v:I

    .line 434
    .line 435
    iget v7, v9, Lz3/r;->z:F

    .line 436
    .line 437
    iput v7, v4, Lz3/r$a;->y:F

    .line 438
    .line 439
    iget v7, v9, Lz3/r;->e:I

    .line 440
    .line 441
    iput v7, v4, Lz3/r$a;->e:I

    .line 442
    .line 443
    iget v7, v9, Lz3/r;->f:I

    .line 444
    .line 445
    iput v7, v4, Lz3/r$a;->f:I

    .line 446
    .line 447
    iget-object v7, v9, Lz3/r;->E:Lz3/l;

    .line 448
    .line 449
    iput-object v7, v4, Lz3/r$a;->D:Lz3/l;

    .line 450
    .line 451
    iget-object v7, v9, Lz3/r;->R:Ljava/lang/String;

    .line 452
    .line 453
    iput-object v7, v4, Lz3/r$a;->Q:Ljava/lang/String;

    .line 454
    .line 455
    iget-object v7, v9, Lz3/r;->S:Ljava/lang/String;

    .line 456
    .line 457
    iput-object v7, v4, Lz3/r$a;->R:Ljava/lang/String;

    .line 458
    .line 459
    iget v7, v9, Lz3/r;->T:I

    .line 460
    .line 461
    iput v7, v4, Lz3/r$a;->S:I

    .line 462
    .line 463
    iget-object v7, v9, Lz3/r;->Q:Ljava/lang/String;

    .line 464
    .line 465
    iput-object v7, v4, Lz3/r$a;->P:Ljava/lang/String;

    .line 466
    .line 467
    iget-object v7, v9, Lz3/r;->U:Ljava/lang/String;

    .line 468
    .line 469
    iput-object v7, v4, Lz3/r$a;->T:Ljava/lang/String;

    .line 470
    .line 471
    iget-boolean v7, v9, Lz3/r;->V:Z

    .line 472
    .line 473
    iput-boolean v7, v4, Lz3/r$a;->U:Z

    .line 474
    .line 475
    new-instance v7, Lz3/r;

    .line 476
    .line 477
    invoke-direct {v7, v4}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 478
    .line 479
    .line 480
    aput-object v7, v3, v8

    .line 481
    .line 482
    const/16 v19, 0x1

    .line 483
    .line 484
    add-int/lit8 v8, v8, 0x1

    .line 485
    .line 486
    move-object/from16 v4, v23

    .line 487
    .line 488
    move-object/from16 v7, v25

    .line 489
    .line 490
    goto/16 :goto_b

    .line 491
    .line 492
    :cond_d
    move-object/from16 v23, v4

    .line 493
    .line 494
    move-object/from16 v25, v7

    .line 495
    .line 496
    new-instance v4, Lz3/N;

    .line 497
    .line 498
    invoke-direct {v4, v1, v3}, Lz3/N;-><init>(Ljava/lang/String;[Lz3/r;)V

    .line 499
    .line 500
    .line 501
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 502
    .line 503
    .line 504
    if-lez v24, :cond_f

    .line 505
    .line 506
    if-nez v5, :cond_e

    .line 507
    .line 508
    invoke-interface/range {v21 .. v21}, Ljava/util/List;->isEmpty()Z

    .line 509
    .line 510
    .line 511
    move-result v3

    .line 512
    if-eqz v3, :cond_f

    .line 513
    .line 514
    :cond_e
    aget-object v3, v23, p1

    .line 515
    .line 516
    move/from16 v4, p1

    .line 517
    .line 518
    invoke-static {v3, v5, v4}, LL3/i;->e(Lz3/r;Lz3/r;Z)Lz3/r;

    .line 519
    .line 520
    .line 521
    move-result-object v3

    .line 522
    invoke-virtual {v3}, Lz3/r;->a()Lz3/r$a;

    .line 523
    .line 524
    .line 525
    move-result-object v3

    .line 526
    iput-object v1, v3, Lz3/r$a;->l:Ljava/lang/String;

    .line 527
    .line 528
    new-instance v4, Lz3/r;

    .line 529
    .line 530
    invoke-direct {v4, v3}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 531
    .line 532
    .line 533
    new-instance v3, Lz3/N;

    .line 534
    .line 535
    const-string v5, "main:audio"

    .line 536
    .line 537
    filled-new-array {v4}, [Lz3/r;

    .line 538
    .line 539
    .line 540
    move-result-object v4

    .line 541
    invoke-direct {v3, v5, v4}, Lz3/N;-><init>(Ljava/lang/String;[Lz3/r;)V

    .line 542
    .line 543
    .line 544
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 545
    .line 546
    .line 547
    :cond_f
    if-eqz v6, :cond_10

    .line 548
    .line 549
    const/4 v3, 0x0

    .line 550
    :goto_c
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 551
    .line 552
    .line 553
    move-result v4

    .line 554
    if-ge v3, v4, :cond_10

    .line 555
    .line 556
    const-string v4, "main:cc:"

    .line 557
    .line 558
    invoke-static {v3, v4}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 559
    .line 560
    .line 561
    move-result-object v4

    .line 562
    invoke-interface {v6, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 563
    .line 564
    .line 565
    move-result-object v5

    .line 566
    check-cast v5, Lz3/r;

    .line 567
    .line 568
    invoke-virtual {v13, v5}, LL3/d;->b(Lz3/r;)Lz3/r;

    .line 569
    .line 570
    .line 571
    move-result-object v5

    .line 572
    invoke-virtual {v5}, Lz3/r;->a()Lz3/r$a;

    .line 573
    .line 574
    .line 575
    move-result-object v5

    .line 576
    iput-object v1, v5, Lz3/r$a;->l:Ljava/lang/String;

    .line 577
    .line 578
    new-instance v7, Lz3/r;

    .line 579
    .line 580
    invoke-direct {v7, v5}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 581
    .line 582
    .line 583
    new-instance v5, Lz3/N;

    .line 584
    .line 585
    filled-new-array {v7}, [Lz3/r;

    .line 586
    .line 587
    .line 588
    move-result-object v7

    .line 589
    invoke-direct {v5, v4, v7}, Lz3/N;-><init>(Ljava/lang/String;[Lz3/r;)V

    .line 590
    .line 591
    .line 592
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 593
    .line 594
    .line 595
    const/4 v4, 0x1

    .line 596
    add-int/2addr v3, v4

    .line 597
    goto :goto_c

    .line 598
    :cond_10
    const/4 v4, 0x1

    .line 599
    goto :goto_e

    .line 600
    :cond_11
    move-object/from16 v23, v4

    .line 601
    .line 602
    move-object/from16 v25, v7

    .line 603
    .line 604
    const/4 v4, 0x1

    .line 605
    new-array v3, v11, [Lz3/r;

    .line 606
    .line 607
    const/4 v6, 0x0

    .line 608
    :goto_d
    if-ge v6, v11, :cond_12

    .line 609
    .line 610
    aget-object v7, v23, v6

    .line 611
    .line 612
    invoke-static {v7, v5, v4}, LL3/i;->e(Lz3/r;Lz3/r;Z)Lz3/r;

    .line 613
    .line 614
    .line 615
    move-result-object v7

    .line 616
    aput-object v7, v3, v6

    .line 617
    .line 618
    add-int/2addr v6, v4

    .line 619
    goto :goto_d

    .line 620
    :cond_12
    new-instance v4, Lz3/N;

    .line 621
    .line 622
    invoke-direct {v4, v1, v3}, Lz3/N;-><init>(Ljava/lang/String;[Lz3/r;)V

    .line 623
    .line 624
    .line 625
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 626
    .line 627
    .line 628
    :goto_e
    new-instance v3, Lz3/N;

    .line 629
    .line 630
    new-instance v4, Lz3/r$a;

    .line 631
    .line 632
    invoke-direct {v4}, Lz3/r$a;-><init>()V

    .line 633
    .line 634
    .line 635
    iput-object v14, v4, Lz3/r$a;->a:Ljava/lang/String;

    .line 636
    .line 637
    invoke-static/range {v16 .. v16}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 638
    .line 639
    .line 640
    move-result-object v5

    .line 641
    iput-object v5, v4, Lz3/r$a;->n:Ljava/lang/String;

    .line 642
    .line 643
    iput-object v1, v4, Lz3/r$a;->l:Ljava/lang/String;

    .line 644
    .line 645
    new-instance v1, Lz3/r;

    .line 646
    .line 647
    invoke-direct {v1, v4}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 648
    .line 649
    .line 650
    filled-new-array {v1}, [Lz3/r;

    .line 651
    .line 652
    .line 653
    move-result-object v1

    .line 654
    const-string v4, "main:id3"

    .line 655
    .line 656
    invoke-direct {v3, v4, v1}, Lz3/N;-><init>(Ljava/lang/String;[Lz3/r;)V

    .line 657
    .line 658
    .line 659
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 660
    .line 661
    .line 662
    const/4 v4, 0x0

    .line 663
    new-array v1, v4, [Lz3/N;

    .line 664
    .line 665
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 666
    .line 667
    .line 668
    move-result-object v1

    .line 669
    check-cast v1, [Lz3/N;

    .line 670
    .line 671
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 672
    .line 673
    .line 674
    move-result v0

    .line 675
    filled-new-array {v0}, [I

    .line 676
    .line 677
    .line 678
    move-result-object v0

    .line 679
    invoke-virtual {v2, v1, v0}, LL3/m;->w([Lz3/N;[I)V

    .line 680
    .line 681
    .line 682
    goto :goto_f

    .line 683
    :cond_13
    move-object/from16 v25, v7

    .line 684
    .line 685
    goto :goto_f

    .line 686
    :cond_14
    move-object v12, v4

    .line 687
    move-object/from16 v25, v7

    .line 688
    .line 689
    move/from16 v22, v8

    .line 690
    .line 691
    move-object/from16 v21, v13

    .line 692
    .line 693
    move-object/from16 v17, v14

    .line 694
    .line 695
    move-object v14, v5

    .line 696
    move-object v13, v6

    .line 697
    :goto_f
    invoke-interface/range {v21 .. v21}, Ljava/util/List;->size()I

    .line 698
    .line 699
    .line 700
    new-instance v10, Ljava/util/ArrayList;

    .line 701
    .line 702
    invoke-interface/range {v21 .. v21}, Ljava/util/List;->size()I

    .line 703
    .line 704
    .line 705
    move-result v0

    .line 706
    invoke-direct {v10, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 707
    .line 708
    .line 709
    new-instance v11, Ljava/util/ArrayList;

    .line 710
    .line 711
    invoke-interface/range {v21 .. v21}, Ljava/util/List;->size()I

    .line 712
    .line 713
    .line 714
    move-result v0

    .line 715
    invoke-direct {v11, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 716
    .line 717
    .line 718
    new-instance v0, Ljava/util/ArrayList;

    .line 719
    .line 720
    invoke-interface/range {v21 .. v21}, Ljava/util/List;->size()I

    .line 721
    .line 722
    .line 723
    move-result v1

    .line 724
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 725
    .line 726
    .line 727
    new-instance v1, Ljava/util/HashSet;

    .line 728
    .line 729
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 730
    .line 731
    .line 732
    const/4 v2, 0x0

    .line 733
    :goto_10
    invoke-interface/range {v21 .. v21}, Ljava/util/List;->size()I

    .line 734
    .line 735
    .line 736
    move-result v3

    .line 737
    if-ge v2, v3, :cond_1a

    .line 738
    .line 739
    move-object/from16 v3, v21

    .line 740
    .line 741
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 742
    .line 743
    .line 744
    move-result-object v4

    .line 745
    check-cast v4, LM3/m;

    .line 746
    .line 747
    iget-object v4, v4, LM3/m;->a:LM3/m$a;

    .line 748
    .line 749
    iget-object v4, v4, LM3/m$a;->c:Ljava/lang/String;

    .line 750
    .line 751
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 752
    .line 753
    .line 754
    invoke-virtual {v1, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 755
    .line 756
    .line 757
    move-result v5

    .line 758
    if-nez v5, :cond_15

    .line 759
    .line 760
    const/16 v19, 0x1

    .line 761
    .line 762
    move-object/from16 v20, v0

    .line 763
    .line 764
    move-object/from16 v23, v1

    .line 765
    .line 766
    move/from16 v24, v2

    .line 767
    .line 768
    move-object/from16 v21, v3

    .line 769
    .line 770
    move-object/from16 v7, v25

    .line 771
    .line 772
    move-object/from16 v0, p0

    .line 773
    .line 774
    goto/16 :goto_14

    .line 775
    .line 776
    :cond_15
    invoke-virtual {v10}, Ljava/util/ArrayList;->clear()V

    .line 777
    .line 778
    .line 779
    invoke-virtual {v11}, Ljava/util/ArrayList;->clear()V

    .line 780
    .line 781
    .line 782
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 783
    .line 784
    .line 785
    const/4 v5, 0x0

    .line 786
    const/16 v18, 0x1

    .line 787
    .line 788
    :goto_11
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 789
    .line 790
    .line 791
    move-result v6

    .line 792
    if-ge v5, v6, :cond_18

    .line 793
    .line 794
    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 795
    .line 796
    .line 797
    move-result-object v6

    .line 798
    check-cast v6, LM3/m;

    .line 799
    .line 800
    iget-object v6, v6, LM3/m;->a:LM3/m$a;

    .line 801
    .line 802
    iget-object v6, v6, LM3/m$a;->c:Ljava/lang/String;

    .line 803
    .line 804
    invoke-virtual {v4, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 805
    .line 806
    .line 807
    move-result v6

    .line 808
    if-eqz v6, :cond_17

    .line 809
    .line 810
    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 811
    .line 812
    .line 813
    move-result-object v6

    .line 814
    check-cast v6, LM3/m;

    .line 815
    .line 816
    iget-object v7, v6, LM3/m;->a:LM3/m$a;

    .line 817
    .line 818
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 819
    .line 820
    .line 821
    move-result-object v8

    .line 822
    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 823
    .line 824
    .line 825
    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 826
    .line 827
    .line 828
    iget-object v6, v7, LM3/m$a;->a:Lz3/r;

    .line 829
    .line 830
    invoke-virtual {v11, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 831
    .line 832
    .line 833
    iget-object v6, v6, Lz3/r;->k:Ljava/lang/String;

    .line 834
    .line 835
    const/4 v7, 0x1

    .line 836
    invoke-static {v7, v6}, LC3/d0;->t(ILjava/lang/String;)I

    .line 837
    .line 838
    .line 839
    move-result v6

    .line 840
    if-lt v6, v7, :cond_16

    .line 841
    .line 842
    move v6, v7

    .line 843
    goto :goto_12

    .line 844
    :cond_16
    const/4 v6, 0x0

    .line 845
    :goto_12
    and-int v6, v18, v6

    .line 846
    .line 847
    move/from16 v18, v6

    .line 848
    .line 849
    goto :goto_13

    .line 850
    :cond_17
    const/4 v7, 0x1

    .line 851
    :goto_13
    add-int/2addr v5, v7

    .line 852
    goto :goto_11

    .line 853
    :cond_18
    const-string v5, "audio:"

    .line 854
    .line 855
    invoke-virtual {v5, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 856
    .line 857
    .line 858
    move-result-object v4

    .line 859
    const/4 v5, 0x0

    .line 860
    new-array v6, v5, [LM3/m;

    .line 861
    .line 862
    sget v7, LC3/d0;->a:I

    .line 863
    .line 864
    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 865
    .line 866
    .line 867
    move-result-object v6

    .line 868
    check-cast v6, [LM3/m;

    .line 869
    .line 870
    new-array v7, v5, [Lz3/r;

    .line 871
    .line 872
    invoke-virtual {v11, v7}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 873
    .line 874
    .line 875
    move-result-object v5

    .line 876
    check-cast v5, [Lz3/r;

    .line 877
    .line 878
    move-object/from16 v21, v3

    .line 879
    .line 880
    move-object v3, v6

    .line 881
    sget-object v6, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 882
    .line 883
    move v7, v2

    .line 884
    const/4 v2, 0x1

    .line 885
    move-object v8, v1

    .line 886
    move-object v1, v4

    .line 887
    move-object v4, v5

    .line 888
    const/4 v5, 0x0

    .line 889
    move-object/from16 v20, v0

    .line 890
    .line 891
    move/from16 v24, v7

    .line 892
    .line 893
    move-object/from16 v23, v8

    .line 894
    .line 895
    move-object/from16 v7, v25

    .line 896
    .line 897
    move-object/from16 v0, p0

    .line 898
    .line 899
    move-wide/from16 v8, p2

    .line 900
    .line 901
    invoke-virtual/range {v0 .. v9}, LL3/i;->c(Ljava/lang/String;I[LM3/m;[Lz3/r;Lz3/r;Ljava/util/List;Ljava/util/Map;J)LL3/m;

    .line 902
    .line 903
    .line 904
    move-result-object v2

    .line 905
    invoke-static/range {v20 .. v20}, LYf/b;->n1(Ljava/util/Collection;)[I

    .line 906
    .line 907
    .line 908
    move-result-object v3

    .line 909
    invoke-virtual {v12, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 910
    .line 911
    .line 912
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 913
    .line 914
    .line 915
    if-eqz v22, :cond_19

    .line 916
    .line 917
    if-eqz v18, :cond_19

    .line 918
    .line 919
    new-instance v3, Lz3/N;

    .line 920
    .line 921
    const-string v4, ":id3"

    .line 922
    .line 923
    invoke-static {v1, v4}, LA/c;->d(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 924
    .line 925
    .line 926
    move-result-object v4

    .line 927
    new-instance v5, Lz3/r$a;

    .line 928
    .line 929
    invoke-direct {v5}, Lz3/r$a;-><init>()V

    .line 930
    .line 931
    .line 932
    iput-object v14, v5, Lz3/r$a;->a:Ljava/lang/String;

    .line 933
    .line 934
    invoke-static/range {v16 .. v16}, Lz3/A;->n(Ljava/lang/String;)Ljava/lang/String;

    .line 935
    .line 936
    .line 937
    move-result-object v6

    .line 938
    iput-object v6, v5, Lz3/r$a;->n:Ljava/lang/String;

    .line 939
    .line 940
    iput-object v1, v5, Lz3/r$a;->l:Ljava/lang/String;

    .line 941
    .line 942
    new-instance v6, Lz3/r;

    .line 943
    .line 944
    invoke-direct {v6, v5}, Lz3/r;-><init>(Lz3/r$a;)V

    .line 945
    .line 946
    .line 947
    filled-new-array {v6}, [Lz3/r;

    .line 948
    .line 949
    .line 950
    move-result-object v5

    .line 951
    invoke-direct {v3, v4, v5}, Lz3/N;-><init>(Ljava/lang/String;[Lz3/r;)V

    .line 952
    .line 953
    .line 954
    const/4 v4, 0x0

    .line 955
    new-array v5, v4, [Lz3/r;

    .line 956
    .line 957
    invoke-virtual {v11, v5}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 958
    .line 959
    .line 960
    move-result-object v4

    .line 961
    check-cast v4, [Lz3/r;

    .line 962
    .line 963
    new-instance v5, Lz3/N;

    .line 964
    .line 965
    invoke-direct {v5, v1, v4}, Lz3/N;-><init>(Ljava/lang/String;[Lz3/r;)V

    .line 966
    .line 967
    .line 968
    filled-new-array {v5, v3}, [Lz3/N;

    .line 969
    .line 970
    .line 971
    move-result-object v1

    .line 972
    const/16 v19, 0x1

    .line 973
    .line 974
    filled-new-array/range {v19 .. v19}, [I

    .line 975
    .line 976
    .line 977
    move-result-object v3

    .line 978
    invoke-virtual {v2, v1, v3}, LL3/m;->w([Lz3/N;[I)V

    .line 979
    .line 980
    .line 981
    goto :goto_14

    .line 982
    :cond_19
    const/16 v19, 0x1

    .line 983
    .line 984
    :goto_14
    add-int/lit8 v2, v24, 0x1

    .line 985
    .line 986
    move-object/from16 v25, v7

    .line 987
    .line 988
    move-object/from16 v0, v20

    .line 989
    .line 990
    move-object/from16 v1, v23

    .line 991
    .line 992
    goto/16 :goto_10

    .line 993
    .line 994
    :cond_1a
    move-object/from16 v0, p0

    .line 995
    .line 996
    move-object/from16 v7, v25

    .line 997
    .line 998
    invoke-virtual {v15}, Ljava/util/ArrayList;->size()I

    .line 999
    .line 1000
    .line 1001
    move-result v1

    .line 1002
    iput v1, v0, LL3/i;->Y:I

    .line 1003
    .line 1004
    invoke-interface/range {v17 .. v17}, Ljava/util/List;->size()I

    .line 1005
    .line 1006
    .line 1007
    new-instance v10, Ljava/util/ArrayList;

    .line 1008
    .line 1009
    invoke-interface/range {v17 .. v17}, Ljava/util/List;->size()I

    .line 1010
    .line 1011
    .line 1012
    move-result v1

    .line 1013
    invoke-direct {v10, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 1014
    .line 1015
    .line 1016
    new-instance v11, Ljava/util/ArrayList;

    .line 1017
    .line 1018
    invoke-interface/range {v17 .. v17}, Ljava/util/List;->size()I

    .line 1019
    .line 1020
    .line 1021
    move-result v1

    .line 1022
    invoke-direct {v11, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 1023
    .line 1024
    .line 1025
    new-instance v14, Ljava/util/ArrayList;

    .line 1026
    .line 1027
    invoke-interface/range {v17 .. v17}, Ljava/util/List;->size()I

    .line 1028
    .line 1029
    .line 1030
    move-result v1

    .line 1031
    invoke-direct {v14, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 1032
    .line 1033
    .line 1034
    new-instance v1, Ljava/util/HashSet;

    .line 1035
    .line 1036
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 1037
    .line 1038
    .line 1039
    const/4 v2, 0x0

    .line 1040
    :goto_15
    invoke-interface/range {v17 .. v17}, Ljava/util/List;->size()I

    .line 1041
    .line 1042
    .line 1043
    move-result v3

    .line 1044
    if-ge v2, v3, :cond_1f

    .line 1045
    .line 1046
    move-object/from16 v3, v17

    .line 1047
    .line 1048
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1049
    .line 1050
    .line 1051
    move-result-object v4

    .line 1052
    check-cast v4, LM3/m;

    .line 1053
    .line 1054
    iget-object v4, v4, LM3/m;->a:LM3/m$a;

    .line 1055
    .line 1056
    iget-object v4, v4, LM3/m$a;->c:Ljava/lang/String;

    .line 1057
    .line 1058
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1059
    .line 1060
    .line 1061
    invoke-virtual {v1, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 1062
    .line 1063
    .line 1064
    move-result v5

    .line 1065
    if-nez v5, :cond_1b

    .line 1066
    .line 1067
    move-object/from16 v16, v1

    .line 1068
    .line 1069
    move/from16 v18, v2

    .line 1070
    .line 1071
    move-object/from16 v17, v3

    .line 1072
    .line 1073
    const/4 v4, 0x0

    .line 1074
    const/16 v19, 0x1

    .line 1075
    .line 1076
    goto/16 :goto_18

    .line 1077
    .line 1078
    :cond_1b
    invoke-virtual {v10}, Ljava/util/ArrayList;->clear()V

    .line 1079
    .line 1080
    .line 1081
    invoke-virtual {v11}, Ljava/util/ArrayList;->clear()V

    .line 1082
    .line 1083
    .line 1084
    invoke-virtual {v14}, Ljava/util/ArrayList;->clear()V

    .line 1085
    .line 1086
    .line 1087
    const/4 v5, 0x0

    .line 1088
    :goto_16
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 1089
    .line 1090
    .line 1091
    move-result v6

    .line 1092
    if-ge v5, v6, :cond_1d

    .line 1093
    .line 1094
    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1095
    .line 1096
    .line 1097
    move-result-object v6

    .line 1098
    check-cast v6, LM3/m;

    .line 1099
    .line 1100
    iget-object v6, v6, LM3/m;->a:LM3/m$a;

    .line 1101
    .line 1102
    iget-object v6, v6, LM3/m$a;->c:Ljava/lang/String;

    .line 1103
    .line 1104
    invoke-virtual {v4, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 1105
    .line 1106
    .line 1107
    move-result v6

    .line 1108
    if-eqz v6, :cond_1c

    .line 1109
    .line 1110
    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1111
    .line 1112
    .line 1113
    move-result-object v6

    .line 1114
    check-cast v6, LM3/m;

    .line 1115
    .line 1116
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1117
    .line 1118
    .line 1119
    move-result-object v8

    .line 1120
    invoke-virtual {v14, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1121
    .line 1122
    .line 1123
    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1124
    .line 1125
    .line 1126
    iget-object v6, v6, LM3/m;->a:LM3/m$a;

    .line 1127
    .line 1128
    iget-object v6, v6, LM3/m$a;->a:Lz3/r;

    .line 1129
    .line 1130
    invoke-virtual {v11, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1131
    .line 1132
    .line 1133
    :cond_1c
    const/16 v19, 0x1

    .line 1134
    .line 1135
    add-int/lit8 v5, v5, 0x1

    .line 1136
    .line 1137
    goto :goto_16

    .line 1138
    :cond_1d
    const-string v5, "subtitle:"

    .line 1139
    .line 1140
    invoke-virtual {v5, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 1141
    .line 1142
    .line 1143
    move-result-object v4

    .line 1144
    const/4 v5, 0x0

    .line 1145
    new-array v6, v5, [Lz3/r;

    .line 1146
    .line 1147
    invoke-virtual {v11, v6}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1148
    .line 1149
    .line 1150
    move-result-object v6

    .line 1151
    check-cast v6, [Lz3/r;

    .line 1152
    .line 1153
    new-array v8, v5, [LM3/m;

    .line 1154
    .line 1155
    sget v5, LC3/d0;->a:I

    .line 1156
    .line 1157
    invoke-virtual {v10, v8}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1158
    .line 1159
    .line 1160
    move-result-object v5

    .line 1161
    check-cast v5, [LM3/m;

    .line 1162
    .line 1163
    sget-object v8, LUf/E;->b:LUf/E$b;

    .line 1164
    .line 1165
    move-object v8, v1

    .line 1166
    move-object v1, v4

    .line 1167
    move-object v4, v6

    .line 1168
    sget-object v6, LUf/l0;->e:LUf/l0;

    .line 1169
    .line 1170
    move v9, v2

    .line 1171
    const/4 v2, 0x3

    .line 1172
    move-object/from16 v17, v3

    .line 1173
    .line 1174
    move-object v3, v5

    .line 1175
    const/4 v5, 0x0

    .line 1176
    move-object/from16 v16, v8

    .line 1177
    .line 1178
    move/from16 v18, v9

    .line 1179
    .line 1180
    move-wide/from16 v8, p2

    .line 1181
    .line 1182
    invoke-virtual/range {v0 .. v9}, LL3/i;->c(Ljava/lang/String;I[LM3/m;[Lz3/r;Lz3/r;Ljava/util/List;Ljava/util/Map;J)LL3/m;

    .line 1183
    .line 1184
    .line 1185
    move-result-object v2

    .line 1186
    invoke-static {v14}, LYf/b;->n1(Ljava/util/Collection;)[I

    .line 1187
    .line 1188
    .line 1189
    move-result-object v3

    .line 1190
    invoke-virtual {v12, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1191
    .line 1192
    .line 1193
    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1194
    .line 1195
    .line 1196
    array-length v3, v4

    .line 1197
    new-array v5, v3, [Lz3/r;

    .line 1198
    .line 1199
    const/4 v6, 0x0

    .line 1200
    :goto_17
    if-ge v6, v3, :cond_1e

    .line 1201
    .line 1202
    aget-object v8, v4, v6

    .line 1203
    .line 1204
    invoke-virtual {v13, v8}, LL3/d;->b(Lz3/r;)Lz3/r;

    .line 1205
    .line 1206
    .line 1207
    move-result-object v8

    .line 1208
    aput-object v8, v5, v6

    .line 1209
    .line 1210
    const/16 v19, 0x1

    .line 1211
    .line 1212
    add-int/lit8 v6, v6, 0x1

    .line 1213
    .line 1214
    goto :goto_17

    .line 1215
    :cond_1e
    const/16 v19, 0x1

    .line 1216
    .line 1217
    new-instance v3, Lz3/N;

    .line 1218
    .line 1219
    invoke-direct {v3, v1, v5}, Lz3/N;-><init>(Ljava/lang/String;[Lz3/r;)V

    .line 1220
    .line 1221
    .line 1222
    filled-new-array {v3}, [Lz3/N;

    .line 1223
    .line 1224
    .line 1225
    move-result-object v1

    .line 1226
    const/4 v4, 0x0

    .line 1227
    new-array v3, v4, [I

    .line 1228
    .line 1229
    invoke-virtual {v2, v1, v3}, LL3/m;->w([Lz3/N;[I)V

    .line 1230
    .line 1231
    .line 1232
    :goto_18
    add-int/lit8 v2, v18, 0x1

    .line 1233
    .line 1234
    move-object/from16 v1, v16

    .line 1235
    .line 1236
    goto/16 :goto_15

    .line 1237
    .line 1238
    :cond_1f
    const/4 v4, 0x0

    .line 1239
    new-array v1, v4, [LL3/m;

    .line 1240
    .line 1241
    invoke-virtual {v15, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1242
    .line 1243
    .line 1244
    move-result-object v1

    .line 1245
    check-cast v1, [LL3/m;

    .line 1246
    .line 1247
    iput-object v1, v0, LL3/i;->W:[LL3/m;

    .line 1248
    .line 1249
    new-array v1, v4, [[I

    .line 1250
    .line 1251
    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1252
    .line 1253
    .line 1254
    move-result-object v1

    .line 1255
    check-cast v1, [[I

    .line 1256
    .line 1257
    iget-object v1, v0, LL3/i;->W:[LL3/m;

    .line 1258
    .line 1259
    array-length v1, v1

    .line 1260
    iput v1, v0, LL3/i;->U:I

    .line 1261
    .line 1262
    move v1, v4

    .line 1263
    :goto_19
    iget v2, v0, LL3/i;->Y:I

    .line 1264
    .line 1265
    if-ge v1, v2, :cond_20

    .line 1266
    .line 1267
    iget-object v2, v0, LL3/i;->W:[LL3/m;

    .line 1268
    .line 1269
    aget-object v2, v2, v1

    .line 1270
    .line 1271
    iget-object v2, v2, LL3/m;->d:LL3/f;

    .line 1272
    .line 1273
    const/4 v12, 0x1

    .line 1274
    iput-boolean v12, v2, LL3/f;->l:Z

    .line 1275
    .line 1276
    add-int/2addr v1, v12

    .line 1277
    goto :goto_19

    .line 1278
    :cond_20
    iget-object v1, v0, LL3/i;->W:[LL3/m;

    .line 1279
    .line 1280
    array-length v2, v1

    .line 1281
    move v11, v4

    .line 1282
    :goto_1a
    if-ge v11, v2, :cond_22

    .line 1283
    .line 1284
    aget-object v3, v1, v11

    .line 1285
    .line 1286
    iget-boolean v4, v3, LL3/m;->g0:Z

    .line 1287
    .line 1288
    if-nez v4, :cond_21

    .line 1289
    .line 1290
    new-instance v4, Landroidx/media3/exoplayer/f$a;

    .line 1291
    .line 1292
    invoke-direct {v4}, Landroidx/media3/exoplayer/f$a;-><init>()V

    .line 1293
    .line 1294
    .line 1295
    iget-wide v5, v3, LL3/m;->s0:J

    .line 1296
    .line 1297
    iput-wide v5, v4, Landroidx/media3/exoplayer/f$a;->a:J

    .line 1298
    .line 1299
    new-instance v5, Landroidx/media3/exoplayer/f;

    .line 1300
    .line 1301
    invoke-direct {v5, v4}, Landroidx/media3/exoplayer/f;-><init>(Landroidx/media3/exoplayer/f$a;)V

    .line 1302
    .line 1303
    .line 1304
    invoke-virtual {v3, v5}, LL3/m;->a(Landroidx/media3/exoplayer/f;)Z

    .line 1305
    .line 1306
    .line 1307
    :cond_21
    const/16 v19, 0x1

    .line 1308
    .line 1309
    add-int/lit8 v11, v11, 0x1

    .line 1310
    .line 1311
    goto :goto_1a

    .line 1312
    :cond_22
    iget-object v1, v0, LL3/i;->W:[LL3/m;

    .line 1313
    .line 1314
    iput-object v1, v0, LL3/i;->X:[LL3/m;

    .line 1315
    .line 1316
    return-void
.end method

.method public final discardBuffer(JZ)V
    .locals 8

    .line 1
    iget-object p0, p0, LL3/i;->X:[LL3/m;

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    const/4 v1, 0x0

    .line 5
    move v2, v1

    .line 6
    :goto_0
    if-ge v2, v0, :cond_2

    .line 7
    .line 8
    aget-object v3, p0, v2

    .line 9
    .line 10
    iget-boolean v4, v3, LL3/m;->f0:Z

    .line 11
    .line 12
    if-eqz v4, :cond_1

    .line 13
    .line 14
    invoke-virtual {v3}, LL3/m;->t()Z

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    if-eqz v4, :cond_0

    .line 19
    .line 20
    goto :goto_2

    .line 21
    :cond_0
    iget-object v4, v3, LL3/m;->Y:[LL3/m$b;

    .line 22
    .line 23
    array-length v4, v4

    .line 24
    move v5, v1

    .line 25
    :goto_1
    if-ge v5, v4, :cond_1

    .line 26
    .line 27
    iget-object v6, v3, LL3/m;->Y:[LL3/m$b;

    .line 28
    .line 29
    aget-object v6, v6, v5

    .line 30
    .line 31
    iget-object v7, v3, LL3/m;->q0:[Z

    .line 32
    .line 33
    aget-boolean v7, v7, v5

    .line 34
    .line 35
    invoke-virtual {v6, p1, p2, p3, v7}, LR3/I;->i(JZZ)V

    .line 36
    .line 37
    .line 38
    add-int/lit8 v5, v5, 0x1

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_1
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_2
    return-void
.end method

.method public final g([LU3/q;[Z[LR3/J;[ZJ)J
    .locals 37

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    move-wide/from16 v4, p5

    .line 8
    .line 9
    array-length v3, v1

    .line 10
    new-array v12, v3, [I

    .line 11
    .line 12
    array-length v3, v1

    .line 13
    new-array v13, v3, [I

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    :goto_0
    array-length v6, v1

    .line 17
    iget-object v15, v0, LL3/i;->k:Ljava/util/IdentityHashMap;

    .line 18
    .line 19
    const/4 v7, -0x1

    .line 20
    if-ge v3, v6, :cond_3

    .line 21
    .line 22
    aget-object v6, v2, v3

    .line 23
    .line 24
    if-nez v6, :cond_0

    .line 25
    .line 26
    move v6, v7

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    invoke-virtual {v15, v6}, Ljava/util/IdentityHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    check-cast v6, Ljava/lang/Integer;

    .line 33
    .line 34
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result v6

    .line 38
    :goto_1
    aput v6, v12, v3

    .line 39
    .line 40
    aput v7, v13, v3

    .line 41
    .line 42
    aget-object v6, v1, v3

    .line 43
    .line 44
    if-eqz v6, :cond_2

    .line 45
    .line 46
    invoke-interface {v6}, LU3/u;->getTrackGroup()Lz3/N;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    const/4 v8, 0x0

    .line 51
    :goto_2
    iget-object v9, v0, LL3/i;->W:[LL3/m;

    .line 52
    .line 53
    array-length v10, v9

    .line 54
    if-ge v8, v10, :cond_2

    .line 55
    .line 56
    aget-object v9, v9, v8

    .line 57
    .line 58
    invoke-virtual {v9}, LL3/m;->l()V

    .line 59
    .line 60
    .line 61
    iget-object v9, v9, LL3/m;->l0:LR3/T;

    .line 62
    .line 63
    invoke-virtual {v9, v6}, LR3/T;->b(Lz3/N;)I

    .line 64
    .line 65
    .line 66
    move-result v9

    .line 67
    if-eq v9, v7, :cond_1

    .line 68
    .line 69
    aput v8, v13, v3

    .line 70
    .line 71
    goto :goto_3

    .line 72
    :cond_1
    add-int/lit8 v8, v8, 0x1

    .line 73
    .line 74
    goto :goto_2

    .line 75
    :cond_2
    :goto_3
    add-int/lit8 v3, v3, 0x1

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    invoke-virtual {v15}, Ljava/util/IdentityHashMap;->clear()V

    .line 79
    .line 80
    .line 81
    array-length v3, v1

    .line 82
    new-array v6, v3, [LR3/J;

    .line 83
    .line 84
    array-length v8, v1

    .line 85
    new-array v9, v8, [LR3/J;

    .line 86
    .line 87
    array-length v10, v1

    .line 88
    new-array v11, v10, [LU3/q;

    .line 89
    .line 90
    const/16 v16, 0x0

    .line 91
    .line 92
    iget-object v14, v0, LL3/i;->W:[LL3/m;

    .line 93
    .line 94
    array-length v14, v14

    .line 95
    new-array v14, v14, [LL3/m;

    .line 96
    .line 97
    move/from16 v17, v8

    .line 98
    .line 99
    move-object/from16 v19, v9

    .line 100
    .line 101
    move/from16 v8, v16

    .line 102
    .line 103
    move v9, v8

    .line 104
    move/from16 v18, v9

    .line 105
    .line 106
    :goto_4
    iget-object v7, v0, LL3/i;->W:[LL3/m;

    .line 107
    .line 108
    array-length v7, v7

    .line 109
    if-ge v8, v7, :cond_28

    .line 110
    .line 111
    move/from16 v21, v3

    .line 112
    .line 113
    move/from16 v7, v16

    .line 114
    .line 115
    :goto_5
    array-length v3, v1

    .line 116
    move-object/from16 v22, v6

    .line 117
    .line 118
    if-ge v7, v3, :cond_6

    .line 119
    .line 120
    aget v3, v12, v7

    .line 121
    .line 122
    if-ne v3, v8, :cond_4

    .line 123
    .line 124
    aget-object v3, v2, v7

    .line 125
    .line 126
    goto :goto_6

    .line 127
    :cond_4
    const/4 v3, 0x0

    .line 128
    :goto_6
    aput-object v3, v19, v7

    .line 129
    .line 130
    aget v3, v13, v7

    .line 131
    .line 132
    if-ne v3, v8, :cond_5

    .line 133
    .line 134
    aget-object v6, v1, v7

    .line 135
    .line 136
    goto :goto_7

    .line 137
    :cond_5
    const/4 v6, 0x0

    .line 138
    :goto_7
    aput-object v6, v11, v7

    .line 139
    .line 140
    add-int/lit8 v7, v7, 0x1

    .line 141
    .line 142
    move-object/from16 v6, v22

    .line 143
    .line 144
    goto :goto_5

    .line 145
    :cond_6
    iget-object v3, v0, LL3/i;->W:[LL3/m;

    .line 146
    .line 147
    aget-object v3, v3, v8

    .line 148
    .line 149
    invoke-virtual {v3}, LL3/m;->l()V

    .line 150
    .line 151
    .line 152
    iget v7, v3, LL3/m;->h0:I

    .line 153
    .line 154
    const/16 v23, 0x0

    .line 155
    .line 156
    new-instance v6, Ljava/lang/StringBuilder;

    .line 157
    .line 158
    move/from16 v24, v8

    .line 159
    .line 160
    const-string v8, " selectTracks() "

    .line 161
    .line 162
    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    iget-object v8, v3, LL3/m;->a:Ljava/lang/String;

    .line 166
    .line 167
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 168
    .line 169
    .line 170
    const-string v8, ", positionUs: "

    .line 171
    .line 172
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    invoke-virtual {v6, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    const-string v8, ", forceReset: "

    .line 179
    .line 180
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v6, v9}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 184
    .line 185
    .line 186
    const-string v8, ", oldEnabledTrackGroupCount: "

    .line 187
    .line 188
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 189
    .line 190
    .line 191
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    const-string v8, ", enabledTrackGroupCount: "

    .line 195
    .line 196
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    iget v8, v3, LL3/m;->h0:I

    .line 200
    .line 201
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 202
    .line 203
    .line 204
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v6

    .line 208
    invoke-static {v6}, LC3/x;->b(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    move/from16 v6, v16

    .line 212
    .line 213
    :goto_8
    if-ge v6, v10, :cond_b

    .line 214
    .line 215
    aget-object v25, v19, v6

    .line 216
    .line 217
    const/16 v26, 0x1

    .line 218
    .line 219
    move-object/from16 v8, v25

    .line 220
    .line 221
    check-cast v8, LL3/j;

    .line 222
    .line 223
    if-eqz v8, :cond_8

    .line 224
    .line 225
    aget-object v25, v11, v6

    .line 226
    .line 227
    if-eqz v25, :cond_7

    .line 228
    .line 229
    aget-boolean v25, p2, v6

    .line 230
    .line 231
    if-nez v25, :cond_8

    .line 232
    .line 233
    :cond_7
    move/from16 v25, v6

    .line 234
    .line 235
    goto :goto_9

    .line 236
    :cond_8
    move/from16 v25, v6

    .line 237
    .line 238
    move/from16 v27, v7

    .line 239
    .line 240
    move/from16 v28, v9

    .line 241
    .line 242
    const/4 v7, -0x1

    .line 243
    goto :goto_b

    .line 244
    :goto_9
    iget v6, v3, LL3/m;->h0:I

    .line 245
    .line 246
    add-int/lit8 v6, v6, -0x1

    .line 247
    .line 248
    iput v6, v3, LL3/m;->h0:I

    .line 249
    .line 250
    iget v6, v8, LL3/j;->c:I

    .line 251
    .line 252
    move/from16 v27, v7

    .line 253
    .line 254
    const/4 v7, -0x1

    .line 255
    if-eq v6, v7, :cond_a

    .line 256
    .line 257
    iget-object v6, v8, LL3/j;->b:LL3/m;

    .line 258
    .line 259
    new-instance v7, Ljava/lang/StringBuilder;

    .line 260
    .line 261
    move/from16 v28, v9

    .line 262
    .line 263
    const-string v9, "unbindSampleQueue() trackGroupIndex: "

    .line 264
    .line 265
    invoke-direct {v7, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 266
    .line 267
    .line 268
    iget v9, v8, LL3/j;->a:I

    .line 269
    .line 270
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v7

    .line 277
    invoke-static {v7}, LC3/x;->b(Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v6}, LL3/m;->l()V

    .line 281
    .line 282
    .line 283
    iget-object v7, v6, LL3/m;->n0:[I

    .line 284
    .line 285
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 286
    .line 287
    .line 288
    iget-object v7, v6, LL3/m;->n0:[I

    .line 289
    .line 290
    aget v7, v7, v9

    .line 291
    .line 292
    if-ltz v7, :cond_9

    .line 293
    .line 294
    iget-object v9, v6, LL3/m;->q0:[Z

    .line 295
    .line 296
    aget-boolean v9, v9, v7

    .line 297
    .line 298
    invoke-static {v9}, LF3/m;->y(Z)V

    .line 299
    .line 300
    .line 301
    iget-object v6, v6, LL3/m;->q0:[Z

    .line 302
    .line 303
    aput-boolean v16, v6, v7

    .line 304
    .line 305
    :cond_9
    const/4 v7, -0x1

    .line 306
    iput v7, v8, LL3/j;->c:I

    .line 307
    .line 308
    goto :goto_a

    .line 309
    :cond_a
    move/from16 v28, v9

    .line 310
    .line 311
    :goto_a
    aput-object v23, v19, v25

    .line 312
    .line 313
    :goto_b
    add-int/lit8 v6, v25, 0x1

    .line 314
    .line 315
    move/from16 v7, v27

    .line 316
    .line 317
    move/from16 v9, v28

    .line 318
    .line 319
    goto :goto_8

    .line 320
    :cond_b
    move/from16 v27, v7

    .line 321
    .line 322
    move/from16 v28, v9

    .line 323
    .line 324
    const/4 v7, -0x1

    .line 325
    const/16 v26, 0x1

    .line 326
    .line 327
    if-nez v28, :cond_e

    .line 328
    .line 329
    iget-boolean v6, v3, LL3/m;->v0:Z

    .line 330
    .line 331
    if-eqz v6, :cond_c

    .line 332
    .line 333
    if-nez v27, :cond_d

    .line 334
    .line 335
    goto :goto_c

    .line 336
    :cond_c
    iget-wide v8, v3, LL3/m;->s0:J

    .line 337
    .line 338
    cmp-long v6, v4, v8

    .line 339
    .line 340
    if-eqz v6, :cond_d

    .line 341
    .line 342
    goto :goto_c

    .line 343
    :cond_d
    move/from16 v6, v16

    .line 344
    .line 345
    goto :goto_d

    .line 346
    :cond_e
    :goto_c
    move/from16 v6, v26

    .line 347
    .line 348
    :goto_d
    iget-object v8, v3, LL3/m;->d:LL3/f;

    .line 349
    .line 350
    iget-object v9, v8, LL3/f;->r:LU3/q;

    .line 351
    .line 352
    move-object/from16 v25, v11

    .line 353
    .line 354
    move-object/from16 v27, v12

    .line 355
    .line 356
    move/from16 v7, v16

    .line 357
    .line 358
    move-object v11, v9

    .line 359
    :goto_e
    iget-object v12, v8, LL3/f;->g:LM3/b;

    .line 360
    .line 361
    move-object/from16 v29, v13

    .line 362
    .line 363
    iget-object v13, v8, LL3/f;->e:[LM3/m;

    .line 364
    .line 365
    if-ge v7, v10, :cond_13

    .line 366
    .line 367
    move/from16 v30, v7

    .line 368
    .line 369
    aget-object v7, v25, v30

    .line 370
    .line 371
    if-nez v7, :cond_f

    .line 372
    .line 373
    move/from16 v31, v10

    .line 374
    .line 375
    goto/16 :goto_10

    .line 376
    .line 377
    :cond_f
    move/from16 v31, v10

    .line 378
    .line 379
    iget-object v10, v3, LL3/m;->l0:LR3/T;

    .line 380
    .line 381
    move-object/from16 v32, v13

    .line 382
    .line 383
    invoke-interface {v7}, LU3/u;->getTrackGroup()Lz3/N;

    .line 384
    .line 385
    .line 386
    move-result-object v13

    .line 387
    invoke-virtual {v10, v13}, LR3/T;->b(Lz3/N;)I

    .line 388
    .line 389
    .line 390
    move-result v10

    .line 391
    iget v13, v3, LL3/m;->o0:I

    .line 392
    .line 393
    if-ne v10, v13, :cond_10

    .line 394
    .line 395
    new-instance v11, Ljava/lang/StringBuilder;

    .line 396
    .line 397
    const-string v13, "selectTracks() index: "

    .line 398
    .line 399
    invoke-direct {v11, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 400
    .line 401
    .line 402
    invoke-interface {v7}, LU3/q;->getSelectedIndexInTrackGroup()I

    .line 403
    .line 404
    .line 405
    move-result v13

    .line 406
    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 407
    .line 408
    .line 409
    const-string v13, " seekRequired: "

    .line 410
    .line 411
    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 412
    .line 413
    .line 414
    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 415
    .line 416
    .line 417
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    move-result-object v11

    .line 421
    invoke-static {v11}, LC3/x;->b(Ljava/lang/String;)V

    .line 422
    .line 423
    .line 424
    iget-object v11, v8, LL3/f;->r:LU3/q;

    .line 425
    .line 426
    invoke-interface {v11}, LU3/q;->getSelectedIndexInTrackGroup()I

    .line 427
    .line 428
    .line 429
    move-result v11

    .line 430
    aget-object v11, v32, v11

    .line 431
    .line 432
    invoke-virtual {v11}, LM3/m;->c()Landroid/net/Uri;

    .line 433
    .line 434
    .line 435
    move-result-object v11

    .line 436
    invoke-virtual {v12, v11}, LM3/b;->b(Landroid/net/Uri;)V

    .line 437
    .line 438
    .line 439
    iput-object v7, v8, LL3/f;->r:LU3/q;

    .line 440
    .line 441
    move-object v11, v7

    .line 442
    :cond_10
    aget-object v7, v19, v30

    .line 443
    .line 444
    if-nez v7, :cond_12

    .line 445
    .line 446
    iget v7, v3, LL3/m;->h0:I

    .line 447
    .line 448
    add-int/lit8 v7, v7, 0x1

    .line 449
    .line 450
    iput v7, v3, LL3/m;->h0:I

    .line 451
    .line 452
    new-instance v7, LL3/j;

    .line 453
    .line 454
    invoke-direct {v7, v3, v10}, LL3/j;-><init>(LL3/m;I)V

    .line 455
    .line 456
    .line 457
    aput-object v7, v19, v30

    .line 458
    .line 459
    aput-boolean v26, p4, v30

    .line 460
    .line 461
    iget-object v12, v3, LL3/m;->n0:[I

    .line 462
    .line 463
    if-eqz v12, :cond_12

    .line 464
    .line 465
    invoke-virtual {v7}, LL3/j;->b()V

    .line 466
    .line 467
    .line 468
    iget-object v7, v3, LL3/m;->n0:[I

    .line 469
    .line 470
    aget v7, v7, v10

    .line 471
    .line 472
    if-nez v6, :cond_12

    .line 473
    .line 474
    if-ltz v7, :cond_12

    .line 475
    .line 476
    iget-object v6, v3, LL3/m;->Y:[LL3/m$b;

    .line 477
    .line 478
    aget-object v6, v6, v7

    .line 479
    .line 480
    invoke-virtual {v6}, LR3/I;->p()I

    .line 481
    .line 482
    .line 483
    move-result v7

    .line 484
    if-eqz v7, :cond_11

    .line 485
    .line 486
    move/from16 v7, v26

    .line 487
    .line 488
    invoke-virtual {v6, v4, v5, v7}, LR3/I;->A(JZ)Z

    .line 489
    .line 490
    .line 491
    move-result v6

    .line 492
    if-nez v6, :cond_11

    .line 493
    .line 494
    const/4 v7, 0x1

    .line 495
    goto :goto_f

    .line 496
    :cond_11
    move/from16 v7, v16

    .line 497
    .line 498
    :goto_f
    move v6, v7

    .line 499
    :cond_12
    :goto_10
    add-int/lit8 v7, v30, 0x1

    .line 500
    .line 501
    move-object/from16 v13, v29

    .line 502
    .line 503
    move/from16 v10, v31

    .line 504
    .line 505
    const/16 v26, 0x1

    .line 506
    .line 507
    goto/16 :goto_e

    .line 508
    .line 509
    :cond_13
    move/from16 v31, v10

    .line 510
    .line 511
    move-object/from16 v32, v13

    .line 512
    .line 513
    iget v7, v3, LL3/m;->h0:I

    .line 514
    .line 515
    iget-object v10, v3, LL3/m;->L:Ljava/util/ArrayList;

    .line 516
    .line 517
    if-nez v7, :cond_16

    .line 518
    .line 519
    iget-object v7, v8, LL3/f;->r:LU3/q;

    .line 520
    .line 521
    invoke-interface {v7}, LU3/q;->getSelectedIndexInTrackGroup()I

    .line 522
    .line 523
    .line 524
    move-result v7

    .line 525
    aget-object v7, v32, v7

    .line 526
    .line 527
    invoke-virtual {v7}, LM3/m;->c()Landroid/net/Uri;

    .line 528
    .line 529
    .line 530
    move-result-object v7

    .line 531
    invoke-virtual {v12, v7}, LM3/b;->b(Landroid/net/Uri;)V

    .line 532
    .line 533
    .line 534
    move-object/from16 v7, v23

    .line 535
    .line 536
    iput-object v7, v8, LL3/f;->n:LR3/b;

    .line 537
    .line 538
    iput-object v7, v3, LL3/m;->j0:Lz3/r;

    .line 539
    .line 540
    const/4 v7, 0x1

    .line 541
    iput-boolean v7, v3, LL3/m;->u0:Z

    .line 542
    .line 543
    invoke-virtual {v10}, Ljava/util/ArrayList;->clear()V

    .line 544
    .line 545
    .line 546
    iget-object v9, v3, LL3/m;->l:LV3/j;

    .line 547
    .line 548
    invoke-virtual {v9}, LV3/j;->b()Z

    .line 549
    .line 550
    .line 551
    move-result v10

    .line 552
    if-eqz v10, :cond_15

    .line 553
    .line 554
    iget-boolean v10, v3, LL3/m;->f0:Z

    .line 555
    .line 556
    if-eqz v10, :cond_14

    .line 557
    .line 558
    iget-object v10, v3, LL3/m;->Y:[LL3/m$b;

    .line 559
    .line 560
    array-length v11, v10

    .line 561
    move/from16 v12, v16

    .line 562
    .line 563
    :goto_11
    if-ge v12, v11, :cond_14

    .line 564
    .line 565
    aget-object v13, v10, v12

    .line 566
    .line 567
    invoke-virtual {v13}, LR3/I;->j()V

    .line 568
    .line 569
    .line 570
    add-int/lit8 v12, v12, 0x1

    .line 571
    .line 572
    goto :goto_11

    .line 573
    :cond_14
    invoke-virtual {v9}, LV3/j;->a()V

    .line 574
    .line 575
    .line 576
    goto :goto_12

    .line 577
    :cond_15
    invoke-virtual {v3}, LL3/m;->x()V

    .line 578
    .line 579
    .line 580
    :goto_12
    move-object v13, v14

    .line 581
    move-object v14, v3

    .line 582
    move/from16 v3, v17

    .line 583
    .line 584
    move-object/from16 v17, v13

    .line 585
    .line 586
    move-object v13, v8

    .line 587
    move/from16 v33, v21

    .line 588
    .line 589
    move-object/from16 v34, v22

    .line 590
    .line 591
    move/from16 v36, v24

    .line 592
    .line 593
    const/16 v20, -0x1

    .line 594
    .line 595
    goto/16 :goto_17

    .line 596
    .line 597
    :cond_16
    const/4 v7, 0x1

    .line 598
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    .line 599
    .line 600
    .line 601
    move-result v10

    .line 602
    if-nez v10, :cond_1a

    .line 603
    .line 604
    invoke-static {v11, v9}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 605
    .line 606
    .line 607
    move-result v9

    .line 608
    if-nez v9, :cond_1a

    .line 609
    .line 610
    iget-boolean v9, v3, LL3/m;->v0:Z

    .line 611
    .line 612
    if-nez v9, :cond_19

    .line 613
    .line 614
    const-wide/16 v9, 0x0

    .line 615
    .line 616
    cmp-long v12, v4, v9

    .line 617
    .line 618
    if-gez v12, :cond_17

    .line 619
    .line 620
    neg-long v9, v4

    .line 621
    :cond_17
    invoke-virtual {v3}, LL3/m;->r()LL3/g;

    .line 622
    .line 623
    .line 624
    move-result-object v12

    .line 625
    move-object v13, v11

    .line 626
    invoke-virtual {v8, v12, v4, v5}, LL3/f;->b(LL3/g;J)[LS3/e;

    .line 627
    .line 628
    .line 629
    move-result-object v11

    .line 630
    move/from16 v23, v6

    .line 631
    .line 632
    move/from16 v26, v7

    .line 633
    .line 634
    move-wide v6, v9

    .line 635
    move-object v10, v8

    .line 636
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    move-object/from16 v30, v10

    .line 642
    .line 643
    iget-object v10, v3, LL3/m;->M:Ljava/util/List;

    .line 644
    .line 645
    move/from16 v35, v17

    .line 646
    .line 647
    move/from16 v33, v21

    .line 648
    .line 649
    move-object/from16 v34, v22

    .line 650
    .line 651
    move/from16 v36, v24

    .line 652
    .line 653
    const/16 v20, -0x1

    .line 654
    .line 655
    move-object/from16 v17, v14

    .line 656
    .line 657
    move-object v14, v3

    .line 658
    move-object v3, v13

    .line 659
    move-object/from16 v13, v30

    .line 660
    .line 661
    invoke-interface/range {v3 .. v11}, LU3/q;->b(JJJLjava/util/List;[LS3/e;)V

    .line 662
    .line 663
    .line 664
    iget-object v6, v12, LS3/b;->d:Lz3/r;

    .line 665
    .line 666
    iget-object v7, v13, LL3/f;->h:Lz3/N;

    .line 667
    .line 668
    invoke-virtual {v7, v6}, Lz3/N;->b(Lz3/r;)I

    .line 669
    .line 670
    .line 671
    move-result v6

    .line 672
    invoke-interface {v3}, LU3/q;->getSelectedIndexInTrackGroup()I

    .line 673
    .line 674
    .line 675
    move-result v3

    .line 676
    if-eq v3, v6, :cond_18

    .line 677
    .line 678
    const/4 v7, 0x1

    .line 679
    goto :goto_13

    .line 680
    :cond_18
    const/4 v7, 0x1

    .line 681
    goto :goto_14

    .line 682
    :cond_19
    move-object v13, v8

    .line 683
    move/from16 v35, v17

    .line 684
    .line 685
    move/from16 v33, v21

    .line 686
    .line 687
    move-object/from16 v34, v22

    .line 688
    .line 689
    move/from16 v36, v24

    .line 690
    .line 691
    const/16 v20, -0x1

    .line 692
    .line 693
    move-object/from16 v17, v14

    .line 694
    .line 695
    move-object v14, v3

    .line 696
    :goto_13
    iput-boolean v7, v14, LL3/m;->u0:Z

    .line 697
    .line 698
    move v8, v7

    .line 699
    move v9, v8

    .line 700
    goto :goto_15

    .line 701
    :cond_1a
    move/from16 v23, v6

    .line 702
    .line 703
    move-object v13, v8

    .line 704
    move/from16 v35, v17

    .line 705
    .line 706
    move/from16 v33, v21

    .line 707
    .line 708
    move-object/from16 v34, v22

    .line 709
    .line 710
    move/from16 v36, v24

    .line 711
    .line 712
    const/16 v20, -0x1

    .line 713
    .line 714
    move-object/from16 v17, v14

    .line 715
    .line 716
    move-object v14, v3

    .line 717
    :goto_14
    move/from16 v8, v23

    .line 718
    .line 719
    move/from16 v9, v28

    .line 720
    .line 721
    :goto_15
    if-eqz v8, :cond_1c

    .line 722
    .line 723
    invoke-virtual {v14, v4, v5, v9}, LL3/m;->y(JZ)Z

    .line 724
    .line 725
    .line 726
    move/from16 v6, v16

    .line 727
    .line 728
    move/from16 v3, v35

    .line 729
    .line 730
    :goto_16
    if-ge v6, v3, :cond_1d

    .line 731
    .line 732
    aget-object v9, v19, v6

    .line 733
    .line 734
    if-eqz v9, :cond_1b

    .line 735
    .line 736
    aput-boolean v7, p4, v6

    .line 737
    .line 738
    :cond_1b
    add-int/lit8 v6, v6, 0x1

    .line 739
    .line 740
    const/4 v7, 0x1

    .line 741
    goto :goto_16

    .line 742
    :cond_1c
    move/from16 v3, v35

    .line 743
    .line 744
    :cond_1d
    move v6, v8

    .line 745
    :goto_17
    iget-object v7, v14, LL3/m;->V:Ljava/util/ArrayList;

    .line 746
    .line 747
    invoke-virtual {v7}, Ljava/util/ArrayList;->clear()V

    .line 748
    .line 749
    .line 750
    move/from16 v8, v16

    .line 751
    .line 752
    :goto_18
    if-ge v8, v3, :cond_1f

    .line 753
    .line 754
    aget-object v9, v19, v8

    .line 755
    .line 756
    if-eqz v9, :cond_1e

    .line 757
    .line 758
    check-cast v9, LL3/j;

    .line 759
    .line 760
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 761
    .line 762
    .line 763
    :cond_1e
    add-int/lit8 v8, v8, 0x1

    .line 764
    .line 765
    goto :goto_18

    .line 766
    :cond_1f
    const/4 v8, 0x1

    .line 767
    iput-boolean v8, v14, LL3/m;->v0:Z

    .line 768
    .line 769
    move/from16 v7, v16

    .line 770
    .line 771
    move v8, v7

    .line 772
    :goto_19
    array-length v9, v1

    .line 773
    if-ge v7, v9, :cond_23

    .line 774
    .line 775
    aget-object v9, v19, v7

    .line 776
    .line 777
    aget v10, v29, v7

    .line 778
    .line 779
    move/from16 v11, v36

    .line 780
    .line 781
    if-ne v10, v11, :cond_20

    .line 782
    .line 783
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 784
    .line 785
    .line 786
    move-object/from16 v10, v34

    .line 787
    .line 788
    aput-object v9, v10, v7

    .line 789
    .line 790
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 791
    .line 792
    .line 793
    move-result-object v8

    .line 794
    invoke-virtual {v15, v9, v8}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 795
    .line 796
    .line 797
    const/4 v8, 0x1

    .line 798
    goto :goto_1b

    .line 799
    :cond_20
    move-object/from16 v10, v34

    .line 800
    .line 801
    aget v12, v27, v7

    .line 802
    .line 803
    if-ne v12, v11, :cond_22

    .line 804
    .line 805
    if-nez v9, :cond_21

    .line 806
    .line 807
    const/4 v9, 0x1

    .line 808
    goto :goto_1a

    .line 809
    :cond_21
    move/from16 v9, v16

    .line 810
    .line 811
    :goto_1a
    invoke-static {v9}, LF3/m;->y(Z)V

    .line 812
    .line 813
    .line 814
    :cond_22
    :goto_1b
    add-int/lit8 v7, v7, 0x1

    .line 815
    .line 816
    move-object/from16 v34, v10

    .line 817
    .line 818
    move/from16 v36, v11

    .line 819
    .line 820
    goto :goto_19

    .line 821
    :cond_23
    move-object/from16 v10, v34

    .line 822
    .line 823
    move/from16 v11, v36

    .line 824
    .line 825
    move/from16 v7, v18

    .line 826
    .line 827
    if-eqz v8, :cond_27

    .line 828
    .line 829
    aput-object v14, v17, v7

    .line 830
    .line 831
    add-int/lit8 v18, v7, 0x1

    .line 832
    .line 833
    if-nez v7, :cond_25

    .line 834
    .line 835
    const/4 v7, 0x1

    .line 836
    iput-boolean v7, v13, LL3/f;->l:Z

    .line 837
    .line 838
    if-nez v6, :cond_24

    .line 839
    .line 840
    iget-object v6, v0, LL3/i;->X:[LL3/m;

    .line 841
    .line 842
    array-length v8, v6

    .line 843
    if-eqz v8, :cond_24

    .line 844
    .line 845
    aget-object v6, v6, v16

    .line 846
    .line 847
    if-eq v14, v6, :cond_27

    .line 848
    .line 849
    :cond_24
    iget-object v6, v0, LL3/i;->l:LL3/p;

    .line 850
    .line 851
    iget-object v6, v6, LL3/p;->a:Ljava/lang/Object;

    .line 852
    .line 853
    check-cast v6, Landroid/util/SparseArray;

    .line 854
    .line 855
    invoke-virtual {v6}, Landroid/util/SparseArray;->clear()V

    .line 856
    .line 857
    .line 858
    move v9, v7

    .line 859
    goto :goto_1d

    .line 860
    :cond_25
    const/4 v7, 0x1

    .line 861
    iget v6, v0, LL3/i;->Y:I

    .line 862
    .line 863
    if-ge v11, v6, :cond_26

    .line 864
    .line 865
    move v8, v7

    .line 866
    goto :goto_1c

    .line 867
    :cond_26
    move/from16 v8, v16

    .line 868
    .line 869
    :goto_1c
    iput-boolean v8, v13, LL3/f;->l:Z

    .line 870
    .line 871
    :cond_27
    move/from16 v9, v28

    .line 872
    .line 873
    :goto_1d
    add-int/lit8 v8, v11, 0x1

    .line 874
    .line 875
    move-object v6, v10

    .line 876
    move-object/from16 v14, v17

    .line 877
    .line 878
    move-object/from16 v11, v25

    .line 879
    .line 880
    move-object/from16 v12, v27

    .line 881
    .line 882
    move-object/from16 v13, v29

    .line 883
    .line 884
    move/from16 v10, v31

    .line 885
    .line 886
    move/from16 v17, v3

    .line 887
    .line 888
    move/from16 v3, v33

    .line 889
    .line 890
    goto/16 :goto_4

    .line 891
    .line 892
    :cond_28
    move v8, v3

    .line 893
    move-object v10, v6

    .line 894
    move-object/from16 v17, v14

    .line 895
    .line 896
    move/from16 v6, v16

    .line 897
    .line 898
    move/from16 v7, v18

    .line 899
    .line 900
    invoke-static {v10, v6, v2, v6, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 901
    .line 902
    .line 903
    move-object/from16 v1, v17

    .line 904
    .line 905
    invoke-static {v1, v7}, LC3/d0;->P([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 906
    .line 907
    .line 908
    move-result-object v1

    .line 909
    check-cast v1, [LL3/m;

    .line 910
    .line 911
    iput-object v1, v0, LL3/i;->X:[LL3/m;

    .line 912
    .line 913
    invoke-static {v1}, LUf/E;->A([Ljava/lang/Object;)LUf/l0;

    .line 914
    .line 915
    .line 916
    move-result-object v1

    .line 917
    new-instance v2, LI/W;

    .line 918
    .line 919
    const/4 v3, 0x3

    .line 920
    invoke-direct {v2, v3}, LI/W;-><init>(I)V

    .line 921
    .line 922
    .line 923
    invoke-static {v2, v1}, LUf/S;->a(LTf/e;Ljava/util/List;)Ljava/util/AbstractList;

    .line 924
    .line 925
    .line 926
    move-result-object v2

    .line 927
    iget-object v3, v0, LL3/i;->x:Lcom/apple/android/music/library3/W;

    .line 928
    .line 929
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 930
    .line 931
    .line 932
    new-instance v3, LR3/h;

    .line 933
    .line 934
    invoke-direct {v3, v1, v2}, LR3/h;-><init>(Ljava/util/List;Ljava/util/List;)V

    .line 935
    .line 936
    .line 937
    iput-object v3, v0, LL3/i;->Z:LR3/h;

    .line 938
    .line 939
    return-wide v4
.end method

.method public final getBufferedPositionUs()J
    .locals 2

    .line 1
    iget-object p0, p0, LL3/i;->Z:LR3/h;

    .line 2
    .line 3
    invoke-virtual {p0}, LR3/h;->getBufferedPositionUs()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final getNextLoadPositionUs()J
    .locals 2

    .line 1
    iget-object p0, p0, LL3/i;->Z:LR3/h;

    .line 2
    .line 3
    invoke-virtual {p0}, LR3/h;->getNextLoadPositionUs()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final getTrackGroups()LR3/T;
    .locals 0

    .line 1
    iget-object p0, p0, LL3/i;->V:LR3/T;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public final h()V
    .locals 6

    .line 1
    iget-boolean v0, p0, LL3/i;->H:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v0, p0, LL3/i;->b0:Z

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, LL3/i;->b0:Z

    .line 11
    .line 12
    iget-object p0, p0, LL3/i;->W:[LL3/m;

    .line 13
    .line 14
    array-length v1, p0

    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    if-ge v2, v1, :cond_1

    .line 17
    .line 18
    aget-object v3, p0, v2

    .line 19
    .line 20
    iget v4, v3, LL3/m;->b:I

    .line 21
    .line 22
    if-ne v4, v0, :cond_0

    .line 23
    .line 24
    iget-object v3, v3, LL3/m;->d:LL3/f;

    .line 25
    .line 26
    iget-object v4, v3, LL3/f;->r:LU3/q;

    .line 27
    .line 28
    invoke-interface {v4}, LU3/q;->getSelectedIndexInTrackGroup()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    iget-object v5, v3, LL3/f;->e:[LM3/m;

    .line 33
    .line 34
    aget-object v4, v5, v4

    .line 35
    .line 36
    invoke-virtual {v4}, LM3/m;->c()Landroid/net/Uri;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    iget-object v3, v3, LL3/f;->g:LM3/b;

    .line 41
    .line 42
    invoke-virtual {v3, v4}, LM3/b;->n(Landroid/net/Uri;)Z

    .line 43
    .line 44
    .line 45
    move-result v5

    .line 46
    if-nez v5, :cond_0

    .line 47
    .line 48
    invoke-virtual {v3, v4}, LM3/b;->q(Landroid/net/Uri;)V

    .line 49
    .line 50
    .line 51
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    return-void
.end method

.method public final i(JLI3/A0;)J
    .locals 13

    .line 1
    iget-object p0, p0, LL3/i;->X:[LL3/m;

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    if-ge v1, v0, :cond_4

    .line 6
    .line 7
    aget-object v2, p0, v1

    .line 8
    .line 9
    iget v3, v2, LL3/m;->d0:I

    .line 10
    .line 11
    const/4 v4, 0x2

    .line 12
    if-ne v3, v4, :cond_3

    .line 13
    .line 14
    iget-object p0, v2, LL3/m;->d:LL3/f;

    .line 15
    .line 16
    iget-object v0, p0, LL3/f;->r:LU3/q;

    .line 17
    .line 18
    invoke-interface {v0}, LU3/q;->getSelectedIndex()I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object v1, p0, LL3/f;->e:[LM3/m;

    .line 23
    .line 24
    array-length v2, v1

    .line 25
    const/4 v3, 0x1

    .line 26
    iget-object v4, p0, LL3/f;->g:LM3/b;

    .line 27
    .line 28
    if-ge v0, v2, :cond_0

    .line 29
    .line 30
    const/4 v2, -0x1

    .line 31
    if-eq v0, v2, :cond_0

    .line 32
    .line 33
    iget-object p0, p0, LL3/f;->r:LU3/q;

    .line 34
    .line 35
    invoke-interface {p0}, LU3/q;->getSelectedIndexInTrackGroup()I

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    aget-object p0, v1, p0

    .line 40
    .line 41
    invoke-virtual {p0}, LM3/m;->c()Landroid/net/Uri;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {v4, p0, v3}, LM3/b;->g(Landroid/net/Uri;Z)LM3/d;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    const/4 p0, 0x0

    .line 51
    :goto_1
    if-eqz p0, :cond_4

    .line 52
    .line 53
    iget-object v0, p0, LM3/d;->r:LUf/E;

    .line 54
    .line 55
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_1

    .line 60
    .line 61
    goto :goto_4

    .line 62
    :cond_1
    iget-wide v1, v4, LM3/b;->U:J

    .line 63
    .line 64
    iget-wide v4, p0, LM3/d;->h:J

    .line 65
    .line 66
    sub-long/2addr v4, v1

    .line 67
    sub-long v7, p1, v4

    .line 68
    .line 69
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    invoke-static {v0, v1, v3}, LC3/d0;->d(LUf/E;Ljava/lang/Long;Z)I

    .line 74
    .line 75
    .line 76
    move-result v1

    .line 77
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    check-cast v2, LM3/d$e;

    .line 82
    .line 83
    iget-wide v9, v2, LM3/d$f;->e:J

    .line 84
    .line 85
    iget-boolean p0, p0, LM3/g;->c:Z

    .line 86
    .line 87
    if-eqz p0, :cond_2

    .line 88
    .line 89
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    sub-int/2addr p0, v3

    .line 94
    if-eq v1, p0, :cond_2

    .line 95
    .line 96
    add-int/2addr v1, v3

    .line 97
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    check-cast p0, LM3/d$e;

    .line 102
    .line 103
    iget-wide v0, p0, LM3/d$f;->e:J

    .line 104
    .line 105
    move-wide v11, v0

    .line 106
    :goto_2
    move-object/from16 v6, p3

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_2
    move-wide v11, v9

    .line 110
    goto :goto_2

    .line 111
    :goto_3
    invoke-virtual/range {v6 .. v12}, LI3/A0;->a(JJJ)J

    .line 112
    .line 113
    .line 114
    move-result-wide v0

    .line 115
    add-long/2addr v0, v4

    .line 116
    return-wide v0

    .line 117
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 118
    .line 119
    goto :goto_0

    .line 120
    :cond_4
    :goto_4
    return-wide p1
.end method

.method public final isLoading()Z
    .locals 0

    .line 1
    iget-object p0, p0, LL3/i;->Z:LR3/h;

    .line 2
    .line 3
    invoke-virtual {p0}, LR3/h;->isLoading()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final maybeThrowPrepareError()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p0, p0, LL3/i;->W:[LL3/m;

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    if-ge v1, v0, :cond_2

    .line 6
    .line 7
    aget-object v2, p0, v1

    .line 8
    .line 9
    invoke-virtual {v2}, LL3/m;->v()V

    .line 10
    .line 11
    .line 12
    iget-boolean v3, v2, LL3/m;->w0:Z

    .line 13
    .line 14
    if-eqz v3, :cond_1

    .line 15
    .line 16
    iget-boolean v2, v2, LL3/m;->g0:Z

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    const-string p0, "Loading finished before preparation is complete."

    .line 22
    .line 23
    const/4 v0, 0x0

    .line 24
    invoke-static {v0, p0}, Lz3/B;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lz3/B;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    throw p0

    .line 29
    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_2
    return-void
.end method

.method public final onPlaylistChanged()V
    .locals 12

    .line 1
    iget-object v0, p0, LL3/i;->W:[LL3/m;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v3, v1, :cond_7

    .line 7
    .line 8
    aget-object v4, v0, v3

    .line 9
    .line 10
    iget-object v5, v4, LL3/m;->L:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v6

    .line 16
    if-eqz v6, :cond_0

    .line 17
    .line 18
    goto/16 :goto_4

    .line 19
    .line 20
    :cond_0
    invoke-static {v5}, LRe/M;->d(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v5

    .line 24
    check-cast v5, LL3/g;

    .line 25
    .line 26
    iget-object v6, v4, LL3/m;->d:LL3/f;

    .line 27
    .line 28
    invoke-virtual {v6, v5}, LL3/f;->c(LL3/g;)I

    .line 29
    .line 30
    .line 31
    move-result v7

    .line 32
    const/4 v8, 0x1

    .line 33
    if-ne v7, v8, :cond_4

    .line 34
    .line 35
    invoke-virtual {v5}, LL3/g;->c()Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-nez v4, :cond_6

    .line 40
    .line 41
    const/4 v4, -0x1

    .line 42
    iget v7, v5, LL3/g;->o:I

    .line 43
    .line 44
    if-eq v7, v4, :cond_1

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    move v8, v2

    .line 48
    :goto_1
    invoke-static {v8}, LF3/m;->y(Z)V

    .line 49
    .line 50
    .line 51
    iget-object v4, v6, LL3/f;->g:LM3/b;

    .line 52
    .line 53
    iget-object v6, v5, LL3/g;->m:Landroid/net/Uri;

    .line 54
    .line 55
    invoke-virtual {v4, v6, v2}, LM3/b;->g(Landroid/net/Uri;Z)LM3/d;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    iget-wide v8, v5, LS3/d;->j:J

    .line 63
    .line 64
    iget-wide v10, v4, LM3/d;->k:J

    .line 65
    .line 66
    sub-long/2addr v8, v10

    .line 67
    long-to-int v6, v8

    .line 68
    if-gez v6, :cond_2

    .line 69
    .line 70
    const-wide/16 v6, 0x0

    .line 71
    .line 72
    goto :goto_3

    .line 73
    :cond_2
    iget-object v8, v4, LM3/d;->r:LUf/E;

    .line 74
    .line 75
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 76
    .line 77
    .line 78
    move-result v9

    .line 79
    if-ge v6, v9, :cond_3

    .line 80
    .line 81
    invoke-interface {v8, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    check-cast v4, LM3/d$e;

    .line 86
    .line 87
    iget-object v4, v4, LM3/d$e;->y:LUf/E;

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_3
    iget-object v4, v4, LM3/d;->s:LUf/E;

    .line 91
    .line 92
    :goto_2
    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v4

    .line 96
    check-cast v4, LM3/d$c;

    .line 97
    .line 98
    iget-wide v6, v4, LM3/d$f;->c:J

    .line 99
    .line 100
    :goto_3
    iput-wide v6, v5, LL3/g;->K:J

    .line 101
    .line 102
    goto :goto_4

    .line 103
    :cond_4
    if-nez v7, :cond_5

    .line 104
    .line 105
    iget-object v6, v4, LL3/m;->U:Landroid/os/Handler;

    .line 106
    .line 107
    new-instance v7, LJ4/E1;

    .line 108
    .line 109
    const/4 v8, 0x2

    .line 110
    invoke-direct {v7, v4, v8, v5}, LJ4/E1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v6, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 114
    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_5
    const/4 v5, 0x2

    .line 118
    if-ne v7, v5, :cond_6

    .line 119
    .line 120
    iget-boolean v5, v4, LL3/m;->w0:Z

    .line 121
    .line 122
    if-nez v5, :cond_6

    .line 123
    .line 124
    iget-object v4, v4, LL3/m;->l:LV3/j;

    .line 125
    .line 126
    invoke-virtual {v4}, LV3/j;->b()Z

    .line 127
    .line 128
    .line 129
    move-result v5

    .line 130
    if-eqz v5, :cond_6

    .line 131
    .line 132
    invoke-virtual {v4}, LV3/j;->a()V

    .line 133
    .line 134
    .line 135
    :cond_6
    :goto_4
    add-int/lit8 v3, v3, 0x1

    .line 136
    .line 137
    goto/16 :goto_0

    .line 138
    .line 139
    :cond_7
    iget-object v0, p0, LL3/i;->T:LR3/u$a;

    .line 140
    .line 141
    invoke-interface {v0, p0}, LR3/K$a;->c(LR3/K;)V

    .line 142
    .line 143
    .line 144
    return-void
.end method

.method public final readDiscontinuity()J
    .locals 2

    .line 1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    return-wide v0
.end method

.method public final reevaluateBuffer(J)V
    .locals 0

    .line 1
    iget-object p0, p0, LL3/i;->Z:LR3/h;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LR3/h;->reevaluateBuffer(J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final seekToUs(J)J
    .locals 4

    .line 1
    iget-object v0, p0, LL3/i;->X:[LL3/m;

    .line 2
    .line 3
    array-length v1, v0

    .line 4
    if-lez v1, :cond_1

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    aget-object v0, v0, v1

    .line 8
    .line 9
    invoke-virtual {v0, p1, p2, v1}, LL3/m;->y(JZ)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    :goto_0
    iget-object v2, p0, LL3/i;->X:[LL3/m;

    .line 15
    .line 16
    array-length v3, v2

    .line 17
    if-ge v1, v3, :cond_0

    .line 18
    .line 19
    aget-object v2, v2, v1

    .line 20
    .line 21
    invoke-virtual {v2, p1, p2, v0}, LL3/m;->y(JZ)Z

    .line 22
    .line 23
    .line 24
    add-int/lit8 v1, v1, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    if-eqz v0, :cond_1

    .line 28
    .line 29
    iget-object p0, p0, LL3/i;->l:LL3/p;

    .line 30
    .line 31
    iget-object p0, p0, LL3/p;->a:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast p0, Landroid/util/SparseArray;

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/util/SparseArray;->clear()V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-wide p1
.end method
