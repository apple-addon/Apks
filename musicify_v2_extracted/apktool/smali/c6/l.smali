.class public final Lc6/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lc6/h;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc6/l$a;
    }
.end annotation


# instance fields
.field public final a:Landroid/net/Uri;

.field public final b:Li6/k;


# direct methods
.method public constructor <init>(Landroid/net/Uri;Li6/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc6/l;->a:Landroid/net/Uri;

    .line 5
    .line 6
    iput-object p2, p0, Lc6/l;->b:Li6/k;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lc6/g;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lc6/l;->a:Landroid/net/Uri;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "Invalid android.resource URI: "

    .line 8
    .line 9
    if-eqz v0, :cond_c

    .line 10
    .line 11
    invoke-static {v0}, LGj/A;->Q(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    if-eqz v0, :cond_c

    .line 20
    .line 21
    invoke-virtual {p1}, Landroid/net/Uri;->getPathSegments()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-static {v2}, Lbi/v;->m0(Ljava/util/List;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Ljava/lang/String;

    .line 30
    .line 31
    if-eqz v2, :cond_b

    .line 32
    .line 33
    invoke-static {v2}, LGj/v;->q(Ljava/lang/String;)Ljava/lang/Integer;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    if-eqz v2, :cond_b

    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 40
    .line 41
    .line 42
    move-result p1

    .line 43
    iget-object p0, p0, Lc6/l;->b:Li6/k;

    .line 44
    .line 45
    iget-object v1, p0, Li6/k;->a:Landroid/content/Context;

    .line 46
    .line 47
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_1

    .line 56
    .line 57
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    invoke-virtual {v1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {v2, v0}, Landroid/content/pm/PackageManager;->getResourcesForApplication(Ljava/lang/String;)Landroid/content/res/Resources;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    :goto_1
    new-instance v3, Landroid/util/TypedValue;

    .line 71
    .line 72
    invoke-direct {v3}, Landroid/util/TypedValue;-><init>()V

    .line 73
    .line 74
    .line 75
    const/4 v4, 0x1

    .line 76
    invoke-virtual {v2, p1, v3, v4}, Landroid/content/res/Resources;->getValue(ILandroid/util/TypedValue;Z)V

    .line 77
    .line 78
    .line 79
    iget-object v3, v3, Landroid/util/TypedValue;->string:Ljava/lang/CharSequence;

    .line 80
    .line 81
    const/4 v5, 0x6

    .line 82
    const/16 v6, 0x2f

    .line 83
    .line 84
    const/4 v7, 0x0

    .line 85
    invoke-static {v3, v6, v7, v5}, LGj/A;->R(Ljava/lang/CharSequence;CII)I

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    invoke-interface {v3, v5, v6}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    invoke-static {}, Landroid/webkit/MimeTypeMap;->getSingleton()Landroid/webkit/MimeTypeMap;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    invoke-static {v5, v3}, Ln6/g;->b(Landroid/webkit/MimeTypeMap;Ljava/lang/String;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v3

    .line 109
    const-string v5, "text/xml"

    .line 110
    .line 111
    invoke-static {v3, v5}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    if-eqz v5, :cond_a

    .line 116
    .line 117
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-virtual {v0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    const-string v3, "Invalid resource ID: "

    .line 126
    .line 127
    if-eqz v0, :cond_3

    .line 128
    .line 129
    invoke-static {v1, p1}, LBj/a;->f(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    if-eqz v0, :cond_2

    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_2
    invoke-static {p1, v3}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 141
    .line 142
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    throw p1

    .line 150
    :cond_3
    invoke-virtual {v2, p1}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    invoke-interface {v0}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 155
    .line 156
    .line 157
    move-result v5

    .line 158
    :goto_2
    const/4 v6, 0x2

    .line 159
    if-eq v5, v6, :cond_4

    .line 160
    .line 161
    if-eq v5, v4, :cond_4

    .line 162
    .line 163
    invoke-interface {v0}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 164
    .line 165
    .line 166
    move-result v5

    .line 167
    goto :goto_2

    .line 168
    :cond_4
    if-ne v5, v6, :cond_9

    .line 169
    .line 170
    invoke-virtual {v1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    sget-object v5, Lm2/g;->a:Ljava/lang/ThreadLocal;

    .line 175
    .line 176
    invoke-virtual {v2, p1, v0}, Landroid/content/res/Resources;->getDrawable(ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    if-eqz v0, :cond_8

    .line 181
    .line 182
    :goto_3
    instance-of p1, v0, Landroid/graphics/drawable/VectorDrawable;

    .line 183
    .line 184
    if-nez p1, :cond_6

    .line 185
    .line 186
    instance-of p1, v0, Lw5/f;

    .line 187
    .line 188
    if-eqz p1, :cond_5

    .line 189
    .line 190
    goto :goto_4

    .line 191
    :cond_5
    move v4, v7

    .line 192
    :cond_6
    :goto_4
    new-instance p1, Lc6/f;

    .line 193
    .line 194
    if-eqz v4, :cond_7

    .line 195
    .line 196
    iget-object v2, p0, Li6/k;->b:Landroid/graphics/Bitmap$Config;

    .line 197
    .line 198
    iget-object v3, p0, Li6/k;->d:Lj6/g;

    .line 199
    .line 200
    iget-object v5, p0, Li6/k;->e:Lj6/f;

    .line 201
    .line 202
    iget-boolean p0, p0, Li6/k;->f:Z

    .line 203
    .line 204
    invoke-static {v0, v2, v3, v5, p0}, Ln6/i;->a(Landroid/graphics/drawable/Drawable;Landroid/graphics/Bitmap$Config;Lj6/g;Lj6/f;Z)Landroid/graphics/Bitmap;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    new-instance v1, Landroid/graphics/drawable/BitmapDrawable;

    .line 213
    .line 214
    invoke-direct {v1, v0, p0}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/content/res/Resources;Landroid/graphics/Bitmap;)V

    .line 215
    .line 216
    .line 217
    move-object v0, v1

    .line 218
    :cond_7
    sget-object p0, LZ5/f;->DISK:LZ5/f;

    .line 219
    .line 220
    invoke-direct {p1, v0, v4, p0}, Lc6/f;-><init>(Landroid/graphics/drawable/Drawable;ZLZ5/f;)V

    .line 221
    .line 222
    .line 223
    return-object p1

    .line 224
    :cond_8
    invoke-static {p1, v3}, LF9/c;->a(ILjava/lang/String;)Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object p0

    .line 228
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 229
    .line 230
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object p0

    .line 234
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    throw p1

    .line 238
    :cond_9
    new-instance p0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 239
    .line 240
    const-string p1, "No start tag found."

    .line 241
    .line 242
    invoke-direct {p0, p1}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    throw p0

    .line 246
    :cond_a
    new-instance p0, Landroid/util/TypedValue;

    .line 247
    .line 248
    invoke-direct {p0}, Landroid/util/TypedValue;-><init>()V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v2, p1, p0}, Landroid/content/res/Resources;->openRawResource(ILandroid/util/TypedValue;)Ljava/io/InputStream;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    new-instance v0, Lc6/m;

    .line 256
    .line 257
    invoke-static {p1}, Lwk/v;->f(Ljava/io/InputStream;)Lwk/r;

    .line 258
    .line 259
    .line 260
    move-result-object p1

    .line 261
    invoke-static {p1}, Lwk/v;->b(Lwk/I;)Lwk/C;

    .line 262
    .line 263
    .line 264
    move-result-object p1

    .line 265
    new-instance v2, LZ5/s;

    .line 266
    .line 267
    iget p0, p0, Landroid/util/TypedValue;->density:I

    .line 268
    .line 269
    invoke-direct {v2, p0}, LZ5/s;-><init>(I)V

    .line 270
    .line 271
    .line 272
    new-instance p0, LZ5/t;

    .line 273
    .line 274
    new-instance v4, LZ5/r;

    .line 275
    .line 276
    invoke-direct {v4, v1}, LZ5/r;-><init>(Landroid/content/Context;)V

    .line 277
    .line 278
    .line 279
    invoke-direct {p0, p1, v4, v2}, LZ5/t;-><init>(Lwk/h;Loi/a;LZ5/p$a;)V

    .line 280
    .line 281
    .line 282
    sget-object p1, LZ5/f;->DISK:LZ5/f;

    .line 283
    .line 284
    invoke-direct {v0, p0, v3, p1}, Lc6/m;-><init>(LZ5/p;Ljava/lang/String;LZ5/f;)V

    .line 285
    .line 286
    .line 287
    return-object v0

    .line 288
    :cond_b
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 289
    .line 290
    invoke-static {p1, v1}, LJ3/C;->e(Landroid/net/Uri;Ljava/lang/String;)Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    move-result-object p1

    .line 294
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 295
    .line 296
    .line 297
    throw p0

    .line 298
    :cond_c
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 299
    .line 300
    invoke-static {p1, v1}, LJ3/C;->e(Landroid/net/Uri;Ljava/lang/String;)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object p1

    .line 304
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    throw p0
.end method
