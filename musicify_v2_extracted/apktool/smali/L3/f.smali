.class public final LL3/f;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LL3/f$d;,
        LL3/f$b;,
        LL3/f$e;,
        LL3/f$a;,
        LL3/f$c;
    }
.end annotation


# instance fields
.field public final a:LL3/d;

.field public final b:LF3/f;

.field public final c:LF3/f;

.field public final d:LL3/p;

.field public final e:[LM3/m;

.field public final f:[Lz3/r;

.field public final g:LM3/b;

.field public final h:Lz3/N;

.field public final i:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz3/r;",
            ">;"
        }
    .end annotation
.end field

.field public final j:LAk/s;

.field public final k:LJ3/R0;

.field public l:Z

.field public m:[B

.field public n:LR3/b;

.field public o:Landroid/net/Uri;

.field public p:Landroid/net/Uri;

.field public q:Z

.field public r:LU3/q;

.field public s:J


# direct methods
.method public constructor <init>(LL3/d;LM3/b;[LM3/m;[Lz3/r;LL3/c;LF3/C;LL3/p;Ljava/util/List;LJ3/R0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LL3/f;->a:LL3/d;

    .line 5
    .line 6
    iput-object p2, p0, LL3/f;->g:LM3/b;

    .line 7
    .line 8
    iput-object p3, p0, LL3/f;->e:[LM3/m;

    .line 9
    .line 10
    iput-object p4, p0, LL3/f;->f:[Lz3/r;

    .line 11
    .line 12
    iput-object p7, p0, LL3/f;->d:LL3/p;

    .line 13
    .line 14
    iput-object p8, p0, LL3/f;->i:Ljava/util/List;

    .line 15
    .line 16
    iput-object p9, p0, LL3/f;->k:LJ3/R0;

    .line 17
    .line 18
    new-instance p1, LAk/s;

    .line 19
    .line 20
    invoke-direct {p1}, LAk/s;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, LL3/f;->j:LAk/s;

    .line 24
    .line 25
    sget-object p1, LC3/d0;->f:[B

    .line 26
    .line 27
    iput-object p1, p0, LL3/f;->m:[B

    .line 28
    .line 29
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    iput-wide p1, p0, LL3/f;->s:J

    .line 35
    .line 36
    iget-object p1, p5, LL3/c;->a:LF3/f$a;

    .line 37
    .line 38
    invoke-interface {p1}, LF3/f$a;->createDataSource()LF3/f;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, LL3/f;->b:LF3/f;

    .line 43
    .line 44
    if-eqz p6, :cond_0

    .line 45
    .line 46
    invoke-interface {p1, p6}, LF3/f;->a(LF3/C;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    iget-object p1, p5, LL3/c;->a:LF3/f$a;

    .line 50
    .line 51
    invoke-interface {p1}, LF3/f$a;->createDataSource()LF3/f;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iput-object p1, p0, LL3/f;->c:LF3/f;

    .line 56
    .line 57
    new-instance p1, Lz3/N;

    .line 58
    .line 59
    const-string p2, ""

    .line 60
    .line 61
    invoke-direct {p1, p2, p4}, Lz3/N;-><init>(Ljava/lang/String;[Lz3/r;)V

    .line 62
    .line 63
    .line 64
    iput-object p1, p0, LL3/f;->h:Lz3/N;

    .line 65
    .line 66
    new-instance p1, Ljava/util/ArrayList;

    .line 67
    .line 68
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 69
    .line 70
    .line 71
    const/4 p2, 0x0

    .line 72
    move p5, p2

    .line 73
    :goto_0
    array-length p6, p3

    .line 74
    if-ge p5, p6, :cond_2

    .line 75
    .line 76
    aget-object p6, p4, p5

    .line 77
    .line 78
    iget p6, p6, Lz3/r;->f:I

    .line 79
    .line 80
    and-int/lit16 p6, p6, 0x4000

    .line 81
    .line 82
    if-nez p6, :cond_1

    .line 83
    .line 84
    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 85
    .line 86
    .line 87
    move-result-object p6

    .line 88
    invoke-virtual {p1, p6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 89
    .line 90
    .line 91
    :cond_1
    add-int/lit8 p5, p5, 0x1

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_2
    new-instance p3, LL3/f$d;

    .line 95
    .line 96
    iget-object p4, p0, LL3/f;->h:Lz3/N;

    .line 97
    .line 98
    invoke-static {p1}, LYf/b;->n1(Ljava/util/Collection;)[I

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-direct {p3, p4, p1}, LU3/c;-><init>(Lz3/N;[I)V

    .line 103
    .line 104
    .line 105
    aget p1, p1, p2

    .line 106
    .line 107
    iget-object p4, p4, Lz3/N;->d:[Lz3/r;

    .line 108
    .line 109
    aget-object p1, p4, p1

    .line 110
    .line 111
    :goto_1
    iget p4, p3, LU3/c;->b:I

    .line 112
    .line 113
    if-ge p2, p4, :cond_4

    .line 114
    .line 115
    iget-object p4, p3, LU3/c;->d:[Lz3/r;

    .line 116
    .line 117
    aget-object p4, p4, p2

    .line 118
    .line 119
    if-ne p4, p1, :cond_3

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_3
    add-int/lit8 p2, p2, 0x1

    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_4
    const/4 p2, -0x1

    .line 126
    :goto_2
    iput p2, p3, LL3/f$d;->g:I

    .line 127
    .line 128
    iput-object p3, p0, LL3/f;->r:LU3/q;

    .line 129
    .line 130
    return-void
.end method

.method public static f(LM3/d;JI)LL3/f$e;
    .locals 7

    .line 1
    iget-wide v0, p0, LM3/d;->k:J

    .line 2
    .line 3
    sub-long v0, p1, v0

    .line 4
    .line 5
    long-to-int v0, v0

    .line 6
    iget-object v1, p0, LM3/d;->r:LUf/E;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, -0x1

    .line 14
    iget-object p0, p0, LM3/d;->s:LUf/E;

    .line 15
    .line 16
    if-ne v0, v2, :cond_1

    .line 17
    .line 18
    if-eq p3, v4, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move p3, v3

    .line 22
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-ge p3, v0, :cond_5

    .line 27
    .line 28
    new-instance v0, LL3/f$e;

    .line 29
    .line 30
    invoke-interface {p0, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    check-cast p0, LM3/d$f;

    .line 35
    .line 36
    invoke-direct {v0, p0, p1, p2, p3}, LL3/f$e;-><init>(LM3/d$f;JI)V

    .line 37
    .line 38
    .line 39
    return-object v0

    .line 40
    :cond_1
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, LM3/d$e;

    .line 45
    .line 46
    if-ne p3, v4, :cond_2

    .line 47
    .line 48
    new-instance p0, LL3/f$e;

    .line 49
    .line 50
    invoke-direct {p0, v2, p1, p2, v4}, LL3/f$e;-><init>(LM3/d$f;JI)V

    .line 51
    .line 52
    .line 53
    return-object p0

    .line 54
    :cond_2
    iget-object v5, v2, LM3/d$e;->y:LUf/E;

    .line 55
    .line 56
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    if-ge p3, v5, :cond_3

    .line 61
    .line 62
    new-instance p0, LL3/f$e;

    .line 63
    .line 64
    iget-object v0, v2, LM3/d$e;->y:LUf/E;

    .line 65
    .line 66
    invoke-interface {v0, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, LM3/d$f;

    .line 71
    .line 72
    invoke-direct {p0, v0, p1, p2, p3}, LL3/f$e;-><init>(LM3/d$f;JI)V

    .line 73
    .line 74
    .line 75
    return-object p0

    .line 76
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 77
    .line 78
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 79
    .line 80
    .line 81
    move-result p3

    .line 82
    const-wide/16 v5, 0x1

    .line 83
    .line 84
    if-ge v0, p3, :cond_4

    .line 85
    .line 86
    new-instance p0, LL3/f$e;

    .line 87
    .line 88
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p3

    .line 92
    check-cast p3, LM3/d$f;

    .line 93
    .line 94
    add-long/2addr p1, v5

    .line 95
    invoke-direct {p0, p3, p1, p2, v4}, LL3/f$e;-><init>(LM3/d$f;JI)V

    .line 96
    .line 97
    .line 98
    return-object p0

    .line 99
    :cond_4
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 100
    .line 101
    .line 102
    move-result p3

    .line 103
    if-nez p3, :cond_5

    .line 104
    .line 105
    new-instance p3, LL3/f$e;

    .line 106
    .line 107
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    check-cast p0, LM3/d$f;

    .line 112
    .line 113
    add-long/2addr p1, v5

    .line 114
    invoke-direct {p3, p0, p1, p2, v3}, LL3/f$e;-><init>(LM3/d$f;JI)V

    .line 115
    .line 116
    .line 117
    return-object p3

    .line 118
    :cond_5
    const/4 p0, 0x0

    .line 119
    return-object p0
.end method


# virtual methods
.method public final a(Landroid/net/Uri;)LV3/i$a;
    .locals 6

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-object v2, p0, LL3/f;->g:LM3/b;

    .line 6
    .line 7
    invoke-virtual {v2, p1}, LM3/b;->h(Landroid/net/Uri;)LM3/m;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget-object p1, p1, LM3/m;->b:Ljava/util/HashMap;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/util/HashMap;->size()I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    invoke-virtual {p1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-static {p1}, LUf/L;->y(Ljava/util/Collection;)LUf/L;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, LUf/C;->r()LUf/z0;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const/4 v4, 0x0

    .line 33
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    if-eqz v5, :cond_1

    .line 38
    .line 39
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    check-cast v5, Landroid/net/Uri;

    .line 44
    .line 45
    invoke-virtual {v2, v5, v0, v1}, LM3/b;->m(Landroid/net/Uri;J)Z

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    if-eqz v5, :cond_0

    .line 50
    .line 51
    add-int/lit8 v4, v4, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_1
    iget-object p1, p0, LL3/f;->r:LU3/q;

    .line 55
    .line 56
    invoke-interface {p1}, LU3/u;->length()I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    new-instance v2, LV3/i$a;

    .line 61
    .line 62
    invoke-virtual {p0, v0, v1}, LL3/f;->d(J)I

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    invoke-direct {v2, v3, v4, p1, p0}, LV3/i$a;-><init>(IIII)V

    .line 67
    .line 68
    .line 69
    return-object v2
.end method

.method public final b(LL3/g;J)[LS3/e;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v8, 0x1

    .line 6
    const/4 v9, -0x1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    move v10, v9

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object v2, v0, LL3/f;->h:Lz3/N;

    .line 12
    .line 13
    iget-object v3, v1, LS3/b;->d:Lz3/r;

    .line 14
    .line 15
    invoke-virtual {v2, v3}, Lz3/N;->b(Lz3/r;)I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    move v10, v2

    .line 20
    :goto_0
    iget-object v2, v0, LL3/f;->r:LU3/q;

    .line 21
    .line 22
    invoke-interface {v2}, LU3/u;->length()I

    .line 23
    .line 24
    .line 25
    move-result v11

    .line 26
    new-array v12, v11, [LS3/e;

    .line 27
    .line 28
    const/4 v13, 0x0

    .line 29
    move v14, v13

    .line 30
    :goto_1
    if-ge v14, v11, :cond_b

    .line 31
    .line 32
    iget-object v2, v0, LL3/f;->r:LU3/q;

    .line 33
    .line 34
    invoke-interface {v2, v14}, LU3/u;->getIndexInTrackGroup(I)I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    iget-object v3, v0, LL3/f;->e:[LM3/m;

    .line 39
    .line 40
    aget-object v3, v3, v2

    .line 41
    .line 42
    invoke-virtual {v3}, LM3/m;->c()Landroid/net/Uri;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    iget-object v4, v0, LL3/f;->g:LM3/b;

    .line 47
    .line 48
    invoke-virtual {v4, v3}, LM3/b;->n(Landroid/net/Uri;)Z

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    if-nez v5, :cond_1

    .line 53
    .line 54
    sget-object v2, LS3/e;->a:LS3/e$a;

    .line 55
    .line 56
    aput-object v2, v12, v14

    .line 57
    .line 58
    move v15, v14

    .line 59
    goto/16 :goto_7

    .line 60
    .line 61
    :cond_1
    invoke-virtual {v4, v3, v13}, LM3/b;->g(Landroid/net/Uri;Z)LM3/d;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    iget-wide v4, v4, LM3/b;->U:J

    .line 69
    .line 70
    iget-wide v6, v3, LM3/d;->h:J

    .line 71
    .line 72
    sub-long v4, v6, v4

    .line 73
    .line 74
    if-eq v2, v10, :cond_2

    .line 75
    .line 76
    move v2, v8

    .line 77
    :goto_2
    move-wide/from16 v6, p2

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_2
    move v2, v13

    .line 81
    goto :goto_2

    .line 82
    :goto_3
    invoke-virtual/range {v0 .. v7}, LL3/f;->e(LL3/g;ZLM3/d;JJ)Landroid/util/Pair;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    iget-object v0, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 87
    .line 88
    check-cast v0, Ljava/lang/Long;

    .line 89
    .line 90
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 91
    .line 92
    .line 93
    move-result-wide v0

    .line 94
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast v2, Ljava/lang/Integer;

    .line 97
    .line 98
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    new-instance v6, LL3/f$c;

    .line 103
    .line 104
    move v15, v14

    .line 105
    iget-wide v13, v3, LM3/d;->k:J

    .line 106
    .line 107
    sub-long/2addr v0, v13

    .line 108
    long-to-int v0, v0

    .line 109
    if-ltz v0, :cond_a

    .line 110
    .line 111
    iget-object v1, v3, LM3/d;->r:LUf/E;

    .line 112
    .line 113
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 114
    .line 115
    .line 116
    move-result v13

    .line 117
    if-ge v13, v0, :cond_3

    .line 118
    .line 119
    goto :goto_5

    .line 120
    :cond_3
    new-instance v13, Ljava/util/ArrayList;

    .line 121
    .line 122
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 123
    .line 124
    .line 125
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 126
    .line 127
    .line 128
    move-result v14

    .line 129
    if-ge v0, v14, :cond_7

    .line 130
    .line 131
    if-eq v2, v9, :cond_6

    .line 132
    .line 133
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v14

    .line 137
    check-cast v14, LM3/d$e;

    .line 138
    .line 139
    if-nez v2, :cond_4

    .line 140
    .line 141
    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_4
    iget-object v7, v14, LM3/d$e;->y:LUf/E;

    .line 146
    .line 147
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 148
    .line 149
    .line 150
    move-result v7

    .line 151
    if-ge v2, v7, :cond_5

    .line 152
    .line 153
    iget-object v7, v14, LM3/d$e;->y:LUf/E;

    .line 154
    .line 155
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 156
    .line 157
    .line 158
    move-result v14

    .line 159
    invoke-interface {v7, v2, v14}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 164
    .line 165
    .line 166
    :cond_5
    :goto_4
    add-int/2addr v0, v8

    .line 167
    :cond_6
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 168
    .line 169
    .line 170
    move-result v2

    .line 171
    invoke-interface {v1, v0, v2}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-virtual {v13, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 176
    .line 177
    .line 178
    const/4 v2, 0x0

    .line 179
    :cond_7
    iget-wide v0, v3, LM3/d;->n:J

    .line 180
    .line 181
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    cmp-long v0, v0, v16

    .line 187
    .line 188
    if-eqz v0, :cond_9

    .line 189
    .line 190
    if-ne v2, v9, :cond_8

    .line 191
    .line 192
    const/4 v2, 0x0

    .line 193
    :cond_8
    iget-object v0, v3, LM3/d;->s:LUf/E;

    .line 194
    .line 195
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 196
    .line 197
    .line 198
    move-result v1

    .line 199
    if-ge v2, v1, :cond_9

    .line 200
    .line 201
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 202
    .line 203
    .line 204
    move-result v1

    .line 205
    invoke-interface {v0, v2, v1}, Ljava/util/List;->subList(II)Ljava/util/List;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-virtual {v13, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 210
    .line 211
    .line 212
    :cond_9
    invoke-static {v13}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 213
    .line 214
    .line 215
    move-result-object v0

    .line 216
    goto :goto_6

    .line 217
    :cond_a
    :goto_5
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 218
    .line 219
    sget-object v0, LUf/l0;->e:LUf/l0;

    .line 220
    .line 221
    :goto_6
    invoke-direct {v6, v4, v5, v0}, LL3/f$c;-><init>(JLjava/util/List;)V

    .line 222
    .line 223
    .line 224
    aput-object v6, v12, v15

    .line 225
    .line 226
    :goto_7
    add-int/lit8 v14, v15, 0x1

    .line 227
    .line 228
    move-object/from16 v0, p0

    .line 229
    .line 230
    move-object/from16 v1, p1

    .line 231
    .line 232
    const/4 v13, 0x0

    .line 233
    goto/16 :goto_1

    .line 234
    .line 235
    :cond_b
    return-object v12
.end method

.method public final c(LL3/g;)I
    .locals 6

    .line 1
    iget v0, p1, LL3/g;->o:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    goto :goto_1

    .line 7
    :cond_0
    iget-object p0, p0, LL3/f;->g:LM3/b;

    .line 8
    .line 9
    iget-object v0, p1, LL3/g;->m:Landroid/net/Uri;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-virtual {p0, v0, v1}, LM3/b;->g(Landroid/net/Uri;Z)LM3/d;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    .line 18
    .line 19
    iget-wide v2, p1, LS3/d;->j:J

    .line 20
    .line 21
    iget-wide v4, p0, LM3/d;->k:J

    .line 22
    .line 23
    sub-long/2addr v2, v4

    .line 24
    long-to-int v0, v2

    .line 25
    if-gez v0, :cond_1

    .line 26
    .line 27
    goto :goto_1

    .line 28
    :cond_1
    iget-object v2, p0, LM3/d;->r:LUf/E;

    .line 29
    .line 30
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-ge v0, v3, :cond_2

    .line 35
    .line 36
    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    check-cast v0, LM3/d$e;

    .line 41
    .line 42
    iget-object v0, v0, LM3/d$e;->y:LUf/E;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    iget-object v0, p0, LM3/d;->s:LUf/E;

    .line 46
    .line 47
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    iget v3, p1, LL3/g;->o:I

    .line 52
    .line 53
    if-lt v3, v2, :cond_3

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_3
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    check-cast v0, LM3/d$c;

    .line 61
    .line 62
    iget-boolean v2, v0, LM3/d$c;->y:Z

    .line 63
    .line 64
    if-eqz v2, :cond_4

    .line 65
    .line 66
    return v1

    .line 67
    :cond_4
    iget-object p0, p0, LM3/g;->a:Ljava/lang/String;

    .line 68
    .line 69
    iget-object v0, v0, LM3/d$f;->a:Ljava/lang/String;

    .line 70
    .line 71
    invoke-static {p0, v0}, LC3/V;->c(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-static {p0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    iget-object p1, p1, LS3/b;->b:LF3/n;

    .line 80
    .line 81
    iget-object p1, p1, LF3/n;->a:Landroid/net/Uri;

    .line 82
    .line 83
    invoke-static {p0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    if-eqz p0, :cond_5

    .line 88
    .line 89
    :goto_1
    const/4 p0, 0x1

    .line 90
    return p0

    .line 91
    :cond_5
    :goto_2
    const/4 p0, 0x2

    .line 92
    return p0
.end method

.method public final d(J)I
    .locals 6

    .line 1
    iget-object v0, p0, LL3/f;->r:LU3/q;

    .line 2
    .line 3
    invoke-interface {v0}, LU3/u;->length()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    move v3, v2

    .line 9
    :goto_0
    if-ge v2, v1, :cond_2

    .line 10
    .line 11
    invoke-interface {v0, v2}, LU3/u;->getIndexInTrackGroup(I)I

    .line 12
    .line 13
    .line 14
    move-result v4

    .line 15
    invoke-interface {v0, v2, p1, p2}, LU3/q;->a(IJ)Z

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    if-nez v5, :cond_0

    .line 20
    .line 21
    iget-object v5, p0, LL3/f;->e:[LM3/m;

    .line 22
    .line 23
    aget-object v4, v5, v4

    .line 24
    .line 25
    iget-object v5, p0, LL3/f;->g:LM3/b;

    .line 26
    .line 27
    invoke-virtual {v5, v4, p1, p2}, LM3/b;->l(LM3/m;J)Z

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 34
    .line 35
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    return v3
.end method

.method public final e(LL3/g;ZLM3/d;JJ)Landroid/util/Pair;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL3/g;",
            "Z",
            "LM3/d;",
            "JJ)",
            "Landroid/util/Pair<",
            "Ljava/lang/Long;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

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
    const/4 v3, -0x1

    .line 8
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v4

    .line 12
    const-wide/16 v5, 0x1

    .line 13
    .line 14
    const/4 v7, 0x1

    .line 15
    if-eqz v1, :cond_5

    .line 16
    .line 17
    if-eqz p2, :cond_0

    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_0
    iget-boolean v0, v1, LL3/g;->H:Z

    .line 21
    .line 22
    iget-wide v8, v1, LS3/d;->j:J

    .line 23
    .line 24
    iget v1, v1, LL3/g;->o:I

    .line 25
    .line 26
    if-eqz v0, :cond_4

    .line 27
    .line 28
    new-instance v0, Landroid/util/Pair;

    .line 29
    .line 30
    if-ne v1, v3, :cond_2

    .line 31
    .line 32
    const-wide/16 v10, -0x1

    .line 33
    .line 34
    cmp-long v2, v8, v10

    .line 35
    .line 36
    if-eqz v2, :cond_1

    .line 37
    .line 38
    add-long/2addr v8, v5

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    move-wide v8, v10

    .line 41
    :cond_2
    :goto_0
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    if-ne v1, v3, :cond_3

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_3
    add-int/lit8 v3, v1, 0x1

    .line 49
    .line 50
    :goto_1
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-direct {v0, v2, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    return-object v0

    .line 58
    :cond_4
    new-instance v0, Landroid/util/Pair;

    .line 59
    .line 60
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-direct {v0, v2, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    return-object v0

    .line 72
    :cond_5
    :goto_2
    iget-wide v8, v2, LM3/d;->u:J

    .line 73
    .line 74
    add-long v8, p4, v8

    .line 75
    .line 76
    if-eqz v1, :cond_7

    .line 77
    .line 78
    iget-boolean v10, v0, LL3/f;->q:Z

    .line 79
    .line 80
    if-eqz v10, :cond_6

    .line 81
    .line 82
    goto :goto_3

    .line 83
    :cond_6
    iget-wide v10, v1, LS3/b;->g:J

    .line 84
    .line 85
    goto :goto_4

    .line 86
    :cond_7
    :goto_3
    move-wide/from16 v10, p6

    .line 87
    .line 88
    :goto_4
    iget-boolean v12, v2, LM3/d;->o:Z

    .line 89
    .line 90
    iget-wide v13, v2, LM3/d;->k:J

    .line 91
    .line 92
    iget-object v15, v2, LM3/d;->r:LUf/E;

    .line 93
    .line 94
    if-nez v12, :cond_8

    .line 95
    .line 96
    cmp-long v8, v10, v8

    .line 97
    .line 98
    if-ltz v8, :cond_8

    .line 99
    .line 100
    new-instance v0, Landroid/util/Pair;

    .line 101
    .line 102
    invoke-interface {v15}, Ljava/util/List;->size()I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    int-to-long v1, v1

    .line 107
    add-long/2addr v13, v1

    .line 108
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-direct {v0, v1, v4}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    return-object v0

    .line 116
    :cond_8
    sub-long v10, v10, p4

    .line 117
    .line 118
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 119
    .line 120
    .line 121
    move-result-object v8

    .line 122
    iget-object v0, v0, LL3/f;->g:LM3/b;

    .line 123
    .line 124
    iget-boolean v9, v0, LM3/b;->T:Z

    .line 125
    .line 126
    const/4 v12, 0x0

    .line 127
    if-eqz v9, :cond_a

    .line 128
    .line 129
    if-nez v1, :cond_9

    .line 130
    .line 131
    goto :goto_5

    .line 132
    :cond_9
    move v7, v12

    .line 133
    :cond_a
    :goto_5
    invoke-static {v15, v8, v7}, LC3/d0;->d(LUf/E;Ljava/lang/Long;Z)I

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    int-to-long v7, v1

    .line 138
    add-long/2addr v7, v13

    .line 139
    iget-boolean v0, v0, LM3/b;->T:Z

    .line 140
    .line 141
    if-nez v0, :cond_b

    .line 142
    .line 143
    new-instance v0, Landroid/util/Pair;

    .line 144
    .line 145
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-direct {v0, v1, v4}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    return-object v0

    .line 153
    :cond_b
    if-ltz v1, :cond_f

    .line 154
    .line 155
    invoke-interface {v15}, Ljava/util/List;->isEmpty()Z

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    iget-object v2, v2, LM3/d;->s:LUf/E;

    .line 160
    .line 161
    if-nez v0, :cond_c

    .line 162
    .line 163
    invoke-interface {v15, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    check-cast v0, LM3/d$e;

    .line 168
    .line 169
    iget-wide v13, v0, LM3/d$f;->e:J

    .line 170
    .line 171
    iget-wide v3, v0, LM3/d$f;->c:J

    .line 172
    .line 173
    add-long/2addr v13, v3

    .line 174
    cmp-long v3, v10, v13

    .line 175
    .line 176
    if-gez v3, :cond_c

    .line 177
    .line 178
    iget-object v0, v0, LM3/d$e;->y:LUf/E;

    .line 179
    .line 180
    goto :goto_6

    .line 181
    :cond_c
    move-object v0, v2

    .line 182
    :goto_6
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    if-ge v12, v3, :cond_f

    .line 187
    .line 188
    invoke-interface {v0, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    check-cast v3, LM3/d$c;

    .line 193
    .line 194
    iget-wide v13, v3, LM3/d$f;->e:J

    .line 195
    .line 196
    iget-wide v5, v3, LM3/d$f;->c:J

    .line 197
    .line 198
    add-long/2addr v13, v5

    .line 199
    cmp-long v4, v10, v13

    .line 200
    .line 201
    if-gez v4, :cond_e

    .line 202
    .line 203
    iget-boolean v3, v3, LM3/d$c;->x:Z

    .line 204
    .line 205
    if-eqz v3, :cond_f

    .line 206
    .line 207
    if-ne v0, v2, :cond_d

    .line 208
    .line 209
    invoke-interface {v15}, Ljava/util/List;->isEmpty()Z

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    if-nez v0, :cond_d

    .line 214
    .line 215
    const-wide/16 v5, 0x1

    .line 216
    .line 217
    goto :goto_7

    .line 218
    :cond_d
    const-wide/16 v5, 0x0

    .line 219
    .line 220
    :goto_7
    add-long/2addr v7, v5

    .line 221
    move v3, v12

    .line 222
    goto :goto_8

    .line 223
    :cond_e
    add-int/lit8 v12, v12, 0x1

    .line 224
    .line 225
    const-wide/16 v5, 0x1

    .line 226
    .line 227
    goto :goto_6

    .line 228
    :cond_f
    const/4 v3, -0x1

    .line 229
    :goto_8
    new-instance v0, Landroid/util/Pair;

    .line 230
    .line 231
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 236
    .line 237
    .line 238
    move-result-object v2

    .line 239
    invoke-direct {v0, v1, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 240
    .line 241
    .line 242
    return-object v0
.end method

.method public final g(Landroid/net/Uri;IZ)LL3/f$a;
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    iget-object v2, p0, LL3/f;->j:LAk/s;

    .line 6
    .line 7
    iget-object v3, v2, LAk/s;->a:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v3, LL3/e;

    .line 10
    .line 11
    invoke-virtual {v3, p1}, Ljava/util/AbstractMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    check-cast v3, [B

    .line 16
    .line 17
    if-eqz v3, :cond_1

    .line 18
    .line 19
    iget-object p0, v2, LAk/s;->a:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast p0, LL3/e;

    .line 22
    .line 23
    invoke-virtual {p0, p1, v3}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    check-cast p0, [B

    .line 28
    .line 29
    return-object v0

    .line 30
    :cond_1
    sget-object v12, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 31
    .line 32
    new-instance v0, LF3/n;

    .line 33
    .line 34
    const/4 v10, 0x0

    .line 35
    const/4 v11, 0x1

    .line 36
    const-wide/16 v4, 0x0

    .line 37
    .line 38
    const/4 v2, 0x1

    .line 39
    const/4 v3, 0x0

    .line 40
    const-wide/16 v6, 0x0

    .line 41
    .line 42
    const-wide/16 v8, -0x1

    .line 43
    .line 44
    move-object v1, p1

    .line 45
    invoke-direct/range {v0 .. v12}, LF3/n;-><init>(Landroid/net/Uri;I[BJJJLjava/lang/String;ILjava/util/Map;)V

    .line 46
    .line 47
    .line 48
    move-object v2, v0

    .line 49
    new-instance v0, LL3/f$a;

    .line 50
    .line 51
    iget-object v1, p0, LL3/f;->f:[Lz3/r;

    .line 52
    .line 53
    aget-object v4, v1, p2

    .line 54
    .line 55
    iget-object v1, p0, LL3/f;->r:LU3/q;

    .line 56
    .line 57
    invoke-interface {v1}, LU3/q;->getSelectionReason()I

    .line 58
    .line 59
    .line 60
    move-result v5

    .line 61
    iget-object v1, p0, LL3/f;->r:LU3/q;

    .line 62
    .line 63
    invoke-interface {v1}, LU3/q;->getSelectionData()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    iget-object v11, p0, LL3/f;->m:[B

    .line 68
    .line 69
    iget-object v1, p0, LL3/f;->c:LF3/f;

    .line 70
    .line 71
    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    const/4 v3, 0x3

    .line 77
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    invoke-direct/range {v0 .. v10}, LS3/b;-><init>(LF3/f;LF3/n;ILz3/r;ILjava/lang/Object;JJ)V

    .line 83
    .line 84
    .line 85
    if-nez v11, :cond_2

    .line 86
    .line 87
    sget-object v11, LC3/d0;->f:[B

    .line 88
    .line 89
    :cond_2
    iput-object v11, v0, LS3/c;->j:[B

    .line 90
    .line 91
    return-object v0
.end method
