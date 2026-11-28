.class public Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e$a;
    }
.end annotation


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/online/sony/CouponBean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;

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
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e;->a:Ljava/util/List;

    .line 12
    .line 13
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e;->b(Ljava/util/List;)V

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
            "Lcom/auraudio/music/online/sony/CouponBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e;->a:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e;->a:Ljava/util/List;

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
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e;->a:Ljava/util/List;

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
    .locals 4

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e;->b:Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity;

    .line 4
    .line 5
    invoke-virtual {p2}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    const p3, 0x7f0d02bd

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    invoke-virtual {p2, p3, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e$a;

    .line 22
    .line 23
    invoke-direct {p3, p0}, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e;)V

    .line 24
    .line 25
    .line 26
    const v0, 0x7f0a06f8

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Landroid/widget/TextView;

    .line 34
    .line 35
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e$a;->a:Landroid/widget/TextView;

    .line 36
    .line 37
    const v0, 0x7f0a06f9

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Landroid/widget/TextView;

    .line 45
    .line 46
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e$a;->b:Landroid/widget/TextView;

    .line 47
    .line 48
    const v0, 0x7f0a06f5

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    check-cast v0, Landroid/widget/TextView;

    .line 56
    .line 57
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e$a;->c:Landroid/widget/TextView;

    .line 58
    .line 59
    const v0, 0x7f0a06f4

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    check-cast v0, Landroid/widget/TextView;

    .line 67
    .line 68
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e$a;->d:Landroid/widget/TextView;

    .line 69
    .line 70
    const v0, 0x7f0a06f6

    .line 71
    .line 72
    .line 73
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Landroid/widget/TextView;

    .line 78
    .line 79
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e$a;->e:Landroid/widget/TextView;

    .line 80
    .line 81
    const v0, 0x7f0a06fa

    .line 82
    .line 83
    .line 84
    invoke-virtual {p2, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Landroid/widget/TextView;

    .line 89
    .line 90
    iput-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e$a;->f:Landroid/widget/TextView;

    .line 91
    .line 92
    invoke-virtual {p2, p3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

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
    move-result-object p3

    .line 100
    check-cast p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e$a;

    .line 101
    .line 102
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e;->a:Ljava/util/List;

    .line 103
    .line 104
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    check-cast p1, Lcom/auraudio/music/online/sony/CouponBean;

    .line 109
    .line 110
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/CouponBean;->getMusicId()I

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    const-string v1, "\u5355\u66f2\u52b5"

    .line 115
    .line 116
    const-string v2, "\u9650\u5b9a"

    .line 117
    .line 118
    if-eqz v0, :cond_1

    .line 119
    .line 120
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e$a;->a:Landroid/widget/TextView;

    .line 121
    .line 122
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 123
    .line 124
    .line 125
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e$a;->f:Landroid/widget/TextView;

    .line 126
    .line 127
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 128
    .line 129
    .line 130
    goto :goto_1

    .line 131
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/CouponBean;->getAlbumId()I

    .line 132
    .line 133
    .line 134
    move-result v0

    .line 135
    const-string v3, "\u4e13\u8f91\u52b5"

    .line 136
    .line 137
    if-eqz v0, :cond_2

    .line 138
    .line 139
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e$a;->a:Landroid/widget/TextView;

    .line 140
    .line 141
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 142
    .line 143
    .line 144
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e$a;->f:Landroid/widget/TextView;

    .line 145
    .line 146
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 147
    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_2
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e$a;->a:Landroid/widget/TextView;

    .line 151
    .line 152
    const-string v2, "\u901a\u7528"

    .line 153
    .line 154
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/CouponBean;->getType()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    const-string v2, "A"

    .line 162
    .line 163
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    if-eqz v0, :cond_3

    .line 168
    .line 169
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e$a;->f:Landroid/widget/TextView;

    .line 170
    .line 171
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 172
    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_3
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/CouponBean;->getType()Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    const-string v2, "T"

    .line 180
    .line 181
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    if-eqz v0, :cond_4

    .line 186
    .line 187
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e$a;->f:Landroid/widget/TextView;

    .line 188
    .line 189
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 190
    .line 191
    .line 192
    :cond_4
    :goto_1
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e$a;->b:Landroid/widget/TextView;

    .line 193
    .line 194
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/CouponBean;->getTitle()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 199
    .line 200
    .line 201
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e$a;->c:Landroid/widget/TextView;

    .line 202
    .line 203
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/CouponBean;->getDescription()Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/CouponBean;->getDiscount()I

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    if-nez v0, :cond_5

    .line 215
    .line 216
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e$a;->e:Landroid/widget/TextView;

    .line 217
    .line 218
    const-string v1, "\u514d\u8d39"

    .line 219
    .line 220
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 221
    .line 222
    .line 223
    goto :goto_2

    .line 224
    :cond_5
    iget-object v0, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e$a;->e:Landroid/widget/TextView;

    .line 225
    .line 226
    new-instance v1, Ljava/lang/StringBuilder;

    .line 227
    .line 228
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 229
    .line 230
    .line 231
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/CouponBean;->getDiscount()I

    .line 232
    .line 233
    .line 234
    move-result v2

    .line 235
    div-int/lit8 v2, v2, 0xa

    .line 236
    .line 237
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    const-string v2, "\u6298"

    .line 241
    .line 242
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 250
    .line 251
    .line 252
    :goto_2
    iget-object p3, p3, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyDownloadRedeemActivity$e$a;->d:Landroid/widget/TextView;

    .line 253
    .line 254
    new-instance v0, Ljava/lang/StringBuilder;

    .line 255
    .line 256
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 257
    .line 258
    .line 259
    const-string v1, "\u6709\u6548\u671f\uff1a"

    .line 260
    .line 261
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    invoke-virtual {p1}, Lcom/auraudio/music/online/sony/CouponBean;->getExpireDate()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object p1

    .line 268
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object p1

    .line 275
    invoke-virtual {p3, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 276
    .line 277
    .line 278
    return-object p2
.end method
