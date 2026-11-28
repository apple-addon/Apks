.class public final Lla/d;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LN5/B;

.field public final b:LI/Q;

.field public final c:LBa/W;

.field public final d:LBa/X;

.field public final e:LGj/l;

.field public final f:LU5/V;

.field public final g:Lla/a0;

.field public final h:Lla/b0;

.field public final i:Lla/c0;

.field public final j:LSa/p;

.field public final k:LK/F;

.field public final l:LO/l;

.field public final m:Lbi/d;

.field public final n:Lcom/apple/android/music/profiles2/ArtistFragment$a;

.field public final o:Lcom/apple/android/music/profiles2/ArtistFragment$b;

.field public final p:LCk/e0;

.field public final q:Lcom/apple/android/music/profiles2/ArtistFragment$c;

.field public final r:Lcom/apple/android/music/profiles2/ArtistFragment$d;

.field public final s:Lcom/apple/android/music/profiles2/ArtistFragment$e;


# direct methods
.method public constructor <init>(LN5/B;LI/Q;LBa/W;LBa/X;LGj/l;LU5/V;Lla/a0;Lla/b0;Lla/c0;LSa/p;LK/F;LO/l;Lbi/d;Lcom/apple/android/music/profiles2/ArtistFragment$a;Lcom/apple/android/music/profiles2/ArtistFragment$b;LCk/e0;Lcom/apple/android/music/profiles2/ArtistFragment$c;Lcom/apple/android/music/profiles2/ArtistFragment$d;Lcom/apple/android/music/profiles2/ArtistFragment$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/d;->a:LN5/B;

    .line 5
    .line 6
    iput-object p2, p0, Lla/d;->b:LI/Q;

    .line 7
    .line 8
    iput-object p3, p0, Lla/d;->c:LBa/W;

    .line 9
    .line 10
    iput-object p4, p0, Lla/d;->d:LBa/X;

    .line 11
    .line 12
    iput-object p5, p0, Lla/d;->e:LGj/l;

    .line 13
    .line 14
    iput-object p6, p0, Lla/d;->f:LU5/V;

    .line 15
    .line 16
    iput-object p7, p0, Lla/d;->g:Lla/a0;

    .line 17
    .line 18
    iput-object p8, p0, Lla/d;->h:Lla/b0;

    .line 19
    .line 20
    iput-object p9, p0, Lla/d;->i:Lla/c0;

    .line 21
    .line 22
    iput-object p10, p0, Lla/d;->j:LSa/p;

    .line 23
    .line 24
    iput-object p11, p0, Lla/d;->k:LK/F;

    .line 25
    .line 26
    iput-object p12, p0, Lla/d;->l:LO/l;

    .line 27
    .line 28
    iput-object p13, p0, Lla/d;->m:Lbi/d;

    .line 29
    .line 30
    iput-object p14, p0, Lla/d;->n:Lcom/apple/android/music/profiles2/ArtistFragment$a;

    .line 31
    .line 32
    iput-object p15, p0, Lla/d;->o:Lcom/apple/android/music/profiles2/ArtistFragment$b;

    .line 33
    .line 34
    move-object/from16 p1, p16

    .line 35
    .line 36
    iput-object p1, p0, Lla/d;->p:LCk/e0;

    .line 37
    .line 38
    move-object/from16 p1, p17

    .line 39
    .line 40
    iput-object p1, p0, Lla/d;->q:Lcom/apple/android/music/profiles2/ArtistFragment$c;

    .line 41
    .line 42
    move-object/from16 p1, p18

    .line 43
    .line 44
    iput-object p1, p0, Lla/d;->r:Lcom/apple/android/music/profiles2/ArtistFragment$d;

    .line 45
    .line 46
    move-object/from16 p1, p19

    .line 47
    .line 48
    iput-object p1, p0, Lla/d;->s:Lcom/apple/android/music/profiles2/ArtistFragment$e;

    .line 49
    .line 50
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto/16 :goto_1

    .line 4
    .line 5
    :cond_0
    instance-of v0, p1, Lla/d;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_1
    check-cast p1, Lla/d;

    .line 12
    .line 13
    iget-object v0, p1, Lla/d;->a:LN5/B;

    .line 14
    .line 15
    iget-object v1, p0, Lla/d;->a:LN5/B;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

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
    iget-object v0, p0, Lla/d;->b:LI/Q;

    .line 26
    .line 27
    iget-object v1, p1, Lla/d;->b:LI/Q;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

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
    iget-object v0, p0, Lla/d;->c:LBa/W;

    .line 38
    .line 39
    iget-object v1, p1, Lla/d;->c:LBa/W;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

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
    iget-object v0, p0, Lla/d;->d:LBa/X;

    .line 50
    .line 51
    iget-object v1, p1, Lla/d;->d:LBa/X;

    .line 52
    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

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
    iget-object v0, p0, Lla/d;->e:LGj/l;

    .line 62
    .line 63
    iget-object v1, p1, Lla/d;->e:LGj/l;

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-nez v0, :cond_6

    .line 70
    .line 71
    goto/16 :goto_0

    .line 72
    .line 73
    :cond_6
    iget-object v0, p0, Lla/d;->f:LU5/V;

    .line 74
    .line 75
    iget-object v1, p1, Lla/d;->f:LU5/V;

    .line 76
    .line 77
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-nez v0, :cond_7

    .line 82
    .line 83
    goto/16 :goto_0

    .line 84
    .line 85
    :cond_7
    iget-object v0, p0, Lla/d;->g:Lla/a0;

    .line 86
    .line 87
    iget-object v1, p1, Lla/d;->g:Lla/a0;

    .line 88
    .line 89
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    if-nez v0, :cond_8

    .line 94
    .line 95
    goto/16 :goto_0

    .line 96
    .line 97
    :cond_8
    iget-object v0, p0, Lla/d;->h:Lla/b0;

    .line 98
    .line 99
    iget-object v1, p1, Lla/d;->h:Lla/b0;

    .line 100
    .line 101
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-nez v0, :cond_9

    .line 106
    .line 107
    goto/16 :goto_0

    .line 108
    .line 109
    :cond_9
    iget-object v0, p0, Lla/d;->i:Lla/c0;

    .line 110
    .line 111
    iget-object v1, p1, Lla/d;->i:Lla/c0;

    .line 112
    .line 113
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-nez v0, :cond_a

    .line 118
    .line 119
    goto/16 :goto_0

    .line 120
    .line 121
    :cond_a
    iget-object v0, p0, Lla/d;->j:LSa/p;

    .line 122
    .line 123
    iget-object v1, p1, Lla/d;->j:LSa/p;

    .line 124
    .line 125
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-nez v0, :cond_b

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_b
    iget-object v0, p0, Lla/d;->k:LK/F;

    .line 133
    .line 134
    iget-object v1, p1, Lla/d;->k:LK/F;

    .line 135
    .line 136
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-nez v0, :cond_c

    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_c
    iget-object v0, p0, Lla/d;->l:LO/l;

    .line 144
    .line 145
    iget-object v1, p1, Lla/d;->l:LO/l;

    .line 146
    .line 147
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    move-result v0

    .line 151
    if-nez v0, :cond_d

    .line 152
    .line 153
    goto :goto_0

    .line 154
    :cond_d
    iget-object v0, p0, Lla/d;->m:Lbi/d;

    .line 155
    .line 156
    iget-object v1, p1, Lla/d;->m:Lbi/d;

    .line 157
    .line 158
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v0

    .line 162
    if-nez v0, :cond_e

    .line 163
    .line 164
    goto :goto_0

    .line 165
    :cond_e
    iget-object v0, p0, Lla/d;->n:Lcom/apple/android/music/profiles2/ArtistFragment$a;

    .line 166
    .line 167
    iget-object v1, p1, Lla/d;->n:Lcom/apple/android/music/profiles2/ArtistFragment$a;

    .line 168
    .line 169
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/j;->equals(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v0

    .line 173
    if-nez v0, :cond_f

    .line 174
    .line 175
    goto :goto_0

    .line 176
    :cond_f
    iget-object v0, p0, Lla/d;->o:Lcom/apple/android/music/profiles2/ArtistFragment$b;

    .line 177
    .line 178
    iget-object v1, p1, Lla/d;->o:Lcom/apple/android/music/profiles2/ArtistFragment$b;

    .line 179
    .line 180
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/j;->equals(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v0

    .line 184
    if-nez v0, :cond_10

    .line 185
    .line 186
    goto :goto_0

    .line 187
    :cond_10
    iget-object v0, p0, Lla/d;->p:LCk/e0;

    .line 188
    .line 189
    iget-object v1, p1, Lla/d;->p:LCk/e0;

    .line 190
    .line 191
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v0

    .line 195
    if-nez v0, :cond_11

    .line 196
    .line 197
    goto :goto_0

    .line 198
    :cond_11
    iget-object v0, p0, Lla/d;->q:Lcom/apple/android/music/profiles2/ArtistFragment$c;

    .line 199
    .line 200
    iget-object v1, p1, Lla/d;->q:Lcom/apple/android/music/profiles2/ArtistFragment$c;

    .line 201
    .line 202
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/j;->equals(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v0

    .line 206
    if-nez v0, :cond_12

    .line 207
    .line 208
    goto :goto_0

    .line 209
    :cond_12
    iget-object v0, p0, Lla/d;->r:Lcom/apple/android/music/profiles2/ArtistFragment$d;

    .line 210
    .line 211
    iget-object v1, p1, Lla/d;->r:Lcom/apple/android/music/profiles2/ArtistFragment$d;

    .line 212
    .line 213
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/j;->equals(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    if-nez v0, :cond_13

    .line 218
    .line 219
    goto :goto_0

    .line 220
    :cond_13
    iget-object p0, p0, Lla/d;->s:Lcom/apple/android/music/profiles2/ArtistFragment$e;

    .line 221
    .line 222
    iget-object p1, p1, Lla/d;->s:Lcom/apple/android/music/profiles2/ArtistFragment$e;

    .line 223
    .line 224
    invoke-virtual {p0, p1}, Lkotlin/jvm/internal/j;->equals(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result p0

    .line 228
    if-nez p0, :cond_14

    .line 229
    .line 230
    :goto_0
    const/4 p0, 0x0

    .line 231
    return p0

    .line 232
    :cond_14
    :goto_1
    const/4 p0, 0x1

    .line 233
    return p0
.end method

.method public final hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lla/d;->a:LN5/B;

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
    iget-object v1, p0, Lla/d;->b:LI/Q;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    mul-int/lit8 v1, v1, 0x1f

    .line 17
    .line 18
    iget-object v0, p0, Lla/d;->c:LBa/W;

    .line 19
    .line 20
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v1

    .line 25
    mul-int/lit8 v0, v0, 0x1f

    .line 26
    .line 27
    iget-object v1, p0, Lla/d;->d:LBa/X;

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    add-int/2addr v1, v0

    .line 34
    mul-int/lit8 v1, v1, 0x1f

    .line 35
    .line 36
    iget-object v0, p0, Lla/d;->e:LGj/l;

    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    add-int/2addr v0, v1

    .line 43
    mul-int/lit8 v0, v0, 0x1f

    .line 44
    .line 45
    iget-object v1, p0, Lla/d;->f:LU5/V;

    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    add-int/2addr v1, v0

    .line 52
    mul-int/lit8 v1, v1, 0x1f

    .line 53
    .line 54
    iget-object v0, p0, Lla/d;->g:Lla/a0;

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    add-int/2addr v0, v1

    .line 61
    mul-int/lit8 v0, v0, 0x1f

    .line 62
    .line 63
    iget-object v1, p0, Lla/d;->h:Lla/b0;

    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    add-int/2addr v1, v0

    .line 70
    mul-int/lit8 v1, v1, 0x1f

    .line 71
    .line 72
    iget-object v0, p0, Lla/d;->i:Lla/c0;

    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    add-int/2addr v0, v1

    .line 79
    mul-int/lit8 v0, v0, 0x1f

    .line 80
    .line 81
    iget-object v1, p0, Lla/d;->j:LSa/p;

    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 84
    .line 85
    .line 86
    move-result v1

    .line 87
    add-int/2addr v1, v0

    .line 88
    mul-int/lit8 v1, v1, 0x1f

    .line 89
    .line 90
    iget-object v0, p0, Lla/d;->k:LK/F;

    .line 91
    .line 92
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    add-int/2addr v0, v1

    .line 97
    mul-int/lit8 v0, v0, 0x1f

    .line 98
    .line 99
    iget-object v1, p0, Lla/d;->l:LO/l;

    .line 100
    .line 101
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    add-int/2addr v1, v0

    .line 106
    mul-int/lit8 v1, v1, 0x1f

    .line 107
    .line 108
    iget-object v0, p0, Lla/d;->m:Lbi/d;

    .line 109
    .line 110
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    add-int/2addr v0, v1

    .line 115
    mul-int/lit8 v0, v0, 0x1f

    .line 116
    .line 117
    iget-object v1, p0, Lla/d;->n:Lcom/apple/android/music/profiles2/ArtistFragment$a;

    .line 118
    .line 119
    invoke-virtual {v1}, Lkotlin/jvm/internal/j;->hashCode()I

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    add-int/2addr v1, v0

    .line 124
    mul-int/lit8 v1, v1, 0x1f

    .line 125
    .line 126
    iget-object v0, p0, Lla/d;->o:Lcom/apple/android/music/profiles2/ArtistFragment$b;

    .line 127
    .line 128
    invoke-virtual {v0}, Lkotlin/jvm/internal/j;->hashCode()I

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    add-int/2addr v0, v1

    .line 133
    mul-int/lit8 v0, v0, 0x1f

    .line 134
    .line 135
    iget-object v1, p0, Lla/d;->p:LCk/e0;

    .line 136
    .line 137
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    add-int/2addr v1, v0

    .line 142
    mul-int/lit8 v1, v1, 0x1f

    .line 143
    .line 144
    iget-object v0, p0, Lla/d;->q:Lcom/apple/android/music/profiles2/ArtistFragment$c;

    .line 145
    .line 146
    invoke-virtual {v0}, Lkotlin/jvm/internal/j;->hashCode()I

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    add-int/2addr v0, v1

    .line 151
    mul-int/lit8 v0, v0, 0x1f

    .line 152
    .line 153
    iget-object v1, p0, Lla/d;->r:Lcom/apple/android/music/profiles2/ArtistFragment$d;

    .line 154
    .line 155
    invoke-virtual {v1}, Lkotlin/jvm/internal/j;->hashCode()I

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    add-int/2addr v1, v0

    .line 160
    mul-int/lit8 v1, v1, 0x1f

    .line 161
    .line 162
    iget-object p0, p0, Lla/d;->s:Lcom/apple/android/music/profiles2/ArtistFragment$e;

    .line 163
    .line 164
    invoke-virtual {p0}, Lkotlin/jvm/internal/j;->hashCode()I

    .line 165
    .line 166
    .line 167
    move-result p0

    .line 168
    add-int/2addr p0, v1

    .line 169
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "ArtistContentCallbacks(onReload="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lla/d;->a:LN5/B;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", onLogPageEvent="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lla/d;->b:LI/Q;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", onSetToolbarCollapseViewVisible="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lla/d;->c:LBa/W;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", onInfoClicked="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lla/d;->d:LBa/X;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", onPlayClicked="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, Lla/d;->e:LGj/l;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", onFavoriteClicked="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object v1, p0, Lla/d;->f:LU5/V;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v1, ", onHeaderClicked="

    .line 64
    .line 65
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-object v1, p0, Lla/d;->g:Lla/a0;

    .line 69
    .line 70
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v1, ", onLockupClicked="

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget-object v1, p0, Lla/d;->h:Lla/b0;

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v1, ", onLockupLongClicked="

    .line 84
    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget-object v1, p0, Lla/d;->i:Lla/c0;

    .line 89
    .line 90
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v1, ", onConcertBadgeClicked="

    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-object v1, p0, Lla/d;->j:LSa/p;

    .line 99
    .line 100
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v1, ", onSpotlightActionButtonClicked="

    .line 104
    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    iget-object v1, p0, Lla/d;->k:LK/F;

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string v1, ", onSpotlightProgressClick="

    .line 114
    .line 115
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    iget-object v1, p0, Lla/d;->l:LO/l;

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string v1, ", onOptionsItemClick="

    .line 124
    .line 125
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    iget-object v1, p0, Lla/d;->m:Lbi/d;

    .line 129
    .line 130
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    const-string v1, ", isAddMusicMode="

    .line 134
    .line 135
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    .line 137
    .line 138
    iget-object v1, p0, Lla/d;->n:Lcom/apple/android/music/profiles2/ArtistFragment$a;

    .line 139
    .line 140
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    const-string v1, ", classicalUrl="

    .line 144
    .line 145
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 146
    .line 147
    .line 148
    iget-object v1, p0, Lla/d;->o:Lcom/apple/android/music/profiles2/ArtistFragment$b;

    .line 149
    .line 150
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 151
    .line 152
    .line 153
    const-string v1, ", onClassicalClicked="

    .line 154
    .line 155
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    iget-object v1, p0, Lla/d;->p:LCk/e0;

    .line 159
    .line 160
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    const-string v1, ", shouldShowClassicalTooltip="

    .line 164
    .line 165
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    iget-object v1, p0, Lla/d;->q:Lcom/apple/android/music/profiles2/ArtistFragment$c;

    .line 169
    .line 170
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    const-string v1, ", onClassicalTooltipShown="

    .line 174
    .line 175
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    iget-object v1, p0, Lla/d;->r:Lcom/apple/android/music/profiles2/ArtistFragment$d;

    .line 179
    .line 180
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    const-string v1, ", onClassicalTooltipDismissed="

    .line 184
    .line 185
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    .line 187
    .line 188
    iget-object p0, p0, Lla/d;->s:Lcom/apple/android/music/profiles2/ArtistFragment$e;

    .line 189
    .line 190
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 191
    .line 192
    .line 193
    const-string p0, ")"

    .line 194
    .line 195
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 196
    .line 197
    .line 198
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    return-object p0
.end method
