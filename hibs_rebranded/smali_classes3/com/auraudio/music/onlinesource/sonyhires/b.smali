.class public Lcom/auraudio/music/onlinesource/sonyhires/b;
.super Lcom/auraudio/music/ui/fragment/L0;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Li6/a$d;
.implements Li6/d$c;
.implements Li6/c$c;
.implements Li6/e$d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/onlinesource/sonyhires/b$j;,
        Lcom/auraudio/music/onlinesource/sonyhires/b$g;,
        Lcom/auraudio/music/onlinesource/sonyhires/b$i;,
        Lcom/auraudio/music/onlinesource/sonyhires/b$h;
    }
.end annotation


# static fields
.field public static final V3:Ljava/lang/String; = "updateListViewDatas"


# instance fields
.field public C:Landroid/widget/LinearLayout;

.field public C1:Li6/e;

.field public C2:Landroid/widget/TextView;

.field public D:Landroid/widget/LinearLayout;

.field public E:Landroid/widget/LinearLayout;

.field public H:Landroid/widget/LinearLayout;

.field public I:Landroid/widget/LinearLayout;

.field public I1:Li6/d;

.field public I2:Landroid/widget/TextView;

.field public K:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;",
            ">;"
        }
    .end annotation
.end field

.field public L:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;",
            ">;"
        }
    .end annotation
.end field

.field public M:Landroid/widget/TextView;

.field public O:Landroid/widget/TextView;

.field public Q:Landroid/widget/TextView;

.field public T:Landroid/widget/TextView;

.field public T1:Li6/d;

.field public V1:Landroid/widget/LinearLayout;

.field public V2:Z

.field public X:Landroid/widget/TextView;

.field public Y:Landroid/widget/TextView;

.field public Z:Landroid/widget/TextView;

.field public a:Landroid/view/View;

.field public b:Lcom/youth/banner/Banner;

.field public b1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public b2:Landroid/widget/LinearLayout;

.field public c:Z

.field public d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;",
            ">;"
        }
    .end annotation
.end field

.field public e:Landroidx/core/widget/NestedScrollView;

.field public f:Lcom/auraudio/music/onlinesource/sonyhires/b$j;

.field public g:Z

.field public g1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public g2:Landroid/widget/LinearLayout;

.field public h:Z

.field public h1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public h2:Landroid/widget/LinearLayout;

.field public h3:I

.field public i:Landroid/widget/RelativeLayout;

.field public j:Landroid/widget/ProgressBar;

.field public k:Landroid/widget/TextView;

.field public k0:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public k1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public l:Landroid/widget/TextView;

.field public m:Landroid/widget/TextView;

.field public n:Landroid/widget/RelativeLayout;

.field public o:Landroid/widget/RelativeLayout;

.field public p:Landroid/widget/LinearLayout;

.field public p1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

.field public p2:Landroid/widget/LinearLayout;

.field public q:Landroid/view/View;

.field public q1:Li6/a;

.field public q2:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

.field public final q3:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$OnDownloadCompletedListener;

.field public r:Landroid/widget/LinearLayout;

.field public s:Landroid/widget/LinearLayout;

.field public t:Landroid/widget/LinearLayout;

.field public u:Landroid/widget/LinearLayout;

.field public v:Landroid/widget/LinearLayout;

.field public w:Landroid/widget/LinearLayout;

.field public x:Landroid/widget/LinearLayout;

.field public x1:Li6/a;

.field public x2:Landroid/widget/TextView;

.field public y:Landroid/widget/LinearLayout;

.field public y1:Li6/c;

.field public y2:Landroid/widget/ImageView;

.field public z:Landroid/widget/LinearLayout;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/ui/fragment/L0;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->c:Z

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->g:Z

    .line 9
    .line 10
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->h:Z

    .line 11
    .line 12
    sget v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->ONLY_LOCAL:I

    .line 13
    .line 14
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->h3:I

    .line 15
    .line 16
    new-instance v0, Lh6/s;

    .line 17
    .line 18
    invoke-direct {v0}, Lh6/s;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->q3:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$OnDownloadCompletedListener;

    .line 22
    .line 23
    return-void
.end method

.method public static synthetic A1(Lcom/auraudio/music/onlinesource/sonyhires/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->m2()V

    return-void
.end method

.method public static synthetic B1(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->o2(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V

    return-void
.end method

.method public static synthetic C1(Lcom/auraudio/music/onlinesource/sonyhires/b;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->c:Z

    .line 2
    .line 3
    return p1
.end method

.method private D2(Ljava/util/List;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_13

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_4

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p:Landroid/widget/LinearLayout;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p:Landroid/widget/LinearLayout;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p:Landroid/widget/LinearLayout;

    .line 23
    .line 24
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->I:Landroid/widget/LinearLayout;

    .line 25
    .line 26
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 27
    .line 28
    .line 29
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/b$f;

    .line 30
    .line 31
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/b$f;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/b;)V

    .line 32
    .line 33
    .line 34
    invoke-static {p1, v0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    const/4 v0, 0x0

    .line 42
    const/4 v2, 0x0

    .line 43
    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-eqz v3, :cond_12

    .line 48
    .line 49
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    check-cast v3, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;

    .line 54
    .line 55
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getChannelResourceList()Ljava/util/List;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    if-eqz v4, :cond_1

    .line 60
    .line 61
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-nez v5, :cond_2

    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_2
    const-string v5, "topBanner"

    .line 69
    .line 70
    const/4 v6, 0x1

    .line 71
    if-nez v0, :cond_3

    .line 72
    .line 73
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getCode()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v7

    .line 77
    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v7

    .line 81
    if-eqz v7, :cond_4

    .line 82
    .line 83
    :cond_3
    if-ne v0, v6, :cond_5

    .line 84
    .line 85
    if-nez v2, :cond_5

    .line 86
    .line 87
    :cond_4
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p:Landroid/widget/LinearLayout;

    .line 88
    .line 89
    iget-object v7, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->o:Landroid/widget/RelativeLayout;

    .line 90
    .line 91
    invoke-virtual {v2, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 92
    .line 93
    .line 94
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->o:Landroid/widget/RelativeLayout;

    .line 95
    .line 96
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 97
    .line 98
    .line 99
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p:Landroid/widget/LinearLayout;

    .line 100
    .line 101
    iget-object v7, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->r:Landroid/widget/LinearLayout;

    .line 102
    .line 103
    invoke-virtual {v2, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 104
    .line 105
    .line 106
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->r:Landroid/widget/LinearLayout;

    .line 107
    .line 108
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 109
    .line 110
    .line 111
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p:Landroid/widget/LinearLayout;

    .line 112
    .line 113
    iget-object v7, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->q:Landroid/view/View;

    .line 114
    .line 115
    invoke-virtual {v2, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 116
    .line 117
    .line 118
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->q:Landroid/view/View;

    .line 119
    .line 120
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 121
    .line 122
    .line 123
    const/4 v2, 0x1

    .line 124
    :cond_5
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getResourceType()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object v7

    .line 128
    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    .line 129
    .line 130
    .line 131
    invoke-virtual {v7}, Ljava/lang/String;->hashCode()I

    .line 132
    .line 133
    .line 134
    move-result v8

    .line 135
    const/4 v9, -0x1

    .line 136
    sparse-switch v8, :sswitch_data_0

    .line 137
    .line 138
    .line 139
    :goto_1
    const/4 v6, -0x1

    .line 140
    goto :goto_2

    .line 141
    :sswitch_0
    const-string v6, "playlist"

    .line 142
    .line 143
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v6

    .line 147
    if-nez v6, :cond_6

    .line 148
    .line 149
    goto :goto_1

    .line 150
    :cond_6
    const/4 v6, 0x4

    .line 151
    goto :goto_2

    .line 152
    :sswitch_1
    const-string v6, "track"

    .line 153
    .line 154
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result v6

    .line 158
    if-nez v6, :cond_7

    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_7
    const/4 v6, 0x3

    .line 162
    goto :goto_2

    .line 163
    :sswitch_2
    const-string v6, "album"

    .line 164
    .line 165
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result v6

    .line 169
    if-nez v6, :cond_8

    .line 170
    .line 171
    goto :goto_1

    .line 172
    :cond_8
    const/4 v6, 0x2

    .line 173
    goto :goto_2

    .line 174
    :sswitch_3
    const-string v8, "column"

    .line 175
    .line 176
    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v7

    .line 180
    if-nez v7, :cond_a

    .line 181
    .line 182
    goto :goto_1

    .line 183
    :sswitch_4
    const-string v6, "banner"

    .line 184
    .line 185
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v6

    .line 189
    if-nez v6, :cond_9

    .line 190
    .line 191
    goto :goto_1

    .line 192
    :cond_9
    const/4 v6, 0x0

    .line 193
    :cond_a
    :goto_2
    packed-switch v6, :pswitch_data_0

    .line 194
    .line 195
    .line 196
    goto/16 :goto_3

    .line 197
    .line 198
    :pswitch_0
    iget-boolean v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->h:Z

    .line 199
    .line 200
    if-eqz v4, :cond_b

    .line 201
    .line 202
    goto/16 :goto_0

    .line 203
    .line 204
    :cond_b
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p:Landroid/widget/LinearLayout;

    .line 205
    .line 206
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->z:Landroid/widget/LinearLayout;

    .line 207
    .line 208
    invoke-virtual {v4, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 209
    .line 210
    .line 211
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->z:Landroid/widget/LinearLayout;

    .line 212
    .line 213
    invoke-virtual {v4, v1}, Landroid/view/View;->setVisibility(I)V

    .line 214
    .line 215
    .line 216
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->y1:Li6/c;

    .line 217
    .line 218
    invoke-virtual {v4, v3}, Li6/c;->e(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;)V

    .line 219
    .line 220
    .line 221
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->Q:Landroid/widget/TextView;

    .line 222
    .line 223
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getName()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 228
    .line 229
    .line 230
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p2:Landroid/widget/LinearLayout;

    .line 231
    .line 232
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getId()Ljava/lang/String;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    invoke-virtual {v4, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 237
    .line 238
    .line 239
    goto/16 :goto_3

    .line 240
    .line 241
    :pswitch_1
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getCode()Ljava/lang/String;

    .line 242
    .line 243
    .line 244
    move-result-object v4

    .line 245
    const-string v5, "recommend_track_S"

    .line 246
    .line 247
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    move-result v4

    .line 251
    if-eqz v4, :cond_d

    .line 252
    .line 253
    iget-boolean v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->h:Z

    .line 254
    .line 255
    if-eqz v4, :cond_c

    .line 256
    .line 257
    goto/16 :goto_0

    .line 258
    .line 259
    :cond_c
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p:Landroid/widget/LinearLayout;

    .line 260
    .line 261
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->D:Landroid/widget/LinearLayout;

    .line 262
    .line 263
    invoke-virtual {v4, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 264
    .line 265
    .line 266
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->D:Landroid/widget/LinearLayout;

    .line 267
    .line 268
    invoke-virtual {v4, v1}, Landroid/view/View;->setVisibility(I)V

    .line 269
    .line 270
    .line 271
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->Y:Landroid/widget/TextView;

    .line 272
    .line 273
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getName()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v5

    .line 277
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 278
    .line 279
    .line 280
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->I1:Li6/d;

    .line 281
    .line 282
    invoke-virtual {v4, v3}, Li6/d;->g(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;)V

    .line 283
    .line 284
    .line 285
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->g2:Landroid/widget/LinearLayout;

    .line 286
    .line 287
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getId()Ljava/lang/String;

    .line 288
    .line 289
    .line 290
    move-result-object v3

    .line 291
    invoke-virtual {v4, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 292
    .line 293
    .line 294
    goto/16 :goto_3

    .line 295
    .line 296
    :cond_d
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getCode()Ljava/lang/String;

    .line 297
    .line 298
    .line 299
    move-result-object v4

    .line 300
    const-string v5, "free"

    .line 301
    .line 302
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    move-result v4

    .line 306
    if-eqz v4, :cond_11

    .line 307
    .line 308
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p:Landroid/widget/LinearLayout;

    .line 309
    .line 310
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->C:Landroid/widget/LinearLayout;

    .line 311
    .line 312
    invoke-virtual {v4, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 313
    .line 314
    .line 315
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->C:Landroid/widget/LinearLayout;

    .line 316
    .line 317
    invoke-virtual {v4, v1}, Landroid/view/View;->setVisibility(I)V

    .line 318
    .line 319
    .line 320
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->Z:Landroid/widget/TextView;

    .line 321
    .line 322
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getName()Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v5

    .line 326
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 327
    .line 328
    .line 329
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->T1:Li6/d;

    .line 330
    .line 331
    invoke-virtual {v4, v3}, Li6/d;->g(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;)V

    .line 332
    .line 333
    .line 334
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->h2:Landroid/widget/LinearLayout;

    .line 335
    .line 336
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getId()Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v3

    .line 340
    invoke-virtual {v4, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 341
    .line 342
    .line 343
    goto/16 :goto_3

    .line 344
    .line 345
    :pswitch_2
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getCode()Ljava/lang/String;

    .line 346
    .line 347
    .line 348
    move-result-object v4

    .line 349
    const-string v5, "latest"

    .line 350
    .line 351
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 352
    .line 353
    .line 354
    move-result v4

    .line 355
    if-eqz v4, :cond_e

    .line 356
    .line 357
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p:Landroid/widget/LinearLayout;

    .line 358
    .line 359
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->E:Landroid/widget/LinearLayout;

    .line 360
    .line 361
    invoke-virtual {v4, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 362
    .line 363
    .line 364
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->E:Landroid/widget/LinearLayout;

    .line 365
    .line 366
    invoke-virtual {v4, v1}, Landroid/view/View;->setVisibility(I)V

    .line 367
    .line 368
    .line 369
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->q1:Li6/a;

    .line 370
    .line 371
    invoke-virtual {v4, v3}, Li6/a;->g(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;)V

    .line 372
    .line 373
    .line 374
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->M:Landroid/widget/TextView;

    .line 375
    .line 376
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getName()Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v5

    .line 380
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 381
    .line 382
    .line 383
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->V1:Landroid/widget/LinearLayout;

    .line 384
    .line 385
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getId()Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v3

    .line 389
    invoke-virtual {v4, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 390
    .line 391
    .line 392
    goto :goto_3

    .line 393
    :cond_e
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getCode()Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v4

    .line 397
    const-string v5, "recommend"

    .line 398
    .line 399
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 400
    .line 401
    .line 402
    move-result v4

    .line 403
    if-eqz v4, :cond_11

    .line 404
    .line 405
    iget-boolean v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->h:Z

    .line 406
    .line 407
    if-eqz v4, :cond_f

    .line 408
    .line 409
    goto/16 :goto_0

    .line 410
    .line 411
    :cond_f
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p:Landroid/widget/LinearLayout;

    .line 412
    .line 413
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->H:Landroid/widget/LinearLayout;

    .line 414
    .line 415
    invoke-virtual {v4, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 416
    .line 417
    .line 418
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->H:Landroid/widget/LinearLayout;

    .line 419
    .line 420
    invoke-virtual {v4, v1}, Landroid/view/View;->setVisibility(I)V

    .line 421
    .line 422
    .line 423
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->x1:Li6/a;

    .line 424
    .line 425
    invoke-virtual {v4, v3}, Li6/a;->g(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;)V

    .line 426
    .line 427
    .line 428
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->O:Landroid/widget/TextView;

    .line 429
    .line 430
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getName()Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v5

    .line 434
    invoke-virtual {v4, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 435
    .line 436
    .line 437
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->b2:Landroid/widget/LinearLayout;

    .line 438
    .line 439
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getId()Ljava/lang/String;

    .line 440
    .line 441
    .line 442
    move-result-object v3

    .line 443
    invoke-virtual {v4, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 444
    .line 445
    .line 446
    goto :goto_3

    .line 447
    :pswitch_3
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p:Landroid/widget/LinearLayout;

    .line 448
    .line 449
    invoke-virtual {p0, v5, v3, v4}, Lcom/auraudio/music/onlinesource/sonyhires/b;->C2(Landroid/widget/LinearLayout;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;Ljava/util/List;)V

    .line 450
    .line 451
    .line 452
    goto :goto_3

    .line 453
    :pswitch_4
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getCode()Ljava/lang/String;

    .line 454
    .line 455
    .line 456
    move-result-object v6

    .line 457
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 458
    .line 459
    .line 460
    move-result v5

    .line 461
    if-eqz v5, :cond_10

    .line 462
    .line 463
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p:Landroid/widget/LinearLayout;

    .line 464
    .line 465
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->b:Lcom/youth/banner/Banner;

    .line 466
    .line 467
    invoke-virtual {v3, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 468
    .line 469
    .line 470
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->b:Lcom/youth/banner/Banner;

    .line 471
    .line 472
    invoke-virtual {v3, v1}, Landroid/view/View;->setVisibility(I)V

    .line 473
    .line 474
    .line 475
    invoke-direct {p0, v4}, Lcom/auraudio/music/onlinesource/sonyhires/b;->F2(Ljava/util/List;)V

    .line 476
    .line 477
    .line 478
    goto :goto_3

    .line 479
    :cond_10
    invoke-virtual {v3}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getCode()Ljava/lang/String;

    .line 480
    .line 481
    .line 482
    move-result-object v4

    .line 483
    const-string v5, "middleBanner"

    .line 484
    .line 485
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 486
    .line 487
    .line 488
    move-result v4

    .line 489
    if-eqz v4, :cond_11

    .line 490
    .line 491
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p:Landroid/widget/LinearLayout;

    .line 492
    .line 493
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 494
    .line 495
    invoke-virtual {v4, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 496
    .line 497
    .line 498
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 499
    .line 500
    invoke-virtual {v4, v1}, Landroid/view/View;->setVisibility(I)V

    .line 501
    .line 502
    .line 503
    invoke-virtual {p0, v3}, Lcom/auraudio/music/onlinesource/sonyhires/b;->E2(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;)V

    .line 504
    .line 505
    .line 506
    :cond_11
    :goto_3
    add-int/lit8 v0, v0, 0x1

    .line 507
    .line 508
    goto/16 :goto_0

    .line 509
    .line 510
    :cond_12
    return-void

    .line 511
    :cond_13
    :goto_4
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p:Landroid/widget/LinearLayout;

    .line 512
    .line 513
    const/16 v0, 0x8

    .line 514
    .line 515
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 516
    .line 517
    .line 518
    return-void

    .line 519
    :sswitch_data_0
    .sparse-switch
        -0x533a80d4 -> :sswitch_4
        -0x50c12caa -> :sswitch_3
        0x5897e6f -> :sswitch_2
        0x697f14b -> :sswitch_1
        0x700681d2 -> :sswitch_0
    .end sparse-switch

    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static synthetic E1(Lcom/auraudio/music/onlinesource/sonyhires/b;)Landroid/widget/ProgressBar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->j:Landroid/widget/ProgressBar;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic F1(Lcom/auraudio/music/onlinesource/sonyhires/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/L0;->dismissLoaddingDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private F2(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->K:Ljava/util/List;

    .line 4
    .line 5
    new-instance v0, Ljava/util/ArrayList;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->b:Lcom/youth/banner/Banner;

    .line 35
    .line 36
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-lez v1, :cond_1

    .line 41
    .line 42
    const/4 v1, 0x0

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    const/16 v1, 0x8

    .line 45
    .line 46
    :goto_1
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 47
    .line 48
    .line 49
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->b:Lcom/youth/banner/Banner;

    .line 50
    .line 51
    invoke-virtual {p1, v0}, Lcom/youth/banner/Banner;->z(Ljava/util/List;)Lcom/youth/banner/Banner;

    .line 52
    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->b:Lcom/youth/banner/Banner;

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/youth/banner/Banner;->H()Lcom/youth/banner/Banner;

    .line 57
    .line 58
    .line 59
    :cond_2
    return-void
.end method

.method public static synthetic G1(Lcom/auraudio/music/onlinesource/sonyhires/b;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->K:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic H1(Lcom/auraudio/music/onlinesource/sonyhires/b;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/onlinesource/sonyhires/b;->x2(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic M1(Lcom/auraudio/music/onlinesource/sonyhires/b;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->u2(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic N1(Lcom/auraudio/music/onlinesource/sonyhires/b;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->y2(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic O1(Lcom/auraudio/music/onlinesource/sonyhires/b;)Lcom/youth/banner/Banner;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->b:Lcom/youth/banner/Banner;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic P1(Lcom/auraudio/music/onlinesource/sonyhires/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->B2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic Q1(Lcom/auraudio/music/onlinesource/sonyhires/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->v2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic S1(Lcom/auraudio/music/onlinesource/sonyhires/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->z2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic T1(Lcom/auraudio/music/onlinesource/sonyhires/b;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->V2:Z

    .line 2
    .line 3
    return p1
.end method

.method public static synthetic U1(Lcom/auraudio/music/onlinesource/sonyhires/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->A2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic V1(Lcom/auraudio/music/onlinesource/sonyhires/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->G2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic W1(Lcom/auraudio/music/onlinesource/sonyhires/b;)Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->d:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic X1(Lcom/auraudio/music/onlinesource/sonyhires/b;Ljava/util/List;)Ljava/util/List;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->d:Ljava/util/List;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic Z1(Lcom/auraudio/music/onlinesource/sonyhires/b;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->D2(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a2(Lcom/auraudio/music/onlinesource/sonyhires/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/L0;->dismissLoaddingDialog()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b2(Lcom/auraudio/music/onlinesource/sonyhires/b;)Landroidx/core/widget/NestedScrollView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->e:Landroidx/core/widget/NestedScrollView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c2(Lcom/auraudio/music/onlinesource/sonyhires/b;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->g:Z

    .line 2
    .line 3
    return p1
.end method

.method private downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LI2/l;->K(Landroid/content/Context;)LI2/q;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1}, LI2/g;->K0()LI2/c;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const v0, 0x7f080492

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, LI2/b;->y0(I)LI2/b;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-virtual {p1, p2}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 25
    .line 26
    .line 27
    return-void
.end method

.method public static synthetic e2(Lcom/auraudio/music/onlinesource/sonyhires/b;)Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->q2:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic f2(Lcom/auraudio/music/onlinesource/sonyhires/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->q2()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private g2(Landroid/view/View;)V
    .locals 6

    .line 1
    const v0, 0x7f0a008a

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/LinearLayout;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->E:Landroid/widget/LinearLayout;

    .line 11
    .line 12
    const v0, 0x7f0a015f

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->k0:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 22
    .line 23
    const v0, 0x7f0a008c

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/widget/LinearLayout;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->V1:Landroid/widget/LinearLayout;

    .line 33
    .line 34
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->V1:Landroid/widget/LinearLayout;

    .line 38
    .line 39
    const v1, 0x7f0a091c

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Landroid/widget/TextView;

    .line 47
    .line 48
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->M:Landroid/widget/TextView;

    .line 49
    .line 50
    const-string v2, "\u6700\u65b0\u4e13\u8f91"

    .line 51
    .line 52
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 53
    .line 54
    .line 55
    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 56
    .line 57
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    const/4 v3, 0x2

    .line 62
    invoke-direct {v0, v2, v3}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 63
    .line 64
    .line 65
    const/4 v2, 0x0

    .line 66
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->setOrientation(I)V

    .line 67
    .line 68
    .line 69
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->k0:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 70
    .line 71
    invoke-virtual {v4, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 72
    .line 73
    .line 74
    new-instance v0, Li6/a;

    .line 75
    .line 76
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    invoke-direct {v0, v4}, Li6/a;-><init>(Landroid/content/Context;)V

    .line 81
    .line 82
    .line 83
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->q1:Li6/a;

    .line 84
    .line 85
    invoke-virtual {v0, p0}, Li6/a;->setOnRecyclerItemClickListener(Li6/a$d;)V

    .line 86
    .line 87
    .line 88
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->k0:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 89
    .line 90
    iget-object v4, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->q1:Li6/a;

    .line 91
    .line 92
    invoke-virtual {v0, v4}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->k0:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 96
    .line 97
    const/4 v4, 0x1

    .line 98
    invoke-virtual {v0, v4}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->J(Z)V

    .line 99
    .line 100
    .line 101
    const v0, 0x7f0a0091

    .line 102
    .line 103
    .line 104
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Landroid/widget/LinearLayout;

    .line 109
    .line 110
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->H:Landroid/widget/LinearLayout;

    .line 111
    .line 112
    const v0, 0x7f0a0160

    .line 113
    .line 114
    .line 115
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 120
    .line 121
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->b1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 122
    .line 123
    const v0, 0x7f0a008e

    .line 124
    .line 125
    .line 126
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    check-cast v0, Landroid/widget/LinearLayout;

    .line 131
    .line 132
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->b2:Landroid/widget/LinearLayout;

    .line 133
    .line 134
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 135
    .line 136
    .line 137
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->b2:Landroid/widget/LinearLayout;

    .line 138
    .line 139
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    check-cast v0, Landroid/widget/TextView;

    .line 144
    .line 145
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->O:Landroid/widget/TextView;

    .line 146
    .line 147
    const-string v5, "\u4e13\u8f91\u7cbe\u9009"

    .line 148
    .line 149
    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 150
    .line 151
    .line 152
    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 153
    .line 154
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    invoke-direct {v0, v5, v3}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->setOrientation(I)V

    .line 162
    .line 163
    .line 164
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->b1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 165
    .line 166
    invoke-virtual {v3, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 167
    .line 168
    .line 169
    new-instance v0, Li6/a;

    .line 170
    .line 171
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    invoke-direct {v0, v3}, Li6/a;-><init>(Landroid/content/Context;)V

    .line 176
    .line 177
    .line 178
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->x1:Li6/a;

    .line 179
    .line 180
    invoke-virtual {v0, p0}, Li6/a;->setOnRecyclerItemClickListener(Li6/a$d;)V

    .line 181
    .line 182
    .line 183
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->b1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 184
    .line 185
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->x1:Li6/a;

    .line 186
    .line 187
    invoke-virtual {v0, v3}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 188
    .line 189
    .line 190
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->b1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 191
    .line 192
    invoke-virtual {v0, v4}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->J(Z)V

    .line 193
    .line 194
    .line 195
    const v0, 0x7f0a08ba

    .line 196
    .line 197
    .line 198
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    check-cast v0, Landroid/widget/LinearLayout;

    .line 203
    .line 204
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->D:Landroid/widget/LinearLayout;

    .line 205
    .line 206
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 207
    .line 208
    .line 209
    move-result-object v0

    .line 210
    check-cast v0, Landroid/widget/TextView;

    .line 211
    .line 212
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->Y:Landroid/widget/TextView;

    .line 213
    .line 214
    const-string v3, "\u5355\u66f2\u7cbe\u9009"

    .line 215
    .line 216
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 217
    .line 218
    .line 219
    const v0, 0x7f0a0167

    .line 220
    .line 221
    .line 222
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 223
    .line 224
    .line 225
    move-result-object v0

    .line 226
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 227
    .line 228
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->h1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 229
    .line 230
    const v0, 0x7f0a08b7

    .line 231
    .line 232
    .line 233
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    check-cast v0, Landroid/widget/LinearLayout;

    .line 238
    .line 239
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->g2:Landroid/widget/LinearLayout;

    .line 240
    .line 241
    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 242
    .line 243
    .line 244
    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 245
    .line 246
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 247
    .line 248
    .line 249
    move-result-object v3

    .line 250
    const/4 v5, 0x3

    .line 251
    invoke-direct {v0, v3, v5}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->setOrientation(I)V

    .line 255
    .line 256
    .line 257
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->h1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 258
    .line 259
    invoke-virtual {v3, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 260
    .line 261
    .line 262
    new-instance v0, Li6/d;

    .line 263
    .line 264
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 265
    .line 266
    .line 267
    move-result-object v3

    .line 268
    invoke-direct {v0, v3}, Li6/d;-><init>(Landroid/content/Context;)V

    .line 269
    .line 270
    .line 271
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->I1:Li6/d;

    .line 272
    .line 273
    invoke-virtual {v0, p0}, Li6/d;->setTrackItemClickListener(Li6/d$c;)V

    .line 274
    .line 275
    .line 276
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->h1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 277
    .line 278
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->I1:Li6/d;

    .line 279
    .line 280
    invoke-virtual {v0, v3}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 281
    .line 282
    .line 283
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->h1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 284
    .line 285
    invoke-virtual {v0, v4}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->J(Z)V

    .line 286
    .line 287
    .line 288
    const v0, 0x7f0a08b3

    .line 289
    .line 290
    .line 291
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    check-cast v0, Landroid/widget/LinearLayout;

    .line 296
    .line 297
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->C:Landroid/widget/LinearLayout;

    .line 298
    .line 299
    const v0, 0x7f0a0166

    .line 300
    .line 301
    .line 302
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 307
    .line 308
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->k1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 309
    .line 310
    const v0, 0x7f0a08b5

    .line 311
    .line 312
    .line 313
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 314
    .line 315
    .line 316
    move-result-object p1

    .line 317
    check-cast p1, Landroid/widget/LinearLayout;

    .line 318
    .line 319
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->h2:Landroid/widget/LinearLayout;

    .line 320
    .line 321
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 322
    .line 323
    .line 324
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->h2:Landroid/widget/LinearLayout;

    .line 325
    .line 326
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 327
    .line 328
    .line 329
    move-result-object p1

    .line 330
    check-cast p1, Landroid/widget/TextView;

    .line 331
    .line 332
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->Z:Landroid/widget/TextView;

    .line 333
    .line 334
    new-instance p1, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 335
    .line 336
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    invoke-direct {p1, v0, v5}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {p1, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->setOrientation(I)V

    .line 344
    .line 345
    .line 346
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->k1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 347
    .line 348
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 349
    .line 350
    .line 351
    new-instance p1, Li6/d;

    .line 352
    .line 353
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    invoke-direct {p1, v0}, Li6/d;-><init>(Landroid/content/Context;)V

    .line 358
    .line 359
    .line 360
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->T1:Li6/d;

    .line 361
    .line 362
    invoke-virtual {p1, p0}, Li6/d;->setTrackItemClickListener(Li6/d$c;)V

    .line 363
    .line 364
    .line 365
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->k1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 366
    .line 367
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->T1:Li6/d;

    .line 368
    .line 369
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 370
    .line 371
    .line 372
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->k1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 373
    .line 374
    invoke-virtual {p1, v4}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->J(Z)V

    .line 375
    .line 376
    .line 377
    return-void
.end method

.method public static getHiByLinkButtonState(Landroid/content/Context;)Z
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    const-string v2, "HIBYLINK_OPEN_STATE"

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-virtual {v1, v2, p0, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const-string v4, "HL_SERVER_START"

    .line 21
    .line 22
    invoke-virtual {v2, v4, p0, v3}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-nez v1, :cond_2

    .line 27
    .line 28
    if-eqz p0, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v0, 0x0

    .line 32
    :cond_2
    :goto_0
    return v0
.end method

.method private h2(Landroid/view/View;)V
    .locals 4

    .line 1
    const v0, 0x7f0a08a8

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/youth/banner/Banner;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->b:Lcom/youth/banner/Banner;

    .line 11
    .line 12
    const v0, 0x7f0a07e5

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/LinearLayout;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->s:Landroid/widget/LinearLayout;

    .line 22
    .line 23
    const v0, 0x7f0a0140

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/widget/LinearLayout;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->t:Landroid/widget/LinearLayout;

    .line 33
    .line 34
    const v0, 0x7f0a06db

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Landroid/widget/LinearLayout;

    .line 42
    .line 43
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->u:Landroid/widget/LinearLayout;

    .line 44
    .line 45
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->b:Lcom/youth/banner/Banner;

    .line 46
    .line 47
    new-instance v1, Lcom/auraudio/music/onlinesource/sonyhires/b$g;

    .line 48
    .line 49
    invoke-direct {v1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/b$g;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/b;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v1}, Lcom/youth/banner/Banner;->y(Lw9/b;)Lcom/youth/banner/Banner;

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->b:Lcom/youth/banner/Banner;

    .line 56
    .line 57
    const/4 v1, 0x1

    .line 58
    invoke-virtual {v0, v1}, Lcom/youth/banner/Banner;->q(Z)Lcom/youth/banner/Banner;

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->b:Lcom/youth/banner/Banner;

    .line 62
    .line 63
    const/16 v2, 0xdac

    .line 64
    .line 65
    invoke-virtual {v0, v2}, Lcom/youth/banner/Banner;->x(I)Lcom/youth/banner/Banner;

    .line 66
    .line 67
    .line 68
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/b$i;

    .line 69
    .line 70
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/b$i;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/b;)V

    .line 71
    .line 72
    .line 73
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->s:Landroid/widget/LinearLayout;

    .line 74
    .line 75
    invoke-virtual {v2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 76
    .line 77
    .line 78
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->t:Landroid/widget/LinearLayout;

    .line 79
    .line 80
    invoke-virtual {v2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 81
    .line 82
    .line 83
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->u:Landroid/widget/LinearLayout;

    .line 84
    .line 85
    invoke-virtual {v2, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 86
    .line 87
    .line 88
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->b:Lcom/youth/banner/Banner;

    .line 89
    .line 90
    new-instance v3, Lcom/auraudio/music/onlinesource/sonyhires/b$c;

    .line 91
    .line 92
    invoke-direct {v3, p0}, Lcom/auraudio/music/onlinesource/sonyhires/b$c;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/b;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v2, v3}, Lcom/youth/banner/Banner;->D(Lv9/b;)Lcom/youth/banner/Banner;

    .line 96
    .line 97
    .line 98
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->b:Lcom/youth/banner/Banner;

    .line 99
    .line 100
    new-instance v3, Lcom/auraudio/music/onlinesource/sonyhires/b$d;

    .line 101
    .line 102
    invoke-direct {v3, p0}, Lcom/auraudio/music/onlinesource/sonyhires/b$d;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/b;)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v2, v3}, Lcom/youth/banner/Banner;->setOnPageChangeListener(Landroidx/viewpager/widget/ViewPager$j;)V

    .line 106
    .line 107
    .line 108
    const v2, 0x7f0a0163

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    check-cast v2, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 116
    .line 117
    iput-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 118
    .line 119
    new-instance v2, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 120
    .line 121
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    invoke-direct {v2, v3}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 126
    .line 127
    .line 128
    const/4 v3, 0x0

    .line 129
    invoke-virtual {v2, v3}, Landroidx/recyclerview/widget/LinearLayoutManager;->setOrientation(I)V

    .line 130
    .line 131
    .line 132
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 133
    .line 134
    invoke-virtual {v3, v2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 135
    .line 136
    .line 137
    new-instance v2, Li6/e;

    .line 138
    .line 139
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 140
    .line 141
    .line 142
    move-result-object v3

    .line 143
    invoke-direct {v2, v3}, Li6/e;-><init>(Landroid/content/Context;)V

    .line 144
    .line 145
    .line 146
    iput-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->C1:Li6/e;

    .line 147
    .line 148
    invoke-virtual {v2, p0}, Li6/e;->setOnRecyclerMiddleBannerClickListener(Li6/e$d;)V

    .line 149
    .line 150
    .line 151
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 152
    .line 153
    iget-object v3, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->C1:Li6/e;

    .line 154
    .line 155
    invoke-virtual {v2, v3}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 156
    .line 157
    .line 158
    iget-object v2, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 159
    .line 160
    invoke-virtual {v2, v1}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->J(Z)V

    .line 161
    .line 162
    .line 163
    const v1, 0x7f0a077f

    .line 164
    .line 165
    .line 166
    invoke-virtual {p1, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    check-cast p1, Landroid/widget/RelativeLayout;

    .line 171
    .line 172
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->o:Landroid/widget/RelativeLayout;

    .line 173
    .line 174
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 175
    .line 176
    .line 177
    return-void
.end method

.method private initView(Landroid/view/View;)V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ClickableViewAccessibility"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->j2(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->h2(Landroid/view/View;)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->g2(Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->i2(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    const v0, 0x7f0a0738

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Landroidx/core/widget/NestedScrollView;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->e:Landroidx/core/widget/NestedScrollView;

    .line 23
    .line 24
    const v0, 0x7f0a03b9

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Landroid/widget/LinearLayout;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p:Landroid/widget/LinearLayout;

    .line 34
    .line 35
    const v0, 0x7f0a0624

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 43
    .line 44
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->i:Landroid/widget/RelativeLayout;

    .line 45
    .line 46
    const v0, 0x7f0a05ed

    .line 47
    .line 48
    .line 49
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Landroid/widget/ProgressBar;

    .line 54
    .line 55
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->j:Landroid/widget/ProgressBar;

    .line 56
    .line 57
    const v0, 0x7f0a0625

    .line 58
    .line 59
    .line 60
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Landroid/widget/TextView;

    .line 65
    .line 66
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->k:Landroid/widget/TextView;

    .line 67
    .line 68
    const v0, 0x7f0a0601

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Landroid/widget/TextView;

    .line 76
    .line 77
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->l:Landroid/widget/TextView;

    .line 78
    .line 79
    const v0, 0x7f0a0626

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    check-cast v0, Landroid/widget/TextView;

    .line 87
    .line 88
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->m:Landroid/widget/TextView;

    .line 89
    .line 90
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->m:Landroid/widget/TextView;

    .line 95
    .line 96
    const v2, 0x7f08048a

    .line 97
    .line 98
    .line 99
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/skinloader/a;->W(Landroid/view/View;I)V

    .line 100
    .line 101
    .line 102
    const v0, 0x7f0a0628

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    check-cast v0, Landroid/widget/RelativeLayout;

    .line 110
    .line 111
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->n:Landroid/widget/RelativeLayout;

    .line 112
    .line 113
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->j:Landroid/widget/ProgressBar;

    .line 118
    .line 119
    invoke-virtual {v0, v1}, Lcom/auraudio/music/skinloader/a;->j0(Landroid/widget/ProgressBar;)V

    .line 120
    .line 121
    .line 122
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->n:Landroid/widget/RelativeLayout;

    .line 123
    .line 124
    const/4 v1, 0x0

    .line 125
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 126
    .line 127
    .line 128
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->i:Landroid/widget/RelativeLayout;

    .line 129
    .line 130
    const/16 v1, 0x8

    .line 131
    .line 132
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 133
    .line 134
    .line 135
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->j:Landroid/widget/ProgressBar;

    .line 136
    .line 137
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 138
    .line 139
    .line 140
    const v0, 0x7f0a08b9

    .line 141
    .line 142
    .line 143
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 144
    .line 145
    .line 146
    move-result-object v0

    .line 147
    check-cast v0, Landroid/widget/LinearLayout;

    .line 148
    .line 149
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->r:Landroid/widget/LinearLayout;

    .line 150
    .line 151
    const v0, 0x7f0a049a

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->q:Landroid/view/View;

    .line 159
    .line 160
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->k2()Z

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->h:Z

    .line 165
    .line 166
    new-instance v0, Ljava/lang/Thread;

    .line 167
    .line 168
    new-instance v1, Lh6/q;

    .line 169
    .line 170
    invoke-direct {v1, p0}, Lh6/q;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/b;)V

    .line 171
    .line 172
    .line 173
    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    .line 177
    .line 178
    .line 179
    const v0, 0x7f0a0826

    .line 180
    .line 181
    .line 182
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    check-cast p1, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 187
    .line 188
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->q2:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 189
    .line 190
    new-instance v0, Lh6/r;

    .line 191
    .line 192
    invoke-direct {v0, p0}, Lh6/r;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/b;)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p1, v0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$j;)V

    .line 196
    .line 197
    .line 198
    return-void
.end method

.method private k2()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getInstance()Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/L0;->mActivity:Landroid/app/Activity;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const-string v3, "close_recommend"

    .line 9
    .line 10
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/smartplayer/utils/ShareprefenceTool;->getBooleanShareprefence(Ljava/lang/String;Landroid/content/Context;Z)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    return v0
.end method

.method private l2()Z
    .locals 4

    .line 1
    invoke-static {}, Lcom/hiby/music/smartlink/server/JNIManager;->getInstance()Lcom/hiby/music/smartlink/server/JNIManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/hiby/music/smartlink/server/JNIManager;->haveClien()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x8

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-nez v0, :cond_5

    .line 13
    .line 14
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->isHibyLink()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_5

    .line 23
    .line 24
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->getHiByLinkButtonState(Landroid/content/Context;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_0

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->i:Landroid/widget/RelativeLayout;

    .line 36
    .line 37
    if-nez v0, :cond_1

    .line 38
    .line 39
    return v2

    .line 40
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-nez v0, :cond_2

    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->d:Ljava/util/List;

    .line 51
    .line 52
    if-nez v0, :cond_2

    .line 53
    .line 54
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->q2()V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_2
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->i:Landroid/widget/RelativeLayout;

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 61
    .line 62
    .line 63
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p:Landroid/widget/LinearLayout;

    .line 64
    .line 65
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->d:Ljava/util/List;

    .line 69
    .line 70
    if-nez v0, :cond_3

    .line 71
    .line 72
    sget v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->ONLY_LOCAL:I

    .line 73
    .line 74
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->h3:I

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_3
    iget-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->g:Z

    .line 78
    .line 79
    if-nez v0, :cond_4

    .line 80
    .line 81
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/Util;->getOnlineMusicSource(Landroid/content/Context;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    sget-object v1, Lcom/auraudio/music/smartplayer/utils/Util;->SONY_SOURCE:Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_4

    .line 96
    .line 97
    sget v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->ONLY_NETWORK:I

    .line 98
    .line 99
    iput v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->h3:I

    .line 100
    .line 101
    :cond_4
    :goto_0
    return v2

    .line 102
    :cond_5
    :goto_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->i:Landroid/widget/RelativeLayout;

    .line 103
    .line 104
    const/4 v3, 0x1

    .line 105
    if-nez v0, :cond_6

    .line 106
    .line 107
    return v3

    .line 108
    :cond_6
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 109
    .line 110
    .line 111
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->k:Landroid/widget/TextView;

    .line 112
    .line 113
    const v2, 0x7f13030e

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(I)V

    .line 117
    .line 118
    .line 119
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p:Landroid/widget/LinearLayout;

    .line 120
    .line 121
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 122
    .line 123
    .line 124
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->l:Landroid/widget/TextView;

    .line 125
    .line 126
    const/4 v1, 0x4

    .line 127
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 128
    .line 129
    .line 130
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->m:Landroid/widget/TextView;

    .line 131
    .line 132
    if-eqz v0, :cond_7

    .line 133
    .line 134
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 135
    .line 136
    .line 137
    :cond_7
    return v3
.end method

.method private synthetic m2()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->q3:Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$OnDownloadCompletedListener;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->setOnDownloadCompletedListener(Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$OnDownloadCompletedListener;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic o2(Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/smartplayer/online/sony/downfilesutils/downfiles/DownInfo;->getSavePath()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/auraudio/music/tools/AudioOptionTool;->addSongListToDBInBackground(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private q2()V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->isAdded()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const-string v0, "not attached to a context."

    .line 8
    .line 9
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->e(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p:Landroid/widget/LinearLayout;

    .line 14
    .line 15
    const/16 v1, 0x8

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->i:Landroid/widget/RelativeLayout;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->j:Landroid/widget/ProgressBar;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->k:Landroid/widget/TextView;

    .line 32
    .line 33
    const v1, 0x7f130452

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->l:Landroid/widget/TextView;

    .line 44
    .line 45
    const v1, 0x7f130453

    .line 46
    .line 47
    .line 48
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->l:Landroid/widget/TextView;

    .line 56
    .line 57
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 58
    .line 59
    .line 60
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->m:Landroid/widget/TextView;

    .line 61
    .line 62
    const v1, 0x7f130165

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 70
    .line 71
    .line 72
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->m:Landroid/widget/TextView;

    .line 73
    .line 74
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 75
    .line 76
    .line 77
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->m:Landroid/widget/TextView;

    .line 78
    .line 79
    new-instance v1, Lh6/t;

    .line 80
    .line 81
    invoke-direct {v1, p0}, Lh6/t;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/b;)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 85
    .line 86
    .line 87
    return-void
.end method

.method private r2()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p:Landroid/widget/LinearLayout;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->i:Landroid/widget/RelativeLayout;

    .line 8
    .line 9
    const/16 v1, 0x8

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method private t2(I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_3

    .line 6
    .line 7
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_3

    .line 16
    .line 17
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->l2()Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    iget-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->c:Z

    .line 36
    .line 37
    if-nez v0, :cond_2

    .line 38
    .line 39
    return-void

    .line 40
    :cond_2
    invoke-virtual {p0}, Lcom/auraudio/music/ui/fragment/L0;->showLoaddingDialog()V

    .line 41
    .line 42
    .line 43
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->q2:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 44
    .line 45
    const/4 v1, 0x1

    .line 46
    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 47
    .line 48
    .line 49
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    sget-object v1, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->SONYHIRES:Ljava/lang/String;

    .line 54
    .line 55
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/b$b;

    .line 56
    .line 57
    invoke-direct {v2, p0}, Lcom/auraudio/music/onlinesource/sonyhires/b$b;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/b;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v0, p1, v1, v2}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->requestChannelList(ILjava/lang/String;Lcom/auraudio/music/smartplayer/online/sony/SonyManager$RequestListListener;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_3
    :goto_0
    new-instance p1, Ljava/lang/Exception;

    .line 65
    .line 66
    const-string v0, "getActivity() == null"

    .line 67
    .line 68
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 72
    .line 73
    .line 74
    return-void
.end method

.method private u2(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-class v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getId()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string v2, "id"

    .line 17
    .line 18
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    const-string v1, "icon"

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method private updateUI()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->q2()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->r2()V

    .line 16
    .line 17
    .line 18
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->l2()Z

    .line 19
    .line 20
    .line 21
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->k2()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    iput-boolean v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->h:Z

    .line 26
    .line 27
    return-void
.end method

.method private x2(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const p2, 0x7f130158

    .line 16
    .line 17
    .line 18
    invoke-static {p1, p2}, LG4/c;->a(Landroid/content/Context;I)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-class v2, Lcom/auraudio/music/Activity/Activity3/SonyWebExploreActivity;

    .line 29
    .line 30
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 31
    .line 32
    .line 33
    const-string v1, "url"

    .line 34
    .line 35
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 36
    .line 37
    .line 38
    const-string p1, "name"

    .line 39
    .line 40
    invoke-virtual {v0, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 44
    .line 45
    .line 46
    return-void
.end method

.method public static synthetic y1(Lcom/auraudio/music/onlinesource/sonyhires/b;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->n2()V

    return-void
.end method

.method private y2(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-class v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getId()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string v2, "id"

    .line 17
    .line 18
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    const-string v1, "icon"

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public static synthetic z1(Lcom/auraudio/music/onlinesource/sonyhires/b;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->p2(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public final A2()V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-class v2, Lcom/auraudio/music/Activity/Activity3/SearchHistoryActivity;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    const-string v1, "extra_search_type"

    .line 13
    .line 14
    const/4 v2, 0x4

    .line 15
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final B2()V
    .locals 4

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-class v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyPlayListCategoryActivity;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/tools/StatisticTool;->getInStance()Lcom/auraudio/music/tools/StatisticTool;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x2

    .line 20
    const/4 v2, 0x1

    .line 21
    const-string v3, "playlistcategory"

    .line 22
    .line 23
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/tools/StatisticTool;->recordOnlineVisitStatistics(Ljava/lang/String;II)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final C2(Landroid/widget/LinearLayout;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;Ljava/util/List;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/LinearLayout;",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const v1, 0x7f0d0290

    .line 10
    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const v1, 0x7f0a019a

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Landroid/widget/LinearLayout;

    .line 25
    .line 26
    new-instance v3, Lcom/auraudio/music/onlinesource/sonyhires/b$h;

    .line 27
    .line 28
    invoke-direct {v3, p0, p3}, Lcom/auraudio/music/onlinesource/sonyhires/b$h;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/b;Ljava/util/List;)V

    .line 29
    .line 30
    .line 31
    const/4 v4, 0x0

    .line 32
    move-object v5, v2

    .line 33
    :goto_0
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 34
    .line 35
    .line 36
    move-result v6

    .line 37
    if-ge v4, v6, :cond_2

    .line 38
    .line 39
    invoke-interface {p3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    check-cast v6, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    .line 44
    .line 45
    rem-int/lit8 v7, v4, 0x2

    .line 46
    .line 47
    if-nez v7, :cond_0

    .line 48
    .line 49
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    invoke-static {v5}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 54
    .line 55
    .line 56
    move-result-object v5

    .line 57
    const v7, 0x7f0d02b0

    .line 58
    .line 59
    .line 60
    invoke-virtual {v5, v7, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    const v7, 0x7f0a019d

    .line 65
    .line 66
    .line 67
    invoke-virtual {v5, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 68
    .line 69
    .line 70
    move-result-object v7

    .line 71
    check-cast v7, Landroid/widget/LinearLayout;

    .line 72
    .line 73
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 74
    .line 75
    .line 76
    move-result-object v8

    .line 77
    invoke-virtual {v7, v8}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v7, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 81
    .line 82
    .line 83
    const v7, 0x7f0a019e

    .line 84
    .line 85
    .line 86
    invoke-virtual {v5, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 87
    .line 88
    .line 89
    move-result-object v7

    .line 90
    check-cast v7, Landroid/widget/ImageView;

    .line 91
    .line 92
    const v8, 0x7f0a019f

    .line 93
    .line 94
    .line 95
    invoke-virtual {v5, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 96
    .line 97
    .line 98
    move-result-object v8

    .line 99
    check-cast v8, Landroid/widget/TextView;

    .line 100
    .line 101
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getName()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v9

    .line 105
    invoke-virtual {v8, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v6

    .line 112
    invoke-direct {p0, v6, v7}, Lcom/auraudio/music/onlinesource/sonyhires/b;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 113
    .line 114
    .line 115
    invoke-interface {p3}, Ljava/util/List;->size()I

    .line 116
    .line 117
    .line 118
    move-result v6

    .line 119
    add-int/lit8 v6, v6, -0x1

    .line 120
    .line 121
    if-ne v4, v6, :cond_1

    .line 122
    .line 123
    invoke-virtual {v1, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 124
    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_0
    const v7, 0x7f0a01a0

    .line 128
    .line 129
    .line 130
    invoke-virtual {v5, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 131
    .line 132
    .line 133
    move-result-object v7

    .line 134
    check-cast v7, Landroid/widget/LinearLayout;

    .line 135
    .line 136
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 137
    .line 138
    .line 139
    move-result-object v8

    .line 140
    invoke-virtual {v7, v8}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v7, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 144
    .line 145
    .line 146
    const v7, 0x7f0a01a1

    .line 147
    .line 148
    .line 149
    invoke-virtual {v5, v7}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 150
    .line 151
    .line 152
    move-result-object v7

    .line 153
    check-cast v7, Landroid/widget/ImageView;

    .line 154
    .line 155
    const v8, 0x7f0a01a2

    .line 156
    .line 157
    .line 158
    invoke-virtual {v5, v8}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 159
    .line 160
    .line 161
    move-result-object v8

    .line 162
    check-cast v8, Landroid/widget/TextView;

    .line 163
    .line 164
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getName()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object v9

    .line 168
    invoke-virtual {v8, v9}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v6}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getIcon()Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    invoke-direct {p0, v6, v7}, Lcom/auraudio/music/onlinesource/sonyhires/b;->downLoadImage(Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v1, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 179
    .line 180
    .line 181
    :cond_1
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 182
    .line 183
    goto/16 :goto_0

    .line 184
    .line 185
    :cond_2
    const p3, 0x7f0a0161

    .line 186
    .line 187
    .line 188
    invoke-virtual {v0, p3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 189
    .line 190
    .line 191
    move-result-object p3

    .line 192
    check-cast p3, Landroid/widget/TextView;

    .line 193
    .line 194
    invoke-virtual {p2}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getName()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object p2

    .line 198
    invoke-virtual {p3, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 202
    .line 203
    .line 204
    return-void
.end method

.method public E0(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const v0, 0x7f130158

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-static {}, Lcom/auraudio/music/onlinesource/sonyhires/c;->z()Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    new-instance v2, Lcom/auraudio/music/onlinesource/sonyhires/b$e;

    .line 31
    .line 32
    invoke-direct {v2, p0}, Lcom/auraudio/music/onlinesource/sonyhires/b$e;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/b;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, v1, p1, v2}, Lcom/auraudio/music/onlinesource/sonyhires/c;->L(Landroid/app/Activity;Ljava/lang/String;Lcom/auraudio/music/smartplayer/user/Callback;)V

    .line 36
    .line 37
    .line 38
    return-void
.end method

.method public final E2(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->C1:Li6/e;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelBean;->getChannelResourceList()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {v0, p1}, Li6/e;->f(Ljava/util/List;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final G2()V
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->getHibyUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "\u7545\u4eab\u9ad8\u89e3\u6790Hi-Res\u97f3\u4e50"

    .line 6
    .line 7
    const-string v2, "\u672a\u767b\u5f55"

    .line 8
    .line 9
    const-string v3, "\u767b\u5f55"

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    if-eqz v0, :cond_5

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->isBindSonyHires()Z

    .line 15
    .line 16
    .line 17
    move-result v5

    .line 18
    if-eqz v5, :cond_4

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->getSonyUserVipData()Lcom/auraudio/music/online/sony/SonyUserVipData;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_3

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/auraudio/music/online/sony/SonyUserVipData;->getPhoneTailNo()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-nez v1, :cond_0

    .line 35
    .line 36
    new-instance v1, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 39
    .line 40
    .line 41
    const-string v2, "1******"

    .line 42
    .line 43
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/auraudio/music/online/sony/SonyUserVipData;->getPhoneTailNo()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    :goto_0
    move-object v2, v1

    .line 58
    goto :goto_1

    .line 59
    :cond_0
    const-string v1, "\u672a\u77e5"

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :goto_1
    invoke-virtual {v0}, Lcom/auraudio/music/online/sony/SonyUserVipData;->getEndDate()Lcom/auraudio/music/online/sony/SonyUserEndDate;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    if-eqz v1, :cond_1

    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/auraudio/music/online/sony/SonyUserVipData;->getRemainingDays()I

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-lez v3, :cond_1

    .line 73
    .line 74
    new-instance v3, Ljava/lang/StringBuilder;

    .line 75
    .line 76
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 77
    .line 78
    .line 79
    const-string v5, "\u81f3\uff1a"

    .line 80
    .line 81
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1}, Lcom/auraudio/music/online/sony/SonyUserEndDate;->getYear()I

    .line 85
    .line 86
    .line 87
    move-result v5

    .line 88
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    const-string v5, "-"

    .line 92
    .line 93
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v1}, Lcom/auraudio/music/online/sony/SonyUserEndDate;->getMonth()I

    .line 97
    .line 98
    .line 99
    move-result v6

    .line 100
    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v1}, Lcom/auraudio/music/online/sony/SonyUserEndDate;->getDay()I

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v1

    .line 117
    invoke-virtual {v0}, Lcom/auraudio/music/online/sony/SonyUserVipData;->getGradeName()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    const-string v5, "\u7d22\u5c3c\u7cbe\u9009"

    .line 122
    .line 123
    const-string v6, ""

    .line 124
    .line 125
    invoke-virtual {v3, v5, v6}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v3

    .line 129
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 130
    .line 131
    .line 132
    move-result-object v5

    .line 133
    invoke-static {v5}, LI2/l;->M(Landroidx/fragment/app/FragmentActivity;)LI2/q;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    invoke-virtual {v0}, Lcom/auraudio/music/online/sony/SonyUserVipData;->getGradeIcon()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    invoke-virtual {v5, v0}, LI2/q;->v(Ljava/lang/String;)LI2/g;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    invoke-virtual {v0}, LI2/g;->K0()LI2/c;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->y2:Landroid/widget/ImageView;

    .line 150
    .line 151
    invoke-virtual {v0, v5}, LI2/b;->E(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/m;

    .line 152
    .line 153
    .line 154
    const/4 v0, 0x1

    .line 155
    goto :goto_4

    .line 156
    :cond_1
    if-eqz v1, :cond_2

    .line 157
    .line 158
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    const v1, 0x7f13063e

    .line 167
    .line 168
    .line 169
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    :goto_2
    move-object v1, v0

    .line 174
    goto :goto_3

    .line 175
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 180
    .line 181
    .line 182
    move-result-object v0

    .line 183
    const v1, 0x7f130478

    .line 184
    .line 185
    .line 186
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    goto :goto_2

    .line 191
    :goto_3
    const-string v3, "\u5f00\u901a\u4f1a\u5458"

    .line 192
    .line 193
    :cond_3
    const/4 v0, 0x0

    .line 194
    :goto_4
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyManager;

    .line 195
    .line 196
    .line 197
    move-result-object v5

    .line 198
    invoke-virtual {v5}, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->updatePaidMusic()V

    .line 199
    .line 200
    .line 201
    goto :goto_5

    .line 202
    :cond_4
    const-string v3, "\u7ed1\u5b9a"

    .line 203
    .line 204
    const-string v2, "\u672a\u7ed1\u5b9a\u7d22\u5c3c\u4f1a\u5458"

    .line 205
    .line 206
    :cond_5
    const/4 v0, 0x0

    .line 207
    :goto_5
    iget-object v5, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->I2:Landroid/widget/TextView;

    .line 208
    .line 209
    invoke-virtual {v5, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 210
    .line 211
    .line 212
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->x2:Landroid/widget/TextView;

    .line 213
    .line 214
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 215
    .line 216
    .line 217
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->C2:Landroid/widget/TextView;

    .line 218
    .line 219
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 220
    .line 221
    .line 222
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->y2:Landroid/widget/ImageView;

    .line 223
    .line 224
    if-eqz v0, :cond_6

    .line 225
    .line 226
    goto :goto_6

    .line 227
    :cond_6
    const/16 v4, 0x8

    .line 228
    .line 229
    :goto_6
    invoke-virtual {v1, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 230
    .line 231
    .line 232
    return-void
.end method

.method public d0(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const v0, 0x7f130158

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkExtraClick()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getResourceType()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const-string v1, "link"

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getResourceUrl()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-direct {p0, v0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->x2(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_2
    const-string v0, "album"

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getResourceType()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->u2(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    const-string v0, "playlist"

    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getResourceType()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->y2(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_4
    const-string v0, "area"

    .line 86
    .line 87
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getResourceType()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_5

    .line 96
    .line 97
    invoke-virtual {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->w2(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V

    .line 98
    .line 99
    .line 100
    :cond_5
    :goto_0
    return-void
.end method

.method public d1(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const v0, 0x7f130158

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-class v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForPlaylistActivity;

    .line 29
    .line 30
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 31
    .line 32
    .line 33
    const-string v1, "id"

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getId()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public f1(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const v0, 0x7f130158

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    new-instance v0, Landroid/content/Intent;

    .line 23
    .line 24
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const-class v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyTrackListForAlbumActivity;

    .line 29
    .line 30
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 31
    .line 32
    .line 33
    const-string v1, "id"

    .line 34
    .line 35
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getId()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 43
    .line 44
    .line 45
    return-void
.end method

.method public final getHibyUser()Lcom/auraudio/music/smartplayer/user/HibyUser;
    .locals 1

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->currentActiveUser()Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final i2(Landroid/view/View;)V
    .locals 1

    .line 1
    const v0, 0x7f0a0699

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/LinearLayout;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->z:Landroid/widget/LinearLayout;

    .line 11
    .line 12
    const v0, 0x7f0a0164

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->g1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 22
    .line 23
    const v0, 0x7f0a069a

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    check-cast p1, Landroid/widget/LinearLayout;

    .line 31
    .line 32
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p2:Landroid/widget/LinearLayout;

    .line 33
    .line 34
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 35
    .line 36
    .line 37
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->p2:Landroid/widget/LinearLayout;

    .line 38
    .line 39
    const v0, 0x7f0a091c

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    check-cast p1, Landroid/widget/TextView;

    .line 47
    .line 48
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->Q:Landroid/widget/TextView;

    .line 49
    .line 50
    const-string v0, "\u6b4c\u5355\u7cbe\u9009"

    .line 51
    .line 52
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 53
    .line 54
    .line 55
    new-instance p1, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 56
    .line 57
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-direct {p1, v0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    .line 62
    .line 63
    .line 64
    const/4 v0, 0x0

    .line 65
    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/LinearLayoutManager;->setOrientation(I)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->g1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 69
    .line 70
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$o;)V

    .line 71
    .line 72
    .line 73
    new-instance p1, Li6/c;

    .line 74
    .line 75
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getContext()Landroid/content/Context;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    invoke-direct {p1, v0}, Li6/c;-><init>(Landroid/content/Context;)V

    .line 80
    .line 81
    .line 82
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->y1:Li6/c;

    .line 83
    .line 84
    invoke-virtual {p1, p0}, Li6/c;->setOnRecyclerPlaylistItemClickListener(Li6/c$c;)V

    .line 85
    .line 86
    .line 87
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->g1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 88
    .line 89
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->y1:Li6/c;

    .line 90
    .line 91
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$g;)V

    .line 92
    .line 93
    .line 94
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->g1:Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;

    .line 95
    .line 96
    const/4 v0, 0x1

    .line 97
    invoke-virtual {p1, v0}, Lcom/auraudio/music/ui/widgets/indexable/IndexableRecyclerView;->J(Z)V

    .line 98
    .line 99
    .line 100
    return-void
.end method

.method public final j2(Landroid/view/View;)V
    .locals 1

    .line 1
    const v0, 0x7f0a0802

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Landroid/widget/LinearLayout;

    .line 9
    .line 10
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->I:Landroid/widget/LinearLayout;

    .line 11
    .line 12
    const v0, 0x7f0a0675

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Landroid/widget/TextView;

    .line 20
    .line 21
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->x2:Landroid/widget/TextView;

    .line 22
    .line 23
    const v0, 0x7f0a080d

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Landroid/widget/ImageView;

    .line 31
    .line 32
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->y2:Landroid/widget/ImageView;

    .line 33
    .line 34
    const v0, 0x7f0a080a

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Landroid/widget/TextView;

    .line 42
    .line 43
    iput-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->C2:Landroid/widget/TextView;

    .line 44
    .line 45
    const v0, 0x7f0a0813

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    check-cast p1, Landroid/widget/TextView;

    .line 53
    .line 54
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->I2:Landroid/widget/TextView;

    .line 55
    .line 56
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->C2:Landroid/widget/TextView;

    .line 57
    .line 58
    new-instance v0, Lcom/auraudio/music/onlinesource/sonyhires/b$a;

    .line 59
    .line 60
    invoke-direct {v0, p0}, Lcom/auraudio/music/onlinesource/sonyhires/b$a;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/b;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->f:Lcom/auraudio/music/onlinesource/sonyhires/b$j;

    .line 67
    .line 68
    if-nez p1, :cond_0

    .line 69
    .line 70
    new-instance p1, Lcom/auraudio/music/onlinesource/sonyhires/b$j;

    .line 71
    .line 72
    invoke-direct {p1, p0}, Lcom/auraudio/music/onlinesource/sonyhires/b$j;-><init>(Lcom/auraudio/music/onlinesource/sonyhires/b;)V

    .line 73
    .line 74
    .line 75
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->f:Lcom/auraudio/music/onlinesource/sonyhires/b$j;

    .line 76
    .line 77
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->f:Lcom/auraudio/music/onlinesource/sonyhires/b$j;

    .line 82
    .line 83
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/user/UserManager;->addSonyVipListener(Lcom/auraudio/music/smartplayer/user/UserManager$UpdateVipRefreshListener;)V

    .line 84
    .line 85
    .line 86
    return-void
.end method

.method public lazyFetchData()V
    .locals 1

    .line 1
    invoke-super {p0}, LM6/y;->lazyFetchData()V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->updateUI()V

    .line 5
    .line 6
    .line 7
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->h3:I

    .line 8
    .line 9
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->t2(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final synthetic n2()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->updateUI()V

    .line 2
    .line 3
    .line 4
    sget v0, Lcom/auraudio/music/smartplayer/online/sony/SonyManager;->ONLY_NETWORK:I

    .line 5
    .line 6
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->t2(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/auraudio/music/ui/fragment/L0;->onAttach(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LO5/g;->h(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const v0, 0x7f130158

    .line 16
    .line 17
    .line 18
    invoke-static {p1, v0}, LG4/c;->a(Landroid/content/Context;I)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkExtraClick()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    return-void

    .line 29
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    const-string v1, "playlist"

    .line 34
    .line 35
    const-string v2, "album"

    .line 36
    .line 37
    const-string v3, "track"

    .line 38
    .line 39
    sparse-switch v0, :sswitch_data_0

    .line 40
    .line 41
    .line 42
    const-string v0, ""

    .line 43
    .line 44
    move-object v4, v0

    .line 45
    goto :goto_2

    .line 46
    :sswitch_0
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->Y:Landroid/widget/TextView;

    .line 47
    .line 48
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    :goto_0
    move-object v4, v0

    .line 57
    move-object v0, v3

    .line 58
    goto :goto_2

    .line 59
    :sswitch_1
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->Z:Landroid/widget/TextView;

    .line 60
    .line 61
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    goto :goto_0

    .line 70
    :sswitch_2
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->Q:Landroid/widget/TextView;

    .line 71
    .line 72
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    move-object v4, v0

    .line 81
    move-object v0, v1

    .line 82
    goto :goto_2

    .line 83
    :sswitch_3
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->O:Landroid/widget/TextView;

    .line 84
    .line 85
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    :goto_1
    move-object v4, v0

    .line 94
    move-object v0, v2

    .line 95
    goto :goto_2

    .line 96
    :sswitch_4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->M:Landroid/widget/TextView;

    .line 97
    .line 98
    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    goto :goto_1

    .line 107
    :goto_2
    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    if-eqz v2, :cond_2

    .line 112
    .line 113
    new-instance v1, Landroid/content/Intent;

    .line 114
    .line 115
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    const-class v3, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelAlbumListActivity;

    .line 120
    .line 121
    invoke-direct {v1, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 122
    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_2
    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    if-eqz v2, :cond_3

    .line 130
    .line 131
    new-instance v1, Landroid/content/Intent;

    .line 132
    .line 133
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 134
    .line 135
    .line 136
    move-result-object v2

    .line 137
    const-class v3, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelTrackListActivity;

    .line 138
    .line 139
    invoke-direct {v1, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 140
    .line 141
    .line 142
    goto :goto_3

    .line 143
    :cond_3
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    move-result v1

    .line 147
    if-eqz v1, :cond_4

    .line 148
    .line 149
    new-instance v1, Landroid/content/Intent;

    .line 150
    .line 151
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 152
    .line 153
    .line 154
    move-result-object v2

    .line 155
    const-class v3, Lcom/auraudio/music/onlinesource/sonyhires/SonyChannelPlayListActivity;

    .line 156
    .line 157
    invoke-direct {v1, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 158
    .line 159
    .line 160
    goto :goto_3

    .line 161
    :cond_4
    const/4 v1, 0x0

    .line 162
    :goto_3
    if-eqz v1, :cond_5

    .line 163
    .line 164
    const-string v2, "resourceType"

    .line 165
    .line 166
    invoke-virtual {v1, v2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 167
    .line 168
    .line 169
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    check-cast p1, Ljava/lang/String;

    .line 174
    .line 175
    const-string v2, "channelId"

    .line 176
    .line 177
    invoke-virtual {v1, v2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 178
    .line 179
    .line 180
    const-string p1, "name"

    .line 181
    .line 182
    invoke-virtual {v1, p1, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 183
    .line 184
    .line 185
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 186
    .line 187
    .line 188
    invoke-static {}, Lcom/auraudio/music/tools/StatisticTool;->getInStance()Lcom/auraudio/music/tools/StatisticTool;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    new-instance v1, Ljava/lang/StringBuilder;

    .line 193
    .line 194
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    .line 199
    .line 200
    const-string v0, "_more"

    .line 201
    .line 202
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    const/4 v1, 0x2

    .line 210
    const/4 v2, 0x1

    .line 211
    invoke-virtual {p1, v0, v1, v2}, Lcom/auraudio/music/tools/StatisticTool;->recordOnlineVisitStatistics(Ljava/lang/String;II)V

    .line 212
    .line 213
    .line 214
    :cond_5
    return-void

    .line 215
    :sswitch_data_0
    .sparse-switch
        0x7f0a008c -> :sswitch_4
        0x7f0a008e -> :sswitch_3
        0x7f0a069a -> :sswitch_2
        0x7f0a08b5 -> :sswitch_1
        0x7f0a08b7 -> :sswitch_0
    .end sparse-switch
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/Q;
    .end annotation

    .line 1
    const p3, 0x7f0d02ac

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p1, p3, p2, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iput-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->a:Landroid/view/View;

    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->initView(Landroid/view/View;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->a:Landroid/view/View;

    .line 15
    .line 16
    return-object p1
.end method

.method public onDestroyView()V
    .locals 2

    .line 1
    invoke-super {p0}, LM6/y;->onDestroyView()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->f:Lcom/auraudio/music/onlinesource/sonyhires/b$j;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/smartplayer/user/UserManager;->getInstance()Lcom/auraudio/music/smartplayer/user/UserManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->f:Lcom/auraudio/music/onlinesource/sonyhires/b$j;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/auraudio/music/smartplayer/user/UserManager;->removeSonyVipListener(Lcom/auraudio/music/smartplayer/user/UserManager$UpdateVipRefreshListener;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public onDetach()V
    .locals 0

    .line 1
    invoke-super {p0}, LM6/y;->onDetach()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public onHiddenChanged(Z)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/fragment/app/Fragment;->onHiddenChanged(Z)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_2

    .line 5
    .line 6
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p1}, Landroid/app/Activity;->isFinishing()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-virtual {p1}, Landroid/app/Activity;->isDestroyed()Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->updateUI()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->G2()V

    .line 37
    .line 38
    .line 39
    iget-boolean p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->V2:Z

    .line 40
    .line 41
    if-nez p1, :cond_2

    .line 42
    .line 43
    iget p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->h3:I

    .line 44
    .line 45
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->t2(I)V

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    :goto_0
    new-instance p1, Ljava/lang/Exception;

    .line 50
    .line 51
    const-string v0, "getActivity() == null"

    .line 52
    .line 53
    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 57
    .line 58
    .line 59
    :cond_2
    :goto_1
    return-void
.end method

.method public onResume()V
    .locals 0

    .line 1
    invoke-super {p0}, Lcom/auraudio/music/ui/fragment/L0;->onResume()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->G2()V

    .line 5
    .line 6
    .line 7
    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 0
    .param p1    # Landroid/os/Bundle;
        .annotation build Lf/O;
        .end annotation
    .end param

    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/fragment/app/Fragment;->onStart()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public final synthetic p2(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->updateUI()V

    .line 2
    .line 3
    .line 4
    iget p1, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->h3:I

    .line 5
    .line 6
    invoke-direct {p0, p1}, Lcom/auraudio/music/onlinesource/sonyhires/b;->t2(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public s2()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/onlinesource/sonyhires/b;->h3:I

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/music/onlinesource/sonyhires/b;->t2(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final v2()V
    .locals 4

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-class v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyAlbumCategoryActivity;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/tools/StatisticTool;->getInStance()Lcom/auraudio/music/tools/StatisticTool;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x2

    .line 20
    const/4 v2, 0x1

    .line 21
    const-string v3, "albumcategory"

    .line 22
    .line 23
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/tools/StatisticTool;->recordOnlineVisitStatistics(Ljava/lang/String;II)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final w2(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-class v2, Lcom/auraudio/music/onlinesource/sonyhires/downMall/SonyAreaAlbumListMallActivity;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getId()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    const-string v2, "id"

    .line 17
    .line 18
    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 19
    .line 20
    .line 21
    const-string v1, "name"

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getName()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final z2()V
    .locals 4

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-class v2, Lcom/auraudio/music/onlinesource/sonyhires/SonyRankingCategoryActivity;

    .line 8
    .line 9
    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Landroidx/fragment/app/Fragment;->startActivity(Landroid/content/Intent;)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/tools/StatisticTool;->getInStance()Lcom/auraudio/music/tools/StatisticTool;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x2

    .line 20
    const/4 v2, 0x1

    .line 21
    const-string v3, "ranking"

    .line 22
    .line 23
    invoke-virtual {v0, v3, v1, v2}, Lcom/auraudio/music/tools/StatisticTool;->recordOnlineVisitStatistics(Ljava/lang/String;II)V

    .line 24
    .line 25
    .line 26
    return-void
.end method
