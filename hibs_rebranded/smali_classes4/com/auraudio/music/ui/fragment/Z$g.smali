.class public Lcom/auraudio/music/ui/fragment/Z$g;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/Z;->Z1(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LK6/a<",
        "Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic i:Lcom/auraudio/music/ui/fragment/Z;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/Z;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$g;->i:Lcom/auraudio/music/ui/fragment/Z;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(Lcom/auraudio/music/ui/fragment/Z$g;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/Z$g;->p(ILandroid/view/View;)V

    return-void
.end method

.method public static synthetic n(Lcom/auraudio/music/ui/fragment/Z$g;ILandroid/view/View;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/ui/fragment/Z$g;->q(ILandroid/view/View;)Z

    move-result p0

    return p0
.end method

.method private synthetic p(ILandroid/view/View;)V
    .locals 6

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/Z$g;->i:Lcom/auraudio/music/ui/fragment/Z;

    .line 2
    .line 3
    invoke-static {p2, p1}, Lcom/auraudio/music/ui/fragment/Z;->M1(Lcom/auraudio/music/ui/fragment/Z;I)I

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/Z$g;->i:Lcom/auraudio/music/ui/fragment/Z;

    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    invoke-static {p2, v0}, Lcom/auraudio/music/ui/fragment/Z;->G1(Lcom/auraudio/music/ui/fragment/Z;I)I

    .line 10
    .line 11
    .line 12
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/Z$g;->i:Lcom/auraudio/music/ui/fragment/Z;

    .line 13
    .line 14
    iget-object v0, p2, Lcom/auraudio/music/ui/fragment/Z;->e:Lt5/d;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    const-wide/16 v4, 0x0

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    move v3, p1

    .line 21
    invoke-interface/range {v0 .. v5}, Lt5/p;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 22
    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public bridge synthetic l(LL6/c;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p2, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/ui/fragment/Z$g;->o(LL6/c;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public o(LL6/c;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;I)V
    .locals 10

    .line 1
    const v0, 0x7f0a0017

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, LL6/c;->e(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/ImageView;

    .line 9
    .line 10
    const v1, 0x7f0a0221

    .line 11
    .line 12
    .line 13
    invoke-virtual {p1, v1}, LL6/c;->e(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroid/widget/ImageView;

    .line 18
    .line 19
    const v2, 0x7f0a016d

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1, v2}, LL6/c;->e(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Landroid/widget/CheckBox;

    .line 27
    .line 28
    const v3, 0x7f0a0019

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v3}, LL6/c;->e(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    check-cast v3, Landroid/widget/TextView;

    .line 36
    .line 37
    const v4, 0x7f0a0016

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v4}, LL6/c;->e(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v4

    .line 44
    check-cast v4, Landroid/widget/TextView;

    .line 45
    .line 46
    const v5, 0x7f0a00d1

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v5}, LL6/c;->e(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    check-cast v5, Landroid/widget/RelativeLayout;

    .line 54
    .line 55
    const v6, 0x7f0a0392

    .line 56
    .line 57
    .line 58
    invoke-virtual {p1, v6}, LL6/c;->e(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    check-cast v6, Landroid/widget/ImageView;

    .line 63
    .line 64
    invoke-static {v1}, Lcom/auraudio/music/tools/AnimationTool;->setViewGone(Landroid/view/View;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->name()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v3, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 76
    .line 77
    .line 78
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    const/16 v7, 0x8

    .line 87
    .line 88
    const/4 v8, 0x0

    .line 89
    if-eqz v1, :cond_0

    .line 90
    .line 91
    iget-object v1, p0, LK6/a;->e:Landroid/content/Context;

    .line 92
    .line 93
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->audioCount()I

    .line 98
    .line 99
    .line 100
    move-result v6

    .line 101
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 102
    .line 103
    .line 104
    move-result-object v6

    .line 105
    const/4 v9, 0x1

    .line 106
    new-array v9, v9, [Ljava/lang/Object;

    .line 107
    .line 108
    aput-object v6, v9, v8

    .line 109
    .line 110
    const v6, 0x7f1306e6

    .line 111
    .line 112
    .line 113
    invoke-virtual {v1, v6, v9}, Landroid/content/res/Resources;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {v4, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 118
    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_0
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->artist()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    invoke-static {v1}, Lcom/auraudio/music/smartplayer/model/ItemModel;->toNoNullString(Ljava/lang/String;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v1

    .line 129
    invoke-virtual {v4, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;->isMmqShow()Z

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-eqz v1, :cond_1

    .line 137
    .line 138
    const/4 v1, 0x0

    .line 139
    goto :goto_0

    .line 140
    :cond_1
    const/16 v1, 0x8

    .line 141
    .line 142
    :goto_0
    invoke-virtual {v6, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 143
    .line 144
    .line 145
    :goto_1
    invoke-static {v8, v8, v8, v8}, Landroid/graphics/Color;->argb(IIII)I

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    invoke-virtual {v5, v1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 150
    .line 151
    .line 152
    const v1, 0x7f08048f

    .line 153
    .line 154
    .line 155
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 156
    .line 157
    .line 158
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z$g;->i:Lcom/auraudio/music/ui/fragment/Z;

    .line 159
    .line 160
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/Z;->F1(Lcom/auraudio/music/ui/fragment/Z;)I

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    if-eq v0, p3, :cond_3

    .line 165
    .line 166
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z$g;->i:Lcom/auraudio/music/ui/fragment/Z;

    .line 167
    .line 168
    invoke-static {v0, p3}, Lcom/auraudio/music/ui/fragment/Z;->G1(Lcom/auraudio/music/ui/fragment/Z;I)I

    .line 169
    .line 170
    .line 171
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-virtual {v0}, Lcom/auraudio/music/tools/BatchModeTool;->getBatchModeState()Z

    .line 176
    .line 177
    .line 178
    move-result v0

    .line 179
    if-eqz v0, :cond_2

    .line 180
    .line 181
    invoke-virtual {v2, v8}, Landroid/view/View;->setVisibility(I)V

    .line 182
    .line 183
    .line 184
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    const v1, 0x7f0804c4

    .line 189
    .line 190
    .line 191
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/skinloader/a;->Y(Landroid/view/View;I)V

    .line 192
    .line 193
    .line 194
    goto :goto_2

    .line 195
    :cond_2
    invoke-virtual {v2, v7}, Landroid/view/View;->setVisibility(I)V

    .line 196
    .line 197
    .line 198
    :goto_2
    invoke-static {}, Lcom/auraudio/music/tools/BatchModeTool;->getInstance()Lcom/auraudio/music/tools/BatchModeTool;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    invoke-virtual {v0, p3}, Lcom/auraudio/music/tools/BatchModeTool;->checkIsSelected(I)Z

    .line 203
    .line 204
    .line 205
    move-result v0

    .line 206
    invoke-virtual {v2, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 207
    .line 208
    .line 209
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Z$g;->i:Lcom/auraudio/music/ui/fragment/Z;

    .line 210
    .line 211
    invoke-static {v0, v3, p2}, Lcom/auraudio/music/ui/fragment/Z;->H1(Lcom/auraudio/music/ui/fragment/Z;Landroid/widget/TextView;Lcom/auraudio/music/smartplayer/mediaprovider/AlbumInfo;)V

    .line 212
    .line 213
    .line 214
    :cond_3
    iget-object p2, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 215
    .line 216
    new-instance v0, Lcom/auraudio/music/ui/fragment/a0;

    .line 217
    .line 218
    invoke-direct {v0, p0, p3}, Lcom/auraudio/music/ui/fragment/a0;-><init>(Lcom/auraudio/music/ui/fragment/Z$g;I)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {p2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 222
    .line 223
    .line 224
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 225
    .line 226
    new-instance p2, Lcom/auraudio/music/ui/fragment/b0;

    .line 227
    .line 228
    invoke-direct {p2, p0, p3}, Lcom/auraudio/music/ui/fragment/b0;-><init>(Lcom/auraudio/music/ui/fragment/Z$g;I)V

    .line 229
    .line 230
    .line 231
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 232
    .line 233
    .line 234
    return-void
.end method

.method public final synthetic q(ILandroid/view/View;)Z
    .locals 6

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/Z$g;->i:Lcom/auraudio/music/ui/fragment/Z;

    .line 2
    .line 3
    invoke-static {p2, p1}, Lcom/auraudio/music/ui/fragment/Z;->M1(Lcom/auraudio/music/ui/fragment/Z;I)I

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/Z$g;->i:Lcom/auraudio/music/ui/fragment/Z;

    .line 7
    .line 8
    const/4 v0, -0x1

    .line 9
    invoke-static {p2, v0}, Lcom/auraudio/music/ui/fragment/Z;->G1(Lcom/auraudio/music/ui/fragment/Z;I)I

    .line 10
    .line 11
    .line 12
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/Z$g;->i:Lcom/auraudio/music/ui/fragment/Z;

    .line 13
    .line 14
    iget-object p2, p2, Lcom/auraudio/music/ui/fragment/Z;->e:Lt5/d;

    .line 15
    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    if-nez p2, :cond_0

    .line 23
    .line 24
    iget-object p2, p0, Lcom/auraudio/music/ui/fragment/Z$g;->i:Lcom/auraudio/music/ui/fragment/Z;

    .line 25
    .line 26
    iget-object v0, p2, Lcom/auraudio/music/ui/fragment/Z;->e:Lt5/d;

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    const-wide/16 v4, 0x0

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    move v3, p1

    .line 33
    invoke-interface/range {v0 .. v5}, Lt5/p;->onItemLongClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Z$g;->i:Lcom/auraudio/music/ui/fragment/Z;

    .line 37
    .line 38
    const/4 p2, 0x1

    .line 39
    invoke-virtual {p1, p2}, Lcom/auraudio/music/ui/fragment/Z;->z(Z)V

    .line 40
    .line 41
    .line 42
    return p2
.end method
