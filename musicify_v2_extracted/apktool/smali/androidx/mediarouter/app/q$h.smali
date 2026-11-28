.class public final Landroidx/mediarouter/app/q$h;
.super Landroidx/recyclerview/widget/RecyclerView$f;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/mediarouter/app/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "h"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/mediarouter/app/q$h$d;,
        Landroidx/mediarouter/app/q$h$f;,
        Landroidx/mediarouter/app/q$h$e;,
        Landroidx/mediarouter/app/q$h$g;,
        Landroidx/mediarouter/app/q$h$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/recyclerview/widget/RecyclerView$f<",
        "Landroidx/recyclerview/widget/RecyclerView$D;",
        ">;"
    }
.end annotation


# instance fields
.field public final d:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/mediarouter/app/q$h$f;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Landroid/view/LayoutInflater;

.field public final f:Landroid/graphics/drawable/Drawable;

.field public final g:Landroid/graphics/drawable/Drawable;

.field public final h:Landroid/graphics/drawable/Drawable;

.field public final i:Landroid/graphics/drawable/Drawable;

.field public j:Landroidx/mediarouter/app/q$h$f;

.field public final k:I

.field public final l:Landroid/view/animation/AccelerateDecelerateInterpolator;

.field public final synthetic m:Landroidx/mediarouter/app/q;


# direct methods
.method public constructor <init>(Landroidx/mediarouter/app/q;)V
    .locals 1

    .line 1
    iput-object p1, p0, Landroidx/mediarouter/app/q$h;->m:Landroidx/mediarouter/app/q;

    .line 2
    .line 3
    invoke-direct {p0}, Landroidx/recyclerview/widget/RecyclerView$f;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Landroidx/mediarouter/app/q$h;->d:Ljava/util/ArrayList;

    .line 12
    .line 13
    iget-object v0, p1, Landroidx/mediarouter/app/q;->H:Landroid/content/Context;

    .line 14
    .line 15
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Landroidx/mediarouter/app/q$h;->e:Landroid/view/LayoutInflater;

    .line 20
    .line 21
    iget-object p1, p1, Landroidx/mediarouter/app/q;->H:Landroid/content/Context;

    .line 22
    .line 23
    const v0, 0x7f0403e0

    .line 24
    .line 25
    .line 26
    invoke-static {p1, v0}, Landroidx/mediarouter/app/s;->d(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Landroidx/mediarouter/app/q$h;->f:Landroid/graphics/drawable/Drawable;

    .line 31
    .line 32
    const v0, 0x7f0403e9

    .line 33
    .line 34
    .line 35
    invoke-static {p1, v0}, Landroidx/mediarouter/app/s;->d(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    iput-object v0, p0, Landroidx/mediarouter/app/q$h;->g:Landroid/graphics/drawable/Drawable;

    .line 40
    .line 41
    const v0, 0x7f0403e6

    .line 42
    .line 43
    .line 44
    invoke-static {p1, v0}, Landroidx/mediarouter/app/s;->d(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iput-object v0, p0, Landroidx/mediarouter/app/q$h;->h:Landroid/graphics/drawable/Drawable;

    .line 49
    .line 50
    const v0, 0x7f0403e5

    .line 51
    .line 52
    .line 53
    invoke-static {p1, v0}, Landroidx/mediarouter/app/s;->d(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    iput-object v0, p0, Landroidx/mediarouter/app/q$h;->i:Landroid/graphics/drawable/Drawable;

    .line 58
    .line 59
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    const v0, 0x7f0b0050

    .line 64
    .line 65
    .line 66
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getInteger(I)I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    iput p1, p0, Landroidx/mediarouter/app/q$h;->k:I

    .line 71
    .line 72
    new-instance p1, Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 73
    .line 74
    invoke-direct {p1}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    .line 75
    .line 76
    .line 77
    iput-object p1, p0, Landroidx/mediarouter/app/q$h;->l:Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 78
    .line 79
    invoke-virtual {p0}, Landroidx/mediarouter/app/q$h;->z()V

    .line 80
    .line 81
    .line 82
    return-void
.end method


# virtual methods
.method public final d()I
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/q$h;->d:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    add-int/lit8 p0, p0, 0x1

    .line 8
    .line 9
    return p0
.end method

.method public final f(I)I
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/mediarouter/app/q$h;->j:Landroidx/mediarouter/app/q$h$f;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    add-int/lit8 p1, p1, -0x1

    .line 7
    .line 8
    iget-object p0, p0, Landroidx/mediarouter/app/q$h;->d:Ljava/util/ArrayList;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Landroidx/mediarouter/app/q$h$f;

    .line 15
    .line 16
    :goto_0
    iget p0, p0, Landroidx/mediarouter/app/q$h$f;->b:I

    .line 17
    .line 18
    return p0
.end method

.method public final l(Landroidx/recyclerview/widget/RecyclerView$D;I)V
    .locals 9

    .line 1
    iget-object v0, p0, Landroidx/mediarouter/app/q$h;->d:Ljava/util/ArrayList;

    .line 2
    .line 3
    if-nez p2, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/mediarouter/app/q$h;->j:Landroidx/mediarouter/app/q$h$f;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    add-int/lit8 v1, p2, -0x1

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Landroidx/mediarouter/app/q$h$f;

    .line 15
    .line 16
    :goto_0
    iget v1, v1, Landroidx/mediarouter/app/q$h$f;->b:I

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    if-nez p2, :cond_1

    .line 20
    .line 21
    iget-object p2, p0, Landroidx/mediarouter/app/q$h;->j:Landroidx/mediarouter/app/q$h$f;

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_1
    sub-int/2addr p2, v2

    .line 25
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    check-cast p2, Landroidx/mediarouter/app/q$h$f;

    .line 30
    .line 31
    :goto_1
    iget-object p0, p0, Landroidx/mediarouter/app/q$h;->m:Landroidx/mediarouter/app/q;

    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    if-eq v1, v2, :cond_15

    .line 35
    .line 36
    const/4 v3, 0x2

    .line 37
    if-eq v1, v3, :cond_14

    .line 38
    .line 39
    const/4 v4, 0x3

    .line 40
    const/high16 v5, 0x3f800000    # 1.0f

    .line 41
    .line 42
    const/4 v6, 0x4

    .line 43
    if-eq v1, v4, :cond_4

    .line 44
    .line 45
    if-ne v1, v6, :cond_3

    .line 46
    .line 47
    check-cast p1, Landroidx/mediarouter/app/q$h$c;

    .line 48
    .line 49
    iget-object p0, p2, Landroidx/mediarouter/app/q$h$f;->a:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p0, LN4/m$g;

    .line 52
    .line 53
    iput-object p0, p1, Landroidx/mediarouter/app/q$h$c;->z:LN4/m$g;

    .line 54
    .line 55
    iget-object p2, p1, Landroidx/mediarouter/app/q$h$c;->v:Landroid/widget/ImageView;

    .line 56
    .line 57
    invoke-virtual {p2, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 58
    .line 59
    .line 60
    iget-object v1, p1, Landroidx/mediarouter/app/q$h$c;->w:Landroid/widget/ProgressBar;

    .line 61
    .line 62
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 63
    .line 64
    .line 65
    iget-object v1, p1, Landroidx/mediarouter/app/q$h$c;->A:Landroidx/mediarouter/app/q$h;

    .line 66
    .line 67
    iget-object v3, v1, Landroidx/mediarouter/app/q$h;->m:Landroidx/mediarouter/app/q;

    .line 68
    .line 69
    iget-object v3, v3, Landroidx/mediarouter/app/q;->j:LN4/m$g;

    .line 70
    .line 71
    iget-object v3, v3, LN4/m$g;->v:Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-static {v3}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    if-ne v4, v2, :cond_2

    .line 82
    .line 83
    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    if-ne v0, p0, :cond_2

    .line 88
    .line 89
    iget v5, p1, Landroidx/mediarouter/app/q$h$c;->y:F

    .line 90
    .line 91
    :cond_2
    iget-object v0, p1, Landroidx/mediarouter/app/q$h$c;->u:Landroid/view/View;

    .line 92
    .line 93
    invoke-virtual {v0, v5}, Landroid/view/View;->setAlpha(F)V

    .line 94
    .line 95
    .line 96
    new-instance v2, Landroidx/mediarouter/app/r;

    .line 97
    .line 98
    invoke-direct {v2, p1}, Landroidx/mediarouter/app/r;-><init>(Landroidx/mediarouter/app/q$h$c;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1, p0}, Landroidx/mediarouter/app/q$h;->x(LN4/m$g;)Landroid/graphics/drawable/Drawable;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {p2, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 109
    .line 110
    .line 111
    iget-object p0, p0, LN4/m$g;->d:Ljava/lang/String;

    .line 112
    .line 113
    iget-object p1, p1, Landroidx/mediarouter/app/q$h$c;->x:Landroid/widget/TextView;

    .line 114
    .line 115
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 116
    .line 117
    .line 118
    return-void

    .line 119
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 120
    .line 121
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 122
    .line 123
    .line 124
    throw p0

    .line 125
    :cond_4
    iget-object v1, p2, Landroidx/mediarouter/app/q$h$f;->a:Ljava/lang/Object;

    .line 126
    .line 127
    check-cast v1, LN4/m$g;

    .line 128
    .line 129
    iget-object p0, p0, Landroidx/mediarouter/app/q;->X:Ljava/util/HashMap;

    .line 130
    .line 131
    iget-object v1, v1, LN4/m$g;->c:Ljava/lang/String;

    .line 132
    .line 133
    move-object v4, p1

    .line 134
    check-cast v4, Landroidx/mediarouter/app/q$f;

    .line 135
    .line 136
    invoke-virtual {p0, v1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    check-cast p1, Landroidx/mediarouter/app/q$h$g;

    .line 140
    .line 141
    iget-object p0, p2, Landroidx/mediarouter/app/q$h$f;->a:Ljava/lang/Object;

    .line 142
    .line 143
    check-cast p0, LN4/m$g;

    .line 144
    .line 145
    iget-object p2, p1, Landroidx/mediarouter/app/q$h$g;->H:Landroidx/mediarouter/app/q$h;

    .line 146
    .line 147
    iget-object v1, p2, Landroidx/mediarouter/app/q$h;->m:Landroidx/mediarouter/app/q;

    .line 148
    .line 149
    iget-object v4, v1, Landroidx/mediarouter/app/q;->j:LN4/m$g;

    .line 150
    .line 151
    if-ne p0, v4, :cond_6

    .line 152
    .line 153
    iget-object v4, p0, LN4/m$g;->v:Ljava/util/ArrayList;

    .line 154
    .line 155
    invoke-static {v4}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 160
    .line 161
    .line 162
    move-result v4

    .line 163
    if-lez v4, :cond_6

    .line 164
    .line 165
    iget-object v4, p0, LN4/m$g;->v:Ljava/util/ArrayList;

    .line 166
    .line 167
    invoke-static {v4}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 172
    .line 173
    .line 174
    move-result-object v4

    .line 175
    :cond_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 176
    .line 177
    .line 178
    move-result v7

    .line 179
    if-eqz v7, :cond_6

    .line 180
    .line 181
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v7

    .line 185
    check-cast v7, LN4/m$g;

    .line 186
    .line 187
    iget-object v8, v1, Landroidx/mediarouter/app/q;->l:Ljava/util/ArrayList;

    .line 188
    .line 189
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v8

    .line 193
    if-nez v8, :cond_5

    .line 194
    .line 195
    move-object p0, v7

    .line 196
    :cond_6
    invoke-virtual {p1, p0}, Landroidx/mediarouter/app/q$f;->s(LN4/m$g;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {p2, p0}, Landroidx/mediarouter/app/q$h;->x(LN4/m$g;)Landroid/graphics/drawable/Drawable;

    .line 200
    .line 201
    .line 202
    move-result-object p2

    .line 203
    iget-object v4, p1, Landroidx/mediarouter/app/q$h$g;->z:Landroid/widget/ImageView;

    .line 204
    .line 205
    invoke-virtual {v4, p2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 206
    .line 207
    .line 208
    iget-object p2, p0, LN4/m$g;->d:Ljava/lang/String;

    .line 209
    .line 210
    iget-object v7, p1, Landroidx/mediarouter/app/q$h$g;->B:Landroid/widget/TextView;

    .line 211
    .line 212
    invoke-virtual {v7, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 213
    .line 214
    .line 215
    iget-object p2, p1, Landroidx/mediarouter/app/q$h$g;->D:Landroid/widget/CheckBox;

    .line 216
    .line 217
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {p1, p0}, Landroidx/mediarouter/app/q$h$g;->u(LN4/m$g;)Z

    .line 221
    .line 222
    .line 223
    move-result v7

    .line 224
    iget-object v8, v1, Landroidx/mediarouter/app/q;->y:Ljava/util/ArrayList;

    .line 225
    .line 226
    invoke-virtual {v8, p0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v8

    .line 230
    if-eqz v8, :cond_8

    .line 231
    .line 232
    :cond_7
    :goto_2
    move p0, v0

    .line 233
    goto :goto_3

    .line 234
    :cond_8
    invoke-virtual {p1, p0}, Landroidx/mediarouter/app/q$h$g;->u(LN4/m$g;)Z

    .line 235
    .line 236
    .line 237
    move-result v8

    .line 238
    if-eqz v8, :cond_9

    .line 239
    .line 240
    iget-object v8, v1, Landroidx/mediarouter/app/q;->j:LN4/m$g;

    .line 241
    .line 242
    iget-object v8, v8, LN4/m$g;->v:Ljava/util/ArrayList;

    .line 243
    .line 244
    invoke-static {v8}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 245
    .line 246
    .line 247
    move-result-object v8

    .line 248
    invoke-interface {v8}, Ljava/util/List;->size()I

    .line 249
    .line 250
    .line 251
    move-result v8

    .line 252
    if-ge v8, v3, :cond_9

    .line 253
    .line 254
    goto :goto_2

    .line 255
    :cond_9
    invoke-virtual {p1, p0}, Landroidx/mediarouter/app/q$h$g;->u(LN4/m$g;)Z

    .line 256
    .line 257
    .line 258
    move-result v3

    .line 259
    if-eqz v3, :cond_a

    .line 260
    .line 261
    iget-object v1, v1, Landroidx/mediarouter/app/q;->j:LN4/m$g;

    .line 262
    .line 263
    invoke-virtual {v1}, LN4/m$g;->a()LN4/m$d;

    .line 264
    .line 265
    .line 266
    move-result-object v1

    .line 267
    if-eqz v1, :cond_7

    .line 268
    .line 269
    iget-object v1, v1, LN4/m$d;->x:LF/a;

    .line 270
    .line 271
    iget-object p0, p0, LN4/m$g;->c:Ljava/lang/String;

    .line 272
    .line 273
    invoke-virtual {v1, p0}, LF/b0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 274
    .line 275
    .line 276
    move-result-object p0

    .line 277
    check-cast p0, LN4/i$b$a;

    .line 278
    .line 279
    if-eqz p0, :cond_7

    .line 280
    .line 281
    iget-boolean p0, p0, LN4/i$b$a;->c:Z

    .line 282
    .line 283
    if-eqz p0, :cond_7

    .line 284
    .line 285
    :cond_a
    move p0, v2

    .line 286
    :goto_3
    invoke-virtual {p2, v7}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 287
    .line 288
    .line 289
    iget-object v1, p1, Landroidx/mediarouter/app/q$h$g;->A:Landroid/widget/ProgressBar;

    .line 290
    .line 291
    invoke-virtual {v1, v6}, Landroid/view/View;->setVisibility(I)V

    .line 292
    .line 293
    .line 294
    invoke-virtual {v4, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 295
    .line 296
    .line 297
    iget-object v1, p1, Landroidx/mediarouter/app/q$h$g;->y:Landroid/view/View;

    .line 298
    .line 299
    invoke-virtual {v1, p0}, Landroid/view/View;->setEnabled(Z)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {p2, p0}, Landroid/view/View;->setEnabled(Z)V

    .line 303
    .line 304
    .line 305
    if-nez p0, :cond_c

    .line 306
    .line 307
    if-eqz v7, :cond_b

    .line 308
    .line 309
    goto :goto_4

    .line 310
    :cond_b
    move v3, v0

    .line 311
    goto :goto_5

    .line 312
    :cond_c
    :goto_4
    move v3, v2

    .line 313
    :goto_5
    iget-object v4, p1, Landroidx/mediarouter/app/q$f;->v:Landroid/widget/ImageButton;

    .line 314
    .line 315
    invoke-virtual {v4, v3}, Landroid/view/View;->setEnabled(Z)V

    .line 316
    .line 317
    .line 318
    if-nez p0, :cond_e

    .line 319
    .line 320
    if-eqz v7, :cond_d

    .line 321
    .line 322
    goto :goto_6

    .line 323
    :cond_d
    move v2, v0

    .line 324
    :cond_e
    :goto_6
    iget-object v3, p1, Landroidx/mediarouter/app/q$f;->w:Landroidx/mediarouter/app/MediaRouteVolumeSlider;

    .line 325
    .line 326
    invoke-virtual {v3, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 327
    .line 328
    .line 329
    iget-object v2, p1, Landroidx/mediarouter/app/q$h$g;->G:Landroidx/mediarouter/app/q$h$g$a;

    .line 330
    .line 331
    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 332
    .line 333
    .line 334
    invoke-virtual {p2, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 335
    .line 336
    .line 337
    if-eqz v7, :cond_f

    .line 338
    .line 339
    iget-object v2, p1, Landroidx/mediarouter/app/q$f;->u:LN4/m$g;

    .line 340
    .line 341
    invoke-virtual {v2}, LN4/m$g;->e()Z

    .line 342
    .line 343
    .line 344
    move-result v2

    .line 345
    if-nez v2, :cond_f

    .line 346
    .line 347
    iget v0, p1, Landroidx/mediarouter/app/q$h$g;->F:I

    .line 348
    .line 349
    :cond_f
    iget-object v2, p1, Landroidx/mediarouter/app/q$h$g;->C:Landroid/widget/RelativeLayout;

    .line 350
    .line 351
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 352
    .line 353
    .line 354
    move-result-object v3

    .line 355
    iput v0, v3, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 356
    .line 357
    invoke-virtual {v2, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 358
    .line 359
    .line 360
    iget p1, p1, Landroidx/mediarouter/app/q$h$g;->E:F

    .line 361
    .line 362
    if-nez p0, :cond_11

    .line 363
    .line 364
    if-eqz v7, :cond_10

    .line 365
    .line 366
    goto :goto_7

    .line 367
    :cond_10
    move v0, p1

    .line 368
    goto :goto_8

    .line 369
    :cond_11
    :goto_7
    move v0, v5

    .line 370
    :goto_8
    invoke-virtual {v1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 371
    .line 372
    .line 373
    if-nez p0, :cond_13

    .line 374
    .line 375
    if-nez v7, :cond_12

    .line 376
    .line 377
    goto :goto_9

    .line 378
    :cond_12
    move v5, p1

    .line 379
    :cond_13
    :goto_9
    invoke-virtual {p2, v5}, Landroid/view/View;->setAlpha(F)V

    .line 380
    .line 381
    .line 382
    return-void

    .line 383
    :cond_14
    check-cast p1, Landroidx/mediarouter/app/q$h$e;

    .line 384
    .line 385
    iget-object p0, p2, Landroidx/mediarouter/app/q$h$f;->a:Ljava/lang/Object;

    .line 386
    .line 387
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object p0

    .line 391
    iget-object p1, p1, Landroidx/mediarouter/app/q$h$e;->u:Landroid/widget/TextView;

    .line 392
    .line 393
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 394
    .line 395
    .line 396
    return-void

    .line 397
    :cond_15
    iget-object v1, p2, Landroidx/mediarouter/app/q$h$f;->a:Ljava/lang/Object;

    .line 398
    .line 399
    check-cast v1, LN4/m$g;

    .line 400
    .line 401
    iget-object p0, p0, Landroidx/mediarouter/app/q;->X:Ljava/util/HashMap;

    .line 402
    .line 403
    iget-object v1, v1, LN4/m$g;->c:Ljava/lang/String;

    .line 404
    .line 405
    move-object v3, p1

    .line 406
    check-cast v3, Landroidx/mediarouter/app/q$f;

    .line 407
    .line 408
    invoke-virtual {p0, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    check-cast p1, Landroidx/mediarouter/app/q$h$d;

    .line 412
    .line 413
    iget-object p0, p1, Landroidx/mediarouter/app/q$h$d;->A:Landroidx/mediarouter/app/q$h;

    .line 414
    .line 415
    iget-object p0, p0, Landroidx/mediarouter/app/q$h;->m:Landroidx/mediarouter/app/q;

    .line 416
    .line 417
    iget-boolean v1, p0, Landroidx/mediarouter/app/q;->u0:Z

    .line 418
    .line 419
    if-eqz v1, :cond_16

    .line 420
    .line 421
    iget-object p0, p0, Landroidx/mediarouter/app/q;->j:LN4/m$g;

    .line 422
    .line 423
    iget-object p0, p0, LN4/m$g;->v:Ljava/util/ArrayList;

    .line 424
    .line 425
    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 426
    .line 427
    .line 428
    move-result-object p0

    .line 429
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 430
    .line 431
    .line 432
    move-result p0

    .line 433
    if-le p0, v2, :cond_16

    .line 434
    .line 435
    iget v0, p1, Landroidx/mediarouter/app/q$h$d;->z:I

    .line 436
    .line 437
    :cond_16
    iget-object p0, p1, Landroidx/recyclerview/widget/RecyclerView$D;->a:Landroid/view/View;

    .line 438
    .line 439
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 440
    .line 441
    .line 442
    move-result-object v1

    .line 443
    iput v0, v1, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 444
    .line 445
    invoke-virtual {p0, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 446
    .line 447
    .line 448
    iget-object p0, p2, Landroidx/mediarouter/app/q$h$f;->a:Ljava/lang/Object;

    .line 449
    .line 450
    check-cast p0, LN4/m$g;

    .line 451
    .line 452
    invoke-virtual {p1, p0}, Landroidx/mediarouter/app/q$f;->s(LN4/m$g;)V

    .line 453
    .line 454
    .line 455
    iget-object p0, p0, LN4/m$g;->d:Ljava/lang/String;

    .line 456
    .line 457
    iget-object p1, p1, Landroidx/mediarouter/app/q$h$d;->y:Landroid/widget/TextView;

    .line 458
    .line 459
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 460
    .line 461
    .line 462
    return-void
.end method

.method public final n(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$D;
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, Landroidx/mediarouter/app/q$h;->e:Landroid/view/LayoutInflater;

    .line 4
    .line 5
    if-eq p2, v0, :cond_3

    .line 6
    .line 7
    const/4 v0, 0x2

    .line 8
    if-eq p2, v0, :cond_2

    .line 9
    .line 10
    const/4 v0, 0x3

    .line 11
    if-eq p2, v0, :cond_1

    .line 12
    .line 13
    const/4 v0, 0x4

    .line 14
    if-ne p2, v0, :cond_0

    .line 15
    .line 16
    const p2, 0x7f0d0449

    .line 17
    .line 18
    .line 19
    invoke-virtual {v2, p2, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    new-instance p2, Landroidx/mediarouter/app/q$h$c;

    .line 24
    .line 25
    invoke-direct {p2, p0, p1}, Landroidx/mediarouter/app/q$h$c;-><init>(Landroidx/mediarouter/app/q$h;Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    return-object p2

    .line 29
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 30
    .line 31
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 32
    .line 33
    .line 34
    throw p0

    .line 35
    :cond_1
    const p2, 0x7f0d044d

    .line 36
    .line 37
    .line 38
    invoke-virtual {v2, p2, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    new-instance p2, Landroidx/mediarouter/app/q$h$g;

    .line 43
    .line 44
    invoke-direct {p2, p0, p1}, Landroidx/mediarouter/app/q$h$g;-><init>(Landroidx/mediarouter/app/q$h;Landroid/view/View;)V

    .line 45
    .line 46
    .line 47
    return-object p2

    .line 48
    :cond_2
    const p0, 0x7f0d044b

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, p0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    new-instance p1, Landroidx/mediarouter/app/q$h$e;

    .line 56
    .line 57
    invoke-direct {p1, p0}, Landroidx/mediarouter/app/q$h$e;-><init>(Landroid/view/View;)V

    .line 58
    .line 59
    .line 60
    return-object p1

    .line 61
    :cond_3
    const p2, 0x7f0d044a

    .line 62
    .line 63
    .line 64
    invoke-virtual {v2, p2, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    new-instance p2, Landroidx/mediarouter/app/q$h$d;

    .line 69
    .line 70
    invoke-direct {p2, p0, p1}, Landroidx/mediarouter/app/q$h$d;-><init>(Landroidx/mediarouter/app/q$h;Landroid/view/View;)V

    .line 71
    .line 72
    .line 73
    return-object p2
.end method

.method public final s(Landroidx/recyclerview/widget/RecyclerView$D;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/mediarouter/app/q$h;->m:Landroidx/mediarouter/app/q;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/mediarouter/app/q;->X:Ljava/util/HashMap;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p0, p1}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final w(Landroid/view/View;I)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget v0, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 6
    .line 7
    new-instance v1, Landroidx/mediarouter/app/q$h$a;

    .line 8
    .line 9
    invoke-direct {v1, p1, p2, v0}, Landroidx/mediarouter/app/q$h$a;-><init>(Landroid/view/View;II)V

    .line 10
    .line 11
    .line 12
    new-instance p2, Landroidx/mediarouter/app/q$h$b;

    .line 13
    .line 14
    invoke-direct {p2, p0}, Landroidx/mediarouter/app/q$h$b;-><init>(Landroidx/mediarouter/app/q$h;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v1, p2}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    .line 18
    .line 19
    .line 20
    iget p2, p0, Landroidx/mediarouter/app/q$h;->k:I

    .line 21
    .line 22
    int-to-long v2, p2

    .line 23
    invoke-virtual {v1, v2, v3}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Landroidx/mediarouter/app/q$h;->l:Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 27
    .line 28
    invoke-virtual {v1, p0}, Landroid/view/animation/Animation;->setInterpolator(Landroid/view/animation/Interpolator;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v1}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 32
    .line 33
    .line 34
    return-void
.end method

.method public final x(LN4/m$g;)Landroid/graphics/drawable/Drawable;
    .locals 3

    .line 1
    iget-object v0, p1, LN4/m$g;->f:Landroid/net/Uri;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    iget-object v1, p0, Landroidx/mediarouter/app/q$h;->m:Landroidx/mediarouter/app/q;

    .line 6
    .line 7
    iget-object v1, v1, Landroidx/mediarouter/app/q;->H:Landroid/content/Context;

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1, v0}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-static {v1, v2}, Landroid/graphics/drawable/Drawable;->createFromStream(Ljava/io/InputStream;Ljava/lang/String;)Landroid/graphics/drawable/Drawable;

    .line 19
    .line 20
    .line 21
    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    return-object v0

    .line 25
    :catch_0
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    :cond_0
    iget v0, p1, LN4/m$g;->n:I

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    if-eq v0, v1, :cond_3

    .line 32
    .line 33
    const/4 v1, 0x2

    .line 34
    if-eq v0, v1, :cond_2

    .line 35
    .line 36
    invoke-virtual {p1}, LN4/m$g;->e()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-eqz p1, :cond_1

    .line 41
    .line 42
    iget-object p0, p0, Landroidx/mediarouter/app/q$h;->i:Landroid/graphics/drawable/Drawable;

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    iget-object p0, p0, Landroidx/mediarouter/app/q$h;->f:Landroid/graphics/drawable/Drawable;

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_2
    iget-object p0, p0, Landroidx/mediarouter/app/q$h;->h:Landroid/graphics/drawable/Drawable;

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    iget-object p0, p0, Landroidx/mediarouter/app/q$h;->g:Landroid/graphics/drawable/Drawable;

    .line 52
    .line 53
    :goto_0
    return-object p0
.end method

.method public final y()V
    .locals 7

    .line 1
    iget-object v0, p0, Landroidx/mediarouter/app/q$h;->m:Landroidx/mediarouter/app/q;

    .line 2
    .line 3
    iget-object v1, v0, Landroidx/mediarouter/app/q;->y:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 6
    .line 7
    .line 8
    iget-object v2, v0, Landroidx/mediarouter/app/q;->l:Ljava/util/ArrayList;

    .line 9
    .line 10
    new-instance v3, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    iget-object v4, v0, Landroidx/mediarouter/app/q;->j:LN4/m$g;

    .line 16
    .line 17
    invoke-virtual {v4}, LN4/m$g;->a()LN4/m$d;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    if-eqz v4, :cond_1

    .line 22
    .line 23
    iget-object v0, v0, Landroidx/mediarouter/app/q;->j:LN4/m$g;

    .line 24
    .line 25
    iget-object v0, v0, LN4/m$g;->a:LN4/m$f;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    invoke-static {}, LN4/m;->b()V

    .line 31
    .line 32
    .line 33
    iget-object v0, v0, LN4/m$f;->b:Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v5

    .line 47
    if-eqz v5, :cond_1

    .line 48
    .line 49
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    check-cast v5, LN4/m$g;

    .line 54
    .line 55
    invoke-virtual {v4, v5}, LN4/m$d;->o(LN4/m$g;)Z

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    if-eqz v6, :cond_0

    .line 60
    .line 61
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_1
    new-instance v0, Ljava/util/HashSet;

    .line 66
    .line 67
    invoke-direct {v0, v2}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v3}, Ljava/util/AbstractCollection;->removeAll(Ljava/util/Collection;)Z

    .line 71
    .line 72
    .line 73
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 77
    .line 78
    .line 79
    return-void
.end method

.method public final z()V
    .locals 12

    .line 1
    iget-object v0, p0, Landroidx/mediarouter/app/q$h;->d:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Landroidx/mediarouter/app/q$h$f;

    .line 7
    .line 8
    iget-object v2, p0, Landroidx/mediarouter/app/q$h;->m:Landroidx/mediarouter/app/q;

    .line 9
    .line 10
    iget-object v3, v2, Landroidx/mediarouter/app/q;->j:LN4/m$g;

    .line 11
    .line 12
    const/4 v4, 0x1

    .line 13
    invoke-direct {v1, v3, v4}, Landroidx/mediarouter/app/q$h$f;-><init>(Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Landroidx/mediarouter/app/q$h;->j:Landroidx/mediarouter/app/q$h$f;

    .line 17
    .line 18
    iget-object v1, v2, Landroidx/mediarouter/app/q;->k:Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    const/4 v5, 0x3

    .line 25
    if-nez v3, :cond_0

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v6

    .line 35
    if-eqz v6, :cond_1

    .line 36
    .line 37
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    check-cast v6, LN4/m$g;

    .line 42
    .line 43
    new-instance v7, Landroidx/mediarouter/app/q$h$f;

    .line 44
    .line 45
    invoke-direct {v7, v6, v5}, Landroidx/mediarouter/app/q$h$f;-><init>(Ljava/lang/Object;I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    new-instance v3, Landroidx/mediarouter/app/q$h$f;

    .line 53
    .line 54
    iget-object v6, v2, Landroidx/mediarouter/app/q;->j:LN4/m$g;

    .line 55
    .line 56
    invoke-direct {v3, v6, v5}, Landroidx/mediarouter/app/q$h$f;-><init>(Ljava/lang/Object;I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    :cond_1
    iget-object v3, v2, Landroidx/mediarouter/app/q;->l:Ljava/util/ArrayList;

    .line 63
    .line 64
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    const/4 v7, 0x2

    .line 69
    const/4 v8, 0x0

    .line 70
    const/4 v9, 0x0

    .line 71
    if-nez v6, :cond_6

    .line 72
    .line 73
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    move v6, v9

    .line 78
    :cond_2
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 79
    .line 80
    .line 81
    move-result v10

    .line 82
    if-eqz v10, :cond_6

    .line 83
    .line 84
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v10

    .line 88
    check-cast v10, LN4/m$g;

    .line 89
    .line 90
    invoke-virtual {v1, v10}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v11

    .line 94
    if-nez v11, :cond_2

    .line 95
    .line 96
    if-nez v6, :cond_5

    .line 97
    .line 98
    iget-object v6, v2, Landroidx/mediarouter/app/q;->j:LN4/m$g;

    .line 99
    .line 100
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 101
    .line 102
    .line 103
    invoke-static {}, LN4/m$g;->b()LN4/i$b;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    if-eqz v6, :cond_3

    .line 108
    .line 109
    invoke-virtual {v6}, LN4/i$b;->j()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    goto :goto_2

    .line 114
    :cond_3
    move-object v6, v8

    .line 115
    :goto_2
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 116
    .line 117
    .line 118
    move-result v11

    .line 119
    if-eqz v11, :cond_4

    .line 120
    .line 121
    iget-object v6, v2, Landroidx/mediarouter/app/q;->H:Landroid/content/Context;

    .line 122
    .line 123
    const v11, 0x7f140723

    .line 124
    .line 125
    .line 126
    invoke-virtual {v6, v11}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v6

    .line 130
    :cond_4
    new-instance v11, Landroidx/mediarouter/app/q$h$f;

    .line 131
    .line 132
    invoke-direct {v11, v6, v7}, Landroidx/mediarouter/app/q$h$f;-><init>(Ljava/lang/Object;I)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move v6, v4

    .line 139
    :cond_5
    new-instance v11, Landroidx/mediarouter/app/q$h$f;

    .line 140
    .line 141
    invoke-direct {v11, v10, v5}, Landroidx/mediarouter/app/q$h$f;-><init>(Ljava/lang/Object;I)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_6
    iget-object v1, v2, Landroidx/mediarouter/app/q;->x:Ljava/util/ArrayList;

    .line 149
    .line 150
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    if-nez v3, :cond_b

    .line 155
    .line 156
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    :cond_7
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 161
    .line 162
    .line 163
    move-result v3

    .line 164
    if-eqz v3, :cond_b

    .line 165
    .line 166
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    check-cast v3, LN4/m$g;

    .line 171
    .line 172
    iget-object v5, v2, Landroidx/mediarouter/app/q;->j:LN4/m$g;

    .line 173
    .line 174
    if-eq v5, v3, :cond_7

    .line 175
    .line 176
    if-nez v9, :cond_a

    .line 177
    .line 178
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 179
    .line 180
    .line 181
    invoke-static {}, LN4/m$g;->b()LN4/i$b;

    .line 182
    .line 183
    .line 184
    move-result-object v5

    .line 185
    if-eqz v5, :cond_8

    .line 186
    .line 187
    invoke-virtual {v5}, LN4/i$b;->k()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v5

    .line 191
    goto :goto_4

    .line 192
    :cond_8
    move-object v5, v8

    .line 193
    :goto_4
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 194
    .line 195
    .line 196
    move-result v6

    .line 197
    if-eqz v6, :cond_9

    .line 198
    .line 199
    iget-object v5, v2, Landroidx/mediarouter/app/q;->H:Landroid/content/Context;

    .line 200
    .line 201
    const v6, 0x7f140724

    .line 202
    .line 203
    .line 204
    invoke-virtual {v5, v6}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    move-result-object v5

    .line 208
    :cond_9
    new-instance v6, Landroidx/mediarouter/app/q$h$f;

    .line 209
    .line 210
    invoke-direct {v6, v5, v7}, Landroidx/mediarouter/app/q$h$f;-><init>(Ljava/lang/Object;I)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move v9, v4

    .line 217
    :cond_a
    new-instance v5, Landroidx/mediarouter/app/q$h$f;

    .line 218
    .line 219
    const/4 v6, 0x4

    .line 220
    invoke-direct {v5, v3, v6}, Landroidx/mediarouter/app/q$h$f;-><init>(Ljava/lang/Object;I)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    goto :goto_3

    .line 227
    :cond_b
    invoke-virtual {p0}, Landroidx/mediarouter/app/q$h;->y()V

    .line 228
    .line 229
    .line 230
    return-void
.end method
