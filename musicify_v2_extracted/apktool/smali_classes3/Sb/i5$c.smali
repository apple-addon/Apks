.class public final LSb/i5$c;
.super Lgi/i;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LSb/i5;->n(Z)V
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
    c = "com.apple.android.music.ui.component.TrackActionButtonStateHolder$syncLibraryStateFromMediaLibrary$1"
    f = "TrackActionButtonStateHolder.kt"
    l = {
        0x1f2,
        0x1f7
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field public a:I

.field public b:I

.field public c:I

.field public d:Z

.field public e:LSb/i5;

.field public f:Ljava/lang/String;

.field public g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public h:I

.field public final synthetic j:Z

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:LSb/i5;


# direct methods
.method public constructor <init>(ZLjava/lang/String;LSb/i5;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/lang/String;",
            "LSb/i5;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "LSb/i5$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, LSb/i5$c;->j:Z

    .line 2
    .line 3
    iput-object p2, p0, LSb/i5$c;->k:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LSb/i5$c;->l:LSb/i5;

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
    new-instance p1, LSb/i5$c;

    .line 2
    .line 3
    iget-object v0, p0, LSb/i5$c;->l:LSb/i5;

    .line 4
    .line 5
    iget-boolean v1, p0, LSb/i5$c;->j:Z

    .line 6
    .line 7
    iget-object p0, p0, LSb/i5$c;->k:Ljava/lang/String;

    .line 8
    .line 9
    invoke-direct {p1, v1, p0, v0, p2}, LSb/i5$c;-><init>(ZLjava/lang/String;LSb/i5;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, LSb/i5$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LSb/i5$c;

    .line 10
    .line 11
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, LSb/i5$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 2
    .line 3
    iget v1, p0, LSb/i5$c;->h:I

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_3

    .line 8
    .line 9
    if-eq v1, v3, :cond_2

    .line 10
    .line 11
    if-ne v1, v2, :cond_1

    .line 12
    .line 13
    iget v1, p0, LSb/i5$c;->b:I

    .line 14
    .line 15
    iget-boolean v4, p0, LSb/i5$c;->d:Z

    .line 16
    .line 17
    iget v5, p0, LSb/i5$c;->a:I

    .line 18
    .line 19
    iget-object v6, p0, LSb/i5$c;->g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 20
    .line 21
    iget-object v7, p0, LSb/i5$c;->f:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v8, p0, LSb/i5$c;->e:LSb/i5;

    .line 24
    .line 25
    :try_start_0
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    :cond_0
    move v13, v5

    .line 29
    move v5, v4

    .line 30
    move-object v4, v6

    .line 31
    move v6, v13

    .line 32
    goto/16 :goto_6

    .line 33
    .line 34
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 35
    .line 36
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 37
    .line 38
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    throw p0

    .line 42
    :cond_2
    iget v1, p0, LSb/i5$c;->c:I

    .line 43
    .line 44
    iget v4, p0, LSb/i5$c;->b:I

    .line 45
    .line 46
    iget-boolean v5, p0, LSb/i5$c;->d:Z

    .line 47
    .line 48
    iget v6, p0, LSb/i5$c;->a:I

    .line 49
    .line 50
    iget-object v7, p0, LSb/i5$c;->f:Ljava/lang/String;

    .line 51
    .line 52
    iget-object v8, p0, LSb/i5$c;->e:LSb/i5;

    .line 53
    .line 54
    :try_start_1
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 55
    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_3
    invoke-static {p1}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    :try_start_2
    iget-boolean p1, p0, LSb/i5$c;->j:Z

    .line 62
    .line 63
    if-eqz p1, :cond_4

    .line 64
    .line 65
    const/4 v1, 0x4

    .line 66
    goto :goto_0

    .line 67
    :cond_4
    move v1, v3

    .line 68
    :goto_0
    iget-object v4, p0, LSb/i5$c;->l:LSb/i5;

    .line 69
    .line 70
    iget-object v5, p0, LSb/i5$c;->k:Ljava/lang/String;

    .line 71
    .line 72
    const/4 v6, 0x0

    .line 73
    move v7, v6

    .line 74
    move v6, v1

    .line 75
    move v1, v7

    .line 76
    move-object v8, v4

    .line 77
    move-object v7, v5

    .line 78
    move v5, p1

    .line 79
    :goto_1
    if-ge v1, v6, :cond_b

    .line 80
    .line 81
    if-eqz v5, :cond_6

    .line 82
    .line 83
    const-wide/16 v9, 0xc8

    .line 84
    .line 85
    shl-long/2addr v9, v1

    .line 86
    iput-object v8, p0, LSb/i5$c;->e:LSb/i5;

    .line 87
    .line 88
    iput-object v7, p0, LSb/i5$c;->f:Ljava/lang/String;

    .line 89
    .line 90
    const/4 p1, 0x0

    .line 91
    iput-object p1, p0, LSb/i5$c;->g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 92
    .line 93
    iput v6, p0, LSb/i5$c;->a:I

    .line 94
    .line 95
    iput-boolean v5, p0, LSb/i5$c;->d:Z

    .line 96
    .line 97
    iput v1, p0, LSb/i5$c;->b:I

    .line 98
    .line 99
    iput v1, p0, LSb/i5$c;->c:I

    .line 100
    .line 101
    iput v3, p0, LSb/i5$c;->h:I

    .line 102
    .line 103
    invoke-static {v9, v10, p0}, LNj/S;->b(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    if-ne p1, v0, :cond_5

    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_5
    move v4, v1

    .line 111
    :goto_2
    move p1, v1

    .line 112
    move v1, v4

    .line 113
    :goto_3
    move v4, v5

    .line 114
    move v5, v6

    .line 115
    goto :goto_4

    .line 116
    :cond_6
    move p1, v1

    .line 117
    goto :goto_3

    .line 118
    :goto_4
    sget-object v6, LSb/i5;->o:Ljava/util/Set;

    .line 119
    .line 120
    invoke-virtual {v8}, LSb/i5;->f()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 121
    .line 122
    .line 123
    move-result-object v6

    .line 124
    if-nez v6, :cond_7

    .line 125
    .line 126
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 127
    .line 128
    return-object p0

    .line 129
    :cond_7
    invoke-static {v6}, LSb/i5;->e(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v9

    .line 133
    invoke-static {v9, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v9

    .line 137
    if-nez v9, :cond_8

    .line 138
    .line 139
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 140
    .line 141
    return-object p0

    .line 142
    :cond_8
    iput-object v8, p0, LSb/i5$c;->e:LSb/i5;

    .line 143
    .line 144
    iput-object v7, p0, LSb/i5$c;->f:Ljava/lang/String;

    .line 145
    .line 146
    iput-object v6, p0, LSb/i5$c;->g:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 147
    .line 148
    iput v5, p0, LSb/i5$c;->a:I

    .line 149
    .line 150
    iput-boolean v4, p0, LSb/i5$c;->d:Z

    .line 151
    .line 152
    iput v1, p0, LSb/i5$c;->b:I

    .line 153
    .line 154
    iput p1, p0, LSb/i5$c;->c:I

    .line 155
    .line 156
    iput v2, p0, LSb/i5$c;->h:I

    .line 157
    .line 158
    invoke-static {v8, v6, p0}, LSb/i5;->b(LSb/i5;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lgi/c;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    if-ne p1, v0, :cond_0

    .line 163
    .line 164
    :goto_5
    return-object v0

    .line 165
    :goto_6
    check-cast p1, Lcom/apple/android/music/model/CollectionItemView;

    .line 166
    .line 167
    if-eqz p1, :cond_a

    .line 168
    .line 169
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 170
    .line 171
    .line 172
    move-result-wide v9

    .line 173
    const-wide/16 v11, 0x0

    .line 174
    .line 175
    cmp-long v9, v9, v11

    .line 176
    .line 177
    if-eqz v9, :cond_a

    .line 178
    .line 179
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 180
    .line 181
    .line 182
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 183
    .line 184
    .line 185
    invoke-static {v8, v4, p1}, LSb/i5;->a(LSb/i5;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 186
    .line 187
    .line 188
    iget-object p0, v8, LSb/i5;->a:Lz0/A0;

    .line 189
    .line 190
    invoke-virtual {p0}, Lz0/q1;->p()I

    .line 191
    .line 192
    .line 193
    move-result p0

    .line 194
    if-eq p0, v2, :cond_9

    .line 195
    .line 196
    invoke-virtual {v8, v4}, LSb/i5;->d(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 197
    .line 198
    .line 199
    :cond_9
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 200
    .line 201
    return-object p0

    .line 202
    :cond_a
    add-int/2addr v1, v3

    .line 203
    goto :goto_1

    .line 204
    :catch_0
    :cond_b
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 205
    .line 206
    return-object p0

    .line 207
    :catch_1
    move-exception p0

    .line 208
    throw p0
.end method
