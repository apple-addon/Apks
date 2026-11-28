.class public final Lod/p;
.super Lcom/fasterxml/jackson/core/l;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# static fields
.field public static final f:Lqd/a;

.field private static final serialVersionUID:J = 0x2L


# instance fields
.field public final a:Lod/o;

.field public final b:Lod/u;

.field public final c:Lxd/i;

.field public final d:Lxd/f;

.field public final e:Lod/e;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    const-class v0, Lod/j;

    .line 2
    .line 3
    invoke-static {v0}, LAd/k;->J1(Ljava/lang/Class;)LAd/k;

    .line 4
    .line 5
    .line 6
    new-instance v3, Lud/s;

    .line 7
    .line 8
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v0, LBd/j;

    .line 12
    .line 13
    const/16 v1, 0x30

    .line 14
    .line 15
    invoke-direct {v0, v1, v1}, LBd/j;-><init>(II)V

    .line 16
    .line 17
    .line 18
    iput-object v0, v3, Lud/s;->a:LBd/j;

    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    iput-boolean v0, v3, Lud/s;->b:Z

    .line 22
    .line 23
    new-instance v1, Lqd/a;

    .line 24
    .line 25
    sget-object v4, LAd/n;->c:LAd/n;

    .line 26
    .line 27
    sget-object v5, LBd/r;->x:LBd/r;

    .line 28
    .line 29
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    sget-object v7, Lcom/fasterxml/jackson/core/b;->b:Lcom/fasterxml/jackson/core/a;

    .line 34
    .line 35
    const/4 v2, 0x0

    .line 36
    invoke-direct/range {v1 .. v7}, Lqd/a;-><init>(Lud/o;Lud/s;LAd/n;Ljava/text/DateFormat;Ljava/util/Locale;Lcom/fasterxml/jackson/core/a;)V

    .line 37
    .line 38
    .line 39
    sput-object v1, Lod/p;->f:Lqd/a;

    .line 40
    .line 41
    return-void
.end method

.method public constructor <init>()V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    .line 7
    new-instance v2, Ljava/util/concurrent/ConcurrentHashMap;

    .line 8
    .line 9
    const v3, 0x3f19999a    # 0.6f

    .line 10
    .line 11
    .line 12
    const/4 v4, 0x2

    .line 13
    const/16 v5, 0x40

    .line 14
    .line 15
    invoke-direct {v2, v5, v3, v4}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(IFI)V

    .line 16
    .line 17
    .line 18
    new-instance v2, Lod/o;

    .line 19
    .line 20
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 24
    .line 25
    .line 26
    new-instance v3, Ljava/util/concurrent/atomic/AtomicReference;

    .line 27
    .line 28
    new-instance v4, Lg1/c;

    .line 29
    .line 30
    invoke-direct {v4, v1}, Lg1/c;-><init>(I)V

    .line 31
    .line 32
    .line 33
    invoke-direct {v3, v4}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 37
    .line 38
    .line 39
    new-instance v3, Ljava/util/concurrent/atomic/AtomicReference;

    .line 40
    .line 41
    new-instance v4, LNj/u0;

    .line 42
    .line 43
    invoke-direct {v4, v1}, LNj/u0;-><init>(I)V

    .line 44
    .line 45
    .line 46
    invoke-direct {v3, v4}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    sget v1, Lcom/fasterxml/jackson/core/d;->e:I

    .line 50
    .line 51
    iput v1, v2, Lcom/fasterxml/jackson/core/d;->b:I

    .line 52
    .line 53
    sget v1, Lcom/fasterxml/jackson/core/d;->f:I

    .line 54
    .line 55
    iput v1, v2, Lcom/fasterxml/jackson/core/d;->c:I

    .line 56
    .line 57
    sget-object v1, Lcom/fasterxml/jackson/core/d;->g:Ljd/e;

    .line 58
    .line 59
    iput-object v1, v2, Lcom/fasterxml/jackson/core/d;->d:Ljd/e;

    .line 60
    .line 61
    iput-object v0, v2, Lcom/fasterxml/jackson/core/d;->a:Lod/p;

    .line 62
    .line 63
    iput-object v2, v0, Lod/p;->a:Lod/o;

    .line 64
    .line 65
    new-instance v8, Lwd/h;

    .line 66
    .line 67
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 68
    .line 69
    .line 70
    new-instance v10, LBd/p;

    .line 71
    .line 72
    invoke-direct {v10}, LBd/p;-><init>()V

    .line 73
    .line 74
    .line 75
    sget-object v1, LAd/n;->b:[Lod/g;

    .line 76
    .line 77
    new-instance v9, Lud/C;

    .line 78
    .line 79
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 80
    .line 81
    .line 82
    new-instance v12, Lud/o;

    .line 83
    .line 84
    invoke-direct {v12}, Lud/o;-><init>()V

    .line 85
    .line 86
    .line 87
    sget-object v1, Lod/p;->f:Lqd/a;

    .line 88
    .line 89
    iget-object v2, v1, Lqd/a;->a:Lud/o;

    .line 90
    .line 91
    if-ne v2, v12, :cond_0

    .line 92
    .line 93
    move-object v7, v1

    .line 94
    goto :goto_0

    .line 95
    :cond_0
    new-instance v11, Lqd/a;

    .line 96
    .line 97
    iget-object v13, v1, Lqd/a;->b:Lud/s;

    .line 98
    .line 99
    iget-object v14, v1, Lqd/a;->c:LAd/n;

    .line 100
    .line 101
    iget-object v2, v1, Lqd/a;->e:Ljava/util/Locale;

    .line 102
    .line 103
    iget-object v15, v1, Lqd/a;->d:Ljava/text/DateFormat;

    .line 104
    .line 105
    iget-object v1, v1, Lqd/a;->f:Lcom/fasterxml/jackson/core/a;

    .line 106
    .line 107
    move-object/from16 v17, v1

    .line 108
    .line 109
    move-object/from16 v16, v2

    .line 110
    .line 111
    invoke-direct/range {v11 .. v17}, Lqd/a;-><init>(Lud/o;Lud/s;LAd/n;Ljava/text/DateFormat;Ljava/util/Locale;Lcom/fasterxml/jackson/core/a;)V

    .line 112
    .line 113
    .line 114
    move-object v7, v11

    .line 115
    :goto_0
    new-instance v11, Lqd/d;

    .line 116
    .line 117
    sget-object v1, Lhd/p$b;->e:Lhd/p$b;

    .line 118
    .line 119
    sget-object v2, Lhd/x$a;->c:Lhd/x$a;

    .line 120
    .line 121
    sget-object v2, Lud/F$a;->f:Lud/F$a;

    .line 122
    .line 123
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 124
    .line 125
    .line 126
    iput-object v1, v11, Lqd/d;->a:Lhd/p$b;

    .line 127
    .line 128
    new-instance v6, Lod/u;

    .line 129
    .line 130
    invoke-direct/range {v6 .. v11}, Lod/u;-><init>(Lqd/a;Lwd/h;Lud/C;LBd/p;Lqd/d;)V

    .line 131
    .line 132
    .line 133
    iput-object v6, v0, Lod/p;->b:Lod/u;

    .line 134
    .line 135
    new-instance v6, Lod/e;

    .line 136
    .line 137
    invoke-direct/range {v6 .. v11}, Lod/e;-><init>(Lqd/a;Lwd/h;Lud/C;LBd/p;Lqd/d;)V

    .line 138
    .line 139
    .line 140
    iput-object v6, v0, Lod/p;->e:Lod/e;

    .line 141
    .line 142
    iget-object v1, v0, Lod/p;->b:Lod/u;

    .line 143
    .line 144
    sget-object v2, Lod/n;->SORT_PROPERTIES_ALPHABETICALLY:Lod/n;

    .line 145
    .line 146
    invoke-virtual {v1, v2}, Lqd/f;->g(Lod/n;)Z

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-eqz v1, :cond_3

    .line 151
    .line 152
    iget-object v1, v0, Lod/p;->b:Lod/u;

    .line 153
    .line 154
    filled-new-array {v2}, [Lod/n;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 159
    .line 160
    .line 161
    const/4 v4, 0x0

    .line 162
    aget-object v3, v3, v4

    .line 163
    .line 164
    invoke-virtual {v3}, Lod/n;->e()I

    .line 165
    .line 166
    .line 167
    move-result v3

    .line 168
    not-int v3, v3

    .line 169
    iget v6, v1, Lqd/f;->a:I

    .line 170
    .line 171
    and-int/2addr v3, v6

    .line 172
    if-ne v3, v6, :cond_1

    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_1
    new-instance v6, Lod/u;

    .line 176
    .line 177
    iget v7, v1, Lod/u;->y:I

    .line 178
    .line 179
    invoke-direct {v6, v1, v3, v7}, Lod/u;-><init>(Lod/u;II)V

    .line 180
    .line 181
    .line 182
    move-object v1, v6

    .line 183
    :goto_1
    iput-object v1, v0, Lod/p;->b:Lod/u;

    .line 184
    .line 185
    iget-object v1, v0, Lod/p;->e:Lod/e;

    .line 186
    .line 187
    filled-new-array {v2}, [Lod/n;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    .line 193
    .line 194
    aget-object v2, v2, v4

    .line 195
    .line 196
    invoke-virtual {v2}, Lod/n;->e()I

    .line 197
    .line 198
    .line 199
    move-result v2

    .line 200
    not-int v2, v2

    .line 201
    iget v3, v1, Lqd/f;->a:I

    .line 202
    .line 203
    and-int/2addr v2, v3

    .line 204
    if-ne v2, v3, :cond_2

    .line 205
    .line 206
    goto :goto_2

    .line 207
    :cond_2
    new-instance v3, Lod/e;

    .line 208
    .line 209
    iget v4, v1, Lod/e;->x:I

    .line 210
    .line 211
    invoke-direct {v3, v1, v2, v4}, Lod/e;-><init>(Lod/e;II)V

    .line 212
    .line 213
    .line 214
    move-object v1, v3

    .line 215
    :goto_2
    iput-object v1, v0, Lod/p;->e:Lod/e;

    .line 216
    .line 217
    :cond_3
    new-instance v1, Lxd/i$a;

    .line 218
    .line 219
    invoke-direct {v1}, Lod/w;-><init>()V

    .line 220
    .line 221
    .line 222
    iput-object v1, v0, Lod/p;->c:Lxd/i;

    .line 223
    .line 224
    sget v1, Lrd/b;->b:I

    .line 225
    .line 226
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 227
    .line 228
    const/4 v2, 0x4

    .line 229
    const/high16 v3, 0x3f400000    # 0.75f

    .line 230
    .line 231
    invoke-direct {v1, v5, v3, v2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(IFI)V

    .line 232
    .line 233
    .line 234
    new-instance v1, Ljava/util/HashMap;

    .line 235
    .line 236
    const/16 v2, 0x8

    .line 237
    .line 238
    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    .line 239
    .line 240
    .line 241
    sget-object v1, Lxd/f;->c:Lxd/f;

    .line 242
    .line 243
    iput-object v1, v0, Lod/p;->d:Lxd/f;

    .line 244
    .line 245
    return-void
.end method


# virtual methods
.method public final a(Lkd/b;Ljava/lang/Object;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, Lod/p;->b:Lod/u;

    .line 4
    .line 5
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    sget-object v3, Lod/v;->INDENT_OUTPUT:Lod/v;

    .line 9
    .line 10
    iget v4, v2, Lod/u;->y:I

    .line 11
    .line 12
    invoke-virtual {v3, v4}, Lod/v;->g(I)Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_1

    .line 17
    .line 18
    iget-object v3, p1, Lcom/fasterxml/jackson/core/f;->a:Lcom/fasterxml/jackson/core/m;

    .line 19
    .line 20
    if-nez v3, :cond_1

    .line 21
    .line 22
    iget-object v3, v2, Lod/u;->x:Lnd/e;

    .line 23
    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    new-instance v5, Lnd/e;

    .line 30
    .line 31
    invoke-direct {v5, v3}, Lnd/e;-><init>(Lnd/e;)V

    .line 32
    .line 33
    .line 34
    move-object v3, v5

    .line 35
    :cond_0
    if-eqz v3, :cond_1

    .line 36
    .line 37
    iput-object v3, p1, Lcom/fasterxml/jackson/core/f;->a:Lcom/fasterxml/jackson/core/m;

    .line 38
    .line 39
    :cond_1
    sget-object v3, Lod/v;->WRITE_BIGDECIMAL_AS_PLAIN:Lod/v;

    .line 40
    .line 41
    invoke-virtual {v3, v4}, Lod/v;->g(I)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_8

    .line 46
    .line 47
    if-eqz v3, :cond_2

    .line 48
    .line 49
    sget-object v3, Lcom/fasterxml/jackson/core/f$b;->WRITE_BIGDECIMAL_AS_PLAIN:Lcom/fasterxml/jackson/core/f$b;

    .line 50
    .line 51
    invoke-virtual {v3}, Lcom/fasterxml/jackson/core/f$b;->g()I

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    :goto_0
    move v4, v3

    .line 56
    goto :goto_1

    .line 57
    :cond_2
    move v3, v1

    .line 58
    goto :goto_0

    .line 59
    :goto_1
    iget v5, p1, Lid/a;->b:I

    .line 60
    .line 61
    not-int v6, v4

    .line 62
    and-int/2addr v6, v5

    .line 63
    and-int/2addr v3, v4

    .line 64
    or-int/2addr v3, v6

    .line 65
    xor-int v4, v5, v3

    .line 66
    .line 67
    if-eqz v4, :cond_8

    .line 68
    .line 69
    iput v3, p1, Lid/a;->b:I

    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    sget v5, Lid/a;->e:I

    .line 75
    .line 76
    and-int/2addr v5, v4

    .line 77
    if-nez v5, :cond_3

    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_3
    sget-object v5, Lcom/fasterxml/jackson/core/f$b;->WRITE_NUMBERS_AS_STRINGS:Lcom/fasterxml/jackson/core/f$b;

    .line 81
    .line 82
    invoke-virtual {v5, v3}, Lcom/fasterxml/jackson/core/f$b;->e(I)Z

    .line 83
    .line 84
    .line 85
    move-result v5

    .line 86
    iput-boolean v5, p1, Lid/a;->c:Z

    .line 87
    .line 88
    sget-object v5, Lcom/fasterxml/jackson/core/f$b;->ESCAPE_NON_ASCII:Lcom/fasterxml/jackson/core/f$b;

    .line 89
    .line 90
    invoke-virtual {v5, v4}, Lcom/fasterxml/jackson/core/f$b;->e(I)Z

    .line 91
    .line 92
    .line 93
    move-result v6

    .line 94
    if-eqz v6, :cond_5

    .line 95
    .line 96
    invoke-virtual {v5, v3}, Lcom/fasterxml/jackson/core/f$b;->e(I)Z

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    if-eqz v5, :cond_4

    .line 101
    .line 102
    const/16 v1, 0x7f

    .line 103
    .line 104
    iput v1, p1, Lkd/b;->h:I

    .line 105
    .line 106
    goto :goto_2

    .line 107
    :cond_4
    iput v1, p1, Lkd/b;->h:I

    .line 108
    .line 109
    :cond_5
    :goto_2
    sget-object v1, Lcom/fasterxml/jackson/core/f$b;->STRICT_DUPLICATE_DETECTION:Lcom/fasterxml/jackson/core/f$b;

    .line 110
    .line 111
    invoke-virtual {v1, v4}, Lcom/fasterxml/jackson/core/f$b;->e(I)Z

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    if-eqz v4, :cond_7

    .line 116
    .line 117
    invoke-virtual {v1, v3}, Lcom/fasterxml/jackson/core/f$b;->e(I)Z

    .line 118
    .line 119
    .line 120
    move-result v1

    .line 121
    if-eqz v1, :cond_6

    .line 122
    .line 123
    iget-object v1, p1, Lid/a;->d:Lkd/c;

    .line 124
    .line 125
    iget-object v4, v1, Lkd/c;->d:Lkd/a;

    .line 126
    .line 127
    if-nez v4, :cond_7

    .line 128
    .line 129
    new-instance v4, Lkd/a;

    .line 130
    .line 131
    invoke-direct {v4, p1}, Lkd/a;-><init>(Lkd/b;)V

    .line 132
    .line 133
    .line 134
    iput-object v4, v1, Lkd/c;->d:Lkd/a;

    .line 135
    .line 136
    iput-object v1, p1, Lid/a;->d:Lkd/c;

    .line 137
    .line 138
    goto :goto_3

    .line 139
    :cond_6
    iget-object v1, p1, Lid/a;->d:Lkd/c;

    .line 140
    .line 141
    iput-object v0, v1, Lkd/c;->d:Lkd/a;

    .line 142
    .line 143
    iput-object v1, p1, Lid/a;->d:Lkd/c;

    .line 144
    .line 145
    :cond_7
    :goto_3
    sget-object v1, Lcom/fasterxml/jackson/core/f$b;->QUOTE_FIELD_NAMES:Lcom/fasterxml/jackson/core/f$b;

    .line 146
    .line 147
    invoke-virtual {v1, v3}, Lcom/fasterxml/jackson/core/f$b;->e(I)Z

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    xor-int/lit8 v1, v1, 0x1

    .line 152
    .line 153
    iput-boolean v1, p1, Lkd/b;->k:Z

    .line 154
    .line 155
    :cond_8
    sget-object v1, Lod/v;->CLOSE_CLOSEABLE:Lod/v;

    .line 156
    .line 157
    invoke-virtual {v2, v1}, Lod/u;->j(Lod/v;)Z

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    if-eqz v1, :cond_b

    .line 162
    .line 163
    instance-of v1, p2, Ljava/io/Closeable;

    .line 164
    .line 165
    if-eqz v1, :cond_b

    .line 166
    .line 167
    move-object v1, p2

    .line 168
    check-cast v1, Ljava/io/Closeable;

    .line 169
    .line 170
    :try_start_0
    invoke-virtual {p0, v2}, Lod/p;->b(Lod/u;)Lxd/i$a;

    .line 171
    .line 172
    .line 173
    move-result-object p0

    .line 174
    invoke-virtual {p0, p1, p2}, Lxd/i;->z(Lid/a;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 175
    .line 176
    .line 177
    :try_start_1
    invoke-interface {v1}, Ljava/io/Closeable;->close()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 178
    .line 179
    .line 180
    invoke-interface {p1}, Ljava/io/Closeable;->close()V

    .line 181
    .line 182
    .line 183
    return-void

    .line 184
    :catch_0
    move-exception p0

    .line 185
    goto :goto_5

    .line 186
    :goto_4
    move-object v0, v1

    .line 187
    goto :goto_5

    .line 188
    :catch_1
    move-exception p0

    .line 189
    goto :goto_4

    .line 190
    :goto_5
    sget-object p2, LBd/g;->a:[Ljava/lang/annotation/Annotation;

    .line 191
    .line 192
    sget-object p2, Lcom/fasterxml/jackson/core/f$b;->AUTO_CLOSE_JSON_CONTENT:Lcom/fasterxml/jackson/core/f$b;

    .line 193
    .line 194
    invoke-virtual {p1, p2}, Lkd/b;->P0(Lcom/fasterxml/jackson/core/f$b;)Lcom/fasterxml/jackson/core/f;

    .line 195
    .line 196
    .line 197
    :try_start_2
    invoke-interface {p1}, Ljava/io/Closeable;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 198
    .line 199
    .line 200
    goto :goto_6

    .line 201
    :catch_2
    move-exception p1

    .line 202
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 203
    .line 204
    .line 205
    :goto_6
    if-eqz v0, :cond_9

    .line 206
    .line 207
    :try_start_3
    invoke-interface {v0}, Ljava/io/Closeable;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    .line 208
    .line 209
    .line 210
    goto :goto_7

    .line 211
    :catch_3
    move-exception p1

    .line 212
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 213
    .line 214
    .line 215
    :cond_9
    :goto_7
    instance-of p1, p0, Ljava/io/IOException;

    .line 216
    .line 217
    if-nez p1, :cond_a

    .line 218
    .line 219
    invoke-static {p0}, LBd/g;->q(Ljava/lang/Throwable;)V

    .line 220
    .line 221
    .line 222
    new-instance p1, Ljava/lang/RuntimeException;

    .line 223
    .line 224
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 225
    .line 226
    .line 227
    throw p1

    .line 228
    :cond_a
    check-cast p0, Ljava/io/IOException;

    .line 229
    .line 230
    throw p0

    .line 231
    :cond_b
    :try_start_4
    invoke-virtual {p0, v2}, Lod/p;->b(Lod/u;)Lxd/i$a;

    .line 232
    .line 233
    .line 234
    move-result-object p0

    .line 235
    invoke-virtual {p0, p1, p2}, Lxd/i;->z(Lid/a;Ljava/lang/Object;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    .line 236
    .line 237
    .line 238
    invoke-interface {p1}, Ljava/io/Closeable;->close()V

    .line 239
    .line 240
    .line 241
    return-void

    .line 242
    :catch_4
    move-exception p0

    .line 243
    sget-object p2, LBd/g;->a:[Ljava/lang/annotation/Annotation;

    .line 244
    .line 245
    sget-object p2, Lcom/fasterxml/jackson/core/f$b;->AUTO_CLOSE_JSON_CONTENT:Lcom/fasterxml/jackson/core/f$b;

    .line 246
    .line 247
    invoke-virtual {p1, p2}, Lkd/b;->P0(Lcom/fasterxml/jackson/core/f$b;)Lcom/fasterxml/jackson/core/f;

    .line 248
    .line 249
    .line 250
    :try_start_5
    invoke-interface {p1}, Ljava/io/Closeable;->close()V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_5

    .line 251
    .line 252
    .line 253
    goto :goto_8

    .line 254
    :catch_5
    move-exception p1

    .line 255
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 256
    .line 257
    .line 258
    :goto_8
    instance-of p1, p0, Ljava/io/IOException;

    .line 259
    .line 260
    if-nez p1, :cond_c

    .line 261
    .line 262
    invoke-static {p0}, LBd/g;->q(Ljava/lang/Throwable;)V

    .line 263
    .line 264
    .line 265
    new-instance p1, Ljava/lang/RuntimeException;

    .line 266
    .line 267
    invoke-direct {p1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 268
    .line 269
    .line 270
    throw p1

    .line 271
    :cond_c
    check-cast p0, Ljava/io/IOException;

    .line 272
    .line 273
    throw p0
.end method

.method public final b(Lod/u;)Lxd/i$a;
    .locals 2

    .line 1
    iget-object v0, p0, Lod/p;->d:Lxd/f;

    .line 2
    .line 3
    iget-object p0, p0, Lod/p;->c:Lxd/i;

    .line 4
    .line 5
    check-cast p0, Lxd/i$a;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lxd/i$a;

    .line 11
    .line 12
    invoke-direct {v1, p0, p1, v0}, Lod/w;-><init>(Lod/w;Lod/u;Lxd/f;)V

    .line 13
    .line 14
    .line 15
    return-object v1
.end method
