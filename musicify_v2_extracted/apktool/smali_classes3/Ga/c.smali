.class public final LGa/c;
.super LGa/e;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/common/S0;


# instance fields
.field public final W:Lcom/apple/android/music/common/BaseActivityFragment;

.field public X:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/BaseActivityFragment;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, LGa/e;-><init>(Lcom/apple/android/music/common/BaseActivityFragment;Z)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, LGa/c;->W:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final A(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p0, "item"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x0

    .line 7
    invoke-virtual {p1, p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final A0(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, LGa/c;->W:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 2
    .line 3
    instance-of v0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    check-cast p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/search/fragments/activityfragment/SearchLandingFragment;->b:Landroidx/lifecycle/d0;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lcom/apple/android/music/search/SearchViewModel;

    .line 16
    .line 17
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p0, p1}, Lcom/apple/android/music/search/SearchViewModel;->setShowSearchKeyboardAutomatically(Ljava/lang/Boolean;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final L(ILcom/apple/android/music/model/CollectionItemView;)Ljava/util/ArrayList;
    .locals 7

    .line 1
    const/4 v3, 0x0

    .line 2
    const/4 v4, 0x0

    .line 3
    const/4 v5, 0x0

    .line 4
    const/4 v6, 0x0

    .line 5
    move-object v0, p0

    .line 6
    move v2, p1

    .line 7
    move-object v1, p2

    .line 8
    invoke-virtual/range {v0 .. v6}, Lcom/apple/android/music/common/r;->N(Lcom/apple/android/music/model/CollectionItemView;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public final a(Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final g(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;I)V
    .locals 7

    .line 1
    const-string p2, "item"

    .line 2
    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    sget-object p3, Lcom/apple/android/music/mediaapi/models/Type;->MARKETING_ITEMS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 11
    .line 12
    invoke-virtual {p3}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    invoke-static {p2, p3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    if-eqz p2, :cond_2

    .line 21
    .line 22
    new-instance v5, Ljava/util/HashMap;

    .line 23
    .line 24
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    const/4 p3, 0x0

    .line 32
    if-eqz p2, :cond_0

    .line 33
    .line 34
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    if-eqz p2, :cond_0

    .line 39
    .line 40
    invoke-virtual {p2}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p2

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    move-object p2, p3

    .line 46
    :goto_0
    const-string v0, "title"

    .line 47
    .line 48
    invoke-virtual {v5, v0, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    new-instance v4, Ljava/util/ArrayList;

    .line 52
    .line 53
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 54
    .line 55
    .line 56
    const-string p2, "id"

    .line 57
    .line 58
    const-string v0, "DismissX"

    .line 59
    .line 60
    invoke-static {p2, v0}, LJ3/B;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    sget-object v1, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->platter:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 65
    .line 66
    const-string v0, "locationType"

    .line 67
    .line 68
    invoke-virtual {p2, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    if-eqz p1, :cond_1

    .line 76
    .line 77
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    if-eqz p1, :cond_1

    .line 82
    .line 83
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p3

    .line 87
    :cond_1
    const-string p1, "name"

    .line 88
    .line 89
    invoke-virtual {p2, p1, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v4, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->DISMISS:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 96
    .line 97
    const/4 v6, 0x0

    .line 98
    iget-object v0, p0, LGa/c;->W:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 99
    .line 100
    const-string v3, "DismissX"

    .line 101
    .line 102
    invoke-static/range {v0 .. v6}, Lcom/apple/android/music/metrics/b;->w(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashMap;Ljava/util/HashMap;)V

    .line 103
    .line 104
    .line 105
    :cond_2
    return-void
.end method

.method public final j(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)V
    .locals 18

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
    const-string v4, "item"

    .line 10
    .line 11
    invoke-static {v1, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v4, "view"

    .line 15
    .line 16
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 20
    .line 21
    .line 22
    move-result v4

    .line 23
    const/16 v5, 0x1a

    .line 24
    .line 25
    const/4 v6, 0x1

    .line 26
    const/4 v7, 0x0

    .line 27
    const/4 v8, 0x0

    .line 28
    if-eq v4, v5, :cond_1

    .line 29
    .line 30
    const/16 v5, 0x1b

    .line 31
    .line 32
    if-eq v4, v5, :cond_1

    .line 33
    .line 34
    const/16 v5, 0x1e

    .line 35
    .line 36
    if-eq v4, v5, :cond_1

    .line 37
    .line 38
    const/16 v5, 0x21

    .line 39
    .line 40
    if-eq v4, v5, :cond_1

    .line 41
    .line 42
    const/16 v5, 0x25

    .line 43
    .line 44
    if-eq v4, v5, :cond_1

    .line 45
    .line 46
    const/16 v5, 0x2a

    .line 47
    .line 48
    if-eq v4, v5, :cond_0

    .line 49
    .line 50
    packed-switch v4, :pswitch_data_0

    .line 51
    .line 52
    .line 53
    packed-switch v4, :pswitch_data_1

    .line 54
    .line 55
    .line 56
    packed-switch v4, :pswitch_data_2

    .line 57
    .line 58
    .line 59
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 60
    .line 61
    .line 62
    move-object v10, v8

    .line 63
    goto :goto_1

    .line 64
    :pswitch_0
    invoke-static {v1, v8, v6, v8}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView$default(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/os/Bundle;ILjava/lang/Object;)Lcom/apple/android/music/model/CollectionItemView;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v0, v3, v2, v1}, LGa/e;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_0
    :pswitch_1
    sget-object v4, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->play:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 73
    .line 74
    :goto_0
    move-object v10, v4

    .line 75
    goto :goto_1

    .line 76
    :cond_1
    :pswitch_2
    invoke-virtual {v0, v7}, LGa/c;->A0(Z)V

    .line 77
    .line 78
    .line 79
    sget-object v4, Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;->navigate:Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :goto_1
    if-eqz v10, :cond_7

    .line 83
    .line 84
    instance-of v4, v2, Landroidx/appcompat/widget/SearchView;

    .line 85
    .line 86
    if-nez v4, :cond_7

    .line 87
    .line 88
    sget-object v11, Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;->Category:Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;

    .line 89
    .line 90
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->catalogId()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v12

    .line 94
    new-instance v14, Ljava/util/ArrayList;

    .line 95
    .line 96
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 97
    .line 98
    .line 99
    new-instance v4, Ljava/util/HashMap;

    .line 100
    .line 101
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 105
    .line 106
    .line 107
    move-result-object v5

    .line 108
    const-string v9, "id"

    .line 109
    .line 110
    invoke-virtual {v4, v9, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    const-string v5, "category"

    .line 114
    .line 115
    const-string v13, "locationType"

    .line 116
    .line 117
    invoke-virtual {v4, v13, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 121
    .line 122
    .line 123
    move-result-object v5

    .line 124
    const-string v15, "locationPosition"

    .line 125
    .line 126
    invoke-virtual {v4, v15, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getShortName()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    if-eqz v5, :cond_3

    .line 134
    .line 135
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 136
    .line 137
    .line 138
    move-result v5

    .line 139
    if-nez v5, :cond_2

    .line 140
    .line 141
    goto :goto_2

    .line 142
    :cond_2
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getShortName()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v5

    .line 146
    goto :goto_3

    .line 147
    :cond_3
    :goto_2
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 148
    .line 149
    .line 150
    move-result-object v5

    .line 151
    if-eqz v5, :cond_4

    .line 152
    .line 153
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getEditorialNotes()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;

    .line 154
    .line 155
    .line 156
    move-result-object v5

    .line 157
    if-eqz v5, :cond_4

    .line 158
    .line 159
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;->getName()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    goto :goto_3

    .line 164
    :cond_4
    move-object v5, v8

    .line 165
    :goto_3
    const-string v8, "name"

    .line 166
    .line 167
    invoke-virtual {v4, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    sget-object v5, LN8/c;->Companion:LN8/c$c;

    .line 171
    .line 172
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getContentType()I

    .line 173
    .line 174
    .line 175
    move-result v16

    .line 176
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 177
    .line 178
    .line 179
    invoke-static/range {v16 .. v16}, LN8/c$c;->a(I)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v5

    .line 183
    move/from16 v17, v7

    .line 184
    .line 185
    const-string v7, "kind"

    .line 186
    .line 187
    invoke-virtual {v4, v7, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    invoke-virtual {v14, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    new-instance v4, Ljava/util/HashMap;

    .line 194
    .line 195
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 196
    .line 197
    .line 198
    iget-object v5, v0, LGa/c;->X:Ljava/util/Map;

    .line 199
    .line 200
    if-eqz v5, :cond_5

    .line 201
    .line 202
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v7

    .line 206
    invoke-interface {v5, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 207
    .line 208
    .line 209
    move-result-object v5

    .line 210
    check-cast v5, Ljava/lang/String;

    .line 211
    .line 212
    goto :goto_4

    .line 213
    :cond_5
    const/4 v5, 0x0

    .line 214
    :goto_4
    invoke-virtual {v4, v9, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    const-string v5, "shelf"

    .line 218
    .line 219
    invoke-virtual {v4, v13, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 223
    .line 224
    .line 225
    move-result-object v5

    .line 226
    invoke-virtual {v4, v15, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    const-string v5, "Browse Categories"

    .line 230
    .line 231
    invoke-virtual {v4, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 232
    .line 233
    .line 234
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getMeta()Lcom/apple/android/music/mediaapi/models/internals/Meta;

    .line 235
    .line 236
    .line 237
    move-result-object v5

    .line 238
    if-eqz v5, :cond_6

    .line 239
    .line 240
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Meta;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 241
    .line 242
    .line 243
    move-result-object v5

    .line 244
    if-eqz v5, :cond_6

    .line 245
    .line 246
    invoke-virtual {v5}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getRecoId()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v5

    .line 250
    goto :goto_5

    .line 251
    :cond_6
    const/4 v5, 0x0

    .line 252
    :goto_5
    const-string v7, "data.reco.dataSetId"

    .line 253
    .line 254
    invoke-virtual {v4, v7, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    invoke-virtual {v14, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    invoke-virtual {v1}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getId()Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object v16

    .line 264
    iget-object v9, v0, LGa/c;->W:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 265
    .line 266
    const-string v13, "Category"

    .line 267
    .line 268
    const/4 v15, 0x0

    .line 269
    invoke-static/range {v9 .. v16}, Lcom/apple/android/music/metrics/b;->I(Lcom/apple/android/music/common/BaseActivityFragment;Lcom/apple/android/music/figarometrics/events/SearchEvent$ActionType;Lcom/apple/android/music/figarometrics/events/SearchEvent$TargetType;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashMap;Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    goto :goto_6

    .line 273
    :cond_7
    move/from16 v17, v7

    .line 274
    .line 275
    :goto_6
    instance-of v4, v2, Landroidx/appcompat/widget/SearchView;

    .line 276
    .line 277
    if-eqz v4, :cond_8

    .line 278
    .line 279
    invoke-virtual {v0, v6}, LGa/c;->A0(Z)V

    .line 280
    .line 281
    .line 282
    invoke-static {v2}, LO4/Q;->a(Landroid/view/View;)LO4/w;

    .line 283
    .line 284
    .line 285
    move-result-object v7

    .line 286
    const/4 v10, 0x0

    .line 287
    const/4 v11, 0x0

    .line 288
    const v8, 0x7f0a0930

    .line 289
    .line 290
    .line 291
    const/4 v9, 0x0

    .line 292
    const/16 v12, 0xe

    .line 293
    .line 294
    invoke-static/range {v7 .. v12}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 295
    .line 296
    .line 297
    return-void

    .line 298
    :cond_8
    instance-of v4, v1, Lcom/apple/android/music/mediaapi/models/EditorialItem;

    .line 299
    .line 300
    if-eqz v4, :cond_9

    .line 301
    .line 302
    move/from16 v4, v17

    .line 303
    .line 304
    invoke-virtual {v0, v4}, LGa/c;->A0(Z)V

    .line 305
    .line 306
    .line 307
    invoke-virtual/range {p0 .. p1}, LGa/e;->x0(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 308
    .line 309
    .line 310
    return-void

    .line 311
    :cond_9
    const/4 v4, 0x0

    .line 312
    invoke-virtual {v1, v4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 313
    .line 314
    .line 315
    move-result-object v1

    .line 316
    invoke-virtual {v0, v3, v2, v1}, LGa/e;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 317
    .line 318
    .line 319
    return-void

    .line 320
    nop

    .line 321
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_1
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch

    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    :pswitch_data_1
    .packed-switch 0x8
        :pswitch_2
        :pswitch_1
        :pswitch_2
        :pswitch_2
        :pswitch_2
    .end packed-switch

    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    :pswitch_data_2
    .packed-switch 0xe
        :pswitch_1
        :pswitch_2
        :pswitch_0
    .end packed-switch
.end method

.method public final p0()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final q(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;ILandroid/os/Bundle;)Z
    .locals 0

    .line 1
    const-string p4, "item"

    .line 2
    .line 3
    invoke-static {p1, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p4, "view"

    .line 7
    .line 8
    invoke-static {p2, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p4, 0x0

    .line 12
    invoke-virtual {p1, p4}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0, p3, p2, p1}, Lcom/apple/android/music/common/r;->s(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0
.end method

.method public final u(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;I)V
    .locals 0

    .line 1
    return-void
.end method

.method public final z0(Lcom/apple/android/music/mediaapi/models/MediaEntity;Landroid/view/View;Landroid/os/Bundle;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    const-string v2, "item"

    .line 6
    .line 7
    move-object/from16 v3, p1

    .line 8
    .line 9
    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getType()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    sget-object v4, Lcom/apple/android/music/mediaapi/models/Type;->MARKETING_ITEMS:Lcom/apple/android/music/mediaapi/models/Type;

    .line 17
    .line 18
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/Type;->getType()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-eqz v2, :cond_b

    .line 27
    .line 28
    const-string v2, "offer"

    .line 29
    .line 30
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    const-string v5, "null cannot be cast to non-null type com.apple.android.music.mediaapi.models.internals.Offer"

    .line 35
    .line 36
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    check-cast v4, Lcom/apple/android/music/mediaapi/models/internals/Offer;

    .line 40
    .line 41
    const-string v5, "offerType"

    .line 42
    .line 43
    invoke-virtual {v1, v5}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    const-string v6, "null cannot be cast to non-null type kotlin.String"

    .line 48
    .line 49
    invoke-static {v5, v6}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    check-cast v5, Ljava/lang/String;

    .line 53
    .line 54
    const-string v7, "clickField"

    .line 55
    .line 56
    invoke-virtual {v1, v7}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 57
    .line 58
    .line 59
    move-result v8

    .line 60
    const/4 v9, 0x1

    .line 61
    const/4 v10, 0x0

    .line 62
    if-ne v8, v9, :cond_0

    .line 63
    .line 64
    invoke-virtual {v1, v7}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    invoke-static {v7, v6}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    check-cast v7, Ljava/lang/String;

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    move-object v7, v10

    .line 75
    :goto_0
    iget-object v6, v0, LGa/c;->W:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 76
    .line 77
    if-eqz v6, :cond_b

    .line 78
    .line 79
    invoke-virtual {v1, v2}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_b

    .line 84
    .line 85
    const-string v1, "buy"

    .line 86
    .line 87
    invoke-virtual {v5, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    const-string v2, "name"

    .line 92
    .line 93
    const-string v6, "locationType"

    .line 94
    .line 95
    const-string v8, "id"

    .line 96
    .line 97
    if-eqz v1, :cond_9

    .line 98
    .line 99
    new-instance v1, Ljava/util/HashMap;

    .line 100
    .line 101
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 102
    .line 103
    .line 104
    const-string v5, "buyParams"

    .line 105
    .line 106
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getBuyParams()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v9

    .line 110
    invoke-virtual {v1, v5, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    new-instance v5, Ljava/util/HashMap;

    .line 114
    .line 115
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 119
    .line 120
    .line 121
    move-result-object v9

    .line 122
    if-eqz v9, :cond_1

    .line 123
    .line 124
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getMarketingItemId()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v9

    .line 128
    goto :goto_1

    .line 129
    :cond_1
    move-object v9, v10

    .line 130
    :goto_1
    const-string v11, "marketing.marketingItemId"

    .line 131
    .line 132
    invoke-virtual {v5, v11, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 136
    .line 137
    .line 138
    move-result-object v9

    .line 139
    if-eqz v9, :cond_2

    .line 140
    .line 141
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getOfferDecisionId()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v9

    .line 145
    goto :goto_2

    .line 146
    :cond_2
    move-object v9, v10

    .line 147
    :goto_2
    const-string v11, "marketing.offerDecisionId"

    .line 148
    .line 149
    invoke-virtual {v5, v11, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 153
    .line 154
    .line 155
    move-result-object v9

    .line 156
    if-eqz v9, :cond_3

    .line 157
    .line 158
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getNotificationId()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v9

    .line 162
    goto :goto_3

    .line 163
    :cond_3
    move-object v9, v10

    .line 164
    :goto_3
    const-string v11, "marketing.notificationId"

    .line 165
    .line 166
    invoke-virtual {v5, v11, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 170
    .line 171
    .line 172
    move-result-object v9

    .line 173
    if-eqz v9, :cond_4

    .line 174
    .line 175
    invoke-virtual {v9}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getItemId()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v9

    .line 179
    goto :goto_4

    .line 180
    :cond_4
    move-object v9, v10

    .line 181
    :goto_4
    const-string v11, "marketing.itemId"

    .line 182
    .line 183
    invoke-virtual {v5, v11, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    .line 185
    .line 186
    new-instance v15, Ljava/util/ArrayList;

    .line 187
    .line 188
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 189
    .line 190
    .line 191
    new-instance v9, Ljava/util/HashMap;

    .line 192
    .line 193
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 197
    .line 198
    .line 199
    move-result-object v11

    .line 200
    if-eqz v11, :cond_5

    .line 201
    .line 202
    invoke-virtual {v11}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getTargetId()Ljava/lang/String;

    .line 203
    .line 204
    .line 205
    move-result-object v11

    .line 206
    goto :goto_5

    .line 207
    :cond_5
    move-object v11, v10

    .line 208
    :goto_5
    invoke-virtual {v9, v8, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    sget-object v12, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->platter:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 212
    .line 213
    invoke-virtual {v9, v6, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    const-string v6, "kind"

    .line 217
    .line 218
    const-string v8, "upsell"

    .line 219
    .line 220
    invoke-virtual {v9, v6, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    const-string v6, "cta"

    .line 224
    .line 225
    invoke-virtual {v6, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    move-result v6

    .line 229
    if-eqz v6, :cond_6

    .line 230
    .line 231
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getCallToActionLabel()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v3

    .line 235
    goto :goto_6

    .line 236
    :cond_6
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getAttributes()Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    .line 237
    .line 238
    .line 239
    move-result-object v3

    .line 240
    if-eqz v3, :cond_7

    .line 241
    .line 242
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Attributes;->getTitle()Lcom/apple/android/music/mediaapi/models/internals/Title;

    .line 243
    .line 244
    .line 245
    move-result-object v3

    .line 246
    if-eqz v3, :cond_7

    .line 247
    .line 248
    invoke-virtual {v3}, Lcom/apple/android/music/mediaapi/models/internals/Title;->getStringForDisplay()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v3

    .line 252
    goto :goto_6

    .line 253
    :cond_7
    move-object v3, v10

    .line 254
    :goto_6
    invoke-virtual {v9, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 255
    .line 256
    .line 257
    invoke-virtual {v15, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 258
    .line 259
    .line 260
    sget-object v13, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->BUY:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 261
    .line 262
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getMetrics()Lcom/apple/android/music/mediaapi/models/internals/Metrics;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    if-eqz v2, :cond_8

    .line 267
    .line 268
    invoke-virtual {v2}, Lcom/apple/android/music/mediaapi/models/internals/Metrics;->getTargetId()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v10

    .line 272
    :cond_8
    move-object v14, v10

    .line 273
    iget-object v11, v0, LGa/c;->W:Lcom/apple/android/music/common/BaseActivityFragment;

    .line 274
    .line 275
    move-object/from16 v16, v1

    .line 276
    .line 277
    move-object/from16 v17, v5

    .line 278
    .line 279
    invoke-static/range {v11 .. v17}, Lcom/apple/android/music/metrics/b;->w(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/HashMap;Ljava/util/HashMap;)V

    .line 280
    .line 281
    .line 282
    return-void

    .line 283
    :cond_9
    const-string v1, "link"

    .line 284
    .line 285
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 286
    .line 287
    .line 288
    move-result v1

    .line 289
    if-eqz v1, :cond_b

    .line 290
    .line 291
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getUrl()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getProductCode()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getUrl()Ljava/lang/String;

    .line 298
    .line 299
    .line 300
    move-result-object v1

    .line 301
    if-eqz v1, :cond_b

    .line 302
    .line 303
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 304
    .line 305
    .line 306
    move-result-object v1

    .line 307
    if-eqz v1, :cond_b

    .line 308
    .line 309
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getProductCode()Ljava/lang/String;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    invoke-static {v1}, Lja/a1;->l(Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 317
    .line 318
    .line 319
    move-result-object v1

    .line 320
    const-string v3, "getContext(...)"

    .line 321
    .line 322
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 323
    .line 324
    .line 325
    invoke-static {v1}, Lcom/apple/android/music/utils/i;->v(Landroid/content/Context;)Z

    .line 326
    .line 327
    .line 328
    move-result v1

    .line 329
    if-eqz v1, :cond_a

    .line 330
    .line 331
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getProductCode()Ljava/lang/String;

    .line 332
    .line 333
    .line 334
    move-result-object v1

    .line 335
    if-nez v1, :cond_a

    .line 336
    .line 337
    invoke-static/range {p2 .. p2}, LO4/Q;->a(Landroid/view/View;)LO4/w;

    .line 338
    .line 339
    .line 340
    move-result-object v9

    .line 341
    const/4 v12, 0x0

    .line 342
    const/4 v13, 0x0

    .line 343
    const v10, 0x7f0a0861

    .line 344
    .line 345
    .line 346
    const/4 v11, 0x0

    .line 347
    const/16 v14, 0xe

    .line 348
    .line 349
    invoke-static/range {v9 .. v14}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 350
    .line 351
    .line 352
    goto :goto_7

    .line 353
    :cond_a
    new-instance v1, Landroid/os/Bundle;

    .line 354
    .line 355
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 356
    .line 357
    .line 358
    const-string v3, "url"

    .line 359
    .line 360
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getUrl()Ljava/lang/String;

    .line 361
    .line 362
    .line 363
    move-result-object v5

    .line 364
    invoke-virtual {v1, v3, v5}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 365
    .line 366
    .line 367
    const-string v3, "fragment_requestcode"

    .line 368
    .line 369
    const/16 v5, 0x3e9

    .line 370
    .line 371
    invoke-virtual {v1, v3, v5}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 372
    .line 373
    .line 374
    invoke-static/range {p2 .. p2}, LO4/Q;->a(Landroid/view/View;)LO4/w;

    .line 375
    .line 376
    .line 377
    move-result-object v15

    .line 378
    const/16 v18, 0x0

    .line 379
    .line 380
    const/16 v19, 0x0

    .line 381
    .line 382
    const v16, 0x7f0a0a5b

    .line 383
    .line 384
    .line 385
    const/16 v20, 0xc

    .line 386
    .line 387
    move-object/from16 v17, v1

    .line 388
    .line 389
    invoke-static/range {v15 .. v20}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 390
    .line 391
    .line 392
    :goto_7
    new-instance v1, Ljava/util/ArrayList;

    .line 393
    .line 394
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 395
    .line 396
    .line 397
    const-string v3, "SeeAllPlans"

    .line 398
    .line 399
    invoke-static {v8, v3}, LJ3/B;->b(Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 400
    .line 401
    .line 402
    move-result-object v5

    .line 403
    sget-object v7, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 404
    .line 405
    invoke-virtual {v5, v6, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 406
    .line 407
    .line 408
    invoke-virtual {v4}, Lcom/apple/android/music/mediaapi/models/internals/Offer;->getCallToActionLabel()Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object v4

    .line 412
    invoke-virtual {v5, v2, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    invoke-virtual {v0}, Lcom/apple/android/music/common/r;->K()Lcom/apple/android/music/common/activity/BaseActivity;

    .line 419
    .line 420
    .line 421
    move-result-object v0

    .line 422
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 423
    .line 424
    invoke-static {v0, v7, v2, v3, v1}, Lcom/apple/android/music/metrics/b;->v(Landroid/content/Context;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 425
    .line 426
    .line 427
    :cond_b
    return-void
.end method
