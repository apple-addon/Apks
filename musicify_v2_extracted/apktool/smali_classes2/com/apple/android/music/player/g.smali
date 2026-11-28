.class public final synthetic Lcom/apple/android/music/player/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/animation/TimeAnimator$TimeListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:[F

.field public final synthetic c:F

.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:Z

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(I[FFLjava/util/List;ZI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/apple/android/music/player/g;->a:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/player/g;->b:[F

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/player/g;->c:F

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/player/g;->d:Ljava/util/List;

    .line 11
    .line 12
    iput-boolean p5, p0, Lcom/apple/android/music/player/g;->e:Z

    .line 13
    .line 14
    iput p6, p0, Lcom/apple/android/music/player/g;->f:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final onTimeUpdate(Landroid/animation/TimeAnimator;JJ)V
    .locals 8

    .line 1
    iget p1, p0, Lcom/apple/android/music/player/g;->a:I

    .line 2
    .line 3
    :goto_0
    const/4 p2, -0x1

    .line 4
    iget-object p3, p0, Lcom/apple/android/music/player/g;->b:[F

    .line 5
    .line 6
    iget p4, p0, Lcom/apple/android/music/player/g;->c:F

    .line 7
    .line 8
    iget-object p5, p0, Lcom/apple/android/music/player/g;->d:Ljava/util/List;

    .line 9
    .line 10
    iget-boolean v0, p0, Lcom/apple/android/music/player/g;->e:Z

    .line 11
    .line 12
    const/high16 v1, 0x3f000000    # 0.5f

    .line 13
    .line 14
    const-string v2, "songLyricsBgWord"

    .line 15
    .line 16
    const-string v3, "null cannot be cast to non-null type com.apple.android.music.databinding.LyricsWordKaraokeBgBinding"

    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    if-ge p2, p1, :cond_9

    .line 20
    .line 21
    aget p2, p3, p1

    .line 22
    .line 23
    add-int/lit8 v5, p1, 0x1

    .line 24
    .line 25
    int-to-float v6, v5

    .line 26
    cmpg-float p4, v6, p4

    .line 27
    .line 28
    if-gtz p4, :cond_0

    .line 29
    .line 30
    aget p3, p3, v5

    .line 31
    .line 32
    add-float/2addr p2, p3

    .line 33
    :cond_0
    if-gez p4, :cond_4

    .line 34
    .line 35
    invoke-interface {p5, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p3

    .line 39
    instance-of p4, p3, Lq8/G9;

    .line 40
    .line 41
    if-eqz p4, :cond_1

    .line 42
    .line 43
    check-cast p3, Lq8/G9;

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_1
    move-object p3, v4

    .line 47
    :goto_1
    if-eqz p3, :cond_2

    .line 48
    .line 49
    iget-object p3, p3, Lq8/G9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 50
    .line 51
    if-nez p3, :cond_3

    .line 52
    .line 53
    :cond_2
    invoke-interface {p5, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object p3

    .line 57
    invoke-static {p3, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    check-cast p3, Lq8/E9;

    .line 61
    .line 62
    iget-object p3, p3, Lq8/E9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 63
    .line 64
    invoke-static {p3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    .line 66
    .line 67
    :cond_3
    invoke-virtual {p3}, Landroid/view/View;->getTranslationX()F

    .line 68
    .line 69
    .line 70
    move-result p3

    .line 71
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    .line 72
    .line 73
    .line 74
    move-result p3

    .line 75
    add-float/2addr p2, p3

    .line 76
    :cond_4
    invoke-interface {p5, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p3

    .line 80
    instance-of p4, p3, Lq8/G9;

    .line 81
    .line 82
    if-eqz p4, :cond_5

    .line 83
    .line 84
    move-object v4, p3

    .line 85
    check-cast v4, Lq8/G9;

    .line 86
    .line 87
    :cond_5
    if-eqz v4, :cond_6

    .line 88
    .line 89
    iget-object p3, v4, Lq8/G9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 90
    .line 91
    if-nez p3, :cond_7

    .line 92
    .line 93
    :cond_6
    invoke-interface {p5, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p3

    .line 97
    invoke-static {p3, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    check-cast p3, Lq8/E9;

    .line 101
    .line 102
    iget-object p3, p3, Lq8/E9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 103
    .line 104
    invoke-static {p3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    :cond_7
    if-eqz v0, :cond_8

    .line 108
    .line 109
    goto :goto_2

    .line 110
    :cond_8
    neg-float p2, p2

    .line 111
    :goto_2
    mul-float/2addr p2, v1

    .line 112
    invoke-virtual {p3, p2}, Landroid/view/View;->setTranslationX(F)V

    .line 113
    .line 114
    .line 115
    add-int/lit8 p1, p1, -0x1

    .line 116
    .line 117
    goto :goto_0

    .line 118
    :cond_9
    invoke-interface {p5}, Ljava/util/List;->size()I

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    iget p0, p0, Lcom/apple/android/music/player/g;->f:I

    .line 123
    .line 124
    :goto_3
    if-ge p0, p1, :cond_13

    .line 125
    .line 126
    aget p2, p3, p0

    .line 127
    .line 128
    add-int/lit8 v5, p0, -0x1

    .line 129
    .line 130
    int-to-float v6, v5

    .line 131
    cmpl-float v6, v6, p4

    .line 132
    .line 133
    if-ltz v6, :cond_a

    .line 134
    .line 135
    aget v7, p3, v5

    .line 136
    .line 137
    add-float/2addr p2, v7

    .line 138
    :cond_a
    if-lez v6, :cond_e

    .line 139
    .line 140
    invoke-interface {p5, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    instance-of v7, v6, Lq8/G9;

    .line 145
    .line 146
    if-eqz v7, :cond_b

    .line 147
    .line 148
    check-cast v6, Lq8/G9;

    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_b
    move-object v6, v4

    .line 152
    :goto_4
    if-eqz v6, :cond_c

    .line 153
    .line 154
    iget-object v6, v6, Lq8/G9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 155
    .line 156
    if-nez v6, :cond_d

    .line 157
    .line 158
    :cond_c
    invoke-interface {p5, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v5

    .line 162
    invoke-static {v5, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 163
    .line 164
    .line 165
    check-cast v5, Lq8/E9;

    .line 166
    .line 167
    iget-object v6, v5, Lq8/E9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 168
    .line 169
    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    :cond_d
    invoke-virtual {v6}, Landroid/view/View;->getTranslationX()F

    .line 173
    .line 174
    .line 175
    move-result v5

    .line 176
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 177
    .line 178
    .line 179
    move-result v5

    .line 180
    add-float/2addr p2, v5

    .line 181
    :cond_e
    invoke-interface {p5, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 182
    .line 183
    .line 184
    move-result-object v5

    .line 185
    instance-of v6, v5, Lq8/G9;

    .line 186
    .line 187
    if-eqz v6, :cond_f

    .line 188
    .line 189
    check-cast v5, Lq8/G9;

    .line 190
    .line 191
    goto :goto_5

    .line 192
    :cond_f
    move-object v5, v4

    .line 193
    :goto_5
    if-eqz v5, :cond_10

    .line 194
    .line 195
    iget-object v5, v5, Lq8/G9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 196
    .line 197
    if-nez v5, :cond_11

    .line 198
    .line 199
    :cond_10
    invoke-interface {p5, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v5

    .line 203
    invoke-static {v5, v3}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    check-cast v5, Lq8/E9;

    .line 207
    .line 208
    iget-object v5, v5, Lq8/E9;->X:Lcom/apple/android/music/common/views/CustomTextView;

    .line 209
    .line 210
    invoke-static {v5, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    :cond_11
    if-eqz v0, :cond_12

    .line 214
    .line 215
    neg-float p2, p2

    .line 216
    :cond_12
    mul-float/2addr p2, v1

    .line 217
    invoke-virtual {v5, p2}, Landroid/view/View;->setTranslationX(F)V

    .line 218
    .line 219
    .line 220
    add-int/lit8 p0, p0, 0x1

    .line 221
    .line 222
    goto :goto_3

    .line 223
    :cond_13
    return-void
.end method
