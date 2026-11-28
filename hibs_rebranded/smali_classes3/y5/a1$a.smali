.class public Ly5/a1$a;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/a1;->V1(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LK6/a<",
        "Ly4/d;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic i:Ly5/a1;


# direct methods
.method public constructor <init>(Ly5/a1;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly5/a1$a;->i:Ly5/a1;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic m(Ly5/a1$a;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Ly5/a1$a;->r(ILandroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic n(Ly5/a1$a;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ly5/a1$a;->q(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic o(Landroid/view/View;)Z
    .locals 0

    .line 1
    invoke-static {p0}, Ly5/a1$a;->s(Landroid/view/View;)Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private synthetic r(ILandroid/view/View;)V
    .locals 6

    .line 1
    iget-object p2, p0, Ly5/a1$a;->i:Ly5/a1;

    .line 2
    .line 3
    invoke-static {p2}, Ly5/a1;->H1(Ly5/a1;)Lz5/c1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v2, 0x0

    .line 8
    const-wide/16 v4, 0x0

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    move v3, p1

    .line 12
    invoke-interface/range {v0 .. v5}, Lt5/p;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public static synthetic s(Landroid/view/View;)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method


# virtual methods
.method public bridge synthetic l(LL6/c;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p2, Ly4/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Ly5/a1$a;->p(LL6/c;Ly4/d;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public p(LL6/c;Ly4/d;I)V
    .locals 8

    .line 1
    invoke-virtual {p1}, LL6/c;->d()Landroid/view/View;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0x7f0a0222

    .line 6
    .line 7
    .line 8
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/auraudio/music/tools/AnimationTool;->setViewGone(Landroid/view/View;)V

    .line 15
    .line 16
    .line 17
    const v0, 0x7f0a04b4

    .line 18
    .line 19
    .line 20
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Lcom/auraudio/music/ui/widgets/BlockingImageView;

    .line 25
    .line 26
    const v1, 0x7f0a04b5

    .line 27
    .line 28
    .line 29
    invoke-static {p1, v1}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Landroid/widget/TextView;

    .line 34
    .line 35
    instance-of v2, v1, Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 36
    .line 37
    const/4 v3, 0x0

    .line 38
    if-eqz v2, :cond_0

    .line 39
    .line 40
    move-object v2, v1

    .line 41
    check-cast v2, Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;

    .line 42
    .line 43
    invoke-virtual {v2, v3}, Lcom/auraudio/music/ui/widgets/AlwaysMarqueeTextView;->setFocused(Z)V

    .line 44
    .line 45
    .line 46
    :cond_0
    const v2, 0x7f0a04b7

    .line 47
    .line 48
    .line 49
    invoke-static {p1, v2}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Landroid/widget/TextView;

    .line 54
    .line 55
    const v4, 0x7f0a04b3

    .line 56
    .line 57
    .line 58
    invoke-static {p1, v4}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    check-cast v4, Landroid/widget/CheckBox;

    .line 63
    .line 64
    iget-object v5, p0, Ly5/a1$a;->i:Ly5/a1;

    .line 65
    .line 66
    invoke-static {v5, p3, v4}, Ly5/a1;->F1(Ly5/a1;ILandroid/widget/CheckBox;)V

    .line 67
    .line 68
    .line 69
    const v4, 0x7f0a06cc

    .line 70
    .line 71
    .line 72
    invoke-static {p1, v4}, Lcom/auraudio/music/tools/ViewHolder;->get(Landroid/view/View;I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    check-cast v4, Landroid/widget/ImageView;

    .line 77
    .line 78
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-virtual {v4, v5}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    new-instance v5, Ly5/X0;

    .line 86
    .line 87
    invoke-direct {v5, p0}, Ly5/X0;-><init>(Ly5/a1$a;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 91
    .line 92
    .line 93
    if-eqz p2, :cond_1

    .line 94
    .line 95
    invoke-virtual {p2}, Ly4/d;->getName()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    goto :goto_0

    .line 100
    :cond_1
    const-string v4, "Unknown"

    .line 101
    .line 102
    :goto_0
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    invoke-static {v5}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 107
    .line 108
    .line 109
    move-result-object v5

    .line 110
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 111
    .line 112
    .line 113
    move-result-object v6

    .line 114
    invoke-virtual {p2}, Ly4/d;->getId()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    invoke-virtual {v6, v7}, Lu4/b;->p(Ljava/lang/String;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v6

    .line 122
    invoke-virtual {v5, v6}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 123
    .line 124
    .line 125
    move-result-object v5

    .line 126
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 127
    .line 128
    .line 129
    move-result-object v6

    .line 130
    const v7, 0x7f080491

    .line 131
    .line 132
    .line 133
    invoke-virtual {v6, v7}, Lcom/auraudio/music/skinloader/a;->w(I)Landroid/graphics/drawable/Drawable;

    .line 134
    .line 135
    .line 136
    move-result-object v6

    .line 137
    invoke-virtual {v5, v6}, LI2/f;->y0(Landroid/graphics/drawable/Drawable;)LI2/f;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    invoke-virtual {v5, v0}, LI2/f;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 142
    .line 143
    .line 144
    iget-object v0, p0, Ly5/a1$a;->i:Ly5/a1;

    .line 145
    .line 146
    invoke-static {v0, v1, p2}, Ly5/a1;->G1(Ly5/a1;Landroid/widget/TextView;Ly4/d;)V

    .line 147
    .line 148
    .line 149
    iget-object v0, p0, LK6/a;->e:Landroid/content/Context;

    .line 150
    .line 151
    sget-object v5, Lcom/auraudio/music/smartplayer/meta/DefaultDbName;->StyleDBNAME:Lcom/auraudio/music/smartplayer/meta/DefaultDbName;

    .line 152
    .line 153
    invoke-static {v0, v5}, Lcom/auraudio/music/smartplayer/meta/AudioItem;->GetDeafultDbName(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/DefaultDbName;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    iget-object v5, p0, LK6/a;->e:Landroid/content/Context;

    .line 158
    .line 159
    invoke-virtual {v5}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    const v6, 0x7f130737

    .line 164
    .line 165
    .line 166
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v5

    .line 170
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    if-nez v0, :cond_2

    .line 175
    .line 176
    const-string v0, ""

    .line 177
    .line 178
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 179
    .line 180
    .line 181
    move-result v0

    .line 182
    if-eqz v0, :cond_3

    .line 183
    .line 184
    :cond_2
    move-object v4, v5

    .line 185
    :cond_3
    invoke-virtual {v1, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p2}, Ly4/d;->h2()Ljava/lang/Integer;

    .line 189
    .line 190
    .line 191
    move-result-object v0

    .line 192
    if-nez v0, :cond_4

    .line 193
    .line 194
    const/4 p2, 0x0

    .line 195
    goto :goto_1

    .line 196
    :cond_4
    invoke-virtual {p2}, Ly4/d;->h2()Ljava/lang/Integer;

    .line 197
    .line 198
    .line 199
    move-result-object p2

    .line 200
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 201
    .line 202
    .line 203
    move-result p2

    .line 204
    :goto_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 205
    .line 206
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    iget-object v1, p0, LK6/a;->e:Landroid/content/Context;

    .line 213
    .line 214
    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    const v4, 0x7f130094

    .line 219
    .line 220
    .line 221
    invoke-virtual {v1, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v0

    .line 232
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 233
    .line 234
    .line 235
    if-nez p2, :cond_5

    .line 236
    .line 237
    const/16 v3, 0x8

    .line 238
    .line 239
    :cond_5
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 240
    .line 241
    .line 242
    new-instance p2, Ly5/Y0;

    .line 243
    .line 244
    invoke-direct {p2, p0, p3}, Ly5/Y0;-><init>(Ly5/a1$a;I)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 248
    .line 249
    .line 250
    new-instance p2, Ly5/Z0;

    .line 251
    .line 252
    invoke-direct {p2}, Ly5/Z0;-><init>()V

    .line 253
    .line 254
    .line 255
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 256
    .line 257
    .line 258
    return-void
.end method

.method public final synthetic q(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ly5/a1$a;->i:Ly5/a1;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/a1;->H1(Ly5/a1;)Lz5/c1;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Ljava/lang/Integer;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    invoke-interface {v0, p1, v1}, Lt5/p;->onClickOptionButton(Landroid/view/View;I)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
