.class public final LFa/c;
.super Lcom/airbnb/epoxy/u;
.source "MusicApp"


# instance fields
.field public a:Lcom/apple/android/music/common/CustomImageView;

.field public b:Lcom/apple/android/music/common/views/CustomTextView;

.field public c:Landroid/widget/TextView;

.field public d:Lcom/apple/android/music/common/views/CustomTextView;

.field public e:Landroid/widget/FrameLayout;

.field public f:Lcom/apple/android/music/common/views/TintableImageView;

.field public g:Landroid/widget/ImageView;

.field public h:Lcom/apple/android/music/common/views/CustomCheckBox;

.field public i:Lcom/apple/android/music/common/views/Monogram;

.field public j:Lcom/apple/android/music/download/views/DownloadProgressButton;

.field public k:Lcom/apple/android/music/common/views/CustomTextView;

.field public l:Landroid/widget/ImageView;

.field public m:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

.field public n:Landroid/view/View;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/airbnb/epoxy/u;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;)V
    .locals 3

    .line 1
    const-string v0, "itemView"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const v0, 0x7f0a0703

    .line 7
    .line 8
    .line 9
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Landroid/widget/FrameLayout;

    .line 14
    .line 15
    const-string v1, "<set-?>"

    .line 16
    .line 17
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, LFa/c;->e:Landroid/widget/FrameLayout;

    .line 21
    .line 22
    const v0, 0x7f0a067b

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Lcom/apple/android/music/common/CustomImageView;

    .line 30
    .line 31
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iput-object v0, p0, LFa/c;->a:Lcom/apple/android/music/common/CustomImageView;

    .line 35
    .line 36
    const v0, 0x7f0a0ad7

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 44
    .line 45
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, LFa/c;->b:Lcom/apple/android/music/common/views/CustomTextView;

    .line 49
    .line 50
    const v0, 0x7f0a0a6d

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Landroid/widget/TextView;

    .line 58
    .line 59
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    iput-object v0, p0, LFa/c;->c:Landroid/widget/TextView;

    .line 63
    .line 64
    const v0, 0x7f0a099b

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 72
    .line 73
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    iput-object v0, p0, LFa/c;->d:Lcom/apple/android/music/common/views/CustomTextView;

    .line 77
    .line 78
    const v0, 0x7f0a0b0c

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    check-cast v0, Lcom/apple/android/music/common/views/TintableImageView;

    .line 86
    .line 87
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    iput-object v0, p0, LFa/c;->f:Lcom/apple/android/music/common/views/TintableImageView;

    .line 91
    .line 92
    const v0, 0x7f0a076c

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    check-cast v0, Landroid/widget/ImageView;

    .line 100
    .line 101
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    iput-object v0, p0, LFa/c;->g:Landroid/widget/ImageView;

    .line 105
    .line 106
    const v0, 0x7f0a0336

    .line 107
    .line 108
    .line 109
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    check-cast v0, Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 114
    .line 115
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    iput-object v0, p0, LFa/c;->h:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 119
    .line 120
    const v0, 0x7f0a07a1

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    check-cast v0, Lcom/apple/android/music/common/views/Monogram;

    .line 128
    .line 129
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    iput-object v0, p0, LFa/c;->i:Lcom/apple/android/music/common/views/Monogram;

    .line 133
    .line 134
    const v0, 0x7f0a0316

    .line 135
    .line 136
    .line 137
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    const-string v2, "null cannot be cast to non-null type com.apple.android.music.download.views.DownloadProgressButton"

    .line 142
    .line 143
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    check-cast v0, Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 147
    .line 148
    iput-object v0, p0, LFa/c;->j:Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 149
    .line 150
    const v0, 0x7f0a03bb

    .line 151
    .line 152
    .line 153
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    check-cast v0, Lcom/apple/android/music/common/views/CustomTextView;

    .line 158
    .line 159
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 160
    .line 161
    .line 162
    iput-object v0, p0, LFa/c;->k:Lcom/apple/android/music/common/views/CustomTextView;

    .line 163
    .line 164
    const v0, 0x7f0a06fc

    .line 165
    .line 166
    .line 167
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    check-cast v0, Landroid/widget/ImageView;

    .line 172
    .line 173
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 174
    .line 175
    .line 176
    iput-object v0, p0, LFa/c;->l:Landroid/widget/ImageView;

    .line 177
    .line 178
    const v0, 0x7f0a02d9

    .line 179
    .line 180
    .line 181
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 182
    .line 183
    .line 184
    move-result-object v0

    .line 185
    check-cast v0, Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 186
    .line 187
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    iput-object v0, p0, LFa/c;->m:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 191
    .line 192
    iput-object p1, p0, LFa/c;->n:Landroid/view/View;

    .line 193
    .line 194
    return-void
.end method

.method public final b(FZ)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "dancingBar"

    .line 3
    .line 4
    if-eqz p2, :cond_1

    .line 5
    .line 6
    iget-object v2, p0, LFa/c;->m:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    invoke-virtual {v2, p1}, Lcom/apple/android/music/common/views/ContentArtDancingBarView;->setAspectRatio(F)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw v0

    .line 18
    :cond_1
    :goto_0
    iget-object p1, p0, LFa/c;->m:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 19
    .line 20
    if-eqz p1, :cond_4

    .line 21
    .line 22
    if-eqz p2, :cond_2

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    goto :goto_1

    .line 26
    :cond_2
    const/16 v2, 0x8

    .line 27
    .line 28
    :goto_1
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    iget-object p0, p0, LFa/c;->m:Lcom/apple/android/music/common/views/ContentArtDancingBarView;

    .line 32
    .line 33
    if-eqz p0, :cond_3

    .line 34
    .line 35
    invoke-virtual {p0, p2}, Lcom/apple/android/music/common/views/N;->setPlaying(Z)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_3
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw v0

    .line 43
    :cond_4
    invoke-static {v1}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    throw v0
.end method

.method public final c()Lcom/apple/android/music/download/views/DownloadProgressButton;
    .locals 0

    .line 1
    iget-object p0, p0, LFa/c;->j:Lcom/apple/android/music/download/views/DownloadProgressButton;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "downloadProgressView"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final d()Lcom/apple/android/music/common/views/CustomCheckBox;
    .locals 0

    .line 1
    iget-object p0, p0, LFa/c;->h:Lcom/apple/android/music/common/views/CustomCheckBox;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "editCheckBox"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final e()Lcom/apple/android/music/common/views/CustomTextView;
    .locals 0

    .line 1
    iget-object p0, p0, LFa/c;->k:Lcom/apple/android/music/common/views/CustomTextView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "eyeBrow"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final f()Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, LFa/c;->l:Landroid/widget/ImageView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "favoriteIcon"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final g()Lcom/apple/android/music/common/CustomImageView;
    .locals 0

    .line 1
    iget-object p0, p0, LFa/c;->a:Lcom/apple/android/music/common/CustomImageView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "image"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final h()Landroid/widget/FrameLayout;
    .locals 0

    .line 1
    iget-object p0, p0, LFa/c;->e:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "imageContainer"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final i()Landroid/widget/ImageView;
    .locals 0

    .line 1
    iget-object p0, p0, LFa/c;->g:Landroid/widget/ImageView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "menuActionButton"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final j()Lcom/apple/android/music/common/views/Monogram;
    .locals 0

    .line 1
    iget-object p0, p0, LFa/c;->i:Lcom/apple/android/music/common/views/Monogram;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "monogram"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final k()Lcom/apple/android/music/common/views/CustomTextView;
    .locals 0

    .line 1
    iget-object p0, p0, LFa/c;->d:Lcom/apple/android/music/common/views/CustomTextView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "secondarySubtitle"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final l()Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, LFa/c;->c:Landroid/widget/TextView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "subTitle"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final m()Lcom/apple/android/music/common/views/CustomTextView;
    .locals 0

    .line 1
    iget-object p0, p0, LFa/c;->b:Lcom/apple/android/music/common/views/CustomTextView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "title"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method

.method public final n()Lcom/apple/android/music/common/views/TintableImageView;
    .locals 0

    .line 1
    iget-object p0, p0, LFa/c;->f:Lcom/apple/android/music/common/views/TintableImageView;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "trackActionButton"

    .line 7
    .line 8
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    throw p0
.end method
