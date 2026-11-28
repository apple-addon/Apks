.class public final Lma/a;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lgi/i;",
        "Loi/p<",
        "LNj/G;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.provider.WidgetImageProvider$openCoilImage$1"
    f = "WidgetImageProvider.kt"
    l = {
        0x78
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Landroid/os/ParcelFileDescriptor$AutoCloseOutputStream;

.field public b:Landroid/os/ParcelFileDescriptor$AutoCloseOutputStream;

.field public c:I

.field public final synthetic d:Landroid/os/ParcelFileDescriptor;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:F

.field public final synthetic g:Z

.field public final synthetic h:F

.field public final synthetic j:Landroid/content/Context;

.field public final synthetic k:I


# direct methods
.method public constructor <init>(Landroid/os/ParcelFileDescriptor;Ljava/lang/String;FZFLandroid/content/Context;ILkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/ParcelFileDescriptor;",
            "Ljava/lang/String;",
            "FZF",
            "Landroid/content/Context;",
            "I",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lma/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lma/a;->d:Landroid/os/ParcelFileDescriptor;

    .line 2
    .line 3
    iput-object p2, p0, Lma/a;->e:Ljava/lang/String;

    .line 4
    .line 5
    iput p3, p0, Lma/a;->f:F

    .line 6
    .line 7
    iput-boolean p4, p0, Lma/a;->g:Z

    .line 8
    .line 9
    iput p5, p0, Lma/a;->h:F

    .line 10
    .line 11
    iput-object p6, p0, Lma/a;->j:Landroid/content/Context;

    .line 12
    .line 13
    iput p7, p0, Lma/a;->k:I

    .line 14
    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 9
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
    new-instance v0, Lma/a;

    .line 2
    .line 3
    iget-object v6, p0, Lma/a;->j:Landroid/content/Context;

    .line 4
    .line 5
    iget v7, p0, Lma/a;->k:I

    .line 6
    .line 7
    iget-object v1, p0, Lma/a;->d:Landroid/os/ParcelFileDescriptor;

    .line 8
    .line 9
    iget-object v2, p0, Lma/a;->e:Ljava/lang/String;

    .line 10
    .line 11
    iget v3, p0, Lma/a;->f:F

    .line 12
    .line 13
    iget-boolean v4, p0, Lma/a;->g:Z

    .line 14
    .line 15
    iget v5, p0, Lma/a;->h:F

    .line 16
    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, Lma/a;-><init>(Landroid/os/ParcelFileDescriptor;Ljava/lang/String;FZFLandroid/content/Context;ILkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lma/a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lma/a;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lma/a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, Lma/a;->c:I

    .line 4
    .line 5
    iget-object v2, p0, Lma/a;->d:Landroid/os/ParcelFileDescriptor;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v3, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lma/a;->b:Landroid/os/ParcelFileDescriptor$AutoCloseOutputStream;

    .line 13
    .line 14
    iget-object p0, p0, Lma/a;->a:Landroid/os/ParcelFileDescriptor$AutoCloseOutputStream;

    .line 15
    .line 16
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    .line 18
    .line 19
    goto/16 :goto_1

    .line 20
    .line 21
    :catchall_0
    move-exception p1

    .line 22
    goto/16 :goto_4

    .line 23
    .line 24
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p0

    .line 32
    :cond_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    :try_start_1
    new-instance p1, Landroid/os/ParcelFileDescriptor$AutoCloseOutputStream;

    .line 36
    .line 37
    invoke-direct {p1, v2}, Landroid/os/ParcelFileDescriptor$AutoCloseOutputStream;-><init>(Landroid/os/ParcelFileDescriptor;)V

    .line 38
    .line 39
    .line 40
    iget v1, p0, Lma/a;->f:F

    .line 41
    .line 42
    iget-boolean v4, p0, Lma/a;->g:Z

    .line 43
    .line 44
    iget v5, p0, Lma/a;->h:F

    .line 45
    .line 46
    iget-object v6, p0, Lma/a;->j:Landroid/content/Context;

    .line 47
    .line 48
    iget-object v7, p0, Lma/a;->e:Ljava/lang/String;

    .line 49
    .line 50
    iget v8, p0, Lma/a;->k:I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 51
    .line 52
    :try_start_2
    new-instance v9, Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 55
    .line 56
    .line 57
    const/4 v10, 0x0

    .line 58
    cmpl-float v10, v1, v10

    .line 59
    .line 60
    if-lez v10, :cond_2

    .line 61
    .line 62
    new-instance v10, Ll6/b;

    .line 63
    .line 64
    invoke-direct {v10, v1, v1, v1, v1}, Ll6/b;-><init>(FFFF)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    goto :goto_0

    .line 71
    :catchall_1
    move-exception p0

    .line 72
    move-object v11, p1

    .line 73
    move-object p1, p0

    .line 74
    move-object p0, v11

    .line 75
    goto/16 :goto_4

    .line 76
    .line 77
    :cond_2
    :goto_0
    if-eqz v4, :cond_3

    .line 78
    .line 79
    new-instance v4, LT7/d;

    .line 80
    .line 81
    const v10, 0x7f06002b

    .line 82
    .line 83
    .line 84
    invoke-virtual {v6, v10}, Landroid/content/Context;->getColor(I)I

    .line 85
    .line 86
    .line 87
    move-result v10

    .line 88
    invoke-direct {v4, v1, v5, v10}, LT7/d;-><init>(FFI)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {v9, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    :cond_3
    new-instance v1, Li6/g$a;

    .line 95
    .line 96
    invoke-direct {v1, v6}, Li6/g$a;-><init>(Landroid/content/Context;)V

    .line 97
    .line 98
    .line 99
    iput-object v7, v1, Li6/g$a;->c:Ljava/lang/Object;

    .line 100
    .line 101
    invoke-virtual {v1, v8, v8}, Li6/g$a;->e(II)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v9}, Ljava/util/ArrayList;->isEmpty()Z

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    if-nez v4, :cond_4

    .line 109
    .line 110
    invoke-static {v9}, Ln6/b;->a(Ljava/util/List;)Ljava/util/List;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    iput-object v4, v1, Li6/g$a;->g:Ljava/util/List;

    .line 115
    .line 116
    :cond_4
    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 117
    .line 118
    iput-object v4, v1, Li6/g$a;->l:Ljava/lang/Boolean;

    .line 119
    .line 120
    invoke-virtual {v1}, Li6/g$a;->a()Li6/g;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-static {}, Lcom/apple/android/music/common/coil/f;->a()LX5/g;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    iput-object p1, p0, Lma/a;->a:Landroid/os/ParcelFileDescriptor$AutoCloseOutputStream;

    .line 129
    .line 130
    iput-object p1, p0, Lma/a;->b:Landroid/os/ParcelFileDescriptor$AutoCloseOutputStream;

    .line 131
    .line 132
    iput v3, p0, Lma/a;->c:I

    .line 133
    .line 134
    invoke-interface {v4, v1, p0}, LX5/g;->b(Li6/g;Lgi/c;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 138
    if-ne p0, v0, :cond_5

    .line 139
    .line 140
    return-object v0

    .line 141
    :cond_5
    move-object v0, p1

    .line 142
    move-object p1, p0

    .line 143
    move-object p0, v0

    .line 144
    :goto_1
    :try_start_3
    check-cast p1, Li6/h;

    .line 145
    .line 146
    invoke-virtual {p1}, Li6/h;->a()Landroid/graphics/drawable/Drawable;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    instance-of v1, p1, Landroid/graphics/drawable/BitmapDrawable;

    .line 151
    .line 152
    const/4 v3, 0x0

    .line 153
    if-eqz v1, :cond_6

    .line 154
    .line 155
    check-cast p1, Landroid/graphics/drawable/BitmapDrawable;

    .line 156
    .line 157
    goto :goto_2

    .line 158
    :cond_6
    move-object p1, v3

    .line 159
    :goto_2
    if-eqz p1, :cond_7

    .line 160
    .line 161
    invoke-virtual {p1}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    .line 162
    .line 163
    .line 164
    move-result-object p1

    .line 165
    goto :goto_3

    .line 166
    :cond_7
    move-object p1, v3

    .line 167
    :goto_3
    if-nez p1, :cond_8

    .line 168
    .line 169
    sget v1, Lcom/apple/android/music/provider/WidgetImageProvider;->b:I

    .line 170
    .line 171
    :cond_8
    if-eqz p1, :cond_9

    .line 172
    .line 173
    sget-object v1, Landroid/graphics/Bitmap$CompressFormat;->PNG:Landroid/graphics/Bitmap$CompressFormat;

    .line 174
    .line 175
    const/16 v4, 0x64

    .line 176
    .line 177
    invoke-virtual {p1, v1, v4, v0}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 178
    .line 179
    .line 180
    :cond_9
    :try_start_4
    invoke-static {p0, v3}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 181
    .line 182
    .line 183
    goto :goto_5

    .line 184
    :goto_4
    :try_start_5
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 185
    :catchall_2
    move-exception v0

    .line 186
    :try_start_6
    invoke-static {p0, p1}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 187
    .line 188
    .line 189
    throw v0
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 190
    :catch_0
    sget p0, Lcom/apple/android/music/provider/WidgetImageProvider;->b:I

    .line 191
    .line 192
    :try_start_7
    invoke-virtual {v2}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_1

    .line 193
    .line 194
    .line 195
    :catch_1
    :goto_5
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 196
    .line 197
    return-object p0
.end method
