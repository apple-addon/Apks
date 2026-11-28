.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;
.super Landroid/widget/BaseExpandableListAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;
    }
.end annotation


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$d;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/widget/BaseExpandableListAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->a:Ljava/util/List;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->a:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/widget/BaseExpandableListAdapter;->notifyDataSetChanged()V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-ge v0, v1, :cond_0

    .line 20
    .line 21
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 22
    .line 23
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->y3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)Landroid/widget/ExpandableListView;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v1, v0}, Landroid/widget/ExpandableListView;->expandGroup(I)Z

    .line 28
    .line 29
    .line 30
    add-int/lit8 v0, v0, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    return-void
.end method

.method public getChild(II)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->a:Ljava/util/List;

    .line 4
    .line 5
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$d;

    .line 10
    .line 11
    invoke-virtual {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$d;->b()Lorg/json/JSONArray;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-static {v0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->z3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;Lorg/json/JSONArray;I)Lorg/json/JSONObject;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method

.method public getChildId(II)J
    .locals 0

    int-to-long p1, p2

    return-wide p1
.end method

.method public getChildView(IIZLandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 8

    .line 1
    if-nez p4, :cond_0

    .line 2
    .line 3
    iget-object p3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 4
    .line 5
    invoke-static {p3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p3

    .line 9
    const p4, 0x7f0d0291

    .line 10
    .line 11
    .line 12
    const/4 p5, 0x0

    .line 13
    invoke-static {p3, p4, p5}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p4

    .line 17
    new-instance p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;

    .line 18
    .line 19
    invoke-direct {p3, p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;)V

    .line 20
    .line 21
    .line 22
    const p5, 0x7f0a04a5

    .line 23
    .line 24
    .line 25
    invoke-virtual {p4, p5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object p5

    .line 29
    check-cast p5, Landroid/widget/ImageView;

    .line 30
    .line 31
    iput-object p5, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;->a:Landroid/widget/ImageView;

    .line 32
    .line 33
    const p5, 0x7f0a04ab

    .line 34
    .line 35
    .line 36
    invoke-virtual {p4, p5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object p5

    .line 40
    check-cast p5, Landroid/widget/TextView;

    .line 41
    .line 42
    iput-object p5, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;->b:Landroid/widget/TextView;

    .line 43
    .line 44
    const p5, 0x7f0a04a1

    .line 45
    .line 46
    .line 47
    invoke-virtual {p4, p5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object p5

    .line 51
    check-cast p5, Landroid/widget/TextView;

    .line 52
    .line 53
    iput-object p5, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;->c:Landroid/widget/TextView;

    .line 54
    .line 55
    const p5, 0x7f0a04ae

    .line 56
    .line 57
    .line 58
    invoke-virtual {p4, p5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object p5

    .line 62
    check-cast p5, Landroid/widget/TextView;

    .line 63
    .line 64
    iput-object p5, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;->d:Landroid/widget/TextView;

    .line 65
    .line 66
    const p5, 0x7f0a04ac

    .line 67
    .line 68
    .line 69
    invoke-virtual {p4, p5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object p5

    .line 73
    check-cast p5, Landroid/widget/TextView;

    .line 74
    .line 75
    iput-object p5, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;->e:Landroid/widget/TextView;

    .line 76
    .line 77
    const p5, 0x7f0a04a2

    .line 78
    .line 79
    .line 80
    invoke-virtual {p4, p5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object p5

    .line 84
    check-cast p5, Landroid/widget/CheckBox;

    .line 85
    .line 86
    iput-object p5, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;->f:Landroid/widget/CheckBox;

    .line 87
    .line 88
    invoke-virtual {p4, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 89
    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_0
    invoke-virtual {p4}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p3

    .line 96
    check-cast p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;

    .line 97
    .line 98
    :goto_0
    iget-object p5, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->a:Ljava/util/List;

    .line 99
    .line 100
    invoke-interface {p5, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object p5

    .line 104
    check-cast p5, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$d;

    .line 105
    .line 106
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 107
    .line 108
    invoke-virtual {p5}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$d;->b()Lorg/json/JSONArray;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-static {v0, v1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->z3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;Lorg/json/JSONArray;I)Lorg/json/JSONObject;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {p5}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$d;->a()Lcom/auraudio/music/online/sony/CouponBean;

    .line 117
    .line 118
    .line 119
    move-result-object p5

    .line 120
    const/4 v1, 0x1

    .line 121
    const/4 v2, 0x0

    .line 122
    const/4 v3, 0x0

    .line 123
    const/4 v4, 0x1

    .line 124
    const/4 v5, 0x0

    .line 125
    :goto_1
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 126
    .line 127
    invoke-static {v6}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)Ljava/util/List;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 132
    .line 133
    .line 134
    move-result v6

    .line 135
    if-ge v3, v6, :cond_3

    .line 136
    .line 137
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 138
    .line 139
    invoke-static {v6}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)Ljava/util/List;

    .line 140
    .line 141
    .line 142
    move-result-object v6

    .line 143
    invoke-interface {v6, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 144
    .line 145
    .line 146
    move-result-object v6

    .line 147
    check-cast v6, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;

    .line 148
    .line 149
    invoke-virtual {v6}, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->getChildPost()I

    .line 150
    .line 151
    .line 152
    move-result v7

    .line 153
    if-ne v7, p2, :cond_2

    .line 154
    .line 155
    invoke-virtual {v6}, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->getGroupPost()I

    .line 156
    .line 157
    .line 158
    move-result v6

    .line 159
    if-ne v6, p1, :cond_1

    .line 160
    .line 161
    const/4 v5, 0x1

    .line 162
    goto :goto_2

    .line 163
    :cond_1
    const/4 v4, 0x0

    .line 164
    :cond_2
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 165
    .line 166
    goto :goto_1

    .line 167
    :cond_3
    iget-object p1, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;->f:Landroid/widget/CheckBox;

    .line 168
    .line 169
    const/4 p2, 0x4

    .line 170
    if-eqz v4, :cond_4

    .line 171
    .line 172
    const/4 v1, 0x0

    .line 173
    goto :goto_3

    .line 174
    :cond_4
    const/4 v1, 0x4

    .line 175
    :goto_3
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 176
    .line 177
    .line 178
    iget-object p1, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;->f:Landroid/widget/CheckBox;

    .line 179
    .line 180
    invoke-virtual {p1, v5}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {p5}, Lcom/auraudio/music/online/sony/CouponBean;->getMusicId()I

    .line 184
    .line 185
    .line 186
    move-result p1

    .line 187
    const-string v1, "icon"

    .line 188
    .line 189
    if-eqz p1, :cond_5

    .line 190
    .line 191
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 192
    .line 193
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->B3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object p1

    .line 197
    goto :goto_4

    .line 198
    :cond_5
    invoke-virtual {p5}, Lcom/auraudio/music/online/sony/CouponBean;->getAlbumId()I

    .line 199
    .line 200
    .line 201
    move-result p1

    .line 202
    const-string v3, "normal"

    .line 203
    .line 204
    const-string v6, "icons"

    .line 205
    .line 206
    if-eqz p1, :cond_6

    .line 207
    .line 208
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 209
    .line 210
    invoke-static {p1, v0, v6}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->B3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 211
    .line 212
    .line 213
    move-result-object p1

    .line 214
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 215
    .line 216
    invoke-static {v1, p1, v3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->C3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    goto :goto_4

    .line 221
    :cond_6
    invoke-virtual {p5}, Lcom/auraudio/music/online/sony/CouponBean;->getType()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    const-string v7, "T"

    .line 226
    .line 227
    invoke-virtual {p1, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result p1

    .line 231
    if-eqz p1, :cond_7

    .line 232
    .line 233
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 234
    .line 235
    invoke-static {p1, v0, v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->B3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object p1

    .line 239
    goto :goto_4

    .line 240
    :cond_7
    invoke-virtual {p5}, Lcom/auraudio/music/online/sony/CouponBean;->getType()Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    const-string v1, "A"

    .line 245
    .line 246
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result p1

    .line 250
    if-eqz p1, :cond_8

    .line 251
    .line 252
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 253
    .line 254
    invoke-static {p1, v0, v6}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->B3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 255
    .line 256
    .line 257
    move-result-object p1

    .line 258
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 259
    .line 260
    invoke-static {v1, p1, v3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->C3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 261
    .line 262
    .line 263
    move-result-object p1

    .line 264
    goto :goto_4

    .line 265
    :cond_8
    const-string p1, ""

    .line 266
    .line 267
    :goto_4
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 268
    .line 269
    iget-object v3, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;->a:Landroid/widget/ImageView;

    .line 270
    .line 271
    invoke-static {v1, p1, v3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->D3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 272
    .line 273
    .line 274
    iget-object p1, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;->b:Landroid/widget/TextView;

    .line 275
    .line 276
    const v1, 0x7f0600e6

    .line 277
    .line 278
    .line 279
    const v3, 0x7f0600e5

    .line 280
    .line 281
    .line 282
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 283
    .line 284
    invoke-virtual {v6}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 285
    .line 286
    .line 287
    move-result-object v6

    .line 288
    if-eqz v4, :cond_9

    .line 289
    .line 290
    invoke-virtual {v6, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 291
    .line 292
    .line 293
    move-result v6

    .line 294
    goto :goto_5

    .line 295
    :cond_9
    invoke-virtual {v6, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 296
    .line 297
    .line 298
    move-result v6

    .line 299
    :goto_5
    invoke-virtual {p1, v6}, Landroid/widget/TextView;->setTextColor(I)V

    .line 300
    .line 301
    .line 302
    iget-object p1, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;->c:Landroid/widget/TextView;

    .line 303
    .line 304
    iget-object v6, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 305
    .line 306
    invoke-virtual {v6}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 307
    .line 308
    .line 309
    move-result-object v6

    .line 310
    if-eqz v4, :cond_a

    .line 311
    .line 312
    invoke-virtual {v6, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 313
    .line 314
    .line 315
    move-result v6

    .line 316
    goto :goto_6

    .line 317
    :cond_a
    invoke-virtual {v6, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 318
    .line 319
    .line 320
    move-result v6

    .line 321
    :goto_6
    invoke-virtual {p1, v6}, Landroid/widget/TextView;->setTextColor(I)V

    .line 322
    .line 323
    .line 324
    iget-object p1, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;->e:Landroid/widget/TextView;

    .line 325
    .line 326
    if-eqz v4, :cond_b

    .line 327
    .line 328
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 329
    .line 330
    invoke-virtual {v1}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 331
    .line 332
    .line 333
    move-result-object v1

    .line 334
    invoke-virtual {v1, v3}, Landroid/content/res/Resources;->getColor(I)I

    .line 335
    .line 336
    .line 337
    move-result v1

    .line 338
    goto :goto_7

    .line 339
    :cond_b
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 340
    .line 341
    invoke-virtual {v3}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 342
    .line 343
    .line 344
    move-result-object v3

    .line 345
    invoke-virtual {v3, v1}, Landroid/content/res/Resources;->getColor(I)I

    .line 346
    .line 347
    .line 348
    move-result v1

    .line 349
    :goto_7
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 350
    .line 351
    .line 352
    iget-object p1, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;->b:Landroid/widget/TextView;

    .line 353
    .line 354
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 355
    .line 356
    const-string v3, "name"

    .line 357
    .line 358
    invoke-static {v1, v0, v3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->B3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v1

    .line 362
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 363
    .line 364
    .line 365
    iget-object p1, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;->c:Landroid/widget/TextView;

    .line 366
    .line 367
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 368
    .line 369
    const-string v3, "artist"

    .line 370
    .line 371
    invoke-static {v1, v0, v3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->B3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v1

    .line 375
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 376
    .line 377
    .line 378
    const-string p1, "price"

    .line 379
    .line 380
    const-string v1, "\u00a5"

    .line 381
    .line 382
    if-eqz v5, :cond_c

    .line 383
    .line 384
    iget-object p2, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;->d:Landroid/widget/TextView;

    .line 385
    .line 386
    invoke-virtual {p2, v2}, Landroid/view/View;->setVisibility(I)V

    .line 387
    .line 388
    .line 389
    iget-object p2, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;->d:Landroid/widget/TextView;

    .line 390
    .line 391
    invoke-virtual {p2}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 392
    .line 393
    .line 394
    move-result-object p2

    .line 395
    const/16 v2, 0x10

    .line 396
    .line 397
    invoke-virtual {p2, v2}, Landroid/graphics/Paint;->setFlags(I)V

    .line 398
    .line 399
    .line 400
    iget-object p2, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;->d:Landroid/widget/TextView;

    .line 401
    .line 402
    new-instance v2, Ljava/lang/StringBuilder;

    .line 403
    .line 404
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 405
    .line 406
    .line 407
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 408
    .line 409
    .line 410
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 411
    .line 412
    invoke-static {v3, v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->B3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 413
    .line 414
    .line 415
    move-result-object v3

    .line 416
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 417
    .line 418
    .line 419
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 420
    .line 421
    .line 422
    move-result-object v2

    .line 423
    invoke-virtual {p2, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 424
    .line 425
    .line 426
    iget-object p2, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;->e:Landroid/widget/TextView;

    .line 427
    .line 428
    new-instance p3, Ljava/lang/StringBuilder;

    .line 429
    .line 430
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 431
    .line 432
    .line 433
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 434
    .line 435
    .line 436
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 437
    .line 438
    invoke-static {v1, v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->E3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;Lorg/json/JSONObject;Ljava/lang/String;)D

    .line 439
    .line 440
    .line 441
    move-result-wide v0

    .line 442
    invoke-virtual {p5}, Lcom/auraudio/music/online/sony/CouponBean;->getDiscount()I

    .line 443
    .line 444
    .line 445
    move-result p1

    .line 446
    int-to-double v2, p1

    .line 447
    mul-double v0, v0, v2

    .line 448
    .line 449
    const-wide/high16 v2, 0x4059000000000000L    # 100.0

    .line 450
    .line 451
    div-double/2addr v0, v2

    .line 452
    invoke-virtual {p3, v0, v1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 453
    .line 454
    .line 455
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object p1

    .line 459
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 460
    .line 461
    .line 462
    goto :goto_8

    .line 463
    :cond_c
    iget-object p5, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;->d:Landroid/widget/TextView;

    .line 464
    .line 465
    invoke-virtual {p5, p2}, Landroid/view/View;->setVisibility(I)V

    .line 466
    .line 467
    .line 468
    iget-object p2, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c$a;->e:Landroid/widget/TextView;

    .line 469
    .line 470
    new-instance p3, Ljava/lang/StringBuilder;

    .line 471
    .line 472
    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 473
    .line 474
    .line 475
    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 476
    .line 477
    .line 478
    iget-object p5, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 479
    .line 480
    invoke-static {p5, v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->B3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 481
    .line 482
    .line 483
    move-result-object p1

    .line 484
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 485
    .line 486
    .line 487
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 488
    .line 489
    .line 490
    move-result-object p1

    .line 491
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 492
    .line 493
    .line 494
    :goto_8
    return-object p4
.end method

.method public getChildrenCount(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$d;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$d;->b()Lorg/json/JSONArray;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public getGroup(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public getGroupCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getGroupId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public getGroupView(IZLandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 2

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 4
    .line 5
    invoke-static {p2}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    const p3, 0x7f0d02bb

    .line 10
    .line 11
    .line 12
    const/4 p4, 0x0

    .line 13
    invoke-static {p2, p3, p4}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object p3

    .line 17
    :cond_0
    const p2, 0x7f0a06f9

    .line 18
    .line 19
    .line 20
    invoke-virtual {p3, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    check-cast p2, Landroid/widget/TextView;

    .line 25
    .line 26
    iget-object p4, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->a:Ljava/util/List;

    .line 27
    .line 28
    invoke-interface {p4, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p4

    .line 32
    check-cast p4, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$d;

    .line 33
    .line 34
    invoke-virtual {p4}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$d;->a()Lcom/auraudio/music/online/sony/CouponBean;

    .line 35
    .line 36
    .line 37
    move-result-object p4

    .line 38
    invoke-virtual {p4}, Lcom/auraudio/music/online/sony/CouponBean;->getTitle()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p4

    .line 42
    invoke-virtual {p2, p4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 43
    .line 44
    .line 45
    const p2, 0x7f0a0213

    .line 46
    .line 47
    .line 48
    invoke-virtual {p3, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    check-cast p2, Landroid/widget/CheckBox;

    .line 53
    .line 54
    const/4 p4, 0x0

    .line 55
    const/4 v0, 0x0

    .line 56
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 57
    .line 58
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)Ljava/util/List;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    if-ge v0, v1, :cond_2

    .line 67
    .line 68
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity$c;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;

    .line 69
    .line 70
    invoke-static {v1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;->w3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyOrderCouponMallActivity;)Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    check-cast v1, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;

    .line 79
    .line 80
    invoke-virtual {v1}, Lcom/auraudio/music/tools/HibyPayTool$CheckCoupon;->getGroupPost()I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-ne v1, p1, :cond_1

    .line 85
    .line 86
    const/4 p4, 0x1

    .line 87
    goto :goto_1

    .line 88
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_2
    :goto_1
    invoke-virtual {p2, p4}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 92
    .line 93
    .line 94
    return-object p3
.end method

.method public hasStableIds()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public isChildSelectable(II)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method
