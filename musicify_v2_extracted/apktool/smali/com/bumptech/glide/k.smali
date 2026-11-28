.class public Lcom/bumptech/glide/k;
.super Lad/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<TranscodeType:",
        "Ljava/lang/Object;",
        ">",
        "Lad/a<",
        "Lcom/bumptech/glide/k<",
        "TTranscodeType;>;>;"
    }
.end annotation


# instance fields
.field public final W:Landroid/content/Context;

.field public final X:Lcom/bumptech/glide/l;

.field public final Y:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "TTranscodeType;>;"
        }
    .end annotation
.end field

.field public final Z:Lcom/bumptech/glide/e;

.field public a0:Lcom/bumptech/glide/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/bumptech/glide/m<",
            "*-TTranscodeType;>;"
        }
    .end annotation
.end field

.field public b0:Ljava/lang/Object;

.field public c0:Ljava/util/ArrayList;

.field public d0:Lcom/bumptech/glide/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/bumptech/glide/k<",
            "TTranscodeType;>;"
        }
    .end annotation
.end field

.field public e0:Lcom/bumptech/glide/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/bumptech/glide/k<",
            "TTranscodeType;>;"
        }
    .end annotation
.end field

.field public final f0:Z

.field public g0:Z

.field public h0:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lad/h;

    .line 2
    .line 3
    invoke-direct {v0}, Lad/h;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, LKc/l;->b:LKc/l$c;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lad/a;->g(LKc/l;)Lad/a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lad/h;

    .line 13
    .line 14
    sget-object v1, Lcom/bumptech/glide/g;->LOW:Lcom/bumptech/glide/g;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lad/a;->v(Lcom/bumptech/glide/g;)Lad/a;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lad/h;

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-virtual {v0, v1}, Lad/a;->A(Z)Lad/a;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lad/h;

    .line 28
    .line 29
    return-void
.end method

.method public constructor <init>(Lcom/bumptech/glide/c;Lcom/bumptech/glide/l;Ljava/lang/Class;Landroid/content/Context;)V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CheckResult"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/bumptech/glide/c;",
            "Lcom/bumptech/glide/l;",
            "Ljava/lang/Class<",
            "TTranscodeType;>;",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lad/a;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/bumptech/glide/k;->f0:Z

    .line 6
    .line 7
    iput-object p2, p0, Lcom/bumptech/glide/k;->X:Lcom/bumptech/glide/l;

    .line 8
    .line 9
    iput-object p3, p0, Lcom/bumptech/glide/k;->Y:Ljava/lang/Class;

    .line 10
    .line 11
    iput-object p4, p0, Lcom/bumptech/glide/k;->W:Landroid/content/Context;

    .line 12
    .line 13
    iget-object p4, p2, Lcom/bumptech/glide/l;->a:Lcom/bumptech/glide/c;

    .line 14
    .line 15
    iget-object p4, p4, Lcom/bumptech/glide/c;->c:Lcom/bumptech/glide/e;

    .line 16
    .line 17
    iget-object p4, p4, Lcom/bumptech/glide/e;->f:LF/a;

    .line 18
    .line 19
    invoke-virtual {p4, p3}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lcom/bumptech/glide/m;

    .line 24
    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p4}, LF/a;->entrySet()Ljava/util/Set;

    .line 28
    .line 29
    .line 30
    move-result-object p4

    .line 31
    check-cast p4, LF/a$a;

    .line 32
    .line 33
    invoke-virtual {p4}, LF/a$a;->iterator()Ljava/util/Iterator;

    .line 34
    .line 35
    .line 36
    move-result-object p4

    .line 37
    :cond_0
    :goto_0
    invoke-interface {p4}, Ljava/util/Iterator;->hasNext()Z

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    invoke-interface {p4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    check-cast v1, Ljava/util/Map$Entry;

    .line 48
    .line 49
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Ljava/lang/Class;

    .line 54
    .line 55
    invoke-virtual {v2, p3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_0

    .line 60
    .line 61
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    check-cast v0, Lcom/bumptech/glide/m;

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_1
    if-nez v0, :cond_2

    .line 69
    .line 70
    sget-object v0, Lcom/bumptech/glide/e;->k:Lcom/bumptech/glide/b;

    .line 71
    .line 72
    :cond_2
    iput-object v0, p0, Lcom/bumptech/glide/k;->a0:Lcom/bumptech/glide/m;

    .line 73
    .line 74
    iget-object p1, p1, Lcom/bumptech/glide/c;->c:Lcom/bumptech/glide/e;

    .line 75
    .line 76
    iput-object p1, p0, Lcom/bumptech/glide/k;->Z:Lcom/bumptech/glide/e;

    .line 77
    .line 78
    iget-object p1, p2, Lcom/bumptech/glide/l;->j:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 79
    .line 80
    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 85
    .line 86
    .line 87
    move-result p3

    .line 88
    if-eqz p3, :cond_3

    .line 89
    .line 90
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p3

    .line 94
    check-cast p3, Lad/g;

    .line 95
    .line 96
    invoke-virtual {p0, p3}, Lcom/bumptech/glide/k;->I(Lad/g;)Lcom/bumptech/glide/k;

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_3
    monitor-enter p2

    .line 101
    :try_start_0
    iget-object p1, p2, Lcom/bumptech/glide/l;->k:Lad/h;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 102
    .line 103
    monitor-exit p2

    .line 104
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/k;->J(Lad/a;)Lcom/bumptech/glide/k;

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :catchall_0
    move-exception p0

    .line 109
    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 110
    throw p0
.end method


# virtual methods
.method public I(Lad/g;)Lcom/bumptech/glide/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lad/g<",
            "TTranscodeType;>;)",
            "Lcom/bumptech/glide/k<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/bumptech/glide/k;->M()Lcom/bumptech/glide/k;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/k;->I(Lad/g;)Lcom/bumptech/glide/k;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    if-eqz p1, :cond_2

    .line 15
    .line 16
    iget-object v0, p0, Lcom/bumptech/glide/k;->c0:Ljava/util/ArrayList;

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    new-instance v0, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v0, p0, Lcom/bumptech/glide/k;->c0:Ljava/util/ArrayList;

    .line 26
    .line 27
    :cond_1
    iget-object v0, p0, Lcom/bumptech/glide/k;->c0:Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    :cond_2
    invoke-virtual {p0}, Lad/a;->x()V

    .line 33
    .line 34
    .line 35
    return-object p0
.end method

.method public J(Lad/a;)Lcom/bumptech/glide/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lad/a<",
            "*>;)",
            "Lcom/bumptech/glide/k<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, LP0/o;->g(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Lad/a;->a(Lad/a;)Lad/a;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    check-cast p0, Lcom/bumptech/glide/k;

    .line 9
    .line 10
    return-object p0
.end method

.method public final K(Ljava/lang/Object;Lbd/i;Lad/f;Lad/e;Lcom/bumptech/glide/m;Lcom/bumptech/glide/g;IILad/a;Ljava/util/concurrent/Executor;)Lad/d;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v4, p1

    .line 4
    .line 5
    move-object/from16 v7, p9

    .line 6
    .line 7
    iget-object v1, v0, Lcom/bumptech/glide/k;->e0:Lcom/bumptech/glide/k;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    new-instance v1, Lad/b;

    .line 12
    .line 13
    move-object/from16 v2, p4

    .line 14
    .line 15
    invoke-direct {v1, v4, v2}, Lad/b;-><init>(Ljava/lang/Object;Lad/e;)V

    .line 16
    .line 17
    .line 18
    move-object v14, v1

    .line 19
    move-object/from16 v17, v14

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object/from16 v2, p4

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    move-object/from16 v17, v1

    .line 26
    .line 27
    move-object v14, v2

    .line 28
    :goto_0
    iget-object v1, v0, Lcom/bumptech/glide/k;->d0:Lcom/bumptech/glide/k;

    .line 29
    .line 30
    if-eqz v1, :cond_9

    .line 31
    .line 32
    iget-boolean v2, v0, Lcom/bumptech/glide/k;->h0:Z

    .line 33
    .line 34
    if-nez v2, :cond_8

    .line 35
    .line 36
    iget-object v2, v1, Lcom/bumptech/glide/k;->a0:Lcom/bumptech/glide/m;

    .line 37
    .line 38
    iget-boolean v3, v1, Lcom/bumptech/glide/k;->f0:Z

    .line 39
    .line 40
    if-eqz v3, :cond_1

    .line 41
    .line 42
    move-object/from16 v18, p5

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_1
    move-object/from16 v18, v2

    .line 46
    .line 47
    :goto_1
    iget v1, v1, Lad/a;->a:I

    .line 48
    .line 49
    const/16 v2, 0x8

    .line 50
    .line 51
    invoke-static {v1, v2}, Lad/a;->m(II)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    const/4 v2, 0x1

    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    iget-object v1, v0, Lcom/bumptech/glide/k;->d0:Lcom/bumptech/glide/k;

    .line 59
    .line 60
    iget-object v1, v1, Lad/a;->c:Lcom/bumptech/glide/g;

    .line 61
    .line 62
    :goto_2
    move-object/from16 v19, v1

    .line 63
    .line 64
    goto :goto_4

    .line 65
    :cond_2
    sget-object v1, Lcom/bumptech/glide/k$a;->b:[I

    .line 66
    .line 67
    invoke-virtual/range {p6 .. p6}, Ljava/lang/Enum;->ordinal()I

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    aget v1, v1, v3

    .line 72
    .line 73
    if-eq v1, v2, :cond_6

    .line 74
    .line 75
    const/4 v3, 0x2

    .line 76
    if-eq v1, v3, :cond_5

    .line 77
    .line 78
    const/4 v3, 0x3

    .line 79
    if-eq v1, v3, :cond_4

    .line 80
    .line 81
    const/4 v3, 0x4

    .line 82
    if-ne v1, v3, :cond_3

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_3
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 86
    .line 87
    new-instance v2, Ljava/lang/StringBuilder;

    .line 88
    .line 89
    const-string v3, "unknown priority: "

    .line 90
    .line 91
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    iget-object v0, v0, Lad/a;->c:Lcom/bumptech/glide/g;

    .line 95
    .line 96
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    throw v1

    .line 107
    :cond_4
    :goto_3
    sget-object v1, Lcom/bumptech/glide/g;->IMMEDIATE:Lcom/bumptech/glide/g;

    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_5
    sget-object v1, Lcom/bumptech/glide/g;->HIGH:Lcom/bumptech/glide/g;

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_6
    sget-object v1, Lcom/bumptech/glide/g;->NORMAL:Lcom/bumptech/glide/g;

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :goto_4
    iget-object v1, v0, Lcom/bumptech/glide/k;->d0:Lcom/bumptech/glide/k;

    .line 117
    .line 118
    iget v3, v1, Lad/a;->h:I

    .line 119
    .line 120
    iget v1, v1, Lad/a;->g:I

    .line 121
    .line 122
    invoke-static/range {p7 .. p8}, Led/l;->i(II)Z

    .line 123
    .line 124
    .line 125
    move-result v5

    .line 126
    if-eqz v5, :cond_7

    .line 127
    .line 128
    iget-object v5, v0, Lcom/bumptech/glide/k;->d0:Lcom/bumptech/glide/k;

    .line 129
    .line 130
    iget v6, v5, Lad/a;->h:I

    .line 131
    .line 132
    iget v5, v5, Lad/a;->g:I

    .line 133
    .line 134
    invoke-static {v6, v5}, Led/l;->i(II)Z

    .line 135
    .line 136
    .line 137
    move-result v5

    .line 138
    if-nez v5, :cond_7

    .line 139
    .line 140
    iget v3, v7, Lad/a;->h:I

    .line 141
    .line 142
    iget v1, v7, Lad/a;->g:I

    .line 143
    .line 144
    :cond_7
    move/from16 v20, v1

    .line 145
    .line 146
    move/from16 v21, v3

    .line 147
    .line 148
    new-instance v5, Lad/j;

    .line 149
    .line 150
    invoke-direct {v5, v4, v14}, Lad/j;-><init>(Ljava/lang/Object;Lad/e;)V

    .line 151
    .line 152
    .line 153
    move-object v14, v5

    .line 154
    iget-object v5, v0, Lcom/bumptech/glide/k;->b0:Ljava/lang/Object;

    .line 155
    .line 156
    iget-object v13, v0, Lcom/bumptech/glide/k;->c0:Ljava/util/ArrayList;

    .line 157
    .line 158
    iget-object v3, v0, Lcom/bumptech/glide/k;->Z:Lcom/bumptech/glide/e;

    .line 159
    .line 160
    iget-object v15, v3, Lcom/bumptech/glide/e;->g:LKc/m;

    .line 161
    .line 162
    invoke-virtual/range {p5 .. p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 163
    .line 164
    .line 165
    new-instance v1, Lad/i;

    .line 166
    .line 167
    move v6, v2

    .line 168
    iget-object v2, v0, Lcom/bumptech/glide/k;->W:Landroid/content/Context;

    .line 169
    .line 170
    move v8, v6

    .line 171
    iget-object v6, v0, Lcom/bumptech/glide/k;->Y:Ljava/lang/Class;

    .line 172
    .line 173
    move-object/from16 v11, p2

    .line 174
    .line 175
    move-object/from16 v12, p3

    .line 176
    .line 177
    move-object/from16 v10, p6

    .line 178
    .line 179
    move/from16 v8, p7

    .line 180
    .line 181
    move/from16 v9, p8

    .line 182
    .line 183
    move-object/from16 v16, p10

    .line 184
    .line 185
    invoke-direct/range {v1 .. v16}, Lad/i;-><init>(Landroid/content/Context;Lcom/bumptech/glide/e;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Class;Lad/a;IILcom/bumptech/glide/g;Lbd/i;Lad/f;Ljava/util/ArrayList;Lad/e;LKc/m;Ljava/util/concurrent/Executor;)V

    .line 186
    .line 187
    .line 188
    move-object v12, v1

    .line 189
    const/4 v6, 0x1

    .line 190
    iput-boolean v6, v0, Lcom/bumptech/glide/k;->h0:Z

    .line 191
    .line 192
    iget-object v1, v0, Lcom/bumptech/glide/k;->d0:Lcom/bumptech/glide/k;

    .line 193
    .line 194
    move-object v10, v1

    .line 195
    move-object/from16 v2, p1

    .line 196
    .line 197
    move-object/from16 v3, p2

    .line 198
    .line 199
    move-object/from16 v4, p3

    .line 200
    .line 201
    move-object/from16 v11, p10

    .line 202
    .line 203
    move-object v5, v14

    .line 204
    move-object/from16 v6, v18

    .line 205
    .line 206
    move-object/from16 v7, v19

    .line 207
    .line 208
    move/from16 v9, v20

    .line 209
    .line 210
    move/from16 v8, v21

    .line 211
    .line 212
    invoke-virtual/range {v1 .. v11}, Lcom/bumptech/glide/k;->K(Ljava/lang/Object;Lbd/i;Lad/f;Lad/e;Lcom/bumptech/glide/m;Lcom/bumptech/glide/g;IILad/a;Ljava/util/concurrent/Executor;)Lad/d;

    .line 213
    .line 214
    .line 215
    move-result-object v1

    .line 216
    const/4 v2, 0x0

    .line 217
    iput-boolean v2, v0, Lcom/bumptech/glide/k;->h0:Z

    .line 218
    .line 219
    iput-object v12, v14, Lad/j;->c:Lad/i;

    .line 220
    .line 221
    iput-object v1, v14, Lad/j;->d:Lad/d;

    .line 222
    .line 223
    move-object/from16 v7, p9

    .line 224
    .line 225
    goto :goto_5

    .line 226
    :cond_8
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 227
    .line 228
    const-string v1, "You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()"

    .line 229
    .line 230
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    throw v0

    .line 234
    :cond_9
    iget-object v5, v0, Lcom/bumptech/glide/k;->b0:Ljava/lang/Object;

    .line 235
    .line 236
    iget-object v13, v0, Lcom/bumptech/glide/k;->c0:Ljava/util/ArrayList;

    .line 237
    .line 238
    iget-object v3, v0, Lcom/bumptech/glide/k;->Z:Lcom/bumptech/glide/e;

    .line 239
    .line 240
    iget-object v15, v3, Lcom/bumptech/glide/e;->g:LKc/m;

    .line 241
    .line 242
    invoke-virtual/range {p5 .. p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 243
    .line 244
    .line 245
    new-instance v1, Lad/i;

    .line 246
    .line 247
    iget-object v2, v0, Lcom/bumptech/glide/k;->W:Landroid/content/Context;

    .line 248
    .line 249
    iget-object v6, v0, Lcom/bumptech/glide/k;->Y:Ljava/lang/Class;

    .line 250
    .line 251
    move-object/from16 v4, p1

    .line 252
    .line 253
    move-object/from16 v11, p2

    .line 254
    .line 255
    move-object/from16 v12, p3

    .line 256
    .line 257
    move-object/from16 v10, p6

    .line 258
    .line 259
    move/from16 v8, p7

    .line 260
    .line 261
    move/from16 v9, p8

    .line 262
    .line 263
    move-object/from16 v7, p9

    .line 264
    .line 265
    move-object/from16 v16, p10

    .line 266
    .line 267
    invoke-direct/range {v1 .. v16}, Lad/i;-><init>(Landroid/content/Context;Lcom/bumptech/glide/e;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Class;Lad/a;IILcom/bumptech/glide/g;Lbd/i;Lad/f;Ljava/util/ArrayList;Lad/e;LKc/m;Ljava/util/concurrent/Executor;)V

    .line 268
    .line 269
    .line 270
    move-object v14, v1

    .line 271
    :goto_5
    if-nez v17, :cond_a

    .line 272
    .line 273
    return-object v14

    .line 274
    :cond_a
    iget-object v1, v0, Lcom/bumptech/glide/k;->e0:Lcom/bumptech/glide/k;

    .line 275
    .line 276
    iget v2, v1, Lad/a;->h:I

    .line 277
    .line 278
    iget v1, v1, Lad/a;->g:I

    .line 279
    .line 280
    invoke-static/range {p7 .. p8}, Led/l;->i(II)Z

    .line 281
    .line 282
    .line 283
    move-result v3

    .line 284
    if-eqz v3, :cond_b

    .line 285
    .line 286
    iget-object v3, v0, Lcom/bumptech/glide/k;->e0:Lcom/bumptech/glide/k;

    .line 287
    .line 288
    iget v4, v3, Lad/a;->h:I

    .line 289
    .line 290
    iget v3, v3, Lad/a;->g:I

    .line 291
    .line 292
    invoke-static {v4, v3}, Led/l;->i(II)Z

    .line 293
    .line 294
    .line 295
    move-result v3

    .line 296
    if-nez v3, :cond_b

    .line 297
    .line 298
    iget v2, v7, Lad/a;->h:I

    .line 299
    .line 300
    iget v1, v7, Lad/a;->g:I

    .line 301
    .line 302
    :cond_b
    move v8, v1

    .line 303
    move v7, v2

    .line 304
    iget-object v0, v0, Lcom/bumptech/glide/k;->e0:Lcom/bumptech/glide/k;

    .line 305
    .line 306
    iget-object v5, v0, Lcom/bumptech/glide/k;->a0:Lcom/bumptech/glide/m;

    .line 307
    .line 308
    iget-object v6, v0, Lad/a;->c:Lcom/bumptech/glide/g;

    .line 309
    .line 310
    move-object v9, v0

    .line 311
    move-object/from16 v1, p1

    .line 312
    .line 313
    move-object/from16 v2, p2

    .line 314
    .line 315
    move-object/from16 v3, p3

    .line 316
    .line 317
    move-object/from16 v10, p10

    .line 318
    .line 319
    move-object/from16 v4, v17

    .line 320
    .line 321
    invoke-virtual/range {v0 .. v10}, Lcom/bumptech/glide/k;->K(Ljava/lang/Object;Lbd/i;Lad/f;Lad/e;Lcom/bumptech/glide/m;Lcom/bumptech/glide/g;IILad/a;Ljava/util/concurrent/Executor;)Lad/d;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    iput-object v14, v4, Lad/b;->c:Lad/d;

    .line 326
    .line 327
    iput-object v0, v4, Lad/b;->d:Lad/d;

    .line 328
    .line 329
    return-object v4
.end method

.method public M()Lcom/bumptech/glide/k;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/bumptech/glide/k<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-super {p0}, Lad/a;->e()Lad/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Lcom/bumptech/glide/k;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/bumptech/glide/k;->a0:Lcom/bumptech/glide/m;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/bumptech/glide/m;->a()Lcom/bumptech/glide/m;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/bumptech/glide/k;->a0:Lcom/bumptech/glide/m;

    .line 14
    .line 15
    iget-object v0, p0, Lcom/bumptech/glide/k;->c0:Ljava/util/ArrayList;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    .line 21
    iget-object v1, p0, Lcom/bumptech/glide/k;->c0:Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 24
    .line 25
    .line 26
    iput-object v0, p0, Lcom/bumptech/glide/k;->c0:Ljava/util/ArrayList;

    .line 27
    .line 28
    :cond_0
    iget-object v0, p0, Lcom/bumptech/glide/k;->d0:Lcom/bumptech/glide/k;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/bumptech/glide/k;->M()Lcom/bumptech/glide/k;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, p0, Lcom/bumptech/glide/k;->d0:Lcom/bumptech/glide/k;

    .line 37
    .line 38
    :cond_1
    iget-object v0, p0, Lcom/bumptech/glide/k;->e0:Lcom/bumptech/glide/k;

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/bumptech/glide/k;->M()Lcom/bumptech/glide/k;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lcom/bumptech/glide/k;->e0:Lcom/bumptech/glide/k;

    .line 47
    .line 48
    :cond_2
    return-object p0
.end method

.method public N(Lcom/bumptech/glide/k;)Lcom/bumptech/glide/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/bumptech/glide/k<",
            "TTranscodeType;>;)",
            "Lcom/bumptech/glide/k<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/bumptech/glide/k;->M()Lcom/bumptech/glide/k;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/k;->N(Lcom/bumptech/glide/k;)Lcom/bumptech/glide/k;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iput-object p1, p0, Lcom/bumptech/glide/k;->e0:Lcom/bumptech/glide/k;

    .line 15
    .line 16
    invoke-virtual {p0}, Lad/a;->x()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public final O(Landroid/widget/ImageView;)V
    .locals 3

    .line 1
    invoke-static {}, Led/l;->a()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, LP0/o;->g(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget v0, p0, Lad/a;->a:I

    .line 8
    .line 9
    const/16 v1, 0x800

    .line 10
    .line 11
    invoke-static {v0, v1}, Lad/a;->m(II)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-boolean v0, p0, Lad/a;->l:Z

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/widget/ImageView;->getScaleType()Landroid/widget/ImageView$ScaleType;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    sget-object v0, Lcom/bumptech/glide/k$a;->a:[I

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/widget/ImageView;->getScaleType()Landroid/widget/ImageView$ScaleType;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    aget v0, v0, v1

    .line 38
    .line 39
    packed-switch v0, :pswitch_data_0

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :pswitch_0
    invoke-virtual {p0}, Lcom/bumptech/glide/k;->e()Lad/a;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0}, Lad/a;->q()Lad/a;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    goto :goto_1

    .line 52
    :pswitch_1
    invoke-virtual {p0}, Lcom/bumptech/glide/k;->e()Lad/a;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0}, Lad/a;->r()Lad/a;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    goto :goto_1

    .line 61
    :pswitch_2
    invoke-virtual {p0}, Lcom/bumptech/glide/k;->e()Lad/a;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0}, Lad/a;->q()Lad/a;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    goto :goto_1

    .line 70
    :pswitch_3
    invoke-virtual {p0}, Lcom/bumptech/glide/k;->e()Lad/a;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {v0}, Lad/a;->p()Lad/a;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    goto :goto_1

    .line 79
    :cond_0
    :goto_0
    move-object v0, p0

    .line 80
    :goto_1
    iget-object v1, p0, Lcom/bumptech/glide/k;->Z:Lcom/bumptech/glide/e;

    .line 81
    .line 82
    iget-object v1, v1, Lcom/bumptech/glide/e;->c:LE1/s;

    .line 83
    .line 84
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    const-class v1, Landroid/graphics/Bitmap;

    .line 88
    .line 89
    iget-object v2, p0, Lcom/bumptech/glide/k;->Y:Ljava/lang/Class;

    .line 90
    .line 91
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-eqz v1, :cond_1

    .line 96
    .line 97
    new-instance v1, Lbd/b;

    .line 98
    .line 99
    invoke-direct {v1, p1}, Lbd/k;-><init>(Landroid/widget/ImageView;)V

    .line 100
    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_1
    const-class v1, Landroid/graphics/drawable/Drawable;

    .line 104
    .line 105
    invoke-virtual {v1, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 106
    .line 107
    .line 108
    move-result v1

    .line 109
    if-eqz v1, :cond_2

    .line 110
    .line 111
    new-instance v1, Lbd/e;

    .line 112
    .line 113
    invoke-direct {v1, p1}, Lbd/k;-><init>(Landroid/widget/ImageView;)V

    .line 114
    .line 115
    .line 116
    :goto_2
    sget-object p1, Led/e;->a:Led/e$a;

    .line 117
    .line 118
    const/4 v2, 0x0

    .line 119
    invoke-virtual {p0, v1, v2, v0, p1}, Lcom/bumptech/glide/k;->P(Lbd/i;Lad/f;Lad/a;Ljava/util/concurrent/Executor;)V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 124
    .line 125
    new-instance p1, Ljava/lang/StringBuilder;

    .line 126
    .line 127
    const-string v0, "Unhandled class: "

    .line 128
    .line 129
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 133
    .line 134
    .line 135
    const-string v0, ", try .as*(Class).transcode(ResourceTranscoder)"

    .line 136
    .line 137
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    throw p0

    .line 148
    nop

    .line 149
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final P(Lbd/i;Lad/f;Lad/a;Ljava/util/concurrent/Executor;)V
    .locals 11

    .line 1
    invoke-static {p1}, LP0/o;->g(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-boolean v1, p0, Lcom/bumptech/glide/k;->g0:Z

    .line 5
    .line 6
    if-eqz v1, :cond_4

    .line 7
    .line 8
    new-instance v1, Ljava/lang/Object;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    iget-object v5, p0, Lcom/bumptech/glide/k;->a0:Lcom/bumptech/glide/m;

    .line 14
    .line 15
    iget-object v6, p3, Lad/a;->c:Lcom/bumptech/glide/g;

    .line 16
    .line 17
    iget v7, p3, Lad/a;->h:I

    .line 18
    .line 19
    iget v8, p3, Lad/a;->g:I

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    move-object v0, p0

    .line 23
    move-object v2, p1

    .line 24
    move-object v3, p2

    .line 25
    move-object v9, p3

    .line 26
    move-object v10, p4

    .line 27
    invoke-virtual/range {v0 .. v10}, Lcom/bumptech/glide/k;->K(Ljava/lang/Object;Lbd/i;Lad/f;Lad/e;Lcom/bumptech/glide/m;Lcom/bumptech/glide/g;IILad/a;Ljava/util/concurrent/Executor;)Lad/d;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-interface {p1}, Lbd/i;->getRequest()Lad/d;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-interface {v1, v3}, Lad/d;->g(Lad/d;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_2

    .line 40
    .line 41
    iget-boolean v4, p3, Lad/a;->f:Z

    .line 42
    .line 43
    if-nez v4, :cond_0

    .line 44
    .line 45
    invoke-interface {v3}, Lad/d;->a()Z

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    if-eqz v4, :cond_0

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const-string v0, "Argument must not be null"

    .line 53
    .line 54
    invoke-static {v3, v0}, LP0/o;->h(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-interface {v3}, Lad/d;->isRunning()Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_1

    .line 62
    .line 63
    invoke-interface {v3}, Lad/d;->j()V

    .line 64
    .line 65
    .line 66
    :cond_1
    return-void

    .line 67
    :cond_2
    :goto_0
    iget-object v3, p0, Lcom/bumptech/glide/k;->X:Lcom/bumptech/glide/l;

    .line 68
    .line 69
    invoke-virtual {v3, p1}, Lcom/bumptech/glide/l;->n(Lbd/i;)V

    .line 70
    .line 71
    .line 72
    invoke-interface {p1, v1}, Lbd/i;->b(Lad/d;)V

    .line 73
    .line 74
    .line 75
    iget-object v3, p0, Lcom/bumptech/glide/k;->X:Lcom/bumptech/glide/l;

    .line 76
    .line 77
    monitor-enter v3

    .line 78
    :try_start_0
    iget-object v0, v3, Lcom/bumptech/glide/l;->f:LXc/n;

    .line 79
    .line 80
    iget-object v0, v0, LXc/n;->a:Ljava/util/Set;

    .line 81
    .line 82
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    iget-object v0, v3, Lcom/bumptech/glide/l;->d:LXc/k;

    .line 86
    .line 87
    iget-object v2, v0, LXc/k;->a:Ljava/util/Set;

    .line 88
    .line 89
    invoke-interface {v2, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    iget-boolean v2, v0, LXc/k;->c:Z

    .line 93
    .line 94
    if-nez v2, :cond_3

    .line 95
    .line 96
    invoke-interface {v1}, Lad/d;->j()V

    .line 97
    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_3
    invoke-interface {v1}, Lad/d;->clear()V

    .line 101
    .line 102
    .line 103
    const-string v2, "RequestTracker"

    .line 104
    .line 105
    const/4 v4, 0x2

    .line 106
    invoke-static {v2, v4}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 107
    .line 108
    .line 109
    iget-object v0, v0, LXc/k;->b:Ljava/util/HashSet;

    .line 110
    .line 111
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 112
    .line 113
    .line 114
    :goto_1
    monitor-exit v3

    .line 115
    return-void

    .line 116
    :catchall_0
    move-exception v0

    .line 117
    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 118
    throw v0

    .line 119
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 120
    .line 121
    const-string v1, "You must call #load() before calling #into()"

    .line 122
    .line 123
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    throw v0
.end method

.method public Q(Lcom/apple/android/music/player/fragment/I0;)Lcom/bumptech/glide/k;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/bumptech/glide/k;->M()Lcom/bumptech/glide/k;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/k;->Q(Lcom/apple/android/music/player/fragment/I0;)Lcom/bumptech/glide/k;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Lcom/bumptech/glide/k;->c0:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/k;->I(Lad/g;)Lcom/bumptech/glide/k;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public R(Ljava/lang/Integer;)Lcom/bumptech/glide/k;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Integer;",
            ")",
            "Lcom/bumptech/glide/k<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/k;->U(Ljava/lang/Object;)Lcom/bumptech/glide/k;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget-object p0, p0, Lcom/bumptech/glide/k;->W:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {p1, v0}, Lad/a;->B(Landroid/content/res/Resources$Theme;)Lad/a;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Lcom/bumptech/glide/k;

    .line 16
    .line 17
    sget-object v0, Ldd/b;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sget-object v1, Ldd/b;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, LIc/f;

    .line 30
    .line 31
    if-nez v2, :cond_2

    .line 32
    .line 33
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    const/4 v4, 0x0

    .line 42
    invoke-virtual {v2, v3, v4}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    .line 43
    .line 44
    .line 45
    move-result-object v2
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 46
    goto :goto_0

    .line 47
    :catch_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    const/4 v2, 0x0

    .line 51
    :goto_0
    if-eqz v2, :cond_0

    .line 52
    .line 53
    iget v2, v2, Landroid/content/pm/PackageInfo;->versionCode:I

    .line 54
    .line 55
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    goto :goto_1

    .line 60
    :cond_0
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {v2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    :goto_1
    new-instance v3, Ldd/d;

    .line 69
    .line 70
    invoke-direct {v3, v2}, Ldd/d;-><init>(Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, v0, v3}, Ljava/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, LIc/f;

    .line 78
    .line 79
    if-nez v0, :cond_1

    .line 80
    .line 81
    move-object v2, v3

    .line 82
    goto :goto_2

    .line 83
    :cond_1
    move-object v2, v0

    .line 84
    :cond_2
    :goto_2
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    iget p0, p0, Landroid/content/res/Configuration;->uiMode:I

    .line 93
    .line 94
    and-int/lit8 p0, p0, 0x30

    .line 95
    .line 96
    new-instance v0, Ldd/a;

    .line 97
    .line 98
    invoke-direct {v0, p0, v2}, Ldd/a;-><init>(ILIc/f;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {p1, v0}, Lad/a;->z(LIc/f;)Lad/a;

    .line 102
    .line 103
    .line 104
    move-result-object p0

    .line 105
    check-cast p0, Lcom/bumptech/glide/k;

    .line 106
    .line 107
    return-object p0
.end method

.method public S(Ljava/lang/Object;)Lcom/bumptech/glide/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lcom/bumptech/glide/k<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/k;->U(Ljava/lang/Object;)Lcom/bumptech/glide/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public T(Ljava/lang/String;)Lcom/bumptech/glide/k;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/bumptech/glide/k<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/k;->U(Ljava/lang/Object;)Lcom/bumptech/glide/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final U(Ljava/lang/Object;)Lcom/bumptech/glide/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lcom/bumptech/glide/k<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/bumptech/glide/k;->M()Lcom/bumptech/glide/k;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/k;->U(Ljava/lang/Object;)Lcom/bumptech/glide/k;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iput-object p1, p0, Lcom/bumptech/glide/k;->b0:Ljava/lang/Object;

    .line 15
    .line 16
    const/4 p1, 0x1

    .line 17
    iput-boolean p1, p0, Lcom/bumptech/glide/k;->g0:Z

    .line 18
    .line 19
    invoke-virtual {p0}, Lad/a;->x()V

    .line 20
    .line 21
    .line 22
    return-object p0
.end method

.method public V(Lcom/bumptech/glide/k;)Lcom/bumptech/glide/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/bumptech/glide/k<",
            "TTranscodeType;>;)",
            "Lcom/bumptech/glide/k<",
            "TTranscodeType;>;"
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lad/a;->Q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/bumptech/glide/k;->M()Lcom/bumptech/glide/k;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/k;->V(Lcom/bumptech/glide/k;)Lcom/bumptech/glide/k;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    iput-object p1, p0, Lcom/bumptech/glide/k;->d0:Lcom/bumptech/glide/k;

    .line 15
    .line 16
    invoke-virtual {p0}, Lad/a;->x()V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method public bridge synthetic a(Lad/a;)Lad/a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/bumptech/glide/k;->J(Lad/a;)Lcom/bumptech/glide/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/bumptech/glide/k;->M()Lcom/bumptech/glide/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic e()Lad/a;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/bumptech/glide/k;->M()Lcom/bumptech/glide/k;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/bumptech/glide/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/bumptech/glide/k;

    .line 6
    .line 7
    invoke-super {p0, p1}, Lad/a;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p1, Lcom/bumptech/glide/k;->Y:Ljava/lang/Class;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/bumptech/glide/k;->Y:Ljava/lang/Class;

    .line 16
    .line 17
    invoke-static {v1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lcom/bumptech/glide/k;->a0:Lcom/bumptech/glide/m;

    .line 24
    .line 25
    iget-object v1, p1, Lcom/bumptech/glide/k;->a0:Lcom/bumptech/glide/m;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/m;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    iget-object v0, p0, Lcom/bumptech/glide/k;->b0:Ljava/lang/Object;

    .line 34
    .line 35
    iget-object v1, p1, Lcom/bumptech/glide/k;->b0:Ljava/lang/Object;

    .line 36
    .line 37
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    iget-object v0, p0, Lcom/bumptech/glide/k;->c0:Ljava/util/ArrayList;

    .line 44
    .line 45
    iget-object v1, p1, Lcom/bumptech/glide/k;->c0:Ljava/util/ArrayList;

    .line 46
    .line 47
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_0

    .line 52
    .line 53
    iget-object v0, p0, Lcom/bumptech/glide/k;->d0:Lcom/bumptech/glide/k;

    .line 54
    .line 55
    iget-object v1, p1, Lcom/bumptech/glide/k;->d0:Lcom/bumptech/glide/k;

    .line 56
    .line 57
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_0

    .line 62
    .line 63
    iget-object v0, p0, Lcom/bumptech/glide/k;->e0:Lcom/bumptech/glide/k;

    .line 64
    .line 65
    iget-object v1, p1, Lcom/bumptech/glide/k;->e0:Lcom/bumptech/glide/k;

    .line 66
    .line 67
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_0

    .line 72
    .line 73
    iget-boolean v0, p0, Lcom/bumptech/glide/k;->f0:Z

    .line 74
    .line 75
    iget-boolean v1, p1, Lcom/bumptech/glide/k;->f0:Z

    .line 76
    .line 77
    if-ne v0, v1, :cond_0

    .line 78
    .line 79
    iget-boolean p0, p0, Lcom/bumptech/glide/k;->g0:Z

    .line 80
    .line 81
    iget-boolean p1, p1, Lcom/bumptech/glide/k;->g0:Z

    .line 82
    .line 83
    if-ne p0, p1, :cond_0

    .line 84
    .line 85
    const/4 p0, 0x1

    .line 86
    return p0

    .line 87
    :cond_0
    const/4 p0, 0x0

    .line 88
    return p0
.end method

.method public final hashCode()I
    .locals 2

    .line 1
    invoke-super {p0}, Lad/a;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/bumptech/glide/k;->Y:Ljava/lang/Class;

    .line 6
    .line 7
    invoke-static {v0, v1}, Led/l;->h(ILjava/lang/Object;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Lcom/bumptech/glide/k;->a0:Lcom/bumptech/glide/m;

    .line 12
    .line 13
    invoke-static {v0, v1}, Led/l;->h(ILjava/lang/Object;)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    iget-object v1, p0, Lcom/bumptech/glide/k;->b0:Ljava/lang/Object;

    .line 18
    .line 19
    invoke-static {v0, v1}, Led/l;->h(ILjava/lang/Object;)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget-object v1, p0, Lcom/bumptech/glide/k;->c0:Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-static {v0, v1}, Led/l;->h(ILjava/lang/Object;)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    iget-object v1, p0, Lcom/bumptech/glide/k;->d0:Lcom/bumptech/glide/k;

    .line 30
    .line 31
    invoke-static {v0, v1}, Led/l;->h(ILjava/lang/Object;)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iget-object v1, p0, Lcom/bumptech/glide/k;->e0:Lcom/bumptech/glide/k;

    .line 36
    .line 37
    invoke-static {v0, v1}, Led/l;->h(ILjava/lang/Object;)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    const/4 v1, 0x0

    .line 42
    invoke-static {v0, v1}, Led/l;->h(ILjava/lang/Object;)I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    iget-boolean v1, p0, Lcom/bumptech/glide/k;->f0:Z

    .line 47
    .line 48
    invoke-static {v1, v0}, Led/l;->g(II)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    iget-boolean p0, p0, Lcom/bumptech/glide/k;->g0:Z

    .line 53
    .line 54
    invoke-static {p0, v0}, Led/l;->g(II)I

    .line 55
    .line 56
    .line 57
    move-result p0

    .line 58
    return p0
.end method
