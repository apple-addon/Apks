.class public final Lo/g$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public A:Ljava/lang/CharSequence;

.field public B:Ljava/lang/CharSequence;

.field public C:Landroid/content/res/ColorStateList;

.field public D:Landroid/graphics/PorterDuff$Mode;

.field public final synthetic E:Lo/g;

.field public final a:Landroid/view/Menu;

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:Z

.field public g:Z

.field public h:Z

.field public i:I

.field public j:I

.field public k:Ljava/lang/CharSequence;

.field public l:Ljava/lang/CharSequence;

.field public m:I

.field public n:C

.field public o:I

.field public p:C

.field public q:I

.field public r:I

.field public s:Z

.field public t:Z

.field public u:Z

.field public v:I

.field public w:I

.field public x:Ljava/lang/String;

.field public y:Ljava/lang/String;

.field public z:Lx2/b;


# direct methods
.method public constructor <init>(Lo/g;Landroid/view/Menu;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo/g$b;->E:Lo/g;

    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-object p1, p0, Lo/g$b;->C:Landroid/content/res/ColorStateList;

    .line 8
    .line 9
    iput-object p1, p0, Lo/g$b;->D:Landroid/graphics/PorterDuff$Mode;

    .line 10
    .line 11
    iput-object p2, p0, Lo/g$b;->a:Landroid/view/Menu;

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    iput p1, p0, Lo/g$b;->b:I

    .line 15
    .line 16
    iput p1, p0, Lo/g$b;->c:I

    .line 17
    .line 18
    iput p1, p0, Lo/g$b;->d:I

    .line 19
    .line 20
    iput p1, p0, Lo/g$b;->e:I

    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    iput-boolean p1, p0, Lo/g$b;->f:Z

    .line 24
    .line 25
    iput-boolean p1, p0, Lo/g$b;->g:Z

    .line 26
    .line 27
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/Class<",
            "*>;[",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object p0, p0, Lo/g$b;->E:Lo/g;

    .line 2
    .line 3
    iget-object p0, p0, Lo/g;->c:Landroid/content/Context;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-static {p1, v0, p0}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-virtual {p0, p2}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const/4 p1, 0x1

    .line 19
    invoke-virtual {p0, p1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p3}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    return-object p0

    .line 27
    :catch_0
    const/4 p0, 0x0

    .line 28
    return-object p0
.end method

.method public final b(Landroid/view/MenuItem;)V
    .locals 8

    .line 1
    iget-boolean v0, p0, Lo/g$b;->s:Z

    .line 2
    .line 3
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setChecked(Z)Landroid/view/MenuItem;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-boolean v1, p0, Lo/g$b;->t:Z

    .line 8
    .line 9
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setVisible(Z)Landroid/view/MenuItem;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-boolean v1, p0, Lo/g$b;->u:Z

    .line 14
    .line 15
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setEnabled(Z)Landroid/view/MenuItem;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget v1, p0, Lo/g$b;->r:I

    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v3, 0x1

    .line 23
    if-lt v1, v3, :cond_0

    .line 24
    .line 25
    move v1, v3

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move v1, v2

    .line 28
    :goto_0
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setCheckable(Z)Landroid/view/MenuItem;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget-object v1, p0, Lo/g$b;->l:Ljava/lang/CharSequence;

    .line 33
    .line 34
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setTitleCondensed(Ljava/lang/CharSequence;)Landroid/view/MenuItem;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget v1, p0, Lo/g$b;->m:I

    .line 39
    .line 40
    invoke-interface {v0, v1}, Landroid/view/MenuItem;->setIcon(I)Landroid/view/MenuItem;

    .line 41
    .line 42
    .line 43
    iget v0, p0, Lo/g$b;->v:I

    .line 44
    .line 45
    if-ltz v0, :cond_1

    .line 46
    .line 47
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setShowAsAction(I)V

    .line 48
    .line 49
    .line 50
    :cond_1
    iget-object v0, p0, Lo/g$b;->y:Ljava/lang/String;

    .line 51
    .line 52
    iget-object v1, p0, Lo/g$b;->E:Lo/g;

    .line 53
    .line 54
    if-eqz v0, :cond_4

    .line 55
    .line 56
    iget-object v0, v1, Lo/g;->c:Landroid/content/Context;

    .line 57
    .line 58
    invoke-virtual {v0}, Landroid/content/Context;->isRestricted()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-nez v0, :cond_3

    .line 63
    .line 64
    new-instance v0, Lo/g$a;

    .line 65
    .line 66
    iget-object v4, v1, Lo/g;->d:Ljava/lang/Object;

    .line 67
    .line 68
    if-nez v4, :cond_2

    .line 69
    .line 70
    iget-object v4, v1, Lo/g;->c:Landroid/content/Context;

    .line 71
    .line 72
    invoke-static {v4}, Lo/g;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    iput-object v4, v1, Lo/g;->d:Ljava/lang/Object;

    .line 77
    .line 78
    :cond_2
    iget-object v4, v1, Lo/g;->d:Ljava/lang/Object;

    .line 79
    .line 80
    iget-object v5, p0, Lo/g$b;->y:Ljava/lang/String;

    .line 81
    .line 82
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 83
    .line 84
    .line 85
    iput-object v4, v0, Lo/g$a;->a:Ljava/lang/Object;

    .line 86
    .line 87
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    :try_start_0
    sget-object v6, Lo/g$a;->c:[Ljava/lang/Class;

    .line 92
    .line 93
    invoke-virtual {v4, v5, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    iput-object v6, v0, Lo/g$a;->b:Ljava/lang/reflect/Method;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 98
    .line 99
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setOnMenuItemClickListener(Landroid/view/MenuItem$OnMenuItemClickListener;)Landroid/view/MenuItem;

    .line 100
    .line 101
    .line 102
    goto :goto_1

    .line 103
    :catch_0
    move-exception p0

    .line 104
    new-instance p1, Landroid/view/InflateException;

    .line 105
    .line 106
    const-string v0, "Couldn\'t resolve menu item onClick handler "

    .line 107
    .line 108
    const-string v1, " in class "

    .line 109
    .line 110
    invoke-static {v0, v5, v1}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    invoke-virtual {v4}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    invoke-direct {p1, v0}, Landroid/view/InflateException;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p1, p0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 129
    .line 130
    .line 131
    throw p1

    .line 132
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 133
    .line 134
    const-string p1, "The android:onClick attribute cannot be used within a restricted context"

    .line 135
    .line 136
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 137
    .line 138
    .line 139
    throw p0

    .line 140
    :cond_4
    :goto_1
    iget v0, p0, Lo/g$b;->r:I

    .line 141
    .line 142
    const/4 v4, 0x2

    .line 143
    if-lt v0, v4, :cond_7

    .line 144
    .line 145
    instance-of v0, p1, Landroidx/appcompat/view/menu/h;

    .line 146
    .line 147
    if-eqz v0, :cond_5

    .line 148
    .line 149
    move-object v0, p1

    .line 150
    check-cast v0, Landroidx/appcompat/view/menu/h;

    .line 151
    .line 152
    invoke-virtual {v0, v3}, Landroidx/appcompat/view/menu/h;->d(Z)V

    .line 153
    .line 154
    .line 155
    goto :goto_2

    .line 156
    :cond_5
    instance-of v0, p1, Lp/c;

    .line 157
    .line 158
    if-eqz v0, :cond_7

    .line 159
    .line 160
    move-object v0, p1

    .line 161
    check-cast v0, Lp/c;

    .line 162
    .line 163
    :try_start_1
    iget-object v4, v0, Lp/c;->e:Ljava/lang/reflect/Method;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    .line 164
    .line 165
    iget-object v5, v0, Lp/c;->d:Lp2/b;

    .line 166
    .line 167
    if-nez v4, :cond_6

    .line 168
    .line 169
    :try_start_2
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    const-string v6, "setExclusiveCheckable"

    .line 174
    .line 175
    sget-object v7, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 176
    .line 177
    filled-new-array {v7}, [Ljava/lang/Class;

    .line 178
    .line 179
    .line 180
    move-result-object v7

    .line 181
    invoke-virtual {v4, v6, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 182
    .line 183
    .line 184
    move-result-object v4

    .line 185
    iput-object v4, v0, Lp/c;->e:Ljava/lang/reflect/Method;

    .line 186
    .line 187
    :cond_6
    iget-object v0, v0, Lp/c;->e:Ljava/lang/reflect/Method;

    .line 188
    .line 189
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 190
    .line 191
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    invoke-virtual {v0, v5, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 196
    .line 197
    .line 198
    :catch_1
    :cond_7
    :goto_2
    iget-object v0, p0, Lo/g$b;->x:Ljava/lang/String;

    .line 199
    .line 200
    if-eqz v0, :cond_8

    .line 201
    .line 202
    sget-object v2, Lo/g;->e:[Ljava/lang/Class;

    .line 203
    .line 204
    iget-object v1, v1, Lo/g;->a:[Ljava/lang/Object;

    .line 205
    .line 206
    invoke-virtual {p0, v0, v2, v1}, Lo/g$b;->a(Ljava/lang/String;[Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    check-cast v0, Landroid/view/View;

    .line 211
    .line 212
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setActionView(Landroid/view/View;)Landroid/view/MenuItem;

    .line 213
    .line 214
    .line 215
    move v2, v3

    .line 216
    :cond_8
    iget v0, p0, Lo/g$b;->w:I

    .line 217
    .line 218
    if-lez v0, :cond_9

    .line 219
    .line 220
    if-nez v2, :cond_9

    .line 221
    .line 222
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setActionView(I)Landroid/view/MenuItem;

    .line 223
    .line 224
    .line 225
    :cond_9
    iget-object v0, p0, Lo/g$b;->z:Lx2/b;

    .line 226
    .line 227
    if-eqz v0, :cond_a

    .line 228
    .line 229
    instance-of v1, p1, Lp2/b;

    .line 230
    .line 231
    if-eqz v1, :cond_a

    .line 232
    .line 233
    move-object v1, p1

    .line 234
    check-cast v1, Lp2/b;

    .line 235
    .line 236
    invoke-interface {v1, v0}, Lp2/b;->h(Lx2/b;)Lp2/b;

    .line 237
    .line 238
    .line 239
    :cond_a
    iget-object v0, p0, Lo/g$b;->A:Ljava/lang/CharSequence;

    .line 240
    .line 241
    instance-of v1, p1, Lp2/b;

    .line 242
    .line 243
    if-eqz v1, :cond_b

    .line 244
    .line 245
    move-object v2, p1

    .line 246
    check-cast v2, Lp2/b;

    .line 247
    .line 248
    invoke-interface {v2, v0}, Lp2/b;->setContentDescription(Ljava/lang/CharSequence;)Lp2/b;

    .line 249
    .line 250
    .line 251
    goto :goto_3

    .line 252
    :cond_b
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setContentDescription(Ljava/lang/CharSequence;)Landroid/view/MenuItem;

    .line 253
    .line 254
    .line 255
    :goto_3
    iget-object v0, p0, Lo/g$b;->B:Ljava/lang/CharSequence;

    .line 256
    .line 257
    if-eqz v1, :cond_c

    .line 258
    .line 259
    move-object v2, p1

    .line 260
    check-cast v2, Lp2/b;

    .line 261
    .line 262
    invoke-interface {v2, v0}, Lp2/b;->setTooltipText(Ljava/lang/CharSequence;)Lp2/b;

    .line 263
    .line 264
    .line 265
    goto :goto_4

    .line 266
    :cond_c
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setTooltipText(Ljava/lang/CharSequence;)Landroid/view/MenuItem;

    .line 267
    .line 268
    .line 269
    :goto_4
    iget-char v0, p0, Lo/g$b;->n:C

    .line 270
    .line 271
    iget v2, p0, Lo/g$b;->o:I

    .line 272
    .line 273
    if-eqz v1, :cond_d

    .line 274
    .line 275
    move-object v3, p1

    .line 276
    check-cast v3, Lp2/b;

    .line 277
    .line 278
    invoke-interface {v3, v0, v2}, Lp2/b;->setAlphabeticShortcut(CI)Landroid/view/MenuItem;

    .line 279
    .line 280
    .line 281
    goto :goto_5

    .line 282
    :cond_d
    invoke-interface {p1, v0, v2}, Landroid/view/MenuItem;->setAlphabeticShortcut(CI)Landroid/view/MenuItem;

    .line 283
    .line 284
    .line 285
    :goto_5
    iget-char v0, p0, Lo/g$b;->p:C

    .line 286
    .line 287
    iget v2, p0, Lo/g$b;->q:I

    .line 288
    .line 289
    if-eqz v1, :cond_e

    .line 290
    .line 291
    move-object v3, p1

    .line 292
    check-cast v3, Lp2/b;

    .line 293
    .line 294
    invoke-interface {v3, v0, v2}, Lp2/b;->setNumericShortcut(CI)Landroid/view/MenuItem;

    .line 295
    .line 296
    .line 297
    goto :goto_6

    .line 298
    :cond_e
    invoke-interface {p1, v0, v2}, Landroid/view/MenuItem;->setNumericShortcut(CI)Landroid/view/MenuItem;

    .line 299
    .line 300
    .line 301
    :goto_6
    iget-object v0, p0, Lo/g$b;->D:Landroid/graphics/PorterDuff$Mode;

    .line 302
    .line 303
    if-eqz v0, :cond_10

    .line 304
    .line 305
    if-eqz v1, :cond_f

    .line 306
    .line 307
    move-object v2, p1

    .line 308
    check-cast v2, Lp2/b;

    .line 309
    .line 310
    invoke-interface {v2, v0}, Lp2/b;->setIconTintMode(Landroid/graphics/PorterDuff$Mode;)Landroid/view/MenuItem;

    .line 311
    .line 312
    .line 313
    goto :goto_7

    .line 314
    :cond_f
    invoke-interface {p1, v0}, Landroid/view/MenuItem;->setIconTintMode(Landroid/graphics/PorterDuff$Mode;)Landroid/view/MenuItem;

    .line 315
    .line 316
    .line 317
    :cond_10
    :goto_7
    iget-object p0, p0, Lo/g$b;->C:Landroid/content/res/ColorStateList;

    .line 318
    .line 319
    if-eqz p0, :cond_12

    .line 320
    .line 321
    if-eqz v1, :cond_11

    .line 322
    .line 323
    check-cast p1, Lp2/b;

    .line 324
    .line 325
    invoke-interface {p1, p0}, Lp2/b;->setIconTintList(Landroid/content/res/ColorStateList;)Landroid/view/MenuItem;

    .line 326
    .line 327
    .line 328
    goto :goto_8

    .line 329
    :cond_11
    invoke-interface {p1, p0}, Landroid/view/MenuItem;->setIconTintList(Landroid/content/res/ColorStateList;)Landroid/view/MenuItem;

    .line 330
    .line 331
    .line 332
    :cond_12
    :goto_8
    return-void
.end method
