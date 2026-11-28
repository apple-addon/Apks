.class public final Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$l;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->getCoverArtworkBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Ljava/lang/String;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.collection.mediaapi.controller.NewPlaylistPageController$getCoverArtworkBitmap$2"
    f = "NewPlaylistPageController.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroid/graphics/Bitmap;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Ljava/lang/String;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;",
            "Ljava/lang/String;",
            "Landroid/graphics/Bitmap;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$l;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$l;->a:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$l;->b:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$l;->c:Landroid/graphics/Bitmap;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p1, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$l;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$l;->b:Ljava/lang/String;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$l;->c:Landroid/graphics/Bitmap;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$l;->a:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 8
    .line 9
    invoke-direct {p1, p0, v0, v1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$l;-><init>(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;Ljava/lang/String;Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LNj/G;

    .line 2
    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$l;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$l;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$l;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    const-string v1, "getCoverArtworkBitmap(): unable to save artwork bitmap to file"

    .line 3
    .line 4
    sget-object v2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 5
    .line 6
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 7
    .line 8
    .line 9
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$l;->a:Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getCoverViewPager$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Landroidx/viewpager2/widget/ViewPager2;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz v2, :cond_a

    .line 17
    .line 18
    invoke-virtual {v2}, Landroidx/viewpager2/widget/ViewPager2;->getCurrentItem()I

    .line 19
    .line 20
    .line 21
    move-result v4

    .line 22
    if-nez v4, :cond_0

    .line 23
    .line 24
    goto/16 :goto_8

    .line 25
    .line 26
    :cond_0
    invoke-virtual {v2}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    instance-of v6, v5, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;

    .line 31
    .line 32
    if-eqz v6, :cond_1

    .line 33
    .line 34
    check-cast v5, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$c;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    move-object v5, v3

    .line 38
    :goto_0
    if-eqz v5, :cond_a

    .line 39
    .line 40
    iget-object v5, v5, Landroidx/recyclerview/widget/v;->d:Landroidx/recyclerview/widget/e;

    .line 41
    .line 42
    iget-object v5, v5, Landroidx/recyclerview/widget/e;->f:Ljava/util/List;

    .line 43
    .line 44
    invoke-interface {v5, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    check-cast v5, Ln7/a$a;

    .line 49
    .line 50
    new-instance v6, Ljava/io/File;

    .line 51
    .line 52
    invoke-static {p1}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getCtx$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Landroid/content/Context;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    invoke-virtual {v7}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    .line 57
    .line 58
    .line 59
    move-result-object v7

    .line 60
    iget-object v8, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$l;->b:Ljava/lang/String;

    .line 61
    .line 62
    invoke-direct {v6, v7, v8}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v6}, Ljava/io/File;->exists()Z

    .line 66
    .line 67
    .line 68
    move-result v7

    .line 69
    if-eqz v7, :cond_2

    .line 70
    .line 71
    invoke-virtual {v6}, Ljava/io/File;->delete()Z

    .line 72
    .line 73
    .line 74
    :cond_2
    iget v5, v5, Ln7/a$a;->b:I

    .line 75
    .line 76
    if-gtz v5, :cond_3

    .line 77
    .line 78
    goto/16 :goto_8

    .line 79
    .line 80
    :cond_3
    invoke-static {v2}, Lx2/K;->a(Landroid/view/ViewGroup;)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    instance-of v5, v2, Landroidx/recyclerview/widget/RecyclerView;

    .line 85
    .line 86
    if-eqz v5, :cond_4

    .line 87
    .line 88
    check-cast v2, Landroidx/recyclerview/widget/RecyclerView;

    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_4
    move-object v2, v3

    .line 92
    :goto_1
    if-eqz v2, :cond_a

    .line 93
    .line 94
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    if-eqz v2, :cond_a

    .line 99
    .line 100
    invoke-virtual {v2, v4}, Landroidx/recyclerview/widget/RecyclerView$n;->E(I)Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    if-nez v2, :cond_5

    .line 105
    .line 106
    goto/16 :goto_8

    .line 107
    .line 108
    :cond_5
    const v4, 0x7f0a0119

    .line 109
    .line 110
    .line 111
    invoke-virtual {v2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    const-string v4, "findViewById(...)"

    .line 116
    .line 117
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    check-cast v2, Landroid/view/ViewGroup;

    .line 121
    .line 122
    invoke-static {p1}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getCtx$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Landroid/content/Context;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    invoke-virtual {v4}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 127
    .line 128
    .line 129
    move-result-object v4

    .line 130
    const v5, 0x7f070069

    .line 131
    .line 132
    .line 133
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    invoke-static {p1}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getCtx$p(Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;)Landroid/content/Context;

    .line 138
    .line 139
    .line 140
    move-result-object p1

    .line 141
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 142
    .line 143
    .line 144
    move-result-object p1

    .line 145
    invoke-virtual {p1, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 146
    .line 147
    .line 148
    move-result p1

    .line 149
    sget-object v5, Lcom/apple/android/music/utils/i1;->b:Lcom/apple/android/music/utils/i1;

    .line 150
    .line 151
    sget-object v5, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 152
    .line 153
    invoke-static {v4, p1, v5}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    const-string v7, "createBitmap(...)"

    .line 158
    .line 159
    invoke-static {v5, v7}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    new-instance v7, Landroid/graphics/Canvas;

    .line 163
    .line 164
    invoke-direct {v7, v5}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 165
    .line 166
    .line 167
    const/4 v8, -0x1

    .line 168
    invoke-virtual {v7, v8}, Landroid/graphics/Canvas;->drawColor(I)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 172
    .line 173
    .line 174
    move-result v8

    .line 175
    const/4 v9, 0x0

    .line 176
    :goto_2
    if-ge v9, v8, :cond_9

    .line 177
    .line 178
    invoke-virtual {v2, v9}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 179
    .line 180
    .line 181
    move-result-object v10

    .line 182
    instance-of v11, v10, Landroidx/compose/ui/platform/ComposeView;

    .line 183
    .line 184
    if-eqz v11, :cond_7

    .line 185
    .line 186
    iget-object v10, p0, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController$l;->c:Landroid/graphics/Bitmap;

    .line 187
    .line 188
    if-eqz v10, :cond_6

    .line 189
    .line 190
    sget-object v11, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 191
    .line 192
    invoke-virtual {v10, v11, v0}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    .line 193
    .line 194
    .line 195
    move-result-object v10

    .line 196
    goto :goto_3

    .line 197
    :cond_6
    move-object v10, v3

    .line 198
    goto :goto_3

    .line 199
    :cond_7
    invoke-static {v10}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 200
    .line 201
    .line 202
    sget-object v11, Lcom/apple/android/music/utils/i1;->b:Lcom/apple/android/music/utils/i1;

    .line 203
    .line 204
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 205
    .line 206
    .line 207
    invoke-static {v10, v4, p1}, Lcom/apple/android/music/utils/i1;->v(Landroid/view/View;II)Landroid/graphics/Bitmap;

    .line 208
    .line 209
    .line 210
    move-result-object v10

    .line 211
    :goto_3
    if-eqz v10, :cond_8

    .line 212
    .line 213
    const/4 v11, 0x0

    .line 214
    invoke-virtual {v7, v10, v11, v11, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 215
    .line 216
    .line 217
    :cond_8
    add-int/2addr v9, v0

    .line 218
    goto :goto_2

    .line 219
    :cond_9
    :try_start_0
    new-instance p0, Ljava/io/FileOutputStream;

    .line 220
    .line 221
    invoke-direct {p0, v6}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    .line 222
    .line 223
    .line 224
    sget-object p1, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    .line 225
    .line 226
    const/16 v0, 0x5a

    .line 227
    .line 228
    invoke-virtual {v5, p1, v0, p0}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    .line 229
    .line 230
    .line 231
    invoke-virtual {p0}, Ljava/io/OutputStream;->flush()V

    .line 232
    .line 233
    .line 234
    invoke-virtual {p0}, Ljava/io/FileOutputStream;->close()V

    .line 235
    .line 236
    .line 237
    invoke-static {v6}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    .line 238
    .line 239
    .line 240
    move-result-object p0

    .line 241
    invoke-virtual {p0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object p0
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 245
    return-object p0

    .line 246
    :catch_0
    move-exception p0

    .line 247
    goto :goto_4

    .line 248
    :catch_1
    move-exception p0

    .line 249
    goto :goto_5

    .line 250
    :catch_2
    move-exception p0

    .line 251
    goto :goto_6

    .line 252
    :goto_4
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getTAG$cp()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object p1

    .line 256
    const-string v0, "getCoverArtworkBitmap: exception - unable to save artwork bitmap to file "

    .line 257
    .line 258
    invoke-static {p1, v0, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 259
    .line 260
    .line 261
    move-result p0

    .line 262
    goto :goto_7

    .line 263
    :goto_5
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getTAG$cp()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    invoke-static {p1, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 268
    .line 269
    .line 270
    move-result p0

    .line 271
    goto :goto_7

    .line 272
    :goto_6
    invoke-static {}, Lcom/apple/android/music/collection/mediaapi/controller/NewPlaylistPageController;->access$getTAG$cp()Ljava/lang/String;

    .line 273
    .line 274
    .line 275
    move-result-object p1

    .line 276
    invoke-static {p1, v1, p0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 277
    .line 278
    .line 279
    move-result p0

    .line 280
    :goto_7
    invoke-static {p0}, LNj/K;->c(I)V

    .line 281
    .line 282
    .line 283
    :cond_a
    :goto_8
    return-object v3
.end method
