.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e$a;
    }
.end annotation


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPaidMusic;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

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
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;->a:Ljava/util/List;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;->b(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final b(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPaidMusic;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;->a:Ljava/util/List;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public getCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;->a:Ljava/util/List;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;->a:Ljava/util/List;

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

.method public getItemId(I)J
    .locals 2

    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 5

    .line 1
    const/4 p3, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 5
    .line 6
    invoke-virtual {p2}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    const v0, 0x7f0d02c1

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2, v0, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e$a;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;)V

    .line 24
    .line 25
    .line 26
    const v1, 0x7f0a04b4

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Landroid/widget/ImageView;

    .line 34
    .line 35
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e$a;->e:Landroid/widget/ImageView;

    .line 36
    .line 37
    const v1, 0x7f0a06c0

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Landroid/widget/TextView;

    .line 45
    .line 46
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e$a;->a:Landroid/widget/TextView;

    .line 47
    .line 48
    const v1, 0x7f0a04b5

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Landroid/widget/TextView;

    .line 56
    .line 57
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e$a;->b:Landroid/widget/TextView;

    .line 58
    .line 59
    const v1, 0x7f0a04b7

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Landroid/widget/TextView;

    .line 67
    .line 68
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e$a;->c:Landroid/widget/TextView;

    .line 69
    .line 70
    const v1, 0x7f0a06bf

    .line 71
    .line 72
    .line 73
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    check-cast v1, Landroid/widget/TextView;

    .line 78
    .line 79
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e$a;->d:Landroid/widget/TextView;

    .line 80
    .line 81
    const v1, 0x7f0a026c

    .line 82
    .line 83
    .line 84
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Landroid/widget/TextView;

    .line 89
    .line 90
    iput-object v1, v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e$a;->f:Landroid/widget/TextView;

    .line 91
    .line 92
    invoke-virtual {p2, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    check-cast v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e$a;

    .line 101
    .line 102
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;->a:Ljava/util/List;

    .line 103
    .line 104
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPaidMusic;

    .line 109
    .line 110
    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    .line 111
    .line 112
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPaidMusic;->getAlbum()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v2

    .line 116
    invoke-direct {v1, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_1

    .line 117
    .line 118
    .line 119
    :try_start_1
    const-string p3, "icons"

    .line 120
    .line 121
    invoke-virtual {v1, p3}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 122
    .line 123
    .line 124
    move-result-object p3

    .line 125
    const-string v2, "large"

    .line 126
    .line 127
    invoke-virtual {p3, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p3
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    .line 131
    goto :goto_2

    .line 132
    :catch_0
    move-exception p3

    .line 133
    goto :goto_1

    .line 134
    :catch_1
    move-exception v1

    .line 135
    move-object v4, v1

    .line 136
    move-object v1, p3

    .line 137
    move-object p3, v4

    .line 138
    :goto_1
    invoke-static {p3}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 139
    .line 140
    .line 141
    const-string p3, ""

    .line 142
    .line 143
    :goto_2
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 144
    .line 145
    iget-object v3, v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e$a;->e:Landroid/widget/ImageView;

    .line 146
    .line 147
    invoke-static {v2, p3, v3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->z3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 148
    .line 149
    .line 150
    iget-object p3, v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e$a;->a:Landroid/widget/TextView;

    .line 151
    .line 152
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPaidMusic;->getAcquistionTime()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v2

    .line 156
    invoke-virtual {p3, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 157
    .line 158
    .line 159
    iget-object p3, v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e$a;->b:Landroid/widget/TextView;

    .line 160
    .line 161
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 162
    .line 163
    const-string v3, "name"

    .line 164
    .line 165
    invoke-static {v2, v1, v3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    invoke-virtual {p3, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 170
    .line 171
    .line 172
    iget-object p3, v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e$a;->c:Landroid/widget/TextView;

    .line 173
    .line 174
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 175
    .line 176
    const-string v3, "artist"

    .line 177
    .line 178
    invoke-static {v2, v1, v3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    invoke-virtual {p3, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 183
    .line 184
    .line 185
    iget-object p3, v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e$a;->d:Landroid/widget/TextView;

    .line 186
    .line 187
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPaidMusic;->getGoodType()Ljava/lang/String;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    const-string v3, "A"

    .line 192
    .line 193
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v2

    .line 197
    if-eqz v2, :cond_1

    .line 198
    .line 199
    const-string p1, "\u5df2\u8d2d:\u6574\u5f20\u4e13\u8f91"

    .line 200
    .line 201
    goto :goto_3

    .line 202
    :cond_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 203
    .line 204
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 205
    .line 206
    .line 207
    const-string v3, "\u5df2\u8d2d:"

    .line 208
    .line 209
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyPaidMusic;->getPaidTraksCount()I

    .line 213
    .line 214
    .line 215
    move-result p1

    .line 216
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 217
    .line 218
    .line 219
    const-string p1, "\u9996\u5355\u66f2"

    .line 220
    .line 221
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 222
    .line 223
    .line 224
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    :goto_3
    invoke-virtual {p3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 229
    .line 230
    .line 231
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;

    .line 232
    .line 233
    const-string p3, "trackList"

    .line 234
    .line 235
    invoke-static {p1, v1, p3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->A3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;Lorg/json/JSONObject;Ljava/lang/String;)Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object p3

    .line 239
    invoke-static {p1, p3}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;->B3(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity;Ljava/lang/String;)I

    .line 240
    .line 241
    .line 242
    move-result p1

    .line 243
    iget-object p3, v0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyPurchasedMallActivity$e$a;->f:Landroid/widget/TextView;

    .line 244
    .line 245
    new-instance v0, Ljava/lang/StringBuilder;

    .line 246
    .line 247
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 248
    .line 249
    .line 250
    const-string v1, "\u5df2\u4e0b\u8f7d:"

    .line 251
    .line 252
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 253
    .line 254
    .line 255
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 256
    .line 257
    .line 258
    const-string p1, "\u9996\u6b4c\u66f2"

    .line 259
    .line 260
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 261
    .line 262
    .line 263
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 264
    .line 265
    .line 266
    move-result-object p1

    .line 267
    invoke-virtual {p3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 268
    .line 269
    .line 270
    return-object p2
.end method
