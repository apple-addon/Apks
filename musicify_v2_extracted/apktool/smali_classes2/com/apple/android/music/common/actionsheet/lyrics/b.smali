.class public final synthetic Lcom/apple/android/music/common/actionsheet/lyrics/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/b;->a:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;

    .line 2
    .line 3
    sget-object v0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->b0:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/b;->a:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;

    .line 6
    .line 7
    if-eqz p1, :cond_8

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;->get()Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_8

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;->getAvailableTiming()LDk/a;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    const/4 v1, -0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    sget-object v2, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$f;->a:[I

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    aget v1, v2, v1

    .line 30
    .line 31
    :goto_0
    const/4 v2, 0x1

    .line 32
    if-eq v1, v2, :cond_1

    .line 33
    .line 34
    const/4 v3, 0x2

    .line 35
    if-eq v1, v3, :cond_1

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->i1()V

    .line 38
    .line 39
    .line 40
    goto/16 :goto_1

    .line 41
    .line 42
    :cond_1
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Y:Ljava/lang/Boolean;

    .line 43
    .line 44
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 45
    .line 46
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_2

    .line 51
    .line 52
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    if-eqz v1, :cond_3

    .line 57
    .line 58
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    if-eqz v1, :cond_3

    .line 63
    .line 64
    const v4, 0x7f05001c

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, v4}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-nez v1, :cond_3

    .line 72
    .line 73
    :cond_2
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->a0:Landroidx/lifecycle/MutableLiveData;

    .line 74
    .line 75
    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    new-instance v5, LK/n1;

    .line 80
    .line 81
    const/4 v6, 0x4

    .line 82
    invoke-direct {v5, p0, v6}, LK/n1;-><init>(Ljava/lang/Object;I)V

    .line 83
    .line 84
    .line 85
    new-instance v6, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$sam$androidx_lifecycle_Observer$0;

    .line 86
    .line 87
    invoke-direct {v6, v5}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment$sam$androidx_lifecycle_Observer$0;-><init>(Loi/l;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v1, v4, v6}, Landroidx/lifecycle/H;->observe(Landroidx/lifecycle/C;Landroidx/lifecycle/K;)V

    .line 91
    .line 92
    .line 93
    :cond_3
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->V:Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsEpoxyController;

    .line 94
    .line 95
    if-eqz v1, :cond_4

    .line 96
    .line 97
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->h1()Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    invoke-virtual {v4}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->getSelectedLyricLines()Ljava/util/SortedSet;

    .line 102
    .line 103
    .line 104
    move-result-object v4

    .line 105
    invoke-virtual {v1, v0, v4}, Lcom/airbnb/epoxy/Typed2EpoxyController;->setData(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    :cond_4
    iget-boolean v1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->X:Z

    .line 109
    .line 110
    if-nez v1, :cond_9

    .line 111
    .line 112
    iget-object v1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Y:Ljava/lang/Boolean;

    .line 113
    .line 114
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 115
    .line 116
    .line 117
    move-result v1

    .line 118
    if-eqz v1, :cond_5

    .line 119
    .line 120
    new-instance v1, Lcom/apple/android/music/ttml/g;

    .line 121
    .line 122
    invoke-direct {v1}, Lcom/apple/android/music/ttml/g;-><init>()V

    .line 123
    .line 124
    .line 125
    const-wide/16 v3, 0x0

    .line 126
    .line 127
    invoke-virtual {v1, p1, v3, v4}, Lcom/apple/android/music/ttml/g;->b(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoPtr;J)V

    .line 128
    .line 129
    .line 130
    iput-object v1, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->Z:Lcom/apple/android/music/ttml/g;

    .line 131
    .line 132
    :cond_5
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->g1()Ljava/lang/Integer;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->h1()Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-virtual {v1, v0, p1}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsLineStateViewModel;->buildCharacterCounts(Lcom/apple/android/music/ttml/javanative/model/SongInfo$SongInfoNative;Ljava/lang/Integer;)V

    .line 141
    .line 142
    .line 143
    if-eqz p1, :cond_9

    .line 144
    .line 145
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 146
    .line 147
    .line 148
    move-result p1

    .line 149
    iget-object p0, p0, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->M:Lq8/w5;

    .line 150
    .line 151
    const/4 v0, 0x0

    .line 152
    if-eqz p0, :cond_7

    .line 153
    .line 154
    iget-object p0, p0, Lq8/w5;->g0:Lcom/apple/android/music/common/recyclerview/ScrollInterceptingEpoxyRecyclerView;

    .line 155
    .line 156
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$n;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    instance-of v1, p0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 161
    .line 162
    if-eqz v1, :cond_6

    .line 163
    .line 164
    move-object v0, p0

    .line 165
    check-cast v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 166
    .line 167
    :cond_6
    if-eqz v0, :cond_9

    .line 168
    .line 169
    sub-int/2addr p1, v2

    .line 170
    const/4 p0, 0x0

    .line 171
    invoke-static {p1, p0}, Ljava/lang/Math;->max(II)I

    .line 172
    .line 173
    .line 174
    move-result p1

    .line 175
    invoke-virtual {v0, p1, p0}, Landroidx/recyclerview/widget/LinearLayoutManager;->u1(II)V

    .line 176
    .line 177
    .line 178
    goto :goto_1

    .line 179
    :cond_7
    const-string p0, "mBinding"

    .line 180
    .line 181
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    throw v0

    .line 185
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/common/actionsheet/lyrics/ShareLyricsActionSheetFragment;->i1()V

    .line 186
    .line 187
    .line 188
    :cond_9
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 189
    .line 190
    return-object p0
.end method
