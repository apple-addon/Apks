.class public Lcom/auraudio/music/Activity/GuideActivity;
.super Lcom/auraudio/music/Activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroidx/viewpager/widget/ViewPager$j;


# instance fields
.field public a:Landroidx/viewpager/widget/ViewPager;

.field public b:Lcom/auraudio/music/ui/adapters/GudidePagerAdapter;

.field public c:Landroid/widget/LinearLayout;

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field public e:F

.field public f:Landroid/widget/RelativeLayout;

.field public g:[I

.field public h:[Landroid/widget/ImageView;

.field public i:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/Activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic u3(Lcom/auraudio/music/Activity/GuideActivity;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/GuideActivity;->x3(Landroid/view/View;)V

    return-void
.end method

.method public static synthetic v3(Lcom/auraudio/music/Activity/GuideActivity;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/GuideActivity;->w3()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final A3(I)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/Activity/GuideActivity;->c:Landroid/widget/LinearLayout;

    .line 3
    .line 4
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-ge v0, v1, :cond_0

    .line 9
    .line 10
    iget-object v1, p0, Lcom/auraudio/music/Activity/GuideActivity;->c:Landroid/widget/LinearLayout;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Landroid/widget/ImageView;

    .line 17
    .line 18
    invoke-virtual {p0, v1, v0, p1}, Lcom/auraudio/music/Activity/GuideActivity;->B3(Landroid/widget/ImageView;II)V

    .line 19
    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    return-void
.end method

.method public final B3(Landroid/widget/ImageView;II)V
    .locals 0

    .line 1
    if-eq p2, p3, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const p3, 0x7f0603e2

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p2}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    const/4 p3, 0x4

    .line 23
    if-ne p2, p3, :cond_1

    .line 24
    .line 25
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    const p3, 0x7f0603af

    .line 30
    .line 31
    .line 32
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    const p3, 0x7f0603d8

    .line 41
    .line 42
    .line 43
    invoke-virtual {p2, p1, p3}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 44
    .line 45
    .line 46
    :goto_0
    return-void
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 5

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/GuideActivity;->a:Landroidx/viewpager/widget/ViewPager;

    .line 6
    .line 7
    invoke-virtual {v1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    if-eq v0, v2, :cond_1

    .line 15
    .line 16
    const/4 v3, 0x2

    .line 17
    if-eq v0, v3, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iget v3, p0, Lcom/auraudio/music/Activity/GuideActivity;->e:F

    .line 25
    .line 26
    sub-float/2addr v0, v3

    .line 27
    if-eqz v1, :cond_3

    .line 28
    .line 29
    iget-object v3, p0, Lcom/auraudio/music/Activity/GuideActivity;->g:[I

    .line 30
    .line 31
    array-length v4, v3

    .line 32
    sub-int/2addr v4, v2

    .line 33
    if-lez v4, :cond_3

    .line 34
    .line 35
    array-length v3, v3

    .line 36
    sub-int/2addr v3, v2

    .line 37
    if-ne v1, v3, :cond_3

    .line 38
    .line 39
    const/high16 v1, -0x3db80000    # -50.0f

    .line 40
    .line 41
    cmpg-float v0, v0, v1

    .line 42
    .line 43
    if-gez v0, :cond_3

    .line 44
    .line 45
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/GuideActivity;->w3()V

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    iget v3, p0, Lcom/auraudio/music/Activity/GuideActivity;->e:F

    .line 54
    .line 55
    sub-float/2addr v0, v3

    .line 56
    if-eqz v1, :cond_3

    .line 57
    .line 58
    iget-object v3, p0, Lcom/auraudio/music/Activity/GuideActivity;->g:[I

    .line 59
    .line 60
    array-length v4, v3

    .line 61
    sub-int/2addr v4, v2

    .line 62
    if-lez v4, :cond_3

    .line 63
    .line 64
    array-length v3, v3

    .line 65
    sub-int/2addr v3, v2

    .line 66
    if-ne v1, v3, :cond_3

    .line 67
    .line 68
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    const/high16 v1, 0x41200000    # 10.0f

    .line 73
    .line 74
    cmpg-float v0, v0, v1

    .line 75
    .line 76
    if-gez v0, :cond_3

    .line 77
    .line 78
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/GuideActivity;->w3()V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    iput v0, p0, Lcom/auraudio/music/Activity/GuideActivity;->e:F

    .line 87
    .line 88
    :cond_3
    :goto_0
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    return p1
.end method

.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/GuideActivity;->z3(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/GuideActivity;->y3(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    const v1, 0x7f0603c6

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->getColorMethods(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iput v1, p0, Lcom/auraudio/music/Activity/BaseActivity;->navbarColor:I

    .line 10
    .line 11
    invoke-super {p0, p1}, Lcom/auraudio/music/Activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 12
    .line 13
    .line 14
    const p1, 0x7f0d017e

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const v1, 0x7f030003

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    const v2, 0x7f030002

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    const/16 v2, 0x8

    .line 43
    .line 44
    new-array v2, v2, [I

    .line 45
    .line 46
    fill-array-data v2, :array_0

    .line 47
    .line 48
    .line 49
    iput-object v2, p0, Lcom/auraudio/music/Activity/GuideActivity;->g:[I

    .line 50
    .line 51
    const v2, 0x7f0a0737

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    check-cast v2, Landroid/widget/RelativeLayout;

    .line 59
    .line 60
    iput-object v2, p0, Lcom/auraudio/music/Activity/GuideActivity;->f:Landroid/widget/RelativeLayout;

    .line 61
    .line 62
    const v2, 0x7f0a05c9

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    check-cast v2, Landroid/widget/LinearLayout;

    .line 70
    .line 71
    iput-object v2, p0, Lcom/auraudio/music/Activity/GuideActivity;->c:Landroid/widget/LinearLayout;

    .line 72
    .line 73
    new-instance v2, Ljava/util/ArrayList;

    .line 74
    .line 75
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 76
    .line 77
    .line 78
    iput-object v2, p0, Lcom/auraudio/music/Activity/GuideActivity;->d:Ljava/util/List;

    .line 79
    .line 80
    const/4 v2, 0x0

    .line 81
    const/4 v3, 0x0

    .line 82
    const/4 v4, 0x0

    .line 83
    :goto_0
    iget-object v5, p0, Lcom/auraudio/music/Activity/GuideActivity;->g:[I

    .line 84
    .line 85
    array-length v5, v5

    .line 86
    if-ge v3, v5, :cond_8

    .line 87
    .line 88
    const/4 v5, 0x2

    .line 89
    if-ne v3, v5, :cond_0

    .line 90
    .line 91
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasHiFiMusic()Z

    .line 92
    .line 93
    .line 94
    move-result v6

    .line 95
    if-nez v6, :cond_0

    .line 96
    .line 97
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasSonyHires()Z

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    if-nez v6, :cond_0

    .line 102
    .line 103
    goto/16 :goto_2

    .line 104
    .line 105
    :cond_0
    const/4 v6, 0x3

    .line 106
    if-ne v3, v6, :cond_1

    .line 107
    .line 108
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isHasTidalMusic()Z

    .line 109
    .line 110
    .line 111
    move-result v6

    .line 112
    if-nez v6, :cond_1

    .line 113
    .line 114
    goto/16 :goto_2

    .line 115
    .line 116
    :cond_1
    if-nez v3, :cond_2

    .line 117
    .line 118
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsHarmonyCar()Z

    .line 119
    .line 120
    .line 121
    move-result v6

    .line 122
    if-nez v6, :cond_2

    .line 123
    .line 124
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkIsXiaopengCar()Z

    .line 125
    .line 126
    .line 127
    move-result v6

    .line 128
    if-nez v6, :cond_2

    .line 129
    .line 130
    const/4 v4, 0x1

    .line 131
    goto/16 :goto_2

    .line 132
    .line 133
    :cond_2
    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 134
    .line 135
    .line 136
    move-result-object v6

    .line 137
    const v7, 0x7f0d017f

    .line 138
    .line 139
    .line 140
    const/4 v8, 0x0

    .line 141
    invoke-virtual {v6, v7, v8}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 142
    .line 143
    .line 144
    move-result-object v6

    .line 145
    const v7, 0x7f0a0397

    .line 146
    .line 147
    .line 148
    invoke-virtual {v6, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 149
    .line 150
    .line 151
    move-result-object v7

    .line 152
    check-cast v7, Landroid/widget/ImageView;

    .line 153
    .line 154
    const v8, 0x7f0a039a

    .line 155
    .line 156
    .line 157
    invoke-virtual {v6, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 158
    .line 159
    .line 160
    move-result-object v8

    .line 161
    check-cast v8, Landroid/widget/TextView;

    .line 162
    .line 163
    const v9, 0x7f0a0399

    .line 164
    .line 165
    .line 166
    invoke-virtual {v6, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 167
    .line 168
    .line 169
    move-result-object v9

    .line 170
    check-cast v9, Landroid/widget/TextView;

    .line 171
    .line 172
    iget-object v10, p0, Lcom/auraudio/music/Activity/GuideActivity;->g:[I

    .line 173
    .line 174
    aget v10, v10, v3

    .line 175
    .line 176
    invoke-virtual {v7, v10}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 177
    .line 178
    .line 179
    iget-object v10, p0, Lcom/auraudio/music/Activity/GuideActivity;->g:[I

    .line 180
    .line 181
    array-length v10, v10

    .line 182
    sub-int/2addr v10, v0

    .line 183
    if-eq v3, v10, :cond_4

    .line 184
    .line 185
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 186
    .line 187
    .line 188
    move-result-object v10

    .line 189
    invoke-virtual {v10}, Lcom/auraudio/music/skinloader/a;->E()I

    .line 190
    .line 191
    .line 192
    move-result v10

    .line 193
    const/4 v11, 0x4

    .line 194
    if-ne v10, v11, :cond_3

    .line 195
    .line 196
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 197
    .line 198
    .line 199
    move-result-object v10

    .line 200
    const v11, 0x7f060035

    .line 201
    .line 202
    .line 203
    invoke-virtual {v10, v7, v11}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 204
    .line 205
    .line 206
    goto :goto_1

    .line 207
    :cond_3
    invoke-static {}, Lcom/auraudio/music/tools/HiByFunctionTool;->isDisableSkin()Z

    .line 208
    .line 209
    .line 210
    move-result v10

    .line 211
    if-nez v10, :cond_4

    .line 212
    .line 213
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 214
    .line 215
    .line 216
    move-result-object v10

    .line 217
    const v11, 0x7f0603e2

    .line 218
    .line 219
    .line 220
    invoke-virtual {v10, v7, v11}, Lcom/auraudio/music/skinloader/a;->b0(Landroid/view/View;I)V

    .line 221
    .line 222
    .line 223
    :cond_4
    :goto_1
    aget-object v7, p1, v3

    .line 224
    .line 225
    iget-object v10, p0, Lcom/auraudio/music/Activity/GuideActivity;->g:[I

    .line 226
    .line 227
    array-length v10, v10

    .line 228
    sub-int/2addr v10, v0

    .line 229
    if-ne v3, v10, :cond_5

    .line 230
    .line 231
    const-string v10, "4.3.11"

    .line 232
    .line 233
    const-string v11, " "

    .line 234
    .line 235
    invoke-virtual {v10, v11}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v10

    .line 239
    aget-object v10, v10, v2

    .line 240
    .line 241
    new-instance v12, Ljava/lang/StringBuilder;

    .line 242
    .line 243
    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    .line 244
    .line 245
    .line 246
    invoke-virtual {v12, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 247
    .line 248
    .line 249
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 250
    .line 251
    .line 252
    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 253
    .line 254
    .line 255
    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v7

    .line 259
    :cond_5
    invoke-virtual {v8, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 260
    .line 261
    .line 262
    aget-object v7, v1, v3

    .line 263
    .line 264
    iget-object v8, p0, Lcom/auraudio/music/Activity/GuideActivity;->g:[I

    .line 265
    .line 266
    array-length v8, v8

    .line 267
    sub-int/2addr v8, v5

    .line 268
    if-ne v3, v8, :cond_6

    .line 269
    .line 270
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->getDeviceIsSupportDSD()Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v5

    .line 274
    invoke-virtual {v7, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    move-result v5

    .line 278
    if-nez v5, :cond_6

    .line 279
    .line 280
    const-string v5, "DSD512"

    .line 281
    .line 282
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->getDeviceIsSupportDSD()Ljava/lang/String;

    .line 283
    .line 284
    .line 285
    move-result-object v8

    .line 286
    invoke-virtual {v7, v5, v8}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v7

    .line 290
    :cond_6
    invoke-virtual {v9, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 291
    .line 292
    .line 293
    iget-object v5, p0, Lcom/auraudio/music/Activity/GuideActivity;->g:[I

    .line 294
    .line 295
    array-length v5, v5

    .line 296
    sub-int/2addr v5, v0

    .line 297
    if-ne v3, v5, :cond_7

    .line 298
    .line 299
    const v5, 0x7f0a082e

    .line 300
    .line 301
    .line 302
    invoke-virtual {v6, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 303
    .line 304
    .line 305
    move-result-object v5

    .line 306
    check-cast v5, Landroid/widget/Button;

    .line 307
    .line 308
    invoke-virtual {v5, v2}, Landroid/view/View;->setVisibility(I)V

    .line 309
    .line 310
    .line 311
    new-instance v7, Lcom/auraudio/music/Activity/GuideActivity$a;

    .line 312
    .line 313
    invoke-direct {v7, p0}, Lcom/auraudio/music/Activity/GuideActivity$a;-><init>(Lcom/auraudio/music/Activity/GuideActivity;)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v5, v7}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 317
    .line 318
    .line 319
    :cond_7
    iget-object v5, p0, Lcom/auraudio/music/Activity/GuideActivity;->d:Ljava/util/List;

    .line 320
    .line 321
    invoke-interface {v5, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    new-instance v5, Lcom/auraudio/music/Activity/f2;

    .line 325
    .line 326
    invoke-direct {v5, p0}, Lcom/auraudio/music/Activity/f2;-><init>(Lcom/auraudio/music/Activity/GuideActivity;)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v6, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 330
    .line 331
    .line 332
    new-instance v5, Landroid/widget/ImageView;

    .line 333
    .line 334
    invoke-direct {v5, p0}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 335
    .line 336
    .line 337
    const/16 v6, 0x14

    .line 338
    .line 339
    invoke-virtual {v5, v6, v2, v6, v2}, Landroid/view/View;->setPaddingRelative(IIII)V

    .line 340
    .line 341
    .line 342
    const v6, 0x7f0801ef

    .line 343
    .line 344
    .line 345
    invoke-virtual {v5, v6}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {p0, v5, v3, v4}, Lcom/auraudio/music/Activity/GuideActivity;->B3(Landroid/widget/ImageView;II)V

    .line 349
    .line 350
    .line 351
    iget-object v6, p0, Lcom/auraudio/music/Activity/GuideActivity;->c:Landroid/widget/LinearLayout;

    .line 352
    .line 353
    invoke-virtual {v6, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 354
    .line 355
    .line 356
    :goto_2
    add-int/2addr v3, v0

    .line 357
    goto/16 :goto_0

    .line 358
    .line 359
    :cond_8
    const p1, 0x7f0a09f3

    .line 360
    .line 361
    .line 362
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 363
    .line 364
    .line 365
    move-result-object p1

    .line 366
    check-cast p1, Landroidx/viewpager/widget/ViewPager;

    .line 367
    .line 368
    iput-object p1, p0, Lcom/auraudio/music/Activity/GuideActivity;->a:Landroidx/viewpager/widget/ViewPager;

    .line 369
    .line 370
    new-instance p1, Lcom/auraudio/music/ui/adapters/GudidePagerAdapter;

    .line 371
    .line 372
    iget-object v0, p0, Lcom/auraudio/music/Activity/GuideActivity;->d:Ljava/util/List;

    .line 373
    .line 374
    invoke-direct {p1, v0}, Lcom/auraudio/music/ui/adapters/GudidePagerAdapter;-><init>(Ljava/util/List;)V

    .line 375
    .line 376
    .line 377
    iput-object p1, p0, Lcom/auraudio/music/Activity/GuideActivity;->b:Lcom/auraudio/music/ui/adapters/GudidePagerAdapter;

    .line 378
    .line 379
    iget-object v0, p0, Lcom/auraudio/music/Activity/GuideActivity;->a:Landroidx/viewpager/widget/ViewPager;

    .line 380
    .line 381
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->setAdapter(Lg1/a;)V

    .line 382
    .line 383
    .line 384
    iget-object p1, p0, Lcom/auraudio/music/Activity/GuideActivity;->a:Landroidx/viewpager/widget/ViewPager;

    .line 385
    .line 386
    invoke-virtual {p1, p0}, Landroidx/viewpager/widget/ViewPager;->setOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 387
    .line 388
    .line 389
    return-void

    .line 390
    nop

    .line 391
    :array_0
    .array-data 4
        0x7f0801ee
        0x7f0801ec
        0x7f0801ea
        0x7f0801ed
        0x7f0801eb
        0x7f0801e8
        0x7f0801e9
        0x7f0801e7
    .end array-data
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public onPageScrollStateChanged(I)V
    .locals 0

    return-void
.end method

.method public onPageScrolled(IFI)V
    .locals 0

    return-void
.end method

.method public onPageSelected(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/GuideActivity;->A3(I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final w3()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductApp()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->isInternationalAPPVersion()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v1, "show_music_change"

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {v0, v1, v2, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    const v0, 0x7f010029

    .line 24
    .line 25
    .line 26
    const v1, 0x7f01002a

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0, v1}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    sget-object v1, Lcom/auraudio/music/Activity/StartSecondActivity;->e:Ljava/lang/String;

    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    invoke-virtual {v0, v1, v2, p0}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->setBooleanSharedPreference(Ljava/lang/String;ZLandroid/content/Context;)V

    .line 40
    .line 41
    .line 42
    new-instance v0, Landroid/content/Intent;

    .line 43
    .line 44
    const-class v1, Lcom/auraudio/music/Activity/Main3Activity;

    .line 45
    .line 46
    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 53
    .line 54
    .line 55
    return-void
.end method

.method public final synthetic x3(Landroid/view/View;)V
    .locals 2

    .line 1
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/GuideActivity;->a:Landroidx/viewpager/widget/ViewPager;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroidx/viewpager/widget/ViewPager;->getCurrentItem()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    goto :goto_2

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/GuideActivity;->b:Lcom/auraudio/music/ui/adapters/GudidePagerAdapter;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/GudidePagerAdapter;->getCount()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    goto :goto_1

    .line 22
    :cond_1
    iget-object v0, p0, Lcom/auraudio/music/Activity/GuideActivity;->d:Ljava/util/List;

    .line 23
    .line 24
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    :goto_1
    const/4 v1, 0x1

    .line 29
    sub-int/2addr v0, v1

    .line 30
    if-ge p1, v0, :cond_2

    .line 31
    .line 32
    iget-object v0, p0, Lcom/auraudio/music/Activity/GuideActivity;->a:Landroidx/viewpager/widget/ViewPager;

    .line 33
    .line 34
    add-int/2addr p1, v1

    .line 35
    invoke-virtual {v0, p1, v1}, Landroidx/viewpager/widget/ViewPager;->O(IZ)V

    .line 36
    .line 37
    .line 38
    goto :goto_3

    .line 39
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/Activity/GuideActivity;->w3()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    .line 41
    .line 42
    goto :goto_3

    .line 43
    :goto_2
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 44
    .line 45
    .line 46
    :goto_3
    return-void
.end method

.method public final y3(I)V
    .locals 3

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Activity/GuideActivity;->g:[I

    .line 4
    .line 5
    array-length v0, v0

    .line 6
    const/4 v1, 0x1

    .line 7
    sub-int/2addr v0, v1

    .line 8
    if-gt p1, v0, :cond_1

    .line 9
    .line 10
    iget v0, p0, Lcom/auraudio/music/Activity/GuideActivity;->i:I

    .line 11
    .line 12
    if-ne v0, p1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/GuideActivity;->h:[Landroid/widget/ImageView;

    .line 16
    .line 17
    aget-object v0, v0, p1

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v0, v2}, Landroid/view/View;->setEnabled(Z)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/auraudio/music/Activity/GuideActivity;->h:[Landroid/widget/ImageView;

    .line 24
    .line 25
    iget v2, p0, Lcom/auraudio/music/Activity/GuideActivity;->i:I

    .line 26
    .line 27
    aget-object v0, v0, v2

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/view/View;->setEnabled(Z)V

    .line 30
    .line 31
    .line 32
    iput p1, p0, Lcom/auraudio/music/Activity/GuideActivity;->i:I

    .line 33
    .line 34
    :cond_1
    :goto_0
    return-void
.end method

.method public final z3(I)V
    .locals 1

    .line 1
    if-ltz p1, :cond_1

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Activity/GuideActivity;->g:[I

    .line 4
    .line 5
    array-length v0, v0

    .line 6
    if-lt p1, v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/Activity/GuideActivity;->a:Landroidx/viewpager/widget/ViewPager;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->setCurrentItem(I)V

    .line 12
    .line 13
    .line 14
    :cond_1
    :goto_0
    return-void
.end method
