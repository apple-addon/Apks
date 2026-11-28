.class public final Lcom/apple/android/music/ui/modal/X;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/Integer;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/io/File;

.field public final d:LO0/i;

.field public final e:J

.field public final f:F

.field public final g:F

.field public final h:Ljava/lang/String;

.field public final i:Ljava/lang/Float;

.field public final j:Z

.field public final k:Z

.field public final l:LO0/i;

.field public final m:Lm1/k;

.field public final n:Lcom/apple/android/music/mediaapi/models/MediaEntity;


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/io/File;LO0/i;JFFLjava/lang/String;Ljava/lang/Float;ZLO0/i;Lm1/k;Lcom/apple/android/music/mediaapi/models/MediaEntity;I)V
    .locals 17

    move-object/from16 v0, p0

    move/from16 v1, p15

    and-int/lit8 v2, v1, 0x1

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    move-object v2, v3

    goto :goto_0

    :cond_0
    move-object/from16 v2, p1

    :goto_0
    and-int/lit8 v4, v1, 0x2

    if-eqz v4, :cond_1

    move-object v4, v3

    goto :goto_1

    :cond_1
    move-object/from16 v4, p2

    :goto_1
    and-int/lit8 v5, v1, 0x4

    if-eqz v5, :cond_2

    move-object v5, v3

    goto :goto_2

    :cond_2
    move-object/from16 v5, p3

    :goto_2
    and-int/lit8 v6, v1, 0x8

    .line 1
    sget-object v7, LO0/i$a;->a:LO0/i$a;

    if-eqz v6, :cond_3

    move-object v6, v7

    goto :goto_3

    :cond_3
    move-object/from16 v6, p4

    :goto_3
    and-int/lit8 v8, v1, 0x10

    if-eqz v8, :cond_4

    .line 2
    sget-wide v8, LV0/y;->i:J

    goto :goto_4

    :cond_4
    move-wide/from16 v8, p5

    :goto_4
    and-int/lit8 v10, v1, 0x20

    if-eqz v10, :cond_5

    const/16 v10, 0x10

    int-to-float v10, v10

    goto :goto_5

    :cond_5
    move/from16 v10, p7

    :goto_5
    and-int/lit8 v11, v1, 0x40

    if-eqz v11, :cond_6

    const/16 v11, 0x50

    int-to-float v11, v11

    goto :goto_6

    :cond_6
    move/from16 v11, p8

    :goto_6
    and-int/lit16 v12, v1, 0x80

    if-eqz v12, :cond_7

    move-object v12, v3

    goto :goto_7

    :cond_7
    move-object/from16 v12, p9

    :goto_7
    and-int/lit16 v13, v1, 0x200

    if-eqz v13, :cond_8

    move-object v13, v3

    goto :goto_8

    :cond_8
    move-object/from16 v13, p10

    :goto_8
    const v14, 0x8000

    and-int/2addr v14, v1

    if-eqz v14, :cond_9

    const/4 v14, 0x0

    goto :goto_9

    :cond_9
    move/from16 v14, p11

    :goto_9
    const/high16 v15, 0x10000

    and-int/2addr v15, v1

    if-eqz v15, :cond_a

    goto :goto_a

    :cond_a
    move-object/from16 v7, p12

    :goto_a
    const/high16 v15, 0x40000

    and-int/2addr v15, v1

    if-eqz v15, :cond_b

    move-object v15, v3

    goto :goto_b

    :cond_b
    move-object/from16 v15, p13

    :goto_b
    const/high16 v16, 0x80000

    and-int v1, v1, v16

    if-eqz v1, :cond_c

    goto :goto_c

    :cond_c
    move-object/from16 v3, p14

    .line 3
    :goto_c
    const-string v1, "modifier"

    invoke-static {v6, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "playButtonModifier"

    invoke-static {v7, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object v2, v0, Lcom/apple/android/music/ui/modal/X;->a:Ljava/lang/Integer;

    .line 6
    iput-object v4, v0, Lcom/apple/android/music/ui/modal/X;->b:Ljava/lang/String;

    .line 7
    iput-object v5, v0, Lcom/apple/android/music/ui/modal/X;->c:Ljava/io/File;

    .line 8
    iput-object v6, v0, Lcom/apple/android/music/ui/modal/X;->d:LO0/i;

    .line 9
    iput-wide v8, v0, Lcom/apple/android/music/ui/modal/X;->e:J

    .line 10
    iput v10, v0, Lcom/apple/android/music/ui/modal/X;->f:F

    .line 11
    iput v11, v0, Lcom/apple/android/music/ui/modal/X;->g:F

    .line 12
    iput-object v12, v0, Lcom/apple/android/music/ui/modal/X;->h:Ljava/lang/String;

    .line 13
    iput-object v13, v0, Lcom/apple/android/music/ui/modal/X;->i:Ljava/lang/Float;

    const/4 v1, 0x1

    .line 14
    iput-boolean v1, v0, Lcom/apple/android/music/ui/modal/X;->j:Z

    .line 15
    iput-boolean v14, v0, Lcom/apple/android/music/ui/modal/X;->k:Z

    .line 16
    iput-object v7, v0, Lcom/apple/android/music/ui/modal/X;->l:LO0/i;

    .line 17
    iput-object v15, v0, Lcom/apple/android/music/ui/modal/X;->m:Lm1/k;

    .line 18
    iput-object v3, v0, Lcom/apple/android/music/ui/modal/X;->n:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto/16 :goto_1

    .line 4
    .line 5
    :cond_0
    instance-of v0, p1, Lcom/apple/android/music/ui/modal/X;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_1
    check-cast p1, Lcom/apple/android/music/ui/modal/X;

    .line 12
    .line 13
    iget-object v0, p1, Lcom/apple/android/music/ui/modal/X;->a:Ljava/lang/Integer;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/apple/android/music/ui/modal/X;->a:Ljava/lang/Integer;

    .line 16
    .line 17
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    goto/16 :goto_0

    .line 24
    .line 25
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/X;->b:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v1, p1, Lcom/apple/android/music/ui/modal/X;->b:Ljava/lang/String;

    .line 28
    .line 29
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_3

    .line 34
    .line 35
    goto/16 :goto_0

    .line 36
    .line 37
    :cond_3
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/X;->c:Ljava/io/File;

    .line 38
    .line 39
    iget-object v1, p1, Lcom/apple/android/music/ui/modal/X;->c:Ljava/io/File;

    .line 40
    .line 41
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-nez v0, :cond_4

    .line 46
    .line 47
    goto/16 :goto_0

    .line 48
    .line 49
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/X;->d:LO0/i;

    .line 50
    .line 51
    iget-object v1, p1, Lcom/apple/android/music/ui/modal/X;->d:LO0/i;

    .line 52
    .line 53
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-nez v0, :cond_5

    .line 58
    .line 59
    goto/16 :goto_0

    .line 60
    .line 61
    :cond_5
    iget-wide v0, p0, Lcom/apple/android/music/ui/modal/X;->e:J

    .line 62
    .line 63
    iget-wide v2, p1, Lcom/apple/android/music/ui/modal/X;->e:J

    .line 64
    .line 65
    invoke-static {v0, v1, v2, v3}, LV0/y;->c(JJ)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_6

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_6
    iget v0, p0, Lcom/apple/android/music/ui/modal/X;->f:F

    .line 73
    .line 74
    iget v1, p1, Lcom/apple/android/music/ui/modal/X;->f:F

    .line 75
    .line 76
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 77
    .line 78
    .line 79
    move-result v0

    .line 80
    if-nez v0, :cond_7

    .line 81
    .line 82
    goto :goto_0

    .line 83
    :cond_7
    iget v0, p0, Lcom/apple/android/music/ui/modal/X;->g:F

    .line 84
    .line 85
    iget v1, p1, Lcom/apple/android/music/ui/modal/X;->g:F

    .line 86
    .line 87
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-nez v0, :cond_8

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_8
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/X;->h:Ljava/lang/String;

    .line 95
    .line 96
    iget-object v1, p1, Lcom/apple/android/music/ui/modal/X;->h:Ljava/lang/String;

    .line 97
    .line 98
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v0

    .line 102
    if-nez v0, :cond_9

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_9
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/X;->i:Ljava/lang/Float;

    .line 106
    .line 107
    iget-object v1, p1, Lcom/apple/android/music/ui/modal/X;->i:Ljava/lang/Float;

    .line 108
    .line 109
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-nez v0, :cond_a

    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_a
    iget-boolean v0, p0, Lcom/apple/android/music/ui/modal/X;->j:Z

    .line 117
    .line 118
    iget-boolean v1, p1, Lcom/apple/android/music/ui/modal/X;->j:Z

    .line 119
    .line 120
    if-eq v0, v1, :cond_b

    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_b
    iget-boolean v0, p0, Lcom/apple/android/music/ui/modal/X;->k:Z

    .line 124
    .line 125
    iget-boolean v1, p1, Lcom/apple/android/music/ui/modal/X;->k:Z

    .line 126
    .line 127
    if-eq v0, v1, :cond_c

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_c
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/X;->l:LO0/i;

    .line 131
    .line 132
    iget-object v1, p1, Lcom/apple/android/music/ui/modal/X;->l:LO0/i;

    .line 133
    .line 134
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-nez v0, :cond_d

    .line 139
    .line 140
    goto :goto_0

    .line 141
    :cond_d
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/X;->m:Lm1/k;

    .line 142
    .line 143
    iget-object v1, p1, Lcom/apple/android/music/ui/modal/X;->m:Lm1/k;

    .line 144
    .line 145
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    if-nez v0, :cond_e

    .line 150
    .line 151
    goto :goto_0

    .line 152
    :cond_e
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/X;->n:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 153
    .line 154
    iget-object p1, p1, Lcom/apple/android/music/ui/modal/X;->n:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 155
    .line 156
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 157
    .line 158
    .line 159
    move-result p0

    .line 160
    if-nez p0, :cond_f

    .line 161
    .line 162
    :goto_0
    const/4 p0, 0x0

    .line 163
    return p0

    .line 164
    :cond_f
    :goto_1
    const/4 p0, 0x1

    .line 165
    return p0
.end method

.method public final hashCode()I
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/ui/modal/X;->a:Ljava/lang/Integer;

    .line 3
    .line 4
    if-nez v1, :cond_0

    .line 5
    .line 6
    move v1, v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    :goto_0
    const/16 v2, 0x1f

    .line 13
    .line 14
    mul-int/2addr v1, v2

    .line 15
    iget-object v3, p0, Lcom/apple/android/music/ui/modal/X;->b:Ljava/lang/String;

    .line 16
    .line 17
    if-nez v3, :cond_1

    .line 18
    .line 19
    move v3, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    :goto_1
    add-int/2addr v1, v3

    .line 26
    mul-int/2addr v1, v2

    .line 27
    iget-object v3, p0, Lcom/apple/android/music/ui/modal/X;->c:Ljava/io/File;

    .line 28
    .line 29
    if-nez v3, :cond_2

    .line 30
    .line 31
    move v3, v0

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    invoke-virtual {v3}, Ljava/io/File;->hashCode()I

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    :goto_2
    add-int/2addr v1, v3

    .line 38
    mul-int/2addr v1, v2

    .line 39
    iget-object v3, p0, Lcom/apple/android/music/ui/modal/X;->d:LO0/i;

    .line 40
    .line 41
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    add-int/2addr v3, v1

    .line 46
    mul-int/2addr v3, v2

    .line 47
    sget v1, LV0/y;->j:I

    .line 48
    .line 49
    iget-wide v4, p0, Lcom/apple/android/music/ui/modal/X;->e:J

    .line 50
    .line 51
    invoke-static {v3, v2, v4, v5}, LF9/h;->b(IIJ)I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    iget v3, p0, Lcom/apple/android/music/ui/modal/X;->f:F

    .line 56
    .line 57
    invoke-static {v3, v1, v2}, LF9/g;->b(FII)I

    .line 58
    .line 59
    .line 60
    move-result v1

    .line 61
    iget v3, p0, Lcom/apple/android/music/ui/modal/X;->g:F

    .line 62
    .line 63
    invoke-static {v3, v1, v2}, LF9/g;->b(FII)I

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    iget-object v3, p0, Lcom/apple/android/music/ui/modal/X;->h:Ljava/lang/String;

    .line 68
    .line 69
    if-nez v3, :cond_3

    .line 70
    .line 71
    move v3, v0

    .line 72
    goto :goto_3

    .line 73
    :cond_3
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    :goto_3
    add-int/2addr v1, v3

    .line 78
    const/16 v3, 0x3c1

    .line 79
    .line 80
    mul-int/2addr v1, v3

    .line 81
    iget-object v4, p0, Lcom/apple/android/music/ui/modal/X;->i:Ljava/lang/Float;

    .line 82
    .line 83
    if-nez v4, :cond_4

    .line 84
    .line 85
    move v4, v0

    .line 86
    goto :goto_4

    .line 87
    :cond_4
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    :goto_4
    add-int/2addr v1, v4

    .line 92
    mul-int/lit16 v1, v1, 0x745f

    .line 93
    .line 94
    invoke-static {v1, v2, v0}, LF9/j;->b(IIZ)I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    iget-boolean v4, p0, Lcom/apple/android/music/ui/modal/X;->j:Z

    .line 99
    .line 100
    invoke-static {v1, v3, v4}, LF9/j;->b(IIZ)I

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    iget-boolean v4, p0, Lcom/apple/android/music/ui/modal/X;->k:Z

    .line 105
    .line 106
    invoke-static {v1, v2, v4}, LF9/j;->b(IIZ)I

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    iget-object v4, p0, Lcom/apple/android/music/ui/modal/X;->l:LO0/i;

    .line 111
    .line 112
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    add-int/2addr v4, v1

    .line 117
    mul-int/2addr v4, v3

    .line 118
    iget-object v1, p0, Lcom/apple/android/music/ui/modal/X;->m:Lm1/k;

    .line 119
    .line 120
    if-nez v1, :cond_5

    .line 121
    .line 122
    move v1, v0

    .line 123
    goto :goto_5

    .line 124
    :cond_5
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    :goto_5
    add-int/2addr v4, v1

    .line 129
    mul-int/2addr v4, v2

    .line 130
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/X;->n:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 131
    .line 132
    if-nez p0, :cond_6

    .line 133
    .line 134
    goto :goto_6

    .line 135
    :cond_6
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->hashCode()I

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    :goto_6
    add-int/2addr v4, v0

    .line 140
    return v4
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/ui/modal/X;->e:J

    .line 2
    .line 3
    invoke-static {v0, v1}, LV0/y;->i(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Lcom/apple/android/music/ui/modal/X;->f:F

    .line 8
    .line 9
    invoke-static {v1}, LO1/f;->g(F)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget v2, p0, Lcom/apple/android/music/ui/modal/X;->g:F

    .line 14
    .line 15
    invoke-static {v2}, LO1/f;->g(F)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    new-instance v3, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    const-string v4, "ContextMenuImageState(drawableId="

    .line 22
    .line 23
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object v4, p0, Lcom/apple/android/music/ui/modal/X;->a:Ljava/lang/Integer;

    .line 27
    .line 28
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v4, ", imageData="

    .line 32
    .line 33
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    iget-object v4, p0, Lcom/apple/android/music/ui/modal/X;->b:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v4, ", file="

    .line 42
    .line 43
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    iget-object v4, p0, Lcom/apple/android/music/ui/modal/X;->c:Ljava/io/File;

    .line 47
    .line 48
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v4, ", modifier="

    .line 52
    .line 53
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    iget-object v4, p0, Lcom/apple/android/music/ui/modal/X;->d:LO0/i;

    .line 57
    .line 58
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    const-string v4, ", iconColor="

    .line 62
    .line 63
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string v0, ", iconSize="

    .line 70
    .line 71
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    const-string v0, ", imageSize="

    .line 75
    .line 76
    const-string v4, ", cropCode="

    .line 77
    .line 78
    invoke-static {v3, v1, v0, v2, v4}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/X;->h:Ljava/lang/String;

    .line 82
    .line 83
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    const-string v0, ", format=null, iconAspectRatio="

    .line 87
    .line 88
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/X;->i:Ljava/lang/Float;

    .line 92
    .line 93
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    const-string v0, ", imageRatio=null, colorFilter=null, ignoreAspectRatio=false, ignoreBackgroundColor="

    .line 97
    .line 98
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    iget-boolean v0, p0, Lcom/apple/android/music/ui/modal/X;->j:Z

    .line 102
    .line 103
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string v0, ", contentDescription=null, isPlayableContent="

    .line 107
    .line 108
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    iget-boolean v0, p0, Lcom/apple/android/music/ui/modal/X;->k:Z

    .line 112
    .line 113
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 114
    .line 115
    .line 116
    const-string v0, ", playButtonModifier="

    .line 117
    .line 118
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/X;->l:LO0/i;

    .line 122
    .line 123
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    const-string v0, ", onStateCallback=null, contentScale="

    .line 127
    .line 128
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/X;->m:Lm1/k;

    .line 132
    .line 133
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    const-string v0, ", mediaEntity="

    .line 137
    .line 138
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 139
    .line 140
    .line 141
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/X;->n:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 142
    .line 143
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    const-string p0, ")"

    .line 147
    .line 148
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    .line 150
    .line 151
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p0

    .line 155
    return-object p0
.end method
