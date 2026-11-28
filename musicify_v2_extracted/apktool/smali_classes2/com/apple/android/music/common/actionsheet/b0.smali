.class public final synthetic Lcom/apple/android/music/common/actionsheet/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroidx/fragment/app/o;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/o;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/common/actionsheet/b0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/b0;->b:Landroidx/fragment/app/o;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onChanged(Ljava/lang/Object;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/common/actionsheet/b0;->b:Landroidx/fragment/app/o;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/common/actionsheet/b0;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    sget p0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->p0:I

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getPersistentId()Ljava/lang/Long;

    .line 15
    .line 16
    .line 17
    :cond_0
    if-eqz p1, :cond_1

    .line 18
    .line 19
    check-cast v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;

    .line 20
    .line 21
    iget-object p0, v0, Lcom/apple/android/music/search/fragments/viewpager/Search2ResultsPageFragment;->i0:Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;

    .line 22
    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/fragments/viewpager/SearchResultsEpoxyController;->onPersistentIdUpdated(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void

    .line 29
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/common/T0;

    .line 30
    .line 31
    sget-object p0, Lcom/apple/android/music/radio2/w;->U:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 32
    .line 33
    const-string p0, "badgingResult"

    .line 34
    .line 35
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->a:Lcom/apple/android/music/common/U0;

    .line 39
    .line 40
    if-nez p0, :cond_2

    .line 41
    .line 42
    const/4 v1, -0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    sget-object v1, Lcom/apple/android/music/radio2/w$a;->a:[I

    .line 45
    .line 46
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    aget v1, v1, v2

    .line 51
    .line 52
    :goto_0
    const/4 v2, 0x1

    .line 53
    if-ne v1, v2, :cond_5

    .line 54
    .line 55
    move-object v4, v0

    .line 56
    check-cast v4, Lcom/apple/android/music/radio2/w;

    .line 57
    .line 58
    invoke-virtual {v4}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getRadioGroupingsLiveResult()Landroidx/lifecycle/H;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 71
    .line 72
    if-eqz p0, :cond_6

    .line 73
    .line 74
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 75
    .line 76
    move-object v5, p0

    .line 77
    check-cast v5, Ljava/util/List;

    .line 78
    .line 79
    invoke-virtual {v4}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getRadioRecentsLiveResult()Landroidx/lifecycle/H;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object p0

    .line 91
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 92
    .line 93
    const/4 v0, 0x0

    .line 94
    if-eqz p0, :cond_3

    .line 95
    .line 96
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 97
    .line 98
    check-cast p0, [Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 99
    .line 100
    move-object v6, p0

    .line 101
    goto :goto_1

    .line 102
    :cond_3
    move-object v6, v0

    .line 103
    :goto_1
    iget-object p0, p1, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 104
    .line 105
    move-object v7, p0

    .line 106
    check-cast v7, Ljava/util/Map;

    .line 107
    .line 108
    invoke-virtual {v4}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getBannerLiveResult()Landroidx/lifecycle/H;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    invoke-virtual {p0}, Landroidx/lifecycle/H;->getValue()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    check-cast p0, Lcom/apple/android/music/common/T0;

    .line 121
    .line 122
    if-eqz p0, :cond_4

    .line 123
    .line 124
    iget-object p0, p0, Lcom/apple/android/music/common/T0;->c:Ljava/lang/Object;

    .line 125
    .line 126
    move-object v0, p0

    .line 127
    check-cast v0, LR7/a;

    .line 128
    .line 129
    :cond_4
    move-object v8, v0

    .line 130
    new-instance v3, LCk/g;

    .line 131
    .line 132
    invoke-direct/range {v3 .. v8}, LCk/g;-><init>(Lcom/apple/android/music/radio2/w;Ljava/util/List;[Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/util/Map;LR7/a;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {v4, v3}, Lcom/apple/android/music/common/fragment/TopNavigationEpoxyFragment;->t1(Loi/a;)V

    .line 136
    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_5
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    :cond_6
    :goto_2
    return-void

    .line 143
    :pswitch_1
    check-cast p1, Ljava/util/List;

    .line 144
    .line 145
    sget p0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->W:I

    .line 146
    .line 147
    const-string p0, "headerSectionsList"

    .line 148
    .line 149
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 150
    .line 151
    .line 152
    check-cast v0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;

    .line 153
    .line 154
    const/4 p0, 0x0

    .line 155
    invoke-virtual {v0, p0}, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->showLoader(Z)V

    .line 156
    .line 157
    .line 158
    iget-object p0, v0, Lcom/apple/android/music/library2/LibraryTabbedContentFragment;->g:Lcom/apple/android/music/library2/H;

    .line 159
    .line 160
    if-eqz p0, :cond_7

    .line 161
    .line 162
    iget-object v0, p0, Lcom/apple/android/music/library2/H;->l:Ljava/util/List;

    .line 163
    .line 164
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    if-nez v0, :cond_7

    .line 169
    .line 170
    iget-object v0, p0, Lcom/apple/android/music/library2/H;->l:Ljava/util/List;

    .line 171
    .line 172
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    iput-object p1, p0, Lcom/apple/android/music/library2/H;->l:Ljava/util/List;

    .line 179
    .line 180
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 181
    .line 182
    .line 183
    :cond_7
    return-void

    .line 184
    :pswitch_2
    check-cast p1, Ljava/lang/Integer;

    .line 185
    .line 186
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 187
    .line 188
    .line 189
    move-result p0

    .line 190
    sget-object p1, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->Companion:Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel$a;

    .line 191
    .line 192
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 193
    .line 194
    .line 195
    invoke-static {}, Lcom/apple/android/music/common/actionsheet/SleepTimerViewModel;->access$getCLOSE_DIALOG$cp()I

    .line 196
    .line 197
    .line 198
    move-result p1

    .line 199
    if-ne p0, p1, :cond_8

    .line 200
    .line 201
    check-cast v0, Lcom/apple/android/music/common/actionsheet/d0;

    .line 202
    .line 203
    invoke-static {v0}, Lcom/apple/android/music/utils/ExtensionsKt;->w(Landroidx/fragment/app/DialogFragment;)V

    .line 204
    .line 205
    .line 206
    :cond_8
    return-void

    .line 207
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
