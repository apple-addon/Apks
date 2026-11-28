.class public Lcom/auraudio/music/ui/adapters3/r;
.super Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/ui/adapters3/r$d;,
        Lcom/auraudio/music/ui/adapters3/r$c;,
        Lcom/auraudio/music/ui/adapters3/r$a;,
        Lcom/auraudio/music/ui/adapters3/r$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter<",
        "Landroidx/recyclerview/widget/RecyclerView$E;",
        ">;",
        "Landroid/view/View$OnClickListener;"
    }
.end annotation


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;"
        }
    .end annotation
.end field

.field public b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public c:Z

.field public d:I

.field public e:I

.field public f:Lcom/auraudio/music/ui/adapters3/r$d;

.field public g:Lt5/S$b;

.field public h:Lcom/auraudio/music/ui/adapters3/r$c;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/r;->b:Ljava/util/List;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    iput-boolean p1, p0, Lcom/auraudio/music/ui/adapters3/r;->c:Z

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->removePlayStateListener()V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters3/r;->b:Ljava/util/List;

    .line 18
    .line 19
    invoke-interface {p1}, Ljava/util/List;->clear()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/auraudio/music/ui/adapters3/r;->e()V

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters3/r;->setHasStableIds(Z)V

    .line 27
    .line 28
    .line 29
    return-void
.end method

.method public static synthetic c(Lcom/auraudio/music/ui/adapters3/r;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/auraudio/music/ui/adapters3/r;->d:I

    .line 2
    .line 3
    return p0
.end method

.method public static synthetic d(Lcom/auraudio/music/ui/adapters3/r;)Lt5/S$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters3/r;->g:Lt5/S$b;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final e()V
    .locals 1

    .line 1
    const v0, 0x7f0804c4

    .line 2
    .line 3
    .line 4
    iput v0, p0, Lcom/auraudio/music/ui/adapters3/r;->d:I

    .line 5
    .line 6
    const v0, 0x7f0801c8

    .line 7
    .line 8
    .line 9
    iput v0, p0, Lcom/auraudio/music/ui/adapters3/r;->e:I

    .line 10
    .line 11
    return-void
.end method

.method public f(Ljava/util/List;Ljava/util/List;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/r;->a:Ljava/util/List;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters3/r;->b:Ljava/util/List;

    .line 4
    .line 5
    iput-boolean p3, p0, Lcom/auraudio/music/ui/adapters3/r;->c:Z

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$g;->notifyDataSetChanged()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public getItemCount()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/r;->a:Ljava/util/List;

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

.method public getItemId(I)J
    .locals 2

    int-to-long v0, p1

    return-wide v0
.end method

.method public onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$E;I)V
    .locals 7

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Lcom/auraudio/music/ui/adapters3/r$c;

    .line 3
    .line 4
    iput-object v0, p0, Lcom/auraudio/music/ui/adapters3/r;->h:Lcom/auraudio/music/ui/adapters3/r$c;

    .line 5
    .line 6
    iget-object v0, v0, Lcom/auraudio/music/ui/adapters3/r$c;->a:Landroid/view/View;

    .line 7
    .line 8
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/r;->a:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters3/r;->h:Lcom/auraudio/music/ui/adapters3/r$c;

    .line 24
    .line 25
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters3/r$c;->b:Landroid/widget/TextView;

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 32
    .line 33
    .line 34
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 35
    .line 36
    invoke-static {v1}, Lcom/auraudio/music/tools/HiddenFoldersStorage;->getInstance(Landroid/content/Context;)Lcom/auraudio/music/tools/HiddenFoldersStorage;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v1}, Lcom/auraudio/music/tools/HiddenFoldersStorage;->getAllDataAsListByFolder()Ljava/util/List;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    const/4 v3, 0x1

    .line 53
    const/4 v4, 0x0

    .line 54
    if-eqz v2, :cond_3

    .line 55
    .line 56
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    check-cast v2, LH4/m;

    .line 61
    .line 62
    iget-object v5, v2, LH4/m;->a:Ljava/lang/String;

    .line 63
    .line 64
    sget-object v6, Ljava/io/File;->separator:Ljava/lang/String;

    .line 65
    .line 66
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    xor-int/2addr v3, v5

    .line 71
    if-eqz v3, :cond_1

    .line 72
    .line 73
    iget-object v3, v2, LH4/m;->a:Ljava/lang/String;

    .line 74
    .line 75
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->name()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    if-nez v3, :cond_2

    .line 84
    .line 85
    :cond_1
    iget-object v2, v2, LH4/m;->a:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-eqz v2, :cond_0

    .line 96
    .line 97
    :cond_2
    new-instance p2, Landroid/view/ViewGroup$LayoutParams;

    .line 98
    .line 99
    invoke-direct {p2, v4, v4}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 100
    .line 101
    .line 102
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 103
    .line 104
    invoke-virtual {v0, p2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 105
    .line 106
    .line 107
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 108
    .line 109
    const/16 p2, 0x8

    .line 110
    .line 111
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 112
    .line 113
    .line 114
    return-void

    .line 115
    :cond_3
    new-instance v1, Landroid/view/ViewGroup$LayoutParams;

    .line 116
    .line 117
    const/4 v2, -0x1

    .line 118
    const/4 v5, -0x2

    .line 119
    invoke-direct {v1, v2, v5}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    .line 120
    .line 121
    .line 122
    iget-object v2, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 123
    .line 124
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 125
    .line 126
    .line 127
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView$E;->itemView:Landroid/view/View;

    .line 128
    .line 129
    invoke-virtual {p1, v1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 130
    .line 131
    .line 132
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    iget-object v1, p0, Lcom/auraudio/music/ui/adapters3/r;->h:Lcom/auraudio/music/ui/adapters3/r$c;

    .line 137
    .line 138
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters3/r$c;->c:Landroid/widget/CheckBox;

    .line 139
    .line 140
    iget v2, p0, Lcom/auraudio/music/ui/adapters3/r;->d:I

    .line 141
    .line 142
    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 143
    .line 144
    .line 145
    iget-boolean p1, p0, Lcom/auraudio/music/ui/adapters3/r;->c:Z

    .line 146
    .line 147
    if-eqz p1, :cond_4

    .line 148
    .line 149
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters3/r;->h:Lcom/auraudio/music/ui/adapters3/r$c;

    .line 150
    .line 151
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters3/r$c;->c:Landroid/widget/CheckBox;

    .line 152
    .line 153
    invoke-virtual {p1, v3}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 154
    .line 155
    .line 156
    goto/16 :goto_1

    .line 157
    .line 158
    :cond_4
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters3/r;->b:Ljava/util/List;

    .line 159
    .line 160
    if-eqz p1, :cond_8

    .line 161
    .line 162
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 163
    .line 164
    .line 165
    move-result p1

    .line 166
    if-lez p1, :cond_8

    .line 167
    .line 168
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters3/r;->b:Ljava/util/List;

    .line 169
    .line 170
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    :cond_5
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    if-eqz v1, :cond_8

    .line 179
    .line 180
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    check-cast v1, Ljava/lang/String;

    .line 185
    .line 186
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/mediaprovider/MediaFile;->path()Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v5

    .line 194
    if-eqz v5, :cond_6

    .line 195
    .line 196
    const/4 v4, 0x1

    .line 197
    goto :goto_0

    .line 198
    :cond_6
    const-string v5, "/"

    .line 199
    .line 200
    invoke-virtual {v1, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 201
    .line 202
    .line 203
    move-result v6

    .line 204
    if-eqz v6, :cond_7

    .line 205
    .line 206
    new-instance v6, Ljava/lang/StringBuilder;

    .line 207
    .line 208
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    .line 213
    .line 214
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    move-result-object v2

    .line 221
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    if-eqz v1, :cond_5

    .line 226
    .line 227
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters3/r;->h:Lcom/auraudio/music/ui/adapters3/r$c;

    .line 232
    .line 233
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters3/r$c;->c:Landroid/widget/CheckBox;

    .line 234
    .line 235
    iget v5, p0, Lcom/auraudio/music/ui/adapters3/r;->e:I

    .line 236
    .line 237
    invoke-virtual {v1, v2, v5}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 238
    .line 239
    .line 240
    goto :goto_0

    .line 241
    :cond_7
    const-string v5, "\\"

    .line 242
    .line 243
    invoke-virtual {v1, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 244
    .line 245
    .line 246
    move-result v5

    .line 247
    if-eqz v5, :cond_5

    .line 248
    .line 249
    invoke-virtual {v1, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 250
    .line 251
    .line 252
    move-result v1

    .line 253
    if-eqz v1, :cond_5

    .line 254
    .line 255
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 256
    .line 257
    .line 258
    move-result-object v1

    .line 259
    iget-object v2, p0, Lcom/auraudio/music/ui/adapters3/r;->h:Lcom/auraudio/music/ui/adapters3/r$c;

    .line 260
    .line 261
    iget-object v2, v2, Lcom/auraudio/music/ui/adapters3/r$c;->c:Landroid/widget/CheckBox;

    .line 262
    .line 263
    iget v5, p0, Lcom/auraudio/music/ui/adapters3/r;->e:I

    .line 264
    .line 265
    invoke-virtual {v1, v2, v5}, Lcom/auraudio/music/skinloader/a;->X(Landroid/widget/CheckBox;I)V

    .line 266
    .line 267
    .line 268
    goto :goto_0

    .line 269
    :cond_8
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters3/r;->h:Lcom/auraudio/music/ui/adapters3/r$c;

    .line 270
    .line 271
    iget-object p1, p1, Lcom/auraudio/music/ui/adapters3/r$c;->c:Landroid/widget/CheckBox;

    .line 272
    .line 273
    invoke-virtual {p1, v4}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 274
    .line 275
    .line 276
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters3/r;->h:Lcom/auraudio/music/ui/adapters3/r$c;

    .line 277
    .line 278
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters3/r$c;->d:Landroid/widget/RelativeLayout;

    .line 279
    .line 280
    new-instance v1, Lcom/auraudio/music/ui/adapters3/r$a;

    .line 281
    .line 282
    invoke-direct {v1, p0, p2, p1}, Lcom/auraudio/music/ui/adapters3/r$a;-><init>(Lcom/auraudio/music/ui/adapters3/r;ILcom/auraudio/music/ui/adapters3/r$c;)V

    .line 283
    .line 284
    .line 285
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 286
    .line 287
    .line 288
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters3/r;->h:Lcom/auraudio/music/ui/adapters3/r$c;

    .line 289
    .line 290
    iget-object v0, p1, Lcom/auraudio/music/ui/adapters3/r$c;->a:Landroid/view/View;

    .line 291
    .line 292
    new-instance v1, Lcom/auraudio/music/ui/adapters3/r$b;

    .line 293
    .line 294
    invoke-direct {v1, p0, p2, p1}, Lcom/auraudio/music/ui/adapters3/r$b;-><init>(Lcom/auraudio/music/ui/adapters3/r;ILcom/auraudio/music/ui/adapters3/r$c;)V

    .line 295
    .line 296
    .line 297
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 298
    .line 299
    .line 300
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters3/r;->f:Lcom/auraudio/music/ui/adapters3/r$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Ljava/lang/Integer;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-interface {v0, p1, v1}, Lcom/auraudio/music/ui/adapters3/r$d;->onItemClick(Landroid/view/View;I)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
.end method

.method public onCreateViewHolder(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$E;
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->mContext:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const p2, 0x7f0d01b5

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p1, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    if-eqz p2, :cond_0

    .line 23
    .line 24
    const/4 p2, 0x1

    .line 25
    invoke-virtual {p1, p2}, Landroid/view/View;->setFocusable(Z)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1}, Lcom/auraudio/music/ui/adapters/BaseRecyclerAdapter;->setFocusMoveLisener(Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    new-instance p2, Lcom/auraudio/music/ui/adapters3/r$c;

    .line 32
    .line 33
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/ui/adapters3/r$c;-><init>(Lcom/auraudio/music/ui/adapters3/r;Landroid/view/View;)V

    .line 34
    .line 35
    .line 36
    return-object p2
.end method

.method public setCheckBoxClickListener(Lt5/S$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/r;->g:Lt5/S$b;

    .line 2
    .line 3
    return-void
.end method

.method public setHasStableIds(Z)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView$g;->setHasStableIds(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setOnItemClickListener(Lcom/auraudio/music/ui/adapters3/r$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters3/r;->f:Lcom/auraudio/music/ui/adapters3/r$d;

    .line 2
    .line 3
    return-void
.end method
