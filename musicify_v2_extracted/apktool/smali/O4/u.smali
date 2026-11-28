.class public final synthetic LO4/u;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LO4/u;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LO4/u;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    iget-object v2, p0, LO4/u;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LO4/u;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v2, LU/L;

    .line 11
    .line 12
    invoke-virtual {v2}, LU/L;->j()LU/w;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-interface {p0}, LU/w;->k()I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :pswitch_0
    sget p0, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->c:I

    .line 26
    .line 27
    check-cast v2, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;

    .line 28
    .line 29
    invoke-virtual {v2}, LYb/f;->dismissAlertDialog()V

    .line 30
    .line 31
    .line 32
    iget-object p0, v2, Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;->b:Landroidx/lifecycle/d0;

    .line 33
    .line 34
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;

    .line 39
    .line 40
    invoke-virtual {p0}, Lcom/apple/android/music/replayinapp/ReplayShareViewModel;->cancelDownloading()V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0

    .line 46
    :pswitch_1
    check-cast v2, Lp0/p0;

    .line 47
    .line 48
    iget-boolean p0, v2, Lp0/p0;->C:Z

    .line 49
    .line 50
    xor-int/2addr p0, v1

    .line 51
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0

    .line 56
    :pswitch_2
    check-cast v2, Lla/v0;

    .line 57
    .line 58
    iget-object p0, v2, Lla/v0;->i:Loi/a;

    .line 59
    .line 60
    if-eqz p0, :cond_0

    .line 61
    .line 62
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 66
    .line 67
    return-object p0

    .line 68
    :pswitch_3
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 69
    .line 70
    move-object p0, v2

    .line 71
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->DISMISS:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 72
    .line 73
    const/4 v8, 0x0

    .line 74
    const/4 v9, 0x0

    .line 75
    move-object v0, p0

    .line 76
    check-cast v0, LN8/q;

    .line 77
    .line 78
    const-string v3, "Close"

    .line 79
    .line 80
    const/4 v4, 0x0

    .line 81
    const/4 v5, 0x0

    .line 82
    const/4 v6, 0x0

    .line 83
    const/4 v7, 0x0

    .line 84
    const/16 v10, 0x3f0

    .line 85
    .line 86
    invoke-static/range {v0 .. v10}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 87
    .line 88
    .line 89
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 90
    .line 91
    return-object p0

    .line 92
    :pswitch_4
    move-object p0, v2

    .line 93
    new-instance v0, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$b;

    .line 94
    .line 95
    move-object v2, p0

    .line 96
    check-cast v2, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;

    .line 97
    .line 98
    iget-object p0, v2, Lcom/apple/android/music/concerts/ArtistConcertRoomFragment;->c:Ljava/lang/String;

    .line 99
    .line 100
    invoke-direct {v0, p0}, Lcom/apple/android/music/concerts/ArtistConcertRoomViewModel$b;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    return-object v0

    .line 104
    :pswitch_5
    move-object p0, v2

    .line 105
    move-object v2, p0

    .line 106
    check-cast v2, Ljava/lang/String;

    .line 107
    .line 108
    invoke-static {v2}, Lcom/apple/android/music/social/viewmodel/SocialProfileRoomViewModel;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    return-object p0

    .line 113
    :pswitch_6
    move-object p0, v2

    .line 114
    sget v2, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->g:I

    .line 115
    .line 116
    move-object v2, p0

    .line 117
    check-cast v2, Lcom/apple/android/music/social/fragments/SocialProfileFragment;

    .line 118
    .line 119
    invoke-static {v2, v0, v1, v0}, LYb/f;->dismissModalBottomSheet$default(LYb/f;Loi/a;ILjava/lang/Object;)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v2}, Lcom/apple/android/music/social/fragments/SocialProfileFragment;->u1()V

    .line 123
    .line 124
    .line 125
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 126
    .line 127
    return-object p0

    .line 128
    :pswitch_7
    move-object p0, v2

    .line 129
    move-object v2, p0

    .line 130
    check-cast v2, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 131
    .line 132
    invoke-static {v2}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->s1(Lcom/apple/android/music/library2/LibraryTabbedContentFragment;)Z

    .line 133
    .line 134
    .line 135
    move-result p0

    .line 136
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 137
    .line 138
    .line 139
    move-result-object p0

    .line 140
    return-object p0

    .line 141
    :pswitch_8
    move-object p0, v2

    .line 142
    move-object v2, p0

    .line 143
    check-cast v2, Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl;

    .line 144
    .line 145
    invoke-static {v2}, Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl;->e(Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl;)Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao_Impl;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    return-object p0

    .line 150
    :pswitch_9
    move-object p0, v2

    .line 151
    move-object v2, p0

    .line 152
    check-cast v2, Lcom/apple/android/music/common/fragment/MusicContentFragment;

    .line 153
    .line 154
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getActivity()Landroidx/fragment/app/t;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    instance-of v1, p0, Lcom/apple/android/music/common/MainActivity;

    .line 159
    .line 160
    if-eqz v1, :cond_1

    .line 161
    .line 162
    move-object v0, p0

    .line 163
    check-cast v0, Lcom/apple/android/music/common/MainActivity;

    .line 164
    .line 165
    :cond_1
    if-eqz v0, :cond_2

    .line 166
    .line 167
    invoke-virtual {v0}, Lcom/apple/android/music/common/MainActivity;->f1()Landroidx/drawerlayout/widget/DrawerLayout;

    .line 168
    .line 169
    .line 170
    move-result-object p0

    .line 171
    if-eqz p0, :cond_2

    .line 172
    .line 173
    invoke-virtual {p0}, Landroidx/drawerlayout/widget/DrawerLayout;->n()V

    .line 174
    .line 175
    .line 176
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 177
    .line 178
    return-object p0

    .line 179
    :pswitch_a
    move-object p0, v2

    .line 180
    move-object v2, p0

    .line 181
    check-cast v2, Lz0/t0;

    .line 182
    .line 183
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 184
    .line 185
    invoke-interface {v2, p0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 189
    .line 190
    return-object p0

    .line 191
    :pswitch_b
    move-object p0, v2

    .line 192
    move-object v2, p0

    .line 193
    check-cast v2, LO4/w;

    .line 194
    .line 195
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 196
    .line 197
    .line 198
    new-instance p0, LO4/K;

    .line 199
    .line 200
    iget-object v0, v2, LO4/w;->b:LR4/m;

    .line 201
    .line 202
    iget-object v0, v0, LR4/m;->s:LO4/T;

    .line 203
    .line 204
    iget-object v1, v2, LO4/w;->a:Landroid/content/Context;

    .line 205
    .line 206
    invoke-direct {p0, v1, v0}, LO4/K;-><init>(Landroid/content/Context;LO4/T;)V

    .line 207
    .line 208
    .line 209
    return-object p0

    .line 210
    nop

    .line 211
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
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
