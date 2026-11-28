.class public final synthetic LBa/a0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LBa/a0;->a:I

    iput-object p1, p0, LBa/a0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lo1/H;LY0/e;)V
    .locals 0

    .line 2
    const/16 p2, 0xa

    iput p2, p0, LBa/a0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBa/a0;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    const/4 v0, 0x3

    .line 2
    iget-object v1, p0, LBa/a0;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LBa/a0;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, LX0/e;

    .line 10
    .line 11
    const-string p0, "$this$record"

    .line 12
    .line 13
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    check-cast v1, Lo1/H;

    .line 17
    .line 18
    invoke-static {v1}, Lg1/c;->h(Lo1/H;)V

    .line 19
    .line 20
    .line 21
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    .line 23
    return-object p0

    .line 24
    :pswitch_0
    check-cast v1, Lcom/apple/android/music/concerts/ConcertHubViewModel;

    .line 25
    .line 26
    check-cast p1, Landroid/location/Location;

    .line 27
    .line 28
    invoke-static {v1, p1}, Lcom/apple/android/music/concerts/ConcertHubViewModel;->d(Lcom/apple/android/music/concerts/ConcertHubViewModel;Landroid/location/Location;)Lkotlin/Unit;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :pswitch_1
    check-cast p1, Ljava/util/List;

    .line 34
    .line 35
    check-cast v1, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;

    .line 36
    .line 37
    iget-object p0, v1, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 38
    .line 39
    const/4 v2, 0x0

    .line 40
    const-string v3, "songViewBinding"

    .line 41
    .line 42
    if-eqz p0, :cond_3

    .line 43
    .line 44
    const/4 v4, 0x0

    .line 45
    if-eqz p1, :cond_0

    .line 46
    .line 47
    invoke-static {v4, p1}, Lbi/v;->e0(ILjava/util/List;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    check-cast v5, Ljava/lang/String;

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    move-object v5, v2

    .line 55
    :goto_0
    invoke-virtual {p0, v5}, Lq8/la;->t0(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    iget-object p0, v1, Lcom/apple/android/music/player/fragment/PlayerSongViewFragment;->b0:Lq8/la;

    .line 59
    .line 60
    if-eqz p0, :cond_2

    .line 61
    .line 62
    if-eqz p1, :cond_1

    .line 63
    .line 64
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    :cond_1
    invoke-static {v4, v0}, Ljava/lang/Math;->min(II)I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    invoke-virtual {p0, p1}, Lq8/la;->u0(I)V

    .line 73
    .line 74
    .line 75
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 76
    .line 77
    return-object p0

    .line 78
    :cond_2
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    throw v2

    .line 82
    :cond_3
    invoke-static {v3}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    throw v2

    .line 86
    :pswitch_2
    check-cast p1, Ljava/lang/Integer;

    .line 87
    .line 88
    check-cast v1, Landroidx/recyclerview/widget/RecyclerView;

    .line 89
    .line 90
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->S()V

    .line 91
    .line 92
    .line 93
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    .line 95
    return-object p0

    .line 96
    :pswitch_3
    check-cast p1, Ljava/lang/Integer;

    .line 97
    .line 98
    if-nez p1, :cond_4

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_4
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    const/16 p1, 0x8

    .line 106
    .line 107
    if-ne p0, p1, :cond_5

    .line 108
    .line 109
    check-cast v1, Landroidx/viewpager2/widget/ViewPager2;

    .line 110
    .line 111
    invoke-virtual {v1}, Landroidx/viewpager2/widget/ViewPager2;->getAdapter()Landroidx/recyclerview/widget/RecyclerView$f;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    if-eqz p0, :cond_5

    .line 116
    .line 117
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 118
    .line 119
    .line 120
    :cond_5
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 121
    .line 122
    return-object p0

    .line 123
    :pswitch_4
    check-cast p1, Lz0/S;

    .line 124
    .line 125
    const-string p0, "$this$DisposableEffect"

    .line 126
    .line 127
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    .line 129
    .line 130
    new-instance p0, Lcom/apple/android/music/collection/mediaapi/fragment/g1;

    .line 131
    .line 132
    check-cast v1, Lz0/r0;

    .line 133
    .line 134
    invoke-direct {p0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/g1;-><init>(Lz0/r0;)V

    .line 135
    .line 136
    .line 137
    return-object p0

    .line 138
    :pswitch_5
    check-cast p1, Ljava/lang/Integer;

    .line 139
    .line 140
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 141
    .line 142
    .line 143
    move-result p0

    .line 144
    sget-object p1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->g:Ljava/util/HashMap;

    .line 145
    .line 146
    check-cast v1, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;

    .line 147
    .line 148
    invoke-virtual {v1}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditCoverFragment;->x1()Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-virtual {p1, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/PlaylistEditViewModel;->setCoverSelected(I)V

    .line 153
    .line 154
    .line 155
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 156
    .line 157
    return-object p0

    .line 158
    :pswitch_6
    check-cast v1, Landroid/widget/CompoundButton;

    .line 159
    .line 160
    check-cast p1, Ljava/lang/Throwable;

    .line 161
    .line 162
    invoke-static {v1, p1}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->j(Landroid/widget/CompoundButton;Ljava/lang/Throwable;)Lkotlin/Unit;

    .line 163
    .line 164
    .line 165
    move-result-object p0

    .line 166
    return-object p0

    .line 167
    :pswitch_7
    check-cast p1, LE1/p;

    .line 168
    .line 169
    check-cast v1, Lb0/U0;

    .line 170
    .line 171
    iget-object p0, v1, Lb0/U0;->r:Lb0/Q0;

    .line 172
    .line 173
    iget p1, p1, LE1/p;->a:I

    .line 174
    .line 175
    invoke-virtual {p0, p1}, Lb0/Q0;->b(I)Z

    .line 176
    .line 177
    .line 178
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 179
    .line 180
    return-object p0

    .line 181
    :pswitch_8
    check-cast p1, Lw1/L;

    .line 182
    .line 183
    const-string p0, "$this$semantics"

    .line 184
    .line 185
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    invoke-static {p1, v0}, Lw1/H;->n(Lw1/L;I)V

    .line 189
    .line 190
    .line 191
    check-cast v1, Ljava/lang/String;

    .line 192
    .line 193
    invoke-static {v1, p1}, Lw1/H;->p(Ljava/lang/String;Lw1/L;)V

    .line 194
    .line 195
    .line 196
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 197
    .line 198
    return-object p0

    .line 199
    :pswitch_9
    check-cast p1, LV0/M;

    .line 200
    .line 201
    const-string p0, "$this$graphicsLayer"

    .line 202
    .line 203
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    check-cast v1, Lz0/D1;

    .line 207
    .line 208
    invoke-interface {v1}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object p0

    .line 212
    check-cast p0, Ljava/lang/Number;

    .line 213
    .line 214
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 215
    .line 216
    .line 217
    move-result p0

    .line 218
    invoke-interface {p1, p0}, LV0/M;->r(F)V

    .line 219
    .line 220
    .line 221
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 222
    .line 223
    return-object p0

    .line 224
    nop

    .line 225
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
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
.end method
