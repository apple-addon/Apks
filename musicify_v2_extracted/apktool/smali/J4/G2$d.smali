.class public final LJ4/G2$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz3/F$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/G2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation


# instance fields
.field public final a:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "LJ4/G2;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "LJ4/n4;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LJ4/G2;LJ4/n4;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 5
    .line 6
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LJ4/G2$d;->a:Ljava/lang/ref/WeakReference;

    .line 10
    .line 11
    new-instance p1, Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-direct {p1, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final i()LJ4/G2;
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/G2$d;->a:Ljava/lang/ref/WeakReference;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LJ4/G2;

    .line 8
    .line 9
    return-object p0
.end method

.method public final onAudioAttributesChanged(Lz3/f;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, LJ4/n4;

    .line 18
    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget-object p0, v0, LJ4/G2;->s:LJ4/m4;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, LJ4/m4;->a(Lz3/f;)LJ4/m4;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iput-object p0, v0, LJ4/G2;->s:LJ4/m4;

    .line 29
    .line 30
    iget-object p0, v0, LJ4/G2;->c:LJ4/G2$c;

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-virtual {p0, v1, v1}, LJ4/G2$c;->a(ZZ)V

    .line 34
    .line 35
    .line 36
    :try_start_0
    iget-object p0, v0, LJ4/G2;->h:LJ4/a3;

    .line 37
    .line 38
    iget-object p0, p0, LJ4/a3;->h:LJ4/a3$d;

    .line 39
    .line 40
    iget-object p0, p0, LJ4/a3$d;->e:LJ4/a3;

    .line 41
    .line 42
    iget-object v0, p0, LJ4/a3;->f:LJ4/G2;

    .line 43
    .line 44
    iget-object v0, v0, LJ4/G2;->t:LJ4/n4;

    .line 45
    .line 46
    invoke-virtual {v0}, LJ4/n4;->Q()Lz3/o;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget v0, v0, Lz3/o;->a:I

    .line 51
    .line 52
    if-nez v0, :cond_2

    .line 53
    .line 54
    iget-object p0, p0, LJ4/a3;->l:LK4/A;

    .line 55
    .line 56
    iget-object p0, p0, LK4/A;->a:LK4/A$f;

    .line 57
    .line 58
    iget-object p0, p0, LK4/A$d;->a:Landroid/media/session/MediaSession;

    .line 59
    .line 60
    invoke-virtual {p1}, Lz3/f;->c()Landroid/media/AudioAttributes;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {p0, p1}, Landroid/media/session/MediaSession;->setPlaybackToLocal(Landroid/media/AudioAttributes;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :catch_0
    move-exception p0

    .line 69
    const-string p1, "Exception in using media1 API"

    .line 70
    .line 71
    invoke-static {p1, p0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    :goto_0
    return-void
.end method

.method public final onAudioSessionIdChanged(I)V
    .locals 39

    .line 1
    invoke-virtual/range {p0 .. p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_2

    .line 8
    .line 9
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 10
    .line 11
    .line 12
    move-object/from16 v1, p0

    .line 13
    .line 14
    iget-object v1, v1, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, LJ4/n4;

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_1
    iget-object v1, v0, LJ4/G2;->s:LJ4/m4;

    .line 27
    .line 28
    iget-object v13, v1, LJ4/m4;->j:Lz3/M;

    .line 29
    .line 30
    invoke-virtual {v13}, Lz3/M;->p()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    const/4 v3, 0x1

    .line 35
    iget-object v5, v1, LJ4/m4;->c:LJ4/u4;

    .line 36
    .line 37
    if-nez v2, :cond_3

    .line 38
    .line 39
    iget-object v2, v5, LJ4/u4;->a:Lz3/F$d;

    .line 40
    .line 41
    iget v2, v2, Lz3/F$d;->b:I

    .line 42
    .line 43
    invoke-virtual {v13}, Lz3/M;->o()I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-ge v2, v4, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    const/4 v2, 0x0

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    :goto_0
    move v2, v3

    .line 53
    :goto_1
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 54
    .line 55
    .line 56
    new-instance v2, LJ4/m4;

    .line 57
    .line 58
    iget-wide v6, v1, LJ4/m4;->D:J

    .line 59
    .line 60
    iget-wide v8, v1, LJ4/m4;->E:J

    .line 61
    .line 62
    move v4, v3

    .line 63
    iget-object v3, v1, LJ4/m4;->a:Lz3/D;

    .line 64
    .line 65
    move v10, v4

    .line 66
    iget v4, v1, LJ4/m4;->b:I

    .line 67
    .line 68
    move-wide/from16 v33, v6

    .line 69
    .line 70
    iget-object v6, v1, LJ4/m4;->d:Lz3/F$d;

    .line 71
    .line 72
    iget-object v7, v1, LJ4/m4;->e:Lz3/F$d;

    .line 73
    .line 74
    move-wide/from16 v35, v8

    .line 75
    .line 76
    iget v8, v1, LJ4/m4;->f:I

    .line 77
    .line 78
    iget-object v9, v1, LJ4/m4;->g:Lz3/E;

    .line 79
    .line 80
    move v11, v10

    .line 81
    iget v10, v1, LJ4/m4;->h:I

    .line 82
    .line 83
    move v12, v11

    .line 84
    iget-boolean v11, v1, LJ4/m4;->i:Z

    .line 85
    .line 86
    move v14, v12

    .line 87
    iget-object v12, v1, LJ4/m4;->l:Lz3/W;

    .line 88
    .line 89
    move v15, v14

    .line 90
    iget v14, v1, LJ4/m4;->k:I

    .line 91
    .line 92
    move/from16 v16, v15

    .line 93
    .line 94
    iget-object v15, v1, LJ4/m4;->m:Lz3/y;

    .line 95
    .line 96
    move-object/from16 p0, v2

    .line 97
    .line 98
    iget v2, v1, LJ4/m4;->n:F

    .line 99
    .line 100
    move/from16 v17, v2

    .line 101
    .line 102
    iget v2, v1, LJ4/m4;->o:F

    .line 103
    .line 104
    move/from16 v18, v2

    .line 105
    .line 106
    iget-object v2, v1, LJ4/m4;->q:Lz3/f;

    .line 107
    .line 108
    move-object/from16 v19, v2

    .line 109
    .line 110
    iget-object v2, v1, LJ4/m4;->r:LB3/c;

    .line 111
    .line 112
    move-object/from16 v20, v2

    .line 113
    .line 114
    iget-object v2, v1, LJ4/m4;->s:Lz3/o;

    .line 115
    .line 116
    move-object/from16 v21, v2

    .line 117
    .line 118
    iget v2, v1, LJ4/m4;->t:I

    .line 119
    .line 120
    move/from16 v22, v2

    .line 121
    .line 122
    iget-boolean v2, v1, LJ4/m4;->u:Z

    .line 123
    .line 124
    move/from16 v23, v2

    .line 125
    .line 126
    iget-boolean v2, v1, LJ4/m4;->v:Z

    .line 127
    .line 128
    move/from16 v24, v2

    .line 129
    .line 130
    iget v2, v1, LJ4/m4;->w:I

    .line 131
    .line 132
    move/from16 v25, v2

    .line 133
    .line 134
    iget v2, v1, LJ4/m4;->z:I

    .line 135
    .line 136
    move/from16 v26, v2

    .line 137
    .line 138
    iget v2, v1, LJ4/m4;->A:I

    .line 139
    .line 140
    move/from16 v27, v2

    .line 141
    .line 142
    iget-boolean v2, v1, LJ4/m4;->x:Z

    .line 143
    .line 144
    move/from16 v28, v2

    .line 145
    .line 146
    iget-boolean v2, v1, LJ4/m4;->y:Z

    .line 147
    .line 148
    move/from16 v29, v2

    .line 149
    .line 150
    iget-object v2, v1, LJ4/m4;->B:Lz3/y;

    .line 151
    .line 152
    move-object/from16 v31, v2

    .line 153
    .line 154
    move-object/from16 v30, v3

    .line 155
    .line 156
    iget-wide v2, v1, LJ4/m4;->C:J

    .line 157
    .line 158
    move-wide/from16 v37, v2

    .line 159
    .line 160
    iget-object v2, v1, LJ4/m4;->F:Lz3/Q;

    .line 161
    .line 162
    iget-object v1, v1, LJ4/m4;->G:Lz3/P;

    .line 163
    .line 164
    move-object/from16 v3, v30

    .line 165
    .line 166
    move-object/from16 v30, v31

    .line 167
    .line 168
    move-wide/from16 v31, v37

    .line 169
    .line 170
    move-object/from16 v38, v1

    .line 171
    .line 172
    move-object/from16 v37, v2

    .line 173
    .line 174
    move/from16 v1, v16

    .line 175
    .line 176
    move/from16 v16, v17

    .line 177
    .line 178
    move/from16 v17, v18

    .line 179
    .line 180
    move-object/from16 v18, v19

    .line 181
    .line 182
    move-object/from16 v2, p0

    .line 183
    .line 184
    move/from16 v19, p1

    .line 185
    .line 186
    invoke-direct/range {v2 .. v38}, LJ4/m4;-><init>(Lz3/D;ILJ4/u4;Lz3/F$d;Lz3/F$d;ILz3/E;IZLz3/W;Lz3/M;ILz3/y;FFLz3/f;ILB3/c;Lz3/o;IZZIIIZZLz3/y;JJJLz3/Q;Lz3/P;)V

    .line 187
    .line 188
    .line 189
    iput-object v2, v0, LJ4/G2;->s:LJ4/m4;

    .line 190
    .line 191
    iget-object v2, v0, LJ4/G2;->c:LJ4/G2$c;

    .line 192
    .line 193
    invoke-virtual {v2, v1, v1}, LJ4/G2$c;->a(ZZ)V

    .line 194
    .line 195
    .line 196
    :try_start_0
    iget-object v0, v0, LJ4/G2;->h:LJ4/a3;

    .line 197
    .line 198
    iget-object v0, v0, LJ4/a3;->h:LJ4/a3$d;

    .line 199
    .line 200
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 201
    .line 202
    .line 203
    return-void

    .line 204
    :catch_0
    move-exception v0

    .line 205
    const-string v1, "Exception in using media1 API"

    .line 206
    .line 207
    invoke-static {v1, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 208
    .line 209
    .line 210
    :goto_2
    return-void
.end method

.method public final onAvailableCommandsChanged(Lz3/F$a;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, LJ4/n4;

    .line 18
    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    :goto_0
    return-void

    .line 22
    :cond_1
    invoke-virtual {v0, p1}, LJ4/G2;->l(Lz3/F$a;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final onCues(LB3/c;)V
    .locals 39

    .line 1
    invoke-virtual/range {p0 .. p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 9
    .line 10
    .line 11
    move-object/from16 v1, p0

    .line 12
    .line 13
    iget-object v1, v1, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, LJ4/n4;

    .line 20
    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    :goto_0
    return-void

    .line 24
    :cond_1
    iget-object v1, v0, LJ4/G2;->s:LJ4/m4;

    .line 25
    .line 26
    iget-object v3, v1, LJ4/m4;->a:Lz3/D;

    .line 27
    .line 28
    iget-object v13, v1, LJ4/m4;->j:Lz3/M;

    .line 29
    .line 30
    invoke-virtual {v13}, Lz3/M;->p()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    const/4 v4, 0x1

    .line 35
    iget-object v5, v1, LJ4/m4;->c:LJ4/u4;

    .line 36
    .line 37
    if-nez v2, :cond_3

    .line 38
    .line 39
    iget-object v2, v5, LJ4/u4;->a:Lz3/F$d;

    .line 40
    .line 41
    iget v2, v2, Lz3/F$d;->b:I

    .line 42
    .line 43
    invoke-virtual {v13}, Lz3/M;->o()I

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    if-ge v2, v6, :cond_2

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_2
    const/4 v2, 0x0

    .line 51
    goto :goto_2

    .line 52
    :cond_3
    :goto_1
    move v2, v4

    .line 53
    :goto_2
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 54
    .line 55
    .line 56
    new-instance v2, LJ4/m4;

    .line 57
    .line 58
    iget-object v6, v1, LJ4/m4;->F:Lz3/Q;

    .line 59
    .line 60
    iget-object v7, v1, LJ4/m4;->G:Lz3/P;

    .line 61
    .line 62
    move v8, v4

    .line 63
    iget v4, v1, LJ4/m4;->b:I

    .line 64
    .line 65
    move-object/from16 v37, v6

    .line 66
    .line 67
    iget-object v6, v1, LJ4/m4;->d:Lz3/F$d;

    .line 68
    .line 69
    move-object/from16 v38, v7

    .line 70
    .line 71
    iget-object v7, v1, LJ4/m4;->e:Lz3/F$d;

    .line 72
    .line 73
    move v9, v8

    .line 74
    iget v8, v1, LJ4/m4;->f:I

    .line 75
    .line 76
    move v10, v9

    .line 77
    iget-object v9, v1, LJ4/m4;->g:Lz3/E;

    .line 78
    .line 79
    move v11, v10

    .line 80
    iget v10, v1, LJ4/m4;->h:I

    .line 81
    .line 82
    move v12, v11

    .line 83
    iget-boolean v11, v1, LJ4/m4;->i:Z

    .line 84
    .line 85
    move v14, v12

    .line 86
    iget-object v12, v1, LJ4/m4;->l:Lz3/W;

    .line 87
    .line 88
    move v15, v14

    .line 89
    iget v14, v1, LJ4/m4;->k:I

    .line 90
    .line 91
    move/from16 v16, v15

    .line 92
    .line 93
    iget-object v15, v1, LJ4/m4;->m:Lz3/y;

    .line 94
    .line 95
    move-object/from16 p0, v2

    .line 96
    .line 97
    iget v2, v1, LJ4/m4;->n:F

    .line 98
    .line 99
    move/from16 v17, v2

    .line 100
    .line 101
    iget v2, v1, LJ4/m4;->o:F

    .line 102
    .line 103
    move/from16 v18, v2

    .line 104
    .line 105
    iget-object v2, v1, LJ4/m4;->q:Lz3/f;

    .line 106
    .line 107
    move-object/from16 v19, v2

    .line 108
    .line 109
    iget v2, v1, LJ4/m4;->p:I

    .line 110
    .line 111
    move/from16 v20, v2

    .line 112
    .line 113
    iget-object v2, v1, LJ4/m4;->s:Lz3/o;

    .line 114
    .line 115
    move-object/from16 v21, v2

    .line 116
    .line 117
    iget v2, v1, LJ4/m4;->t:I

    .line 118
    .line 119
    move/from16 v22, v2

    .line 120
    .line 121
    iget-boolean v2, v1, LJ4/m4;->u:Z

    .line 122
    .line 123
    move/from16 v23, v2

    .line 124
    .line 125
    iget-boolean v2, v1, LJ4/m4;->v:Z

    .line 126
    .line 127
    move/from16 v24, v2

    .line 128
    .line 129
    iget v2, v1, LJ4/m4;->w:I

    .line 130
    .line 131
    move/from16 v25, v2

    .line 132
    .line 133
    iget v2, v1, LJ4/m4;->z:I

    .line 134
    .line 135
    move/from16 v26, v2

    .line 136
    .line 137
    iget v2, v1, LJ4/m4;->A:I

    .line 138
    .line 139
    move/from16 v27, v2

    .line 140
    .line 141
    iget-boolean v2, v1, LJ4/m4;->x:Z

    .line 142
    .line 143
    move/from16 v28, v2

    .line 144
    .line 145
    iget-boolean v2, v1, LJ4/m4;->y:Z

    .line 146
    .line 147
    move/from16 v29, v2

    .line 148
    .line 149
    iget-object v2, v1, LJ4/m4;->B:Lz3/y;

    .line 150
    .line 151
    move-object/from16 v31, v2

    .line 152
    .line 153
    move-object/from16 v30, v3

    .line 154
    .line 155
    iget-wide v2, v1, LJ4/m4;->C:J

    .line 156
    .line 157
    move-wide/from16 v32, v2

    .line 158
    .line 159
    iget-wide v2, v1, LJ4/m4;->D:J

    .line 160
    .line 161
    move-wide/from16 v34, v2

    .line 162
    .line 163
    iget-wide v1, v1, LJ4/m4;->E:J

    .line 164
    .line 165
    move-object/from16 v3, v30

    .line 166
    .line 167
    move-object/from16 v30, v31

    .line 168
    .line 169
    move-wide/from16 v31, v32

    .line 170
    .line 171
    move-wide/from16 v33, v34

    .line 172
    .line 173
    move-wide/from16 v35, v1

    .line 174
    .line 175
    move/from16 v1, v16

    .line 176
    .line 177
    move/from16 v16, v17

    .line 178
    .line 179
    move/from16 v17, v18

    .line 180
    .line 181
    move-object/from16 v18, v19

    .line 182
    .line 183
    move/from16 v19, v20

    .line 184
    .line 185
    move-object/from16 v2, p0

    .line 186
    .line 187
    move-object/from16 v20, p1

    .line 188
    .line 189
    invoke-direct/range {v2 .. v38}, LJ4/m4;-><init>(Lz3/D;ILJ4/u4;Lz3/F$d;Lz3/F$d;ILz3/E;IZLz3/W;Lz3/M;ILz3/y;FFLz3/f;ILB3/c;Lz3/o;IZZIIIZZLz3/y;JJJLz3/Q;Lz3/P;)V

    .line 190
    .line 191
    .line 192
    iput-object v2, v0, LJ4/G2;->s:LJ4/m4;

    .line 193
    .line 194
    iget-object v0, v0, LJ4/G2;->c:LJ4/G2$c;

    .line 195
    .line 196
    invoke-virtual {v0, v1, v1}, LJ4/G2$c;->a(ZZ)V

    .line 197
    .line 198
    .line 199
    return-void
.end method

.method public final onDeviceInfoChanged(Lz3/o;)V
    .locals 39

    .line 1
    invoke-virtual/range {p0 .. p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_2

    .line 8
    .line 9
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 10
    .line 11
    .line 12
    move-object/from16 v1, p0

    .line 13
    .line 14
    iget-object v1, v1, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, LJ4/n4;

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_1
    iget-object v1, v0, LJ4/G2;->s:LJ4/m4;

    .line 27
    .line 28
    iget-object v13, v1, LJ4/m4;->j:Lz3/M;

    .line 29
    .line 30
    invoke-virtual {v13}, Lz3/M;->p()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    const/4 v3, 0x1

    .line 35
    iget-object v5, v1, LJ4/m4;->c:LJ4/u4;

    .line 36
    .line 37
    if-nez v2, :cond_3

    .line 38
    .line 39
    iget-object v2, v5, LJ4/u4;->a:Lz3/F$d;

    .line 40
    .line 41
    iget v2, v2, Lz3/F$d;->b:I

    .line 42
    .line 43
    invoke-virtual {v13}, Lz3/M;->o()I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-ge v2, v4, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    const/4 v2, 0x0

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    :goto_0
    move v2, v3

    .line 53
    :goto_1
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 54
    .line 55
    .line 56
    new-instance v2, LJ4/m4;

    .line 57
    .line 58
    iget-wide v6, v1, LJ4/m4;->D:J

    .line 59
    .line 60
    iget-wide v8, v1, LJ4/m4;->E:J

    .line 61
    .line 62
    move v4, v3

    .line 63
    iget-object v3, v1, LJ4/m4;->a:Lz3/D;

    .line 64
    .line 65
    move v10, v4

    .line 66
    iget v4, v1, LJ4/m4;->b:I

    .line 67
    .line 68
    move-wide/from16 v33, v6

    .line 69
    .line 70
    iget-object v6, v1, LJ4/m4;->d:Lz3/F$d;

    .line 71
    .line 72
    iget-object v7, v1, LJ4/m4;->e:Lz3/F$d;

    .line 73
    .line 74
    move-wide/from16 v35, v8

    .line 75
    .line 76
    iget v8, v1, LJ4/m4;->f:I

    .line 77
    .line 78
    iget-object v9, v1, LJ4/m4;->g:Lz3/E;

    .line 79
    .line 80
    move v11, v10

    .line 81
    iget v10, v1, LJ4/m4;->h:I

    .line 82
    .line 83
    move v12, v11

    .line 84
    iget-boolean v11, v1, LJ4/m4;->i:Z

    .line 85
    .line 86
    move v14, v12

    .line 87
    iget-object v12, v1, LJ4/m4;->l:Lz3/W;

    .line 88
    .line 89
    move v15, v14

    .line 90
    iget v14, v1, LJ4/m4;->k:I

    .line 91
    .line 92
    move/from16 v16, v15

    .line 93
    .line 94
    iget-object v15, v1, LJ4/m4;->m:Lz3/y;

    .line 95
    .line 96
    move-object/from16 p0, v2

    .line 97
    .line 98
    iget v2, v1, LJ4/m4;->n:F

    .line 99
    .line 100
    move/from16 v17, v2

    .line 101
    .line 102
    iget v2, v1, LJ4/m4;->o:F

    .line 103
    .line 104
    move/from16 v18, v2

    .line 105
    .line 106
    iget-object v2, v1, LJ4/m4;->q:Lz3/f;

    .line 107
    .line 108
    move-object/from16 v19, v2

    .line 109
    .line 110
    iget v2, v1, LJ4/m4;->p:I

    .line 111
    .line 112
    move/from16 v20, v2

    .line 113
    .line 114
    iget-object v2, v1, LJ4/m4;->r:LB3/c;

    .line 115
    .line 116
    move-object/from16 v21, v2

    .line 117
    .line 118
    iget v2, v1, LJ4/m4;->t:I

    .line 119
    .line 120
    move/from16 v22, v2

    .line 121
    .line 122
    iget-boolean v2, v1, LJ4/m4;->u:Z

    .line 123
    .line 124
    move/from16 v23, v2

    .line 125
    .line 126
    iget-boolean v2, v1, LJ4/m4;->v:Z

    .line 127
    .line 128
    move/from16 v24, v2

    .line 129
    .line 130
    iget v2, v1, LJ4/m4;->w:I

    .line 131
    .line 132
    move/from16 v25, v2

    .line 133
    .line 134
    iget v2, v1, LJ4/m4;->z:I

    .line 135
    .line 136
    move/from16 v26, v2

    .line 137
    .line 138
    iget v2, v1, LJ4/m4;->A:I

    .line 139
    .line 140
    move/from16 v27, v2

    .line 141
    .line 142
    iget-boolean v2, v1, LJ4/m4;->x:Z

    .line 143
    .line 144
    move/from16 v28, v2

    .line 145
    .line 146
    iget-boolean v2, v1, LJ4/m4;->y:Z

    .line 147
    .line 148
    move/from16 v29, v2

    .line 149
    .line 150
    iget-object v2, v1, LJ4/m4;->B:Lz3/y;

    .line 151
    .line 152
    move-object/from16 v31, v2

    .line 153
    .line 154
    move-object/from16 v30, v3

    .line 155
    .line 156
    iget-wide v2, v1, LJ4/m4;->C:J

    .line 157
    .line 158
    move-wide/from16 v37, v2

    .line 159
    .line 160
    iget-object v2, v1, LJ4/m4;->F:Lz3/Q;

    .line 161
    .line 162
    iget-object v1, v1, LJ4/m4;->G:Lz3/P;

    .line 163
    .line 164
    move-object/from16 v3, v30

    .line 165
    .line 166
    move-object/from16 v30, v31

    .line 167
    .line 168
    move-wide/from16 v31, v37

    .line 169
    .line 170
    move-object/from16 v38, v1

    .line 171
    .line 172
    move-object/from16 v37, v2

    .line 173
    .line 174
    move/from16 v1, v16

    .line 175
    .line 176
    move/from16 v16, v17

    .line 177
    .line 178
    move/from16 v17, v18

    .line 179
    .line 180
    move-object/from16 v18, v19

    .line 181
    .line 182
    move/from16 v19, v20

    .line 183
    .line 184
    move-object/from16 v20, v21

    .line 185
    .line 186
    move-object/from16 v2, p0

    .line 187
    .line 188
    move-object/from16 v21, p1

    .line 189
    .line 190
    invoke-direct/range {v2 .. v38}, LJ4/m4;-><init>(Lz3/D;ILJ4/u4;Lz3/F$d;Lz3/F$d;ILz3/E;IZLz3/W;Lz3/M;ILz3/y;FFLz3/f;ILB3/c;Lz3/o;IZZIIIZZLz3/y;JJJLz3/Q;Lz3/P;)V

    .line 191
    .line 192
    .line 193
    iput-object v2, v0, LJ4/G2;->s:LJ4/m4;

    .line 194
    .line 195
    iget-object v2, v0, LJ4/G2;->c:LJ4/G2$c;

    .line 196
    .line 197
    invoke-virtual {v2, v1, v1}, LJ4/G2$c;->a(ZZ)V

    .line 198
    .line 199
    .line 200
    :try_start_0
    iget-object v0, v0, LJ4/G2;->h:LJ4/a3;

    .line 201
    .line 202
    iget-object v0, v0, LJ4/a3;->h:LJ4/a3$d;

    .line 203
    .line 204
    invoke-virtual {v0}, LJ4/a3$d;->l()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 205
    .line 206
    .line 207
    return-void

    .line 208
    :catch_0
    move-exception v0

    .line 209
    const-string v1, "Exception in using media1 API"

    .line 210
    .line 211
    invoke-static {v1, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 212
    .line 213
    .line 214
    :goto_2
    return-void
.end method

.method public final onDeviceVolumeChanged(IZ)V
    .locals 7

    .line 1
    invoke-virtual {p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, LJ4/n4;

    .line 18
    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget-object p0, v0, LJ4/G2;->s:LJ4/m4;

    .line 23
    .line 24
    invoke-virtual {p0, p1, p2}, LJ4/m4;->c(IZ)LJ4/m4;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iput-object p0, v0, LJ4/G2;->s:LJ4/m4;

    .line 29
    .line 30
    iget-object p0, v0, LJ4/G2;->c:LJ4/G2$c;

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-virtual {p0, v1, v1}, LJ4/G2$c;->a(ZZ)V

    .line 34
    .line 35
    .line 36
    :try_start_0
    iget-object p0, v0, LJ4/G2;->h:LJ4/a3;

    .line 37
    .line 38
    iget-object p0, p0, LJ4/a3;->h:LJ4/a3$d;

    .line 39
    .line 40
    iget-object p0, p0, LJ4/a3$d;->e:LJ4/a3;

    .line 41
    .line 42
    iget-object v1, p0, LJ4/a3;->o:LJ4/f3;

    .line 43
    .line 44
    if-eqz v1, :cond_4

    .line 45
    .line 46
    if-eqz p2, :cond_2

    .line 47
    .line 48
    const/4 p1, 0x0

    .line 49
    :cond_2
    iput p1, v1, LK4/F;->d:I

    .line 50
    .line 51
    iget-object p0, v1, LK4/F;->e:LK4/E;

    .line 52
    .line 53
    if-nez p0, :cond_3

    .line 54
    .line 55
    new-instance v0, LK4/E;

    .line 56
    .line 57
    iget v4, v1, LK4/F;->d:I

    .line 58
    .line 59
    iget v3, v1, LK4/F;->b:I

    .line 60
    .line 61
    iget-object v5, v1, LK4/F;->c:Ljava/lang/String;

    .line 62
    .line 63
    iget v2, v1, LK4/F;->a:I

    .line 64
    .line 65
    const/4 v6, 0x0

    .line 66
    invoke-direct/range {v0 .. v6}, LK4/E;-><init>(Ljava/lang/Object;IIILjava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    iput-object v0, v1, LK4/F;->e:LK4/E;

    .line 70
    .line 71
    :cond_3
    iget-object p0, v1, LK4/F;->e:LK4/E;

    .line 72
    .line 73
    invoke-virtual {p0, p1}, Landroid/media/VolumeProvider;->setCurrentVolume(I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :catch_0
    move-exception v0

    .line 78
    move-object p0, v0

    .line 79
    const-string p1, "Exception in using media1 API"

    .line 80
    .line 81
    invoke-static {p1, p0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 82
    .line 83
    .line 84
    :cond_4
    :goto_0
    return-void
.end method

.method public final onIsLoadingChanged(Z)V
    .locals 39

    .line 1
    invoke-virtual/range {p0 .. p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v1}, LJ4/G2;->B()V

    .line 9
    .line 10
    .line 11
    move-object/from16 v0, p0

    .line 12
    .line 13
    iget-object v0, v0, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, LJ4/n4;

    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    :goto_0
    return-void

    .line 24
    :cond_1
    iget-object v0, v1, LJ4/G2;->s:LJ4/m4;

    .line 25
    .line 26
    iget-object v13, v0, LJ4/m4;->j:Lz3/M;

    .line 27
    .line 28
    invoke-virtual {v13}, Lz3/M;->p()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    const/4 v3, 0x1

    .line 33
    iget-object v5, v0, LJ4/m4;->c:LJ4/u4;

    .line 34
    .line 35
    if-nez v2, :cond_3

    .line 36
    .line 37
    iget-object v2, v5, LJ4/u4;->a:Lz3/F$d;

    .line 38
    .line 39
    iget v2, v2, Lz3/F$d;->b:I

    .line 40
    .line 41
    invoke-virtual {v13}, Lz3/M;->o()I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-ge v2, v4, :cond_2

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    const/4 v2, 0x0

    .line 49
    goto :goto_2

    .line 50
    :cond_3
    :goto_1
    move v2, v3

    .line 51
    :goto_2
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 52
    .line 53
    .line 54
    new-instance v2, LJ4/m4;

    .line 55
    .line 56
    iget-wide v6, v0, LJ4/m4;->D:J

    .line 57
    .line 58
    iget-wide v8, v0, LJ4/m4;->E:J

    .line 59
    .line 60
    move v4, v3

    .line 61
    iget-object v3, v0, LJ4/m4;->a:Lz3/D;

    .line 62
    .line 63
    move v10, v4

    .line 64
    iget v4, v0, LJ4/m4;->b:I

    .line 65
    .line 66
    move-wide/from16 v33, v6

    .line 67
    .line 68
    iget-object v6, v0, LJ4/m4;->d:Lz3/F$d;

    .line 69
    .line 70
    iget-object v7, v0, LJ4/m4;->e:Lz3/F$d;

    .line 71
    .line 72
    move-wide/from16 v35, v8

    .line 73
    .line 74
    iget v8, v0, LJ4/m4;->f:I

    .line 75
    .line 76
    iget-object v9, v0, LJ4/m4;->g:Lz3/E;

    .line 77
    .line 78
    move v11, v10

    .line 79
    iget v10, v0, LJ4/m4;->h:I

    .line 80
    .line 81
    move v12, v11

    .line 82
    iget-boolean v11, v0, LJ4/m4;->i:Z

    .line 83
    .line 84
    move v14, v12

    .line 85
    iget-object v12, v0, LJ4/m4;->l:Lz3/W;

    .line 86
    .line 87
    move v15, v14

    .line 88
    iget v14, v0, LJ4/m4;->k:I

    .line 89
    .line 90
    move/from16 v16, v15

    .line 91
    .line 92
    iget-object v15, v0, LJ4/m4;->m:Lz3/y;

    .line 93
    .line 94
    move-object/from16 p0, v2

    .line 95
    .line 96
    iget v2, v0, LJ4/m4;->n:F

    .line 97
    .line 98
    move/from16 v17, v2

    .line 99
    .line 100
    iget v2, v0, LJ4/m4;->o:F

    .line 101
    .line 102
    move/from16 v18, v2

    .line 103
    .line 104
    iget-object v2, v0, LJ4/m4;->q:Lz3/f;

    .line 105
    .line 106
    move-object/from16 v19, v2

    .line 107
    .line 108
    iget v2, v0, LJ4/m4;->p:I

    .line 109
    .line 110
    move/from16 v20, v2

    .line 111
    .line 112
    iget-object v2, v0, LJ4/m4;->r:LB3/c;

    .line 113
    .line 114
    move-object/from16 v21, v2

    .line 115
    .line 116
    iget-object v2, v0, LJ4/m4;->s:Lz3/o;

    .line 117
    .line 118
    move-object/from16 v22, v2

    .line 119
    .line 120
    iget v2, v0, LJ4/m4;->t:I

    .line 121
    .line 122
    move/from16 v23, v2

    .line 123
    .line 124
    iget-boolean v2, v0, LJ4/m4;->u:Z

    .line 125
    .line 126
    move/from16 v24, v2

    .line 127
    .line 128
    iget-boolean v2, v0, LJ4/m4;->v:Z

    .line 129
    .line 130
    move/from16 v25, v2

    .line 131
    .line 132
    iget v2, v0, LJ4/m4;->w:I

    .line 133
    .line 134
    move/from16 v26, v2

    .line 135
    .line 136
    iget v2, v0, LJ4/m4;->z:I

    .line 137
    .line 138
    move/from16 v27, v2

    .line 139
    .line 140
    iget v2, v0, LJ4/m4;->A:I

    .line 141
    .line 142
    move/from16 v28, v2

    .line 143
    .line 144
    iget-boolean v2, v0, LJ4/m4;->x:Z

    .line 145
    .line 146
    move/from16 v29, v2

    .line 147
    .line 148
    iget-object v2, v0, LJ4/m4;->B:Lz3/y;

    .line 149
    .line 150
    move-object/from16 v31, v2

    .line 151
    .line 152
    move-object/from16 v30, v3

    .line 153
    .line 154
    iget-wide v2, v0, LJ4/m4;->C:J

    .line 155
    .line 156
    move-wide/from16 v37, v2

    .line 157
    .line 158
    iget-object v2, v0, LJ4/m4;->F:Lz3/Q;

    .line 159
    .line 160
    iget-object v0, v0, LJ4/m4;->G:Lz3/P;

    .line 161
    .line 162
    move-object/from16 v3, v30

    .line 163
    .line 164
    move-object/from16 v30, v31

    .line 165
    .line 166
    move-wide/from16 v31, v37

    .line 167
    .line 168
    move-object/from16 v38, v0

    .line 169
    .line 170
    move-object/from16 v37, v2

    .line 171
    .line 172
    move/from16 v0, v16

    .line 173
    .line 174
    move/from16 v16, v17

    .line 175
    .line 176
    move/from16 v17, v18

    .line 177
    .line 178
    move-object/from16 v18, v19

    .line 179
    .line 180
    move/from16 v19, v20

    .line 181
    .line 182
    move-object/from16 v20, v21

    .line 183
    .line 184
    move-object/from16 v21, v22

    .line 185
    .line 186
    move/from16 v22, v23

    .line 187
    .line 188
    move/from16 v23, v24

    .line 189
    .line 190
    move/from16 v24, v25

    .line 191
    .line 192
    move/from16 v25, v26

    .line 193
    .line 194
    move/from16 v26, v27

    .line 195
    .line 196
    move/from16 v27, v28

    .line 197
    .line 198
    move/from16 v28, v29

    .line 199
    .line 200
    move-object/from16 v2, p0

    .line 201
    .line 202
    move/from16 v29, p1

    .line 203
    .line 204
    invoke-direct/range {v2 .. v38}, LJ4/m4;-><init>(Lz3/D;ILJ4/u4;Lz3/F$d;Lz3/F$d;ILz3/E;IZLz3/W;Lz3/M;ILz3/y;FFLz3/f;ILB3/c;Lz3/o;IZZIIIZZLz3/y;JJJLz3/Q;Lz3/P;)V

    .line 205
    .line 206
    .line 207
    iput-object v2, v1, LJ4/G2;->s:LJ4/m4;

    .line 208
    .line 209
    iget-object v2, v1, LJ4/G2;->c:LJ4/G2$c;

    .line 210
    .line 211
    invoke-virtual {v2, v0, v0}, LJ4/G2$c;->a(ZZ)V

    .line 212
    .line 213
    .line 214
    :try_start_0
    iget-object v0, v1, LJ4/G2;->h:LJ4/a3;

    .line 215
    .line 216
    iget-object v0, v0, LJ4/a3;->h:LJ4/a3$d;

    .line 217
    .line 218
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 219
    .line 220
    .line 221
    goto :goto_3

    .line 222
    :catch_0
    move-exception v0

    .line 223
    const-string v2, "Exception in using media1 API"

    .line 224
    .line 225
    invoke-static {v2, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 226
    .line 227
    .line 228
    :goto_3
    invoke-virtual {v1}, LJ4/G2;->A()V

    .line 229
    .line 230
    .line 231
    return-void
.end method

.method public final onIsPlayingChanged(Z)V
    .locals 39

    .line 1
    invoke-virtual/range {p0 .. p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v1}, LJ4/G2;->B()V

    .line 9
    .line 10
    .line 11
    move-object/from16 v0, p0

    .line 12
    .line 13
    iget-object v0, v0, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, LJ4/n4;

    .line 20
    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    :goto_0
    return-void

    .line 24
    :cond_1
    iget-object v0, v1, LJ4/G2;->s:LJ4/m4;

    .line 25
    .line 26
    iget-object v13, v0, LJ4/m4;->j:Lz3/M;

    .line 27
    .line 28
    invoke-virtual {v13}, Lz3/M;->p()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    const/4 v3, 0x1

    .line 33
    iget-object v5, v0, LJ4/m4;->c:LJ4/u4;

    .line 34
    .line 35
    if-nez v2, :cond_3

    .line 36
    .line 37
    iget-object v2, v5, LJ4/u4;->a:Lz3/F$d;

    .line 38
    .line 39
    iget v2, v2, Lz3/F$d;->b:I

    .line 40
    .line 41
    invoke-virtual {v13}, Lz3/M;->o()I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-ge v2, v4, :cond_2

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    const/4 v2, 0x0

    .line 49
    goto :goto_2

    .line 50
    :cond_3
    :goto_1
    move v2, v3

    .line 51
    :goto_2
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 52
    .line 53
    .line 54
    new-instance v2, LJ4/m4;

    .line 55
    .line 56
    iget-wide v6, v0, LJ4/m4;->D:J

    .line 57
    .line 58
    iget-wide v8, v0, LJ4/m4;->E:J

    .line 59
    .line 60
    move v4, v3

    .line 61
    iget-object v3, v0, LJ4/m4;->a:Lz3/D;

    .line 62
    .line 63
    move v10, v4

    .line 64
    iget v4, v0, LJ4/m4;->b:I

    .line 65
    .line 66
    move-wide/from16 v33, v6

    .line 67
    .line 68
    iget-object v6, v0, LJ4/m4;->d:Lz3/F$d;

    .line 69
    .line 70
    iget-object v7, v0, LJ4/m4;->e:Lz3/F$d;

    .line 71
    .line 72
    move-wide/from16 v35, v8

    .line 73
    .line 74
    iget v8, v0, LJ4/m4;->f:I

    .line 75
    .line 76
    iget-object v9, v0, LJ4/m4;->g:Lz3/E;

    .line 77
    .line 78
    move v11, v10

    .line 79
    iget v10, v0, LJ4/m4;->h:I

    .line 80
    .line 81
    move v12, v11

    .line 82
    iget-boolean v11, v0, LJ4/m4;->i:Z

    .line 83
    .line 84
    move v14, v12

    .line 85
    iget-object v12, v0, LJ4/m4;->l:Lz3/W;

    .line 86
    .line 87
    move v15, v14

    .line 88
    iget v14, v0, LJ4/m4;->k:I

    .line 89
    .line 90
    move/from16 v16, v15

    .line 91
    .line 92
    iget-object v15, v0, LJ4/m4;->m:Lz3/y;

    .line 93
    .line 94
    move-object/from16 p0, v2

    .line 95
    .line 96
    iget v2, v0, LJ4/m4;->n:F

    .line 97
    .line 98
    move/from16 v17, v2

    .line 99
    .line 100
    iget v2, v0, LJ4/m4;->o:F

    .line 101
    .line 102
    move/from16 v18, v2

    .line 103
    .line 104
    iget-object v2, v0, LJ4/m4;->q:Lz3/f;

    .line 105
    .line 106
    move-object/from16 v19, v2

    .line 107
    .line 108
    iget v2, v0, LJ4/m4;->p:I

    .line 109
    .line 110
    move/from16 v20, v2

    .line 111
    .line 112
    iget-object v2, v0, LJ4/m4;->r:LB3/c;

    .line 113
    .line 114
    move-object/from16 v21, v2

    .line 115
    .line 116
    iget-object v2, v0, LJ4/m4;->s:Lz3/o;

    .line 117
    .line 118
    move-object/from16 v22, v2

    .line 119
    .line 120
    iget v2, v0, LJ4/m4;->t:I

    .line 121
    .line 122
    move/from16 v23, v2

    .line 123
    .line 124
    iget-boolean v2, v0, LJ4/m4;->u:Z

    .line 125
    .line 126
    move/from16 v24, v2

    .line 127
    .line 128
    iget-boolean v2, v0, LJ4/m4;->v:Z

    .line 129
    .line 130
    move/from16 v25, v2

    .line 131
    .line 132
    iget v2, v0, LJ4/m4;->w:I

    .line 133
    .line 134
    move/from16 v26, v2

    .line 135
    .line 136
    iget v2, v0, LJ4/m4;->z:I

    .line 137
    .line 138
    move/from16 v27, v2

    .line 139
    .line 140
    iget v2, v0, LJ4/m4;->A:I

    .line 141
    .line 142
    move/from16 v28, v2

    .line 143
    .line 144
    iget-boolean v2, v0, LJ4/m4;->y:Z

    .line 145
    .line 146
    move/from16 v29, v2

    .line 147
    .line 148
    iget-object v2, v0, LJ4/m4;->B:Lz3/y;

    .line 149
    .line 150
    move-object/from16 v31, v2

    .line 151
    .line 152
    move-object/from16 v30, v3

    .line 153
    .line 154
    iget-wide v2, v0, LJ4/m4;->C:J

    .line 155
    .line 156
    move-wide/from16 v37, v2

    .line 157
    .line 158
    iget-object v2, v0, LJ4/m4;->F:Lz3/Q;

    .line 159
    .line 160
    iget-object v0, v0, LJ4/m4;->G:Lz3/P;

    .line 161
    .line 162
    move-object/from16 v3, v30

    .line 163
    .line 164
    move-object/from16 v30, v31

    .line 165
    .line 166
    move-wide/from16 v31, v37

    .line 167
    .line 168
    move-object/from16 v38, v0

    .line 169
    .line 170
    move-object/from16 v37, v2

    .line 171
    .line 172
    move/from16 v0, v16

    .line 173
    .line 174
    move/from16 v16, v17

    .line 175
    .line 176
    move/from16 v17, v18

    .line 177
    .line 178
    move-object/from16 v18, v19

    .line 179
    .line 180
    move/from16 v19, v20

    .line 181
    .line 182
    move-object/from16 v20, v21

    .line 183
    .line 184
    move-object/from16 v21, v22

    .line 185
    .line 186
    move/from16 v22, v23

    .line 187
    .line 188
    move/from16 v23, v24

    .line 189
    .line 190
    move/from16 v24, v25

    .line 191
    .line 192
    move/from16 v25, v26

    .line 193
    .line 194
    move/from16 v26, v27

    .line 195
    .line 196
    move/from16 v27, v28

    .line 197
    .line 198
    move-object/from16 v2, p0

    .line 199
    .line 200
    move/from16 v28, p1

    .line 201
    .line 202
    invoke-direct/range {v2 .. v38}, LJ4/m4;-><init>(Lz3/D;ILJ4/u4;Lz3/F$d;Lz3/F$d;ILz3/E;IZLz3/W;Lz3/M;ILz3/y;FFLz3/f;ILB3/c;Lz3/o;IZZIIIZZLz3/y;JJJLz3/Q;Lz3/P;)V

    .line 203
    .line 204
    .line 205
    iput-object v2, v1, LJ4/G2;->s:LJ4/m4;

    .line 206
    .line 207
    iget-object v2, v1, LJ4/G2;->c:LJ4/G2$c;

    .line 208
    .line 209
    invoke-virtual {v2, v0, v0}, LJ4/G2$c;->a(ZZ)V

    .line 210
    .line 211
    .line 212
    :try_start_0
    iget-object v0, v1, LJ4/G2;->h:LJ4/a3;

    .line 213
    .line 214
    iget-object v0, v0, LJ4/a3;->h:LJ4/a3$d;

    .line 215
    .line 216
    invoke-virtual {v0}, LJ4/a3$d;->t()V

    .line 217
    .line 218
    .line 219
    iget-object v0, v0, LJ4/a3$d;->e:LJ4/a3;

    .line 220
    .line 221
    iget-object v2, v0, LJ4/a3;->f:LJ4/G2;

    .line 222
    .line 223
    iget-object v2, v2, LJ4/G2;->t:LJ4/n4;

    .line 224
    .line 225
    invoke-virtual {v0, v2}, LJ4/a3;->N(LJ4/n4;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 226
    .line 227
    .line 228
    goto :goto_3

    .line 229
    :catch_0
    move-exception v0

    .line 230
    const-string v2, "Exception in using media1 API"

    .line 231
    .line 232
    invoke-static {v2, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 233
    .line 234
    .line 235
    :goto_3
    invoke-virtual {v1}, LJ4/G2;->A()V

    .line 236
    .line 237
    .line 238
    return-void
.end method

.method public final onMaxSeekToPreviousPositionChanged(J)V
    .locals 39

    .line 1
    invoke-virtual/range {p0 .. p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 9
    .line 10
    .line 11
    move-object/from16 v1, p0

    .line 12
    .line 13
    iget-object v1, v1, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, LJ4/n4;

    .line 20
    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    :goto_0
    return-void

    .line 24
    :cond_1
    iget-object v1, v0, LJ4/G2;->s:LJ4/m4;

    .line 25
    .line 26
    iget-object v13, v1, LJ4/m4;->j:Lz3/M;

    .line 27
    .line 28
    invoke-virtual {v13}, Lz3/M;->p()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    const/4 v3, 0x1

    .line 33
    iget-object v5, v1, LJ4/m4;->c:LJ4/u4;

    .line 34
    .line 35
    if-nez v2, :cond_3

    .line 36
    .line 37
    iget-object v2, v5, LJ4/u4;->a:Lz3/F$d;

    .line 38
    .line 39
    iget v2, v2, Lz3/F$d;->b:I

    .line 40
    .line 41
    invoke-virtual {v13}, Lz3/M;->o()I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-ge v2, v4, :cond_2

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :cond_2
    const/4 v2, 0x0

    .line 49
    goto :goto_2

    .line 50
    :cond_3
    :goto_1
    move v2, v3

    .line 51
    :goto_2
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 52
    .line 53
    .line 54
    new-instance v2, LJ4/m4;

    .line 55
    .line 56
    iget-wide v6, v1, LJ4/m4;->C:J

    .line 57
    .line 58
    iget-wide v8, v1, LJ4/m4;->D:J

    .line 59
    .line 60
    move v4, v3

    .line 61
    iget-object v3, v1, LJ4/m4;->a:Lz3/D;

    .line 62
    .line 63
    move v10, v4

    .line 64
    iget v4, v1, LJ4/m4;->b:I

    .line 65
    .line 66
    move-wide/from16 v31, v6

    .line 67
    .line 68
    iget-object v6, v1, LJ4/m4;->d:Lz3/F$d;

    .line 69
    .line 70
    iget-object v7, v1, LJ4/m4;->e:Lz3/F$d;

    .line 71
    .line 72
    move-wide/from16 v33, v8

    .line 73
    .line 74
    iget v8, v1, LJ4/m4;->f:I

    .line 75
    .line 76
    iget-object v9, v1, LJ4/m4;->g:Lz3/E;

    .line 77
    .line 78
    move v11, v10

    .line 79
    iget v10, v1, LJ4/m4;->h:I

    .line 80
    .line 81
    move v12, v11

    .line 82
    iget-boolean v11, v1, LJ4/m4;->i:Z

    .line 83
    .line 84
    move v14, v12

    .line 85
    iget-object v12, v1, LJ4/m4;->l:Lz3/W;

    .line 86
    .line 87
    move v15, v14

    .line 88
    iget v14, v1, LJ4/m4;->k:I

    .line 89
    .line 90
    move/from16 v16, v15

    .line 91
    .line 92
    iget-object v15, v1, LJ4/m4;->m:Lz3/y;

    .line 93
    .line 94
    move-object/from16 p0, v2

    .line 95
    .line 96
    iget v2, v1, LJ4/m4;->n:F

    .line 97
    .line 98
    move/from16 v17, v2

    .line 99
    .line 100
    iget v2, v1, LJ4/m4;->o:F

    .line 101
    .line 102
    move/from16 v18, v2

    .line 103
    .line 104
    iget-object v2, v1, LJ4/m4;->q:Lz3/f;

    .line 105
    .line 106
    move-object/from16 v19, v2

    .line 107
    .line 108
    iget v2, v1, LJ4/m4;->p:I

    .line 109
    .line 110
    move/from16 v20, v2

    .line 111
    .line 112
    iget-object v2, v1, LJ4/m4;->r:LB3/c;

    .line 113
    .line 114
    move-object/from16 v21, v2

    .line 115
    .line 116
    iget-object v2, v1, LJ4/m4;->s:Lz3/o;

    .line 117
    .line 118
    move-object/from16 v22, v2

    .line 119
    .line 120
    iget v2, v1, LJ4/m4;->t:I

    .line 121
    .line 122
    move/from16 v23, v2

    .line 123
    .line 124
    iget-boolean v2, v1, LJ4/m4;->u:Z

    .line 125
    .line 126
    move/from16 v24, v2

    .line 127
    .line 128
    iget-boolean v2, v1, LJ4/m4;->v:Z

    .line 129
    .line 130
    move/from16 v25, v2

    .line 131
    .line 132
    iget v2, v1, LJ4/m4;->w:I

    .line 133
    .line 134
    move/from16 v26, v2

    .line 135
    .line 136
    iget v2, v1, LJ4/m4;->z:I

    .line 137
    .line 138
    move/from16 v27, v2

    .line 139
    .line 140
    iget v2, v1, LJ4/m4;->A:I

    .line 141
    .line 142
    move/from16 v28, v2

    .line 143
    .line 144
    iget-boolean v2, v1, LJ4/m4;->x:Z

    .line 145
    .line 146
    move/from16 v29, v2

    .line 147
    .line 148
    iget-boolean v2, v1, LJ4/m4;->y:Z

    .line 149
    .line 150
    move/from16 v30, v2

    .line 151
    .line 152
    iget-object v2, v1, LJ4/m4;->B:Lz3/y;

    .line 153
    .line 154
    move-object/from16 v35, v2

    .line 155
    .line 156
    iget-object v2, v1, LJ4/m4;->F:Lz3/Q;

    .line 157
    .line 158
    iget-object v1, v1, LJ4/m4;->G:Lz3/P;

    .line 159
    .line 160
    move-object/from16 v38, v1

    .line 161
    .line 162
    move-object/from16 v37, v2

    .line 163
    .line 164
    move/from16 v1, v16

    .line 165
    .line 166
    move/from16 v16, v17

    .line 167
    .line 168
    move/from16 v17, v18

    .line 169
    .line 170
    move-object/from16 v18, v19

    .line 171
    .line 172
    move/from16 v19, v20

    .line 173
    .line 174
    move-object/from16 v20, v21

    .line 175
    .line 176
    move-object/from16 v21, v22

    .line 177
    .line 178
    move/from16 v22, v23

    .line 179
    .line 180
    move/from16 v23, v24

    .line 181
    .line 182
    move/from16 v24, v25

    .line 183
    .line 184
    move/from16 v25, v26

    .line 185
    .line 186
    move/from16 v26, v27

    .line 187
    .line 188
    move/from16 v27, v28

    .line 189
    .line 190
    move/from16 v28, v29

    .line 191
    .line 192
    move/from16 v29, v30

    .line 193
    .line 194
    move-object/from16 v30, v35

    .line 195
    .line 196
    move-object/from16 v2, p0

    .line 197
    .line 198
    move-wide/from16 v35, p1

    .line 199
    .line 200
    invoke-direct/range {v2 .. v38}, LJ4/m4;-><init>(Lz3/D;ILJ4/u4;Lz3/F$d;Lz3/F$d;ILz3/E;IZLz3/W;Lz3/M;ILz3/y;FFLz3/f;ILB3/c;Lz3/o;IZZIIIZZLz3/y;JJJLz3/Q;Lz3/P;)V

    .line 201
    .line 202
    .line 203
    iput-object v2, v0, LJ4/G2;->s:LJ4/m4;

    .line 204
    .line 205
    iget-object v0, v0, LJ4/G2;->c:LJ4/G2$c;

    .line 206
    .line 207
    invoke-virtual {v0, v1, v1}, LJ4/G2$c;->a(ZZ)V

    .line 208
    .line 209
    .line 210
    return-void
.end method

.method public final onMediaItemTransition(Lz3/w;I)V
    .locals 39

    .line 1
    invoke-virtual/range {p0 .. p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_2

    .line 8
    .line 9
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 10
    .line 11
    .line 12
    move-object/from16 v1, p0

    .line 13
    .line 14
    iget-object v1, v1, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, LJ4/n4;

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_1
    iget-object v1, v0, LJ4/G2;->s:LJ4/m4;

    .line 27
    .line 28
    iget-object v13, v1, LJ4/m4;->j:Lz3/M;

    .line 29
    .line 30
    invoke-virtual {v13}, Lz3/M;->p()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    const/4 v3, 0x1

    .line 35
    iget-object v5, v1, LJ4/m4;->c:LJ4/u4;

    .line 36
    .line 37
    if-nez v2, :cond_3

    .line 38
    .line 39
    iget-object v2, v5, LJ4/u4;->a:Lz3/F$d;

    .line 40
    .line 41
    iget v2, v2, Lz3/F$d;->b:I

    .line 42
    .line 43
    invoke-virtual {v13}, Lz3/M;->o()I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-ge v2, v4, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    const/4 v2, 0x0

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    :goto_0
    move v2, v3

    .line 53
    :goto_1
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 54
    .line 55
    .line 56
    new-instance v2, LJ4/m4;

    .line 57
    .line 58
    iget-wide v6, v1, LJ4/m4;->D:J

    .line 59
    .line 60
    iget-wide v8, v1, LJ4/m4;->E:J

    .line 61
    .line 62
    move v4, v3

    .line 63
    iget-object v3, v1, LJ4/m4;->a:Lz3/D;

    .line 64
    .line 65
    move-wide/from16 v33, v6

    .line 66
    .line 67
    iget-object v6, v1, LJ4/m4;->d:Lz3/F$d;

    .line 68
    .line 69
    iget-object v7, v1, LJ4/m4;->e:Lz3/F$d;

    .line 70
    .line 71
    move-wide/from16 v35, v8

    .line 72
    .line 73
    iget v8, v1, LJ4/m4;->f:I

    .line 74
    .line 75
    iget-object v9, v1, LJ4/m4;->g:Lz3/E;

    .line 76
    .line 77
    iget v10, v1, LJ4/m4;->h:I

    .line 78
    .line 79
    iget-boolean v11, v1, LJ4/m4;->i:Z

    .line 80
    .line 81
    iget-object v12, v1, LJ4/m4;->l:Lz3/W;

    .line 82
    .line 83
    iget v14, v1, LJ4/m4;->k:I

    .line 84
    .line 85
    iget-object v15, v1, LJ4/m4;->m:Lz3/y;

    .line 86
    .line 87
    iget v4, v1, LJ4/m4;->n:F

    .line 88
    .line 89
    move-object/from16 v16, v2

    .line 90
    .line 91
    iget v2, v1, LJ4/m4;->o:F

    .line 92
    .line 93
    move/from16 v17, v2

    .line 94
    .line 95
    iget-object v2, v1, LJ4/m4;->q:Lz3/f;

    .line 96
    .line 97
    move-object/from16 v18, v2

    .line 98
    .line 99
    iget v2, v1, LJ4/m4;->p:I

    .line 100
    .line 101
    move/from16 v19, v2

    .line 102
    .line 103
    iget-object v2, v1, LJ4/m4;->r:LB3/c;

    .line 104
    .line 105
    move-object/from16 v20, v2

    .line 106
    .line 107
    iget-object v2, v1, LJ4/m4;->s:Lz3/o;

    .line 108
    .line 109
    move-object/from16 v21, v2

    .line 110
    .line 111
    iget v2, v1, LJ4/m4;->t:I

    .line 112
    .line 113
    move/from16 v22, v2

    .line 114
    .line 115
    iget-boolean v2, v1, LJ4/m4;->u:Z

    .line 116
    .line 117
    move/from16 v23, v2

    .line 118
    .line 119
    iget-boolean v2, v1, LJ4/m4;->v:Z

    .line 120
    .line 121
    move/from16 v24, v2

    .line 122
    .line 123
    iget v2, v1, LJ4/m4;->w:I

    .line 124
    .line 125
    move/from16 v25, v2

    .line 126
    .line 127
    iget v2, v1, LJ4/m4;->z:I

    .line 128
    .line 129
    move/from16 v26, v2

    .line 130
    .line 131
    iget v2, v1, LJ4/m4;->A:I

    .line 132
    .line 133
    move/from16 v27, v2

    .line 134
    .line 135
    iget-boolean v2, v1, LJ4/m4;->x:Z

    .line 136
    .line 137
    move/from16 v28, v2

    .line 138
    .line 139
    iget-boolean v2, v1, LJ4/m4;->y:Z

    .line 140
    .line 141
    move/from16 v29, v2

    .line 142
    .line 143
    iget-object v2, v1, LJ4/m4;->B:Lz3/y;

    .line 144
    .line 145
    move-object/from16 v31, v2

    .line 146
    .line 147
    move-object/from16 v30, v3

    .line 148
    .line 149
    iget-wide v2, v1, LJ4/m4;->C:J

    .line 150
    .line 151
    move-wide/from16 v37, v2

    .line 152
    .line 153
    iget-object v2, v1, LJ4/m4;->F:Lz3/Q;

    .line 154
    .line 155
    iget-object v1, v1, LJ4/m4;->G:Lz3/P;

    .line 156
    .line 157
    move-object/from16 v3, v30

    .line 158
    .line 159
    move-object/from16 v30, v31

    .line 160
    .line 161
    move-wide/from16 v31, v37

    .line 162
    .line 163
    move-object/from16 v38, v1

    .line 164
    .line 165
    move-object/from16 v37, v2

    .line 166
    .line 167
    move-object/from16 v2, v16

    .line 168
    .line 169
    const/4 v1, 0x1

    .line 170
    move/from16 v16, v4

    .line 171
    .line 172
    move/from16 v4, p2

    .line 173
    .line 174
    invoke-direct/range {v2 .. v38}, LJ4/m4;-><init>(Lz3/D;ILJ4/u4;Lz3/F$d;Lz3/F$d;ILz3/E;IZLz3/W;Lz3/M;ILz3/y;FFLz3/f;ILB3/c;Lz3/o;IZZIIIZZLz3/y;JJJLz3/Q;Lz3/P;)V

    .line 175
    .line 176
    .line 177
    iput-object v2, v0, LJ4/G2;->s:LJ4/m4;

    .line 178
    .line 179
    iget-object v2, v0, LJ4/G2;->c:LJ4/G2$c;

    .line 180
    .line 181
    invoke-virtual {v2, v1, v1}, LJ4/G2$c;->a(ZZ)V

    .line 182
    .line 183
    .line 184
    :try_start_0
    iget-object v0, v0, LJ4/G2;->h:LJ4/a3;

    .line 185
    .line 186
    iget-object v0, v0, LJ4/a3;->h:LJ4/a3$d;

    .line 187
    .line 188
    move-object/from16 v1, p1

    .line 189
    .line 190
    invoke-virtual {v0, v1}, LJ4/a3$d;->m(Lz3/w;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 191
    .line 192
    .line 193
    return-void

    .line 194
    :catch_0
    move-exception v0

    .line 195
    const-string v1, "Exception in using media1 API"

    .line 196
    .line 197
    invoke-static {v1, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 198
    .line 199
    .line 200
    :goto_2
    return-void
.end method

.method public final onMediaMetadataChanged(Lz3/y;)V
    .locals 41

    .line 1
    invoke-virtual/range {p0 .. p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_2

    .line 8
    .line 9
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 10
    .line 11
    .line 12
    move-object/from16 v1, p0

    .line 13
    .line 14
    iget-object v1, v1, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, LJ4/n4;

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_1
    iget-object v1, v0, LJ4/G2;->s:LJ4/m4;

    .line 27
    .line 28
    iget-object v13, v1, LJ4/m4;->j:Lz3/M;

    .line 29
    .line 30
    invoke-virtual {v13}, Lz3/M;->p()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    const/4 v3, 0x1

    .line 35
    iget-object v5, v1, LJ4/m4;->c:LJ4/u4;

    .line 36
    .line 37
    if-nez v2, :cond_3

    .line 38
    .line 39
    iget-object v2, v5, LJ4/u4;->a:Lz3/F$d;

    .line 40
    .line 41
    iget v2, v2, Lz3/F$d;->b:I

    .line 42
    .line 43
    invoke-virtual {v13}, Lz3/M;->o()I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-ge v2, v4, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    const/4 v2, 0x0

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    :goto_0
    move v2, v3

    .line 53
    :goto_1
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 54
    .line 55
    .line 56
    new-instance v2, LJ4/m4;

    .line 57
    .line 58
    iget-wide v6, v1, LJ4/m4;->D:J

    .line 59
    .line 60
    iget-wide v8, v1, LJ4/m4;->E:J

    .line 61
    .line 62
    move v4, v3

    .line 63
    iget-object v3, v1, LJ4/m4;->a:Lz3/D;

    .line 64
    .line 65
    move v10, v4

    .line 66
    iget v4, v1, LJ4/m4;->b:I

    .line 67
    .line 68
    move-wide/from16 v33, v6

    .line 69
    .line 70
    iget-object v6, v1, LJ4/m4;->d:Lz3/F$d;

    .line 71
    .line 72
    iget-object v7, v1, LJ4/m4;->e:Lz3/F$d;

    .line 73
    .line 74
    move-wide/from16 v35, v8

    .line 75
    .line 76
    iget v8, v1, LJ4/m4;->f:I

    .line 77
    .line 78
    iget-object v9, v1, LJ4/m4;->g:Lz3/E;

    .line 79
    .line 80
    move v11, v10

    .line 81
    iget v10, v1, LJ4/m4;->h:I

    .line 82
    .line 83
    move v12, v11

    .line 84
    iget-boolean v11, v1, LJ4/m4;->i:Z

    .line 85
    .line 86
    move v14, v12

    .line 87
    iget-object v12, v1, LJ4/m4;->l:Lz3/W;

    .line 88
    .line 89
    move v15, v14

    .line 90
    iget v14, v1, LJ4/m4;->k:I

    .line 91
    .line 92
    move/from16 v16, v15

    .line 93
    .line 94
    iget-object v15, v1, LJ4/m4;->m:Lz3/y;

    .line 95
    .line 96
    move-object/from16 p0, v2

    .line 97
    .line 98
    iget v2, v1, LJ4/m4;->n:F

    .line 99
    .line 100
    move/from16 v17, v2

    .line 101
    .line 102
    iget v2, v1, LJ4/m4;->o:F

    .line 103
    .line 104
    move/from16 v18, v2

    .line 105
    .line 106
    iget-object v2, v1, LJ4/m4;->q:Lz3/f;

    .line 107
    .line 108
    move-object/from16 v19, v2

    .line 109
    .line 110
    iget v2, v1, LJ4/m4;->p:I

    .line 111
    .line 112
    move/from16 v20, v2

    .line 113
    .line 114
    iget-object v2, v1, LJ4/m4;->r:LB3/c;

    .line 115
    .line 116
    move-object/from16 v21, v2

    .line 117
    .line 118
    iget-object v2, v1, LJ4/m4;->s:Lz3/o;

    .line 119
    .line 120
    move-object/from16 v22, v2

    .line 121
    .line 122
    iget v2, v1, LJ4/m4;->t:I

    .line 123
    .line 124
    move/from16 v23, v2

    .line 125
    .line 126
    iget-boolean v2, v1, LJ4/m4;->u:Z

    .line 127
    .line 128
    move/from16 v24, v2

    .line 129
    .line 130
    iget-boolean v2, v1, LJ4/m4;->v:Z

    .line 131
    .line 132
    move/from16 v25, v2

    .line 133
    .line 134
    iget v2, v1, LJ4/m4;->w:I

    .line 135
    .line 136
    move/from16 v26, v2

    .line 137
    .line 138
    iget v2, v1, LJ4/m4;->z:I

    .line 139
    .line 140
    move/from16 v27, v2

    .line 141
    .line 142
    iget v2, v1, LJ4/m4;->A:I

    .line 143
    .line 144
    move/from16 v28, v2

    .line 145
    .line 146
    iget-boolean v2, v1, LJ4/m4;->x:Z

    .line 147
    .line 148
    move/from16 v29, v2

    .line 149
    .line 150
    iget-boolean v2, v1, LJ4/m4;->y:Z

    .line 151
    .line 152
    move/from16 v31, v2

    .line 153
    .line 154
    move-object/from16 v30, v3

    .line 155
    .line 156
    iget-wide v2, v1, LJ4/m4;->C:J

    .line 157
    .line 158
    move-wide/from16 v37, v2

    .line 159
    .line 160
    iget-object v2, v1, LJ4/m4;->F:Lz3/Q;

    .line 161
    .line 162
    iget-object v1, v1, LJ4/m4;->G:Lz3/P;

    .line 163
    .line 164
    move-wide/from16 v39, v37

    .line 165
    .line 166
    move-object/from16 v38, v1

    .line 167
    .line 168
    move/from16 v1, v16

    .line 169
    .line 170
    move/from16 v16, v17

    .line 171
    .line 172
    move/from16 v17, v18

    .line 173
    .line 174
    move-object/from16 v18, v19

    .line 175
    .line 176
    move/from16 v19, v20

    .line 177
    .line 178
    move-object/from16 v20, v21

    .line 179
    .line 180
    move-object/from16 v21, v22

    .line 181
    .line 182
    move/from16 v22, v23

    .line 183
    .line 184
    move/from16 v23, v24

    .line 185
    .line 186
    move/from16 v24, v25

    .line 187
    .line 188
    move/from16 v25, v26

    .line 189
    .line 190
    move/from16 v26, v27

    .line 191
    .line 192
    move/from16 v27, v28

    .line 193
    .line 194
    move/from16 v28, v29

    .line 195
    .line 196
    move/from16 v29, v31

    .line 197
    .line 198
    move-wide/from16 v31, v39

    .line 199
    .line 200
    move-object/from16 v37, v2

    .line 201
    .line 202
    move-object/from16 v3, v30

    .line 203
    .line 204
    move-object/from16 v2, p0

    .line 205
    .line 206
    move-object/from16 v30, p1

    .line 207
    .line 208
    invoke-direct/range {v2 .. v38}, LJ4/m4;-><init>(Lz3/D;ILJ4/u4;Lz3/F$d;Lz3/F$d;ILz3/E;IZLz3/W;Lz3/M;ILz3/y;FFLz3/f;ILB3/c;Lz3/o;IZZIIIZZLz3/y;JJJLz3/Q;Lz3/P;)V

    .line 209
    .line 210
    .line 211
    iput-object v2, v0, LJ4/G2;->s:LJ4/m4;

    .line 212
    .line 213
    iget-object v2, v0, LJ4/G2;->c:LJ4/G2$c;

    .line 214
    .line 215
    invoke-virtual {v2, v1, v1}, LJ4/G2$c;->a(ZZ)V

    .line 216
    .line 217
    .line 218
    :try_start_0
    iget-object v0, v0, LJ4/G2;->h:LJ4/a3;

    .line 219
    .line 220
    iget-object v0, v0, LJ4/a3;->h:LJ4/a3$d;

    .line 221
    .line 222
    invoke-virtual {v0}, LJ4/a3$d;->n()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 223
    .line 224
    .line 225
    return-void

    .line 226
    :catch_0
    move-exception v0

    .line 227
    const-string v1, "Exception in using media1 API"

    .line 228
    .line 229
    invoke-static {v1, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 230
    .line 231
    .line 232
    :goto_2
    return-void
.end method

.method public final onPlayWhenReadyChanged(ZI)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, LJ4/n4;

    .line 18
    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget-object p0, v0, LJ4/G2;->s:LJ4/m4;

    .line 23
    .line 24
    iget v1, p0, LJ4/m4;->z:I

    .line 25
    .line 26
    invoke-virtual {p0, p2, v1, p1}, LJ4/m4;->d(IIZ)LJ4/m4;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    iput-object p0, v0, LJ4/G2;->s:LJ4/m4;

    .line 31
    .line 32
    iget-object p0, v0, LJ4/G2;->c:LJ4/G2$c;

    .line 33
    .line 34
    const/4 p1, 0x1

    .line 35
    invoke-virtual {p0, p1, p1}, LJ4/G2$c;->a(ZZ)V

    .line 36
    .line 37
    .line 38
    :try_start_0
    iget-object p0, v0, LJ4/G2;->h:LJ4/a3;

    .line 39
    .line 40
    iget-object p0, p0, LJ4/a3;->h:LJ4/a3$d;

    .line 41
    .line 42
    invoke-virtual {p0}, LJ4/a3$d;->t()V

    .line 43
    .line 44
    .line 45
    iget-object p0, p0, LJ4/a3$d;->e:LJ4/a3;

    .line 46
    .line 47
    iget-object p1, p0, LJ4/a3;->f:LJ4/G2;

    .line 48
    .line 49
    iget-object p1, p1, LJ4/G2;->t:LJ4/n4;

    .line 50
    .line 51
    invoke-virtual {p0, p1}, LJ4/a3;->N(LJ4/n4;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :catch_0
    move-exception p0

    .line 56
    const-string p1, "Exception in using media1 API"

    .line 57
    .line 58
    invoke-static {p1, p0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    :goto_0
    return-void
.end method

.method public final onPlaybackParametersChanged(Lz3/E;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, LJ4/n4;

    .line 18
    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget-object p0, v0, LJ4/G2;->s:LJ4/m4;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, LJ4/m4;->e(Lz3/E;)LJ4/m4;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iput-object p0, v0, LJ4/G2;->s:LJ4/m4;

    .line 29
    .line 30
    iget-object p0, v0, LJ4/G2;->c:LJ4/G2$c;

    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    invoke-virtual {p0, p1, p1}, LJ4/G2$c;->a(ZZ)V

    .line 34
    .line 35
    .line 36
    :try_start_0
    iget-object p0, v0, LJ4/G2;->h:LJ4/a3;

    .line 37
    .line 38
    iget-object p0, p0, LJ4/a3;->h:LJ4/a3$d;

    .line 39
    .line 40
    invoke-virtual {p0}, LJ4/a3$d;->t()V

    .line 41
    .line 42
    .line 43
    iget-object p0, p0, LJ4/a3$d;->e:LJ4/a3;

    .line 44
    .line 45
    iget-object p1, p0, LJ4/a3;->f:LJ4/G2;

    .line 46
    .line 47
    iget-object p1, p1, LJ4/G2;->t:LJ4/n4;

    .line 48
    .line 49
    invoke-virtual {p0, p1}, LJ4/a3;->N(LJ4/n4;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :catch_0
    move-exception p0

    .line 54
    const-string p1, "Exception in using media1 API"

    .line 55
    .line 56
    invoke-static {p1, p0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    return-void
.end method

.method public final onPlaybackStateChanged(I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, LJ4/n4;

    .line 18
    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget-object v1, v0, LJ4/G2;->s:LJ4/m4;

    .line 23
    .line 24
    invoke-virtual {p0}, LJ4/n4;->a()Lz3/D;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v1, p1, v2}, LJ4/m4;->f(ILz3/D;)LJ4/m4;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iput-object p1, v0, LJ4/G2;->s:LJ4/m4;

    .line 33
    .line 34
    iget-object p1, v0, LJ4/G2;->c:LJ4/G2$c;

    .line 35
    .line 36
    const/4 v1, 0x1

    .line 37
    invoke-virtual {p1, v1, v1}, LJ4/G2$c;->a(ZZ)V

    .line 38
    .line 39
    .line 40
    :try_start_0
    iget-object p1, v0, LJ4/G2;->h:LJ4/a3;

    .line 41
    .line 42
    iget-object p1, p1, LJ4/a3;->h:LJ4/a3$d;

    .line 43
    .line 44
    invoke-virtual {p0}, LJ4/n4;->a()Lz3/D;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1}, LJ4/a3$d;->t()V

    .line 48
    .line 49
    .line 50
    iget-object p0, p1, LJ4/a3$d;->e:LJ4/a3;

    .line 51
    .line 52
    iget-object p1, p0, LJ4/a3;->f:LJ4/G2;

    .line 53
    .line 54
    iget-object p1, p1, LJ4/G2;->t:LJ4/n4;

    .line 55
    .line 56
    invoke-virtual {p0, p1}, LJ4/a3;->N(LJ4/n4;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :catch_0
    move-exception p0

    .line 61
    const-string p1, "Exception in using media1 API"

    .line 62
    .line 63
    invoke-static {p1, p0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 64
    .line 65
    .line 66
    :goto_0
    return-void
.end method

.method public final onPlaybackSuppressionReasonChanged(I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, LJ4/n4;

    .line 18
    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget-object p0, v0, LJ4/G2;->s:LJ4/m4;

    .line 23
    .line 24
    iget-boolean v1, p0, LJ4/m4;->v:Z

    .line 25
    .line 26
    iget v2, p0, LJ4/m4;->w:I

    .line 27
    .line 28
    invoke-virtual {p0, v2, p1, v1}, LJ4/m4;->d(IIZ)LJ4/m4;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    iput-object p0, v0, LJ4/G2;->s:LJ4/m4;

    .line 33
    .line 34
    iget-object p0, v0, LJ4/G2;->c:LJ4/G2$c;

    .line 35
    .line 36
    const/4 p1, 0x1

    .line 37
    invoke-virtual {p0, p1, p1}, LJ4/G2$c;->a(ZZ)V

    .line 38
    .line 39
    .line 40
    :try_start_0
    iget-object p0, v0, LJ4/G2;->h:LJ4/a3;

    .line 41
    .line 42
    iget-object p0, p0, LJ4/a3;->h:LJ4/a3$d;

    .line 43
    .line 44
    invoke-virtual {p0}, LJ4/a3$d;->t()V

    .line 45
    .line 46
    .line 47
    iget-object p0, p0, LJ4/a3$d;->e:LJ4/a3;

    .line 48
    .line 49
    iget-object p1, p0, LJ4/a3;->f:LJ4/G2;

    .line 50
    .line 51
    iget-object p1, p1, LJ4/G2;->t:LJ4/n4;

    .line 52
    .line 53
    invoke-virtual {p0, p1}, LJ4/a3;->N(LJ4/n4;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :catch_0
    move-exception p0

    .line 58
    const-string p1, "Exception in using media1 API"

    .line 59
    .line 60
    invoke-static {p1, p0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    :goto_0
    return-void
.end method

.method public final onPlayerError(Lz3/D;)V
    .locals 41

    .line 1
    invoke-virtual/range {p0 .. p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_2

    .line 8
    .line 9
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 10
    .line 11
    .line 12
    move-object/from16 v1, p0

    .line 13
    .line 14
    iget-object v1, v1, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, LJ4/n4;

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_1
    iget-object v1, v0, LJ4/G2;->s:LJ4/m4;

    .line 27
    .line 28
    iget-object v13, v1, LJ4/m4;->j:Lz3/M;

    .line 29
    .line 30
    invoke-virtual {v13}, Lz3/M;->p()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    iget-object v5, v1, LJ4/m4;->c:LJ4/u4;

    .line 35
    .line 36
    if-nez v2, :cond_3

    .line 37
    .line 38
    iget-object v2, v5, LJ4/u4;->a:Lz3/F$d;

    .line 39
    .line 40
    iget v2, v2, Lz3/F$d;->b:I

    .line 41
    .line 42
    invoke-virtual {v13}, Lz3/M;->o()I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    if-ge v2, v4, :cond_2

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const/4 v2, 0x0

    .line 50
    goto :goto_1

    .line 51
    :cond_3
    :goto_0
    const/4 v2, 0x1

    .line 52
    :goto_1
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 53
    .line 54
    .line 55
    new-instance v2, LJ4/m4;

    .line 56
    .line 57
    iget-wide v6, v1, LJ4/m4;->D:J

    .line 58
    .line 59
    iget-wide v8, v1, LJ4/m4;->E:J

    .line 60
    .line 61
    iget v4, v1, LJ4/m4;->b:I

    .line 62
    .line 63
    move-wide/from16 v33, v6

    .line 64
    .line 65
    iget-object v6, v1, LJ4/m4;->d:Lz3/F$d;

    .line 66
    .line 67
    iget-object v7, v1, LJ4/m4;->e:Lz3/F$d;

    .line 68
    .line 69
    move-wide/from16 v35, v8

    .line 70
    .line 71
    iget v8, v1, LJ4/m4;->f:I

    .line 72
    .line 73
    iget-object v9, v1, LJ4/m4;->g:Lz3/E;

    .line 74
    .line 75
    iget v10, v1, LJ4/m4;->h:I

    .line 76
    .line 77
    iget-boolean v11, v1, LJ4/m4;->i:Z

    .line 78
    .line 79
    iget-object v12, v1, LJ4/m4;->l:Lz3/W;

    .line 80
    .line 81
    iget v14, v1, LJ4/m4;->k:I

    .line 82
    .line 83
    iget-object v15, v1, LJ4/m4;->m:Lz3/y;

    .line 84
    .line 85
    iget v3, v1, LJ4/m4;->n:F

    .line 86
    .line 87
    move-object/from16 v16, v2

    .line 88
    .line 89
    iget v2, v1, LJ4/m4;->o:F

    .line 90
    .line 91
    move/from16 v17, v2

    .line 92
    .line 93
    iget-object v2, v1, LJ4/m4;->q:Lz3/f;

    .line 94
    .line 95
    move-object/from16 v18, v2

    .line 96
    .line 97
    iget v2, v1, LJ4/m4;->p:I

    .line 98
    .line 99
    move/from16 v19, v2

    .line 100
    .line 101
    iget-object v2, v1, LJ4/m4;->r:LB3/c;

    .line 102
    .line 103
    move-object/from16 v20, v2

    .line 104
    .line 105
    iget-object v2, v1, LJ4/m4;->s:Lz3/o;

    .line 106
    .line 107
    move-object/from16 v21, v2

    .line 108
    .line 109
    iget v2, v1, LJ4/m4;->t:I

    .line 110
    .line 111
    move/from16 v22, v2

    .line 112
    .line 113
    iget-boolean v2, v1, LJ4/m4;->u:Z

    .line 114
    .line 115
    move/from16 v23, v2

    .line 116
    .line 117
    iget-boolean v2, v1, LJ4/m4;->v:Z

    .line 118
    .line 119
    move/from16 v24, v2

    .line 120
    .line 121
    iget v2, v1, LJ4/m4;->w:I

    .line 122
    .line 123
    move/from16 v25, v2

    .line 124
    .line 125
    iget v2, v1, LJ4/m4;->z:I

    .line 126
    .line 127
    move/from16 v26, v2

    .line 128
    .line 129
    iget v2, v1, LJ4/m4;->A:I

    .line 130
    .line 131
    move/from16 v27, v2

    .line 132
    .line 133
    iget-boolean v2, v1, LJ4/m4;->x:Z

    .line 134
    .line 135
    move/from16 v28, v2

    .line 136
    .line 137
    iget-boolean v2, v1, LJ4/m4;->y:Z

    .line 138
    .line 139
    move/from16 v29, v2

    .line 140
    .line 141
    iget-object v2, v1, LJ4/m4;->B:Lz3/y;

    .line 142
    .line 143
    move-object/from16 v31, v2

    .line 144
    .line 145
    move/from16 v30, v3

    .line 146
    .line 147
    iget-wide v2, v1, LJ4/m4;->C:J

    .line 148
    .line 149
    move-wide/from16 v37, v2

    .line 150
    .line 151
    iget-object v2, v1, LJ4/m4;->F:Lz3/Q;

    .line 152
    .line 153
    iget-object v1, v1, LJ4/m4;->G:Lz3/P;

    .line 154
    .line 155
    move-wide/from16 v39, v37

    .line 156
    .line 157
    move-object/from16 v37, v2

    .line 158
    .line 159
    move-object/from16 v2, v16

    .line 160
    .line 161
    move/from16 v16, v30

    .line 162
    .line 163
    move-object/from16 v30, v31

    .line 164
    .line 165
    move-wide/from16 v31, v39

    .line 166
    .line 167
    move-object/from16 v3, p1

    .line 168
    .line 169
    move-object/from16 v38, v1

    .line 170
    .line 171
    const/4 v1, 0x1

    .line 172
    invoke-direct/range {v2 .. v38}, LJ4/m4;-><init>(Lz3/D;ILJ4/u4;Lz3/F$d;Lz3/F$d;ILz3/E;IZLz3/W;Lz3/M;ILz3/y;FFLz3/f;ILB3/c;Lz3/o;IZZIIIZZLz3/y;JJJLz3/Q;Lz3/P;)V

    .line 173
    .line 174
    .line 175
    iput-object v2, v0, LJ4/G2;->s:LJ4/m4;

    .line 176
    .line 177
    iget-object v2, v0, LJ4/G2;->c:LJ4/G2$c;

    .line 178
    .line 179
    invoke-virtual {v2, v1, v1}, LJ4/G2$c;->a(ZZ)V

    .line 180
    .line 181
    .line 182
    :try_start_0
    iget-object v0, v0, LJ4/G2;->h:LJ4/a3;

    .line 183
    .line 184
    iget-object v0, v0, LJ4/a3;->h:LJ4/a3$d;

    .line 185
    .line 186
    invoke-virtual {v0}, LJ4/a3$d;->t()V

    .line 187
    .line 188
    .line 189
    iget-object v0, v0, LJ4/a3$d;->e:LJ4/a3;

    .line 190
    .line 191
    iget-object v1, v0, LJ4/a3;->f:LJ4/G2;

    .line 192
    .line 193
    iget-object v1, v1, LJ4/G2;->t:LJ4/n4;

    .line 194
    .line 195
    invoke-virtual {v0, v1}, LJ4/a3;->N(LJ4/n4;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 196
    .line 197
    .line 198
    return-void

    .line 199
    :catch_0
    move-exception v0

    .line 200
    const-string v1, "Exception in using media1 API"

    .line 201
    .line 202
    invoke-static {v1, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 203
    .line 204
    .line 205
    :goto_2
    return-void
.end method

.method public final onPlaylistMetadataChanged(Lz3/y;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0}, LJ4/G2;->B()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LJ4/G2;->s:LJ4/m4;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LJ4/m4;->g(Lz3/y;)LJ4/m4;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, LJ4/G2;->s:LJ4/m4;

    .line 18
    .line 19
    iget-object v0, p0, LJ4/G2;->c:LJ4/G2$c;

    .line 20
    .line 21
    const/4 v1, 0x1

    .line 22
    invoke-virtual {v0, v1, v1}, LJ4/G2$c;->a(ZZ)V

    .line 23
    .line 24
    .line 25
    :try_start_0
    iget-object p0, p0, LJ4/G2;->h:LJ4/a3;

    .line 26
    .line 27
    iget-object p0, p0, LJ4/a3;->h:LJ4/a3$d;

    .line 28
    .line 29
    invoke-virtual {p0, p1}, LJ4/a3$d;->p(Lz3/y;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catch_0
    move-exception p0

    .line 34
    const-string p1, "Exception in using media1 API"

    .line 35
    .line 36
    invoke-static {p1, p0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    return-void
.end method

.method public final onPositionDiscontinuity(Lz3/F$d;Lz3/F$d;I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, LJ4/n4;

    .line 18
    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget-object p0, v0, LJ4/G2;->s:LJ4/m4;

    .line 23
    .line 24
    invoke-virtual {p0, p1, p2, p3}, LJ4/m4;->h(Lz3/F$d;Lz3/F$d;I)LJ4/m4;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iput-object p0, v0, LJ4/G2;->s:LJ4/m4;

    .line 29
    .line 30
    iget-object p0, v0, LJ4/G2;->c:LJ4/G2$c;

    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    invoke-virtual {p0, p1, p1}, LJ4/G2$c;->a(ZZ)V

    .line 34
    .line 35
    .line 36
    :try_start_0
    iget-object p0, v0, LJ4/G2;->h:LJ4/a3;

    .line 37
    .line 38
    iget-object p0, p0, LJ4/a3;->h:LJ4/a3$d;

    .line 39
    .line 40
    invoke-virtual {p0}, LJ4/a3$d;->t()V

    .line 41
    .line 42
    .line 43
    iget-object p0, p0, LJ4/a3$d;->e:LJ4/a3;

    .line 44
    .line 45
    iget-object p1, p0, LJ4/a3;->f:LJ4/G2;

    .line 46
    .line 47
    iget-object p1, p1, LJ4/G2;->t:LJ4/n4;

    .line 48
    .line 49
    invoke-virtual {p0, p1}, LJ4/a3;->N(LJ4/n4;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :catch_0
    move-exception p0

    .line 54
    const-string p1, "Exception in using media1 API"

    .line 55
    .line 56
    invoke-static {p1, p0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 57
    .line 58
    .line 59
    :goto_0
    return-void
.end method

.method public final onRenderedFirstFrame()V
    .locals 5

    .line 1
    invoke-virtual {p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    invoke-virtual {p0}, LJ4/G2;->B()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LJ4/G2;->g:LJ4/i4;

    .line 12
    .line 13
    iget-object v0, v0, LJ4/i4;->h:LJ4/k;

    .line 14
    .line 15
    invoke-virtual {v0}, LJ4/k;->f()LUf/E;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const/4 v2, 0x0

    .line 20
    :goto_0
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-ge v2, v3, :cond_1

    .line 25
    .line 26
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    check-cast v3, LJ4/q2$e;

    .line 31
    .line 32
    invoke-virtual {v0, v3}, LJ4/k;->h(LJ4/q2$e;)Lz3/D;

    .line 33
    .line 34
    .line 35
    new-instance v4, LG8/m;

    .line 36
    .line 37
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0, v3, v4}, LJ4/G2;->f(LJ4/q2$e;LJ4/G2$e;)V

    .line 41
    .line 42
    .line 43
    add-int/lit8 v2, v2, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    :goto_1
    return-void
.end method

.method public final onRepeatModeChanged(I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, LJ4/n4;

    .line 18
    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget-object p0, v0, LJ4/G2;->s:LJ4/m4;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, LJ4/m4;->i(I)LJ4/m4;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iput-object p0, v0, LJ4/G2;->s:LJ4/m4;

    .line 29
    .line 30
    iget-object p0, v0, LJ4/G2;->c:LJ4/G2$c;

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-virtual {p0, v1, v1}, LJ4/G2$c;->a(ZZ)V

    .line 34
    .line 35
    .line 36
    :try_start_0
    iget-object p0, v0, LJ4/G2;->h:LJ4/a3;

    .line 37
    .line 38
    iget-object p0, p0, LJ4/a3;->h:LJ4/a3$d;

    .line 39
    .line 40
    invoke-virtual {p0, p1}, LJ4/a3$d;->q(I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :catch_0
    move-exception p0

    .line 45
    const-string p1, "Exception in using media1 API"

    .line 46
    .line 47
    invoke-static {p1, p0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    return-void
.end method

.method public final onSeekBackIncrementChanged(J)V
    .locals 39

    .line 1
    invoke-virtual/range {p0 .. p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_2

    .line 8
    .line 9
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 10
    .line 11
    .line 12
    move-object/from16 v1, p0

    .line 13
    .line 14
    iget-object v1, v1, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, LJ4/n4;

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_1
    iget-object v1, v0, LJ4/G2;->s:LJ4/m4;

    .line 27
    .line 28
    iget-object v13, v1, LJ4/m4;->j:Lz3/M;

    .line 29
    .line 30
    invoke-virtual {v13}, Lz3/M;->p()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    const/4 v3, 0x1

    .line 35
    iget-object v5, v1, LJ4/m4;->c:LJ4/u4;

    .line 36
    .line 37
    if-nez v2, :cond_3

    .line 38
    .line 39
    iget-object v2, v5, LJ4/u4;->a:Lz3/F$d;

    .line 40
    .line 41
    iget v2, v2, Lz3/F$d;->b:I

    .line 42
    .line 43
    invoke-virtual {v13}, Lz3/M;->o()I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-ge v2, v4, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    const/4 v2, 0x0

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    :goto_0
    move v2, v3

    .line 53
    :goto_1
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 54
    .line 55
    .line 56
    new-instance v2, LJ4/m4;

    .line 57
    .line 58
    iget-wide v6, v1, LJ4/m4;->D:J

    .line 59
    .line 60
    iget-wide v8, v1, LJ4/m4;->E:J

    .line 61
    .line 62
    move v4, v3

    .line 63
    iget-object v3, v1, LJ4/m4;->a:Lz3/D;

    .line 64
    .line 65
    move v10, v4

    .line 66
    iget v4, v1, LJ4/m4;->b:I

    .line 67
    .line 68
    move-wide/from16 v33, v6

    .line 69
    .line 70
    iget-object v6, v1, LJ4/m4;->d:Lz3/F$d;

    .line 71
    .line 72
    iget-object v7, v1, LJ4/m4;->e:Lz3/F$d;

    .line 73
    .line 74
    move-wide/from16 v35, v8

    .line 75
    .line 76
    iget v8, v1, LJ4/m4;->f:I

    .line 77
    .line 78
    iget-object v9, v1, LJ4/m4;->g:Lz3/E;

    .line 79
    .line 80
    move v11, v10

    .line 81
    iget v10, v1, LJ4/m4;->h:I

    .line 82
    .line 83
    move v12, v11

    .line 84
    iget-boolean v11, v1, LJ4/m4;->i:Z

    .line 85
    .line 86
    move v14, v12

    .line 87
    iget-object v12, v1, LJ4/m4;->l:Lz3/W;

    .line 88
    .line 89
    move v15, v14

    .line 90
    iget v14, v1, LJ4/m4;->k:I

    .line 91
    .line 92
    move/from16 v16, v15

    .line 93
    .line 94
    iget-object v15, v1, LJ4/m4;->m:Lz3/y;

    .line 95
    .line 96
    move-object/from16 p0, v2

    .line 97
    .line 98
    iget v2, v1, LJ4/m4;->n:F

    .line 99
    .line 100
    move/from16 v17, v2

    .line 101
    .line 102
    iget v2, v1, LJ4/m4;->o:F

    .line 103
    .line 104
    move/from16 v18, v2

    .line 105
    .line 106
    iget-object v2, v1, LJ4/m4;->q:Lz3/f;

    .line 107
    .line 108
    move-object/from16 v19, v2

    .line 109
    .line 110
    iget v2, v1, LJ4/m4;->p:I

    .line 111
    .line 112
    move/from16 v20, v2

    .line 113
    .line 114
    iget-object v2, v1, LJ4/m4;->r:LB3/c;

    .line 115
    .line 116
    move-object/from16 v21, v2

    .line 117
    .line 118
    iget-object v2, v1, LJ4/m4;->s:Lz3/o;

    .line 119
    .line 120
    move-object/from16 v22, v2

    .line 121
    .line 122
    iget v2, v1, LJ4/m4;->t:I

    .line 123
    .line 124
    move/from16 v23, v2

    .line 125
    .line 126
    iget-boolean v2, v1, LJ4/m4;->u:Z

    .line 127
    .line 128
    move/from16 v24, v2

    .line 129
    .line 130
    iget-boolean v2, v1, LJ4/m4;->v:Z

    .line 131
    .line 132
    move/from16 v25, v2

    .line 133
    .line 134
    iget v2, v1, LJ4/m4;->w:I

    .line 135
    .line 136
    move/from16 v26, v2

    .line 137
    .line 138
    iget v2, v1, LJ4/m4;->z:I

    .line 139
    .line 140
    move/from16 v27, v2

    .line 141
    .line 142
    iget v2, v1, LJ4/m4;->A:I

    .line 143
    .line 144
    move/from16 v28, v2

    .line 145
    .line 146
    iget-boolean v2, v1, LJ4/m4;->x:Z

    .line 147
    .line 148
    move/from16 v29, v2

    .line 149
    .line 150
    iget-boolean v2, v1, LJ4/m4;->y:Z

    .line 151
    .line 152
    move/from16 v30, v2

    .line 153
    .line 154
    iget-object v2, v1, LJ4/m4;->B:Lz3/y;

    .line 155
    .line 156
    move-object/from16 v31, v2

    .line 157
    .line 158
    iget-object v2, v1, LJ4/m4;->F:Lz3/Q;

    .line 159
    .line 160
    iget-object v1, v1, LJ4/m4;->G:Lz3/P;

    .line 161
    .line 162
    move-object/from16 v38, v1

    .line 163
    .line 164
    move-object/from16 v37, v2

    .line 165
    .line 166
    move/from16 v1, v16

    .line 167
    .line 168
    move/from16 v16, v17

    .line 169
    .line 170
    move/from16 v17, v18

    .line 171
    .line 172
    move-object/from16 v18, v19

    .line 173
    .line 174
    move/from16 v19, v20

    .line 175
    .line 176
    move-object/from16 v20, v21

    .line 177
    .line 178
    move-object/from16 v21, v22

    .line 179
    .line 180
    move/from16 v22, v23

    .line 181
    .line 182
    move/from16 v23, v24

    .line 183
    .line 184
    move/from16 v24, v25

    .line 185
    .line 186
    move/from16 v25, v26

    .line 187
    .line 188
    move/from16 v26, v27

    .line 189
    .line 190
    move/from16 v27, v28

    .line 191
    .line 192
    move/from16 v28, v29

    .line 193
    .line 194
    move/from16 v29, v30

    .line 195
    .line 196
    move-object/from16 v30, v31

    .line 197
    .line 198
    move-object/from16 v2, p0

    .line 199
    .line 200
    move-wide/from16 v31, p1

    .line 201
    .line 202
    invoke-direct/range {v2 .. v38}, LJ4/m4;-><init>(Lz3/D;ILJ4/u4;Lz3/F$d;Lz3/F$d;ILz3/E;IZLz3/W;Lz3/M;ILz3/y;FFLz3/f;ILB3/c;Lz3/o;IZZIIIZZLz3/y;JJJLz3/Q;Lz3/P;)V

    .line 203
    .line 204
    .line 205
    iput-object v2, v0, LJ4/G2;->s:LJ4/m4;

    .line 206
    .line 207
    iget-object v2, v0, LJ4/G2;->c:LJ4/G2$c;

    .line 208
    .line 209
    invoke-virtual {v2, v1, v1}, LJ4/G2$c;->a(ZZ)V

    .line 210
    .line 211
    .line 212
    :try_start_0
    iget-object v0, v0, LJ4/G2;->h:LJ4/a3;

    .line 213
    .line 214
    iget-object v0, v0, LJ4/a3;->h:LJ4/a3$d;

    .line 215
    .line 216
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 217
    .line 218
    .line 219
    return-void

    .line 220
    :catch_0
    move-exception v0

    .line 221
    const-string v1, "Exception in using media1 API"

    .line 222
    .line 223
    invoke-static {v1, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 224
    .line 225
    .line 226
    :goto_2
    return-void
.end method

.method public final onSeekForwardIncrementChanged(J)V
    .locals 39

    .line 1
    invoke-virtual/range {p0 .. p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_2

    .line 8
    .line 9
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 10
    .line 11
    .line 12
    move-object/from16 v1, p0

    .line 13
    .line 14
    iget-object v1, v1, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, LJ4/n4;

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :cond_1
    iget-object v1, v0, LJ4/G2;->s:LJ4/m4;

    .line 27
    .line 28
    iget-object v13, v1, LJ4/m4;->j:Lz3/M;

    .line 29
    .line 30
    invoke-virtual {v13}, Lz3/M;->p()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    const/4 v3, 0x1

    .line 35
    iget-object v5, v1, LJ4/m4;->c:LJ4/u4;

    .line 36
    .line 37
    if-nez v2, :cond_3

    .line 38
    .line 39
    iget-object v2, v5, LJ4/u4;->a:Lz3/F$d;

    .line 40
    .line 41
    iget v2, v2, Lz3/F$d;->b:I

    .line 42
    .line 43
    invoke-virtual {v13}, Lz3/M;->o()I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-ge v2, v4, :cond_2

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    const/4 v2, 0x0

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    :goto_0
    move v2, v3

    .line 53
    :goto_1
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 54
    .line 55
    .line 56
    new-instance v2, LJ4/m4;

    .line 57
    .line 58
    iget-wide v6, v1, LJ4/m4;->C:J

    .line 59
    .line 60
    iget-wide v8, v1, LJ4/m4;->E:J

    .line 61
    .line 62
    move v4, v3

    .line 63
    iget-object v3, v1, LJ4/m4;->a:Lz3/D;

    .line 64
    .line 65
    move v10, v4

    .line 66
    iget v4, v1, LJ4/m4;->b:I

    .line 67
    .line 68
    move-wide/from16 v31, v6

    .line 69
    .line 70
    iget-object v6, v1, LJ4/m4;->d:Lz3/F$d;

    .line 71
    .line 72
    iget-object v7, v1, LJ4/m4;->e:Lz3/F$d;

    .line 73
    .line 74
    move-wide/from16 v35, v8

    .line 75
    .line 76
    iget v8, v1, LJ4/m4;->f:I

    .line 77
    .line 78
    iget-object v9, v1, LJ4/m4;->g:Lz3/E;

    .line 79
    .line 80
    move v11, v10

    .line 81
    iget v10, v1, LJ4/m4;->h:I

    .line 82
    .line 83
    move v12, v11

    .line 84
    iget-boolean v11, v1, LJ4/m4;->i:Z

    .line 85
    .line 86
    move v14, v12

    .line 87
    iget-object v12, v1, LJ4/m4;->l:Lz3/W;

    .line 88
    .line 89
    move v15, v14

    .line 90
    iget v14, v1, LJ4/m4;->k:I

    .line 91
    .line 92
    move/from16 v16, v15

    .line 93
    .line 94
    iget-object v15, v1, LJ4/m4;->m:Lz3/y;

    .line 95
    .line 96
    move-object/from16 p0, v2

    .line 97
    .line 98
    iget v2, v1, LJ4/m4;->n:F

    .line 99
    .line 100
    move/from16 v17, v2

    .line 101
    .line 102
    iget v2, v1, LJ4/m4;->o:F

    .line 103
    .line 104
    move/from16 v18, v2

    .line 105
    .line 106
    iget-object v2, v1, LJ4/m4;->q:Lz3/f;

    .line 107
    .line 108
    move-object/from16 v19, v2

    .line 109
    .line 110
    iget v2, v1, LJ4/m4;->p:I

    .line 111
    .line 112
    move/from16 v20, v2

    .line 113
    .line 114
    iget-object v2, v1, LJ4/m4;->r:LB3/c;

    .line 115
    .line 116
    move-object/from16 v21, v2

    .line 117
    .line 118
    iget-object v2, v1, LJ4/m4;->s:Lz3/o;

    .line 119
    .line 120
    move-object/from16 v22, v2

    .line 121
    .line 122
    iget v2, v1, LJ4/m4;->t:I

    .line 123
    .line 124
    move/from16 v23, v2

    .line 125
    .line 126
    iget-boolean v2, v1, LJ4/m4;->u:Z

    .line 127
    .line 128
    move/from16 v24, v2

    .line 129
    .line 130
    iget-boolean v2, v1, LJ4/m4;->v:Z

    .line 131
    .line 132
    move/from16 v25, v2

    .line 133
    .line 134
    iget v2, v1, LJ4/m4;->w:I

    .line 135
    .line 136
    move/from16 v26, v2

    .line 137
    .line 138
    iget v2, v1, LJ4/m4;->z:I

    .line 139
    .line 140
    move/from16 v27, v2

    .line 141
    .line 142
    iget v2, v1, LJ4/m4;->A:I

    .line 143
    .line 144
    move/from16 v28, v2

    .line 145
    .line 146
    iget-boolean v2, v1, LJ4/m4;->x:Z

    .line 147
    .line 148
    move/from16 v29, v2

    .line 149
    .line 150
    iget-boolean v2, v1, LJ4/m4;->y:Z

    .line 151
    .line 152
    move/from16 v30, v2

    .line 153
    .line 154
    iget-object v2, v1, LJ4/m4;->B:Lz3/y;

    .line 155
    .line 156
    move-object/from16 v33, v2

    .line 157
    .line 158
    iget-object v2, v1, LJ4/m4;->F:Lz3/Q;

    .line 159
    .line 160
    iget-object v1, v1, LJ4/m4;->G:Lz3/P;

    .line 161
    .line 162
    move-object/from16 v38, v1

    .line 163
    .line 164
    move-object/from16 v37, v2

    .line 165
    .line 166
    move/from16 v1, v16

    .line 167
    .line 168
    move/from16 v16, v17

    .line 169
    .line 170
    move/from16 v17, v18

    .line 171
    .line 172
    move-object/from16 v18, v19

    .line 173
    .line 174
    move/from16 v19, v20

    .line 175
    .line 176
    move-object/from16 v20, v21

    .line 177
    .line 178
    move-object/from16 v21, v22

    .line 179
    .line 180
    move/from16 v22, v23

    .line 181
    .line 182
    move/from16 v23, v24

    .line 183
    .line 184
    move/from16 v24, v25

    .line 185
    .line 186
    move/from16 v25, v26

    .line 187
    .line 188
    move/from16 v26, v27

    .line 189
    .line 190
    move/from16 v27, v28

    .line 191
    .line 192
    move/from16 v28, v29

    .line 193
    .line 194
    move/from16 v29, v30

    .line 195
    .line 196
    move-object/from16 v30, v33

    .line 197
    .line 198
    move-object/from16 v2, p0

    .line 199
    .line 200
    move-wide/from16 v33, p1

    .line 201
    .line 202
    invoke-direct/range {v2 .. v38}, LJ4/m4;-><init>(Lz3/D;ILJ4/u4;Lz3/F$d;Lz3/F$d;ILz3/E;IZLz3/W;Lz3/M;ILz3/y;FFLz3/f;ILB3/c;Lz3/o;IZZIIIZZLz3/y;JJJLz3/Q;Lz3/P;)V

    .line 203
    .line 204
    .line 205
    iput-object v2, v0, LJ4/G2;->s:LJ4/m4;

    .line 206
    .line 207
    iget-object v2, v0, LJ4/G2;->c:LJ4/G2$c;

    .line 208
    .line 209
    invoke-virtual {v2, v1, v1}, LJ4/G2$c;->a(ZZ)V

    .line 210
    .line 211
    .line 212
    :try_start_0
    iget-object v0, v0, LJ4/G2;->h:LJ4/a3;

    .line 213
    .line 214
    iget-object v0, v0, LJ4/a3;->h:LJ4/a3$d;

    .line 215
    .line 216
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 217
    .line 218
    .line 219
    return-void

    .line 220
    :catch_0
    move-exception v0

    .line 221
    const-string v1, "Exception in using media1 API"

    .line 222
    .line 223
    invoke-static {v1, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 224
    .line 225
    .line 226
    :goto_2
    return-void
.end method

.method public final onShuffleModeEnabledChanged(Z)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, LJ4/n4;

    .line 18
    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget-object p0, v0, LJ4/G2;->s:LJ4/m4;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, LJ4/m4;->k(Z)LJ4/m4;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iput-object p0, v0, LJ4/G2;->s:LJ4/m4;

    .line 29
    .line 30
    iget-object p0, v0, LJ4/G2;->c:LJ4/G2$c;

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    invoke-virtual {p0, v1, v1}, LJ4/G2$c;->a(ZZ)V

    .line 34
    .line 35
    .line 36
    :try_start_0
    iget-object p0, v0, LJ4/G2;->h:LJ4/a3;

    .line 37
    .line 38
    iget-object p0, p0, LJ4/a3;->h:LJ4/a3$d;

    .line 39
    .line 40
    invoke-virtual {p0, p1}, LJ4/a3$d;->r(Z)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :catch_0
    move-exception p0

    .line 45
    const-string p1, "Exception in using media1 API"

    .line 46
    .line 47
    invoke-static {p1, p0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    return-void
.end method

.method public final onSurfaceSizeChanged(II)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, LJ4/n4;

    .line 18
    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    :goto_0
    return-void

    .line 22
    :cond_1
    new-instance p0, LJ4/J2;

    .line 23
    .line 24
    invoke-direct {p0, p1, p2}, LJ4/J2;-><init>(II)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, p0}, LJ4/G2;->g(LJ4/G2$e;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public final onTimelineChanged(Lz3/M;I)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, LJ4/n4;

    .line 18
    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget-object v1, v0, LJ4/G2;->s:LJ4/m4;

    .line 23
    .line 24
    invoke-virtual {p0}, LJ4/n4;->g()LJ4/u4;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {v1, p1, p0, p2}, LJ4/m4;->n(Lz3/M;LJ4/u4;I)LJ4/m4;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    iput-object p0, v0, LJ4/G2;->s:LJ4/m4;

    .line 33
    .line 34
    iget-object p0, v0, LJ4/G2;->c:LJ4/G2$c;

    .line 35
    .line 36
    const/4 p2, 0x0

    .line 37
    const/4 v1, 0x1

    .line 38
    invoke-virtual {p0, p2, v1}, LJ4/G2$c;->a(ZZ)V

    .line 39
    .line 40
    .line 41
    :try_start_0
    iget-object p0, v0, LJ4/G2;->h:LJ4/a3;

    .line 42
    .line 43
    iget-object p0, p0, LJ4/a3;->h:LJ4/a3$d;

    .line 44
    .line 45
    invoke-virtual {p0, p1}, LJ4/a3$d;->s(Lz3/M;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :catch_0
    move-exception p0

    .line 50
    const-string p1, "Exception in using media1 API"

    .line 51
    .line 52
    invoke-static {p1, p0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    :goto_0
    return-void
.end method

.method public final onTrackSelectionParametersChanged(Lz3/P;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, LJ4/n4;

    .line 18
    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    :goto_0
    return-void

    .line 22
    :cond_1
    iget-object p0, v0, LJ4/G2;->s:LJ4/m4;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, LJ4/m4;->o(Lz3/P;)LJ4/m4;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iput-object p0, v0, LJ4/G2;->s:LJ4/m4;

    .line 29
    .line 30
    iget-object p0, v0, LJ4/G2;->c:LJ4/G2$c;

    .line 31
    .line 32
    const/4 p1, 0x1

    .line 33
    invoke-virtual {p0, p1, p1}, LJ4/G2$c;->a(ZZ)V

    .line 34
    .line 35
    .line 36
    new-instance p0, LJ3/q;

    .line 37
    .line 38
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0, p0}, LJ4/G2;->g(LJ4/G2$e;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final onTracksChanged(Lz3/Q;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, LJ4/G2$d;->b:Ljava/lang/ref/WeakReference;

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, LJ4/n4;

    .line 18
    .line 19
    if-nez p0, :cond_1

    .line 20
    .line 21
    :goto_0
    return-void

    .line 22
    :cond_1
    iget-object p0, v0, LJ4/G2;->s:LJ4/m4;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, LJ4/m4;->b(Lz3/Q;)LJ4/m4;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    iput-object p0, v0, LJ4/G2;->s:LJ4/m4;

    .line 29
    .line 30
    const/4 p0, 0x0

    .line 31
    iget-object p1, v0, LJ4/G2;->c:LJ4/G2$c;

    .line 32
    .line 33
    const/4 v1, 0x1

    .line 34
    invoke-virtual {p1, v1, p0}, LJ4/G2$c;->a(ZZ)V

    .line 35
    .line 36
    .line 37
    new-instance p0, LJ3/r;

    .line 38
    .line 39
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, p0}, LJ4/G2;->g(LJ4/G2$e;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final onVideoSizeChanged(Lz3/W;)V
    .locals 39

    .line 1
    invoke-virtual/range {p0 .. p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_2

    .line 8
    .line 9
    :cond_0
    invoke-virtual {v0}, LJ4/G2;->B()V

    .line 10
    .line 11
    .line 12
    iget-object v1, v0, LJ4/G2;->s:LJ4/m4;

    .line 13
    .line 14
    iget-object v13, v1, LJ4/m4;->j:Lz3/M;

    .line 15
    .line 16
    invoke-virtual {v13}, Lz3/M;->p()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/4 v3, 0x1

    .line 21
    iget-object v5, v1, LJ4/m4;->c:LJ4/u4;

    .line 22
    .line 23
    if-nez v2, :cond_2

    .line 24
    .line 25
    iget-object v2, v5, LJ4/u4;->a:Lz3/F$d;

    .line 26
    .line 27
    iget v2, v2, Lz3/F$d;->b:I

    .line 28
    .line 29
    invoke-virtual {v13}, Lz3/M;->o()I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    if-ge v2, v4, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v2, 0x0

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    :goto_0
    move v2, v3

    .line 39
    :goto_1
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 40
    .line 41
    .line 42
    new-instance v2, LJ4/m4;

    .line 43
    .line 44
    iget-wide v6, v1, LJ4/m4;->D:J

    .line 45
    .line 46
    iget-wide v8, v1, LJ4/m4;->E:J

    .line 47
    .line 48
    move v4, v3

    .line 49
    iget-object v3, v1, LJ4/m4;->a:Lz3/D;

    .line 50
    .line 51
    move v10, v4

    .line 52
    iget v4, v1, LJ4/m4;->b:I

    .line 53
    .line 54
    move-wide/from16 v33, v6

    .line 55
    .line 56
    iget-object v6, v1, LJ4/m4;->d:Lz3/F$d;

    .line 57
    .line 58
    iget-object v7, v1, LJ4/m4;->e:Lz3/F$d;

    .line 59
    .line 60
    move-wide/from16 v35, v8

    .line 61
    .line 62
    iget v8, v1, LJ4/m4;->f:I

    .line 63
    .line 64
    iget-object v9, v1, LJ4/m4;->g:Lz3/E;

    .line 65
    .line 66
    move v11, v10

    .line 67
    iget v10, v1, LJ4/m4;->h:I

    .line 68
    .line 69
    move v12, v11

    .line 70
    iget-boolean v11, v1, LJ4/m4;->i:Z

    .line 71
    .line 72
    iget v14, v1, LJ4/m4;->k:I

    .line 73
    .line 74
    iget-object v15, v1, LJ4/m4;->m:Lz3/y;

    .line 75
    .line 76
    iget v12, v1, LJ4/m4;->n:F

    .line 77
    .line 78
    move-object/from16 v16, v2

    .line 79
    .line 80
    iget v2, v1, LJ4/m4;->o:F

    .line 81
    .line 82
    move/from16 v17, v2

    .line 83
    .line 84
    iget-object v2, v1, LJ4/m4;->q:Lz3/f;

    .line 85
    .line 86
    move-object/from16 v18, v2

    .line 87
    .line 88
    iget v2, v1, LJ4/m4;->p:I

    .line 89
    .line 90
    move/from16 v19, v2

    .line 91
    .line 92
    iget-object v2, v1, LJ4/m4;->r:LB3/c;

    .line 93
    .line 94
    move-object/from16 v20, v2

    .line 95
    .line 96
    iget-object v2, v1, LJ4/m4;->s:Lz3/o;

    .line 97
    .line 98
    move-object/from16 v21, v2

    .line 99
    .line 100
    iget v2, v1, LJ4/m4;->t:I

    .line 101
    .line 102
    move/from16 v22, v2

    .line 103
    .line 104
    iget-boolean v2, v1, LJ4/m4;->u:Z

    .line 105
    .line 106
    move/from16 v23, v2

    .line 107
    .line 108
    iget-boolean v2, v1, LJ4/m4;->v:Z

    .line 109
    .line 110
    move/from16 v24, v2

    .line 111
    .line 112
    iget v2, v1, LJ4/m4;->w:I

    .line 113
    .line 114
    move/from16 v25, v2

    .line 115
    .line 116
    iget v2, v1, LJ4/m4;->z:I

    .line 117
    .line 118
    move/from16 v26, v2

    .line 119
    .line 120
    iget v2, v1, LJ4/m4;->A:I

    .line 121
    .line 122
    move/from16 v27, v2

    .line 123
    .line 124
    iget-boolean v2, v1, LJ4/m4;->x:Z

    .line 125
    .line 126
    move/from16 v28, v2

    .line 127
    .line 128
    iget-boolean v2, v1, LJ4/m4;->y:Z

    .line 129
    .line 130
    move/from16 v29, v2

    .line 131
    .line 132
    iget-object v2, v1, LJ4/m4;->B:Lz3/y;

    .line 133
    .line 134
    move-object/from16 v31, v2

    .line 135
    .line 136
    move-object/from16 v30, v3

    .line 137
    .line 138
    iget-wide v2, v1, LJ4/m4;->C:J

    .line 139
    .line 140
    move-wide/from16 v37, v2

    .line 141
    .line 142
    iget-object v2, v1, LJ4/m4;->F:Lz3/Q;

    .line 143
    .line 144
    iget-object v1, v1, LJ4/m4;->G:Lz3/P;

    .line 145
    .line 146
    move-object/from16 v3, v30

    .line 147
    .line 148
    move-object/from16 v30, v31

    .line 149
    .line 150
    move-wide/from16 v31, v37

    .line 151
    .line 152
    move-object/from16 v38, v1

    .line 153
    .line 154
    move-object/from16 v37, v2

    .line 155
    .line 156
    move-object/from16 v2, v16

    .line 157
    .line 158
    const/4 v1, 0x1

    .line 159
    move/from16 v16, v12

    .line 160
    .line 161
    move-object/from16 v12, p1

    .line 162
    .line 163
    invoke-direct/range {v2 .. v38}, LJ4/m4;-><init>(Lz3/D;ILJ4/u4;Lz3/F$d;Lz3/F$d;ILz3/E;IZLz3/W;Lz3/M;ILz3/y;FFLz3/f;ILB3/c;Lz3/o;IZZIIIZZLz3/y;JJJLz3/Q;Lz3/P;)V

    .line 164
    .line 165
    .line 166
    iput-object v2, v0, LJ4/G2;->s:LJ4/m4;

    .line 167
    .line 168
    iget-object v2, v0, LJ4/G2;->c:LJ4/G2$c;

    .line 169
    .line 170
    invoke-virtual {v2, v1, v1}, LJ4/G2$c;->a(ZZ)V

    .line 171
    .line 172
    .line 173
    :try_start_0
    iget-object v0, v0, LJ4/G2;->h:LJ4/a3;

    .line 174
    .line 175
    iget-object v0, v0, LJ4/a3;->h:LJ4/a3$d;

    .line 176
    .line 177
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 178
    .line 179
    .line 180
    return-void

    .line 181
    :catch_0
    move-exception v0

    .line 182
    const-string v1, "Exception in using media1 API"

    .line 183
    .line 184
    invoke-static {v1, v0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 185
    .line 186
    .line 187
    :goto_2
    return-void
.end method

.method public final onVolumeChanged(F)V
    .locals 1

    .line 1
    invoke-virtual {p0}, LJ4/G2$d;->i()LJ4/G2;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0}, LJ4/G2;->B()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LJ4/G2;->s:LJ4/m4;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, LJ4/m4;->p(F)LJ4/m4;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, LJ4/G2;->s:LJ4/m4;

    .line 18
    .line 19
    iget-object p1, p0, LJ4/G2;->c:LJ4/G2$c;

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    invoke-virtual {p1, v0, v0}, LJ4/G2$c;->a(ZZ)V

    .line 23
    .line 24
    .line 25
    :try_start_0
    iget-object p0, p0, LJ4/G2;->h:LJ4/a3;

    .line 26
    .line 27
    iget-object p0, p0, LJ4/a3;->h:LJ4/a3$d;

    .line 28
    .line 29
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catch_0
    move-exception p0

    .line 34
    const-string p1, "Exception in using media1 API"

    .line 35
    .line 36
    invoke-static {p1, p0}, LC3/x;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 37
    .line 38
    .line 39
    :goto_0
    return-void
.end method
