.class public final LV1/d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LV1/d$a;
    }
.end annotation


# static fields
.field public static q:Z = false


# instance fields
.field public a:I

.field public b:Z

.field public c:I

.field public final d:LV1/f;

.field public e:I

.field public f:I

.field public g:[LV1/b;

.field public h:Z

.field public i:[Z

.field public j:I

.field public k:I

.field public l:I

.field public final m:LV1/c;

.field public n:[LV1/g;

.field public o:I

.field public p:LV1/b;


# direct methods
.method public constructor <init>()V
    .locals 5

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x3e8

    .line 5
    .line 6
    iput v0, p0, LV1/d;->a:I

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    iput-boolean v1, p0, LV1/d;->b:Z

    .line 10
    .line 11
    iput v1, p0, LV1/d;->c:I

    .line 12
    .line 13
    const/16 v2, 0x20

    .line 14
    .line 15
    iput v2, p0, LV1/d;->e:I

    .line 16
    .line 17
    iput v2, p0, LV1/d;->f:I

    .line 18
    .line 19
    iput-boolean v1, p0, LV1/d;->h:Z

    .line 20
    .line 21
    new-array v3, v2, [Z

    .line 22
    .line 23
    iput-object v3, p0, LV1/d;->i:[Z

    .line 24
    .line 25
    const/4 v3, 0x1

    .line 26
    iput v3, p0, LV1/d;->j:I

    .line 27
    .line 28
    iput v1, p0, LV1/d;->k:I

    .line 29
    .line 30
    iput v2, p0, LV1/d;->l:I

    .line 31
    .line 32
    new-array v0, v0, [LV1/g;

    .line 33
    .line 34
    iput-object v0, p0, LV1/d;->n:[LV1/g;

    .line 35
    .line 36
    iput v1, p0, LV1/d;->o:I

    .line 37
    .line 38
    new-array v0, v2, [LV1/b;

    .line 39
    .line 40
    iput-object v0, p0, LV1/d;->g:[LV1/b;

    .line 41
    .line 42
    invoke-virtual {p0}, LV1/d;->s()V

    .line 43
    .line 44
    .line 45
    new-instance v0, LV1/c;

    .line 46
    .line 47
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 48
    .line 49
    .line 50
    new-instance v3, LV1/e;

    .line 51
    .line 52
    invoke-direct {v3}, LV1/e;-><init>()V

    .line 53
    .line 54
    .line 55
    iput-object v3, v0, LV1/c;->a:LV1/e;

    .line 56
    .line 57
    new-instance v3, LV1/e;

    .line 58
    .line 59
    invoke-direct {v3}, LV1/e;-><init>()V

    .line 60
    .line 61
    .line 62
    iput-object v3, v0, LV1/c;->b:LV1/e;

    .line 63
    .line 64
    new-array v2, v2, [LV1/g;

    .line 65
    .line 66
    iput-object v2, v0, LV1/c;->c:[LV1/g;

    .line 67
    .line 68
    iput-object v0, p0, LV1/d;->m:LV1/c;

    .line 69
    .line 70
    new-instance v2, LV1/f;

    .line 71
    .line 72
    invoke-direct {v2, v0}, LV1/b;-><init>(LV1/c;)V

    .line 73
    .line 74
    .line 75
    const/16 v3, 0x80

    .line 76
    .line 77
    new-array v4, v3, [LV1/g;

    .line 78
    .line 79
    iput-object v4, v2, LV1/f;->f:[LV1/g;

    .line 80
    .line 81
    new-array v3, v3, [LV1/g;

    .line 82
    .line 83
    iput-object v3, v2, LV1/f;->g:[LV1/g;

    .line 84
    .line 85
    iput v1, v2, LV1/f;->h:I

    .line 86
    .line 87
    new-instance v1, LV1/f$b;

    .line 88
    .line 89
    invoke-direct {v1, v2}, LV1/f$b;-><init>(LV1/f;)V

    .line 90
    .line 91
    .line 92
    iput-object v1, v2, LV1/f;->i:LV1/f$b;

    .line 93
    .line 94
    iput-object v2, p0, LV1/d;->d:LV1/f;

    .line 95
    .line 96
    new-instance v1, LV1/b;

    .line 97
    .line 98
    invoke-direct {v1, v0}, LV1/b;-><init>(LV1/c;)V

    .line 99
    .line 100
    .line 101
    iput-object v1, p0, LV1/d;->p:LV1/b;

    .line 102
    .line 103
    return-void
.end method

.method public static n(Ljava/lang/Object;)I
    .locals 1

    .line 1
    check-cast p0, Lc2/d;

    .line 2
    .line 3
    iget-object p0, p0, Lc2/d;->i:LV1/g;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    iget p0, p0, LV1/g;->e:F

    .line 8
    .line 9
    const/high16 v0, 0x3f000000    # 0.5f

    .line 10
    .line 11
    add-float/2addr p0, v0

    .line 12
    float-to-int p0, p0

    .line 13
    return p0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0
.end method


# virtual methods
.method public final a(LV1/g$a;)LV1/g;
    .locals 5

    .line 1
    iget-object v0, p0, LV1/d;->m:LV1/c;

    .line 2
    .line 3
    iget-object v0, v0, LV1/c;->b:LV1/e;

    .line 4
    .line 5
    iget v1, v0, LV1/e;->b:I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-lez v1, :cond_0

    .line 9
    .line 10
    add-int/lit8 v1, v1, -0x1

    .line 11
    .line 12
    iget-object v3, v0, LV1/e;->a:[Ljava/lang/Object;

    .line 13
    .line 14
    aget-object v4, v3, v1

    .line 15
    .line 16
    aput-object v2, v3, v1

    .line 17
    .line 18
    iput v1, v0, LV1/e;->b:I

    .line 19
    .line 20
    move-object v2, v4

    .line 21
    :cond_0
    check-cast v2, LV1/g;

    .line 22
    .line 23
    if-nez v2, :cond_1

    .line 24
    .line 25
    new-instance v2, LV1/g;

    .line 26
    .line 27
    invoke-direct {v2, p1}, LV1/g;-><init>(LV1/g$a;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, v2, LV1/g;->j:LV1/g$a;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-virtual {v2}, LV1/g;->g()V

    .line 34
    .line 35
    .line 36
    iput-object p1, v2, LV1/g;->j:LV1/g$a;

    .line 37
    .line 38
    :goto_0
    iget p1, p0, LV1/d;->o:I

    .line 39
    .line 40
    iget v0, p0, LV1/d;->a:I

    .line 41
    .line 42
    if-lt p1, v0, :cond_2

    .line 43
    .line 44
    mul-int/lit8 v0, v0, 0x2

    .line 45
    .line 46
    iput v0, p0, LV1/d;->a:I

    .line 47
    .line 48
    iget-object p1, p0, LV1/d;->n:[LV1/g;

    .line 49
    .line 50
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, [LV1/g;

    .line 55
    .line 56
    iput-object p1, p0, LV1/d;->n:[LV1/g;

    .line 57
    .line 58
    :cond_2
    iget-object p1, p0, LV1/d;->n:[LV1/g;

    .line 59
    .line 60
    iget v0, p0, LV1/d;->o:I

    .line 61
    .line 62
    add-int/lit8 v1, v0, 0x1

    .line 63
    .line 64
    iput v1, p0, LV1/d;->o:I

    .line 65
    .line 66
    aput-object v2, p1, v0

    .line 67
    .line 68
    return-object v2
.end method

.method public final b(LV1/g;LV1/g;IFLV1/g;LV1/g;II)V
    .locals 6

    .line 1
    invoke-virtual {p0}, LV1/d;->l()LV1/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/high16 v1, 0x3f800000    # 1.0f

    .line 6
    .line 7
    if-ne p2, p5, :cond_0

    .line 8
    .line 9
    iget-object p3, v0, LV1/b;->d:LV1/b$a;

    .line 10
    .line 11
    invoke-interface {p3, p1, v1}, LV1/b$a;->j(LV1/g;F)V

    .line 12
    .line 13
    .line 14
    iget-object p1, v0, LV1/b;->d:LV1/b$a;

    .line 15
    .line 16
    invoke-interface {p1, p6, v1}, LV1/b$a;->j(LV1/g;F)V

    .line 17
    .line 18
    .line 19
    iget-object p1, v0, LV1/b;->d:LV1/b$a;

    .line 20
    .line 21
    const/high16 p3, -0x40000000    # -2.0f

    .line 22
    .line 23
    invoke-interface {p1, p2, p3}, LV1/b$a;->j(LV1/g;F)V

    .line 24
    .line 25
    .line 26
    goto/16 :goto_0

    .line 27
    .line 28
    :cond_0
    const/high16 v2, 0x3f000000    # 0.5f

    .line 29
    .line 30
    cmpl-float v2, p4, v2

    .line 31
    .line 32
    const/high16 v3, -0x40800000    # -1.0f

    .line 33
    .line 34
    if-nez v2, :cond_2

    .line 35
    .line 36
    iget-object p4, v0, LV1/b;->d:LV1/b$a;

    .line 37
    .line 38
    invoke-interface {p4, p1, v1}, LV1/b$a;->j(LV1/g;F)V

    .line 39
    .line 40
    .line 41
    iget-object p1, v0, LV1/b;->d:LV1/b$a;

    .line 42
    .line 43
    invoke-interface {p1, p2, v3}, LV1/b$a;->j(LV1/g;F)V

    .line 44
    .line 45
    .line 46
    iget-object p1, v0, LV1/b;->d:LV1/b$a;

    .line 47
    .line 48
    invoke-interface {p1, p5, v3}, LV1/b$a;->j(LV1/g;F)V

    .line 49
    .line 50
    .line 51
    iget-object p1, v0, LV1/b;->d:LV1/b$a;

    .line 52
    .line 53
    invoke-interface {p1, p6, v1}, LV1/b$a;->j(LV1/g;F)V

    .line 54
    .line 55
    .line 56
    if-gtz p3, :cond_1

    .line 57
    .line 58
    if-lez p7, :cond_6

    .line 59
    .line 60
    :cond_1
    neg-int p1, p3

    .line 61
    add-int/2addr p1, p7

    .line 62
    int-to-float p1, p1

    .line 63
    iput p1, v0, LV1/b;->b:F

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    const/4 v2, 0x0

    .line 67
    cmpg-float v2, p4, v2

    .line 68
    .line 69
    if-gtz v2, :cond_3

    .line 70
    .line 71
    iget-object p4, v0, LV1/b;->d:LV1/b$a;

    .line 72
    .line 73
    invoke-interface {p4, p1, v3}, LV1/b$a;->j(LV1/g;F)V

    .line 74
    .line 75
    .line 76
    iget-object p1, v0, LV1/b;->d:LV1/b$a;

    .line 77
    .line 78
    invoke-interface {p1, p2, v1}, LV1/b$a;->j(LV1/g;F)V

    .line 79
    .line 80
    .line 81
    int-to-float p1, p3

    .line 82
    iput p1, v0, LV1/b;->b:F

    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_3
    cmpl-float v2, p4, v1

    .line 86
    .line 87
    if-ltz v2, :cond_4

    .line 88
    .line 89
    iget-object p1, v0, LV1/b;->d:LV1/b$a;

    .line 90
    .line 91
    invoke-interface {p1, p6, v3}, LV1/b$a;->j(LV1/g;F)V

    .line 92
    .line 93
    .line 94
    iget-object p1, v0, LV1/b;->d:LV1/b$a;

    .line 95
    .line 96
    invoke-interface {p1, p5, v1}, LV1/b$a;->j(LV1/g;F)V

    .line 97
    .line 98
    .line 99
    neg-int p1, p7

    .line 100
    int-to-float p1, p1

    .line 101
    iput p1, v0, LV1/b;->b:F

    .line 102
    .line 103
    goto :goto_0

    .line 104
    :cond_4
    iget-object v2, v0, LV1/b;->d:LV1/b$a;

    .line 105
    .line 106
    sub-float v4, v1, p4

    .line 107
    .line 108
    mul-float v5, v4, v1

    .line 109
    .line 110
    invoke-interface {v2, p1, v5}, LV1/b$a;->j(LV1/g;F)V

    .line 111
    .line 112
    .line 113
    iget-object p1, v0, LV1/b;->d:LV1/b$a;

    .line 114
    .line 115
    mul-float v2, v4, v3

    .line 116
    .line 117
    invoke-interface {p1, p2, v2}, LV1/b$a;->j(LV1/g;F)V

    .line 118
    .line 119
    .line 120
    iget-object p1, v0, LV1/b;->d:LV1/b$a;

    .line 121
    .line 122
    mul-float/2addr v3, p4

    .line 123
    invoke-interface {p1, p5, v3}, LV1/b$a;->j(LV1/g;F)V

    .line 124
    .line 125
    .line 126
    iget-object p1, v0, LV1/b;->d:LV1/b$a;

    .line 127
    .line 128
    mul-float/2addr v1, p4

    .line 129
    invoke-interface {p1, p6, v1}, LV1/b$a;->j(LV1/g;F)V

    .line 130
    .line 131
    .line 132
    if-gtz p3, :cond_5

    .line 133
    .line 134
    if-lez p7, :cond_6

    .line 135
    .line 136
    :cond_5
    neg-int p1, p3

    .line 137
    int-to-float p1, p1

    .line 138
    mul-float/2addr p1, v4

    .line 139
    int-to-float p2, p7

    .line 140
    mul-float/2addr p2, p4

    .line 141
    add-float/2addr p2, p1

    .line 142
    iput p2, v0, LV1/b;->b:F

    .line 143
    .line 144
    :cond_6
    :goto_0
    const/16 p1, 0x8

    .line 145
    .line 146
    if-eq p8, p1, :cond_7

    .line 147
    .line 148
    invoke-virtual {v0, p0, p8}, LV1/b;->b(LV1/d;I)V

    .line 149
    .line 150
    .line 151
    :cond_7
    invoke-virtual {p0, v0}, LV1/d;->c(LV1/b;)V

    .line 152
    .line 153
    .line 154
    return-void
.end method

.method public final c(LV1/b;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, LV1/d;->k:I

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    add-int/2addr v2, v3

    .line 9
    iget v4, v0, LV1/d;->l:I

    .line 10
    .line 11
    if-ge v2, v4, :cond_0

    .line 12
    .line 13
    iget v2, v0, LV1/d;->j:I

    .line 14
    .line 15
    add-int/2addr v2, v3

    .line 16
    iget v4, v0, LV1/d;->f:I

    .line 17
    .line 18
    if-lt v2, v4, :cond_1

    .line 19
    .line 20
    :cond_0
    invoke-virtual {v0}, LV1/d;->o()V

    .line 21
    .line 22
    .line 23
    :cond_1
    iget-boolean v2, v1, LV1/b;->e:Z

    .line 24
    .line 25
    if-nez v2, :cond_1f

    .line 26
    .line 27
    iget-object v2, v0, LV1/d;->g:[LV1/b;

    .line 28
    .line 29
    array-length v2, v2

    .line 30
    const/4 v5, -0x1

    .line 31
    if-nez v2, :cond_2

    .line 32
    .line 33
    goto :goto_5

    .line 34
    :cond_2
    const/4 v2, 0x0

    .line 35
    :goto_0
    if-nez v2, :cond_8

    .line 36
    .line 37
    iget-object v6, v1, LV1/b;->d:LV1/b$a;

    .line 38
    .line 39
    invoke-interface {v6}, LV1/b$a;->e()I

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    const/4 v7, 0x0

    .line 44
    :goto_1
    iget-object v8, v1, LV1/b;->c:Ljava/util/ArrayList;

    .line 45
    .line 46
    if-ge v7, v6, :cond_4

    .line 47
    .line 48
    iget-object v9, v1, LV1/b;->d:LV1/b$a;

    .line 49
    .line 50
    invoke-interface {v9, v7}, LV1/b$a;->a(I)LV1/g;

    .line 51
    .line 52
    .line 53
    move-result-object v9

    .line 54
    iget v10, v9, LV1/g;->c:I

    .line 55
    .line 56
    if-ne v10, v5, :cond_3

    .line 57
    .line 58
    iget-boolean v10, v9, LV1/g;->f:Z

    .line 59
    .line 60
    if-nez v10, :cond_3

    .line 61
    .line 62
    goto :goto_2

    .line 63
    :cond_3
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    :goto_2
    add-int/lit8 v7, v7, 0x1

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_4
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 70
    .line 71
    .line 72
    move-result v6

    .line 73
    if-lez v6, :cond_7

    .line 74
    .line 75
    const/4 v7, 0x0

    .line 76
    :goto_3
    if-ge v7, v6, :cond_6

    .line 77
    .line 78
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v9

    .line 82
    check-cast v9, LV1/g;

    .line 83
    .line 84
    iget-boolean v10, v9, LV1/g;->f:Z

    .line 85
    .line 86
    if-eqz v10, :cond_5

    .line 87
    .line 88
    invoke-virtual {v1, v0, v9, v3}, LV1/b;->h(LV1/d;LV1/g;Z)V

    .line 89
    .line 90
    .line 91
    goto :goto_4

    .line 92
    :cond_5
    iget-object v10, v0, LV1/d;->g:[LV1/b;

    .line 93
    .line 94
    iget v9, v9, LV1/g;->c:I

    .line 95
    .line 96
    aget-object v9, v10, v9

    .line 97
    .line 98
    invoke-virtual {v1, v0, v9, v3}, LV1/b;->i(LV1/d;LV1/b;Z)V

    .line 99
    .line 100
    .line 101
    :goto_4
    add-int/lit8 v7, v7, 0x1

    .line 102
    .line 103
    goto :goto_3

    .line 104
    :cond_6
    invoke-virtual {v8}, Ljava/util/ArrayList;->clear()V

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_7
    move v2, v3

    .line 109
    goto :goto_0

    .line 110
    :cond_8
    iget-object v2, v1, LV1/b;->a:LV1/g;

    .line 111
    .line 112
    if-eqz v2, :cond_9

    .line 113
    .line 114
    iget-object v2, v1, LV1/b;->d:LV1/b$a;

    .line 115
    .line 116
    invoke-interface {v2}, LV1/b$a;->e()I

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    if-nez v2, :cond_9

    .line 121
    .line 122
    iput-boolean v3, v1, LV1/b;->e:Z

    .line 123
    .line 124
    iput-boolean v3, v0, LV1/d;->b:Z

    .line 125
    .line 126
    :cond_9
    :goto_5
    invoke-virtual {v1}, LV1/b;->e()Z

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    if-eqz v2, :cond_a

    .line 131
    .line 132
    goto/16 :goto_11

    .line 133
    .line 134
    :cond_a
    iget v2, v1, LV1/b;->b:F

    .line 135
    .line 136
    const/4 v6, 0x0

    .line 137
    cmpg-float v7, v2, v6

    .line 138
    .line 139
    if-gez v7, :cond_b

    .line 140
    .line 141
    const/high16 v7, -0x40800000    # -1.0f

    .line 142
    .line 143
    mul-float/2addr v2, v7

    .line 144
    iput v2, v1, LV1/b;->b:F

    .line 145
    .line 146
    iget-object v2, v1, LV1/b;->d:LV1/b$a;

    .line 147
    .line 148
    invoke-interface {v2}, LV1/b$a;->b()V

    .line 149
    .line 150
    .line 151
    :cond_b
    iget-object v2, v1, LV1/b;->d:LV1/b$a;

    .line 152
    .line 153
    invoke-interface {v2}, LV1/b$a;->e()I

    .line 154
    .line 155
    .line 156
    move-result v2

    .line 157
    const/4 v7, 0x0

    .line 158
    move v11, v6

    .line 159
    move v13, v11

    .line 160
    move-object v9, v7

    .line 161
    move-object v10, v9

    .line 162
    const/4 v8, 0x0

    .line 163
    const/4 v12, 0x0

    .line 164
    const/4 v14, 0x0

    .line 165
    :goto_6
    if-ge v8, v2, :cond_14

    .line 166
    .line 167
    iget-object v15, v1, LV1/b;->d:LV1/b$a;

    .line 168
    .line 169
    invoke-interface {v15, v8}, LV1/b$a;->g(I)F

    .line 170
    .line 171
    .line 172
    move-result v15

    .line 173
    iget-object v4, v1, LV1/b;->d:LV1/b$a;

    .line 174
    .line 175
    invoke-interface {v4, v8}, LV1/b$a;->a(I)LV1/g;

    .line 176
    .line 177
    .line 178
    move-result-object v4

    .line 179
    move/from16 v16, v6

    .line 180
    .line 181
    iget-object v6, v4, LV1/g;->j:LV1/g$a;

    .line 182
    .line 183
    sget-object v5, LV1/g$a;->UNRESTRICTED:LV1/g$a;

    .line 184
    .line 185
    if-ne v6, v5, :cond_f

    .line 186
    .line 187
    if-nez v9, :cond_d

    .line 188
    .line 189
    iget v5, v4, LV1/g;->x:I

    .line 190
    .line 191
    if-gt v5, v3, :cond_c

    .line 192
    .line 193
    goto :goto_8

    .line 194
    :cond_c
    const/4 v12, 0x0

    .line 195
    :goto_7
    move-object v9, v4

    .line 196
    move v11, v15

    .line 197
    goto :goto_b

    .line 198
    :cond_d
    cmpl-float v5, v11, v15

    .line 199
    .line 200
    if-lez v5, :cond_e

    .line 201
    .line 202
    iget v5, v4, LV1/g;->x:I

    .line 203
    .line 204
    if-gt v5, v3, :cond_c

    .line 205
    .line 206
    goto :goto_8

    .line 207
    :cond_e
    if-nez v12, :cond_13

    .line 208
    .line 209
    iget v5, v4, LV1/g;->x:I

    .line 210
    .line 211
    if-gt v5, v3, :cond_13

    .line 212
    .line 213
    :goto_8
    move v12, v3

    .line 214
    goto :goto_7

    .line 215
    :cond_f
    if-nez v9, :cond_13

    .line 216
    .line 217
    cmpg-float v5, v15, v16

    .line 218
    .line 219
    if-gez v5, :cond_13

    .line 220
    .line 221
    if-nez v10, :cond_11

    .line 222
    .line 223
    iget v5, v4, LV1/g;->x:I

    .line 224
    .line 225
    if-gt v5, v3, :cond_10

    .line 226
    .line 227
    goto :goto_a

    .line 228
    :cond_10
    const/4 v14, 0x0

    .line 229
    :goto_9
    move-object v10, v4

    .line 230
    move v13, v15

    .line 231
    goto :goto_b

    .line 232
    :cond_11
    cmpl-float v5, v13, v15

    .line 233
    .line 234
    if-lez v5, :cond_12

    .line 235
    .line 236
    iget v5, v4, LV1/g;->x:I

    .line 237
    .line 238
    if-gt v5, v3, :cond_10

    .line 239
    .line 240
    goto :goto_a

    .line 241
    :cond_12
    if-nez v14, :cond_13

    .line 242
    .line 243
    iget v5, v4, LV1/g;->x:I

    .line 244
    .line 245
    if-gt v5, v3, :cond_13

    .line 246
    .line 247
    :goto_a
    move v14, v3

    .line 248
    goto :goto_9

    .line 249
    :cond_13
    :goto_b
    add-int/lit8 v8, v8, 0x1

    .line 250
    .line 251
    move/from16 v6, v16

    .line 252
    .line 253
    const/4 v5, -0x1

    .line 254
    goto :goto_6

    .line 255
    :cond_14
    move/from16 v16, v6

    .line 256
    .line 257
    if-eqz v9, :cond_15

    .line 258
    .line 259
    goto :goto_c

    .line 260
    :cond_15
    move-object v9, v10

    .line 261
    :goto_c
    if-nez v9, :cond_16

    .line 262
    .line 263
    move v2, v3

    .line 264
    goto :goto_d

    .line 265
    :cond_16
    invoke-virtual {v1, v9}, LV1/b;->g(LV1/g;)V

    .line 266
    .line 267
    .line 268
    const/4 v2, 0x0

    .line 269
    :goto_d
    iget-object v4, v1, LV1/b;->d:LV1/b$a;

    .line 270
    .line 271
    invoke-interface {v4}, LV1/b$a;->e()I

    .line 272
    .line 273
    .line 274
    move-result v4

    .line 275
    if-nez v4, :cond_17

    .line 276
    .line 277
    iput-boolean v3, v1, LV1/b;->e:Z

    .line 278
    .line 279
    :cond_17
    if-eqz v2, :cond_1c

    .line 280
    .line 281
    iget v2, v0, LV1/d;->j:I

    .line 282
    .line 283
    add-int/2addr v2, v3

    .line 284
    iget v4, v0, LV1/d;->f:I

    .line 285
    .line 286
    if-lt v2, v4, :cond_18

    .line 287
    .line 288
    invoke-virtual {v0}, LV1/d;->o()V

    .line 289
    .line 290
    .line 291
    :cond_18
    sget-object v2, LV1/g$a;->SLACK:LV1/g$a;

    .line 292
    .line 293
    invoke-virtual {v0, v2}, LV1/d;->a(LV1/g$a;)LV1/g;

    .line 294
    .line 295
    .line 296
    move-result-object v2

    .line 297
    iget v4, v0, LV1/d;->c:I

    .line 298
    .line 299
    add-int/2addr v4, v3

    .line 300
    iput v4, v0, LV1/d;->c:I

    .line 301
    .line 302
    iget v5, v0, LV1/d;->j:I

    .line 303
    .line 304
    add-int/2addr v5, v3

    .line 305
    iput v5, v0, LV1/d;->j:I

    .line 306
    .line 307
    iput v4, v2, LV1/g;->b:I

    .line 308
    .line 309
    iget-object v5, v0, LV1/d;->m:LV1/c;

    .line 310
    .line 311
    iget-object v6, v5, LV1/c;->c:[LV1/g;

    .line 312
    .line 313
    aput-object v2, v6, v4

    .line 314
    .line 315
    iput-object v2, v1, LV1/b;->a:LV1/g;

    .line 316
    .line 317
    iget v4, v0, LV1/d;->k:I

    .line 318
    .line 319
    invoke-virtual/range {p0 .. p1}, LV1/d;->h(LV1/b;)V

    .line 320
    .line 321
    .line 322
    iget v6, v0, LV1/d;->k:I

    .line 323
    .line 324
    add-int/2addr v4, v3

    .line 325
    if-ne v6, v4, :cond_1c

    .line 326
    .line 327
    iget-object v4, v0, LV1/d;->p:LV1/b;

    .line 328
    .line 329
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 330
    .line 331
    .line 332
    iput-object v7, v4, LV1/b;->a:LV1/g;

    .line 333
    .line 334
    iget-object v6, v4, LV1/b;->d:LV1/b$a;

    .line 335
    .line 336
    invoke-interface {v6}, LV1/b$a;->clear()V

    .line 337
    .line 338
    .line 339
    const/4 v6, 0x0

    .line 340
    :goto_e
    iget-object v8, v1, LV1/b;->d:LV1/b$a;

    .line 341
    .line 342
    invoke-interface {v8}, LV1/b$a;->e()I

    .line 343
    .line 344
    .line 345
    move-result v8

    .line 346
    if-ge v6, v8, :cond_19

    .line 347
    .line 348
    iget-object v8, v1, LV1/b;->d:LV1/b$a;

    .line 349
    .line 350
    invoke-interface {v8, v6}, LV1/b$a;->a(I)LV1/g;

    .line 351
    .line 352
    .line 353
    move-result-object v8

    .line 354
    iget-object v9, v1, LV1/b;->d:LV1/b$a;

    .line 355
    .line 356
    invoke-interface {v9, v6}, LV1/b$a;->g(I)F

    .line 357
    .line 358
    .line 359
    move-result v9

    .line 360
    iget-object v10, v4, LV1/b;->d:LV1/b$a;

    .line 361
    .line 362
    invoke-interface {v10, v8, v9, v3}, LV1/b$a;->f(LV1/g;FZ)V

    .line 363
    .line 364
    .line 365
    add-int/lit8 v6, v6, 0x1

    .line 366
    .line 367
    goto :goto_e

    .line 368
    :cond_19
    iget-object v4, v0, LV1/d;->p:LV1/b;

    .line 369
    .line 370
    invoke-virtual {v0, v4}, LV1/d;->r(LV1/b;)V

    .line 371
    .line 372
    .line 373
    iget v4, v2, LV1/g;->c:I

    .line 374
    .line 375
    const/4 v6, -0x1

    .line 376
    if-ne v4, v6, :cond_1d

    .line 377
    .line 378
    iget-object v4, v1, LV1/b;->a:LV1/g;

    .line 379
    .line 380
    if-ne v4, v2, :cond_1a

    .line 381
    .line 382
    invoke-virtual {v1, v7, v2}, LV1/b;->f([ZLV1/g;)LV1/g;

    .line 383
    .line 384
    .line 385
    move-result-object v2

    .line 386
    if-eqz v2, :cond_1a

    .line 387
    .line 388
    invoke-virtual {v1, v2}, LV1/b;->g(LV1/g;)V

    .line 389
    .line 390
    .line 391
    :cond_1a
    iget-boolean v2, v1, LV1/b;->e:Z

    .line 392
    .line 393
    if-nez v2, :cond_1b

    .line 394
    .line 395
    iget-object v2, v1, LV1/b;->a:LV1/g;

    .line 396
    .line 397
    invoke-virtual {v2, v0, v1}, LV1/g;->o(LV1/d;LV1/b;)V

    .line 398
    .line 399
    .line 400
    :cond_1b
    iget-object v2, v5, LV1/c;->a:LV1/e;

    .line 401
    .line 402
    invoke-virtual {v2, v1}, LV1/e;->a(LV1/b;)V

    .line 403
    .line 404
    .line 405
    iget v2, v0, LV1/d;->k:I

    .line 406
    .line 407
    sub-int/2addr v2, v3

    .line 408
    iput v2, v0, LV1/d;->k:I

    .line 409
    .line 410
    goto :goto_f

    .line 411
    :cond_1c
    const/4 v3, 0x0

    .line 412
    :cond_1d
    :goto_f
    iget-object v2, v1, LV1/b;->a:LV1/g;

    .line 413
    .line 414
    if-eqz v2, :cond_20

    .line 415
    .line 416
    iget-object v2, v2, LV1/g;->j:LV1/g$a;

    .line 417
    .line 418
    sget-object v4, LV1/g$a;->UNRESTRICTED:LV1/g$a;

    .line 419
    .line 420
    if-eq v2, v4, :cond_1e

    .line 421
    .line 422
    iget v2, v1, LV1/b;->b:F

    .line 423
    .line 424
    cmpg-float v2, v2, v16

    .line 425
    .line 426
    if-ltz v2, :cond_20

    .line 427
    .line 428
    :cond_1e
    move v4, v3

    .line 429
    goto :goto_10

    .line 430
    :cond_1f
    const/4 v4, 0x0

    .line 431
    :goto_10
    if-nez v4, :cond_20

    .line 432
    .line 433
    invoke-virtual/range {p0 .. p1}, LV1/d;->h(LV1/b;)V

    .line 434
    .line 435
    .line 436
    :cond_20
    :goto_11
    return-void
.end method

.method public final d(LV1/g;I)V
    .locals 4

    .line 1
    iget v0, p1, LV1/g;->c:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, -0x1

    .line 5
    if-ne v0, v2, :cond_1

    .line 6
    .line 7
    int-to-float p2, p2

    .line 8
    invoke-virtual {p1, p0, p2}, LV1/g;->n(LV1/d;F)V

    .line 9
    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    :goto_0
    iget p2, p0, LV1/d;->c:I

    .line 13
    .line 14
    add-int/2addr p2, v1

    .line 15
    if-ge p1, p2, :cond_0

    .line 16
    .line 17
    iget-object p2, p0, LV1/d;->m:LV1/c;

    .line 18
    .line 19
    iget-object p2, p2, LV1/c;->c:[LV1/g;

    .line 20
    .line 21
    aget-object p2, p2, p1

    .line 22
    .line 23
    add-int/lit8 p1, p1, 0x1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    return-void

    .line 27
    :cond_1
    if-eq v0, v2, :cond_5

    .line 28
    .line 29
    iget-object v3, p0, LV1/d;->g:[LV1/b;

    .line 30
    .line 31
    aget-object v0, v3, v0

    .line 32
    .line 33
    iget-boolean v3, v0, LV1/b;->e:Z

    .line 34
    .line 35
    if-eqz v3, :cond_2

    .line 36
    .line 37
    int-to-float p0, p2

    .line 38
    iput p0, v0, LV1/b;->b:F

    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    iget-object v3, v0, LV1/b;->d:LV1/b$a;

    .line 42
    .line 43
    invoke-interface {v3}, LV1/b$a;->e()I

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-nez v3, :cond_3

    .line 48
    .line 49
    iput-boolean v1, v0, LV1/b;->e:Z

    .line 50
    .line 51
    int-to-float p0, p2

    .line 52
    iput p0, v0, LV1/b;->b:F

    .line 53
    .line 54
    return-void

    .line 55
    :cond_3
    invoke-virtual {p0}, LV1/d;->l()LV1/b;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    if-gez p2, :cond_4

    .line 60
    .line 61
    mul-int/2addr p2, v2

    .line 62
    int-to-float p2, p2

    .line 63
    iput p2, v0, LV1/b;->b:F

    .line 64
    .line 65
    iget-object p2, v0, LV1/b;->d:LV1/b$a;

    .line 66
    .line 67
    const/high16 v1, 0x3f800000    # 1.0f

    .line 68
    .line 69
    invoke-interface {p2, p1, v1}, LV1/b$a;->j(LV1/g;F)V

    .line 70
    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_4
    int-to-float p2, p2

    .line 74
    iput p2, v0, LV1/b;->b:F

    .line 75
    .line 76
    iget-object p2, v0, LV1/b;->d:LV1/b$a;

    .line 77
    .line 78
    const/high16 v1, -0x40800000    # -1.0f

    .line 79
    .line 80
    invoke-interface {p2, p1, v1}, LV1/b$a;->j(LV1/g;F)V

    .line 81
    .line 82
    .line 83
    :goto_1
    invoke-virtual {p0, v0}, LV1/d;->c(LV1/b;)V

    .line 84
    .line 85
    .line 86
    return-void

    .line 87
    :cond_5
    invoke-virtual {p0}, LV1/d;->l()LV1/b;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    iput-object p1, v0, LV1/b;->a:LV1/g;

    .line 92
    .line 93
    int-to-float p2, p2

    .line 94
    iput p2, p1, LV1/g;->e:F

    .line 95
    .line 96
    iput p2, v0, LV1/b;->b:F

    .line 97
    .line 98
    iput-boolean v1, v0, LV1/b;->e:Z

    .line 99
    .line 100
    invoke-virtual {p0, v0}, LV1/d;->c(LV1/b;)V

    .line 101
    .line 102
    .line 103
    return-void
.end method

.method public final e(LV1/g;LV1/g;II)V
    .locals 4

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    if-ne p4, v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, p2, LV1/g;->f:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget v1, p1, LV1/g;->c:I

    .line 10
    .line 11
    const/4 v2, -0x1

    .line 12
    if-ne v1, v2, :cond_0

    .line 13
    .line 14
    iget p2, p2, LV1/g;->e:F

    .line 15
    .line 16
    int-to-float p3, p3

    .line 17
    add-float/2addr p2, p3

    .line 18
    invoke-virtual {p1, p0, p2}, LV1/g;->n(LV1/d;F)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-virtual {p0}, LV1/d;->l()LV1/b;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    const/4 v2, 0x0

    .line 27
    if-eqz p3, :cond_2

    .line 28
    .line 29
    if-gez p3, :cond_1

    .line 30
    .line 31
    mul-int/lit8 p3, p3, -0x1

    .line 32
    .line 33
    const/4 v2, 0x1

    .line 34
    :cond_1
    int-to-float p3, p3

    .line 35
    iput p3, v1, LV1/b;->b:F

    .line 36
    .line 37
    :cond_2
    const/high16 p3, 0x3f800000    # 1.0f

    .line 38
    .line 39
    const/high16 v3, -0x40800000    # -1.0f

    .line 40
    .line 41
    if-nez v2, :cond_3

    .line 42
    .line 43
    iget-object v2, v1, LV1/b;->d:LV1/b$a;

    .line 44
    .line 45
    invoke-interface {v2, p1, v3}, LV1/b$a;->j(LV1/g;F)V

    .line 46
    .line 47
    .line 48
    iget-object p1, v1, LV1/b;->d:LV1/b$a;

    .line 49
    .line 50
    invoke-interface {p1, p2, p3}, LV1/b$a;->j(LV1/g;F)V

    .line 51
    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    iget-object v2, v1, LV1/b;->d:LV1/b$a;

    .line 55
    .line 56
    invoke-interface {v2, p1, p3}, LV1/b$a;->j(LV1/g;F)V

    .line 57
    .line 58
    .line 59
    iget-object p1, v1, LV1/b;->d:LV1/b$a;

    .line 60
    .line 61
    invoke-interface {p1, p2, v3}, LV1/b$a;->j(LV1/g;F)V

    .line 62
    .line 63
    .line 64
    :goto_0
    if-eq p4, v0, :cond_4

    .line 65
    .line 66
    invoke-virtual {v1, p0, p4}, LV1/b;->b(LV1/d;I)V

    .line 67
    .line 68
    .line 69
    :cond_4
    invoke-virtual {p0, v1}, LV1/d;->c(LV1/b;)V

    .line 70
    .line 71
    .line 72
    return-void
.end method

.method public final f(LV1/g;LV1/g;II)V
    .locals 3

    .line 1
    invoke-virtual {p0}, LV1/d;->l()LV1/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LV1/d;->m()LV1/g;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    iput v2, v1, LV1/g;->d:I

    .line 11
    .line 12
    invoke-virtual {v0, p1, p2, v1, p3}, LV1/b;->c(LV1/g;LV1/g;LV1/g;I)V

    .line 13
    .line 14
    .line 15
    const/16 p1, 0x8

    .line 16
    .line 17
    if-eq p4, p1, :cond_0

    .line 18
    .line 19
    iget-object p1, v0, LV1/b;->d:LV1/b$a;

    .line 20
    .line 21
    invoke-interface {p1, v1}, LV1/b$a;->h(LV1/g;)F

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    const/high16 p2, -0x40800000    # -1.0f

    .line 26
    .line 27
    mul-float/2addr p1, p2

    .line 28
    float-to-int p1, p1

    .line 29
    invoke-virtual {p0, p4}, LV1/d;->j(I)LV1/g;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    iget-object p3, v0, LV1/b;->d:LV1/b$a;

    .line 34
    .line 35
    int-to-float p1, p1

    .line 36
    invoke-interface {p3, p2, p1}, LV1/b$a;->j(LV1/g;F)V

    .line 37
    .line 38
    .line 39
    :cond_0
    invoke-virtual {p0, v0}, LV1/d;->c(LV1/b;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final g(LV1/g;LV1/g;II)V
    .locals 3

    .line 1
    invoke-virtual {p0}, LV1/d;->l()LV1/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, LV1/d;->m()LV1/g;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const/4 v2, 0x0

    .line 10
    iput v2, v1, LV1/g;->d:I

    .line 11
    .line 12
    invoke-virtual {v0, p1, p2, v1, p3}, LV1/b;->d(LV1/g;LV1/g;LV1/g;I)V

    .line 13
    .line 14
    .line 15
    const/16 p1, 0x8

    .line 16
    .line 17
    if-eq p4, p1, :cond_0

    .line 18
    .line 19
    iget-object p1, v0, LV1/b;->d:LV1/b$a;

    .line 20
    .line 21
    invoke-interface {p1, v1}, LV1/b$a;->h(LV1/g;)F

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    const/high16 p2, -0x40800000    # -1.0f

    .line 26
    .line 27
    mul-float/2addr p1, p2

    .line 28
    float-to-int p1, p1

    .line 29
    invoke-virtual {p0, p4}, LV1/d;->j(I)LV1/g;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    iget-object p3, v0, LV1/b;->d:LV1/b$a;

    .line 34
    .line 35
    int-to-float p1, p1

    .line 36
    invoke-interface {p3, p2, p1}, LV1/b$a;->j(LV1/g;F)V

    .line 37
    .line 38
    .line 39
    :cond_0
    invoke-virtual {p0, v0}, LV1/d;->c(LV1/b;)V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final h(LV1/b;)V
    .locals 7

    .line 1
    iget-boolean v0, p1, LV1/b;->e:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p1, LV1/b;->a:LV1/g;

    .line 6
    .line 7
    iget p1, p1, LV1/b;->b:F

    .line 8
    .line 9
    invoke-virtual {v0, p0, p1}, LV1/g;->n(LV1/d;F)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, LV1/d;->g:[LV1/b;

    .line 14
    .line 15
    iget v1, p0, LV1/d;->k:I

    .line 16
    .line 17
    aput-object p1, v0, v1

    .line 18
    .line 19
    iget-object v0, p1, LV1/b;->a:LV1/g;

    .line 20
    .line 21
    iput v1, v0, LV1/g;->c:I

    .line 22
    .line 23
    add-int/lit8 v1, v1, 0x1

    .line 24
    .line 25
    iput v1, p0, LV1/d;->k:I

    .line 26
    .line 27
    invoke-virtual {v0, p0, p1}, LV1/g;->o(LV1/d;LV1/b;)V

    .line 28
    .line 29
    .line 30
    :goto_0
    iget-boolean p1, p0, LV1/d;->b:Z

    .line 31
    .line 32
    if-eqz p1, :cond_7

    .line 33
    .line 34
    const/4 p1, 0x0

    .line 35
    move v0, p1

    .line 36
    :goto_1
    iget v1, p0, LV1/d;->k:I

    .line 37
    .line 38
    if-ge v0, v1, :cond_6

    .line 39
    .line 40
    iget-object v1, p0, LV1/d;->g:[LV1/b;

    .line 41
    .line 42
    aget-object v1, v1, v0

    .line 43
    .line 44
    if-nez v1, :cond_1

    .line 45
    .line 46
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 47
    .line 48
    const-string v2, "WTF"

    .line 49
    .line 50
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    iget-object v1, p0, LV1/d;->g:[LV1/b;

    .line 54
    .line 55
    aget-object v1, v1, v0

    .line 56
    .line 57
    if-eqz v1, :cond_5

    .line 58
    .line 59
    iget-boolean v2, v1, LV1/b;->e:Z

    .line 60
    .line 61
    if-eqz v2, :cond_5

    .line 62
    .line 63
    iget-object v2, v1, LV1/b;->a:LV1/g;

    .line 64
    .line 65
    iget v3, v1, LV1/b;->b:F

    .line 66
    .line 67
    invoke-virtual {v2, p0, v3}, LV1/g;->n(LV1/d;F)V

    .line 68
    .line 69
    .line 70
    iget-object v2, p0, LV1/d;->m:LV1/c;

    .line 71
    .line 72
    iget-object v2, v2, LV1/c;->a:LV1/e;

    .line 73
    .line 74
    invoke-virtual {v2, v1}, LV1/e;->a(LV1/b;)V

    .line 75
    .line 76
    .line 77
    iget-object v1, p0, LV1/d;->g:[LV1/b;

    .line 78
    .line 79
    const/4 v2, 0x0

    .line 80
    aput-object v2, v1, v0

    .line 81
    .line 82
    add-int/lit8 v1, v0, 0x1

    .line 83
    .line 84
    move v3, v1

    .line 85
    :goto_2
    iget v4, p0, LV1/d;->k:I

    .line 86
    .line 87
    if-ge v1, v4, :cond_3

    .line 88
    .line 89
    iget-object v3, p0, LV1/d;->g:[LV1/b;

    .line 90
    .line 91
    add-int/lit8 v4, v1, -0x1

    .line 92
    .line 93
    aget-object v5, v3, v1

    .line 94
    .line 95
    aput-object v5, v3, v4

    .line 96
    .line 97
    iget-object v3, v5, LV1/b;->a:LV1/g;

    .line 98
    .line 99
    iget v5, v3, LV1/g;->c:I

    .line 100
    .line 101
    if-ne v5, v1, :cond_2

    .line 102
    .line 103
    iput v4, v3, LV1/g;->c:I

    .line 104
    .line 105
    :cond_2
    add-int/lit8 v3, v1, 0x1

    .line 106
    .line 107
    move v6, v3

    .line 108
    move v3, v1

    .line 109
    move v1, v6

    .line 110
    goto :goto_2

    .line 111
    :cond_3
    if-ge v3, v4, :cond_4

    .line 112
    .line 113
    iget-object v1, p0, LV1/d;->g:[LV1/b;

    .line 114
    .line 115
    aput-object v2, v1, v3

    .line 116
    .line 117
    :cond_4
    add-int/lit8 v4, v4, -0x1

    .line 118
    .line 119
    iput v4, p0, LV1/d;->k:I

    .line 120
    .line 121
    add-int/lit8 v0, v0, -0x1

    .line 122
    .line 123
    :cond_5
    add-int/lit8 v0, v0, 0x1

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_6
    iput-boolean p1, p0, LV1/d;->b:Z

    .line 127
    .line 128
    :cond_7
    return-void
.end method

.method public final i()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget v1, p0, LV1/d;->k:I

    .line 3
    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v1, p0, LV1/d;->g:[LV1/b;

    .line 7
    .line 8
    aget-object v1, v1, v0

    .line 9
    .line 10
    iget-object v2, v1, LV1/b;->a:LV1/g;

    .line 11
    .line 12
    iget v1, v1, LV1/b;->b:F

    .line 13
    .line 14
    iput v1, v2, LV1/g;->e:F

    .line 15
    .line 16
    add-int/lit8 v0, v0, 0x1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    return-void
.end method

.method public final j(I)LV1/g;
    .locals 3

    .line 1
    iget v0, p0, LV1/d;->j:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iget v1, p0, LV1/d;->f:I

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LV1/d;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    sget-object v0, LV1/g$a;->ERROR:LV1/g$a;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, LV1/d;->a(LV1/g$a;)LV1/g;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget v1, p0, LV1/d;->c:I

    .line 19
    .line 20
    add-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    iput v1, p0, LV1/d;->c:I

    .line 23
    .line 24
    iget v2, p0, LV1/d;->j:I

    .line 25
    .line 26
    add-int/lit8 v2, v2, 0x1

    .line 27
    .line 28
    iput v2, p0, LV1/d;->j:I

    .line 29
    .line 30
    iput v1, v0, LV1/g;->b:I

    .line 31
    .line 32
    iput p1, v0, LV1/g;->d:I

    .line 33
    .line 34
    iget-object p1, p0, LV1/d;->m:LV1/c;

    .line 35
    .line 36
    iget-object p1, p1, LV1/c;->c:[LV1/g;

    .line 37
    .line 38
    aput-object v0, p1, v1

    .line 39
    .line 40
    iget-object p0, p0, LV1/d;->d:LV1/f;

    .line 41
    .line 42
    iget-object p1, p0, LV1/f;->i:LV1/f$b;

    .line 43
    .line 44
    iput-object v0, p1, LV1/f$b;->a:LV1/g;

    .line 45
    .line 46
    iget-object p1, v0, LV1/g;->h:[F

    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    invoke-static {p1, v1}, Ljava/util/Arrays;->fill([FF)V

    .line 50
    .line 51
    .line 52
    iget v1, v0, LV1/g;->d:I

    .line 53
    .line 54
    const/high16 v2, 0x3f800000    # 1.0f

    .line 55
    .line 56
    aput v2, p1, v1

    .line 57
    .line 58
    invoke-virtual {p0, v0}, LV1/f;->j(LV1/g;)V

    .line 59
    .line 60
    .line 61
    return-object v0
.end method

.method public final k(Ljava/lang/Object;)LV1/g;
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    iget v0, p0, LV1/d;->j:I

    .line 5
    .line 6
    add-int/lit8 v0, v0, 0x1

    .line 7
    .line 8
    iget v1, p0, LV1/d;->f:I

    .line 9
    .line 10
    if-lt v0, v1, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, LV1/d;->o()V

    .line 13
    .line 14
    .line 15
    :cond_1
    instance-of v0, p1, Lc2/d;

    .line 16
    .line 17
    if-eqz v0, :cond_6

    .line 18
    .line 19
    check-cast p1, Lc2/d;

    .line 20
    .line 21
    iget-object v0, p1, Lc2/d;->i:LV1/g;

    .line 22
    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    invoke-virtual {p1}, Lc2/d;->k()V

    .line 26
    .line 27
    .line 28
    iget-object v0, p1, Lc2/d;->i:LV1/g;

    .line 29
    .line 30
    :cond_2
    iget p1, v0, LV1/g;->b:I

    .line 31
    .line 32
    iget-object v1, p0, LV1/d;->m:LV1/c;

    .line 33
    .line 34
    const/4 v2, -0x1

    .line 35
    if-eq p1, v2, :cond_4

    .line 36
    .line 37
    iget v3, p0, LV1/d;->c:I

    .line 38
    .line 39
    if-gt p1, v3, :cond_4

    .line 40
    .line 41
    iget-object v3, v1, LV1/c;->c:[LV1/g;

    .line 42
    .line 43
    aget-object v3, v3, p1

    .line 44
    .line 45
    if-nez v3, :cond_3

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_3
    return-object v0

    .line 49
    :cond_4
    :goto_0
    if-eq p1, v2, :cond_5

    .line 50
    .line 51
    invoke-virtual {v0}, LV1/g;->g()V

    .line 52
    .line 53
    .line 54
    :cond_5
    iget p1, p0, LV1/d;->c:I

    .line 55
    .line 56
    add-int/lit8 p1, p1, 0x1

    .line 57
    .line 58
    iput p1, p0, LV1/d;->c:I

    .line 59
    .line 60
    iget v2, p0, LV1/d;->j:I

    .line 61
    .line 62
    add-int/lit8 v2, v2, 0x1

    .line 63
    .line 64
    iput v2, p0, LV1/d;->j:I

    .line 65
    .line 66
    iput p1, v0, LV1/g;->b:I

    .line 67
    .line 68
    sget-object p0, LV1/g$a;->UNRESTRICTED:LV1/g$a;

    .line 69
    .line 70
    iput-object p0, v0, LV1/g;->j:LV1/g$a;

    .line 71
    .line 72
    iget-object p0, v1, LV1/c;->c:[LV1/g;

    .line 73
    .line 74
    aput-object v0, p0, p1

    .line 75
    .line 76
    return-object v0

    .line 77
    :cond_6
    :goto_1
    const/4 p0, 0x0

    .line 78
    return-object p0
.end method

.method public final l()LV1/b;
    .locals 5

    .line 1
    iget-object p0, p0, LV1/d;->m:LV1/c;

    .line 2
    .line 3
    iget-object v0, p0, LV1/c;->a:LV1/e;

    .line 4
    .line 5
    iget v1, v0, LV1/e;->b:I

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-lez v1, :cond_0

    .line 9
    .line 10
    add-int/lit8 v1, v1, -0x1

    .line 11
    .line 12
    iget-object v3, v0, LV1/e;->a:[Ljava/lang/Object;

    .line 13
    .line 14
    aget-object v4, v3, v1

    .line 15
    .line 16
    aput-object v2, v3, v1

    .line 17
    .line 18
    iput v1, v0, LV1/e;->b:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-object v4, v2

    .line 22
    :goto_0
    check-cast v4, LV1/b;

    .line 23
    .line 24
    if-nez v4, :cond_1

    .line 25
    .line 26
    new-instance v4, LV1/b;

    .line 27
    .line 28
    invoke-direct {v4, p0}, LV1/b;-><init>(LV1/c;)V

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_1
    iput-object v2, v4, LV1/b;->a:LV1/g;

    .line 33
    .line 34
    iget-object p0, v4, LV1/b;->d:LV1/b$a;

    .line 35
    .line 36
    invoke-interface {p0}, LV1/b$a;->clear()V

    .line 37
    .line 38
    .line 39
    const/4 p0, 0x0

    .line 40
    iput p0, v4, LV1/b;->b:F

    .line 41
    .line 42
    const/4 p0, 0x0

    .line 43
    iput-boolean p0, v4, LV1/b;->e:Z

    .line 44
    .line 45
    :goto_1
    return-object v4
.end method

.method public final m()LV1/g;
    .locals 3

    .line 1
    iget v0, p0, LV1/d;->j:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iget v1, p0, LV1/d;->f:I

    .line 6
    .line 7
    if-lt v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LV1/d;->o()V

    .line 10
    .line 11
    .line 12
    :cond_0
    sget-object v0, LV1/g$a;->SLACK:LV1/g$a;

    .line 13
    .line 14
    invoke-virtual {p0, v0}, LV1/d;->a(LV1/g$a;)LV1/g;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget v1, p0, LV1/d;->c:I

    .line 19
    .line 20
    add-int/lit8 v1, v1, 0x1

    .line 21
    .line 22
    iput v1, p0, LV1/d;->c:I

    .line 23
    .line 24
    iget v2, p0, LV1/d;->j:I

    .line 25
    .line 26
    add-int/lit8 v2, v2, 0x1

    .line 27
    .line 28
    iput v2, p0, LV1/d;->j:I

    .line 29
    .line 30
    iput v1, v0, LV1/g;->b:I

    .line 31
    .line 32
    iget-object p0, p0, LV1/d;->m:LV1/c;

    .line 33
    .line 34
    iget-object p0, p0, LV1/c;->c:[LV1/g;

    .line 35
    .line 36
    aput-object v0, p0, v1

    .line 37
    .line 38
    return-object v0
.end method

.method public final o()V
    .locals 3

    .line 1
    iget v0, p0, LV1/d;->e:I

    .line 2
    .line 3
    mul-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    iput v0, p0, LV1/d;->e:I

    .line 6
    .line 7
    iget-object v1, p0, LV1/d;->g:[LV1/b;

    .line 8
    .line 9
    invoke-static {v1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, [LV1/b;

    .line 14
    .line 15
    iput-object v0, p0, LV1/d;->g:[LV1/b;

    .line 16
    .line 17
    iget-object v0, p0, LV1/d;->m:LV1/c;

    .line 18
    .line 19
    iget-object v1, v0, LV1/c;->c:[LV1/g;

    .line 20
    .line 21
    iget v2, p0, LV1/d;->e:I

    .line 22
    .line 23
    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, [LV1/g;

    .line 28
    .line 29
    iput-object v1, v0, LV1/c;->c:[LV1/g;

    .line 30
    .line 31
    iget v0, p0, LV1/d;->e:I

    .line 32
    .line 33
    new-array v1, v0, [Z

    .line 34
    .line 35
    iput-object v1, p0, LV1/d;->i:[Z

    .line 36
    .line 37
    iput v0, p0, LV1/d;->f:I

    .line 38
    .line 39
    iput v0, p0, LV1/d;->l:I

    .line 40
    .line 41
    return-void
.end method

.method public final p()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, LV1/d;->d:LV1/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LV1/f;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, LV1/d;->i()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-boolean v1, p0, LV1/d;->h:Z

    .line 14
    .line 15
    if-eqz v1, :cond_3

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    :goto_0
    iget v2, p0, LV1/d;->k:I

    .line 19
    .line 20
    if-ge v1, v2, :cond_2

    .line 21
    .line 22
    iget-object v2, p0, LV1/d;->g:[LV1/b;

    .line 23
    .line 24
    aget-object v2, v2, v1

    .line 25
    .line 26
    iget-boolean v2, v2, LV1/b;->e:Z

    .line 27
    .line 28
    if-nez v2, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0, v0}, LV1/d;->q(LV1/f;)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    invoke-virtual {p0}, LV1/d;->i()V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_3
    invoke-virtual {p0, v0}, LV1/d;->q(LV1/f;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final q(LV1/f;)V
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    iget v3, v0, LV1/d;->k:I

    .line 5
    .line 6
    if-ge v2, v3, :cond_d

    .line 7
    .line 8
    iget-object v3, v0, LV1/d;->g:[LV1/b;

    .line 9
    .line 10
    aget-object v3, v3, v2

    .line 11
    .line 12
    iget-object v4, v3, LV1/b;->a:LV1/g;

    .line 13
    .line 14
    iget-object v4, v4, LV1/g;->j:LV1/g$a;

    .line 15
    .line 16
    sget-object v5, LV1/g$a;->UNRESTRICTED:LV1/g$a;

    .line 17
    .line 18
    if-ne v4, v5, :cond_0

    .line 19
    .line 20
    goto/16 :goto_8

    .line 21
    .line 22
    :cond_0
    iget v3, v3, LV1/b;->b:F

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    cmpg-float v3, v3, v4

    .line 26
    .line 27
    if-gez v3, :cond_c

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    const/4 v3, 0x0

    .line 31
    :goto_1
    if-nez v2, :cond_d

    .line 32
    .line 33
    const/4 v5, 0x1

    .line 34
    add-int/2addr v3, v5

    .line 35
    const/4 v6, -0x1

    .line 36
    const v7, 0x7f7fffff    # Float.MAX_VALUE

    .line 37
    .line 38
    .line 39
    move v9, v6

    .line 40
    move v10, v9

    .line 41
    const/4 v8, 0x0

    .line 42
    const/4 v11, 0x0

    .line 43
    :goto_2
    iget v12, v0, LV1/d;->k:I

    .line 44
    .line 45
    if-ge v8, v12, :cond_9

    .line 46
    .line 47
    iget-object v12, v0, LV1/d;->g:[LV1/b;

    .line 48
    .line 49
    aget-object v12, v12, v8

    .line 50
    .line 51
    iget-object v13, v12, LV1/b;->a:LV1/g;

    .line 52
    .line 53
    iget-object v13, v13, LV1/g;->j:LV1/g$a;

    .line 54
    .line 55
    sget-object v14, LV1/g$a;->UNRESTRICTED:LV1/g$a;

    .line 56
    .line 57
    if-ne v13, v14, :cond_1

    .line 58
    .line 59
    goto :goto_6

    .line 60
    :cond_1
    iget-boolean v13, v12, LV1/b;->e:Z

    .line 61
    .line 62
    if-eqz v13, :cond_2

    .line 63
    .line 64
    goto :goto_6

    .line 65
    :cond_2
    iget v13, v12, LV1/b;->b:F

    .line 66
    .line 67
    cmpg-float v13, v13, v4

    .line 68
    .line 69
    if-gez v13, :cond_8

    .line 70
    .line 71
    iget-object v13, v12, LV1/b;->d:LV1/b$a;

    .line 72
    .line 73
    invoke-interface {v13}, LV1/b$a;->e()I

    .line 74
    .line 75
    .line 76
    move-result v13

    .line 77
    const/4 v14, 0x0

    .line 78
    :goto_3
    if-ge v14, v13, :cond_8

    .line 79
    .line 80
    iget-object v15, v12, LV1/b;->d:LV1/b$a;

    .line 81
    .line 82
    invoke-interface {v15, v14}, LV1/b$a;->a(I)LV1/g;

    .line 83
    .line 84
    .line 85
    move-result-object v15

    .line 86
    iget-object v1, v12, LV1/b;->d:LV1/b$a;

    .line 87
    .line 88
    invoke-interface {v1, v15}, LV1/b$a;->h(LV1/g;)F

    .line 89
    .line 90
    .line 91
    move-result v1

    .line 92
    cmpg-float v16, v1, v4

    .line 93
    .line 94
    if-gtz v16, :cond_3

    .line 95
    .line 96
    goto :goto_5

    .line 97
    :cond_3
    const/4 v4, 0x0

    .line 98
    :goto_4
    const/16 v5, 0x9

    .line 99
    .line 100
    if-ge v4, v5, :cond_7

    .line 101
    .line 102
    iget-object v5, v15, LV1/g;->g:[F

    .line 103
    .line 104
    aget v5, v5, v4

    .line 105
    .line 106
    div-float/2addr v5, v1

    .line 107
    cmpg-float v17, v5, v7

    .line 108
    .line 109
    if-gez v17, :cond_4

    .line 110
    .line 111
    if-eq v4, v11, :cond_5

    .line 112
    .line 113
    :cond_4
    if-le v4, v11, :cond_6

    .line 114
    .line 115
    :cond_5
    iget v7, v15, LV1/g;->b:I

    .line 116
    .line 117
    move v11, v4

    .line 118
    move v10, v7

    .line 119
    move v9, v8

    .line 120
    move v7, v5

    .line 121
    :cond_6
    add-int/lit8 v4, v4, 0x1

    .line 122
    .line 123
    goto :goto_4

    .line 124
    :cond_7
    :goto_5
    add-int/lit8 v14, v14, 0x1

    .line 125
    .line 126
    const/4 v4, 0x0

    .line 127
    const/4 v5, 0x1

    .line 128
    goto :goto_3

    .line 129
    :cond_8
    :goto_6
    add-int/lit8 v8, v8, 0x1

    .line 130
    .line 131
    const/4 v4, 0x0

    .line 132
    const/4 v5, 0x1

    .line 133
    goto :goto_2

    .line 134
    :cond_9
    if-eq v9, v6, :cond_a

    .line 135
    .line 136
    iget-object v1, v0, LV1/d;->g:[LV1/b;

    .line 137
    .line 138
    aget-object v1, v1, v9

    .line 139
    .line 140
    iget-object v4, v1, LV1/b;->a:LV1/g;

    .line 141
    .line 142
    iput v6, v4, LV1/g;->c:I

    .line 143
    .line 144
    iget-object v4, v0, LV1/d;->m:LV1/c;

    .line 145
    .line 146
    iget-object v4, v4, LV1/c;->c:[LV1/g;

    .line 147
    .line 148
    aget-object v4, v4, v10

    .line 149
    .line 150
    invoke-virtual {v1, v4}, LV1/b;->g(LV1/g;)V

    .line 151
    .line 152
    .line 153
    iget-object v4, v1, LV1/b;->a:LV1/g;

    .line 154
    .line 155
    iput v9, v4, LV1/g;->c:I

    .line 156
    .line 157
    invoke-virtual {v4, v0, v1}, LV1/g;->o(LV1/d;LV1/b;)V

    .line 158
    .line 159
    .line 160
    goto :goto_7

    .line 161
    :cond_a
    const/4 v2, 0x1

    .line 162
    :goto_7
    iget v1, v0, LV1/d;->j:I

    .line 163
    .line 164
    div-int/lit8 v1, v1, 0x2

    .line 165
    .line 166
    if-le v3, v1, :cond_b

    .line 167
    .line 168
    const/4 v2, 0x1

    .line 169
    :cond_b
    const/4 v4, 0x0

    .line 170
    goto/16 :goto_1

    .line 171
    .line 172
    :cond_c
    :goto_8
    add-int/lit8 v2, v2, 0x1

    .line 173
    .line 174
    goto/16 :goto_0

    .line 175
    .line 176
    :cond_d
    invoke-virtual/range {p0 .. p1}, LV1/d;->r(LV1/b;)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v0}, LV1/d;->i()V

    .line 180
    .line 181
    .line 182
    return-void
.end method

.method public final r(LV1/b;)V
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget v2, p0, LV1/d;->j:I

    .line 4
    .line 5
    if-ge v1, v2, :cond_0

    .line 6
    .line 7
    iget-object v2, p0, LV1/d;->i:[Z

    .line 8
    .line 9
    aput-boolean v0, v2, v1

    .line 10
    .line 11
    add-int/lit8 v1, v1, 0x1

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v1, v0

    .line 15
    move v2, v1

    .line 16
    :cond_1
    :goto_1
    if-nez v1, :cond_b

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    add-int/2addr v2, v3

    .line 20
    iget v4, p0, LV1/d;->j:I

    .line 21
    .line 22
    mul-int/lit8 v4, v4, 0x2

    .line 23
    .line 24
    if-lt v2, v4, :cond_2

    .line 25
    .line 26
    goto/16 :goto_4

    .line 27
    .line 28
    :cond_2
    iget-object v4, p1, LV1/b;->a:LV1/g;

    .line 29
    .line 30
    if-eqz v4, :cond_3

    .line 31
    .line 32
    iget-object v5, p0, LV1/d;->i:[Z

    .line 33
    .line 34
    iget v4, v4, LV1/g;->b:I

    .line 35
    .line 36
    aput-boolean v3, v5, v4

    .line 37
    .line 38
    :cond_3
    iget-object v4, p0, LV1/d;->i:[Z

    .line 39
    .line 40
    invoke-interface {p1, v4}, LV1/d$a;->a([Z)LV1/g;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    if-eqz v4, :cond_5

    .line 45
    .line 46
    iget-object v5, p0, LV1/d;->i:[Z

    .line 47
    .line 48
    iget v6, v4, LV1/g;->b:I

    .line 49
    .line 50
    aget-boolean v7, v5, v6

    .line 51
    .line 52
    if-eqz v7, :cond_4

    .line 53
    .line 54
    goto :goto_4

    .line 55
    :cond_4
    aput-boolean v3, v5, v6

    .line 56
    .line 57
    :cond_5
    if-eqz v4, :cond_a

    .line 58
    .line 59
    const/4 v3, -0x1

    .line 60
    const v5, 0x7f7fffff    # Float.MAX_VALUE

    .line 61
    .line 62
    .line 63
    move v6, v0

    .line 64
    move v7, v3

    .line 65
    :goto_2
    iget v8, p0, LV1/d;->k:I

    .line 66
    .line 67
    if-ge v6, v8, :cond_9

    .line 68
    .line 69
    iget-object v8, p0, LV1/d;->g:[LV1/b;

    .line 70
    .line 71
    aget-object v8, v8, v6

    .line 72
    .line 73
    iget-object v9, v8, LV1/b;->a:LV1/g;

    .line 74
    .line 75
    iget-object v9, v9, LV1/g;->j:LV1/g$a;

    .line 76
    .line 77
    sget-object v10, LV1/g$a;->UNRESTRICTED:LV1/g$a;

    .line 78
    .line 79
    if-ne v9, v10, :cond_6

    .line 80
    .line 81
    goto :goto_3

    .line 82
    :cond_6
    iget-boolean v9, v8, LV1/b;->e:Z

    .line 83
    .line 84
    if-eqz v9, :cond_7

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_7
    iget-object v9, v8, LV1/b;->d:LV1/b$a;

    .line 88
    .line 89
    invoke-interface {v9, v4}, LV1/b$a;->i(LV1/g;)Z

    .line 90
    .line 91
    .line 92
    move-result v9

    .line 93
    if-eqz v9, :cond_8

    .line 94
    .line 95
    iget-object v9, v8, LV1/b;->d:LV1/b$a;

    .line 96
    .line 97
    invoke-interface {v9, v4}, LV1/b$a;->h(LV1/g;)F

    .line 98
    .line 99
    .line 100
    move-result v9

    .line 101
    const/4 v10, 0x0

    .line 102
    cmpg-float v10, v9, v10

    .line 103
    .line 104
    if-gez v10, :cond_8

    .line 105
    .line 106
    iget v8, v8, LV1/b;->b:F

    .line 107
    .line 108
    neg-float v8, v8

    .line 109
    div-float/2addr v8, v9

    .line 110
    cmpg-float v9, v8, v5

    .line 111
    .line 112
    if-gez v9, :cond_8

    .line 113
    .line 114
    move v7, v6

    .line 115
    move v5, v8

    .line 116
    :cond_8
    :goto_3
    add-int/lit8 v6, v6, 0x1

    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_9
    if-le v7, v3, :cond_1

    .line 120
    .line 121
    iget-object v5, p0, LV1/d;->g:[LV1/b;

    .line 122
    .line 123
    aget-object v5, v5, v7

    .line 124
    .line 125
    iget-object v6, v5, LV1/b;->a:LV1/g;

    .line 126
    .line 127
    iput v3, v6, LV1/g;->c:I

    .line 128
    .line 129
    invoke-virtual {v5, v4}, LV1/b;->g(LV1/g;)V

    .line 130
    .line 131
    .line 132
    iget-object v3, v5, LV1/b;->a:LV1/g;

    .line 133
    .line 134
    iput v7, v3, LV1/g;->c:I

    .line 135
    .line 136
    invoke-virtual {v3, p0, v5}, LV1/g;->o(LV1/d;LV1/b;)V

    .line 137
    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_a
    move v1, v3

    .line 141
    goto :goto_1

    .line 142
    :cond_b
    :goto_4
    return-void
.end method

.method public final s()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget v1, p0, LV1/d;->k:I

    .line 3
    .line 4
    if-ge v0, v1, :cond_1

    .line 5
    .line 6
    iget-object v1, p0, LV1/d;->g:[LV1/b;

    .line 7
    .line 8
    aget-object v1, v1, v0

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v2, p0, LV1/d;->m:LV1/c;

    .line 13
    .line 14
    iget-object v2, v2, LV1/c;->a:LV1/e;

    .line 15
    .line 16
    invoke-virtual {v2, v1}, LV1/e;->a(LV1/b;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v1, p0, LV1/d;->g:[LV1/b;

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    aput-object v2, v1, v0

    .line 23
    .line 24
    add-int/lit8 v0, v0, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    return-void
.end method

.method public final t()V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, LV1/d;->m:LV1/c;

    .line 4
    .line 5
    iget-object v3, v2, LV1/c;->c:[LV1/g;

    .line 6
    .line 7
    array-length v4, v3

    .line 8
    if-ge v1, v4, :cond_1

    .line 9
    .line 10
    aget-object v2, v3, v1

    .line 11
    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v2}, LV1/g;->g()V

    .line 15
    .line 16
    .line 17
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    iget-object v1, v2, LV1/c;->b:LV1/e;

    .line 21
    .line 22
    iget-object v3, p0, LV1/d;->n:[LV1/g;

    .line 23
    .line 24
    iget v4, p0, LV1/d;->o:I

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    array-length v5, v3

    .line 30
    if-le v4, v5, :cond_2

    .line 31
    .line 32
    array-length v4, v3

    .line 33
    :cond_2
    move v5, v0

    .line 34
    :goto_1
    if-ge v5, v4, :cond_4

    .line 35
    .line 36
    aget-object v6, v3, v5

    .line 37
    .line 38
    iget v7, v1, LV1/e;->b:I

    .line 39
    .line 40
    iget-object v8, v1, LV1/e;->a:[Ljava/lang/Object;

    .line 41
    .line 42
    array-length v9, v8

    .line 43
    if-ge v7, v9, :cond_3

    .line 44
    .line 45
    aput-object v6, v8, v7

    .line 46
    .line 47
    add-int/lit8 v7, v7, 0x1

    .line 48
    .line 49
    iput v7, v1, LV1/e;->b:I

    .line 50
    .line 51
    :cond_3
    add-int/lit8 v5, v5, 0x1

    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_4
    iput v0, p0, LV1/d;->o:I

    .line 55
    .line 56
    iget-object v1, v2, LV1/c;->c:[LV1/g;

    .line 57
    .line 58
    const/4 v3, 0x0

    .line 59
    invoke-static {v1, v3}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    iput v0, p0, LV1/d;->c:I

    .line 63
    .line 64
    iget-object v1, p0, LV1/d;->d:LV1/f;

    .line 65
    .line 66
    iput v0, v1, LV1/f;->h:I

    .line 67
    .line 68
    const/4 v3, 0x0

    .line 69
    iput v3, v1, LV1/b;->b:F

    .line 70
    .line 71
    const/4 v1, 0x1

    .line 72
    iput v1, p0, LV1/d;->j:I

    .line 73
    .line 74
    move v1, v0

    .line 75
    :goto_2
    iget v3, p0, LV1/d;->k:I

    .line 76
    .line 77
    if-ge v1, v3, :cond_5

    .line 78
    .line 79
    iget-object v3, p0, LV1/d;->g:[LV1/b;

    .line 80
    .line 81
    aget-object v3, v3, v1

    .line 82
    .line 83
    add-int/lit8 v1, v1, 0x1

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_5
    invoke-virtual {p0}, LV1/d;->s()V

    .line 87
    .line 88
    .line 89
    iput v0, p0, LV1/d;->k:I

    .line 90
    .line 91
    new-instance v0, LV1/b;

    .line 92
    .line 93
    invoke-direct {v0, v2}, LV1/b;-><init>(LV1/c;)V

    .line 94
    .line 95
    .line 96
    iput-object v0, p0, LV1/d;->p:LV1/b;

    .line 97
    .line 98
    return-void
.end method
