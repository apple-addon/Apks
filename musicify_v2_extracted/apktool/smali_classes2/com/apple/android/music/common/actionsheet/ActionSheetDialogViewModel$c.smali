.class public final Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->setPinLibraryItemStatus(Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;IILF9/o$b;)V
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
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel$setPinLibraryItemStatus$2"
    f = "ActionSheetDialogViewModel.kt"
    l = {
        0x57,
        0x67
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:Lcom/apple/android/medialibrary/library/MediaLibrary;

.field public b:J

.field public c:I

.field public final synthetic d:I

.field public final synthetic e:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

.field public final synthetic f:Lcom/apple/android/music/common/activity/BaseActivity;

.field public final synthetic g:Lcom/apple/android/music/model/BaseContentItem;

.field public final synthetic h:I

.field public final synthetic j:LF9/o$b;


# direct methods
.method public constructor <init>(ILcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;ILF9/o$b;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;",
            "Lcom/apple/android/music/common/activity/BaseActivity;",
            "Lcom/apple/android/music/model/BaseContentItem;",
            "I",
            "LF9/o$b;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput p1, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->d:I

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->e:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->f:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 8
    .line 9
    iput p5, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->h:I

    .line 10
    .line 11
    iput-object p6, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->j:LF9/o$b;

    .line 12
    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p7}, Lgi/i;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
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
    new-instance v0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;

    .line 2
    .line 3
    iget v5, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->h:I

    .line 4
    .line 5
    iget-object v6, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->j:LF9/o$b;

    .line 6
    .line 7
    iget v1, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->d:I

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->e:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 10
    .line 11
    iget-object v3, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->f:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 12
    .line 13
    iget-object v4, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 14
    .line 15
    move-object v7, p2

    .line 16
    invoke-direct/range {v0 .. v7}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;-><init>(ILcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Lcom/apple/android/music/common/activity/BaseActivity;Lcom/apple/android/music/model/BaseContentItem;ILF9/o$b;Lkotlin/coroutines/Continuation;)V

    .line 17
    .line 18
    .line 19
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
    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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
    iget v1, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->c:I

    .line 4
    .line 5
    const-string v2, "toSuspendable(...)"

    .line 6
    .line 7
    iget v3, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->d:I

    .line 8
    .line 9
    const/4 v4, 0x2

    .line 10
    const/4 v5, 0x1

    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    if-eq v1, v5, :cond_1

    .line 14
    .line 15
    if-ne v1, v4, :cond_0

    .line 16
    .line 17
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    goto/16 :goto_3

    .line 21
    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0

    .line 30
    :cond_1
    iget-wide v5, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->b:J

    .line 31
    .line 32
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->a:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 33
    .line 34
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    goto/16 :goto_1

    .line 38
    .line 39
    :cond_2
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    if-nez v1, :cond_3

    .line 47
    .line 48
    invoke-static {}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 52
    .line 53
    return-object p0

    .line 54
    :cond_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 55
    .line 56
    .line 57
    move-result-wide v6

    .line 58
    if-ne v3, v5, :cond_7

    .line 59
    .line 60
    move-object p1, v1

    .line 61
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 64
    .line 65
    .line 66
    move-result v8

    .line 67
    if-eqz v8, :cond_4

    .line 68
    .line 69
    sget v8, LF6/h;->g:I

    .line 70
    .line 71
    iget-object v8, p1, Lcom/apple/android/medialibrary/library/a;->g:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 72
    .line 73
    const-string v9, "library"

    .line 74
    .line 75
    invoke-static {v8, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    const-string v9, "idGenerator"

    .line 79
    .line 80
    iget-object v10, p1, Lcom/apple/android/medialibrary/library/a;->e:LE5/b;

    .line 81
    .line 82
    invoke-static {v10, v9}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    new-instance v9, LF6/h;

    .line 86
    .line 87
    iget-object v10, v10, LE5/b;->a:Ljava/lang/Object;

    .line 88
    .line 89
    check-cast v10, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 90
    .line 91
    invoke-virtual {v10}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 92
    .line 93
    .line 94
    move-result v10

    .line 95
    invoke-direct {v9, v8, p1, v10}, LF6/h;-><init>(Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;Lcom/apple/android/medialibrary/library/a;I)V

    .line 96
    .line 97
    .line 98
    sget-object v8, LF6/n;->e:Ljava/util/concurrent/ExecutorService;

    .line 99
    .line 100
    sget-object v10, LWh/a;->a:LOh/o;

    .line 101
    .line 102
    new-instance v10, LOh/d;

    .line 103
    .line 104
    invoke-direct {v10, v8}, LOh/d;-><init>(Ljava/util/concurrent/Executor;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v9, v10}, Lzh/m;->l(Lzh/l;)LMh/o;

    .line 108
    .line 109
    .line 110
    move-result-object v8

    .line 111
    new-instance v10, LG6/i;

    .line 112
    .line 113
    iget-object p1, p1, Lcom/apple/android/medialibrary/library/a;->d:LE6/a;

    .line 114
    .line 115
    invoke-direct {v10, v9, p1}, LG6/i;-><init>(LD6/a;LE6/a;)V

    .line 116
    .line 117
    .line 118
    new-instance v11, LMh/f;

    .line 119
    .line 120
    invoke-direct {v11, v8, v10}, LMh/f;-><init>(Lzh/m;LG6/i;)V

    .line 121
    .line 122
    .line 123
    new-instance v8, LG6/h;

    .line 124
    .line 125
    invoke-direct {v8, v9, p1}, LG6/h;-><init>(LD6/a;LE6/a;)V

    .line 126
    .line 127
    .line 128
    new-instance v10, LMh/d;

    .line 129
    .line 130
    invoke-direct {v10, v11, v8}, LMh/d;-><init>(Lzh/m;LDh/a;)V

    .line 131
    .line 132
    .line 133
    new-instance v8, LG6/j;

    .line 134
    .line 135
    invoke-direct {v8, v9, p1}, LG6/j;-><init>(LD6/a;LE6/a;)V

    .line 136
    .line 137
    .line 138
    new-instance p1, LMh/g;

    .line 139
    .line 140
    invoke-direct {p1, v10, v8}, LMh/g;-><init>(Lzh/m;LG6/j;)V

    .line 141
    .line 142
    .line 143
    goto :goto_0

    .line 144
    :cond_4
    new-instance v8, LA6/b;

    .line 145
    .line 146
    new-instance v9, Ljava/lang/StringBuilder;

    .line 147
    .line 148
    const-string v10, "pinLimitReached error, state = "

    .line 149
    .line 150
    invoke-direct {v9, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 151
    .line 152
    .line 153
    iget-object p1, p1, Lcom/apple/android/medialibrary/library/a;->h:Lcom/apple/android/medialibrary/library/MediaLibrary$MediaLibraryState;

    .line 154
    .line 155
    invoke-virtual {v9, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 156
    .line 157
    .line 158
    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-direct {v8, p1}, LA6/b;-><init>(Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    invoke-static {v8}, Lzh/m;->e(Ljava/lang/Throwable;)LMh/h;

    .line 166
    .line 167
    .line 168
    move-result-object p1

    .line 169
    :goto_0
    iput-object v1, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->a:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 170
    .line 171
    iput-wide v6, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->b:J

    .line 172
    .line 173
    iput v5, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->c:I

    .line 174
    .line 175
    invoke-static {p1, p0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    if-ne p1, v0, :cond_5

    .line 180
    .line 181
    goto :goto_2

    .line 182
    :cond_5
    move-wide v5, v6

    .line 183
    :goto_1
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    check-cast p1, Ljava/lang/Boolean;

    .line 187
    .line 188
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 189
    .line 190
    .line 191
    move-result p1

    .line 192
    if-eqz p1, :cond_6

    .line 193
    .line 194
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->e:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 195
    .line 196
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->f:Lcom/apple/android/music/common/activity/BaseActivity;

    .line 197
    .line 198
    invoke-static {p1, p0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->access$showMaxPinItemsReachedDialog(Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 199
    .line 200
    .line 201
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 202
    .line 203
    return-object p0

    .line 204
    :cond_6
    move-wide v6, v5

    .line 205
    :cond_7
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->g:Lcom/apple/android/music/model/BaseContentItem;

    .line 206
    .line 207
    invoke-static {p1}, LM6/d;->a(Lcom/apple/android/music/model/CollectionItemView;)LM6/d;

    .line 208
    .line 209
    .line 210
    move-result-object v5

    .line 211
    if-eqz v5, :cond_8

    .line 212
    .line 213
    iget v8, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->h:I

    .line 214
    .line 215
    invoke-virtual {v5, v8}, LM6/d;->f(I)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v5, v3}, LM6/d;->g(I)V

    .line 219
    .line 220
    .line 221
    :cond_8
    invoke-static {v5}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    invoke-static {p1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    invoke-interface {v1, v3, p1}, Lcom/apple/android/medialibrary/library/MediaLibrary;->s(Ljava/util/List;Ljava/util/List;)Lzh/m;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    const/4 v1, 0x0

    .line 234
    iput-object v1, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->a:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 235
    .line 236
    iput-wide v6, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->b:J

    .line 237
    .line 238
    iput v4, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->c:I

    .line 239
    .line 240
    invoke-static {p1, p0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    if-ne p1, v0, :cond_9

    .line 245
    .line 246
    :goto_2
    return-object v0

    .line 247
    :cond_9
    :goto_3
    invoke-static {p1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 248
    .line 249
    .line 250
    check-cast p1, Lcom/apple/android/medialibrary/results/c;

    .line 251
    .line 252
    iget-object p1, p1, Lcom/apple/android/medialibrary/results/c;->a:Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 253
    .line 254
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 259
    .line 260
    if-ne v0, v1, :cond_b

    .line 261
    .line 262
    invoke-static {}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 266
    .line 267
    .line 268
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel$c;->j:LF9/o$b;

    .line 269
    .line 270
    if-eqz p0, :cond_a

    .line 271
    .line 272
    check-cast p0, Lcom/apple/android/music/common/actionsheet/i;

    .line 273
    .line 274
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/i;->a:Lcom/apple/android/music/common/actionsheet/e;

    .line 275
    .line 276
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/e;->W:Lcom/apple/android/music/model/CollectionItemView;

    .line 277
    .line 278
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 279
    .line 280
    .line 281
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/e;->W:Lcom/apple/android/music/model/CollectionItemView;

    .line 282
    .line 283
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    sget-object p1, Lja/Y;->a:Lja/Y;

    .line 287
    .line 288
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 289
    .line 290
    .line 291
    invoke-static {}, Lja/Y;->j()Lja/E0;

    .line 292
    .line 293
    .line 294
    move-result-object p1

    .line 295
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 296
    .line 297
    sget-object v1, Lja/Y;->b:LO2/e$a;

    .line 298
    .line 299
    invoke-virtual {p1, v1, v0}, Lja/E0;->d(LO2/e$a;Ljava/lang/Object;)Ljava/lang/Object;

    .line 300
    .line 301
    .line 302
    move-result-object p1

    .line 303
    check-cast p1, Ljava/lang/Boolean;

    .line 304
    .line 305
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 306
    .line 307
    .line 308
    iget-object p1, p0, Lcom/apple/android/music/common/actionsheet/e;->a0:Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;

    .line 309
    .line 310
    invoke-virtual {p0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 311
    .line 312
    .line 313
    move-result-object p0

    .line 314
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->showDownloadLibraryPinDialog(Lcom/apple/android/music/common/activity/BaseActivity;)V

    .line 315
    .line 316
    .line 317
    :cond_a
    new-instance p0, LP9/e;

    .line 318
    .line 319
    sget-object p1, Lcom/apple/android/music/viewmodel/g;->LIBRARY_PINS_FORCE_NEW_QUERY:Lcom/apple/android/music/viewmodel/g;

    .line 320
    .line 321
    const/4 v0, 0x0

    .line 322
    invoke-direct {p0, p1, v0}, LP9/e;-><init>(Lcom/apple/android/music/viewmodel/g;I)V

    .line 323
    .line 324
    .line 325
    invoke-static {p0}, LP9/f;->a(Lcom/apple/android/music/viewmodel/f;)V

    .line 326
    .line 327
    .line 328
    goto :goto_4

    .line 329
    :cond_b
    invoke-static {}, Lcom/apple/android/music/common/actionsheet/ActionSheetDialogViewModel;->access$getTAG$cp()Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object p0

    .line 333
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 334
    .line 335
    .line 336
    move-result-object p1

    .line 337
    new-instance v0, Ljava/lang/StringBuilder;

    .line 338
    .line 339
    const-string v1, "SetItemPinMLAction: error "

    .line 340
    .line 341
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 345
    .line 346
    .line 347
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 348
    .line 349
    .line 350
    move-result-object p1

    .line 351
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 352
    .line 353
    .line 354
    move-result p0

    .line 355
    invoke-static {p0}, LNj/K;->c(I)V

    .line 356
    .line 357
    .line 358
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 359
    .line 360
    return-object p0
.end method
