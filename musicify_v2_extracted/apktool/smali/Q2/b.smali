.class public abstract LQ2/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQ2/a$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LQ2/b$j;,
        LQ2/b$i;,
        LQ2/b$h;,
        LQ2/b$k;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "LQ2/b<",
        "TT;>;>",
        "Ljava/lang/Object;",
        "LQ2/a$b;"
    }
.end annotation


# static fields
.field public static final m:LQ2/b$c;

.field public static final n:LQ2/b$d;

.field public static final o:LQ2/b$e;

.field public static final p:LQ2/b$f;

.field public static final q:LQ2/b$g;

.field public static final r:LQ2/b$a;


# instance fields
.field public a:F

.field public b:F

.field public c:Z

.field public final d:Ljava/lang/Object;

.field public final e:Lde/f;

.field public f:Z

.field public g:F

.field public h:F

.field public i:J

.field public j:F

.field public final k:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LQ2/b$i;",
            ">;"
        }
    .end annotation
.end field

.field public final l:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "LQ2/b$j;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LQ2/b$c;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, Lde/f;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LQ2/b;->m:LQ2/b$c;

    .line 8
    .line 9
    new-instance v0, LQ2/b$d;

    .line 10
    .line 11
    const/4 v1, 0x5

    .line 12
    invoke-direct {v0, v1}, Lde/f;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, LQ2/b;->n:LQ2/b$d;

    .line 16
    .line 17
    new-instance v0, LQ2/b$e;

    .line 18
    .line 19
    const/4 v1, 0x5

    .line 20
    invoke-direct {v0, v1}, Lde/f;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, LQ2/b;->o:LQ2/b$e;

    .line 24
    .line 25
    new-instance v0, LQ2/b$f;

    .line 26
    .line 27
    const/4 v1, 0x5

    .line 28
    invoke-direct {v0, v1}, Lde/f;-><init>(I)V

    .line 29
    .line 30
    .line 31
    sput-object v0, LQ2/b;->p:LQ2/b$f;

    .line 32
    .line 33
    new-instance v0, LQ2/b$g;

    .line 34
    .line 35
    const/4 v1, 0x5

    .line 36
    invoke-direct {v0, v1}, Lde/f;-><init>(I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LQ2/b;->q:LQ2/b$g;

    .line 40
    .line 41
    new-instance v0, LQ2/b$a;

    .line 42
    .line 43
    const/4 v1, 0x5

    .line 44
    invoke-direct {v0, v1}, Lde/f;-><init>(I)V

    .line 45
    .line 46
    .line 47
    sput-object v0, LQ2/b;->r:LQ2/b$a;

    .line 48
    .line 49
    return-void
.end method

.method public constructor <init>(LQ2/c;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, LQ2/b;->a:F

    const v0, 0x7f7fffff    # Float.MAX_VALUE

    .line 3
    iput v0, p0, LQ2/b;->b:F

    const/4 v1, 0x0

    .line 4
    iput-boolean v1, p0, LQ2/b;->c:Z

    .line 5
    iput-boolean v1, p0, LQ2/b;->f:Z

    .line 6
    iput v0, p0, LQ2/b;->g:F

    const v0, -0x800001

    .line 7
    iput v0, p0, LQ2/b;->h:F

    const-wide/16 v0, 0x0

    .line 8
    iput-wide v0, p0, LQ2/b;->i:J

    .line 9
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LQ2/b;->k:Ljava/util/ArrayList;

    .line 10
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LQ2/b;->l:Ljava/util/ArrayList;

    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, LQ2/b;->d:Ljava/lang/Object;

    .line 12
    new-instance v0, LQ2/b$b;

    invoke-direct {v0, p1}, LQ2/b$b;-><init>(LQ2/c;)V

    iput-object v0, p0, LQ2/b;->e:Lde/f;

    const/high16 p1, 0x3f800000    # 1.0f

    .line 13
    iput p1, p0, LQ2/b;->j:F

    return-void
.end method

.method public constructor <init>(Lde/f;Ljava/lang/Object;)V
    .locals 2

    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 15
    iput v0, p0, LQ2/b;->a:F

    const v0, 0x7f7fffff    # Float.MAX_VALUE

    .line 16
    iput v0, p0, LQ2/b;->b:F

    const/4 v1, 0x0

    .line 17
    iput-boolean v1, p0, LQ2/b;->c:Z

    .line 18
    iput-boolean v1, p0, LQ2/b;->f:Z

    .line 19
    iput v0, p0, LQ2/b;->g:F

    const v0, -0x800001

    .line 20
    iput v0, p0, LQ2/b;->h:F

    const-wide/16 v0, 0x0

    .line 21
    iput-wide v0, p0, LQ2/b;->i:J

    .line 22
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LQ2/b;->k:Ljava/util/ArrayList;

    .line 23
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LQ2/b;->l:Ljava/util/ArrayList;

    .line 24
    iput-object p2, p0, LQ2/b;->d:Ljava/lang/Object;

    .line 25
    iput-object p1, p0, LQ2/b;->e:Lde/f;

    .line 26
    sget-object p2, LQ2/b;->o:LQ2/b$e;

    if-eq p1, p2, :cond_4

    sget-object p2, LQ2/b;->p:LQ2/b$f;

    if-eq p1, p2, :cond_4

    sget-object p2, LQ2/b;->q:LQ2/b$g;

    if-ne p1, p2, :cond_0

    goto :goto_1

    .line 27
    :cond_0
    sget-object p2, LQ2/b;->r:LQ2/b$a;

    const/high16 v0, 0x3b800000    # 0.00390625f

    if-ne p1, p2, :cond_1

    .line 28
    iput v0, p0, LQ2/b;->j:F

    return-void

    .line 29
    :cond_1
    sget-object p2, LQ2/b;->m:LQ2/b$c;

    if-eq p1, p2, :cond_3

    sget-object p2, LQ2/b;->n:LQ2/b$d;

    if-ne p1, p2, :cond_2

    goto :goto_0

    :cond_2
    const/high16 p1, 0x3f800000    # 1.0f

    .line 30
    iput p1, p0, LQ2/b;->j:F

    return-void

    .line 31
    :cond_3
    :goto_0
    iput v0, p0, LQ2/b;->j:F

    return-void

    :cond_4
    :goto_1
    const p1, 0x3dcccccd    # 0.1f

    .line 32
    iput p1, p0, LQ2/b;->j:F

    return-void
.end method


# virtual methods
.method public final a(J)Z
    .locals 24

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    iget-wide v3, v0, LQ2/b;->i:J

    .line 6
    .line 7
    const-wide/16 v5, 0x0

    .line 8
    .line 9
    cmp-long v5, v3, v5

    .line 10
    .line 11
    const/4 v6, 0x0

    .line 12
    if-nez v5, :cond_0

    .line 13
    .line 14
    iput-wide v1, v0, LQ2/b;->i:J

    .line 15
    .line 16
    iget v1, v0, LQ2/b;->b:F

    .line 17
    .line 18
    invoke-virtual {v0, v1}, LQ2/b;->d(F)V

    .line 19
    .line 20
    .line 21
    return v6

    .line 22
    :cond_0
    sub-long v12, v1, v3

    .line 23
    .line 24
    iput-wide v1, v0, LQ2/b;->i:J

    .line 25
    .line 26
    move-object v1, v0

    .line 27
    check-cast v1, LQ2/d;

    .line 28
    .line 29
    iget-boolean v2, v1, LQ2/d;->u:Z

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    const v5, 0x7f7fffff    # Float.MAX_VALUE

    .line 34
    .line 35
    .line 36
    if-eqz v2, :cond_2

    .line 37
    .line 38
    iget v2, v1, LQ2/d;->t:F

    .line 39
    .line 40
    cmpl-float v7, v2, v5

    .line 41
    .line 42
    if-eqz v7, :cond_1

    .line 43
    .line 44
    iget-object v7, v1, LQ2/d;->s:LQ2/e;

    .line 45
    .line 46
    float-to-double v8, v2

    .line 47
    iput-wide v8, v7, LQ2/e;->i:D

    .line 48
    .line 49
    iput v5, v1, LQ2/d;->t:F

    .line 50
    .line 51
    :cond_1
    iget-object v2, v1, LQ2/d;->s:LQ2/e;

    .line 52
    .line 53
    iget-wide v7, v2, LQ2/e;->i:D

    .line 54
    .line 55
    double-to-float v2, v7

    .line 56
    iput v2, v1, LQ2/b;->b:F

    .line 57
    .line 58
    iput v4, v1, LQ2/b;->a:F

    .line 59
    .line 60
    iput-boolean v6, v1, LQ2/d;->u:Z

    .line 61
    .line 62
    goto/16 :goto_1

    .line 63
    .line 64
    :cond_2
    iget v2, v1, LQ2/d;->t:F

    .line 65
    .line 66
    cmpl-float v2, v2, v5

    .line 67
    .line 68
    if-eqz v2, :cond_3

    .line 69
    .line 70
    iget-object v14, v1, LQ2/d;->s:LQ2/e;

    .line 71
    .line 72
    iget-wide v7, v14, LQ2/e;->i:D

    .line 73
    .line 74
    iget v2, v1, LQ2/b;->b:F

    .line 75
    .line 76
    float-to-double v7, v2

    .line 77
    iget v2, v1, LQ2/b;->a:F

    .line 78
    .line 79
    float-to-double v9, v2

    .line 80
    const-wide/16 v15, 0x2

    .line 81
    .line 82
    div-long v19, v12, v15

    .line 83
    .line 84
    move-wide v15, v7

    .line 85
    move-wide/from16 v17, v9

    .line 86
    .line 87
    invoke-virtual/range {v14 .. v20}, LQ2/e;->c(DDJ)LQ2/b$h;

    .line 88
    .line 89
    .line 90
    move-result-object v2

    .line 91
    iget-object v7, v1, LQ2/d;->s:LQ2/e;

    .line 92
    .line 93
    iget v8, v1, LQ2/d;->t:F

    .line 94
    .line 95
    float-to-double v8, v8

    .line 96
    iput-wide v8, v7, LQ2/e;->i:D

    .line 97
    .line 98
    iput v5, v1, LQ2/d;->t:F

    .line 99
    .line 100
    iget v5, v2, LQ2/b$h;->a:F

    .line 101
    .line 102
    float-to-double v8, v5

    .line 103
    iget v2, v2, LQ2/b$h;->b:F

    .line 104
    .line 105
    float-to-double v10, v2

    .line 106
    move-object/from16 v17, v7

    .line 107
    .line 108
    move-wide/from16 v22, v19

    .line 109
    .line 110
    move-wide/from16 v18, v8

    .line 111
    .line 112
    move-wide/from16 v20, v10

    .line 113
    .line 114
    invoke-virtual/range {v17 .. v23}, LQ2/e;->c(DDJ)LQ2/b$h;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    iget v5, v2, LQ2/b$h;->a:F

    .line 119
    .line 120
    iput v5, v1, LQ2/b;->b:F

    .line 121
    .line 122
    iget v2, v2, LQ2/b$h;->b:F

    .line 123
    .line 124
    iput v2, v1, LQ2/b;->a:F

    .line 125
    .line 126
    goto :goto_0

    .line 127
    :cond_3
    iget-object v7, v1, LQ2/d;->s:LQ2/e;

    .line 128
    .line 129
    iget v2, v1, LQ2/b;->b:F

    .line 130
    .line 131
    float-to-double v8, v2

    .line 132
    iget v2, v1, LQ2/b;->a:F

    .line 133
    .line 134
    float-to-double v10, v2

    .line 135
    invoke-virtual/range {v7 .. v13}, LQ2/e;->c(DDJ)LQ2/b$h;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    iget v5, v2, LQ2/b$h;->a:F

    .line 140
    .line 141
    iput v5, v1, LQ2/b;->b:F

    .line 142
    .line 143
    iget v2, v2, LQ2/b$h;->b:F

    .line 144
    .line 145
    iput v2, v1, LQ2/b;->a:F

    .line 146
    .line 147
    :goto_0
    iget v2, v1, LQ2/b;->b:F

    .line 148
    .line 149
    iget v5, v1, LQ2/b;->h:F

    .line 150
    .line 151
    invoke-static {v2, v5}, Ljava/lang/Math;->max(FF)F

    .line 152
    .line 153
    .line 154
    move-result v2

    .line 155
    iput v2, v1, LQ2/b;->b:F

    .line 156
    .line 157
    iget v5, v1, LQ2/b;->g:F

    .line 158
    .line 159
    invoke-static {v2, v5}, Ljava/lang/Math;->min(FF)F

    .line 160
    .line 161
    .line 162
    move-result v2

    .line 163
    iput v2, v1, LQ2/b;->b:F

    .line 164
    .line 165
    iget v5, v1, LQ2/b;->a:F

    .line 166
    .line 167
    iget-object v7, v1, LQ2/d;->s:LQ2/e;

    .line 168
    .line 169
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 170
    .line 171
    .line 172
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 173
    .line 174
    .line 175
    move-result v5

    .line 176
    float-to-double v8, v5

    .line 177
    iget-wide v10, v7, LQ2/e;->e:D

    .line 178
    .line 179
    cmpg-double v5, v8, v10

    .line 180
    .line 181
    if-gez v5, :cond_4

    .line 182
    .line 183
    iget-wide v8, v7, LQ2/e;->i:D

    .line 184
    .line 185
    double-to-float v5, v8

    .line 186
    sub-float/2addr v2, v5

    .line 187
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 188
    .line 189
    .line 190
    move-result v2

    .line 191
    float-to-double v8, v2

    .line 192
    iget-wide v10, v7, LQ2/e;->d:D

    .line 193
    .line 194
    cmpg-double v2, v8, v10

    .line 195
    .line 196
    if-gez v2, :cond_4

    .line 197
    .line 198
    iget-object v2, v1, LQ2/d;->s:LQ2/e;

    .line 199
    .line 200
    iget-wide v7, v2, LQ2/e;->i:D

    .line 201
    .line 202
    double-to-float v2, v7

    .line 203
    iput v2, v1, LQ2/b;->b:F

    .line 204
    .line 205
    iput v4, v1, LQ2/b;->a:F

    .line 206
    .line 207
    goto :goto_1

    .line 208
    :cond_4
    move v3, v6

    .line 209
    :goto_1
    iget v1, v0, LQ2/b;->b:F

    .line 210
    .line 211
    iget v2, v0, LQ2/b;->g:F

    .line 212
    .line 213
    invoke-static {v1, v2}, Ljava/lang/Math;->min(FF)F

    .line 214
    .line 215
    .line 216
    move-result v1

    .line 217
    iput v1, v0, LQ2/b;->b:F

    .line 218
    .line 219
    iget v2, v0, LQ2/b;->h:F

    .line 220
    .line 221
    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    iput v1, v0, LQ2/b;->b:F

    .line 226
    .line 227
    invoke-virtual {v0, v1}, LQ2/b;->d(F)V

    .line 228
    .line 229
    .line 230
    if-eqz v3, :cond_5

    .line 231
    .line 232
    invoke-virtual {v0, v6}, LQ2/b;->c(Z)V

    .line 233
    .line 234
    .line 235
    :cond_5
    return v3
.end method

.method public final b(LQ2/b$j;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, LQ2/b;->f:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object p0, p0, LQ2/b;->l:Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void

    .line 17
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 18
    .line 19
    const-string p1, "Error: Update listeners must be added beforethe animation."

    .line 20
    .line 21
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0
.end method

.method public final c(Z)V
    .locals 5

    .line 1
    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, LQ2/b;->f:Z

    .line 3
    .line 4
    sget-object v0, LQ2/a;->f:Ljava/lang/ThreadLocal;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    new-instance v1, LQ2/a;

    .line 13
    .line 14
    invoke-direct {v1}, LQ2/a;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, LQ2/a;

    .line 25
    .line 26
    iget-object v1, v0, LQ2/a;->a:LF/b0;

    .line 27
    .line 28
    invoke-virtual {v1, p0}, LF/b0;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    iget-object v1, v0, LQ2/a;->b:Ljava/util/ArrayList;

    .line 32
    .line 33
    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    const/4 v3, 0x1

    .line 38
    if-ltz v2, :cond_1

    .line 39
    .line 40
    const/4 v4, 0x0

    .line 41
    invoke-virtual {v1, v2, v4}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    iput-boolean v3, v0, LQ2/a;->e:Z

    .line 45
    .line 46
    :cond_1
    const-wide/16 v0, 0x0

    .line 47
    .line 48
    iput-wide v0, p0, LQ2/b;->i:J

    .line 49
    .line 50
    iput-boolean p1, p0, LQ2/b;->c:Z

    .line 51
    .line 52
    :goto_0
    iget-object v0, p0, LQ2/b;->k:Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-ge p1, v1, :cond_3

    .line 59
    .line 60
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, LQ2/b$i;

    .line 71
    .line 72
    invoke-interface {v0}, LQ2/b$i;->b()V

    .line 73
    .line 74
    .line 75
    :cond_2
    add-int/lit8 p1, p1, 0x1

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    sub-int/2addr p0, v3

    .line 83
    :goto_1
    if-ltz p0, :cond_5

    .line 84
    .line 85
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    if-nez p1, :cond_4

    .line 90
    .line 91
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    :cond_4
    add-int/lit8 p0, p0, -0x1

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_5
    return-void
.end method

.method public final d(F)V
    .locals 3

    .line 1
    iget-object v0, p0, LQ2/b;->e:Lde/f;

    .line 2
    .line 3
    iget-object v1, p0, LQ2/b;->d:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Lde/f;->e1(Ljava/lang/Object;F)V

    .line 6
    .line 7
    .line 8
    const/4 p1, 0x0

    .line 9
    :goto_0
    iget-object v0, p0, LQ2/b;->l:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-ge p1, v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, LQ2/b$j;

    .line 28
    .line 29
    iget v1, p0, LQ2/b;->b:F

    .line 30
    .line 31
    iget v2, p0, LQ2/b;->a:F

    .line 32
    .line 33
    invoke-interface {v0, p0, v1, v2}, LQ2/b$j;->a(LQ2/b;FF)V

    .line 34
    .line 35
    .line 36
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    add-int/lit8 p0, p0, -0x1

    .line 44
    .line 45
    :goto_1
    if-ltz p0, :cond_3

    .line 46
    .line 47
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    if-nez p1, :cond_2

    .line 52
    .line 53
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    :cond_2
    add-int/lit8 p0, p0, -0x1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_3
    return-void
.end method
