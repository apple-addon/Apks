.class public Lq8/W2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lq8/w0;


# static fields
.field public static final a:LR6/b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LR6/b;

    .line 2
    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, v1}, LR6/b;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq8/W2;->a:LR6/b;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static A(I)I
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eqz p0, :cond_5

    .line 3
    .line 4
    const/4 v1, 0x2

    .line 5
    if-eq p0, v0, :cond_4

    .line 6
    .line 7
    if-eq p0, v1, :cond_3

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p0, v0, :cond_2

    .line 11
    .line 12
    const/4 v0, 0x4

    .line 13
    if-eq p0, v0, :cond_1

    .line 14
    .line 15
    const/4 v0, 0x5

    .line 16
    if-eq p0, v0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    return p0

    .line 20
    :cond_0
    const/16 p0, 0x21

    .line 21
    .line 22
    return p0

    .line 23
    :cond_1
    const/16 p0, 0x1e

    .line 24
    .line 25
    return p0

    .line 26
    :cond_2
    const/16 p0, 0x1b

    .line 27
    .line 28
    return p0

    .line 29
    :cond_3
    const/16 p0, 0x1a

    .line 30
    .line 31
    return p0

    .line 32
    :cond_4
    return v1

    .line 33
    :cond_5
    return v0
.end method

.method public static B(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/apple/android/music/model/RadioStation;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/apple/android/music/model/RadioStation;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/model/RadioStation;->getStationProviderName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public static N(Landroid/widget/TextView;Ljava/lang/String;)V
    .locals 2

    .line 1
    const/4 v0, 0x4

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    invoke-virtual {p0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void

    .line 25
    :cond_1
    const/4 p1, 0x0

    .line 26
    invoke-virtual {p0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0}, Landroid/view/View;->setVisibility(I)V

    .line 30
    .line 31
    .line 32
    return-void
.end method

.method public static O(Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)I
    .locals 8

    .line 1
    if-nez p0, :cond_1

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    const p0, 0x7f080550

    .line 6
    .line 7
    .line 8
    return p0

    .line 9
    :cond_0
    const p0, 0x7f080551

    .line 10
    .line 11
    .line 12
    return p0

    .line 13
    :cond_1
    invoke-interface {p0}, Lcom/apple/android/music/model/ContentTypeAware;->getContentType()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x4

    .line 18
    if-eq v0, v1, :cond_2

    .line 19
    .line 20
    new-instance v1, Lq8/M2;

    .line 21
    .line 22
    invoke-direct {v1, p1}, Lq8/M2;-><init>(Z)V

    .line 23
    .line 24
    .line 25
    new-instance v2, Lq8/N2;

    .line 26
    .line 27
    invoke-direct {v2, p1}, Lq8/N2;-><init>(Z)V

    .line 28
    .line 29
    .line 30
    new-instance v3, LUa/S;

    .line 31
    .line 32
    const/4 p0, 0x7

    .line 33
    invoke-direct {v3, p0}, LUa/S;-><init>(I)V

    .line 34
    .line 35
    .line 36
    new-instance v4, Lq8/O2;

    .line 37
    .line 38
    invoke-direct {v4, p1}, Lq8/O2;-><init>(Z)V

    .line 39
    .line 40
    .line 41
    new-instance v5, Lq8/P2;

    .line 42
    .line 43
    invoke-direct {v5, p1}, Lq8/P2;-><init>(Z)V

    .line 44
    .line 45
    .line 46
    new-instance v6, LUa/S;

    .line 47
    .line 48
    const/4 p0, 0x7

    .line 49
    invoke-direct {v6, p0}, LUa/S;-><init>(I)V

    .line 50
    .line 51
    .line 52
    new-instance v7, Lq8/Q2;

    .line 53
    .line 54
    invoke-direct {v7, p1}, Lq8/Q2;-><init>(Z)V

    .line 55
    .line 56
    .line 57
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/model/ContentTypeAware;->executeByContentType(ILoi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    check-cast p0, Ljava/lang/Integer;

    .line 62
    .line 63
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 64
    .line 65
    .line 66
    move-result p0

    .line 67
    return p0

    .line 68
    :cond_2
    new-instance v0, Lq8/R2;

    .line 69
    .line 70
    invoke-direct {v0, p1}, Lq8/R2;-><init>(Z)V

    .line 71
    .line 72
    .line 73
    new-instance v1, Lq8/S2;

    .line 74
    .line 75
    invoke-direct {v1, p1}, Lq8/S2;-><init>(Z)V

    .line 76
    .line 77
    .line 78
    new-instance v2, Lq8/T2;

    .line 79
    .line 80
    invoke-direct {v2, p1}, Lq8/T2;-><init>(Z)V

    .line 81
    .line 82
    .line 83
    new-instance v3, Lq8/U2;

    .line 84
    .line 85
    invoke-direct {v3, p1}, Lq8/U2;-><init>(Z)V

    .line 86
    .line 87
    .line 88
    invoke-static {p0, v0, v1, v2, v3}, Lcom/apple/android/music/model/ContentTypeAware;->executeByPlaylistType(Lcom/apple/android/music/model/ContentTypeAware;Loi/a;Loi/a;Loi/a;Loi/a;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object p0

    .line 92
    check-cast p0, Ljava/lang/Integer;

    .line 93
    .line 94
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    return p0
.end method


# virtual methods
.method public C(Landroid/widget/ImageView;Lcom/apple/android/music/model/CollectionItemView;Z)V
    .locals 6

    .line 1
    if-nez p2, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    const/4 v0, 0x1

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eq p0, v0, :cond_2

    .line 11
    .line 12
    const/4 v2, 0x2

    .line 13
    if-eq p0, v2, :cond_2

    .line 14
    .line 15
    const/16 v2, 0x1e

    .line 16
    .line 17
    if-eq p0, v2, :cond_2

    .line 18
    .line 19
    const/16 v2, 0x1b

    .line 20
    .line 21
    if-eq p0, v2, :cond_2

    .line 22
    .line 23
    const/4 v2, 0x4

    .line 24
    if-eq p0, v2, :cond_2

    .line 25
    .line 26
    const/4 v2, 0x3

    .line 27
    if-eq p0, v2, :cond_2

    .line 28
    .line 29
    const/4 v2, 0x5

    .line 30
    if-eq p0, v2, :cond_2

    .line 31
    .line 32
    const/16 v2, 0x24

    .line 33
    .line 34
    if-ne p0, v2, :cond_1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    :goto_0
    instance-of p0, p2, Lcom/apple/android/music/model/BaseContentItem;

    .line 45
    .line 46
    if-eqz p0, :cond_3

    .line 47
    .line 48
    move-object p0, p2

    .line 49
    check-cast p0, Lcom/apple/android/music/model/BaseContentItem;

    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_3
    move-object p0, v1

    .line 53
    :goto_1
    invoke-static {}, Lt8/e;->a()Lt8/e;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v3

    .line 61
    invoke-virtual {v2, v3}, Lt8/e;->b(Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    invoke-static {}, Lt8/e;->a()Lt8/e;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    const-string v5, "id"

    .line 74
    .line 75
    invoke-static {v4, v5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    iget-object v3, v3, Lt8/e;->a:Ljava/util/HashMap;

    .line 79
    .line 80
    invoke-virtual {v3, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    check-cast v3, Lt8/d;

    .line 85
    .line 86
    const/4 v4, 0x0

    .line 87
    if-eqz v3, :cond_4

    .line 88
    .line 89
    sget-object v5, Lt8/d;->REQUEST_RECEIVED:Lt8/d;

    .line 90
    .line 91
    if-ne v3, v5, :cond_4

    .line 92
    .line 93
    move v3, v0

    .line 94
    goto :goto_2

    .line 95
    :cond_4
    move v3, v4

    .line 96
    :goto_2
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    if-eqz v5, :cond_5

    .line 104
    .line 105
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    const v5, 0x7f140237

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-virtual {p1, v0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 117
    .line 118
    .line 119
    move v0, v4

    .line 120
    goto :goto_3

    .line 121
    :cond_5
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 122
    .line 123
    .line 124
    move-result v4

    .line 125
    if-eqz v4, :cond_6

    .line 126
    .line 127
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    const v5, 0x7f140236

    .line 132
    .line 133
    .line 134
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v4

    .line 138
    invoke-virtual {p1, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 139
    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_6
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    const v5, 0x7f140224

    .line 147
    .line 148
    .line 149
    invoke-virtual {v4, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v4

    .line 153
    invoke-virtual {p1, v4}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 154
    .line 155
    .line 156
    :goto_3
    if-nez p3, :cond_7

    .line 157
    .line 158
    if-eqz v0, :cond_7

    .line 159
    .line 160
    new-instance v0, Lq8/V2;

    .line 161
    .line 162
    invoke-direct {v0}, Landroid/view/View$AccessibilityDelegate;-><init>()V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p1, v0}, Landroid/view/View;->setAccessibilityDelegate(Landroid/view/View$AccessibilityDelegate;)V

    .line 166
    .line 167
    .line 168
    :cond_7
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isDownloaded()Z

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    if-eqz v0, :cond_8

    .line 173
    .line 174
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    const p0, 0x7f0804c0

    .line 178
    .line 179
    .line 180
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 181
    .line 182
    .line 183
    return-void

    .line 184
    :cond_8
    invoke-virtual {p0}, Lcom/apple/android/music/model/BaseContentItem;->isDownloading()Z

    .line 185
    .line 186
    .line 187
    move-result p0

    .line 188
    if-nez p0, :cond_9

    .line 189
    .line 190
    if-nez v2, :cond_9

    .line 191
    .line 192
    if-eqz v3, :cond_a

    .line 193
    .line 194
    :cond_9
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->m()Z

    .line 195
    .line 196
    .line 197
    move-result p0

    .line 198
    if-eqz p0, :cond_a

    .line 199
    .line 200
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    const p0, 0x7f0804c3

    .line 204
    .line 205
    .line 206
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 207
    .line 208
    .line 209
    return-void

    .line 210
    :cond_a
    if-eqz p3, :cond_b

    .line 211
    .line 212
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 213
    .line 214
    .line 215
    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 216
    .line 217
    .line 218
    return-void

    .line 219
    :cond_b
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isInLibrary()Z

    .line 220
    .line 221
    .line 222
    move-result p0

    .line 223
    if-eqz p0, :cond_c

    .line 224
    .line 225
    const p0, 0x7f0805e9

    .line 226
    .line 227
    .line 228
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 229
    .line 230
    .line 231
    return-void

    .line 232
    :cond_c
    const p0, 0x7f0805e8

    .line 233
    .line 234
    .line 235
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 236
    .line 237
    .line 238
    return-void
.end method

.method public final D(Landroid/widget/CheckBox;Z)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->isEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1, p2}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public final E(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getDescription()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_1

    .line 8
    .line 9
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getDescription()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getDescription()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-static {p0}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const-string p0, ""

    .line 25
    .line 26
    :goto_0
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    const/16 p0, 0x8

    .line 31
    .line 32
    invoke-virtual {p1, p0}, Landroid/view/View;->setVisibility(I)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public final F(Landroid/view/View;IZ)V
    .locals 0

    .line 1
    const/4 p0, 0x4

    .line 2
    if-eq p2, p0, :cond_1

    .line 3
    .line 4
    if-eqz p3, :cond_0

    .line 5
    .line 6
    const/16 p0, 0x8

    .line 7
    .line 8
    invoke-virtual {p1, p0}, Landroid/view/View;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void

    .line 12
    :cond_1
    if-eqz p3, :cond_2

    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    invoke-virtual {p1, p0}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_2
    invoke-virtual {p1, p0}, Landroid/view/View;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public final G(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V
    .locals 0

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    sget-object p3, Lka/d;->a:Lai/t;

    .line 12
    .line 13
    invoke-static {p0, p2}, Lka/d$a;->j(Landroid/content/Context;Ljava/lang/String;)Landroid/text/SpannableString;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public final H(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    sget p0, Lq8/I8;->b:I

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    :goto_0
    const/16 p0, 0x8

    .line 25
    .line 26
    :goto_1
    invoke-virtual {p1, p0}, Landroid/view/View;->setVisibility(I)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public final I(Landroid/view/View;IZ)V
    .locals 2

    .line 1
    const/4 p0, 0x2

    .line 2
    const/4 v0, 0x4

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eq p2, p0, :cond_4

    .line 5
    .line 6
    const/4 p0, 0x3

    .line 7
    if-eq p2, p0, :cond_1

    .line 8
    .line 9
    if-eqz p3, :cond_0

    .line 10
    .line 11
    const/16 p0, 0x8

    .line 12
    .line 13
    invoke-virtual {p1, p0}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void

    .line 17
    :cond_1
    if-eqz p3, :cond_3

    .line 18
    .line 19
    instance-of p0, p1, Landroid/widget/TextView;

    .line 20
    .line 21
    if-eqz p0, :cond_2

    .line 22
    .line 23
    move-object p0, p1

    .line 24
    check-cast p0, Landroid/widget/TextView;

    .line 25
    .line 26
    const p2, 0x7f1407e8

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p2}, Landroid/widget/TextView;->setText(I)V

    .line 30
    .line 31
    .line 32
    :cond_2
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :cond_3
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 37
    .line 38
    .line 39
    return-void

    .line 40
    :cond_4
    if-eqz p3, :cond_6

    .line 41
    .line 42
    instance-of p0, p1, Landroid/widget/TextView;

    .line 43
    .line 44
    if-eqz p0, :cond_5

    .line 45
    .line 46
    move-object p0, p1

    .line 47
    check-cast p0, Landroid/widget/TextView;

    .line 48
    .line 49
    const p2, 0x7f1407e9

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0, p2}, Landroid/widget/TextView;->setText(I)V

    .line 53
    .line 54
    .line 55
    :cond_5
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_6
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 60
    .line 61
    .line 62
    return-void
.end method

.method public final J(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Lq8/W2;->B(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    const/4 p0, 0x0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/16 p0, 0x8

    .line 19
    .line 20
    :goto_0
    invoke-virtual {p1, p0}, Landroid/view/View;->setVisibility(I)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    invoke-static {p2}, Lq8/W2;->B(Lcom/apple/android/music/model/CollectionItemView;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    const v0, 0x7f140ad1

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v0, p2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public K(Landroid/widget/ImageView;Lcom/apple/android/music/model/CollectionItemView;ZZ)V
    .locals 0

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    const p0, 0x7f080322

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const p2, 0x7f140239

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {p1, p0}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    invoke-virtual {p0, p1, p2, p4}, Lq8/W2;->C(Landroid/widget/ImageView;Lcom/apple/android/music/model/CollectionItemView;Z)V

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public final L(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getSecondarySubTitle()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public final M(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 2

    .line 1
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {p2}, Lq8/G0;->l(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    move-object p0, v0

    .line 16
    :cond_0
    if-nez p0, :cond_1

    .line 17
    .line 18
    const/16 p0, 0x8

    .line 19
    .line 20
    invoke-virtual {p1, p0}, Landroid/view/View;->setVisibility(I)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    const/4 v0, 0x0

    .line 25
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 26
    .line 27
    .line 28
    invoke-static {p2}, Lq8/G0;->l(Lcom/apple/android/music/model/CollectionItemView;)Z

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    if-eqz p2, :cond_2

    .line 33
    .line 34
    const/4 p2, 0x2

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    const/4 p2, 0x1

    .line 37
    :goto_0
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 38
    .line 39
    .line 40
    invoke-static {p0}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 45
    .line 46
    .line 47
    return-void
.end method

.method public a(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const p1, 0x7f0a0afd

    .line 6
    .line 7
    .line 8
    const/16 v0, 0x8

    .line 9
    .line 10
    if-ne p0, p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    const p1, 0x7f0a030c

    .line 21
    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    if-ne p0, p1, :cond_2

    .line 25
    .line 26
    if-eqz p3, :cond_2

    .line 27
    .line 28
    invoke-interface {p3}, Lcom/apple/android/music/model/CollectionItemView;->isDividerVisible()Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-eqz p0, :cond_1

    .line 33
    .line 34
    move v0, v1

    .line 35
    :cond_1
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_2
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    const p1, 0x7f0a0317

    .line 44
    .line 45
    .line 46
    if-ne p0, p1, :cond_5

    .line 47
    .line 48
    check-cast p3, Lcom/apple/android/music/model/BaseContentItem;

    .line 49
    .line 50
    sget p0, Lcom/apple/android/music/common/PageHeaderActionButton;->y:I

    .line 51
    .line 52
    if-nez p3, :cond_3

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    invoke-virtual {p3}, Lcom/apple/android/music/model/BaseContentItem;->isDownloaded()Z

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    if-eqz p0, :cond_4

    .line 60
    .line 61
    invoke-virtual {p3}, Lcom/apple/android/music/model/BaseContentItem;->isLoading()Z

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    if-nez p0, :cond_4

    .line 66
    .line 67
    invoke-virtual {p3}, Lcom/apple/android/music/model/BaseContentItem;->isInLibrary()Z

    .line 68
    .line 69
    .line 70
    move-result p0

    .line 71
    if-eqz p0, :cond_4

    .line 72
    .line 73
    move v0, v1

    .line 74
    :cond_4
    :goto_0
    invoke-virtual {p2, v0}, Landroid/view/View;->setVisibility(I)V

    .line 75
    .line 76
    .line 77
    :cond_5
    return-void
.end method

.method public b(Lcom/apple/android/music/model/ContentTypeAware;)I
    .locals 4

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const p0, 0x7f08078a

    .line 4
    .line 5
    .line 6
    return p0

    .line 7
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/model/ContentTypeAware;->getContentType()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x4

    .line 12
    if-eq v0, v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lq8/W2;->t(I)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0

    .line 19
    :cond_1
    new-instance p0, LUa/N;

    .line 20
    .line 21
    const/4 v0, 0x5

    .line 22
    invoke-direct {p0, v0}, LUa/N;-><init>(I)V

    .line 23
    .line 24
    .line 25
    new-instance v0, LSa/d;

    .line 26
    .line 27
    const/4 v1, 0x6

    .line 28
    invoke-direct {v0, v1}, LSa/d;-><init>(I)V

    .line 29
    .line 30
    .line 31
    new-instance v1, LSa/e;

    .line 32
    .line 33
    const/4 v2, 0x5

    .line 34
    invoke-direct {v1, v2}, LSa/e;-><init>(I)V

    .line 35
    .line 36
    .line 37
    new-instance v2, LSa/f;

    .line 38
    .line 39
    const/4 v3, 0x4

    .line 40
    invoke-direct {v2, v3}, LSa/f;-><init>(I)V

    .line 41
    .line 42
    .line 43
    invoke-static {p1, p0, v0, v1, v2}, Lcom/apple/android/music/model/ContentTypeAware;->executeByPlaylistType(Lcom/apple/android/music/model/ContentTypeAware;Loi/a;Loi/a;Loi/a;Loi/a;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, Ljava/lang/Integer;

    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    return p0
.end method

.method public c(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    invoke-virtual {p1, p0}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    const/16 p0, 0x8

    .line 20
    .line 21
    invoke-virtual {p1, p0}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public d(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lq8/W2;->q(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p1, p0}, Lq8/W2;->N(Landroid/widget/TextView;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public e(Lq8/w0;Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    invoke-virtual {p2, p0}, Landroid/widget/TextView;->setMaxLines(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public f(Landroid/content/Context;LZ6/f;)Lcom/apple/android/music/common/R0;
    .locals 0

    .line 1
    new-instance p0, Lcom/apple/android/music/common/r;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lcom/apple/android/music/common/r;-><init>(Landroid/content/Context;LZ6/f;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public g()I
    .locals 1

    .line 1
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 2
    .line 3
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const v0, 0x7f0b0026

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getInteger(I)I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public h(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    if-eqz p2, :cond_1

    .line 2
    .line 3
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isAvailable()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_1

    .line 8
    .line 9
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->isExplicit()Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-static {}, Lja/L0;->d()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-nez p0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    :goto_0
    const/4 p0, 0x4

    .line 25
    :goto_1
    invoke-virtual {p1, p0}, Landroid/view/View;->setVisibility(I)V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public i(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)V
    .locals 0

    .line 1
    const/16 p0, 0x8

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Landroid/view/View;->setVisibility(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public j(Lcom/apple/android/music/common/views/CustomTextView;I)V
    .locals 0

    .line 1
    const/16 p0, 0x8

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Landroid/view/View;->setVisibility(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public k(Lcom/apple/android/music/model/CollectionItemView;)Lj7/a;
    .locals 0

    .line 1
    invoke-interface {p1}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Lcom/apple/android/music/common/G;->b(I)Lj7/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public l(Lcom/apple/android/music/common/views/CustomTextView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 4

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/model/PageModule;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    if-eqz v0, :cond_5

    .line 6
    .line 7
    move-object v0, p2

    .line 8
    check-cast v0, Lcom/apple/android/music/model/PageModule;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getGroupedItemCountForIds()I

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    const/4 v3, 0x1

    .line 15
    if-le v2, v3, :cond_4

    .line 16
    .line 17
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getRoomUrl()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    const v3, 0x7f140903

    .line 22
    .line 23
    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-nez v2, :cond_0

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    instance-of v2, p2, Lq8/D8;

    .line 45
    .line 46
    if-eqz v2, :cond_1

    .line 47
    .line 48
    check-cast p2, Lq8/D8;

    .line 49
    .line 50
    iget-object p0, p2, LU7/a;->a:Lcom/apple/android/music/model/PageModule;

    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/apple/android/music/model/PageModule;->getContentIds()Ljava/util/List;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    sget p2, Lq8/D8;->c:I

    .line 61
    .line 62
    if-le p0, p2, :cond_2

    .line 63
    .line 64
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 65
    .line 66
    .line 67
    move-result-object p0

    .line 68
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_1
    invoke-virtual {p0, v0}, Lq8/W2;->w(Lcom/apple/android/music/model/PageModule;)Z

    .line 77
    .line 78
    .line 79
    move-result p2

    .line 80
    if-eqz p2, :cond_3

    .line 81
    .line 82
    invoke-virtual {p0}, Lq8/W2;->g()I

    .line 83
    .line 84
    .line 85
    move-result p0

    .line 86
    invoke-virtual {v0}, Lcom/apple/android/music/model/PageModule;->getGroupedItemCountForIds()I

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    if-le p2, p0, :cond_2

    .line 91
    .line 92
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    invoke-virtual {p0, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object p0

    .line 100
    invoke-virtual {p1, p0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 101
    .line 102
    .line 103
    :cond_2
    return-void

    .line 104
    :cond_3
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 105
    .line 106
    .line 107
    return-void

    .line 108
    :cond_4
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 109
    .line 110
    .line 111
    return-void

    .line 112
    :cond_5
    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 113
    .line 114
    .line 115
    return-void
.end method

.method public m(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lq8/W2;->s(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final n(LZ6/f;)Z
    .locals 0

    .line 1
    invoke-interface {p1}, LZ6/f;->isGroupedCollectionItemDataSource()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public o()Lq8/kb;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final p()Lq8/W2;
    .locals 0

    .line 1
    return-object p0
.end method

.method public q(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;Z)Ljava/lang/String;
    .locals 2

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    instance-of p0, p2, Lcom/apple/android/music/model/Playlist;

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    move-object p0, p2

    .line 8
    check-cast p0, Lcom/apple/android/music/model/Playlist;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p3

    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/model/PlaylistCollectionItem;->getLastModifiedDate()Ljava/util/Date;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-static {p3, p0}, Lcom/apple/android/music/utils/i;->k(Landroid/content/Context;Ljava/util/Date;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    goto/16 :goto_2

    .line 23
    .line 24
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 25
    .line 26
    .line 27
    move-result p0

    .line 28
    const p3, 0x7f0a03db

    .line 29
    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    if-ne p0, p3, :cond_4

    .line 33
    .line 34
    if-eqz p2, :cond_3

    .line 35
    .line 36
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getContentType()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    const/4 p3, 0x4

    .line 41
    if-ne p0, p3, :cond_2

    .line 42
    .line 43
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getShortDescription()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result p3

    .line 51
    if-eqz p3, :cond_8

    .line 52
    .line 53
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getDescription()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    if-eqz p0, :cond_1

    .line 58
    .line 59
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getDescription()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-static {p0}, Landroid/text/Html;->fromHtml(Ljava/lang/String;)Landroid/text/Spanned;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    goto :goto_0

    .line 68
    :cond_1
    const-string p0, ""

    .line 69
    .line 70
    :goto_0
    invoke-interface {p0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    goto :goto_2

    .line 75
    :cond_2
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    goto :goto_2

    .line 80
    :cond_3
    move-object p0, v0

    .line 81
    goto :goto_2

    .line 82
    :cond_4
    if-eqz p2, :cond_6

    .line 83
    .line 84
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    if-eqz p0, :cond_6

    .line 89
    .line 90
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    instance-of p3, p2, Lcom/apple/android/music/model/Show;

    .line 95
    .line 96
    if-eqz p3, :cond_5

    .line 97
    .line 98
    move-object p0, p2

    .line 99
    check-cast p0, Lcom/apple/android/music/model/Show;

    .line 100
    .line 101
    invoke-virtual {p0}, Lcom/apple/android/music/model/Show;->getEpisodeCount()I

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    sget-object p3, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 106
    .line 107
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 108
    .line 109
    .line 110
    move-result-object p3

    .line 111
    invoke-virtual {p3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 112
    .line 113
    .line 114
    move-result-object p3

    .line 115
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v0

    .line 123
    const v1, 0x7f12002c

    .line 124
    .line 125
    .line 126
    invoke-virtual {p3, v1, p0, v0}, Landroid/content/res/Resources;->getQuantityString(II[Ljava/lang/Object;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object p0

    .line 130
    goto :goto_1

    .line 131
    :cond_5
    instance-of p3, p2, Lcom/apple/android/music/model/ArtistCollectionItem;

    .line 132
    .line 133
    if-nez p3, :cond_6

    .line 134
    .line 135
    instance-of p3, p2, Lcom/apple/android/music/model/SocialProfile;

    .line 136
    .line 137
    if-eqz p3, :cond_7

    .line 138
    .line 139
    :cond_6
    move-object p0, v0

    .line 140
    :cond_7
    :goto_1
    if-eqz p2, :cond_8

    .line 141
    .line 142
    instance-of p3, p2, Lcom/apple/android/music/model/RadioStation;

    .line 143
    .line 144
    if-eqz p3, :cond_8

    .line 145
    .line 146
    move-object p3, p2

    .line 147
    check-cast p3, Lcom/apple/android/music/model/RadioStation;

    .line 148
    .line 149
    invoke-virtual {p3}, Lcom/apple/android/music/model/RadioStation;->getStationProviderName()Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object p3

    .line 153
    if-eqz p3, :cond_8

    .line 154
    .line 155
    sget-object p0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 156
    .line 157
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 162
    .line 163
    .line 164
    move-result-object p0

    .line 165
    const v0, 0x7f140855

    .line 166
    .line 167
    .line 168
    filled-new-array {p3}, [Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object p3

    .line 172
    invoke-virtual {p0, v0, p3}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    move-result-object p0

    .line 176
    :cond_8
    :goto_2
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 177
    .line 178
    .line 179
    move-result p1

    .line 180
    const p3, 0x7f0a0a81

    .line 181
    .line 182
    .line 183
    if-ne p1, p3, :cond_9

    .line 184
    .line 185
    invoke-interface {p2}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    :cond_9
    instance-of p1, p2, Lcom/apple/android/music/model/Playlist;

    .line 190
    .line 191
    if-eqz p1, :cond_b

    .line 192
    .line 193
    if-eqz p0, :cond_a

    .line 194
    .line 195
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 196
    .line 197
    .line 198
    move-result p1

    .line 199
    if-eqz p1, :cond_b

    .line 200
    .line 201
    :cond_a
    check-cast p2, Lcom/apple/android/music/model/Playlist;

    .line 202
    .line 203
    invoke-virtual {p2}, Lcom/apple/android/music/model/PlaylistCollectionItem;->isOwner()Z

    .line 204
    .line 205
    .line 206
    move-result p1

    .line 207
    if-eqz p1, :cond_b

    .line 208
    .line 209
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 210
    .line 211
    .line 212
    move-result-object p0

    .line 213
    invoke-virtual {p0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 214
    .line 215
    .line 216
    move-result-object p0

    .line 217
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 218
    .line 219
    .line 220
    move-result-object p1

    .line 221
    invoke-virtual {p1}, Llb/b;->k()Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object p1

    .line 225
    invoke-interface {p0, p1}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->userName(Ljava/lang/String;)Ljava/lang/String;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    :cond_b
    return-object p0
.end method

.method public r(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public s(Landroid/widget/TextView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final t(I)I
    .locals 8

    .line 1
    new-instance v1, LSa/i;

    .line 2
    .line 3
    const/4 p0, 0x6

    .line 4
    invoke-direct {v1, p0}, LSa/i;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v2, LSa/j;

    .line 8
    .line 9
    const/4 p0, 0x5

    .line 10
    invoke-direct {v2, p0}, LSa/j;-><init>(I)V

    .line 11
    .line 12
    .line 13
    new-instance v3, Lcom/apple/android/music/collection/mediaapi/viewmodel/x;

    .line 14
    .line 15
    const/4 p0, 0x4

    .line 16
    invoke-direct {v3, p0}, Lcom/apple/android/music/collection/mediaapi/viewmodel/x;-><init>(I)V

    .line 17
    .line 18
    .line 19
    new-instance v4, LK/V0;

    .line 20
    .line 21
    const/4 p0, 0x7

    .line 22
    invoke-direct {v4, p0}, LK/V0;-><init>(I)V

    .line 23
    .line 24
    .line 25
    new-instance v5, LUa/Q;

    .line 26
    .line 27
    const/4 p0, 0x4

    .line 28
    invoke-direct {v5, p0}, LUa/Q;-><init>(I)V

    .line 29
    .line 30
    .line 31
    new-instance v6, LUa/S;

    .line 32
    .line 33
    const/4 p0, 0x7

    .line 34
    invoke-direct {v6, p0}, LUa/S;-><init>(I)V

    .line 35
    .line 36
    .line 37
    new-instance v7, Lb9/o;

    .line 38
    .line 39
    const/4 p0, 0x4

    .line 40
    invoke-direct {v7, p0}, Lb9/o;-><init>(I)V

    .line 41
    .line 42
    .line 43
    move v0, p1

    .line 44
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/model/ContentTypeAware;->executeByContentType(ILoi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast p0, Ljava/lang/Integer;

    .line 49
    .line 50
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    return p0
.end method

.method public u(Landroid/view/View;FFLcom/apple/android/music/model/CollectionItemView;I)V
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    cmpl-float p4, p2, p0

    .line 3
    .line 4
    if-nez p4, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getPaddingLeft()I

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    float-to-int p2, p2

    .line 12
    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getPaddingTop()I

    .line 13
    .line 14
    .line 15
    move-result p4

    .line 16
    cmpl-float p0, p3, p0

    .line 17
    .line 18
    if-nez p0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/view/View;->getPaddingRight()I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    float-to-int p0, p3

    .line 26
    :goto_1
    invoke-virtual {p1}, Landroid/view/View;->getPaddingBottom()I

    .line 27
    .line 28
    .line 29
    move-result p3

    .line 30
    invoke-virtual {p1, p2, p4, p0, p3}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public v(Lcom/apple/android/music/common/CustomImageView;FLcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    invoke-virtual {p1, p2}, Lcom/apple/android/music/common/CustomImageView;->setAspectRatio(F)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public w(Lcom/apple/android/music/model/PageModule;)Z
    .locals 0

    .line 1
    instance-of p0, p1, Lq8/D8;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0
.end method

.method public x(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
.end method

.method public y(Landroid/widget/ImageView;Lcom/apple/android/music/model/CollectionItemView;)V
    .locals 0

    .line 1
    const/16 p0, 0x8

    .line 2
    .line 3
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public z()I
    .locals 0

    .line 1
    const/4 p0, 0x2

    .line 2
    return p0
.end method
