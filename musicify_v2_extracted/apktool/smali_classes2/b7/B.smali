.class public final Lb7/B;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final synthetic c:I


# instance fields
.field public final a:Lcom/apple/android/music/player/MediaPlaybackService;

.field public final b:Lb7/H;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/MediaPlaybackService;Lb7/H;)V
    .locals 1

    .line 1
    const-string v0, "mediaItemGenerator"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lb7/B;->a:Lcom/apple/android/music/player/MediaPlaybackService;

    .line 10
    .line 11
    iput-object p2, p0, Lb7/B;->b:Lb7/H;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(Lcom/apple/android/medialibrary/library/MediaLibrary;Lgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p2, Lb7/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lb7/j;

    .line 7
    .line 8
    iget v1, v0, Lb7/j;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/j;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lb7/j;-><init>(Lb7/B;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lb7/j;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lb7/j;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance p0, LN6/f$a;

    .line 52
    .line 53
    invoke-direct {p0}, LN6/f$a;-><init>()V

    .line 54
    .line 55
    .line 56
    sget-object v1, LN6/g$a;->Downloaded:LN6/g$a;

    .line 57
    .line 58
    iput-object v1, p0, LN6/h$a;->c:LN6/g$a;

    .line 59
    .line 60
    const/4 v1, 0x0

    .line 61
    iput-boolean v1, p0, LN6/h$a;->f:Z

    .line 62
    .line 63
    new-instance v1, LN6/f;

    .line 64
    .line 65
    invoke-direct {v1, p0}, LN6/f;-><init>(LN6/f$a;)V

    .line 66
    .line 67
    .line 68
    invoke-interface {p1, v1}, Lcom/apple/android/medialibrary/library/MediaLibrary;->p(LN6/g;)Lzh/m;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    iput v2, v0, Lb7/j;->c:I

    .line 73
    .line 74
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    if-ne p0, p2, :cond_3

    .line 79
    .line 80
    return-object p2

    .line 81
    :cond_3
    :goto_1
    const-string p1, "toSuspendable(...)"

    .line 82
    .line 83
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    return-object p0
.end method

.method public final b(Lcom/apple/android/medialibrary/library/MediaLibrary;ZLgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p3, Lb7/k;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lb7/k;

    .line 7
    .line 8
    iget v1, v0, Lb7/k;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/k;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/k;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lb7/k;-><init>(Lb7/B;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lb7/k;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lb7/k;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance p0, LN6/i$a;

    .line 52
    .line 53
    invoke-direct {p0}, LN6/i$a;-><init>()V

    .line 54
    .line 55
    .line 56
    if-eqz p2, :cond_3

    .line 57
    .line 58
    sget-object p2, LN6/g$a;->Downloaded:LN6/g$a;

    .line 59
    .line 60
    iput-object p2, p0, LN6/h$a;->c:LN6/g$a;

    .line 61
    .line 62
    :cond_3
    invoke-virtual {p0}, LN6/i$a;->a()LN6/g;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-interface {p1, p0}, Lcom/apple/android/medialibrary/library/MediaLibrary;->p(LN6/g;)Lzh/m;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    iput v2, v0, Lb7/k;->c:I

    .line 71
    .line 72
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    if-ne p0, p3, :cond_4

    .line 77
    .line 78
    return-object p3

    .line 79
    :cond_4
    :goto_1
    const-string p1, "toSuspendable(...)"

    .line 80
    .line 81
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    return-object p0
.end method

.method public final c(Lcom/apple/android/medialibrary/library/MediaLibrary;ZLgi/c;)Ljava/lang/Object;
    .locals 4

    .line 1
    instance-of v0, p3, Lb7/l;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lb7/l;

    .line 7
    .line 8
    iget v1, v0, Lb7/l;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/l;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/l;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lb7/l;-><init>(Lb7/B;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lb7/l;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lb7/l;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance p0, LN6/f$a;

    .line 52
    .line 53
    invoke-direct {p0}, LN6/f$a;-><init>()V

    .line 54
    .line 55
    .line 56
    if-eqz p2, :cond_3

    .line 57
    .line 58
    sget-object p2, LN6/g$a;->Downloaded:LN6/g$a;

    .line 59
    .line 60
    iput-object p2, p0, LN6/h$a;->c:LN6/g$a;

    .line 61
    .line 62
    :cond_3
    new-instance p2, LN6/f;

    .line 63
    .line 64
    invoke-direct {p2, p0}, LN6/f;-><init>(LN6/f$a;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {p1, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->p(LN6/g;)Lzh/m;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    iput v2, v0, Lb7/l;->c:I

    .line 72
    .line 73
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    if-ne p0, p3, :cond_4

    .line 78
    .line 79
    return-object p3

    .line 80
    :cond_4
    :goto_1
    const-string p1, "toSuspendable(...)"

    .line 81
    .line 82
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    return-object p0
.end method

.method public final d(Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;ILjava/util/List;Lgi/c;)Ljava/io/Serializable;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    move-object/from16 v4, p5

    .line 10
    .line 11
    const/4 v5, 0x1

    .line 12
    instance-of v6, v4, Lb7/m;

    .line 13
    .line 14
    if-eqz v6, :cond_0

    .line 15
    .line 16
    move-object v6, v4

    .line 17
    check-cast v6, Lb7/m;

    .line 18
    .line 19
    iget v7, v6, Lb7/m;->j:I

    .line 20
    .line 21
    const/high16 v8, -0x80000000

    .line 22
    .line 23
    and-int v9, v7, v8

    .line 24
    .line 25
    if-eqz v9, :cond_0

    .line 26
    .line 27
    sub-int/2addr v7, v8

    .line 28
    iput v7, v6, Lb7/m;->j:I

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    new-instance v6, Lb7/m;

    .line 32
    .line 33
    invoke-direct {v6, v0, v4}, Lb7/m;-><init>(Lb7/B;Lgi/c;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    iget-object v4, v6, Lb7/m;->g:Ljava/lang/Object;

    .line 37
    .line 38
    sget-object v7, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 39
    .line 40
    iget v8, v6, Lb7/m;->j:I

    .line 41
    .line 42
    const/4 v9, 0x0

    .line 43
    if-eqz v8, :cond_2

    .line 44
    .line 45
    if-ne v8, v5, :cond_1

    .line 46
    .line 47
    iget-object v0, v6, Lb7/m;->f:Ljava/util/ArrayList;

    .line 48
    .line 49
    iget-object v1, v6, Lb7/m;->e:Ljava/util/ArrayList;

    .line 50
    .line 51
    iget-object v2, v6, Lb7/m;->d:Lz3/y$a;

    .line 52
    .line 53
    iget-object v3, v6, Lb7/m;->c:Ljava/util/List;

    .line 54
    .line 55
    check-cast v3, Ljava/util/List;

    .line 56
    .line 57
    iget-object v7, v6, Lb7/m;->b:Lcom/apple/android/medialibrary/results/l;

    .line 58
    .line 59
    iget-object v6, v6, Lb7/m;->a:Lb7/B;

    .line 60
    .line 61
    invoke-static {v4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    move-object/from16 v21, v2

    .line 65
    .line 66
    move-object v2, v0

    .line 67
    move-object v0, v6

    .line 68
    move-object/from16 v6, v21

    .line 69
    .line 70
    move-object/from16 v21, v4

    .line 71
    .line 72
    move-object v4, v1

    .line 73
    move-object v1, v7

    .line 74
    move-object/from16 v7, v21

    .line 75
    .line 76
    goto/16 :goto_2

    .line 77
    .line 78
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 79
    .line 80
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 81
    .line 82
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw v0

    .line 86
    :cond_2
    invoke-static {v4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    if-eqz v1, :cond_a

    .line 90
    .line 91
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 92
    .line 93
    .line 94
    move-result v4

    .line 95
    if-nez v4, :cond_3

    .line 96
    .line 97
    goto/16 :goto_5

    .line 98
    .line 99
    :cond_3
    new-instance v4, Lz3/y$a;

    .line 100
    .line 101
    invoke-direct {v4}, Lz3/y$a;-><init>()V

    .line 102
    .line 103
    .line 104
    new-instance v8, Landroid/os/Bundle;

    .line 105
    .line 106
    const/4 v10, 0x4

    .line 107
    invoke-direct {v8, v10}, Landroid/os/Bundle;-><init>(I)V

    .line 108
    .line 109
    .line 110
    const-string v10, "android.media.browse.CONTENT_STYLE_PLAYABLE_HINT"

    .line 111
    .line 112
    invoke-virtual {v8, v10, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 113
    .line 114
    .line 115
    const-string v10, "android.media.browse.CONTENT_STYLE_BROWSABLE_HINT"

    .line 116
    .line 117
    invoke-virtual {v8, v10, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 118
    .line 119
    .line 120
    if-eqz v2, :cond_4

    .line 121
    .line 122
    const-string v3, "android.media.browse.CONTENT_STYLE_GROUP_TITLE_HINT"

    .line 123
    .line 124
    invoke-virtual {v8, v3, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    :cond_4
    const-string v2, "com.apple.android.music.playback.action.ARGUMENT_PLAYBACK_QUEUE_INSERTION_TYPE"

    .line 128
    .line 129
    const/4 v3, 0x5

    .line 130
    invoke-virtual {v8, v2, v3}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 131
    .line 132
    .line 133
    iput-object v8, v4, Lz3/y$a;->I:Landroid/os/Bundle;

    .line 134
    .line 135
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 136
    .line 137
    .line 138
    move-result v2

    .line 139
    new-instance v3, Ljava/util/ArrayList;

    .line 140
    .line 141
    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 142
    .line 143
    .line 144
    sget-object v2, Lb7/b;->g:Ljava/util/LinkedHashMap;

    .line 145
    .line 146
    new-instance v2, Ljava/util/ArrayList;

    .line 147
    .line 148
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 152
    .line 153
    .line 154
    move-result v8

    .line 155
    move v10, v9

    .line 156
    :goto_1
    if-ge v10, v8, :cond_5

    .line 157
    .line 158
    invoke-virtual {v1, v10}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 159
    .line 160
    .line 161
    move-result-object v11

    .line 162
    invoke-virtual {v2, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    add-int/2addr v10, v5

    .line 166
    goto :goto_1

    .line 167
    :cond_5
    new-array v8, v9, [Lcom/apple/android/music/model/CollectionItemView;

    .line 168
    .line 169
    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v8

    .line 173
    check-cast v8, [Lcom/apple/android/music/model/CollectionItemView;

    .line 174
    .line 175
    iput-object v0, v6, Lb7/m;->a:Lb7/B;

    .line 176
    .line 177
    iput-object v1, v6, Lb7/m;->b:Lcom/apple/android/medialibrary/results/l;

    .line 178
    .line 179
    move-object/from16 v10, p4

    .line 180
    .line 181
    check-cast v10, Ljava/util/List;

    .line 182
    .line 183
    iput-object v10, v6, Lb7/m;->c:Ljava/util/List;

    .line 184
    .line 185
    iput-object v4, v6, Lb7/m;->d:Lz3/y$a;

    .line 186
    .line 187
    iput-object v3, v6, Lb7/m;->e:Ljava/util/ArrayList;

    .line 188
    .line 189
    iput-object v2, v6, Lb7/m;->f:Ljava/util/ArrayList;

    .line 190
    .line 191
    iput v5, v6, Lb7/m;->j:I

    .line 192
    .line 193
    invoke-virtual {v0, v8, v6}, Lb7/B;->g([Lcom/apple/android/music/model/CollectionItemView;Lgi/c;)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v6

    .line 197
    if-ne v6, v7, :cond_6

    .line 198
    .line 199
    return-object v7

    .line 200
    :cond_6
    move-object v7, v6

    .line 201
    move-object v6, v4

    .line 202
    move-object v4, v3

    .line 203
    move-object/from16 v3, p4

    .line 204
    .line 205
    :goto_2
    check-cast v7, Ljava/util/List;

    .line 206
    .line 207
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 208
    .line 209
    .line 210
    move-result v8

    .line 211
    :goto_3
    if-ge v9, v8, :cond_9

    .line 212
    .line 213
    invoke-interface {v2, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object v10

    .line 217
    check-cast v10, Lcom/apple/android/music/model/CollectionItemView;

    .line 218
    .line 219
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 220
    .line 221
    .line 222
    move-result v11

    .line 223
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->isFolder()Z

    .line 224
    .line 225
    .line 226
    move-result v12

    .line 227
    iget-object v13, v0, Lb7/B;->b:Lb7/H;

    .line 228
    .line 229
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 230
    .line 231
    .line 232
    move-result v14

    .line 233
    move v15, v5

    .line 234
    move-object/from16 p0, v6

    .line 235
    .line 236
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getPersistentId()J

    .line 237
    .line 238
    .line 239
    move-result-wide v5

    .line 240
    move/from16 p1, v15

    .line 241
    .line 242
    new-instance v15, Ljava/lang/StringBuilder;

    .line 243
    .line 244
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 248
    .line 249
    .line 250
    const-string v14, "-"

    .line 251
    .line 252
    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 253
    .line 254
    .line 255
    invoke-virtual {v15, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 259
    .line 260
    .line 261
    move-result-object v5

    .line 262
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 263
    .line 264
    .line 265
    invoke-static {v5, v3}, Lb7/H;->a(Ljava/lang/String;Ljava/util/List;)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v15

    .line 269
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v5

    .line 273
    move-object/from16 v6, p0

    .line 274
    .line 275
    iput-object v5, v6, Lz3/y$a;->a:Ljava/lang/CharSequence;

    .line 276
    .line 277
    invoke-interface {v10}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v5

    .line 281
    iput-object v5, v6, Lz3/y$a;->f:Ljava/lang/CharSequence;

    .line 282
    .line 283
    invoke-static {v12}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 284
    .line 285
    .line 286
    move-result-object v5

    .line 287
    iput-object v5, v6, Lz3/y$a;->r:Ljava/lang/Boolean;

    .line 288
    .line 289
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 290
    .line 291
    iput-object v5, v6, Lz3/y$a;->s:Ljava/lang/Boolean;

    .line 292
    .line 293
    const/4 v5, 0x6

    .line 294
    if-eq v11, v5, :cond_8

    .line 295
    .line 296
    invoke-interface {v7, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v5

    .line 300
    check-cast v5, Ljava/lang/String;

    .line 301
    .line 302
    if-nez v5, :cond_7

    .line 303
    .line 304
    const-string v5, ""

    .line 305
    .line 306
    :cond_7
    invoke-static {v5}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 307
    .line 308
    .line 309
    move-result-object v5

    .line 310
    goto :goto_4

    .line 311
    :cond_8
    const/4 v5, 0x0

    .line 312
    :goto_4
    iput-object v5, v6, Lz3/y$a;->n:Landroid/net/Uri;

    .line 313
    .line 314
    new-instance v5, Lz3/y;

    .line 315
    .line 316
    invoke-direct {v5, v6}, Lz3/y;-><init>(Lz3/y$a;)V

    .line 317
    .line 318
    .line 319
    new-instance v10, Lz3/w$c$a;

    .line 320
    .line 321
    invoke-direct {v10}, Lz3/w$c$a;-><init>()V

    .line 322
    .line 323
    .line 324
    sget-object v11, LUf/m0;->g:LUf/m0;

    .line 325
    .line 326
    sget-object v11, LUf/E;->b:LUf/E$b;

    .line 327
    .line 328
    sget-object v11, LUf/l0;->e:LUf/l0;

    .line 329
    .line 330
    sget-object v11, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 331
    .line 332
    sget-object v11, LUf/l0;->e:LUf/l0;

    .line 333
    .line 334
    new-instance v11, Lz3/w$f$a;

    .line 335
    .line 336
    invoke-direct {v11}, Lz3/w$f$a;-><init>()V

    .line 337
    .line 338
    .line 339
    sget-object v20, Lz3/w$h;->d:Lz3/w$h;

    .line 340
    .line 341
    new-instance v14, Lz3/w;

    .line 342
    .line 343
    new-instance v12, Lz3/w$d;

    .line 344
    .line 345
    invoke-direct {v12, v10}, Lz3/w$c;-><init>(Lz3/w$c$a;)V

    .line 346
    .line 347
    .line 348
    new-instance v10, Lz3/w$f;

    .line 349
    .line 350
    invoke-direct {v10, v11}, Lz3/w$f;-><init>(Lz3/w$f$a;)V

    .line 351
    .line 352
    .line 353
    const/16 v17, 0x0

    .line 354
    .line 355
    move-object/from16 v19, v5

    .line 356
    .line 357
    move-object/from16 v18, v10

    .line 358
    .line 359
    move-object/from16 v16, v12

    .line 360
    .line 361
    invoke-direct/range {v14 .. v20}, Lz3/w;-><init>(Ljava/lang/String;Lz3/w$d;Lz3/w$g;Lz3/w$f;Lz3/y;Lz3/w$h;)V

    .line 362
    .line 363
    .line 364
    invoke-virtual {v4, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    add-int/lit8 v9, v9, 0x1

    .line 368
    .line 369
    move/from16 v5, p1

    .line 370
    .line 371
    goto/16 :goto_3

    .line 372
    .line 373
    :cond_9
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 374
    .line 375
    .line 376
    return-object v4

    .line 377
    :cond_a
    :goto_5
    new-instance v0, Ljava/util/ArrayList;

    .line 378
    .line 379
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 380
    .line 381
    .line 382
    return-object v0
.end method

.method public final e(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/io/Serializable;
    .locals 7

    .line 1
    instance-of v0, p4, Lb7/n;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lb7/n;

    .line 7
    .line 8
    iget v1, v0, Lb7/n;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/n;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/n;

    .line 21
    .line 22
    invoke-direct {v0, p0, p4}, Lb7/n;-><init>(Lb7/B;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lb7/n;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lb7/n;->e:I

    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v4, 0x1

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    if-ne v1, v4, :cond_1

    .line 37
    .line 38
    iget-boolean p3, v0, Lb7/n;->b:Z

    .line 39
    .line 40
    iget-object p2, v0, Lb7/n;->a:Ljava/lang/String;

    .line 41
    .line 42
    :try_start_0
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    .line 44
    .line 45
    goto/16 :goto_1

    .line 46
    .line 47
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    .line 51
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0

    .line 55
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    if-nez p0, :cond_3

    .line 63
    .line 64
    goto/16 :goto_3

    .line 65
    .line 66
    :cond_3
    const-string v1, "songs"

    .line 67
    .line 68
    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    const-wide/16 v5, 0x0

    .line 73
    .line 74
    if-eqz v1, :cond_4

    .line 75
    .line 76
    new-instance p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;

    .line 77
    .line 78
    invoke-direct {p0, v4, v5, v6}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;-><init>(IJ)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v4}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->shuffleMode(I)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    invoke-virtual {p0, p2}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0

    .line 94
    :cond_4
    const-string v1, "downloaded_music"

    .line 95
    .line 96
    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result v1

    .line 100
    if-eqz v1, :cond_5

    .line 101
    .line 102
    new-instance p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;

    .line 103
    .line 104
    invoke-direct {p0, v4, v5, v6}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;-><init>(IJ)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0, v4}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->shuffleMode(I)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    invoke-virtual {p0, v4}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->filterOfflineContent(Z)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    invoke-virtual {p0, p2}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 120
    .line 121
    .line 122
    move-result-object p0

    .line 123
    return-object p0

    .line 124
    :cond_5
    new-instance v1, LGj/n;

    .line 125
    .line 126
    const-string v5, "-"

    .line 127
    .line 128
    invoke-direct {v1, v5}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 129
    .line 130
    .line 131
    const/4 v5, 0x2

    .line 132
    invoke-virtual {v1, v5, p1}, LGj/n;->h(ILjava/lang/CharSequence;)Ljava/util/List;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    check-cast p1, Ljava/util/Collection;

    .line 137
    .line 138
    new-array v1, v3, [Ljava/lang/String;

    .line 139
    .line 140
    invoke-interface {p1, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p1

    .line 144
    check-cast p1, [Ljava/lang/String;

    .line 145
    .line 146
    aget-object v1, p1, v3

    .line 147
    .line 148
    aget-object v6, p1, v4

    .line 149
    .line 150
    array-length v6, p1

    .line 151
    if-ge v6, v5, :cond_6

    .line 152
    .line 153
    goto :goto_3

    .line 154
    :cond_6
    :try_start_1
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 155
    .line 156
    .line 157
    move-result v1

    .line 158
    aget-object p1, p1, v4

    .line 159
    .line 160
    invoke-static {p1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 161
    .line 162
    .line 163
    move-result-wide v5

    .line 164
    const/4 p1, 0x6

    .line 165
    if-ne v1, p1, :cond_7

    .line 166
    .line 167
    new-instance p0, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;

    .line 168
    .line 169
    invoke-direct {p0, v1, v5, v6}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;-><init>(IJ)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {p0, v4}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->filterSubType(I)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    invoke-virtual {p0, v4}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->shuffleMode(I)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;

    .line 177
    .line 178
    .line 179
    move-result-object p0

    .line 180
    invoke-virtual {p0, p3}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->filterOfflineContent(Z)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;

    .line 181
    .line 182
    .line 183
    move-result-object p0

    .line 184
    invoke-virtual {p0, p2}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;

    .line 185
    .line 186
    .line 187
    move-result-object p0

    .line 188
    invoke-virtual {p0}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 189
    .line 190
    .line 191
    move-result-object p0

    .line 192
    return-object p0

    .line 193
    :cond_7
    invoke-static {v1, v5, v6}, LF9/o;->h(IJ)LM6/d;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 198
    .line 199
    invoke-virtual {p0, p1, v2}, Lcom/apple/android/medialibrary/library/a;->C(LM6/d;LN6/g;)Lzh/m;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    iput-object p2, v0, Lb7/n;->a:Ljava/lang/String;

    .line 204
    .line 205
    iput-boolean p3, v0, Lb7/n;->b:Z

    .line 206
    .line 207
    iput v4, v0, Lb7/n;->e:I

    .line 208
    .line 209
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    if-ne p0, p4, :cond_8

    .line 214
    .line 215
    return-object p4

    .line 216
    :cond_8
    :goto_1
    const-string p1, "toSuspendable(...)"

    .line 217
    .line 218
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 219
    .line 220
    .line 221
    check-cast p0, Lcom/apple/android/medialibrary/results/l;
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    .line 222
    .line 223
    :try_start_2
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->getItemCount()I

    .line 224
    .line 225
    .line 226
    move-result p1

    .line 227
    if-lez p1, :cond_9

    .line 228
    .line 229
    invoke-virtual {p0, v3}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    if-eqz p1, :cond_9

    .line 234
    .line 235
    new-instance p1, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 236
    .line 237
    invoke-virtual {p0, v3}, Lcom/apple/android/medialibrary/results/l;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 238
    .line 239
    .line 240
    move-result-object p4

    .line 241
    invoke-direct {p1, p4}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;-><init>(Lcom/apple/android/music/model/CollectionItemView;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {p1, p3}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->filterOfflineContent(Z)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 245
    .line 246
    .line 247
    move-result-object p1

    .line 248
    invoke-virtual {p1, p2}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->playActivityFeatureName(Ljava/lang/String;)Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;

    .line 249
    .line 250
    .line 251
    move-result-object p1

    .line 252
    invoke-virtual {p1}, Lcom/apple/android/music/playback/queue/LibraryItemPlaybackQueueItemProvider$Builder;->build()Lcom/apple/android/music/playback/queue/PlaybackQueueItemProvider;

    .line 253
    .line 254
    .line 255
    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 256
    :try_start_3
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 257
    .line 258
    .line 259
    return-object p1

    .line 260
    :catchall_0
    move-exception p1

    .line 261
    goto :goto_2

    .line 262
    :cond_9
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 263
    .line 264
    .line 265
    return-object v2

    .line 266
    :goto_2
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/results/l;->release()V

    .line 267
    .line 268
    .line 269
    throw p1
    :try_end_3
    .catch Ljava/lang/NumberFormatException; {:try_start_3 .. :try_end_3} :catch_0

    .line 270
    :catch_0
    :goto_3
    return-object v2
.end method

.method public final f(Lcom/apple/android/medialibrary/library/MediaLibrary;ILgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p3, Lb7/o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lb7/o;

    .line 7
    .line 8
    iget v1, v0, Lb7/o;->c:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/o;->c:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/o;

    .line 21
    .line 22
    invoke-direct {v0, p0, p3}, Lb7/o;-><init>(Lb7/B;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lb7/o;->a:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p3, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lb7/o;->c:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    if-ne v1, v2, :cond_1

    .line 35
    .line 36
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 43
    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw p0

    .line 48
    :cond_2
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    new-instance p0, LN6/a$b;

    .line 52
    .line 53
    invoke-direct {p0}, LN6/a$b;-><init>()V

    .line 54
    .line 55
    .line 56
    sget-object v1, LN6/a$a;->ALBUM:LN6/a$a;

    .line 57
    .line 58
    invoke-virtual {p0, v1}, LN6/a$b;->b(LN6/a$a;)V

    .line 59
    .line 60
    .line 61
    sget-object v1, LN6/a$a;->COMPILATION:LN6/a$a;

    .line 62
    .line 63
    invoke-virtual {p0, v1}, LN6/a$b;->b(LN6/a$a;)V

    .line 64
    .line 65
    .line 66
    sget-object v1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 67
    .line 68
    invoke-virtual {p0, v1}, LN6/a$b;->e(LN6/g$c;)V

    .line 69
    .line 70
    .line 71
    sget-object v1, LN6/l$a;->BY_RECENTLY_ADDED:LN6/l$a;

    .line 72
    .line 73
    sget-object v3, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 74
    .line 75
    new-instance v4, LN6/l;

    .line 76
    .line 77
    invoke-direct {v4, v1, v3}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 78
    .line 79
    .line 80
    iput-object v4, p0, LN6/h$a;->a:LN6/l;

    .line 81
    .line 82
    new-instance v4, LN6/j;

    .line 83
    .line 84
    invoke-direct {v4, p2}, LN6/j;-><init>(I)V

    .line 85
    .line 86
    .line 87
    iput-object v4, p0, LN6/h$a;->b:LN6/j;

    .line 88
    .line 89
    new-instance v4, LN6/i$a;

    .line 90
    .line 91
    invoke-direct {v4}, LN6/i$a;-><init>()V

    .line 92
    .line 93
    .line 94
    new-instance v5, LN6/l;

    .line 95
    .line 96
    invoke-direct {v5, v1, v3}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 97
    .line 98
    .line 99
    iput-object v5, v4, LN6/h$a;->a:LN6/l;

    .line 100
    .line 101
    new-instance v1, LN6/j;

    .line 102
    .line 103
    invoke-direct {v1, p2}, LN6/j;-><init>(I)V

    .line 104
    .line 105
    .line 106
    iput-object v1, v4, LN6/h$a;->b:LN6/j;

    .line 107
    .line 108
    iput-boolean v2, v4, LN6/i$a;->p:Z

    .line 109
    .line 110
    iput-boolean v2, v4, LN6/i$a;->n:Z

    .line 111
    .line 112
    new-instance p2, LF/a;

    .line 113
    .line 114
    const/4 v1, 0x2

    .line 115
    invoke-direct {p2, v1}, LF/b0;-><init>(I)V

    .line 116
    .line 117
    .line 118
    sget-object v1, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeAlbum:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 119
    .line 120
    invoke-virtual {p0}, LN6/a$b;->a()LN6/g;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    invoke-virtual {p2, v1, p0}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    sget-object p0, Lcom/apple/android/medialibrary/library/MediaLibrary$e;->EntityTypeContainer:Lcom/apple/android/medialibrary/library/MediaLibrary$e;

    .line 128
    .line 129
    invoke-virtual {v4}, LN6/i$a;->a()LN6/g;

    .line 130
    .line 131
    .line 132
    move-result-object v1

    .line 133
    invoke-virtual {p2, p0, v1}, LF/b0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    invoke-interface {p1, p2}, Lcom/apple/android/medialibrary/library/MediaLibrary;->j(Ljava/util/Map;)Lzh/m;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    iput v2, v0, Lb7/o;->c:I

    .line 141
    .line 142
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    if-ne p0, p3, :cond_3

    .line 147
    .line 148
    return-object p3

    .line 149
    :cond_3
    :goto_1
    const-string p1, "toSuspendable(...)"

    .line 150
    .line 151
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    return-object p0
.end method

.method public final g([Lcom/apple/android/music/model/CollectionItemView;Lgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p2, Lb7/p;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lb7/p;

    .line 7
    .line 8
    iget v1, v0, Lb7/p;->j:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/p;->j:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lb7/p;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lb7/p;-><init>(Lb7/B;Lgi/c;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p0, v0, Lb7/p;->g:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object p2, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v1, v0, Lb7/p;->j:I

    .line 30
    .line 31
    const/4 v2, 0x1

    .line 32
    const/4 v3, 0x0

    .line 33
    const/4 v4, 0x2

    .line 34
    if-eqz v1, :cond_3

    .line 35
    .line 36
    if-eq v1, v2, :cond_2

    .line 37
    .line 38
    if-ne v1, v4, :cond_1

    .line 39
    .line 40
    iget-object p1, v0, Lb7/p;->f:Ljava/util/Collection;

    .line 41
    .line 42
    check-cast p1, Ljava/util/Collection;

    .line 43
    .line 44
    iget-object v1, v0, Lb7/p;->e:LM6/d;

    .line 45
    .line 46
    iget-object v2, v0, Lb7/p;->d:Ljava/util/Iterator;

    .line 47
    .line 48
    iget-object v5, v0, Lb7/p;->c:Ljava/util/Collection;

    .line 49
    .line 50
    check-cast v5, Ljava/util/Collection;

    .line 51
    .line 52
    iget-object v6, v0, Lb7/p;->b:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v6, Lv6/a;

    .line 55
    .line 56
    iget-object v7, v0, Lb7/p;->a:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 57
    .line 58
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 59
    .line 60
    .line 61
    goto/16 :goto_7

    .line 62
    .line 63
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 64
    .line 65
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 66
    .line 67
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 68
    .line 69
    .line 70
    throw p0

    .line 71
    :cond_2
    iget-object p1, v0, Lb7/p;->b:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast p1, Ljava/util/List;

    .line 74
    .line 75
    iget-object v1, v0, Lb7/p;->a:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 76
    .line 77
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    goto :goto_3

    .line 81
    :cond_3
    invoke-static {p0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    if-eqz p1, :cond_5

    .line 89
    .line 90
    new-instance p0, Ljava/util/ArrayList;

    .line 91
    .line 92
    array-length v5, p1

    .line 93
    invoke-direct {p0, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 94
    .line 95
    .line 96
    array-length v5, p1

    .line 97
    const/4 v6, 0x0

    .line 98
    :goto_1
    if-ge v6, v5, :cond_4

    .line 99
    .line 100
    aget-object v7, p1, v6

    .line 101
    .line 102
    invoke-static {v7}, LM6/d;->a(Lcom/apple/android/music/model/CollectionItemView;)LM6/d;

    .line 103
    .line 104
    .line 105
    move-result-object v7

    .line 106
    invoke-virtual {p0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 107
    .line 108
    .line 109
    add-int/lit8 v6, v6, 0x1

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :cond_4
    move-object p1, p0

    .line 113
    goto :goto_2

    .line 114
    :cond_5
    move-object p1, v3

    .line 115
    :goto_2
    if-eqz p1, :cond_10

    .line 116
    .line 117
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    .line 118
    .line 119
    .line 120
    move-result p0

    .line 121
    if-eqz p0, :cond_6

    .line 122
    .line 123
    goto/16 :goto_9

    .line 124
    .line 125
    :cond_6
    if-eqz v1, :cond_10

    .line 126
    .line 127
    move-object p0, v1

    .line 128
    check-cast p0, Lcom/apple/android/medialibrary/library/a;

    .line 129
    .line 130
    invoke-virtual {p0}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 131
    .line 132
    .line 133
    move-result v5

    .line 134
    if-nez v5, :cond_7

    .line 135
    .line 136
    goto/16 :goto_9

    .line 137
    .line 138
    :cond_7
    invoke-virtual {p0, p1}, Lcom/apple/android/medialibrary/library/a;->q(Ljava/util/List;)Lzh/m;

    .line 139
    .line 140
    .line 141
    move-result-object p0

    .line 142
    iput-object v1, v0, Lb7/p;->a:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 143
    .line 144
    iput-object p1, v0, Lb7/p;->b:Ljava/lang/Object;

    .line 145
    .line 146
    iput v2, v0, Lb7/p;->j:I

    .line 147
    .line 148
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object p0

    .line 152
    if-ne p0, p2, :cond_8

    .line 153
    .line 154
    goto/16 :goto_6

    .line 155
    .line 156
    :cond_8
    :goto_3
    const-string v2, "toSuspendable(...)"

    .line 157
    .line 158
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    check-cast p0, Lv6/a;

    .line 162
    .line 163
    check-cast p1, Ljava/lang/Iterable;

    .line 164
    .line 165
    new-instance v2, Ljava/util/ArrayList;

    .line 166
    .line 167
    const/16 v5, 0xa

    .line 168
    .line 169
    invoke-static {p1, v5}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 170
    .line 171
    .line 172
    move-result v5

    .line 173
    invoke-direct {v2, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 174
    .line 175
    .line 176
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 177
    .line 178
    .line 179
    move-result-object p1

    .line 180
    move-object v6, v2

    .line 181
    move-object v2, p1

    .line 182
    move-object p1, v6

    .line 183
    move-object v6, p0

    .line 184
    move-object v7, v1

    .line 185
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 186
    .line 187
    .line 188
    move-result p0

    .line 189
    if-eqz p0, :cond_f

    .line 190
    .line 191
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object p0

    .line 195
    move-object v1, p0

    .line 196
    check-cast v1, LM6/d;

    .line 197
    .line 198
    invoke-virtual {v6, v1}, Lv6/a;->a(LM6/d;)Ljava/util/Vector;

    .line 199
    .line 200
    .line 201
    move-result-object p0

    .line 202
    if-eqz p0, :cond_9

    .line 203
    .line 204
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object p0

    .line 208
    check-cast p0, Lv6/a$a;

    .line 209
    .line 210
    :cond_9
    invoke-virtual {v6, v1}, Lv6/a;->a(LM6/d;)Ljava/util/Vector;

    .line 211
    .line 212
    .line 213
    move-result-object p0

    .line 214
    if-eqz p0, :cond_a

    .line 215
    .line 216
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    check-cast p0, Lv6/a$a;

    .line 221
    .line 222
    :cond_a
    invoke-virtual {v6, v1}, Lv6/a;->a(LM6/d;)Ljava/util/Vector;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    if-eqz p0, :cond_c

    .line 227
    .line 228
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object p0

    .line 232
    check-cast p0, Lv6/a$a;

    .line 233
    .line 234
    if-eqz p0, :cond_c

    .line 235
    .line 236
    iget-object p0, p0, Lv6/a$a;->b:Ljava/lang/String;

    .line 237
    .line 238
    if-nez p0, :cond_b

    .line 239
    .line 240
    goto :goto_5

    .line 241
    :cond_b
    move-object v5, p1

    .line 242
    goto :goto_8

    .line 243
    :cond_c
    :goto_5
    invoke-static {v1}, LBd/c;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 244
    .line 245
    .line 246
    move-result-object p0

    .line 247
    invoke-interface {v7, p0}, Lcom/apple/android/medialibrary/library/MediaLibrary;->q(Ljava/util/List;)Lzh/m;

    .line 248
    .line 249
    .line 250
    move-result-object p0

    .line 251
    iput-object v7, v0, Lb7/p;->a:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 252
    .line 253
    iput-object v6, v0, Lb7/p;->b:Ljava/lang/Object;

    .line 254
    .line 255
    move-object v5, p1

    .line 256
    check-cast v5, Ljava/util/Collection;

    .line 257
    .line 258
    iput-object v5, v0, Lb7/p;->c:Ljava/util/Collection;

    .line 259
    .line 260
    iput-object v2, v0, Lb7/p;->d:Ljava/util/Iterator;

    .line 261
    .line 262
    iput-object v1, v0, Lb7/p;->e:LM6/d;

    .line 263
    .line 264
    iput-object v5, v0, Lb7/p;->f:Ljava/util/Collection;

    .line 265
    .line 266
    iput v4, v0, Lb7/p;->j:I

    .line 267
    .line 268
    invoke-static {p0, v0}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object p0

    .line 272
    if-ne p0, p2, :cond_d

    .line 273
    .line 274
    :goto_6
    return-object p2

    .line 275
    :cond_d
    move-object v5, p1

    .line 276
    :goto_7
    check-cast p0, Lv6/a;

    .line 277
    .line 278
    invoke-virtual {p0, v1}, Lv6/a;->a(LM6/d;)Ljava/util/Vector;

    .line 279
    .line 280
    .line 281
    move-result-object p0

    .line 282
    if-eqz p0, :cond_e

    .line 283
    .line 284
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 285
    .line 286
    .line 287
    move-result-object p0

    .line 288
    check-cast p0, Lv6/a$a;

    .line 289
    .line 290
    if-eqz p0, :cond_e

    .line 291
    .line 292
    iget-object p0, p0, Lv6/a$a;->b:Ljava/lang/String;

    .line 293
    .line 294
    goto :goto_8

    .line 295
    :cond_e
    move-object p0, v3

    .line 296
    :goto_8
    invoke-interface {p1, p0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 297
    .line 298
    .line 299
    move-object p1, v5

    .line 300
    goto :goto_4

    .line 301
    :cond_f
    check-cast p1, Ljava/util/List;

    .line 302
    .line 303
    return-object p1

    .line 304
    :cond_10
    :goto_9
    sget-object p0, Lbi/x;->a:Lbi/x;

    .line 305
    .line 306
    return-object p0
.end method

.method public final h(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary;Lgi/c;)Ljava/io/Serializable;
    .locals 7

    .line 1
    instance-of v0, p3, Lb7/q;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lb7/q;

    .line 7
    .line 8
    iget v1, v0, Lb7/q;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/q;->e:I

    .line 18
    .line 19
    :goto_0
    move-object v6, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lb7/q;

    .line 22
    .line 23
    invoke-direct {v0, p0, p3}, Lb7/q;-><init>(Lb7/B;Lgi/c;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p3, v6, Lb7/q;->c:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v1, v6, Lb7/q;->e:I

    .line 32
    .line 33
    const/4 v2, 0x2

    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v1, :cond_4

    .line 36
    .line 37
    if-eq v1, v3, :cond_2

    .line 38
    .line 39
    if-ne v1, v2, :cond_1

    .line 40
    .line 41
    :try_start_0
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 42
    .line 43
    .line 44
    goto/16 :goto_4

    .line 45
    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    iget-object p0, v6, Lb7/q;->b:Lb7/B;

    .line 55
    .line 56
    iget-object p1, v6, Lb7/q;->a:Ljava/util/List;

    .line 57
    .line 58
    check-cast p1, Ljava/util/List;

    .line 59
    .line 60
    :try_start_1
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    .line 61
    .line 62
    .line 63
    :cond_3
    move-object v1, p0

    .line 64
    move-object v5, p1

    .line 65
    goto :goto_2

    .line 66
    :cond_4
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 70
    .line 71
    .line 72
    move-result p3

    .line 73
    sub-int/2addr p3, v3

    .line 74
    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p3

    .line 78
    check-cast p3, Ljava/lang/String;

    .line 79
    .line 80
    new-instance v1, LGj/n;

    .line 81
    .line 82
    const-string v4, "-"

    .line 83
    .line 84
    invoke-direct {v1, v4}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1, v2, p3}, LGj/n;->h(ILjava/lang/CharSequence;)Ljava/util/List;

    .line 88
    .line 89
    .line 90
    move-result-object p3

    .line 91
    check-cast p3, Ljava/util/Collection;

    .line 92
    .line 93
    const/4 v1, 0x0

    .line 94
    new-array v1, v1, [Ljava/lang/String;

    .line 95
    .line 96
    invoke-interface {p3, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p3

    .line 100
    check-cast p3, [Ljava/lang/String;

    .line 101
    .line 102
    array-length v1, p3

    .line 103
    if-ge v1, v2, :cond_5

    .line 104
    .line 105
    new-instance p0, Ljava/util/ArrayList;

    .line 106
    .line 107
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 108
    .line 109
    .line 110
    return-object p0

    .line 111
    :cond_5
    :try_start_2
    aget-object p3, p3, v3

    .line 112
    .line 113
    invoke-static {p3}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 114
    .line 115
    .line 116
    move-result-wide v4

    .line 117
    new-instance p3, LN6/a$b;

    .line 118
    .line 119
    invoke-direct {p3}, LN6/a$b;-><init>()V

    .line 120
    .line 121
    .line 122
    sget-object v1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 123
    .line 124
    invoke-virtual {p3, v1}, LN6/a$b;->e(LN6/g$c;)V

    .line 125
    .line 126
    .line 127
    sget-object v1, LN6/a$a;->ALBUM:LN6/a$a;

    .line 128
    .line 129
    invoke-virtual {p3, v1}, LN6/a$b;->d(LN6/a$a;)V

    .line 130
    .line 131
    .line 132
    sget-object v1, LN6/a$a;->COMPILATION:LN6/a$a;

    .line 133
    .line 134
    invoke-virtual {p3, v1}, LN6/a$b;->b(LN6/a$a;)V

    .line 135
    .line 136
    .line 137
    const/4 v1, 0x6

    .line 138
    invoke-static {v1, v4, v5}, LF9/o;->h(IJ)LM6/d;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    invoke-virtual {p3}, LN6/a$b;->a()LN6/g;

    .line 143
    .line 144
    .line 145
    move-result-object p3

    .line 146
    invoke-interface {p2, v1, p3}, Lcom/apple/android/medialibrary/library/MediaLibrary;->t(LM6/d;LN6/g;)Lzh/m;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    move-object p3, p1

    .line 151
    check-cast p3, Ljava/util/List;

    .line 152
    .line 153
    iput-object p3, v6, Lb7/q;->a:Ljava/util/List;

    .line 154
    .line 155
    iput-object p0, v6, Lb7/q;->b:Lb7/B;

    .line 156
    .line 157
    iput v3, v6, Lb7/q;->e:I

    .line 158
    .line 159
    invoke-static {p2, v6}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object p3

    .line 163
    if-ne p3, v0, :cond_3

    .line 164
    .line 165
    goto :goto_3

    .line 166
    :goto_2
    const-string p0, "toSuspendable(...)"

    .line 167
    .line 168
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 169
    .line 170
    .line 171
    check-cast p3, Lcom/apple/android/medialibrary/results/l;

    .line 172
    .line 173
    const/4 p0, 0x0

    .line 174
    iput-object p0, v6, Lb7/q;->a:Ljava/util/List;

    .line 175
    .line 176
    iput-object p0, v6, Lb7/q;->b:Lb7/B;

    .line 177
    .line 178
    iput v2, v6, Lb7/q;->e:I

    .line 179
    .line 180
    const/4 v3, 0x0

    .line 181
    const/4 v4, 0x2

    .line 182
    move-object v2, p3

    .line 183
    invoke-virtual/range {v1 .. v6}, Lb7/B;->d(Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;ILjava/util/List;Lgi/c;)Ljava/io/Serializable;

    .line 184
    .line 185
    .line 186
    move-result-object p3

    .line 187
    if-ne p3, v0, :cond_6

    .line 188
    .line 189
    :goto_3
    return-object v0

    .line 190
    :cond_6
    :goto_4
    check-cast p3, Ljava/util/ArrayList;
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_0

    .line 191
    .line 192
    return-object p3

    .line 193
    :catch_0
    new-instance p0, Ljava/util/ArrayList;

    .line 194
    .line 195
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 196
    .line 197
    .line 198
    return-object p0
.end method

.method public final i(Ljava/util/List;ILcom/apple/android/medialibrary/library/MediaLibrary;Lgi/c;)Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    move-object/from16 v2, p4

    .line 6
    .line 7
    instance-of v3, v2, Lb7/r;

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    move-object v3, v2

    .line 12
    check-cast v3, Lb7/r;

    .line 13
    .line 14
    iget v4, v3, Lb7/r;->h:I

    .line 15
    .line 16
    const/high16 v5, -0x80000000

    .line 17
    .line 18
    and-int v6, v4, v5

    .line 19
    .line 20
    if-eqz v6, :cond_0

    .line 21
    .line 22
    sub-int/2addr v4, v5

    .line 23
    iput v4, v3, Lb7/r;->h:I

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v3, Lb7/r;

    .line 27
    .line 28
    invoke-direct {v3, v0, v2}, Lb7/r;-><init>(Lb7/B;Lgi/c;)V

    .line 29
    .line 30
    .line 31
    :goto_0
    iget-object v2, v3, Lb7/r;->f:Ljava/lang/Object;

    .line 32
    .line 33
    sget-object v4, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 34
    .line 35
    iget v5, v3, Lb7/r;->h:I

    .line 36
    .line 37
    const/4 v6, 0x3

    .line 38
    const/4 v7, 0x2

    .line 39
    const/4 v8, 0x1

    .line 40
    if-eqz v5, :cond_4

    .line 41
    .line 42
    if-eq v5, v8, :cond_3

    .line 43
    .line 44
    if-eq v5, v7, :cond_2

    .line 45
    .line 46
    if-ne v5, v6, :cond_1

    .line 47
    .line 48
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    return-object v2

    .line 52
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 53
    .line 54
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 55
    .line 56
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    throw v0

    .line 60
    :cond_2
    iget-boolean v0, v3, Lb7/r;->e:Z

    .line 61
    .line 62
    iget v1, v3, Lb7/r;->d:I

    .line 63
    .line 64
    iget-object v5, v3, Lb7/r;->c:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 65
    .line 66
    iget-object v7, v3, Lb7/r;->b:Ljava/util/List;

    .line 67
    .line 68
    check-cast v7, Ljava/util/List;

    .line 69
    .line 70
    iget-object v9, v3, Lb7/r;->a:Lb7/B;

    .line 71
    .line 72
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    move-object v10, v7

    .line 76
    move-object v7, v9

    .line 77
    goto :goto_2

    .line 78
    :cond_3
    iget v0, v3, Lb7/r;->d:I

    .line 79
    .line 80
    iget-object v1, v3, Lb7/r;->c:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 81
    .line 82
    iget-object v5, v3, Lb7/r;->b:Ljava/util/List;

    .line 83
    .line 84
    check-cast v5, Ljava/util/List;

    .line 85
    .line 86
    iget-object v9, v3, Lb7/r;->a:Lb7/B;

    .line 87
    .line 88
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    move-object/from16 v17, v2

    .line 92
    .line 93
    move v2, v0

    .line 94
    move-object v0, v9

    .line 95
    move-object/from16 v9, v17

    .line 96
    .line 97
    goto :goto_1

    .line 98
    :cond_4
    invoke-static {v2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    invoke-static/range {p1 .. p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    iput-object v0, v3, Lb7/r;->a:Lb7/B;

    .line 105
    .line 106
    move-object/from16 v2, p1

    .line 107
    .line 108
    check-cast v2, Ljava/util/List;

    .line 109
    .line 110
    iput-object v2, v3, Lb7/r;->b:Ljava/util/List;

    .line 111
    .line 112
    iput-object v1, v3, Lb7/r;->c:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 113
    .line 114
    move/from16 v2, p2

    .line 115
    .line 116
    iput v2, v3, Lb7/r;->d:I

    .line 117
    .line 118
    iput v8, v3, Lb7/r;->h:I

    .line 119
    .line 120
    invoke-virtual {v0, v1, v8, v3}, Lb7/B;->c(Lcom/apple/android/medialibrary/library/MediaLibrary;ZLgi/c;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v5

    .line 124
    if-ne v5, v4, :cond_5

    .line 125
    .line 126
    goto/16 :goto_3

    .line 127
    .line 128
    :cond_5
    move-object v9, v5

    .line 129
    move-object/from16 v5, p1

    .line 130
    .line 131
    :goto_1
    check-cast v9, Ljava/lang/Boolean;

    .line 132
    .line 133
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 134
    .line 135
    .line 136
    move-result v9

    .line 137
    iput-object v0, v3, Lb7/r;->a:Lb7/B;

    .line 138
    .line 139
    move-object v10, v5

    .line 140
    check-cast v10, Ljava/util/List;

    .line 141
    .line 142
    iput-object v10, v3, Lb7/r;->b:Ljava/util/List;

    .line 143
    .line 144
    iput-object v1, v3, Lb7/r;->c:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 145
    .line 146
    iput v2, v3, Lb7/r;->d:I

    .line 147
    .line 148
    iput-boolean v9, v3, Lb7/r;->e:Z

    .line 149
    .line 150
    iput v7, v3, Lb7/r;->h:I

    .line 151
    .line 152
    invoke-virtual {v0, v1, v8, v3}, Lb7/B;->b(Lcom/apple/android/medialibrary/library/MediaLibrary;ZLgi/c;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v7

    .line 156
    if-ne v7, v4, :cond_6

    .line 157
    .line 158
    goto/16 :goto_3

    .line 159
    .line 160
    :cond_6
    move-object v10, v5

    .line 161
    move-object v5, v1

    .line 162
    move v1, v2

    .line 163
    move-object v2, v7

    .line 164
    move-object v7, v0

    .line 165
    move v0, v9

    .line 166
    :goto_2
    check-cast v2, Ljava/lang/Boolean;

    .line 167
    .line 168
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 169
    .line 170
    .line 171
    move-result v2

    .line 172
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 173
    .line 174
    .line 175
    move-result v9

    .line 176
    if-gt v9, v1, :cond_9

    .line 177
    .line 178
    new-instance v1, Ljava/util/ArrayList;

    .line 179
    .line 180
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 181
    .line 182
    .line 183
    if-nez v2, :cond_7

    .line 184
    .line 185
    iget-object v2, v7, Lb7/B;->b:Lb7/H;

    .line 186
    .line 187
    iget-object v3, v7, Lb7/B;->a:Lcom/apple/android/music/player/MediaPlaybackService;

    .line 188
    .line 189
    const v4, 0x7f14080c

    .line 190
    .line 191
    .line 192
    invoke-virtual {v3, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v12

    .line 196
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 197
    .line 198
    .line 199
    const/4 v9, 0x0

    .line 200
    const-string v11, "playlists"

    .line 201
    .line 202
    const/4 v13, 0x1

    .line 203
    const/4 v14, 0x1

    .line 204
    const/4 v15, 0x0

    .line 205
    const/16 v16, 0x0

    .line 206
    .line 207
    invoke-static/range {v9 .. v16}, Lb7/H;->e(Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lz3/w;

    .line 208
    .line 209
    .line 210
    move-result-object v2

    .line 211
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    :cond_7
    if-nez v0, :cond_8

    .line 215
    .line 216
    iget-object v0, v7, Lb7/B;->b:Lb7/H;

    .line 217
    .line 218
    iget-object v2, v7, Lb7/B;->a:Lcom/apple/android/music/player/MediaPlaybackService;

    .line 219
    .line 220
    const v3, 0x7f14020f

    .line 221
    .line 222
    .line 223
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v12

    .line 227
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 228
    .line 229
    .line 230
    const/4 v9, 0x0

    .line 231
    const-string v11, "artists"

    .line 232
    .line 233
    const/4 v13, 0x1

    .line 234
    const/4 v14, 0x1

    .line 235
    const/4 v15, 0x0

    .line 236
    const/16 v16, 0x0

    .line 237
    .line 238
    invoke-static/range {v9 .. v16}, Lb7/H;->e(Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lz3/w;

    .line 239
    .line 240
    .line 241
    move-result-object v0

    .line 242
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 243
    .line 244
    .line 245
    const v0, 0x7f14018d

    .line 246
    .line 247
    .line 248
    invoke-virtual {v2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v12

    .line 252
    iget-object v0, v7, Lb7/B;->b:Lb7/H;

    .line 253
    .line 254
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 255
    .line 256
    .line 257
    const-string v11, "albums"

    .line 258
    .line 259
    invoke-static/range {v9 .. v16}, Lb7/H;->e(Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lz3/w;

    .line 260
    .line 261
    .line 262
    move-result-object v3

    .line 263
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 264
    .line 265
    .line 266
    const v3, 0x7f140ab4

    .line 267
    .line 268
    .line 269
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    move-result-object v12

    .line 273
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 274
    .line 275
    .line 276
    const-string v11, "songs"

    .line 277
    .line 278
    invoke-static/range {v9 .. v16}, Lb7/H;->e(Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lz3/w;

    .line 279
    .line 280
    .line 281
    move-result-object v0

    .line 282
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 283
    .line 284
    .line 285
    :cond_8
    return-object v1

    .line 286
    :cond_9
    add-int/2addr v1, v8

    .line 287
    const/4 v0, 0x0

    .line 288
    iput-object v0, v3, Lb7/r;->a:Lb7/B;

    .line 289
    .line 290
    iput-object v0, v3, Lb7/r;->b:Ljava/util/List;

    .line 291
    .line 292
    iput-object v0, v3, Lb7/r;->c:Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 293
    .line 294
    iput v6, v3, Lb7/r;->h:I

    .line 295
    .line 296
    invoke-virtual {v7, v10, v1, v5, v3}, Lb7/B;->j(Ljava/util/List;ILcom/apple/android/medialibrary/library/MediaLibrary;Lgi/c;)Ljava/io/Serializable;

    .line 297
    .line 298
    .line 299
    move-result-object v0

    .line 300
    if-ne v0, v4, :cond_a

    .line 301
    .line 302
    :goto_3
    return-object v4

    .line 303
    :cond_a
    return-object v0
.end method

.method public final j(Ljava/util/List;ILcom/apple/android/medialibrary/library/MediaLibrary;Lgi/c;)Ljava/io/Serializable;
    .locals 8

    .line 1
    instance-of v0, p4, Lb7/s;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lb7/s;

    .line 7
    .line 8
    iget v1, v0, Lb7/s;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/s;->f:I

    .line 18
    .line 19
    :goto_0
    move-object v6, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lb7/s;

    .line 22
    .line 23
    invoke-direct {v0, p0, p4}, Lb7/s;-><init>(Lb7/B;Lgi/c;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p4, v6, Lb7/s;->d:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v1, v6, Lb7/s;->f:I

    .line 32
    .line 33
    const/4 v2, 0x4

    .line 34
    const/4 v3, 0x3

    .line 35
    const/4 v4, 0x2

    .line 36
    const/4 v5, 0x1

    .line 37
    if-eqz v1, :cond_5

    .line 38
    .line 39
    if-eq v1, v5, :cond_4

    .line 40
    .line 41
    if-eq v1, v4, :cond_3

    .line 42
    .line 43
    if-eq v1, v3, :cond_2

    .line 44
    .line 45
    if-ne v1, v2, :cond_1

    .line 46
    .line 47
    iget-object p0, v6, Lb7/s;->c:Ljava/lang/String;

    .line 48
    .line 49
    iget-object p1, v6, Lb7/s;->b:Ljava/util/List;

    .line 50
    .line 51
    check-cast p1, Ljava/util/List;

    .line 52
    .line 53
    iget-object p2, v6, Lb7/s;->a:Lb7/B;

    .line 54
    .line 55
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    goto/16 :goto_9

    .line 59
    .line 60
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 61
    .line 62
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 63
    .line 64
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    throw p0

    .line 68
    :cond_2
    iget-object p0, v6, Lb7/s;->c:Ljava/lang/String;

    .line 69
    .line 70
    iget-object p1, v6, Lb7/s;->b:Ljava/util/List;

    .line 71
    .line 72
    check-cast p1, Ljava/util/List;

    .line 73
    .line 74
    iget-object p2, v6, Lb7/s;->a:Lb7/B;

    .line 75
    .line 76
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 77
    .line 78
    .line 79
    goto/16 :goto_5

    .line 80
    .line 81
    :cond_3
    iget-object p0, v6, Lb7/s;->c:Ljava/lang/String;

    .line 82
    .line 83
    iget-object p1, v6, Lb7/s;->b:Ljava/util/List;

    .line 84
    .line 85
    check-cast p1, Ljava/util/List;

    .line 86
    .line 87
    iget-object p2, v6, Lb7/s;->a:Lb7/B;

    .line 88
    .line 89
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    goto :goto_3

    .line 93
    :cond_4
    iget-object p0, v6, Lb7/s;->c:Ljava/lang/String;

    .line 94
    .line 95
    iget-object p1, v6, Lb7/s;->b:Ljava/util/List;

    .line 96
    .line 97
    check-cast p1, Ljava/util/List;

    .line 98
    .line 99
    iget-object p2, v6, Lb7/s;->a:Lb7/B;

    .line 100
    .line 101
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    goto/16 :goto_6

    .line 105
    .line 106
    :cond_5
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    invoke-static {p1}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object p4

    .line 113
    check-cast p4, Ljava/lang/String;

    .line 114
    .line 115
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    invoke-virtual {p4}, Ljava/lang/String;->hashCode()I

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    const v7, -0x6f36471f

    .line 123
    .line 124
    .line 125
    if-eq v1, v7, :cond_c

    .line 126
    .line 127
    const v7, -0x5459b01c

    .line 128
    .line 129
    .line 130
    if-eq v1, v7, :cond_9

    .line 131
    .line 132
    const v3, -0x2ba6f5f4

    .line 133
    .line 134
    .line 135
    if-eq v1, v3, :cond_6

    .line 136
    .line 137
    :goto_2
    move-object v1, p0

    .line 138
    move-object v4, p3

    .line 139
    goto/16 :goto_7

    .line 140
    .line 141
    :cond_6
    const-string v1, "artists"

    .line 142
    .line 143
    invoke-virtual {p4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    if-nez v1, :cond_7

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_7
    iput-object p0, v6, Lb7/s;->a:Lb7/B;

    .line 151
    .line 152
    move-object v1, p1

    .line 153
    check-cast v1, Ljava/util/List;

    .line 154
    .line 155
    iput-object v1, v6, Lb7/s;->b:Ljava/util/List;

    .line 156
    .line 157
    iput-object p4, v6, Lb7/s;->c:Ljava/lang/String;

    .line 158
    .line 159
    iput v4, v6, Lb7/s;->f:I

    .line 160
    .line 161
    const/4 v5, 0x1

    .line 162
    move-object v1, p0

    .line 163
    move-object v2, p1

    .line 164
    move v3, p2

    .line 165
    move-object v4, p3

    .line 166
    invoke-virtual/range {v1 .. v6}, Lb7/B;->m(Ljava/util/List;ILcom/apple/android/medialibrary/library/MediaLibrary;ZLgi/c;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object p0

    .line 170
    if-ne p0, v0, :cond_8

    .line 171
    .line 172
    goto/16 :goto_8

    .line 173
    .line 174
    :cond_8
    move-object p2, p4

    .line 175
    move-object p4, p0

    .line 176
    move-object p0, p2

    .line 177
    move-object p2, v1

    .line 178
    :goto_3
    check-cast p4, Ljava/util/ArrayList;

    .line 179
    .line 180
    :goto_4
    move-object v1, p1

    .line 181
    goto/16 :goto_a

    .line 182
    .line 183
    :cond_9
    move-object v1, p0

    .line 184
    move-object v4, p3

    .line 185
    const-string p0, "albums"

    .line 186
    .line 187
    invoke-virtual {p4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result p0

    .line 191
    if-nez p0, :cond_a

    .line 192
    .line 193
    goto :goto_7

    .line 194
    :cond_a
    iput-object v1, v6, Lb7/s;->a:Lb7/B;

    .line 195
    .line 196
    move-object p0, p1

    .line 197
    check-cast p0, Ljava/util/List;

    .line 198
    .line 199
    iput-object p0, v6, Lb7/s;->b:Ljava/util/List;

    .line 200
    .line 201
    iput-object p4, v6, Lb7/s;->c:Ljava/lang/String;

    .line 202
    .line 203
    iput v3, v6, Lb7/s;->f:I

    .line 204
    .line 205
    invoke-virtual {v1, p1, v4, v5, v6}, Lb7/B;->l(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary;ZLgi/c;)Ljava/lang/Object;

    .line 206
    .line 207
    .line 208
    move-result-object p0

    .line 209
    if-ne p0, v0, :cond_b

    .line 210
    .line 211
    goto :goto_8

    .line 212
    :cond_b
    move-object p2, p4

    .line 213
    move-object p4, p0

    .line 214
    move-object p0, p2

    .line 215
    move-object p2, v1

    .line 216
    :goto_5
    check-cast p4, Ljava/util/ArrayList;

    .line 217
    .line 218
    goto :goto_4

    .line 219
    :cond_c
    move-object v1, p0

    .line 220
    move-object v4, p3

    .line 221
    const-string p0, "playlists"

    .line 222
    .line 223
    invoke-virtual {p4, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result p0

    .line 227
    if-eqz p0, :cond_e

    .line 228
    .line 229
    iput-object v1, v6, Lb7/s;->a:Lb7/B;

    .line 230
    .line 231
    move-object p0, p1

    .line 232
    check-cast p0, Ljava/util/List;

    .line 233
    .line 234
    iput-object p0, v6, Lb7/s;->b:Ljava/util/List;

    .line 235
    .line 236
    iput-object p4, v6, Lb7/s;->c:Ljava/lang/String;

    .line 237
    .line 238
    iput v5, v6, Lb7/s;->f:I

    .line 239
    .line 240
    invoke-virtual {v1, p1, v4, v5, v6}, Lb7/B;->n(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary;ZLgi/c;)Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object p0

    .line 244
    if-ne p0, v0, :cond_d

    .line 245
    .line 246
    goto :goto_8

    .line 247
    :cond_d
    move-object p2, p4

    .line 248
    move-object p4, p0

    .line 249
    move-object p0, p2

    .line 250
    move-object p2, v1

    .line 251
    :goto_6
    check-cast p4, Ljava/util/ArrayList;

    .line 252
    .line 253
    goto :goto_4

    .line 254
    :cond_e
    :goto_7
    iput-object v1, v6, Lb7/s;->a:Lb7/B;

    .line 255
    .line 256
    move-object p0, p1

    .line 257
    check-cast p0, Ljava/util/List;

    .line 258
    .line 259
    iput-object p0, v6, Lb7/s;->b:Ljava/util/List;

    .line 260
    .line 261
    iput-object p4, v6, Lb7/s;->c:Ljava/lang/String;

    .line 262
    .line 263
    iput v2, v6, Lb7/s;->f:I

    .line 264
    .line 265
    invoke-virtual {v1, p1, v4, v5, v6}, Lb7/B;->p(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary;ZLgi/c;)Ljava/lang/Object;

    .line 266
    .line 267
    .line 268
    move-result-object p0

    .line 269
    if-ne p0, v0, :cond_f

    .line 270
    .line 271
    :goto_8
    return-object v0

    .line 272
    :cond_f
    move-object p2, p4

    .line 273
    move-object p4, p0

    .line 274
    move-object p0, p2

    .line 275
    move-object p2, v1

    .line 276
    :goto_9
    check-cast p4, Ljava/util/ArrayList;

    .line 277
    .line 278
    goto :goto_4

    .line 279
    :goto_a
    const-string p1, "songs"

    .line 280
    .line 281
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    move-result p0

    .line 285
    if-eqz p0, :cond_10

    .line 286
    .line 287
    iget-object v0, p2, Lb7/B;->b:Lb7/H;

    .line 288
    .line 289
    iget-object p0, p2, Lb7/B;->a:Lcom/apple/android/music/player/MediaPlaybackService;

    .line 290
    .line 291
    const p1, 0x7f1405f0

    .line 292
    .line 293
    .line 294
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    const-string p0, "getString(...)"

    .line 299
    .line 300
    invoke-static {v3, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    new-instance v4, Ljava/lang/Integer;

    .line 304
    .line 305
    const p0, 0x7f0803b8

    .line 306
    .line 307
    .line 308
    invoke-direct {v4, p0}, Ljava/lang/Integer;-><init>(I)V

    .line 309
    .line 310
    .line 311
    const/16 v5, 0xa0

    .line 312
    .line 313
    const-string v2, "downloaded_music"

    .line 314
    .line 315
    invoke-static/range {v0 .. v5}, Lb7/H;->f(Lb7/H;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;I)Lz3/w;

    .line 316
    .line 317
    .line 318
    move-result-object p0

    .line 319
    filled-new-array {p0}, [Lz3/w;

    .line 320
    .line 321
    .line 322
    move-result-object p0

    .line 323
    invoke-static {p0}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 324
    .line 325
    .line 326
    move-result-object p0

    .line 327
    invoke-virtual {p0, p4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 328
    .line 329
    .line 330
    return-object p0

    .line 331
    :cond_10
    return-object p4
.end method

.method public final k(ILgi/c;Ljava/util/List;)Ljava/lang/Object;
    .locals 11

    .line 1
    instance-of v0, p2, Lb7/t;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lb7/t;

    .line 7
    .line 8
    iget v1, v0, Lb7/t;->j:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/t;->j:I

    .line 18
    .line 19
    :goto_0
    move-object v6, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lb7/t;

    .line 22
    .line 23
    invoke-direct {v0, p0, p2}, Lb7/t;-><init>(Lb7/B;Lgi/c;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p2, v6, Lb7/t;->g:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v1, v6, Lb7/t;->j:I

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    packed-switch v1, :pswitch_data_0

    .line 35
    .line 36
    .line 37
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 38
    .line 39
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 40
    .line 41
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    throw p0

    .line 45
    :pswitch_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    return-object p2

    .line 49
    :pswitch_1
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    return-object p2

    .line 53
    :pswitch_2
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    return-object p2

    .line 57
    :pswitch_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    return-object p2

    .line 61
    :pswitch_4
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    return-object p2

    .line 65
    :pswitch_5
    iget-boolean p0, v6, Lb7/t;->f:Z

    .line 66
    .line 67
    iget-boolean p1, v6, Lb7/t;->e:Z

    .line 68
    .line 69
    iget-object p3, v6, Lb7/t;->c:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast p3, Ljava/util/ArrayList;

    .line 72
    .line 73
    iget-object v0, v6, Lb7/t;->b:Ljava/util/List;

    .line 74
    .line 75
    check-cast v0, Ljava/util/List;

    .line 76
    .line 77
    iget-object v1, v6, Lb7/t;->a:Lb7/B;

    .line 78
    .line 79
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    move-object v6, v1

    .line 83
    move-object v1, v0

    .line 84
    goto/16 :goto_4

    .line 85
    .line 86
    :pswitch_6
    iget-boolean p0, v6, Lb7/t;->e:Z

    .line 87
    .line 88
    iget-object p1, v6, Lb7/t;->d:Ljava/util/ArrayList;

    .line 89
    .line 90
    iget-object p3, v6, Lb7/t;->c:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast p3, Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 93
    .line 94
    iget-object v1, v6, Lb7/t;->b:Ljava/util/List;

    .line 95
    .line 96
    check-cast v1, Ljava/util/List;

    .line 97
    .line 98
    iget-object v3, v6, Lb7/t;->a:Lb7/B;

    .line 99
    .line 100
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    move-object v10, p1

    .line 104
    move p1, p0

    .line 105
    move-object p0, v10

    .line 106
    goto/16 :goto_3

    .line 107
    .line 108
    :pswitch_7
    iget-object p0, v6, Lb7/t;->d:Ljava/util/ArrayList;

    .line 109
    .line 110
    iget-object p1, v6, Lb7/t;->c:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast p1, Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 113
    .line 114
    iget-object p3, v6, Lb7/t;->b:Ljava/util/List;

    .line 115
    .line 116
    check-cast p3, Ljava/util/List;

    .line 117
    .line 118
    iget-object v1, v6, Lb7/t;->a:Lb7/B;

    .line 119
    .line 120
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    move-object v10, p1

    .line 124
    move-object p1, p0

    .line 125
    move-object p0, v1

    .line 126
    move-object v1, p3

    .line 127
    move-object p3, v10

    .line 128
    goto :goto_2

    .line 129
    :pswitch_8
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 130
    .line 131
    .line 132
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    if-eqz v4, :cond_13

    .line 137
    .line 138
    move-object p2, v4

    .line 139
    check-cast p2, Lcom/apple/android/medialibrary/library/a;

    .line 140
    .line 141
    invoke-virtual {p2}, Lcom/apple/android/medialibrary/library/a;->r()Z

    .line 142
    .line 143
    .line 144
    move-result p2

    .line 145
    if-nez p2, :cond_1

    .line 146
    .line 147
    goto/16 :goto_7

    .line 148
    .line 149
    :cond_1
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 150
    .line 151
    .line 152
    move-result p2

    .line 153
    const/4 v1, 0x1

    .line 154
    if-lt p1, p2, :cond_8

    .line 155
    .line 156
    new-instance p1, Ljava/util/ArrayList;

    .line 157
    .line 158
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 159
    .line 160
    .line 161
    iput-object p0, v6, Lb7/t;->a:Lb7/B;

    .line 162
    .line 163
    move-object p2, p3

    .line 164
    check-cast p2, Ljava/util/List;

    .line 165
    .line 166
    iput-object p2, v6, Lb7/t;->b:Ljava/util/List;

    .line 167
    .line 168
    iput-object v4, v6, Lb7/t;->c:Ljava/lang/Object;

    .line 169
    .line 170
    iput-object p1, v6, Lb7/t;->d:Ljava/util/ArrayList;

    .line 171
    .line 172
    iput v1, v6, Lb7/t;->j:I

    .line 173
    .line 174
    invoke-virtual {p0, v4, v2, v6}, Lb7/B;->c(Lcom/apple/android/medialibrary/library/MediaLibrary;ZLgi/c;)Ljava/lang/Object;

    .line 175
    .line 176
    .line 177
    move-result-object p2

    .line 178
    if-ne p2, v0, :cond_2

    .line 179
    .line 180
    goto/16 :goto_6

    .line 181
    .line 182
    :cond_2
    move-object v1, p3

    .line 183
    move-object p3, v4

    .line 184
    :goto_2
    check-cast p2, Ljava/lang/Boolean;

    .line 185
    .line 186
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 187
    .line 188
    .line 189
    move-result p2

    .line 190
    iput-object p0, v6, Lb7/t;->a:Lb7/B;

    .line 191
    .line 192
    move-object v3, v1

    .line 193
    check-cast v3, Ljava/util/List;

    .line 194
    .line 195
    iput-object v3, v6, Lb7/t;->b:Ljava/util/List;

    .line 196
    .line 197
    iput-object p3, v6, Lb7/t;->c:Ljava/lang/Object;

    .line 198
    .line 199
    iput-object p1, v6, Lb7/t;->d:Ljava/util/ArrayList;

    .line 200
    .line 201
    iput-boolean p2, v6, Lb7/t;->e:Z

    .line 202
    .line 203
    const/4 v3, 0x2

    .line 204
    iput v3, v6, Lb7/t;->j:I

    .line 205
    .line 206
    invoke-virtual {p0, p3, v6}, Lb7/B;->a(Lcom/apple/android/medialibrary/library/MediaLibrary;Lgi/c;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    if-ne v3, v0, :cond_3

    .line 211
    .line 212
    goto/16 :goto_6

    .line 213
    .line 214
    :cond_3
    move-object v10, v3

    .line 215
    move-object v3, p0

    .line 216
    move-object p0, p1

    .line 217
    move p1, p2

    .line 218
    move-object p2, v10

    .line 219
    :goto_3
    check-cast p2, Ljava/lang/Boolean;

    .line 220
    .line 221
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 222
    .line 223
    .line 224
    move-result p2

    .line 225
    iput-object v3, v6, Lb7/t;->a:Lb7/B;

    .line 226
    .line 227
    move-object v4, v1

    .line 228
    check-cast v4, Ljava/util/List;

    .line 229
    .line 230
    iput-object v4, v6, Lb7/t;->b:Ljava/util/List;

    .line 231
    .line 232
    iput-object p0, v6, Lb7/t;->c:Ljava/lang/Object;

    .line 233
    .line 234
    const/4 v4, 0x0

    .line 235
    iput-object v4, v6, Lb7/t;->d:Ljava/util/ArrayList;

    .line 236
    .line 237
    iput-boolean p1, v6, Lb7/t;->e:Z

    .line 238
    .line 239
    iput-boolean p2, v6, Lb7/t;->f:Z

    .line 240
    .line 241
    const/4 v4, 0x3

    .line 242
    iput v4, v6, Lb7/t;->j:I

    .line 243
    .line 244
    invoke-virtual {v3, p3, v2, v6}, Lb7/B;->b(Lcom/apple/android/medialibrary/library/MediaLibrary;ZLgi/c;)Ljava/lang/Object;

    .line 245
    .line 246
    .line 247
    move-result-object p3

    .line 248
    if-ne p3, v0, :cond_4

    .line 249
    .line 250
    goto/16 :goto_6

    .line 251
    .line 252
    :cond_4
    move-object v6, p3

    .line 253
    move-object p3, p0

    .line 254
    move p0, p2

    .line 255
    move-object p2, v6

    .line 256
    move-object v6, v3

    .line 257
    :goto_4
    check-cast p2, Ljava/lang/Boolean;

    .line 258
    .line 259
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 260
    .line 261
    .line 262
    move-result p2

    .line 263
    iget-object v0, v6, Lb7/B;->b:Lb7/H;

    .line 264
    .line 265
    iget-object v8, v6, Lb7/B;->a:Lcom/apple/android/music/player/MediaPlaybackService;

    .line 266
    .line 267
    const v2, 0x7f140a11

    .line 268
    .line 269
    .line 270
    invoke-virtual {v8, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v3

    .line 274
    const-string v2, "getString(...)"

    .line 275
    .line 276
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 277
    .line 278
    .line 279
    const-string v2, "songs"

    .line 280
    .line 281
    const/4 v4, 0x0

    .line 282
    const/16 v5, 0xe0

    .line 283
    .line 284
    invoke-static/range {v0 .. v5}, Lb7/H;->f(Lb7/H;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;I)Lz3/w;

    .line 285
    .line 286
    .line 287
    move-result-object v0

    .line 288
    invoke-virtual {p3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 289
    .line 290
    .line 291
    const v0, 0x7f140861

    .line 292
    .line 293
    .line 294
    invoke-virtual {v8, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v3

    .line 298
    iget-object v9, v6, Lb7/B;->b:Lb7/H;

    .line 299
    .line 300
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 301
    .line 302
    .line 303
    const/4 v0, 0x0

    .line 304
    const-string v2, "recently_added"

    .line 305
    .line 306
    const/4 v4, 0x2

    .line 307
    const/4 v5, 0x2

    .line 308
    const/4 v6, 0x0

    .line 309
    const/4 v7, 0x0

    .line 310
    invoke-static/range {v0 .. v7}, Lb7/H;->e(Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lz3/w;

    .line 311
    .line 312
    .line 313
    move-result-object v0

    .line 314
    invoke-virtual {p3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 315
    .line 316
    .line 317
    if-nez p2, :cond_5

    .line 318
    .line 319
    const p2, 0x7f14080c

    .line 320
    .line 321
    .line 322
    invoke-virtual {v8, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v3

    .line 326
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 327
    .line 328
    .line 329
    const/4 v0, 0x0

    .line 330
    const-string v2, "playlists"

    .line 331
    .line 332
    const/4 v4, 0x1

    .line 333
    const/4 v5, 0x1

    .line 334
    const/4 v6, 0x0

    .line 335
    const/4 v7, 0x0

    .line 336
    invoke-static/range {v0 .. v7}, Lb7/H;->e(Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lz3/w;

    .line 337
    .line 338
    .line 339
    move-result-object p2

    .line 340
    invoke-virtual {p3, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    :cond_5
    if-nez p1, :cond_6

    .line 344
    .line 345
    const p1, 0x7f14020f

    .line 346
    .line 347
    .line 348
    invoke-virtual {v8, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v3

    .line 352
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 353
    .line 354
    .line 355
    const/4 v0, 0x0

    .line 356
    const-string v2, "artists"

    .line 357
    .line 358
    const/4 v4, 0x1

    .line 359
    const/4 v5, 0x1

    .line 360
    const/4 v6, 0x0

    .line 361
    const/4 v7, 0x0

    .line 362
    invoke-static/range {v0 .. v7}, Lb7/H;->e(Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lz3/w;

    .line 363
    .line 364
    .line 365
    move-result-object p1

    .line 366
    invoke-virtual {p3, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 367
    .line 368
    .line 369
    const p1, 0x7f14018d

    .line 370
    .line 371
    .line 372
    invoke-virtual {v8, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v3

    .line 376
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 377
    .line 378
    .line 379
    const-string v2, "albums"

    .line 380
    .line 381
    invoke-static/range {v0 .. v7}, Lb7/H;->e(Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lz3/w;

    .line 382
    .line 383
    .line 384
    move-result-object p1

    .line 385
    invoke-virtual {p3, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 386
    .line 387
    .line 388
    :cond_6
    if-nez p0, :cond_7

    .line 389
    .line 390
    const p0, 0x7f140487

    .line 391
    .line 392
    .line 393
    invoke-virtual {v8, p0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v3

    .line 397
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 398
    .line 399
    .line 400
    const/4 v0, 0x0

    .line 401
    const-string v2, "offline_content"

    .line 402
    .line 403
    const/4 v4, 0x1

    .line 404
    const/4 v5, 0x1

    .line 405
    const/4 v6, 0x0

    .line 406
    const/4 v7, 0x0

    .line 407
    invoke-static/range {v0 .. v7}, Lb7/H;->e(Landroid/os/Bundle;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;)Lz3/w;

    .line 408
    .line 409
    .line 410
    move-result-object p0

    .line 411
    invoke-virtual {p3, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 412
    .line 413
    .line 414
    :cond_7
    return-object p3

    .line 415
    :cond_8
    invoke-interface {p3, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 416
    .line 417
    .line 418
    move-result-object p2

    .line 419
    check-cast p2, Ljava/lang/String;

    .line 420
    .line 421
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 422
    .line 423
    .line 424
    move-result v3

    .line 425
    sparse-switch v3, :sswitch_data_0

    .line 426
    .line 427
    .line 428
    goto :goto_5

    .line 429
    :sswitch_0
    const-string p1, "recently_added"

    .line 430
    .line 431
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 432
    .line 433
    .line 434
    move-result p1

    .line 435
    if-nez p1, :cond_9

    .line 436
    .line 437
    goto :goto_5

    .line 438
    :cond_9
    const/4 p1, 0x7

    .line 439
    iput p1, v6, Lb7/t;->j:I

    .line 440
    .line 441
    invoke-virtual {p0, p3, v4, v6}, Lb7/B;->o(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary;Lgi/c;)Ljava/lang/Object;

    .line 442
    .line 443
    .line 444
    move-result-object p0

    .line 445
    if-ne p0, v0, :cond_a

    .line 446
    .line 447
    goto :goto_6

    .line 448
    :cond_a
    return-object p0

    .line 449
    :sswitch_1
    const-string v2, "artists"

    .line 450
    .line 451
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 452
    .line 453
    .line 454
    move-result p2

    .line 455
    if-nez p2, :cond_b

    .line 456
    .line 457
    goto :goto_5

    .line 458
    :cond_b
    add-int/lit8 v3, p1, 0x1

    .line 459
    .line 460
    const/4 p1, 0x5

    .line 461
    iput p1, v6, Lb7/t;->j:I

    .line 462
    .line 463
    const/4 v5, 0x0

    .line 464
    move-object v1, p0

    .line 465
    move-object v2, p3

    .line 466
    invoke-virtual/range {v1 .. v6}, Lb7/B;->m(Ljava/util/List;ILcom/apple/android/medialibrary/library/MediaLibrary;ZLgi/c;)Ljava/lang/Object;

    .line 467
    .line 468
    .line 469
    move-result-object p0

    .line 470
    if-ne p0, v0, :cond_c

    .line 471
    .line 472
    goto :goto_6

    .line 473
    :cond_c
    return-object p0

    .line 474
    :sswitch_2
    const-string p1, "albums"

    .line 475
    .line 476
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 477
    .line 478
    .line 479
    move-result p1

    .line 480
    if-nez p1, :cond_d

    .line 481
    .line 482
    goto :goto_5

    .line 483
    :cond_d
    const/4 p1, 0x6

    .line 484
    iput p1, v6, Lb7/t;->j:I

    .line 485
    .line 486
    invoke-virtual {p0, p3, v4, v2, v6}, Lb7/B;->l(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary;ZLgi/c;)Ljava/lang/Object;

    .line 487
    .line 488
    .line 489
    move-result-object p0

    .line 490
    if-ne p0, v0, :cond_e

    .line 491
    .line 492
    goto :goto_6

    .line 493
    :cond_e
    return-object p0

    .line 494
    :sswitch_3
    const-string p1, "playlists"

    .line 495
    .line 496
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 497
    .line 498
    .line 499
    move-result p1

    .line 500
    if-nez p1, :cond_f

    .line 501
    .line 502
    goto :goto_5

    .line 503
    :cond_f
    const/4 p1, 0x4

    .line 504
    iput p1, v6, Lb7/t;->j:I

    .line 505
    .line 506
    invoke-virtual {p0, p3, v4, v2, v6}, Lb7/B;->n(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary;ZLgi/c;)Ljava/lang/Object;

    .line 507
    .line 508
    .line 509
    move-result-object p0

    .line 510
    if-ne p0, v0, :cond_10

    .line 511
    .line 512
    goto :goto_6

    .line 513
    :cond_10
    return-object p0

    .line 514
    :sswitch_4
    const-string v2, "offline_content"

    .line 515
    .line 516
    invoke-virtual {p2, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 517
    .line 518
    .line 519
    move-result p2

    .line 520
    if-nez p2, :cond_11

    .line 521
    .line 522
    :goto_5
    new-instance p0, Ljava/util/ArrayList;

    .line 523
    .line 524
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 525
    .line 526
    .line 527
    return-object p0

    .line 528
    :cond_11
    add-int/2addr p1, v1

    .line 529
    const/16 p2, 0x8

    .line 530
    .line 531
    iput p2, v6, Lb7/t;->j:I

    .line 532
    .line 533
    invoke-virtual {p0, p3, p1, v4, v6}, Lb7/B;->i(Ljava/util/List;ILcom/apple/android/medialibrary/library/MediaLibrary;Lgi/c;)Ljava/lang/Object;

    .line 534
    .line 535
    .line 536
    move-result-object p0

    .line 537
    if-ne p0, v0, :cond_12

    .line 538
    .line 539
    :goto_6
    return-object v0

    .line 540
    :cond_12
    return-object p0

    .line 541
    :cond_13
    :goto_7
    new-instance p0, Ljava/util/ArrayList;

    .line 542
    .line 543
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 544
    .line 545
    .line 546
    return-object p0

    .line 547
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    :sswitch_data_0
    .sparse-switch
        -0x76b5a9e3 -> :sswitch_4
        -0x6f36471f -> :sswitch_3
        -0x5459b01c -> :sswitch_2
        -0x2ba6f5f4 -> :sswitch_1
        0x866ef29 -> :sswitch_0
    .end sparse-switch
.end method

.method public final l(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary;ZLgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p4, Lb7/u;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lb7/u;

    .line 7
    .line 8
    iget v1, v0, Lb7/u;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/u;->e:I

    .line 18
    .line 19
    :goto_0
    move-object v6, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lb7/u;

    .line 22
    .line 23
    invoke-direct {v0, p0, p4}, Lb7/u;-><init>(Lb7/B;Lgi/c;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p4, v6, Lb7/u;->c:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v1, v6, Lb7/u;->e:I

    .line 32
    .line 33
    const/4 v2, 0x2

    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v1, :cond_4

    .line 36
    .line 37
    if-eq v1, v3, :cond_2

    .line 38
    .line 39
    if-ne v1, v2, :cond_1

    .line 40
    .line 41
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-object p4

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    iget-object p0, v6, Lb7/u;->b:Lb7/B;

    .line 54
    .line 55
    iget-object p1, v6, Lb7/u;->a:Ljava/util/List;

    .line 56
    .line 57
    check-cast p1, Ljava/util/List;

    .line 58
    .line 59
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :cond_3
    move-object v1, p0

    .line 63
    move-object v5, p1

    .line 64
    goto :goto_2

    .line 65
    :cond_4
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    new-instance p4, LN6/a$b;

    .line 72
    .line 73
    invoke-direct {p4}, LN6/a$b;-><init>()V

    .line 74
    .line 75
    .line 76
    sget-object v1, LN6/a$a;->ALBUM:LN6/a$a;

    .line 77
    .line 78
    invoke-virtual {p4, v1}, LN6/a$b;->d(LN6/a$a;)V

    .line 79
    .line 80
    .line 81
    sget-object v1, LN6/a$a;->COMPILATION:LN6/a$a;

    .line 82
    .line 83
    invoke-virtual {p4, v1}, LN6/a$b;->b(LN6/a$a;)V

    .line 84
    .line 85
    .line 86
    sget-object v1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 87
    .line 88
    invoke-virtual {p4, v1}, LN6/a$b;->e(LN6/g$c;)V

    .line 89
    .line 90
    .line 91
    const/4 v1, 0x0

    .line 92
    iput-boolean v1, p4, LN6/a$b;->p:Z

    .line 93
    .line 94
    iput-boolean v3, p4, LN6/h$a;->f:Z

    .line 95
    .line 96
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->ALBUMS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 97
    .line 98
    invoke-static {v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySectionSortDescriptor(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    iput-object v1, p4, LN6/h$a;->a:LN6/l;

    .line 103
    .line 104
    new-instance v1, LN6/j;

    .line 105
    .line 106
    const/16 v4, 0x1f4

    .line 107
    .line 108
    invoke-direct {v1, v4}, LN6/j;-><init>(I)V

    .line 109
    .line 110
    .line 111
    iput-object v1, p4, LN6/h$a;->b:LN6/j;

    .line 112
    .line 113
    if-eqz p3, :cond_5

    .line 114
    .line 115
    sget-object p3, LN6/g$a;->Downloaded:LN6/g$a;

    .line 116
    .line 117
    iput-object p3, p4, LN6/h$a;->c:LN6/g$a;

    .line 118
    .line 119
    iput-object p3, p4, LN6/a$b;->o:LN6/g$a;

    .line 120
    .line 121
    :cond_5
    invoke-virtual {p4}, LN6/a$b;->a()LN6/g;

    .line 122
    .line 123
    .line 124
    move-result-object p3

    .line 125
    invoke-interface {p2, p3}, Lcom/apple/android/medialibrary/library/MediaLibrary;->v(LN6/g;)Lzh/m;

    .line 126
    .line 127
    .line 128
    move-result-object p2

    .line 129
    move-object p3, p1

    .line 130
    check-cast p3, Ljava/util/List;

    .line 131
    .line 132
    iput-object p3, v6, Lb7/u;->a:Ljava/util/List;

    .line 133
    .line 134
    iput-object p0, v6, Lb7/u;->b:Lb7/B;

    .line 135
    .line 136
    iput v3, v6, Lb7/u;->e:I

    .line 137
    .line 138
    invoke-static {p2, v6}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object p4

    .line 142
    if-ne p4, v0, :cond_3

    .line 143
    .line 144
    goto :goto_3

    .line 145
    :goto_2
    const-string p0, "toSuspendable(...)"

    .line 146
    .line 147
    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    check-cast p4, Lcom/apple/android/medialibrary/results/l;

    .line 151
    .line 152
    const/4 p0, 0x0

    .line 153
    iput-object p0, v6, Lb7/u;->a:Ljava/util/List;

    .line 154
    .line 155
    iput-object p0, v6, Lb7/u;->b:Lb7/B;

    .line 156
    .line 157
    iput v2, v6, Lb7/u;->e:I

    .line 158
    .line 159
    const/4 v3, 0x0

    .line 160
    const/4 v4, 0x1

    .line 161
    move-object v2, p4

    .line 162
    invoke-virtual/range {v1 .. v6}, Lb7/B;->d(Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;ILjava/util/List;Lgi/c;)Ljava/io/Serializable;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    if-ne p0, v0, :cond_6

    .line 167
    .line 168
    :goto_3
    return-object v0

    .line 169
    :cond_6
    return-object p0
.end method

.method public final m(Ljava/util/List;ILcom/apple/android/medialibrary/library/MediaLibrary;ZLgi/c;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p5, Lb7/v;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p5

    .line 6
    check-cast v0, Lb7/v;

    .line 7
    .line 8
    iget v1, v0, Lb7/v;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/v;->e:I

    .line 18
    .line 19
    :goto_0
    move-object p5, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lb7/v;

    .line 22
    .line 23
    invoke-direct {v0, p0, p5}, Lb7/v;-><init>(Lb7/B;Lgi/c;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object v0, p5, Lb7/v;->c:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v2, p5, Lb7/v;->e:I

    .line 32
    .line 33
    const/4 v3, 0x3

    .line 34
    const/4 v4, 0x2

    .line 35
    const/4 v5, 0x1

    .line 36
    if-eqz v2, :cond_5

    .line 37
    .line 38
    if-eq v2, v5, :cond_3

    .line 39
    .line 40
    if-eq v2, v4, :cond_2

    .line 41
    .line 42
    if-ne v2, v3, :cond_1

    .line 43
    .line 44
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    return-object v0

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    return-object v0

    .line 60
    :cond_3
    iget-object p0, p5, Lb7/v;->b:Lb7/B;

    .line 61
    .line 62
    iget-object p1, p5, Lb7/v;->a:Ljava/util/List;

    .line 63
    .line 64
    check-cast p1, Ljava/util/List;

    .line 65
    .line 66
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    :cond_4
    move-object p4, p1

    .line 70
    goto :goto_2

    .line 71
    :cond_5
    invoke-static {v0}, Lai/r;->b(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-lt p2, v0, :cond_8

    .line 82
    .line 83
    new-instance p2, LN6/b$a;

    .line 84
    .line 85
    invoke-direct {p2}, LN6/b$a;-><init>()V

    .line 86
    .line 87
    .line 88
    sget-object v0, Lcom/apple/android/music/library/model/LibrarySections;->ARTISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 89
    .line 90
    invoke-static {v0}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySectionSortDescriptor(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    iput-object v0, p2, LN6/h$a;->a:LN6/l;

    .line 95
    .line 96
    new-instance v0, LN6/j;

    .line 97
    .line 98
    const/16 v2, 0x1f4

    .line 99
    .line 100
    invoke-direct {v0, v2}, LN6/j;-><init>(I)V

    .line 101
    .line 102
    .line 103
    iput-object v0, p2, LN6/h$a;->b:LN6/j;

    .line 104
    .line 105
    if-eqz p4, :cond_6

    .line 106
    .line 107
    sget-object p4, LN6/g$a;->Downloaded:LN6/g$a;

    .line 108
    .line 109
    iput-object p4, p2, LN6/h$a;->c:LN6/g$a;

    .line 110
    .line 111
    :cond_6
    new-instance p4, LN6/b;

    .line 112
    .line 113
    invoke-direct {p4, p2}, LN6/b;-><init>(LN6/b$a;)V

    .line 114
    .line 115
    .line 116
    invoke-interface {p3, p4}, Lcom/apple/android/medialibrary/library/MediaLibrary;->h(LN6/g;)Lzh/m;

    .line 117
    .line 118
    .line 119
    move-result-object p2

    .line 120
    move-object p3, p1

    .line 121
    check-cast p3, Ljava/util/List;

    .line 122
    .line 123
    iput-object p3, p5, Lb7/v;->a:Ljava/util/List;

    .line 124
    .line 125
    iput-object p0, p5, Lb7/v;->b:Lb7/B;

    .line 126
    .line 127
    iput v5, p5, Lb7/v;->e:I

    .line 128
    .line 129
    invoke-static {p2, p5}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    if-ne v0, v1, :cond_4

    .line 134
    .line 135
    goto :goto_3

    .line 136
    :goto_2
    const-string p1, "toSuspendable(...)"

    .line 137
    .line 138
    invoke-static {v0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    move-object p1, v0

    .line 142
    check-cast p1, Lcom/apple/android/medialibrary/results/l;

    .line 143
    .line 144
    const/4 p2, 0x0

    .line 145
    iput-object p2, p5, Lb7/v;->a:Ljava/util/List;

    .line 146
    .line 147
    iput-object p2, p5, Lb7/v;->b:Lb7/B;

    .line 148
    .line 149
    iput v4, p5, Lb7/v;->e:I

    .line 150
    .line 151
    const/4 p3, 0x2

    .line 152
    invoke-virtual/range {p0 .. p5}, Lb7/B;->d(Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;ILjava/util/List;Lgi/c;)Ljava/io/Serializable;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    if-ne p0, v1, :cond_7

    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_7
    return-object p0

    .line 160
    :cond_8
    iput v3, p5, Lb7/v;->e:I

    .line 161
    .line 162
    invoke-virtual {p0, p1, p3, p5}, Lb7/B;->h(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary;Lgi/c;)Ljava/io/Serializable;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    if-ne p0, v1, :cond_9

    .line 167
    .line 168
    :goto_3
    return-object v1

    .line 169
    :cond_9
    return-object p0
.end method

.method public final n(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary;ZLgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p4, Lb7/w;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lb7/w;

    .line 7
    .line 8
    iget v1, v0, Lb7/w;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/w;->e:I

    .line 18
    .line 19
    :goto_0
    move-object v6, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lb7/w;

    .line 22
    .line 23
    invoke-direct {v0, p0, p4}, Lb7/w;-><init>(Lb7/B;Lgi/c;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p4, v6, Lb7/w;->c:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v1, v6, Lb7/w;->e:I

    .line 32
    .line 33
    const/4 v2, 0x2

    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v1, :cond_4

    .line 36
    .line 37
    if-eq v1, v3, :cond_2

    .line 38
    .line 39
    if-ne v1, v2, :cond_1

    .line 40
    .line 41
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-object p4

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    iget-object p0, v6, Lb7/w;->b:Lb7/B;

    .line 54
    .line 55
    iget-object p1, v6, Lb7/w;->a:Ljava/util/List;

    .line 56
    .line 57
    check-cast p1, Ljava/util/List;

    .line 58
    .line 59
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :cond_3
    move-object v1, p0

    .line 63
    move-object v5, p1

    .line 64
    goto :goto_2

    .line 65
    :cond_4
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    new-instance p4, LN6/i$a;

    .line 72
    .line 73
    invoke-direct {p4}, LN6/i$a;-><init>()V

    .line 74
    .line 75
    .line 76
    sget-object v1, Lcom/apple/android/music/library/model/LibrarySections;->PLAYLISTS:Lcom/apple/android/music/library/model/LibrarySections;

    .line 77
    .line 78
    invoke-static {v1}, Lcom/apple/android/music/library/model/LibraryQueryHelper;->getLibrarySectionSortDescriptor(Lcom/apple/android/music/library/model/LibrarySections;)LN6/l;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    iput-object v1, p4, LN6/h$a;->a:LN6/l;

    .line 83
    .line 84
    new-instance v1, LN6/j;

    .line 85
    .line 86
    const/16 v4, 0x1f4

    .line 87
    .line 88
    invoke-direct {v1, v4}, LN6/j;-><init>(I)V

    .line 89
    .line 90
    .line 91
    iput-object v1, p4, LN6/h$a;->b:LN6/j;

    .line 92
    .line 93
    if-eqz p3, :cond_5

    .line 94
    .line 95
    sget-object p3, LN6/g$a;->Downloaded:LN6/g$a;

    .line 96
    .line 97
    iput-object p3, p4, LN6/h$a;->c:LN6/g$a;

    .line 98
    .line 99
    :cond_5
    invoke-virtual {p4}, LN6/i$a;->a()LN6/g;

    .line 100
    .line 101
    .line 102
    move-result-object p3

    .line 103
    invoke-interface {p2, p3}, Lcom/apple/android/medialibrary/library/MediaLibrary;->R(LN6/g;)Lzh/m;

    .line 104
    .line 105
    .line 106
    move-result-object p2

    .line 107
    move-object p3, p1

    .line 108
    check-cast p3, Ljava/util/List;

    .line 109
    .line 110
    iput-object p3, v6, Lb7/w;->a:Ljava/util/List;

    .line 111
    .line 112
    iput-object p0, v6, Lb7/w;->b:Lb7/B;

    .line 113
    .line 114
    iput v3, v6, Lb7/w;->e:I

    .line 115
    .line 116
    invoke-static {p2, v6}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p4

    .line 120
    if-ne p4, v0, :cond_3

    .line 121
    .line 122
    goto :goto_3

    .line 123
    :goto_2
    const-string p0, "toSuspendable(...)"

    .line 124
    .line 125
    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    check-cast p4, Lcom/apple/android/medialibrary/results/l;

    .line 129
    .line 130
    const/4 p0, 0x0

    .line 131
    iput-object p0, v6, Lb7/w;->a:Ljava/util/List;

    .line 132
    .line 133
    iput-object p0, v6, Lb7/w;->b:Lb7/B;

    .line 134
    .line 135
    iput v2, v6, Lb7/w;->e:I

    .line 136
    .line 137
    const/4 v3, 0x0

    .line 138
    const/4 v4, 0x1

    .line 139
    move-object v2, p4

    .line 140
    invoke-virtual/range {v1 .. v6}, Lb7/B;->d(Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;ILjava/util/List;Lgi/c;)Ljava/io/Serializable;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    if-ne p0, v0, :cond_6

    .line 145
    .line 146
    :goto_3
    return-object v0

    .line 147
    :cond_6
    return-object p0
.end method

.method public final o(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary;Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    instance-of v0, p3, Lb7/x;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Lb7/x;

    .line 7
    .line 8
    iget v1, v0, Lb7/x;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/x;->f:I

    .line 18
    .line 19
    :goto_0
    move-object v6, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lb7/x;

    .line 22
    .line 23
    invoke-direct {v0, p0, p3}, Lb7/x;-><init>(Lb7/B;Lgi/c;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p3, v6, Lb7/x;->d:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v1, v6, Lb7/x;->f:I

    .line 32
    .line 33
    const/4 v2, 0x2

    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v1, :cond_3

    .line 36
    .line 37
    if-eq v1, v3, :cond_2

    .line 38
    .line 39
    if-ne v1, v2, :cond_1

    .line 40
    .line 41
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-object p3

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    iget-object p0, v6, Lb7/x;->c:Lb7/B;

    .line 54
    .line 55
    iget-object p1, v6, Lb7/x;->b:Ljava/util/List;

    .line 56
    .line 57
    check-cast p1, Ljava/util/List;

    .line 58
    .line 59
    iget-object p2, v6, Lb7/x;->a:Lb7/B;

    .line 60
    .line 61
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    move-object v1, p0

    .line 65
    move-object p0, p2

    .line 66
    :goto_2
    move-object v5, p1

    .line 67
    goto :goto_3

    .line 68
    :cond_3
    invoke-static {p3}, Lai/r;->b(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    iput-object p0, v6, Lb7/x;->a:Lb7/B;

    .line 75
    .line 76
    move-object p3, p1

    .line 77
    check-cast p3, Ljava/util/List;

    .line 78
    .line 79
    iput-object p3, v6, Lb7/x;->b:Ljava/util/List;

    .line 80
    .line 81
    iput-object p0, v6, Lb7/x;->c:Lb7/B;

    .line 82
    .line 83
    iput v3, v6, Lb7/x;->f:I

    .line 84
    .line 85
    const/16 p3, 0xc

    .line 86
    .line 87
    invoke-virtual {p0, p2, p3, v6}, Lb7/B;->f(Lcom/apple/android/medialibrary/library/MediaLibrary;ILgi/c;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p3

    .line 91
    if-ne p3, v0, :cond_4

    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_4
    move-object v1, p0

    .line 95
    goto :goto_2

    .line 96
    :goto_3
    check-cast p3, Lcom/apple/android/medialibrary/results/l;

    .line 97
    .line 98
    iget-object p0, p0, Lb7/B;->a:Lcom/apple/android/music/player/MediaPlaybackService;

    .line 99
    .line 100
    const p1, 0x7f140861

    .line 101
    .line 102
    .line 103
    invoke-virtual {p0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v3

    .line 107
    const/4 p0, 0x0

    .line 108
    iput-object p0, v6, Lb7/x;->a:Lb7/B;

    .line 109
    .line 110
    iput-object p0, v6, Lb7/x;->b:Ljava/util/List;

    .line 111
    .line 112
    iput-object p0, v6, Lb7/x;->c:Lb7/B;

    .line 113
    .line 114
    iput v2, v6, Lb7/x;->f:I

    .line 115
    .line 116
    const/4 v4, 0x2

    .line 117
    move-object v2, p3

    .line 118
    invoke-virtual/range {v1 .. v6}, Lb7/B;->d(Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;ILjava/util/List;Lgi/c;)Ljava/io/Serializable;

    .line 119
    .line 120
    .line 121
    move-result-object p0

    .line 122
    if-ne p0, v0, :cond_5

    .line 123
    .line 124
    :goto_4
    return-object v0

    .line 125
    :cond_5
    return-object p0
.end method

.method public final p(Ljava/util/List;Lcom/apple/android/medialibrary/library/MediaLibrary;ZLgi/c;)Ljava/lang/Object;
    .locals 8

    .line 1
    instance-of v0, p4, Lb7/y;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lb7/y;

    .line 7
    .line 8
    iget v1, v0, Lb7/y;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/y;->e:I

    .line 18
    .line 19
    :goto_0
    move-object v6, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lb7/y;

    .line 22
    .line 23
    invoke-direct {v0, p0, p4}, Lb7/y;-><init>(Lb7/B;Lgi/c;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p4, v6, Lb7/y;->c:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v1, v6, Lb7/y;->e:I

    .line 32
    .line 33
    const/4 v2, 0x2

    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v1, :cond_4

    .line 36
    .line 37
    if-eq v1, v3, :cond_2

    .line 38
    .line 39
    if-ne v1, v2, :cond_1

    .line 40
    .line 41
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-object p4

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    iget-object p0, v6, Lb7/y;->b:Lb7/B;

    .line 54
    .line 55
    iget-object p1, v6, Lb7/y;->a:Ljava/util/List;

    .line 56
    .line 57
    check-cast p1, Ljava/util/List;

    .line 58
    .line 59
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :cond_3
    move-object v1, p0

    .line 63
    move-object v5, p1

    .line 64
    goto :goto_2

    .line 65
    :cond_4
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    new-instance p4, LN6/f$a;

    .line 72
    .line 73
    invoke-direct {p4}, LN6/f$a;-><init>()V

    .line 74
    .line 75
    .line 76
    new-instance v1, LN6/d;

    .line 77
    .line 78
    invoke-direct {v1}, LN6/d;-><init>()V

    .line 79
    .line 80
    .line 81
    invoke-static {}, Lja/U;->c()Z

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    xor-int/2addr v4, v3

    .line 86
    iget-object v5, v1, LN6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;

    .line 87
    .line 88
    invoke-virtual {v5, v4}, Lcom/apple/android/medialibrary/javanative/medialibrary/query/params/ContentRestrictionsNative;->setRestrictExplicitLyrics(Z)V

    .line 89
    .line 90
    .line 91
    sget-object v4, LN6/l$a;->BY_PLAYBACK_INFO:LN6/l$a;

    .line 92
    .line 93
    sget-object v5, LN6/l$b;->DESCENDING_ORDER:LN6/l$b;

    .line 94
    .line 95
    new-instance v7, LN6/l;

    .line 96
    .line 97
    invoke-direct {v7, v4, v5}, LN6/l;-><init>(LN6/l$a;LN6/l$b;)V

    .line 98
    .line 99
    .line 100
    iput-object v7, p4, LN6/h$a;->a:LN6/l;

    .line 101
    .line 102
    new-instance v4, LN6/j;

    .line 103
    .line 104
    const/16 v5, 0x1f4

    .line 105
    .line 106
    invoke-direct {v4, v5}, LN6/j;-><init>(I)V

    .line 107
    .line 108
    .line 109
    iput-object v4, p4, LN6/h$a;->b:LN6/j;

    .line 110
    .line 111
    iput-object v1, p4, LN6/h$a;->e:LN6/d;

    .line 112
    .line 113
    sget-object v1, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 114
    .line 115
    invoke-virtual {p4, v1}, LN6/f$a;->c(LN6/g$c;)V

    .line 116
    .line 117
    .line 118
    iput-boolean v3, p4, LN6/h$a;->f:Z

    .line 119
    .line 120
    iput-boolean v3, p4, LN6/f$a;->n:Z

    .line 121
    .line 122
    sget-object v1, LN6/g$a;->None:LN6/g$a;

    .line 123
    .line 124
    iput-object v1, p4, LN6/h$a;->c:LN6/g$a;

    .line 125
    .line 126
    if-eqz p3, :cond_5

    .line 127
    .line 128
    sget-object p3, LN6/g$a;->Downloaded:LN6/g$a;

    .line 129
    .line 130
    iput-object p3, p4, LN6/h$a;->c:LN6/g$a;

    .line 131
    .line 132
    :cond_5
    new-instance p3, LN6/f;

    .line 133
    .line 134
    invoke-direct {p3, p4}, LN6/f;-><init>(LN6/f$a;)V

    .line 135
    .line 136
    .line 137
    invoke-interface {p2, p3}, Lcom/apple/android/medialibrary/library/MediaLibrary;->g(LN6/g;)Lzh/m;

    .line 138
    .line 139
    .line 140
    move-result-object p2

    .line 141
    move-object p3, p1

    .line 142
    check-cast p3, Ljava/util/List;

    .line 143
    .line 144
    iput-object p3, v6, Lb7/y;->a:Ljava/util/List;

    .line 145
    .line 146
    iput-object p0, v6, Lb7/y;->b:Lb7/B;

    .line 147
    .line 148
    iput v3, v6, Lb7/y;->e:I

    .line 149
    .line 150
    invoke-static {p2, v6}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object p4

    .line 154
    if-ne p4, v0, :cond_3

    .line 155
    .line 156
    goto :goto_3

    .line 157
    :goto_2
    const-string p0, "toSuspendable(...)"

    .line 158
    .line 159
    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    check-cast p4, Lcom/apple/android/medialibrary/results/l;

    .line 163
    .line 164
    const/4 p0, 0x0

    .line 165
    iput-object p0, v6, Lb7/y;->a:Ljava/util/List;

    .line 166
    .line 167
    iput-object p0, v6, Lb7/y;->b:Lb7/B;

    .line 168
    .line 169
    iput v2, v6, Lb7/y;->e:I

    .line 170
    .line 171
    const/4 v3, 0x0

    .line 172
    const/4 v4, 0x1

    .line 173
    move-object v2, p4

    .line 174
    invoke-virtual/range {v1 .. v6}, Lb7/B;->d(Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;ILjava/util/List;Lgi/c;)Ljava/io/Serializable;

    .line 175
    .line 176
    .line 177
    move-result-object p0

    .line 178
    if-ne p0, v0, :cond_6

    .line 179
    .line 180
    :goto_3
    return-object v0

    .line 181
    :cond_6
    return-object p0
.end method

.method public final q(Ljava/util/List;Lgi/c;)Ljava/lang/Object;
    .locals 9

    .line 1
    instance-of v0, p2, Lb7/z;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lb7/z;

    .line 7
    .line 8
    iget v1, v0, Lb7/z;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lb7/z;->e:I

    .line 18
    .line 19
    :goto_0
    move-object v6, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lb7/z;

    .line 22
    .line 23
    invoke-direct {v0, p0, p2}, Lb7/z;-><init>(Lb7/B;Lgi/c;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p2, v6, Lb7/z;->c:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v1, v6, Lb7/z;->e:I

    .line 32
    .line 33
    const/4 v2, 0x2

    .line 34
    const/4 v3, 0x1

    .line 35
    if-eqz v1, :cond_4

    .line 36
    .line 37
    if-eq v1, v3, :cond_2

    .line 38
    .line 39
    if-ne v1, v2, :cond_1

    .line 40
    .line 41
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-object p2

    .line 45
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    .line 47
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    .line 49
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    throw p0

    .line 53
    :cond_2
    iget-object p0, v6, Lb7/z;->b:Lb7/B;

    .line 54
    .line 55
    iget-object p1, v6, Lb7/z;->a:Ljava/util/List;

    .line 56
    .line 57
    check-cast p1, Ljava/util/List;

    .line 58
    .line 59
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :cond_3
    move-object v1, p0

    .line 63
    move-object v5, p1

    .line 64
    goto/16 :goto_3

    .line 65
    .line 66
    :cond_4
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    if-nez p2, :cond_5

    .line 74
    .line 75
    new-instance p0, Ljava/util/ArrayList;

    .line 76
    .line 77
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 78
    .line 79
    .line 80
    return-object p0

    .line 81
    :cond_5
    invoke-static {p1}, Lbi/v;->l0(Ljava/util/List;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    check-cast v1, Ljava/lang/CharSequence;

    .line 86
    .line 87
    new-instance v4, LGj/n;

    .line 88
    .line 89
    const-string v5, "-"

    .line 90
    .line 91
    invoke-direct {v4, v5}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v4, v2, v1}, LGj/n;->h(ILjava/lang/CharSequence;)Ljava/util/List;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    check-cast v1, Ljava/util/Collection;

    .line 99
    .line 100
    const/4 v4, 0x0

    .line 101
    new-array v5, v4, [Ljava/lang/String;

    .line 102
    .line 103
    invoke-interface {v1, v5}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    check-cast v1, [Ljava/lang/String;

    .line 108
    .line 109
    aget-object v4, v1, v4

    .line 110
    .line 111
    aget-object v1, v1, v3

    .line 112
    .line 113
    new-instance v5, LN6/i$a;

    .line 114
    .line 115
    invoke-direct {v5}, LN6/i$a;-><init>()V

    .line 116
    .line 117
    .line 118
    const-string v7, "non_catalog_library_playlists"

    .line 119
    .line 120
    invoke-static {v4, v7}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v7

    .line 124
    if-eqz v7, :cond_6

    .line 125
    .line 126
    sget-object v7, Lb7/b;->g:Ljava/util/LinkedHashMap;

    .line 127
    .line 128
    invoke-static {v1, v4}, Lb7/b$a;->b(Ljava/lang/String;Ljava/lang/String;)LM6/d;

    .line 129
    .line 130
    .line 131
    move-result-object v1

    .line 132
    invoke-virtual {v5}, LN6/i$a;->a()LN6/g;

    .line 133
    .line 134
    .line 135
    move-result-object v4

    .line 136
    move-object v7, p2

    .line 137
    check-cast v7, Lcom/apple/android/medialibrary/library/a;

    .line 138
    .line 139
    invoke-virtual {v7, v1, v4}, Lcom/apple/android/medialibrary/library/a;->C(LM6/d;LN6/g;)Lzh/m;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    sget-object v4, Lb7/A;->a:Lb7/A;

    .line 144
    .line 145
    invoke-virtual {v1, v4}, Lzh/m;->h(LDh/g;)LMh/l;

    .line 146
    .line 147
    .line 148
    move-result-object v1

    .line 149
    invoke-virtual {v1}, Lzh/m;->d()Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v1

    .line 153
    const-string v4, "null cannot be cast to non-null type kotlin.Long"

    .line 154
    .line 155
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    check-cast v1, Ljava/lang/Long;

    .line 159
    .line 160
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 161
    .line 162
    .line 163
    move-result-wide v7

    .line 164
    iput-wide v7, v5, LN6/i$a;->m:J

    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_6
    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    .line 168
    .line 169
    .line 170
    move-result-wide v7

    .line 171
    iput-wide v7, v5, LN6/i$a;->m:J

    .line 172
    .line 173
    :goto_2
    invoke-virtual {v5}, LN6/i$a;->a()LN6/g;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    check-cast p2, Lcom/apple/android/medialibrary/library/a;

    .line 178
    .line 179
    invoke-virtual {p2, v1}, Lcom/apple/android/medialibrary/library/a;->R(LN6/g;)Lzh/m;

    .line 180
    .line 181
    .line 182
    move-result-object p2

    .line 183
    move-object v1, p1

    .line 184
    check-cast v1, Ljava/util/List;

    .line 185
    .line 186
    iput-object v1, v6, Lb7/z;->a:Ljava/util/List;

    .line 187
    .line 188
    iput-object p0, v6, Lb7/z;->b:Lb7/B;

    .line 189
    .line 190
    iput v3, v6, Lb7/z;->e:I

    .line 191
    .line 192
    invoke-static {p2, v6}, Lcom/apple/android/music/utils/P0;->a(Lzh/m;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object p2

    .line 196
    if-ne p2, v0, :cond_3

    .line 197
    .line 198
    goto :goto_4

    .line 199
    :goto_3
    const-string p0, "toSuspendable(...)"

    .line 200
    .line 201
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    check-cast p2, Lcom/apple/android/medialibrary/results/l;

    .line 205
    .line 206
    const/4 p0, 0x0

    .line 207
    iput-object p0, v6, Lb7/z;->a:Ljava/util/List;

    .line 208
    .line 209
    iput-object p0, v6, Lb7/z;->b:Lb7/B;

    .line 210
    .line 211
    iput v2, v6, Lb7/z;->e:I

    .line 212
    .line 213
    const/4 v3, 0x0

    .line 214
    const/4 v4, 0x1

    .line 215
    move-object v2, p2

    .line 216
    invoke-virtual/range {v1 .. v6}, Lb7/B;->d(Lcom/apple/android/medialibrary/results/l;Ljava/lang/String;ILjava/util/List;Lgi/c;)Ljava/io/Serializable;

    .line 217
    .line 218
    .line 219
    move-result-object p0

    .line 220
    if-ne p0, v0, :cond_7

    .line 221
    .line 222
    :goto_4
    return-object v0

    .line 223
    :cond_7
    return-object p0
.end method
