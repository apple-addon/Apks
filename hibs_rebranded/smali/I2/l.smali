.class public LI2/l;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI2/l$a;
    }
.end annotation


# static fields
.field public static final o:Ljava/lang/String; = "Glide"

.field public static volatile p:LI2/l;


# instance fields
.field public final a:LT2/c;

.field public final b:LO2/d;

.field public final c:LP2/c;

.field public final d:LQ2/i;

.field public final e:LM2/a;

.field public final f:Lcom/bumptech/glide/request/target/g;

.field public final g:Ld3/g;

.field public final h:Lg3/c;

.field public final i:LX2/f;

.field public final j:Lc3/f;

.field public final k:LX2/i;

.field public final l:Lc3/f;

.field public final m:Landroid/os/Handler;

.field public final n:LS2/b;


# direct methods
.method public constructor <init>(LO2/d;LQ2/i;LP2/c;Landroid/content/Context;LM2/a;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/bumptech/glide/request/target/g;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/bumptech/glide/request/target/g;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LI2/l;->f:Lcom/bumptech/glide/request/target/g;

    .line 10
    .line 11
    new-instance v0, Ld3/g;

    .line 12
    .line 13
    invoke-direct {v0}, Ld3/g;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LI2/l;->g:Ld3/g;

    .line 17
    .line 18
    iput-object p1, p0, LI2/l;->b:LO2/d;

    .line 19
    .line 20
    iput-object p3, p0, LI2/l;->c:LP2/c;

    .line 21
    .line 22
    iput-object p2, p0, LI2/l;->d:LQ2/i;

    .line 23
    .line 24
    iput-object p5, p0, LI2/l;->e:LM2/a;

    .line 25
    .line 26
    new-instance p1, LT2/c;

    .line 27
    .line 28
    invoke-direct {p1, p4}, LT2/c;-><init>(Landroid/content/Context;)V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, LI2/l;->a:LT2/c;

    .line 32
    .line 33
    new-instance p1, Landroid/os/Handler;

    .line 34
    .line 35
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-direct {p1, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, LI2/l;->m:Landroid/os/Handler;

    .line 43
    .line 44
    new-instance p1, LS2/b;

    .line 45
    .line 46
    invoke-direct {p1, p2, p3, p5}, LS2/b;-><init>(LQ2/i;LP2/c;LM2/a;)V

    .line 47
    .line 48
    .line 49
    iput-object p1, p0, LI2/l;->n:LS2/b;

    .line 50
    .line 51
    new-instance p1, Lg3/c;

    .line 52
    .line 53
    invoke-direct {p1}, Lg3/c;-><init>()V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, LI2/l;->h:Lg3/c;

    .line 57
    .line 58
    new-instance p2, LX2/o;

    .line 59
    .line 60
    invoke-direct {p2, p3, p5}, LX2/o;-><init>(LP2/c;LM2/a;)V

    .line 61
    .line 62
    .line 63
    const-class v1, Ljava/io/InputStream;

    .line 64
    .line 65
    const-class v2, Landroid/graphics/Bitmap;

    .line 66
    .line 67
    invoke-virtual {p1, v1, v2, p2}, Lg3/c;->b(Ljava/lang/Class;Ljava/lang/Class;Lg3/b;)V

    .line 68
    .line 69
    .line 70
    new-instance v3, LX2/g;

    .line 71
    .line 72
    invoke-direct {v3, p3, p5}, LX2/g;-><init>(LP2/c;LM2/a;)V

    .line 73
    .line 74
    .line 75
    const-class p5, Landroid/os/ParcelFileDescriptor;

    .line 76
    .line 77
    invoke-virtual {p1, p5, v2, v3}, Lg3/c;->b(Ljava/lang/Class;Ljava/lang/Class;Lg3/b;)V

    .line 78
    .line 79
    .line 80
    new-instance v4, LX2/m;

    .line 81
    .line 82
    invoke-direct {v4, p2, v3}, LX2/m;-><init>(Lg3/b;Lg3/b;)V

    .line 83
    .line 84
    .line 85
    const-class p2, LT2/g;

    .line 86
    .line 87
    invoke-virtual {p1, p2, v2, v4}, Lg3/c;->b(Ljava/lang/Class;Ljava/lang/Class;Lg3/b;)V

    .line 88
    .line 89
    .line 90
    new-instance v3, Lb3/c;

    .line 91
    .line 92
    invoke-direct {v3, p4, p3}, Lb3/c;-><init>(Landroid/content/Context;LP2/c;)V

    .line 93
    .line 94
    .line 95
    const-class v5, Lb3/b;

    .line 96
    .line 97
    invoke-virtual {p1, v1, v5, v3}, Lg3/c;->b(Ljava/lang/Class;Ljava/lang/Class;Lg3/b;)V

    .line 98
    .line 99
    .line 100
    new-instance v5, Lc3/g;

    .line 101
    .line 102
    invoke-direct {v5, v4, v3, p3}, Lc3/g;-><init>(Lg3/b;Lg3/b;LP2/c;)V

    .line 103
    .line 104
    .line 105
    const-class v3, Lc3/a;

    .line 106
    .line 107
    invoke-virtual {p1, p2, v3, v5}, Lg3/c;->b(Ljava/lang/Class;Ljava/lang/Class;Lg3/b;)V

    .line 108
    .line 109
    .line 110
    new-instance p2, La3/d;

    .line 111
    .line 112
    invoke-direct {p2}, La3/d;-><init>()V

    .line 113
    .line 114
    .line 115
    const-class v4, Ljava/io/File;

    .line 116
    .line 117
    invoke-virtual {p1, v1, v4, p2}, Lg3/c;->b(Ljava/lang/Class;Ljava/lang/Class;Lg3/b;)V

    .line 118
    .line 119
    .line 120
    new-instance p1, LU2/a$a;

    .line 121
    .line 122
    invoke-direct {p1}, LU2/a$a;-><init>()V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0, v4, p5, p1}, LI2/l;->C(Ljava/lang/Class;Ljava/lang/Class;LT2/m;)V

    .line 126
    .line 127
    .line 128
    new-instance p1, LV2/e$a;

    .line 129
    .line 130
    invoke-direct {p1}, LV2/e$a;-><init>()V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p0, v4, v1, p1}, LI2/l;->C(Ljava/lang/Class;Ljava/lang/Class;LT2/m;)V

    .line 134
    .line 135
    .line 136
    sget-object p1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 137
    .line 138
    new-instance p2, LU2/c$a;

    .line 139
    .line 140
    invoke-direct {p2}, LU2/c$a;-><init>()V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p0, p1, p5, p2}, LI2/l;->C(Ljava/lang/Class;Ljava/lang/Class;LT2/m;)V

    .line 144
    .line 145
    .line 146
    new-instance p2, LV2/g$a;

    .line 147
    .line 148
    invoke-direct {p2}, LV2/g$a;-><init>()V

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, p1, v1, p2}, LI2/l;->C(Ljava/lang/Class;Ljava/lang/Class;LT2/m;)V

    .line 152
    .line 153
    .line 154
    new-instance p1, LU2/c$a;

    .line 155
    .line 156
    invoke-direct {p1}, LU2/c$a;-><init>()V

    .line 157
    .line 158
    .line 159
    const-class p2, Ljava/lang/Integer;

    .line 160
    .line 161
    invoke-virtual {p0, p2, p5, p1}, LI2/l;->C(Ljava/lang/Class;Ljava/lang/Class;LT2/m;)V

    .line 162
    .line 163
    .line 164
    new-instance p1, LV2/g$a;

    .line 165
    .line 166
    invoke-direct {p1}, LV2/g$a;-><init>()V

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0, p2, v1, p1}, LI2/l;->C(Ljava/lang/Class;Ljava/lang/Class;LT2/m;)V

    .line 170
    .line 171
    .line 172
    new-instance p1, LU2/d$a;

    .line 173
    .line 174
    invoke-direct {p1}, LU2/d$a;-><init>()V

    .line 175
    .line 176
    .line 177
    const-class p2, Ljava/lang/String;

    .line 178
    .line 179
    invoke-virtual {p0, p2, p5, p1}, LI2/l;->C(Ljava/lang/Class;Ljava/lang/Class;LT2/m;)V

    .line 180
    .line 181
    .line 182
    new-instance p1, LV2/h$a;

    .line 183
    .line 184
    invoke-direct {p1}, LV2/h$a;-><init>()V

    .line 185
    .line 186
    .line 187
    invoke-virtual {p0, p2, v1, p1}, LI2/l;->C(Ljava/lang/Class;Ljava/lang/Class;LT2/m;)V

    .line 188
    .line 189
    .line 190
    new-instance p1, LU2/e$a;

    .line 191
    .line 192
    invoke-direct {p1}, LU2/e$a;-><init>()V

    .line 193
    .line 194
    .line 195
    const-class p2, Landroid/net/Uri;

    .line 196
    .line 197
    invoke-virtual {p0, p2, p5, p1}, LI2/l;->C(Ljava/lang/Class;Ljava/lang/Class;LT2/m;)V

    .line 198
    .line 199
    .line 200
    new-instance p1, LV2/i$a;

    .line 201
    .line 202
    invoke-direct {p1}, LV2/i$a;-><init>()V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p0, p2, v1, p1}, LI2/l;->C(Ljava/lang/Class;Ljava/lang/Class;LT2/m;)V

    .line 206
    .line 207
    .line 208
    new-instance p1, LV2/j$a;

    .line 209
    .line 210
    invoke-direct {p1}, LV2/j$a;-><init>()V

    .line 211
    .line 212
    .line 213
    const-class p2, Ljava/net/URL;

    .line 214
    .line 215
    invoke-virtual {p0, p2, v1, p1}, LI2/l;->C(Ljava/lang/Class;Ljava/lang/Class;LT2/m;)V

    .line 216
    .line 217
    .line 218
    new-instance p1, LV2/b$a;

    .line 219
    .line 220
    invoke-direct {p1}, LV2/b$a;-><init>()V

    .line 221
    .line 222
    .line 223
    const-class p2, LT2/d;

    .line 224
    .line 225
    invoke-virtual {p0, p2, v1, p1}, LI2/l;->C(Ljava/lang/Class;Ljava/lang/Class;LT2/m;)V

    .line 226
    .line 227
    .line 228
    new-instance p1, LV2/d$a;

    .line 229
    .line 230
    invoke-direct {p1}, LV2/d$a;-><init>()V

    .line 231
    .line 232
    .line 233
    const-class p2, [B

    .line 234
    .line 235
    invoke-virtual {p0, p2, v1, p1}, LI2/l;->C(Ljava/lang/Class;Ljava/lang/Class;LT2/m;)V

    .line 236
    .line 237
    .line 238
    new-instance p1, Ld3/e;

    .line 239
    .line 240
    invoke-virtual {p4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 241
    .line 242
    .line 243
    move-result-object p2

    .line 244
    invoke-direct {p1, p2, p3}, Ld3/e;-><init>(Landroid/content/res/Resources;LP2/c;)V

    .line 245
    .line 246
    .line 247
    const-class p2, LX2/j;

    .line 248
    .line 249
    invoke-virtual {v0, v2, p2, p1}, Ld3/g;->b(Ljava/lang/Class;Ljava/lang/Class;Ld3/f;)V

    .line 250
    .line 251
    .line 252
    new-instance p1, Ld3/c;

    .line 253
    .line 254
    new-instance p2, Ld3/e;

    .line 255
    .line 256
    invoke-virtual {p4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 257
    .line 258
    .line 259
    move-result-object p4

    .line 260
    invoke-direct {p2, p4, p3}, Ld3/e;-><init>(Landroid/content/res/Resources;LP2/c;)V

    .line 261
    .line 262
    .line 263
    invoke-direct {p1, p2}, Ld3/c;-><init>(Ld3/f;)V

    .line 264
    .line 265
    .line 266
    const-class p2, LZ2/b;

    .line 267
    .line 268
    invoke-virtual {v0, v3, p2, p1}, Ld3/g;->b(Ljava/lang/Class;Ljava/lang/Class;Ld3/f;)V

    .line 269
    .line 270
    .line 271
    new-instance p1, LX2/f;

    .line 272
    .line 273
    invoke-direct {p1, p3}, LX2/f;-><init>(LP2/c;)V

    .line 274
    .line 275
    .line 276
    iput-object p1, p0, LI2/l;->i:LX2/f;

    .line 277
    .line 278
    new-instance p2, Lc3/f;

    .line 279
    .line 280
    invoke-direct {p2, p3, p1}, Lc3/f;-><init>(LP2/c;LM2/g;)V

    .line 281
    .line 282
    .line 283
    iput-object p2, p0, LI2/l;->j:Lc3/f;

    .line 284
    .line 285
    new-instance p1, LX2/i;

    .line 286
    .line 287
    invoke-direct {p1, p3}, LX2/i;-><init>(LP2/c;)V

    .line 288
    .line 289
    .line 290
    iput-object p1, p0, LI2/l;->k:LX2/i;

    .line 291
    .line 292
    new-instance p2, Lc3/f;

    .line 293
    .line 294
    invoke-direct {p2, p3, p1}, Lc3/f;-><init>(LP2/c;LM2/g;)V

    .line 295
    .line 296
    .line 297
    iput-object p2, p0, LI2/l;->l:Lc3/f;

    .line 298
    .line 299
    return-void
.end method

.method public static A()Z
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget-object v0, LI2/l;->p:LI2/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    return v0
.end method

.method public static E(LI2/m;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-static {}, LI2/l;->A()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LI2/m;->a()LI2/l;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    sput-object p0, LI2/l;->p:LI2/l;

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 15
    .line 16
    const-string v0, "Glide is already setup, check with isSetup() first"

    .line 17
    .line 18
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p0
.end method

.method public static F()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    sput-object v0, LI2/l;->p:LI2/l;

    .line 3
    .line 4
    return-void
.end method

.method public static I(Landroid/app/Activity;)LI2/q;
    .locals 1

    .line 1
    invoke-static {}, Le3/k;->h()Le3/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Le3/k;->c(Landroid/app/Activity;)LI2/q;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static J(Landroid/app/Fragment;)LI2/q;
    .locals 1
    .annotation build Landroid/annotation/TargetApi;
        value = 0xb
    .end annotation

    .line 1
    invoke-static {}, Le3/k;->h()Le3/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Le3/k;->d(Landroid/app/Fragment;)LI2/q;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static K(Landroid/content/Context;)LI2/q;
    .locals 1

    .line 1
    invoke-static {}, Le3/k;->h()Le3/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Le3/k;->e(Landroid/content/Context;)LI2/q;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static L(Landroidx/fragment/app/Fragment;)LI2/q;
    .locals 1

    .line 1
    invoke-static {}, Le3/k;->h()Le3/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Le3/k;->f(Landroidx/fragment/app/Fragment;)LI2/q;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static M(Landroidx/fragment/app/FragmentActivity;)LI2/q;
    .locals 1

    .line 1
    invoke-static {}, Le3/k;->h()Le3/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Le3/k;->g(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static b(Ljava/lang/Class;Landroid/content/Context;)LT2/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Landroid/content/Context;",
            ")",
            "LT2/l<",
            "TT;",
            "Landroid/os/ParcelFileDescriptor;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Landroid/os/ParcelFileDescriptor;

    .line 2
    .line 3
    invoke-static {p0, v0, p1}, LI2/l;->e(Ljava/lang/Class;Ljava/lang/Class;Landroid/content/Context;)LT2/l;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static c(Ljava/lang/Object;Landroid/content/Context;)LT2/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Landroid/content/Context;",
            ")",
            "LT2/l<",
            "TT;",
            "Landroid/os/ParcelFileDescriptor;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Landroid/os/ParcelFileDescriptor;

    .line 2
    .line 3
    invoke-static {p0, v0, p1}, LI2/l;->f(Ljava/lang/Object;Ljava/lang/Class;Landroid/content/Context;)LT2/l;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static e(Ljava/lang/Class;Ljava/lang/Class;Landroid/content/Context;)LT2/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "Y:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/Class<",
            "TY;>;",
            "Landroid/content/Context;",
            ")",
            "LT2/l<",
            "TT;TY;>;"
        }
    .end annotation

    .line 1
    if-nez p0, :cond_1

    .line 2
    .line 3
    const/4 p0, 0x3

    .line 4
    const-string p1, "Glide"

    .line 5
    .line 6
    invoke-static {p1, p0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    const-string p0, "Unable to load null model, setting placeholder only"

    .line 13
    .line 14
    invoke-static {p1, p0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 15
    .line 16
    .line 17
    :cond_0
    const/4 p0, 0x0

    .line 18
    return-object p0

    .line 19
    :cond_1
    invoke-static {p2}, LI2/l;->o(Landroid/content/Context;)LI2/l;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p2}, LI2/l;->w()LT2/c;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-virtual {p2, p0, p1}, LT2/c;->a(Ljava/lang/Class;Ljava/lang/Class;)LT2/l;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0
.end method

.method public static f(Ljava/lang/Object;Ljava/lang/Class;Landroid/content/Context;)LT2/l;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "Y:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Ljava/lang/Class<",
            "TY;>;",
            "Landroid/content/Context;",
            ")",
            "LT2/l<",
            "TT;TY;>;"
        }
    .end annotation

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    :goto_0
    invoke-static {p0, p1, p2}, LI2/l;->e(Ljava/lang/Class;Ljava/lang/Class;Landroid/content/Context;)LT2/l;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public static g(Ljava/lang/Class;Landroid/content/Context;)LT2/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Landroid/content/Context;",
            ")",
            "LT2/l<",
            "TT;",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Ljava/io/InputStream;

    .line 2
    .line 3
    invoke-static {p0, v0, p1}, LI2/l;->e(Ljava/lang/Class;Ljava/lang/Class;Landroid/content/Context;)LT2/l;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static h(Ljava/lang/Object;Landroid/content/Context;)LT2/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;",
            "Landroid/content/Context;",
            ")",
            "LT2/l<",
            "TT;",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Ljava/io/InputStream;

    .line 2
    .line 3
    invoke-static {p0, v0, p1}, LI2/l;->f(Ljava/lang/Object;Ljava/lang/Class;Landroid/content/Context;)LT2/l;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static j(Landroid/view/View;)V
    .locals 1

    .line 1
    new-instance v0, LI2/l$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LI2/l$a;-><init>(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, LI2/l;->k(Lcom/bumptech/glide/request/target/m;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static k(Lcom/bumptech/glide/request/target/m;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/bumptech/glide/request/target/m<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    invoke-interface {p0}, Lcom/bumptech/glide/request/target/m;->getRequest()Lh3/c;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-interface {v0}, Lh3/c;->clear()V

    .line 11
    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-interface {p0, v0}, Lcom/bumptech/glide/request/target/m;->setRequest(Lh3/c;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public static l(Lh3/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh3/a<",
            "*>;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p0}, Lh3/a;->clear()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static o(Landroid/content/Context;)LI2/l;
    .locals 5

    .line 1
    sget-object v0, LI2/l;->p:LI2/l;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    const-class v0, LI2/l;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    sget-object v1, LI2/l;->p:LI2/l;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    new-instance v1, Lf3/b;

    .line 17
    .line 18
    invoke-direct {v1, p0}, Lf3/b;-><init>(Landroid/content/Context;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Lf3/b;->a()Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    new-instance v2, LI2/m;

    .line 26
    .line 27
    invoke-direct {v2, p0}, LI2/m;-><init>(Landroid/content/Context;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 35
    .line 36
    .line 37
    move-result v4

    .line 38
    if-eqz v4, :cond_0

    .line 39
    .line 40
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    check-cast v4, Lf3/a;

    .line 45
    .line 46
    invoke-interface {v4, p0, v2}, Lf3/a;->b(Landroid/content/Context;LI2/m;)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :catchall_0
    move-exception p0

    .line 51
    goto :goto_2

    .line 52
    :cond_0
    invoke-virtual {v2}, LI2/m;->a()LI2/l;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    sput-object v2, LI2/l;->p:LI2/l;

    .line 57
    .line 58
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 63
    .line 64
    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_1

    .line 67
    .line 68
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    check-cast v2, Lf3/a;

    .line 73
    .line 74
    sget-object v3, LI2/l;->p:LI2/l;

    .line 75
    .line 76
    invoke-interface {v2, p0, v3}, Lf3/a;->a(Landroid/content/Context;LI2/l;)V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_1
    monitor-exit v0

    .line 81
    goto :goto_3

    .line 82
    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 83
    throw p0

    .line 84
    :cond_2
    :goto_3
    sget-object p0, LI2/l;->p:LI2/l;

    .line 85
    .line 86
    return-object p0
.end method

.method public static y(Landroid/content/Context;)Ljava/io/File;
    .locals 1

    .line 1
    const-string v0, "image_manager_disk_cache"

    .line 2
    .line 3
    invoke-static {p0, v0}, LI2/l;->z(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static z(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p0, :cond_2

    .line 7
    .line 8
    new-instance v1, Ljava/io/File;

    .line 9
    .line 10
    invoke-direct {v1, p0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    if-nez p0, :cond_1

    .line 18
    .line 19
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_0

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/io/File;->isDirectory()Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    if-nez p0, :cond_1

    .line 30
    .line 31
    :cond_0
    return-object v0

    .line 32
    :cond_1
    return-object v1

    .line 33
    :cond_2
    const/4 p0, 0x6

    .line 34
    const-string p1, "Glide"

    .line 35
    .line 36
    invoke-static {p1, p0}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    if-eqz p0, :cond_3

    .line 41
    .line 42
    const-string p0, "default disk cache dir is null"

    .line 43
    .line 44
    invoke-static {p1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    :cond_3
    return-object v0
.end method


# virtual methods
.method public varargs B([LS2/d$a;)V
    .locals 1

    .line 1
    iget-object v0, p0, LI2/l;->n:LS2/b;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LS2/b;->c([LS2/d$a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public C(Ljava/lang/Class;Ljava/lang/Class;LT2/m;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "Y:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/Class<",
            "TY;>;",
            "LT2/m<",
            "TT;TY;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/l;->a:LT2/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LT2/c;->g(Ljava/lang/Class;Ljava/lang/Class;LT2/m;)LT2/m;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1}, LT2/m;->b()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public D(LI2/o;)V
    .locals 2

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LI2/l;->d:LQ2/i;

    .line 5
    .line 6
    invoke-virtual {p1}, LI2/o;->a()F

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-interface {v0, v1}, LQ2/i;->a(F)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, LI2/l;->c:LP2/c;

    .line 14
    .line 15
    invoke-virtual {p1}, LI2/o;->a()F

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    invoke-interface {v0, p1}, LP2/c;->a(F)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public G(I)V
    .locals 1

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LI2/l;->d:LQ2/i;

    .line 5
    .line 6
    invoke-interface {v0, p1}, LQ2/i;->d(I)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LI2/l;->c:LP2/c;

    .line 10
    .line 11
    invoke-interface {v0, p1}, LP2/c;->d(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public H(Ljava/lang/Class;Ljava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "Y:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/Class<",
            "TY;>;)V"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    iget-object v0, p0, LI2/l;->a:LT2/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LT2/c;->h(Ljava/lang/Class;Ljava/lang/Class;)LT2/m;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-interface {p1}, LT2/m;->b()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public a(Ljava/lang/Class;Ljava/lang/Class;)Lg3/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            "Z:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Ljava/lang/Class<",
            "TZ;>;)",
            "Lg3/b<",
            "TT;TZ;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/l;->h:Lg3/c;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lg3/c;->a(Ljava/lang/Class;Ljava/lang/Class;)Lg3/b;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public d(Landroid/widget/ImageView;Ljava/lang/Class;)Lcom/bumptech/glide/request/target/m;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(",
            "Landroid/widget/ImageView;",
            "Ljava/lang/Class<",
            "TR;>;)",
            "Lcom/bumptech/glide/request/target/m<",
            "TR;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/l;->f:Lcom/bumptech/glide/request/target/g;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lcom/bumptech/glide/request/target/g;->a(Landroid/widget/ImageView;Ljava/lang/Class;)Lcom/bumptech/glide/request/target/m;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public i(Ljava/lang/Class;Ljava/lang/Class;)Ld3/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<Z:",
            "Ljava/lang/Object;",
            "R:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TZ;>;",
            "Ljava/lang/Class<",
            "TR;>;)",
            "Ld3/f<",
            "TZ;TR;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/l;->g:Ld3/g;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Ld3/g;->a(Ljava/lang/Class;Ljava/lang/Class;)Ld3/f;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public m()V
    .locals 1

    .line 1
    invoke-static {}, Lk3/i;->a()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, LI2/l;->v()LO2/d;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, LO2/d;->e()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public n()V
    .locals 1

    .line 1
    invoke-static {}, Lk3/i;->b()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, LI2/l;->d:LQ2/i;

    .line 5
    .line 6
    invoke-interface {v0}, LQ2/i;->e()V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, LI2/l;->c:LP2/c;

    .line 10
    .line 11
    invoke-interface {v0}, LP2/c;->e()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public p()LX2/f;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/l;->i:LX2/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public q()LX2/i;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/l;->k:LX2/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public r()LP2/c;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/l;->c:LP2/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public s()LM2/a;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/l;->e:LM2/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public t()Lc3/f;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/l;->j:Lc3/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public u()Lc3/f;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/l;->l:Lc3/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public v()LO2/d;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/l;->b:LO2/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final w()LT2/c;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/l;->a:LT2/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public x()Landroid/os/Handler;
    .locals 1

    .line 1
    iget-object v0, p0, LI2/l;->m:Landroid/os/Handler;

    .line 2
    .line 3
    return-object v0
.end method
