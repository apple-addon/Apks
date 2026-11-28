.class public final synthetic LU5/J;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LU5/J;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LU5/J;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LU5/J;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, LU5/J;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LU5/J;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LU5/J;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast p1, Lz0/S;

    .line 11
    .line 12
    sget p0, Lcom/apple/android/music/concerts/ConcertHubFragment;->d:I

    .line 13
    .line 14
    const-string p0, "$this$DisposableEffect"

    .line 15
    .line 16
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    check-cast v1, Lcom/apple/android/music/concerts/ConcertHubFragment;

    .line 20
    .line 21
    invoke-virtual {v1}, Lcom/apple/android/music/concerts/ConcertHubFragment;->t1()Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p0}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->getShowDateBottomSheetState()Lz0/t0;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Ljava/lang/Boolean;

    .line 34
    .line 35
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 36
    .line 37
    .line 38
    move-result p0

    .line 39
    if-nez p0, :cond_1

    .line 40
    .line 41
    check-cast v0, Lz0/t0;

    .line 42
    .line 43
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 48
    .line 49
    if-eqz p0, :cond_0

    .line 50
    .line 51
    array-length p0, p0

    .line 52
    if-nez p0, :cond_1

    .line 53
    .line 54
    :cond_0
    const/4 p0, 0x0

    .line 55
    invoke-static {v1, p0}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_1
    new-instance p0, Lkotlin/Pair;

    .line 60
    .line 61
    const-string p1, "pageDisplayType"

    .line 62
    .line 63
    const-string v0, "cardView"

    .line 64
    .line 65
    invoke-direct {p0, p1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-static {p0}, Lbi/G;->o(Lkotlin/Pair;)Ljava/util/Map;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-static {v1, p0}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 73
    .line 74
    .line 75
    :goto_0
    new-instance p0, Lcom/apple/android/music/concerts/ConcertHubFragment$b;

    .line 76
    .line 77
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 78
    .line 79
    .line 80
    return-object p0

    .line 81
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;

    .line 82
    .line 83
    const-string p0, "highlightProps"

    .line 84
    .line 85
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    iget v4, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->a:I

    .line 89
    .line 90
    iget v5, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->b:I

    .line 91
    .line 92
    move-object v2, v1

    .line 93
    check-cast v2, Lcom/apple/android/music/player/A;

    .line 94
    .line 95
    move-object v3, v0

    .line 96
    check-cast v3, Lcom/apple/android/music/player/A$a;

    .line 97
    .line 98
    iget v6, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->e:I

    .line 99
    .line 100
    iget-boolean v7, p1, Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel$e;->h:Z

    .line 101
    .line 102
    invoke-virtual/range {v2 .. v7}, Lcom/apple/android/music/player/A;->W(Lcom/apple/android/music/player/A$a;IIIZ)V

    .line 103
    .line 104
    .line 105
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 106
    .line 107
    return-object p0

    .line 108
    :pswitch_1
    check-cast p1, LY5/b$b$b;

    .line 109
    .line 110
    const-string p0, "error"

    .line 111
    .line 112
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    iget-object p0, p1, LY5/b$b$b;->b:Li6/e;

    .line 116
    .line 117
    iget-object p0, p0, Li6/e;->c:Ljava/lang/Throwable;

    .line 118
    .line 119
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    check-cast v0, Lz0/t0;

    .line 123
    .line 124
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    check-cast p0, Ljava/lang/String;

    .line 129
    .line 130
    sget-object p1, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 131
    .line 132
    check-cast v1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 133
    .line 134
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getTitle()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    sget-object p1, Lcom/apple/android/music/common/N;->INSTANCE:Lcom/apple/android/music/common/N;

    .line 138
    .line 139
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 140
    .line 141
    .line 142
    invoke-static {v1}, Lcom/apple/android/music/common/N;->t(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p1

    .line 146
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 147
    .line 148
    .line 149
    move-result p0

    .line 150
    if-nez p0, :cond_2

    .line 151
    .line 152
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 153
    .line 154
    .line 155
    move-result p0

    .line 156
    if-nez p0, :cond_2

    .line 157
    .line 158
    sget-object p0, Li7/j;->INSTANCE:Li7/j;

    .line 159
    .line 160
    invoke-virtual {p0, p1}, Li7/j;->v(Ljava/lang/String;)V

    .line 161
    .line 162
    .line 163
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 164
    .line 165
    return-object p0

    .line 166
    :pswitch_2
    check-cast p1, Ljava/lang/Boolean;

    .line 167
    .line 168
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 169
    .line 170
    .line 171
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 172
    .line 173
    check-cast v1, Lz0/t0;

    .line 174
    .line 175
    invoke-interface {v1, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    sget-object p0, Lq7/l;->NONE:Lq7/l;

    .line 179
    .line 180
    check-cast v0, Lz0/t0;

    .line 181
    .line 182
    invoke-interface {v0, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 186
    .line 187
    return-object p0

    .line 188
    :pswitch_3
    check-cast p1, Lo5/a;

    .line 189
    .line 190
    const-string p0, "_connection"

    .line 191
    .line 192
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 193
    .line 194
    .line 195
    check-cast v1, LU5/S;

    .line 196
    .line 197
    iget-object p0, v1, LU5/S;->b:LU5/S$a;

    .line 198
    .line 199
    check-cast v0, LU5/z;

    .line 200
    .line 201
    invoke-virtual {p0, p1, v0}, Landroidx/room/f;->insert(Lo5/a;Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 205
    .line 206
    return-object p0

    .line 207
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
