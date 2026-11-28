.class public final Li6/g$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li6/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public b:Li6/c;

.field public c:Ljava/lang/Object;

.field public d:Lk6/a;

.field public e:Ljava/lang/String;

.field public f:Lj6/c;

.field public g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Ll6/c;",
            ">;"
        }
    .end annotation
.end field

.field public h:Lm6/c$a;

.field public final i:Ljk/t$a;

.field public final j:Ljava/util/LinkedHashMap;

.field public final k:Z

.field public l:Ljava/lang/Boolean;

.field public final m:Z

.field public n:Li6/l$a;

.field public o:Ljava/lang/Integer;

.field public p:Landroid/graphics/drawable/ColorDrawable;

.field public q:Ljava/lang/Integer;

.field public r:Landroid/graphics/drawable/ColorDrawable;

.field public s:Lj6/h;

.field public t:Lj6/f;

.field public u:Landroidx/lifecycle/u;

.field public v:Lj6/h;

.field public w:Lj6/f;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Li6/g$a;->a:Landroid/content/Context;

    .line 3
    sget-object p1, Ln6/f;->a:Li6/c;

    .line 4
    iput-object p1, p0, Li6/g$a;->b:Li6/c;

    const/4 p1, 0x0

    .line 5
    iput-object p1, p0, Li6/g$a;->c:Ljava/lang/Object;

    .line 6
    iput-object p1, p0, Li6/g$a;->d:Lk6/a;

    .line 7
    iput-object p1, p0, Li6/g$a;->e:Ljava/lang/String;

    .line 8
    iput-object p1, p0, Li6/g$a;->f:Lj6/c;

    .line 9
    sget-object v0, Lbi/x;->a:Lbi/x;

    iput-object v0, p0, Li6/g$a;->g:Ljava/util/List;

    .line 10
    iput-object p1, p0, Li6/g$a;->h:Lm6/c$a;

    .line 11
    iput-object p1, p0, Li6/g$a;->i:Ljk/t$a;

    .line 12
    iput-object p1, p0, Li6/g$a;->j:Ljava/util/LinkedHashMap;

    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p0, Li6/g$a;->k:Z

    .line 14
    iput-object p1, p0, Li6/g$a;->l:Ljava/lang/Boolean;

    .line 15
    iput-boolean v0, p0, Li6/g$a;->m:Z

    .line 16
    iput-object p1, p0, Li6/g$a;->n:Li6/l$a;

    .line 17
    iput-object p1, p0, Li6/g$a;->o:Ljava/lang/Integer;

    .line 18
    iput-object p1, p0, Li6/g$a;->p:Landroid/graphics/drawable/ColorDrawable;

    .line 19
    iput-object p1, p0, Li6/g$a;->q:Ljava/lang/Integer;

    .line 20
    iput-object p1, p0, Li6/g$a;->r:Landroid/graphics/drawable/ColorDrawable;

    .line 21
    iput-object p1, p0, Li6/g$a;->s:Lj6/h;

    .line 22
    iput-object p1, p0, Li6/g$a;->t:Lj6/f;

    .line 23
    iput-object p1, p0, Li6/g$a;->u:Landroidx/lifecycle/u;

    .line 24
    iput-object p1, p0, Li6/g$a;->v:Lj6/h;

    .line 25
    iput-object p1, p0, Li6/g$a;->w:Lj6/f;

    return-void
.end method

.method public constructor <init>(Li6/g;Landroid/content/Context;)V
    .locals 3

    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    iput-object p2, p0, Li6/g$a;->a:Landroid/content/Context;

    .line 28
    iget-object v0, p1, Li6/g;->E:Li6/c;

    .line 29
    iput-object v0, p0, Li6/g$a;->b:Li6/c;

    .line 30
    iget-object v0, p1, Li6/g;->b:Ljava/lang/Object;

    iput-object v0, p0, Li6/g$a;->c:Ljava/lang/Object;

    .line 31
    iget-object v0, p1, Li6/g;->c:Lk6/a;

    iput-object v0, p0, Li6/g$a;->d:Lk6/a;

    .line 32
    iget-object v0, p1, Li6/g;->d:Ljava/lang/String;

    iput-object v0, p0, Li6/g$a;->e:Ljava/lang/String;

    .line 33
    iget-object v0, p1, Li6/g;->D:Li6/d;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    iget-object v1, v0, Li6/d;->d:Lj6/c;

    iput-object v1, p0, Li6/g$a;->f:Lj6/c;

    .line 35
    iget-object v1, p1, Li6/g;->g:Ljava/util/List;

    iput-object v1, p0, Li6/g$a;->g:Ljava/util/List;

    .line 36
    iget-object v1, v0, Li6/d;->c:Lm6/c$a;

    iput-object v1, p0, Li6/g$a;->h:Lm6/c$a;

    .line 37
    iget-object v1, p1, Li6/g;->i:Ljk/t;

    invoke-virtual {v1}, Ljk/t;->f()Ljk/t$a;

    move-result-object v1

    iput-object v1, p0, Li6/g$a;->i:Ljk/t$a;

    .line 38
    iget-object v1, p1, Li6/g;->j:Li6/p;

    iget-object v1, v1, Li6/p;->a:Ljava/util/Map;

    .line 39
    invoke-static {v1}, Lbi/H;->B(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v1

    iput-object v1, p0, Li6/g$a;->j:Ljava/util/LinkedHashMap;

    .line 40
    iget-boolean v1, p1, Li6/g;->k:Z

    iput-boolean v1, p0, Li6/g$a;->k:Z

    .line 41
    iget-object v1, v0, Li6/d;->e:Ljava/lang/Boolean;

    iput-object v1, p0, Li6/g$a;->l:Ljava/lang/Boolean;

    .line 42
    iget-boolean v1, p1, Li6/g;->n:Z

    iput-boolean v1, p0, Li6/g$a;->m:Z

    .line 43
    iget-object v1, p1, Li6/g;->y:Li6/l;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    new-instance v2, Li6/l$a;

    invoke-direct {v2, v1}, Li6/l$a;-><init>(Li6/l;)V

    .line 45
    iput-object v2, p0, Li6/g$a;->n:Li6/l$a;

    .line 46
    iget-object v1, p1, Li6/g;->z:Ljava/lang/Integer;

    iput-object v1, p0, Li6/g$a;->o:Ljava/lang/Integer;

    .line 47
    iget-object v1, p1, Li6/g;->A:Landroid/graphics/drawable/ColorDrawable;

    iput-object v1, p0, Li6/g$a;->p:Landroid/graphics/drawable/ColorDrawable;

    .line 48
    iget-object v1, p1, Li6/g;->B:Ljava/lang/Integer;

    iput-object v1, p0, Li6/g$a;->q:Ljava/lang/Integer;

    .line 49
    iget-object v1, p1, Li6/g;->C:Landroid/graphics/drawable/ColorDrawable;

    iput-object v1, p0, Li6/g$a;->r:Landroid/graphics/drawable/ColorDrawable;

    .line 50
    iget-object v1, v0, Li6/d;->a:Lj6/h;

    iput-object v1, p0, Li6/g$a;->s:Lj6/h;

    .line 51
    iget-object v0, v0, Li6/d;->b:Lj6/f;

    iput-object v0, p0, Li6/g$a;->t:Lj6/f;

    .line 52
    iget-object v0, p1, Li6/g;->a:Landroid/content/Context;

    if-ne v0, p2, :cond_0

    .line 53
    iget-object p2, p1, Li6/g;->v:Landroidx/lifecycle/u;

    iput-object p2, p0, Li6/g$a;->u:Landroidx/lifecycle/u;

    .line 54
    iget-object p2, p1, Li6/g;->w:Lj6/h;

    iput-object p2, p0, Li6/g$a;->v:Lj6/h;

    .line 55
    iget-object p1, p1, Li6/g;->x:Lj6/f;

    iput-object p1, p0, Li6/g$a;->w:Lj6/f;

    return-void

    :cond_0
    const/4 p1, 0x0

    .line 56
    iput-object p1, p0, Li6/g$a;->u:Landroidx/lifecycle/u;

    .line 57
    iput-object p1, p0, Li6/g$a;->v:Lj6/h;

    .line 58
    iput-object p1, p0, Li6/g$a;->w:Lj6/f;

    return-void
.end method

.method public static d(Li6/g$a;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 2

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    iget-object v1, p0, Li6/g$a;->n:Li6/l$a;

    .line 10
    .line 11
    if-nez v1, :cond_1

    .line 12
    .line 13
    new-instance v1, Li6/l$a;

    .line 14
    .line 15
    invoke-direct {v1}, Li6/l$a;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, Li6/g$a;->n:Li6/l$a;

    .line 19
    .line 20
    :cond_1
    new-instance p0, Li6/l$b;

    .line 21
    .line 22
    invoke-direct {p0, p2, v0}, Li6/l$b;-><init>(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    iget-object p2, v1, Li6/l$a;->a:Ljava/util/LinkedHashMap;

    .line 26
    .line 27
    invoke-interface {p2, p1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final a()Li6/g;
    .locals 35

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Li6/g$a;->c:Ljava/lang/Object;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    sget-object v1, Li6/i;->a:Li6/i;

    .line 8
    .line 9
    :cond_0
    move-object v4, v1

    .line 10
    iget-object v5, v0, Li6/g$a;->d:Lk6/a;

    .line 11
    .line 12
    iget-object v6, v0, Li6/g$a;->e:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v1, v0, Li6/g$a;->b:Li6/c;

    .line 15
    .line 16
    iget-object v7, v1, Li6/c;->g:Landroid/graphics/Bitmap$Config;

    .line 17
    .line 18
    iget-object v2, v0, Li6/g$a;->f:Lj6/c;

    .line 19
    .line 20
    if-nez v2, :cond_1

    .line 21
    .line 22
    iget-object v2, v1, Li6/c;->f:Lj6/c;

    .line 23
    .line 24
    :cond_1
    move-object v8, v2

    .line 25
    iget-object v9, v0, Li6/g$a;->g:Ljava/util/List;

    .line 26
    .line 27
    iget-object v2, v0, Li6/g$a;->h:Lm6/c$a;

    .line 28
    .line 29
    if-nez v2, :cond_2

    .line 30
    .line 31
    iget-object v2, v1, Li6/c;->e:Lm6/b$a;

    .line 32
    .line 33
    :cond_2
    move-object v10, v2

    .line 34
    iget-object v1, v0, Li6/g$a;->i:Ljk/t$a;

    .line 35
    .line 36
    if-eqz v1, :cond_3

    .line 37
    .line 38
    invoke-virtual {v1}, Ljk/t$a;->e()Ljk/t;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    goto :goto_0

    .line 43
    :cond_3
    const/4 v1, 0x0

    .line 44
    :goto_0
    if-nez v1, :cond_4

    .line 45
    .line 46
    sget-object v1, Ln6/g;->c:Ljk/t;

    .line 47
    .line 48
    :goto_1
    move-object v11, v1

    .line 49
    goto :goto_2

    .line 50
    :cond_4
    sget-object v3, Ln6/g;->a:[Landroid/graphics/Bitmap$Config;

    .line 51
    .line 52
    goto :goto_1

    .line 53
    :goto_2
    iget-object v1, v0, Li6/g$a;->j:Ljava/util/LinkedHashMap;

    .line 54
    .line 55
    if-eqz v1, :cond_5

    .line 56
    .line 57
    new-instance v3, Li6/p;

    .line 58
    .line 59
    invoke-static {v1}, Ln6/b;->b(Ljava/util/Map;)Ljava/util/Map;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-direct {v3, v1}, Li6/p;-><init>(Ljava/util/Map;)V

    .line 64
    .line 65
    .line 66
    goto :goto_3

    .line 67
    :cond_5
    const/4 v3, 0x0

    .line 68
    :goto_3
    if-nez v3, :cond_6

    .line 69
    .line 70
    sget-object v3, Li6/p;->b:Li6/p;

    .line 71
    .line 72
    :cond_6
    move-object v12, v3

    .line 73
    iget-object v1, v0, Li6/g$a;->l:Ljava/lang/Boolean;

    .line 74
    .line 75
    if-eqz v1, :cond_7

    .line 76
    .line 77
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    :goto_4
    move v14, v1

    .line 82
    goto :goto_5

    .line 83
    :cond_7
    iget-object v1, v0, Li6/g$a;->b:Li6/c;

    .line 84
    .line 85
    iget-boolean v1, v1, Li6/c;->h:Z

    .line 86
    .line 87
    goto :goto_4

    .line 88
    :goto_5
    iget-object v1, v0, Li6/g$a;->b:Li6/c;

    .line 89
    .line 90
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 91
    .line 92
    .line 93
    iget-object v1, v0, Li6/g$a;->b:Li6/c;

    .line 94
    .line 95
    iget-object v3, v1, Li6/c;->i:Li6/b;

    .line 96
    .line 97
    iget-object v13, v1, Li6/c;->j:Li6/b;

    .line 98
    .line 99
    iget-object v15, v1, Li6/c;->k:Li6/b;

    .line 100
    .line 101
    iget-object v2, v1, Li6/c;->a:LOj/e;

    .line 102
    .line 103
    move-object/from16 v20, v2

    .line 104
    .line 105
    iget-object v2, v1, Li6/c;->b:LNj/C;

    .line 106
    .line 107
    move-object/from16 v21, v2

    .line 108
    .line 109
    iget-object v2, v1, Li6/c;->c:LNj/C;

    .line 110
    .line 111
    iget-object v1, v1, Li6/c;->d:LNj/C;

    .line 112
    .line 113
    move-object/from16 v23, v1

    .line 114
    .line 115
    iget-object v1, v0, Li6/g$a;->u:Landroidx/lifecycle/u;

    .line 116
    .line 117
    move-object/from16 v17, v1

    .line 118
    .line 119
    iget-object v1, v0, Li6/g$a;->a:Landroid/content/Context;

    .line 120
    .line 121
    move-object/from16 v22, v2

    .line 122
    .line 123
    if-nez v17, :cond_c

    .line 124
    .line 125
    iget-object v2, v0, Li6/g$a;->d:Lk6/a;

    .line 126
    .line 127
    move-object/from16 v18, v3

    .line 128
    .line 129
    instance-of v3, v2, Lk6/b;

    .line 130
    .line 131
    if-eqz v3, :cond_8

    .line 132
    .line 133
    check-cast v2, Lk6/b;

    .line 134
    .line 135
    invoke-interface {v2}, Lk6/b;->getView()Landroid/view/View;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 140
    .line 141
    .line 142
    move-result-object v2

    .line 143
    goto :goto_6

    .line 144
    :cond_8
    move-object v2, v1

    .line 145
    :goto_6
    instance-of v3, v2, Landroidx/lifecycle/C;

    .line 146
    .line 147
    if-eqz v3, :cond_9

    .line 148
    .line 149
    check-cast v2, Landroidx/lifecycle/C;

    .line 150
    .line 151
    invoke-interface {v2}, Landroidx/lifecycle/C;->getLifecycle()Landroidx/lifecycle/u;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    goto :goto_7

    .line 156
    :cond_9
    instance-of v3, v2, Landroid/content/ContextWrapper;

    .line 157
    .line 158
    if-nez v3, :cond_b

    .line 159
    .line 160
    const/4 v2, 0x0

    .line 161
    :goto_7
    if-nez v2, :cond_a

    .line 162
    .line 163
    sget-object v2, Li6/f;->b:Li6/f;

    .line 164
    .line 165
    :cond_a
    move-object/from16 v24, v2

    .line 166
    .line 167
    goto :goto_8

    .line 168
    :cond_b
    check-cast v2, Landroid/content/ContextWrapper;

    .line 169
    .line 170
    invoke-virtual {v2}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 171
    .line 172
    .line 173
    move-result-object v2

    .line 174
    goto :goto_6

    .line 175
    :cond_c
    move-object/from16 v18, v3

    .line 176
    .line 177
    move-object/from16 v24, v17

    .line 178
    .line 179
    :goto_8
    iget-object v2, v0, Li6/g$a;->s:Lj6/h;

    .line 180
    .line 181
    if-nez v2, :cond_10

    .line 182
    .line 183
    iget-object v2, v0, Li6/g$a;->v:Lj6/h;

    .line 184
    .line 185
    if-nez v2, :cond_10

    .line 186
    .line 187
    iget-object v2, v0, Li6/g$a;->d:Lk6/a;

    .line 188
    .line 189
    instance-of v3, v2, Lk6/b;

    .line 190
    .line 191
    if-eqz v3, :cond_f

    .line 192
    .line 193
    check-cast v2, Lk6/b;

    .line 194
    .line 195
    invoke-interface {v2}, Lk6/b;->getView()Landroid/view/View;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    instance-of v2, v1, Landroid/widget/ImageView;

    .line 200
    .line 201
    if-eqz v2, :cond_e

    .line 202
    .line 203
    move-object v2, v1

    .line 204
    check-cast v2, Landroid/widget/ImageView;

    .line 205
    .line 206
    invoke-virtual {v2}, Landroid/widget/ImageView;->getScaleType()Landroid/widget/ImageView$ScaleType;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    sget-object v3, Landroid/widget/ImageView$ScaleType;->CENTER:Landroid/widget/ImageView$ScaleType;

    .line 211
    .line 212
    if-eq v2, v3, :cond_d

    .line 213
    .line 214
    sget-object v3, Landroid/widget/ImageView$ScaleType;->MATRIX:Landroid/widget/ImageView$ScaleType;

    .line 215
    .line 216
    if-ne v2, v3, :cond_e

    .line 217
    .line 218
    :cond_d
    sget-object v1, Lj6/g;->c:Lj6/g;

    .line 219
    .line 220
    new-instance v2, Lj6/d;

    .line 221
    .line 222
    invoke-direct {v2, v1}, Lj6/d;-><init>(Lj6/g;)V

    .line 223
    .line 224
    .line 225
    goto :goto_9

    .line 226
    :cond_e
    new-instance v2, Lj6/e;

    .line 227
    .line 228
    invoke-direct {v2, v1}, Lj6/e;-><init>(Landroid/view/View;)V

    .line 229
    .line 230
    .line 231
    goto :goto_9

    .line 232
    :cond_f
    new-instance v2, Lj6/b;

    .line 233
    .line 234
    invoke-direct {v2, v1}, Lj6/b;-><init>(Landroid/content/Context;)V

    .line 235
    .line 236
    .line 237
    :cond_10
    :goto_9
    move-object/from16 v25, v2

    .line 238
    .line 239
    iget-object v1, v0, Li6/g$a;->t:Lj6/f;

    .line 240
    .line 241
    if-nez v1, :cond_19

    .line 242
    .line 243
    iget-object v1, v0, Li6/g$a;->w:Lj6/f;

    .line 244
    .line 245
    if-nez v1, :cond_19

    .line 246
    .line 247
    iget-object v1, v0, Li6/g$a;->s:Lj6/h;

    .line 248
    .line 249
    instance-of v2, v1, Lj6/k;

    .line 250
    .line 251
    if-eqz v2, :cond_11

    .line 252
    .line 253
    check-cast v1, Lj6/k;

    .line 254
    .line 255
    goto :goto_a

    .line 256
    :cond_11
    const/4 v1, 0x0

    .line 257
    :goto_a
    if-eqz v1, :cond_12

    .line 258
    .line 259
    invoke-interface {v1}, Lj6/k;->getView()Landroid/view/View;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    if-nez v1, :cond_15

    .line 264
    .line 265
    :cond_12
    iget-object v1, v0, Li6/g$a;->d:Lk6/a;

    .line 266
    .line 267
    instance-of v2, v1, Lk6/b;

    .line 268
    .line 269
    if-eqz v2, :cond_13

    .line 270
    .line 271
    check-cast v1, Lk6/b;

    .line 272
    .line 273
    goto :goto_b

    .line 274
    :cond_13
    const/4 v1, 0x0

    .line 275
    :goto_b
    if-eqz v1, :cond_14

    .line 276
    .line 277
    invoke-interface {v1}, Lk6/b;->getView()Landroid/view/View;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    goto :goto_c

    .line 282
    :cond_14
    const/4 v1, 0x0

    .line 283
    :cond_15
    :goto_c
    instance-of v2, v1, Landroid/widget/ImageView;

    .line 284
    .line 285
    if-eqz v2, :cond_18

    .line 286
    .line 287
    check-cast v1, Landroid/widget/ImageView;

    .line 288
    .line 289
    sget-object v2, Ln6/g;->a:[Landroid/graphics/Bitmap$Config;

    .line 290
    .line 291
    invoke-virtual {v1}, Landroid/widget/ImageView;->getScaleType()Landroid/widget/ImageView$ScaleType;

    .line 292
    .line 293
    .line 294
    move-result-object v1

    .line 295
    if-nez v1, :cond_16

    .line 296
    .line 297
    const/4 v1, -0x1

    .line 298
    goto :goto_d

    .line 299
    :cond_16
    sget-object v2, Ln6/g$a;->b:[I

    .line 300
    .line 301
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 302
    .line 303
    .line 304
    move-result v1

    .line 305
    aget v1, v2, v1

    .line 306
    .line 307
    :goto_d
    const/4 v2, 0x1

    .line 308
    if-eq v1, v2, :cond_17

    .line 309
    .line 310
    const/4 v2, 0x2

    .line 311
    if-eq v1, v2, :cond_17

    .line 312
    .line 313
    const/4 v2, 0x3

    .line 314
    if-eq v1, v2, :cond_17

    .line 315
    .line 316
    const/4 v2, 0x4

    .line 317
    if-eq v1, v2, :cond_17

    .line 318
    .line 319
    sget-object v1, Lj6/f;->FILL:Lj6/f;

    .line 320
    .line 321
    goto :goto_e

    .line 322
    :cond_17
    sget-object v1, Lj6/f;->FIT:Lj6/f;

    .line 323
    .line 324
    goto :goto_e

    .line 325
    :cond_18
    sget-object v1, Lj6/f;->FIT:Lj6/f;

    .line 326
    .line 327
    :cond_19
    :goto_e
    move-object/from16 v26, v1

    .line 328
    .line 329
    iget-object v1, v0, Li6/g$a;->n:Li6/l$a;

    .line 330
    .line 331
    if-eqz v1, :cond_1a

    .line 332
    .line 333
    new-instance v2, Li6/l;

    .line 334
    .line 335
    iget-object v1, v1, Li6/l$a;->a:Ljava/util/LinkedHashMap;

    .line 336
    .line 337
    invoke-static {v1}, Ln6/b;->b(Ljava/util/Map;)Ljava/util/Map;

    .line 338
    .line 339
    .line 340
    move-result-object v1

    .line 341
    invoke-direct {v2, v1}, Li6/l;-><init>(Ljava/util/Map;)V

    .line 342
    .line 343
    .line 344
    goto :goto_f

    .line 345
    :cond_1a
    const/4 v2, 0x0

    .line 346
    :goto_f
    if-nez v2, :cond_1b

    .line 347
    .line 348
    sget-object v2, Li6/l;->b:Li6/l;

    .line 349
    .line 350
    :cond_1b
    move-object/from16 v27, v2

    .line 351
    .line 352
    iget-object v1, v0, Li6/g$a;->o:Ljava/lang/Integer;

    .line 353
    .line 354
    iget-object v2, v0, Li6/g$a;->p:Landroid/graphics/drawable/ColorDrawable;

    .line 355
    .line 356
    iget-object v3, v0, Li6/g$a;->q:Ljava/lang/Integer;

    .line 357
    .line 358
    move-object/from16 v28, v1

    .line 359
    .line 360
    iget-object v1, v0, Li6/g$a;->r:Landroid/graphics/drawable/ColorDrawable;

    .line 361
    .line 362
    new-instance v32, Li6/d;

    .line 363
    .line 364
    move-object/from16 v16, v1

    .line 365
    .line 366
    iget-object v1, v0, Li6/g$a;->s:Lj6/h;

    .line 367
    .line 368
    move-object/from16 v30, v1

    .line 369
    .line 370
    iget-object v1, v0, Li6/g$a;->t:Lj6/f;

    .line 371
    .line 372
    move-object/from16 v31, v1

    .line 373
    .line 374
    iget-object v1, v0, Li6/g$a;->h:Lm6/c$a;

    .line 375
    .line 376
    move-object/from16 v17, v1

    .line 377
    .line 378
    iget-object v1, v0, Li6/g$a;->f:Lj6/c;

    .line 379
    .line 380
    move-object/from16 v33, v1

    .line 381
    .line 382
    iget-object v1, v0, Li6/g$a;->l:Ljava/lang/Boolean;

    .line 383
    .line 384
    move-object/from16 v34, v1

    .line 385
    .line 386
    move-object/from16 v29, v32

    .line 387
    .line 388
    move-object/from16 v32, v17

    .line 389
    .line 390
    invoke-direct/range {v29 .. v34}, Li6/d;-><init>(Lj6/h;Lj6/f;Lm6/c$a;Lj6/c;Ljava/lang/Boolean;)V

    .line 391
    .line 392
    .line 393
    move-object/from16 v32, v29

    .line 394
    .line 395
    iget-object v1, v0, Li6/g$a;->b:Li6/c;

    .line 396
    .line 397
    move-object/from16 v29, v2

    .line 398
    .line 399
    new-instance v2, Li6/g;

    .line 400
    .line 401
    move-object/from16 v17, v18

    .line 402
    .line 403
    move-object/from16 v18, v13

    .line 404
    .line 405
    iget-boolean v13, v0, Li6/g$a;->k:Z

    .line 406
    .line 407
    move-object/from16 v33, v1

    .line 408
    .line 409
    iget-boolean v1, v0, Li6/g$a;->m:Z

    .line 410
    .line 411
    iget-object v0, v0, Li6/g$a;->a:Landroid/content/Context;

    .line 412
    .line 413
    move-object/from16 v19, v15

    .line 414
    .line 415
    const/4 v15, 0x0

    .line 416
    move-object/from16 v30, v3

    .line 417
    .line 418
    move-object/from16 v31, v16

    .line 419
    .line 420
    move-object v3, v0

    .line 421
    move/from16 v16, v1

    .line 422
    .line 423
    invoke-direct/range {v2 .. v33}, Li6/g;-><init>(Landroid/content/Context;Ljava/lang/Object;Lk6/a;Ljava/lang/String;Landroid/graphics/Bitmap$Config;Lj6/c;Ljava/util/List;Lm6/c$a;Ljk/t;Li6/p;ZZZZLi6/b;Li6/b;Li6/b;LNj/C;LNj/C;LNj/C;LNj/C;Landroidx/lifecycle/u;Lj6/h;Lj6/f;Li6/l;Ljava/lang/Integer;Landroid/graphics/drawable/ColorDrawable;Ljava/lang/Integer;Landroid/graphics/drawable/ColorDrawable;Li6/d;Li6/c;)V

    .line 424
    .line 425
    .line 426
    return-object v2
.end method

.method public final b(Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const/16 p1, 0x64

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 p1, 0x0

    .line 7
    :goto_0
    if-lez p1, :cond_1

    .line 8
    .line 9
    new-instance v0, Lm6/a$a;

    .line 10
    .line 11
    const/4 v1, 0x2

    .line 12
    invoke-direct {v0, p1, v1}, Lm6/a$a;-><init>(II)V

    .line 13
    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_1
    sget-object v0, Lm6/c$a;->a:Lm6/b$a;

    .line 17
    .line 18
    :goto_1
    iput-object v0, p0, Li6/g$a;->h:Lm6/c$a;

    .line 19
    .line 20
    return-void
.end method

.method public final c()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Li6/g$a;->u:Landroidx/lifecycle/u;

    .line 3
    .line 4
    iput-object v0, p0, Li6/g$a;->v:Lj6/h;

    .line 5
    .line 6
    iput-object v0, p0, Li6/g$a;->w:Lj6/f;

    .line 7
    .line 8
    return-void
.end method

.method public final e(II)V
    .locals 2

    .line 1
    new-instance v0, Lj6/g;

    .line 2
    .line 3
    new-instance v1, Lj6/a$a;

    .line 4
    .line 5
    invoke-direct {v1, p1}, Lj6/a$a;-><init>(I)V

    .line 6
    .line 7
    .line 8
    new-instance p1, Lj6/a$a;

    .line 9
    .line 10
    invoke-direct {p1, p2}, Lj6/a$a;-><init>(I)V

    .line 11
    .line 12
    .line 13
    invoke-direct {v0, v1, p1}, Lj6/g;-><init>(Lj6/a;Lj6/a;)V

    .line 14
    .line 15
    .line 16
    new-instance p1, Lj6/d;

    .line 17
    .line 18
    invoke-direct {p1, v0}, Lj6/d;-><init>(Lj6/g;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Li6/g$a;->s:Lj6/h;

    .line 22
    .line 23
    invoke-virtual {p0}, Li6/g$a;->c()V

    .line 24
    .line 25
    .line 26
    return-void
.end method
