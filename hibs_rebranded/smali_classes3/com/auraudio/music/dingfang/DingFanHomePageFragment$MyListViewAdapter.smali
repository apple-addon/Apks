.class Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/DingFanHomePageFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "MyListViewAdapter"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "MyListViewAdapter"


# instance fields
.field private myListener:Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;

.field sliderContentListsAdapter:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/IndexInfo$SliderContent;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;Ljava/util/List;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/IndexInfo$Menu;",
            ">;",
            "Ljava/util/List<",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/IndexInfo$SliderContent;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p3, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;->sliderContentListsAdapter:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method private initListener(Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;Ljava/util/List;I)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/df/IndexInfo$SliderContent;",
            ">;I)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2, p3}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;-><init>(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;Ljava/util/List;I)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;->myListener:Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;

    .line 9
    .line 10
    iget-object p2, p1, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_ll1:Landroid/widget/LinearLayout;

    .line 11
    .line 12
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 13
    .line 14
    .line 15
    iget-object p2, p1, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_ll2:Landroid/widget/LinearLayout;

    .line 16
    .line 17
    iget-object p3, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;->myListener:Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;

    .line 18
    .line 19
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 20
    .line 21
    .line 22
    iget-object p2, p1, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_ll3:Landroid/widget/LinearLayout;

    .line 23
    .line 24
    iget-object p3, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;->myListener:Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;

    .line 25
    .line 26
    invoke-virtual {p2, p3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p1, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_title_rl:Landroid/widget/RelativeLayout;

    .line 30
    .line 31
    iget-object p2, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;->myListener:Lcom/auraudio/music/dingfang/DingFanHomePageFragment$myOnClickListener;

    .line 32
    .line 33
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method


# virtual methods
.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$1300(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 10
    .line 11
    invoke-static {v0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$1300(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    return v0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method

.method public getItemId(I)J
    .locals 2

    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    iget-object v2, v0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 8
    .line 9
    invoke-static {v2}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$2800(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Landroid/app/Activity;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-static {v2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const v3, 0x7f0d0119

    .line 18
    .line 19
    .line 20
    const/4 v4, 0x0

    .line 21
    invoke-virtual {v2, v3, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    new-instance v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;

    .line 26
    .line 27
    invoke-direct {v3, v0}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;-><init>(Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;)V

    .line 28
    .line 29
    .line 30
    const v4, 0x7f0a0622

    .line 31
    .line 32
    .line 33
    invoke-virtual {v2, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v4

    .line 37
    check-cast v4, Landroid/widget/TextView;

    .line 38
    .line 39
    const v5, 0x7f0a060e

    .line 40
    .line 41
    .line 42
    invoke-virtual {v2, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    check-cast v5, Landroid/widget/TextView;

    .line 47
    .line 48
    const v6, 0x7f0a060f

    .line 49
    .line 50
    .line 51
    invoke-virtual {v2, v6}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    check-cast v6, Landroid/widget/TextView;

    .line 56
    .line 57
    const v7, 0x7f0a0610

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    check-cast v7, Landroid/widget/TextView;

    .line 65
    .line 66
    const v8, 0x7f0a0614

    .line 67
    .line 68
    .line 69
    invoke-virtual {v2, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v8

    .line 73
    check-cast v8, Landroid/widget/TextView;

    .line 74
    .line 75
    const v9, 0x7f0a0615

    .line 76
    .line 77
    .line 78
    invoke-virtual {v2, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object v9

    .line 82
    check-cast v9, Landroid/widget/TextView;

    .line 83
    .line 84
    const v10, 0x7f0a0616

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2, v10}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v10

    .line 91
    check-cast v10, Landroid/widget/TextView;

    .line 92
    .line 93
    const v11, 0x7f0a061a

    .line 94
    .line 95
    .line 96
    invoke-virtual {v2, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 97
    .line 98
    .line 99
    move-result-object v11

    .line 100
    check-cast v11, Landroid/widget/ImageView;

    .line 101
    .line 102
    const v12, 0x7f0a061b

    .line 103
    .line 104
    .line 105
    invoke-virtual {v2, v12}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object v12

    .line 109
    check-cast v12, Landroid/widget/ImageView;

    .line 110
    .line 111
    const v13, 0x7f0a061c

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 115
    .line 116
    .line 117
    move-result-object v13

    .line 118
    check-cast v13, Landroid/widget/ImageView;

    .line 119
    .line 120
    const v14, 0x7f0a0608

    .line 121
    .line 122
    .line 123
    invoke-virtual {v2, v14}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 124
    .line 125
    .line 126
    move-result-object v14

    .line 127
    check-cast v14, Landroid/widget/LinearLayout;

    .line 128
    .line 129
    const v15, 0x7f0a0609

    .line 130
    .line 131
    .line 132
    invoke-virtual {v2, v15}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 133
    .line 134
    .line 135
    move-result-object v15

    .line 136
    check-cast v15, Landroid/widget/LinearLayout;

    .line 137
    .line 138
    const v1, 0x7f0a060a

    .line 139
    .line 140
    .line 141
    invoke-virtual {v2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 142
    .line 143
    .line 144
    move-result-object v1

    .line 145
    check-cast v1, Landroid/widget/LinearLayout;

    .line 146
    .line 147
    const v0, 0x7f0a0620

    .line 148
    .line 149
    .line 150
    invoke-virtual {v2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 155
    .line 156
    iput-object v4, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_titletv:Landroid/widget/TextView;

    .line 157
    .line 158
    iput-object v5, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_nametv1:Landroid/widget/TextView;

    .line 159
    .line 160
    iput-object v6, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_nametv2:Landroid/widget/TextView;

    .line 161
    .line 162
    iput-object v7, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_nametv3:Landroid/widget/TextView;

    .line 163
    .line 164
    iput-object v11, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_pictureiv1:Landroid/widget/ImageView;

    .line 165
    .line 166
    iput-object v12, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_pictureiv2:Landroid/widget/ImageView;

    .line 167
    .line 168
    iput-object v13, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_pictureiv3:Landroid/widget/ImageView;

    .line 169
    .line 170
    iput-object v8, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_numtv1:Landroid/widget/TextView;

    .line 171
    .line 172
    iput-object v9, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_numtv2:Landroid/widget/TextView;

    .line 173
    .line 174
    iput-object v10, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_numtv3:Landroid/widget/TextView;

    .line 175
    .line 176
    iput-object v14, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_ll1:Landroid/widget/LinearLayout;

    .line 177
    .line 178
    iput-object v15, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_ll2:Landroid/widget/LinearLayout;

    .line 179
    .line 180
    iput-object v1, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_ll3:Landroid/widget/LinearLayout;

    .line 181
    .line 182
    iput-object v0, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_title_rl:Landroid/widget/RelativeLayout;

    .line 183
    .line 184
    const v0, 0x7f0a0602

    .line 185
    .line 186
    .line 187
    invoke-virtual {v2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    check-cast v0, Landroid/widget/ImageView;

    .line 192
    .line 193
    iput-object v0, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_iv_arrow:Landroid/widget/ImageView;

    .line 194
    .line 195
    invoke-virtual {v2, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    move-object/from16 v0, p0

    .line 199
    .line 200
    goto :goto_0

    .line 201
    :cond_0
    invoke-virtual/range {p2 .. p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    move-object v3, v0

    .line 206
    check-cast v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;

    .line 207
    .line 208
    move-object/from16 v0, p0

    .line 209
    .line 210
    move-object/from16 v2, p2

    .line 211
    .line 212
    :goto_0
    iget-object v1, v0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 213
    .line 214
    invoke-static {v1}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$1300(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Ljava/util/List;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    if-eqz v1, :cond_c

    .line 219
    .line 220
    iget-object v1, v0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 221
    .line 222
    invoke-static {v1}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$1300(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Ljava/util/List;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    move/from16 v4, p1

    .line 227
    .line 228
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v1

    .line 232
    check-cast v1, Lcom/auraudio/music/online/df/IndexInfo$Menu;

    .line 233
    .line 234
    invoke-virtual {v1}, Lcom/auraudio/music/online/df/IndexInfo$Menu;->sliderContent()Ljava/util/Set;

    .line 235
    .line 236
    .line 237
    move-result-object v1

    .line 238
    new-instance v5, Ljava/util/ArrayList;

    .line 239
    .line 240
    invoke-direct {v5, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 241
    .line 242
    .line 243
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 244
    .line 245
    .line 246
    move-result v1

    .line 247
    if-eqz v1, :cond_c

    .line 248
    .line 249
    new-instance v1, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$sliderComparator;

    .line 250
    .line 251
    iget-object v6, v0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 252
    .line 253
    invoke-direct {v1, v6}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$sliderComparator;-><init>(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)V

    .line 254
    .line 255
    .line 256
    invoke-static {v5, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 257
    .line 258
    .line 259
    const/4 v1, 0x0

    .line 260
    const/4 v6, 0x0

    .line 261
    :goto_1
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 262
    .line 263
    .line 264
    move-result v7

    .line 265
    const/4 v8, 0x1

    .line 266
    if-ge v6, v7, :cond_4

    .line 267
    .line 268
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v7

    .line 272
    check-cast v7, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 273
    .line 274
    invoke-virtual {v7}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->albumName()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v7

    .line 278
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 279
    .line 280
    .line 281
    move-result-object v9

    .line 282
    check-cast v9, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 283
    .line 284
    invoke-virtual {v9}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->type()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    move-result-object v9

    .line 288
    const-string v10, "album"

    .line 289
    .line 290
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    move-result v9

    .line 294
    if-nez v9, :cond_1

    .line 295
    .line 296
    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 297
    .line 298
    .line 299
    move-result-object v9

    .line 300
    check-cast v9, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 301
    .line 302
    invoke-virtual {v9}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->type()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    move-result-object v9

    .line 306
    const-string v10, "musiclist"

    .line 307
    .line 308
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 309
    .line 310
    .line 311
    move-result v9

    .line 312
    if-eqz v9, :cond_2

    .line 313
    .line 314
    :cond_1
    const-string v9, "DTS"

    .line 315
    .line 316
    invoke-virtual {v7, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 317
    .line 318
    .line 319
    move-result v7

    .line 320
    if-eqz v7, :cond_3

    .line 321
    .line 322
    :cond_2
    add-int/lit8 v7, v6, -0x1

    .line 323
    .line 324
    invoke-interface {v5, v6}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 325
    .line 326
    .line 327
    move v6, v7

    .line 328
    :cond_3
    add-int/2addr v6, v8

    .line 329
    goto :goto_1

    .line 330
    :cond_4
    iget-object v6, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_titletv:Landroid/widget/TextView;

    .line 331
    .line 332
    new-instance v7, Ljava/lang/StringBuilder;

    .line 333
    .line 334
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 335
    .line 336
    .line 337
    iget-object v9, v0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 338
    .line 339
    invoke-static {v9}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$1300(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Ljava/util/List;

    .line 340
    .line 341
    .line 342
    move-result-object v9

    .line 343
    invoke-interface {v9, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object v9

    .line 347
    check-cast v9, Lcom/auraudio/music/online/df/IndexInfo$Menu;

    .line 348
    .line 349
    invoke-virtual {v9}, Lcom/auraudio/music/online/df/IndexInfo$Menu;->menuname()Ljava/lang/String;

    .line 350
    .line 351
    .line 352
    move-result-object v9

    .line 353
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 354
    .line 355
    .line 356
    const-string v9, ""

    .line 357
    .line 358
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 359
    .line 360
    .line 361
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v7

    .line 365
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 366
    .line 367
    .line 368
    iget-object v6, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_nametv1:Landroid/widget/TextView;

    .line 369
    .line 370
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 371
    .line 372
    .line 373
    move-result v7

    .line 374
    if-lez v7, :cond_5

    .line 375
    .line 376
    new-instance v7, Ljava/lang/StringBuilder;

    .line 377
    .line 378
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 379
    .line 380
    .line 381
    invoke-interface {v5, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v10

    .line 385
    check-cast v10, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 386
    .line 387
    invoke-virtual {v10}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->titleName()Ljava/lang/String;

    .line 388
    .line 389
    .line 390
    move-result-object v10

    .line 391
    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 392
    .line 393
    .line 394
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 395
    .line 396
    .line 397
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 398
    .line 399
    .line 400
    move-result-object v7

    .line 401
    goto :goto_2

    .line 402
    :cond_5
    move-object v7, v9

    .line 403
    :goto_2
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 404
    .line 405
    .line 406
    iget-object v6, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_nametv2:Landroid/widget/TextView;

    .line 407
    .line 408
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 409
    .line 410
    .line 411
    move-result v7

    .line 412
    if-le v7, v8, :cond_6

    .line 413
    .line 414
    new-instance v7, Ljava/lang/StringBuilder;

    .line 415
    .line 416
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 417
    .line 418
    .line 419
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 420
    .line 421
    .line 422
    move-result-object v10

    .line 423
    check-cast v10, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 424
    .line 425
    invoke-virtual {v10}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->titleName()Ljava/lang/String;

    .line 426
    .line 427
    .line 428
    move-result-object v10

    .line 429
    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 430
    .line 431
    .line 432
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 433
    .line 434
    .line 435
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object v7

    .line 439
    goto :goto_3

    .line 440
    :cond_6
    move-object v7, v9

    .line 441
    :goto_3
    invoke-virtual {v6, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 442
    .line 443
    .line 444
    iget-object v6, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_nametv3:Landroid/widget/TextView;

    .line 445
    .line 446
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 447
    .line 448
    .line 449
    move-result v7

    .line 450
    const/4 v10, 0x2

    .line 451
    if-le v7, v10, :cond_7

    .line 452
    .line 453
    new-instance v7, Ljava/lang/StringBuilder;

    .line 454
    .line 455
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 456
    .line 457
    .line 458
    invoke-interface {v5, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 459
    .line 460
    .line 461
    move-result-object v11

    .line 462
    check-cast v11, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 463
    .line 464
    invoke-virtual {v11}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->titleName()Ljava/lang/String;

    .line 465
    .line 466
    .line 467
    move-result-object v11

    .line 468
    invoke-virtual {v7, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 469
    .line 470
    .line 471
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 472
    .line 473
    .line 474
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 475
    .line 476
    .line 477
    move-result-object v9

    .line 478
    :cond_7
    invoke-virtual {v6, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 479
    .line 480
    .line 481
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 482
    .line 483
    .line 484
    move-result v6

    .line 485
    if-lez v6, :cond_8

    .line 486
    .line 487
    invoke-interface {v5, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 488
    .line 489
    .line 490
    move-result-object v6

    .line 491
    check-cast v6, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 492
    .line 493
    invoke-virtual {v6}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->imgUrl()Ljava/lang/String;

    .line 494
    .line 495
    .line 496
    move-result-object v6

    .line 497
    iget-object v7, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_pictureiv1:Landroid/widget/ImageView;

    .line 498
    .line 499
    invoke-static {v6, v7}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$2900(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 500
    .line 501
    .line 502
    :cond_8
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 503
    .line 504
    .line 505
    move-result v6

    .line 506
    if-le v6, v8, :cond_9

    .line 507
    .line 508
    invoke-interface {v5, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 509
    .line 510
    .line 511
    move-result-object v6

    .line 512
    check-cast v6, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 513
    .line 514
    invoke-virtual {v6}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->imgUrl()Ljava/lang/String;

    .line 515
    .line 516
    .line 517
    move-result-object v6

    .line 518
    iget-object v7, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_pictureiv2:Landroid/widget/ImageView;

    .line 519
    .line 520
    invoke-static {v6, v7}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$2900(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 521
    .line 522
    .line 523
    :cond_9
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 524
    .line 525
    .line 526
    move-result v6

    .line 527
    if-le v6, v10, :cond_a

    .line 528
    .line 529
    invoke-interface {v5, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 530
    .line 531
    .line 532
    move-result-object v6

    .line 533
    check-cast v6, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;

    .line 534
    .line 535
    invoke-virtual {v6}, Lcom/auraudio/music/online/df/IndexInfo$SliderContent;->imgUrl()Ljava/lang/String;

    .line 536
    .line 537
    .line 538
    move-result-object v6

    .line 539
    iget-object v7, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_pictureiv3:Landroid/widget/ImageView;

    .line 540
    .line 541
    invoke-static {v6, v7}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$2900(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 542
    .line 543
    .line 544
    :cond_a
    iget-object v6, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_numtv1:Landroid/widget/TextView;

    .line 545
    .line 546
    const/16 v7, 0x8

    .line 547
    .line 548
    invoke-virtual {v6, v7}, Landroid/view/View;->setVisibility(I)V

    .line 549
    .line 550
    .line 551
    iget-object v6, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_numtv2:Landroid/widget/TextView;

    .line 552
    .line 553
    invoke-virtual {v6, v7}, Landroid/view/View;->setVisibility(I)V

    .line 554
    .line 555
    .line 556
    iget-object v6, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_numtv3:Landroid/widget/TextView;

    .line 557
    .line 558
    invoke-virtual {v6, v7}, Landroid/view/View;->setVisibility(I)V

    .line 559
    .line 560
    .line 561
    iget-object v6, v0, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;->this$0:Lcom/auraudio/music/dingfang/DingFanHomePageFragment;

    .line 562
    .line 563
    invoke-static {v6}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment;->access$1300(Lcom/auraudio/music/dingfang/DingFanHomePageFragment;)Ljava/util/List;

    .line 564
    .line 565
    .line 566
    move-result-object v6

    .line 567
    invoke-interface {v6, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 568
    .line 569
    .line 570
    move-result-object v6

    .line 571
    check-cast v6, Lcom/auraudio/music/online/df/IndexInfo$Menu;

    .line 572
    .line 573
    invoke-virtual {v6}, Lcom/auraudio/music/online/df/IndexInfo$Menu;->hasMore()Z

    .line 574
    .line 575
    .line 576
    move-result v6

    .line 577
    iget-object v7, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_lv_item_title_rl:Landroid/widget/RelativeLayout;

    .line 578
    .line 579
    invoke-virtual {v7, v6}, Landroid/view/View;->setEnabled(Z)V

    .line 580
    .line 581
    .line 582
    iget-object v7, v3, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;->online_homepage_iv_arrow:Landroid/widget/ImageView;

    .line 583
    .line 584
    if-eqz v6, :cond_b

    .line 585
    .line 586
    goto :goto_4

    .line 587
    :cond_b
    const/4 v1, 0x4

    .line 588
    :goto_4
    invoke-virtual {v7, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 589
    .line 590
    .line 591
    invoke-direct {v0, v3, v5, v4}, Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter;->initListener(Lcom/auraudio/music/dingfang/DingFanHomePageFragment$MyListViewAdapter$ViewHolder;Ljava/util/List;I)V

    .line 592
    .line 593
    .line 594
    :cond_c
    return-object v2
.end method
