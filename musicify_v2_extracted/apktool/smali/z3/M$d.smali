.class public final Lz3/M$d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz3/M;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# static fields
.field public static final A:Ljava/lang/String;

.field public static final B:Ljava/lang/String;

.field public static final C:Ljava/lang/String;

.field public static final D:Ljava/lang/String;

.field public static final E:Ljava/lang/String;

.field public static final F:Ljava/lang/String;

.field public static final G:Ljava/lang/String;

.field public static final H:Ljava/lang/String;

.field public static final r:Ljava/lang/Object;

.field public static final s:Ljava/lang/Object;

.field public static final t:Lz3/w;

.field public static final u:Ljava/lang/String;

.field public static final v:Ljava/lang/String;

.field public static final w:Ljava/lang/String;

.field public static final x:Ljava/lang/String;

.field public static final y:Ljava/lang/String;

.field public static final z:Ljava/lang/String;


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public c:Lz3/w;

.field public d:LBd/c;

.field public e:LUf/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/E<",
            "Lz3/n;",
            ">;"
        }
    .end annotation
.end field

.field public f:J

.field public g:J

.field public h:J

.field public i:Z

.field public j:Z

.field public k:Lz3/w$f;

.field public l:Z

.field public m:J

.field public n:J

.field public o:I

.field public p:I

.field public q:J


# direct methods
.method static constructor <clinit>()V
    .locals 20

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lz3/M$d;->r:Ljava/lang/Object;

    .line 7
    .line 8
    new-instance v0, Ljava/lang/Object;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lz3/M$d;->s:Ljava/lang/Object;

    .line 14
    .line 15
    new-instance v0, Lz3/w$c$a;

    .line 16
    .line 17
    invoke-direct {v0}, Lz3/w$c$a;-><init>()V

    .line 18
    .line 19
    .line 20
    new-instance v1, Lz3/w$e$a;

    .line 21
    .line 22
    invoke-direct {v1}, Lz3/w$e$a;-><init>()V

    .line 23
    .line 24
    .line 25
    sget-object v7, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 26
    .line 27
    sget-object v9, LUf/l0;->e:LUf/l0;

    .line 28
    .line 29
    new-instance v12, Lz3/w$f$a;

    .line 30
    .line 31
    invoke-direct {v12}, Lz3/w$f$a;-><init>()V

    .line 32
    .line 33
    .line 34
    sget-object v19, Lz3/w$h;->d:Lz3/w$h;

    .line 35
    .line 36
    sget-object v3, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    .line 37
    .line 38
    iget-object v2, v1, Lz3/w$e$a;->b:Landroid/net/Uri;

    .line 39
    .line 40
    const/4 v13, 0x1

    .line 41
    if-eqz v2, :cond_1

    .line 42
    .line 43
    iget-object v2, v1, Lz3/w$e$a;->a:Ljava/util/UUID;

    .line 44
    .line 45
    if-eqz v2, :cond_0

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    const/4 v2, 0x0

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    :goto_0
    move v2, v13

    .line 51
    :goto_1
    invoke-static {v2}, LF3/m;->y(Z)V

    .line 52
    .line 53
    .line 54
    const/4 v2, 0x0

    .line 55
    move-object v4, v2

    .line 56
    if-eqz v3, :cond_3

    .line 57
    .line 58
    new-instance v2, Lz3/w$g;

    .line 59
    .line 60
    iget-object v5, v1, Lz3/w$e$a;->a:Ljava/util/UUID;

    .line 61
    .line 62
    if-eqz v5, :cond_2

    .line 63
    .line 64
    new-instance v4, Lz3/w$e;

    .line 65
    .line 66
    invoke-direct {v4, v1}, Lz3/w$e;-><init>(Lz3/w$e$a;)V

    .line 67
    .line 68
    .line 69
    :cond_2
    move-object v5, v4

    .line 70
    const/4 v8, 0x0

    .line 71
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    const/4 v4, 0x0

    .line 77
    const/4 v6, 0x0

    .line 78
    invoke-direct/range {v2 .. v11}, Lz3/w$g;-><init>(Landroid/net/Uri;Ljava/lang/String;Lz3/w$e;Lz3/w$a;Ljava/util/List;Ljava/lang/String;LUf/E;J)V

    .line 79
    .line 80
    .line 81
    move-object/from16 v16, v2

    .line 82
    .line 83
    :goto_2
    move v1, v13

    .line 84
    goto :goto_3

    .line 85
    :cond_3
    move-object/from16 v16, v4

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :goto_3
    new-instance v13, Lz3/w;

    .line 89
    .line 90
    new-instance v15, Lz3/w$d;

    .line 91
    .line 92
    invoke-direct {v15, v0}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 93
    .line 94
    .line 95
    new-instance v0, Lz3/w$f;

    .line 96
    .line 97
    invoke-direct {v0, v12}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 98
    .line 99
    .line 100
    sget-object v18, Lz3/y;->L:Lz3/y;

    .line 101
    .line 102
    const-string v14, "androidx.media3.common.Timeline"

    .line 103
    .line 104
    move-object/from16 v17, v0

    .line 105
    .line 106
    invoke-direct/range {v13 .. v19}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 107
    .line 108
    .line 109
    sput-object v13, Lz3/M$d;->t:Lz3/w;

    .line 110
    .line 111
    const/16 v0, 0x24

    .line 112
    .line 113
    invoke-static {v1, v0}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    sput-object v1, Lz3/M$d;->u:Ljava/lang/String;

    .line 118
    .line 119
    const/4 v1, 0x2

    .line 120
    invoke-static {v1, v0}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    sput-object v1, Lz3/M$d;->v:Ljava/lang/String;

    .line 125
    .line 126
    const/4 v1, 0x3

    .line 127
    invoke-static {v1, v0}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    sput-object v1, Lz3/M$d;->w:Ljava/lang/String;

    .line 132
    .line 133
    const/4 v1, 0x4

    .line 134
    invoke-static {v1, v0}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    sput-object v1, Lz3/M$d;->x:Ljava/lang/String;

    .line 139
    .line 140
    const/4 v1, 0x5

    .line 141
    invoke-static {v1, v0}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    sput-object v1, Lz3/M$d;->y:Ljava/lang/String;

    .line 146
    .line 147
    const/4 v1, 0x6

    .line 148
    invoke-static {v1, v0}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    sput-object v1, Lz3/M$d;->z:Ljava/lang/String;

    .line 153
    .line 154
    const/4 v1, 0x7

    .line 155
    invoke-static {v1, v0}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    sput-object v1, Lz3/M$d;->A:Ljava/lang/String;

    .line 160
    .line 161
    const/16 v1, 0x8

    .line 162
    .line 163
    invoke-static {v1, v0}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    sput-object v1, Lz3/M$d;->B:Ljava/lang/String;

    .line 168
    .line 169
    const/16 v1, 0x9

    .line 170
    .line 171
    invoke-static {v1, v0}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    sput-object v1, Lz3/M$d;->C:Ljava/lang/String;

    .line 176
    .line 177
    const/16 v1, 0xa

    .line 178
    .line 179
    invoke-static {v1, v0}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v1

    .line 183
    sput-object v1, Lz3/M$d;->D:Ljava/lang/String;

    .line 184
    .line 185
    const/16 v1, 0xb

    .line 186
    .line 187
    invoke-static {v1, v0}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v1

    .line 191
    sput-object v1, Lz3/M$d;->E:Ljava/lang/String;

    .line 192
    .line 193
    const/16 v1, 0xc

    .line 194
    .line 195
    invoke-static {v1, v0}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    sput-object v1, Lz3/M$d;->F:Ljava/lang/String;

    .line 200
    .line 201
    const/16 v1, 0xd

    .line 202
    .line 203
    invoke-static {v1, v0}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    sput-object v1, Lz3/M$d;->G:Ljava/lang/String;

    .line 208
    .line 209
    const/16 v1, 0xe

    .line 210
    .line 211
    invoke-static {v1, v0}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    sput-object v0, Lz3/M$d;->H:Ljava/lang/String;

    .line 216
    .line 217
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, LUf/l0;->e:LUf/l0;

    .line 5
    .line 6
    iput-object v0, p0, Lz3/M$d;->e:LUf/E;

    .line 7
    .line 8
    sget-object v0, Lz3/M$d;->r:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object v0, p0, Lz3/M$d;->a:Ljava/lang/Object;

    .line 11
    .line 12
    sget-object v0, Lz3/M$d;->t:Lz3/w;

    .line 13
    .line 14
    iput-object v0, p0, Lz3/M$d;->c:Lz3/w;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lz3/M$d;->k:Lz3/w$f;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public final b(Ljava/lang/Object;Lz3/w;LBd/c;JJJZZLz3/w$f;JJIIJ)V
    .locals 23

    .line 1
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 2
    .line 3
    sget-object v22, LUf/l0;->e:LUf/l0;

    .line 4
    .line 5
    move-object/from16 v1, p0

    .line 6
    .line 7
    move-object/from16 v2, p1

    .line 8
    .line 9
    move-object/from16 v3, p2

    .line 10
    .line 11
    move-object/from16 v4, p3

    .line 12
    .line 13
    move-wide/from16 v5, p4

    .line 14
    .line 15
    move-wide/from16 v7, p6

    .line 16
    .line 17
    move-wide/from16 v9, p8

    .line 18
    .line 19
    move/from16 v11, p10

    .line 20
    .line 21
    move/from16 v12, p11

    .line 22
    .line 23
    move-object/from16 v13, p12

    .line 24
    .line 25
    move-wide/from16 v14, p13

    .line 26
    .line 27
    move-wide/from16 v16, p15

    .line 28
    .line 29
    move/from16 v18, p17

    .line 30
    .line 31
    move/from16 v19, p18

    .line 32
    .line 33
    move-wide/from16 v20, p19

    .line 34
    .line 35
    invoke-virtual/range {v1 .. v22}, Lz3/M$d;->c(Ljava/lang/Object;Lz3/w;LBd/c;JJJZZLz3/w$f;JJIIJLUf/E;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final c(Ljava/lang/Object;Lz3/w;LBd/c;JJJZZLz3/w$f;JJIIJLUf/E;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lz3/M$d;->a:Ljava/lang/Object;

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    move-object p1, p2

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    sget-object p1, Lz3/M$d;->t:Lz3/w;

    .line 8
    .line 9
    :goto_0
    iput-object p1, p0, Lz3/M$d;->c:Lz3/w;

    .line 10
    .line 11
    if-eqz p2, :cond_1

    .line 12
    .line 13
    iget-object p1, p2, Lz3/w;->b:Lz3/w$g;

    .line 14
    .line 15
    :cond_1
    const/4 p1, 0x0

    .line 16
    iput-object p1, p0, Lz3/M$d;->b:Ljava/lang/Object;

    .line 17
    .line 18
    iput-object p3, p0, Lz3/M$d;->d:LBd/c;

    .line 19
    .line 20
    iput-wide p4, p0, Lz3/M$d;->f:J

    .line 21
    .line 22
    iput-wide p6, p0, Lz3/M$d;->g:J

    .line 23
    .line 24
    iput-wide p8, p0, Lz3/M$d;->h:J

    .line 25
    .line 26
    iput-boolean p10, p0, Lz3/M$d;->i:Z

    .line 27
    .line 28
    iput-boolean p11, p0, Lz3/M$d;->j:Z

    .line 29
    .line 30
    iput-object p12, p0, Lz3/M$d;->k:Lz3/w$f;

    .line 31
    .line 32
    iput-wide p13, p0, Lz3/M$d;->m:J

    .line 33
    .line 34
    move-wide p1, p15

    .line 35
    iput-wide p1, p0, Lz3/M$d;->n:J

    .line 36
    .line 37
    move/from16 p1, p17

    .line 38
    .line 39
    iput p1, p0, Lz3/M$d;->o:I

    .line 40
    .line 41
    move/from16 p1, p18

    .line 42
    .line 43
    iput p1, p0, Lz3/M$d;->p:I

    .line 44
    .line 45
    move-wide/from16 p1, p19

    .line 46
    .line 47
    iput-wide p1, p0, Lz3/M$d;->q:J

    .line 48
    .line 49
    const/4 p1, 0x0

    .line 50
    iput-boolean p1, p0, Lz3/M$d;->l:Z

    .line 51
    .line 52
    move-object/from16 p1, p21

    .line 53
    .line 54
    iput-object p1, p0, Lz3/M$d;->e:LUf/E;

    .line 55
    .line 56
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto/16 :goto_0

    .line 4
    .line 5
    :cond_0
    if-eqz p1, :cond_2

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-class v1, Lz3/M$d;

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_1

    .line 18
    .line 19
    goto/16 :goto_1

    .line 20
    .line 21
    :cond_1
    check-cast p1, Lz3/M$d;

    .line 22
    .line 23
    iget-object v0, p0, Lz3/M$d;->a:Ljava/lang/Object;

    .line 24
    .line 25
    iget-object v1, p1, Lz3/M$d;->a:Ljava/lang/Object;

    .line 26
    .line 27
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_2

    .line 32
    .line 33
    iget-object v0, p0, Lz3/M$d;->c:Lz3/w;

    .line 34
    .line 35
    iget-object v1, p1, Lz3/M$d;->c:Lz3/w;

    .line 36
    .line 37
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    iget-object v0, p0, Lz3/M$d;->d:LBd/c;

    .line 44
    .line 45
    iget-object v1, p1, Lz3/M$d;->d:LBd/c;

    .line 46
    .line 47
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_2

    .line 52
    .line 53
    iget-object v0, p0, Lz3/M$d;->k:Lz3/w$f;

    .line 54
    .line 55
    iget-object v1, p1, Lz3/M$d;->k:Lz3/w$f;

    .line 56
    .line 57
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_2

    .line 62
    .line 63
    iget-wide v0, p0, Lz3/M$d;->f:J

    .line 64
    .line 65
    iget-wide v2, p1, Lz3/M$d;->f:J

    .line 66
    .line 67
    cmp-long v0, v0, v2

    .line 68
    .line 69
    if-nez v0, :cond_2

    .line 70
    .line 71
    iget-wide v0, p0, Lz3/M$d;->g:J

    .line 72
    .line 73
    iget-wide v2, p1, Lz3/M$d;->g:J

    .line 74
    .line 75
    cmp-long v0, v0, v2

    .line 76
    .line 77
    if-nez v0, :cond_2

    .line 78
    .line 79
    iget-wide v0, p0, Lz3/M$d;->h:J

    .line 80
    .line 81
    iget-wide v2, p1, Lz3/M$d;->h:J

    .line 82
    .line 83
    cmp-long v0, v0, v2

    .line 84
    .line 85
    if-nez v0, :cond_2

    .line 86
    .line 87
    iget-boolean v0, p0, Lz3/M$d;->i:Z

    .line 88
    .line 89
    iget-boolean v1, p1, Lz3/M$d;->i:Z

    .line 90
    .line 91
    if-ne v0, v1, :cond_2

    .line 92
    .line 93
    iget-boolean v0, p0, Lz3/M$d;->j:Z

    .line 94
    .line 95
    iget-boolean v1, p1, Lz3/M$d;->j:Z

    .line 96
    .line 97
    if-ne v0, v1, :cond_2

    .line 98
    .line 99
    iget-boolean v0, p0, Lz3/M$d;->l:Z

    .line 100
    .line 101
    iget-boolean v1, p1, Lz3/M$d;->l:Z

    .line 102
    .line 103
    if-ne v0, v1, :cond_2

    .line 104
    .line 105
    iget-wide v0, p0, Lz3/M$d;->m:J

    .line 106
    .line 107
    iget-wide v2, p1, Lz3/M$d;->m:J

    .line 108
    .line 109
    cmp-long v0, v0, v2

    .line 110
    .line 111
    if-nez v0, :cond_2

    .line 112
    .line 113
    iget-wide v0, p0, Lz3/M$d;->n:J

    .line 114
    .line 115
    iget-wide v2, p1, Lz3/M$d;->n:J

    .line 116
    .line 117
    cmp-long v0, v0, v2

    .line 118
    .line 119
    if-nez v0, :cond_2

    .line 120
    .line 121
    iget v0, p0, Lz3/M$d;->o:I

    .line 122
    .line 123
    iget v1, p1, Lz3/M$d;->o:I

    .line 124
    .line 125
    if-ne v0, v1, :cond_2

    .line 126
    .line 127
    iget v0, p0, Lz3/M$d;->p:I

    .line 128
    .line 129
    iget v1, p1, Lz3/M$d;->p:I

    .line 130
    .line 131
    if-ne v0, v1, :cond_2

    .line 132
    .line 133
    iget-wide v0, p0, Lz3/M$d;->q:J

    .line 134
    .line 135
    iget-wide v2, p1, Lz3/M$d;->q:J

    .line 136
    .line 137
    cmp-long v0, v0, v2

    .line 138
    .line 139
    if-nez v0, :cond_2

    .line 140
    .line 141
    iget-object p0, p0, Lz3/M$d;->e:LUf/E;

    .line 142
    .line 143
    iget-object p1, p1, Lz3/M$d;->e:LUf/E;

    .line 144
    .line 145
    invoke-virtual {p0, p1}, LUf/E;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result p0

    .line 149
    if-eqz p0, :cond_2

    .line 150
    .line 151
    :goto_0
    const/4 p0, 0x1

    .line 152
    return p0

    .line 153
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 154
    return p0
.end method

.method public final hashCode()I
    .locals 6

    .line 1
    iget-object v0, p0, Lz3/M$d;->a:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit16 v0, v0, 0xd9

    .line 8
    .line 9
    mul-int/lit8 v0, v0, 0x1f

    .line 10
    .line 11
    iget-object v1, p0, Lz3/M$d;->c:Lz3/w;

    .line 12
    .line 13
    invoke-virtual {v1}, Lz3/w;->hashCode()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    add-int/2addr v1, v0

    .line 18
    mul-int/lit8 v1, v1, 0x1f

    .line 19
    .line 20
    iget-object v0, p0, Lz3/M$d;->d:LBd/c;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    move v0, v2

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    :goto_0
    add-int/2addr v1, v0

    .line 32
    mul-int/lit8 v1, v1, 0x1f

    .line 33
    .line 34
    iget-object v0, p0, Lz3/M$d;->k:Lz3/w$f;

    .line 35
    .line 36
    if-nez v0, :cond_1

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_1
    invoke-virtual {v0}, Lz3/w$f;->hashCode()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    :goto_1
    add-int/2addr v1, v2

    .line 44
    mul-int/lit8 v1, v1, 0x1f

    .line 45
    .line 46
    iget-wide v2, p0, Lz3/M$d;->f:J

    .line 47
    .line 48
    const/16 v0, 0x20

    .line 49
    .line 50
    ushr-long v4, v2, v0

    .line 51
    .line 52
    xor-long/2addr v2, v4

    .line 53
    long-to-int v2, v2

    .line 54
    add-int/2addr v1, v2

    .line 55
    mul-int/lit8 v1, v1, 0x1f

    .line 56
    .line 57
    iget-wide v2, p0, Lz3/M$d;->g:J

    .line 58
    .line 59
    ushr-long v4, v2, v0

    .line 60
    .line 61
    xor-long/2addr v2, v4

    .line 62
    long-to-int v2, v2

    .line 63
    add-int/2addr v1, v2

    .line 64
    mul-int/lit8 v1, v1, 0x1f

    .line 65
    .line 66
    iget-wide v2, p0, Lz3/M$d;->h:J

    .line 67
    .line 68
    ushr-long v4, v2, v0

    .line 69
    .line 70
    xor-long/2addr v2, v4

    .line 71
    long-to-int v2, v2

    .line 72
    add-int/2addr v1, v2

    .line 73
    mul-int/lit8 v1, v1, 0x1f

    .line 74
    .line 75
    iget-boolean v2, p0, Lz3/M$d;->i:Z

    .line 76
    .line 77
    add-int/2addr v1, v2

    .line 78
    mul-int/lit8 v1, v1, 0x1f

    .line 79
    .line 80
    iget-boolean v2, p0, Lz3/M$d;->j:Z

    .line 81
    .line 82
    add-int/2addr v1, v2

    .line 83
    mul-int/lit8 v1, v1, 0x1f

    .line 84
    .line 85
    iget-boolean v2, p0, Lz3/M$d;->l:Z

    .line 86
    .line 87
    add-int/2addr v1, v2

    .line 88
    mul-int/lit8 v1, v1, 0x1f

    .line 89
    .line 90
    iget-wide v2, p0, Lz3/M$d;->m:J

    .line 91
    .line 92
    ushr-long v4, v2, v0

    .line 93
    .line 94
    xor-long/2addr v2, v4

    .line 95
    long-to-int v2, v2

    .line 96
    add-int/2addr v1, v2

    .line 97
    mul-int/lit8 v1, v1, 0x1f

    .line 98
    .line 99
    iget-wide v2, p0, Lz3/M$d;->n:J

    .line 100
    .line 101
    ushr-long v4, v2, v0

    .line 102
    .line 103
    xor-long/2addr v2, v4

    .line 104
    long-to-int v2, v2

    .line 105
    add-int/2addr v1, v2

    .line 106
    mul-int/lit8 v1, v1, 0x1f

    .line 107
    .line 108
    iget v2, p0, Lz3/M$d;->o:I

    .line 109
    .line 110
    add-int/2addr v1, v2

    .line 111
    mul-int/lit8 v1, v1, 0x1f

    .line 112
    .line 113
    iget v2, p0, Lz3/M$d;->p:I

    .line 114
    .line 115
    add-int/2addr v1, v2

    .line 116
    mul-int/lit8 v1, v1, 0x1f

    .line 117
    .line 118
    iget-wide v2, p0, Lz3/M$d;->q:J

    .line 119
    .line 120
    ushr-long v4, v2, v0

    .line 121
    .line 122
    xor-long/2addr v2, v4

    .line 123
    long-to-int v0, v2

    .line 124
    add-int/2addr v1, v0

    .line 125
    mul-int/lit8 v1, v1, 0x1f

    .line 126
    .line 127
    iget-object p0, p0, Lz3/M$d;->e:LUf/E;

    .line 128
    .line 129
    invoke-virtual {p0}, LUf/E;->hashCode()I

    .line 130
    .line 131
    .line 132
    move-result p0

    .line 133
    add-int/2addr p0, v1

    .line 134
    return p0
.end method
