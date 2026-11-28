.class public final synthetic Lb9/a;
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
    iput p2, p0, Lb9/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lb9/a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "$this$DisposableEffect"

    .line 3
    .line 4
    iget-object v2, p0, Lb9/a;->b:Ljava/lang/Object;

    .line 5
    .line 6
    iget p0, p0, Lb9/a;->a:I

    .line 7
    .line 8
    packed-switch p0, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    check-cast v2, Lz0/L;

    .line 12
    .line 13
    invoke-interface {v2, p1}, Lz0/L;->a(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0

    .line 19
    :pswitch_0
    check-cast p1, Lz0/S;

    .line 20
    .line 21
    sget p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;->e:I

    .line 22
    .line 23
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    check-cast v2, Lcom/apple/android/music/replayinapp/ReplayInAppFragment;

    .line 27
    .line 28
    invoke-virtual {v2}, Lcom/apple/android/music/common/BaseActivityFragment;->invalidateOptionsMenu()V

    .line 29
    .line 30
    .line 31
    new-instance p0, Lcom/apple/android/music/replayinapp/ReplayInAppFragment$b;

    .line 32
    .line 33
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 34
    .line 35
    .line 36
    return-object p0

    .line 37
    :pswitch_1
    check-cast p1, Lz0/S;

    .line 38
    .line 39
    sget p0, Lcom/apple/android/music/radio3/RadioScheduleFragment;->d:I

    .line 40
    .line 41
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    check-cast v2, Lcom/apple/android/music/radio3/RadioScheduleFragment;

    .line 45
    .line 46
    invoke-static {v2, v0}, Lcom/apple/android/music/metrics/c;->i(Ljava/lang/Object;Ljava/util/Map;)V

    .line 47
    .line 48
    .line 49
    new-instance p0, Lcom/apple/android/music/radio3/RadioScheduleFragment$b;

    .line 50
    .line 51
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 52
    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_2
    check-cast p1, Lm1/y0$a;

    .line 56
    .line 57
    const-string p0, "$this$layout"

    .line 58
    .line 59
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    check-cast v2, Lm1/y0;

    .line 63
    .line 64
    const/4 p0, 0x0

    .line 65
    const/4 v0, 0x0

    .line 66
    invoke-virtual {p1, v2, v0, v0, p0}, Lm1/y0$a;->h(Lm1/y0;IIF)V

    .line 67
    .line 68
    .line 69
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object p0

    .line 72
    :pswitch_3
    check-cast p1, LR0/d;

    .line 73
    .line 74
    new-instance p0, LQ/g;

    .line 75
    .line 76
    invoke-direct {p0}, LQ/g;-><init>()V

    .line 77
    .line 78
    .line 79
    check-cast v2, Ll0/b1;

    .line 80
    .line 81
    iget-object p1, v2, Ll0/b1;->Z:LQ/k;

    .line 82
    .line 83
    invoke-interface {p1, p0}, LQ/k;->a(LQ/j;)Z

    .line 84
    .line 85
    .line 86
    iput-object p0, v2, Ll0/b1;->e0:LQ/g;

    .line 87
    .line 88
    invoke-static {v2}, LM/c;->a(Ln1/f;)LM/a;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    if-eqz p0, :cond_0

    .line 93
    .line 94
    invoke-virtual {p0}, LM/a;->a()LL/b;

    .line 95
    .line 96
    .line 97
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 98
    .line 99
    return-object p0

    .line 100
    :pswitch_4
    check-cast p1, Ljava/lang/Integer;

    .line 101
    .line 102
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 103
    .line 104
    .line 105
    move-result p0

    .line 106
    check-cast v2, Ljava/util/ArrayList;

    .line 107
    .line 108
    invoke-virtual {v2, p0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    check-cast p0, Lcom/apple/android/music/ui/modal/Z;

    .line 113
    .line 114
    iget-object p0, p0, Lcom/apple/android/music/ui/modal/Z;->a:Ljava/lang/String;

    .line 115
    .line 116
    return-object p0

    .line 117
    :pswitch_5
    check-cast p1, LG7/a$b;

    .line 118
    .line 119
    const-string p0, "urlData"

    .line 120
    .line 121
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    check-cast v2, Lcom/apple/android/music/commerce/fragments/StorePageFragment;

    .line 125
    .line 126
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    iget-object p0, p1, LG7/a$b;->a:Ljava/lang/String;

    .line 130
    .line 131
    if-eqz p0, :cond_1

    .line 132
    .line 133
    iget-object p1, p1, LG7/a$b;->b:Ljava/util/HashMap;

    .line 134
    .line 135
    invoke-virtual {v2, p0, v0, p1}, Lcom/apple/android/music/commerce/fragments/StorePageFragment;->I1(Ljava/lang/String;Ljava/util/Map;Ljava/util/HashMap;)V

    .line 136
    .line 137
    .line 138
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 139
    .line 140
    return-object p0

    .line 141
    :pswitch_6
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;

    .line 142
    .line 143
    check-cast p1, Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;

    .line 144
    .line 145
    invoke-static {v2, p1}, Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;->a(Lcom/apple/android/music/collection/mediaapi/viewmodel/NewPlaylistViewModel;Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;)Z

    .line 146
    .line 147
    .line 148
    move-result p0

    .line 149
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 150
    .line 151
    .line 152
    move-result-object p0

    .line 153
    return-object p0

    .line 154
    :pswitch_7
    check-cast p1, Ljava/lang/Long;

    .line 155
    .line 156
    check-cast v2, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;

    .line 157
    .line 158
    iget-object p0, v2, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollaboratorsFragment;->a:Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;

    .line 159
    .line 160
    if-eqz p0, :cond_2

    .line 161
    .line 162
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 166
    .line 167
    .line 168
    move-result-wide v0

    .line 169
    invoke-virtual {p0, v0, v1}, Lcom/apple/android/music/collection/mediaapi/fragment/ManageCollabEpoxyController;->putBackSwipedItem(J)V

    .line 170
    .line 171
    .line 172
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 173
    .line 174
    return-object p0

    .line 175
    :pswitch_8
    check-cast p1, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$b;

    .line 176
    .line 177
    sget p0, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->g:I

    .line 178
    .line 179
    const-string p0, "contact"

    .line 180
    .line 181
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 182
    .line 183
    .line 184
    iget-object p0, p1, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$b;->c:Ljava/lang/String;

    .line 185
    .line 186
    iget-object p1, p1, Lcom/apple/android/music/icloud2/model/AddNewMemberViewModel$b;->b:Ljava/lang/String;

    .line 187
    .line 188
    check-cast v2, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;

    .line 189
    .line 190
    invoke-virtual {v2, p0, p1}, Lcom/apple/android/music/icloud2/fragment/AddNewMemberFragment;->y1(Ljava/lang/String;Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 194
    .line 195
    return-object p0

    .line 196
    nop

    .line 197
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
.end method
