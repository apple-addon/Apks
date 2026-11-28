.class public final Lhc/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/e<",
        "Lcom/apple/android/music/model/VideoPageResponse;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/ArrayList;

.field public final synthetic b:Lcom/apple/android/music/video/VideoDetailFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/video/VideoDetailFragment;Ljava/util/ArrayList;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lhc/a;->b:Lcom/apple/android/music/video/VideoDetailFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lhc/a;->a:Ljava/util/ArrayList;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p1, Lcom/apple/android/music/model/VideoPageResponse;

    .line 2
    .line 3
    iget-object v0, p0, Lhc/a;->b:Lcom/apple/android/music/video/VideoDetailFragment;

    .line 4
    .line 5
    iget-object v1, v0, Lcom/apple/android/music/video/VideoDetailFragment;->a:Ljava/lang/String;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/model/VideoPageResponse;->getPageData()Lcom/apple/android/music/model/VideoPageData;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lcom/apple/android/music/model/PageModule;->getId()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iput-object v1, v0, Lcom/apple/android/music/video/VideoDetailFragment;->a:Ljava/lang/String;

    .line 18
    .line 19
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/model/VideoPageResponse;->getContentItems()Ljava/util/Map;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    iget-object v2, v0, Lcom/apple/android/music/video/VideoDetailFragment;->a:Ljava/lang/String;

    .line 24
    .line 25
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    check-cast v1, Lcom/apple/android/music/model/CollectionItemView;

    .line 30
    .line 31
    iput-object v1, v0, Lcom/apple/android/music/video/VideoDetailFragment;->g:Lcom/apple/android/music/model/CollectionItemView;

    .line 32
    .line 33
    iget-object v2, v0, Lcom/apple/android/music/video/VideoDetailFragment;->c:Ljava/lang/String;

    .line 34
    .line 35
    if-nez v2, :cond_1

    .line 36
    .line 37
    invoke-interface {v1}, Lcom/apple/android/music/model/CollectionItemView;->getTitle()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    iput-object v1, v0, Lcom/apple/android/music/video/VideoDetailFragment;->c:Ljava/lang/String;

    .line 42
    .line 43
    :cond_1
    invoke-virtual {p1}, Lcom/apple/android/music/model/VideoPageResponse;->getPageData()Lcom/apple/android/music/model/VideoPageData;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-virtual {v1}, Lcom/apple/android/music/model/VideoPageData;->getMoreMusicVideosByArtist()Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    iget-object p0, p0, Lhc/a;->a:Ljava/util/ArrayList;

    .line 52
    .line 53
    const v2, 0x7f0603f0

    .line 54
    .line 55
    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    invoke-virtual {p1}, Lcom/apple/android/music/model/VideoPageResponse;->getPageData()Lcom/apple/android/music/model/VideoPageData;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v1}, Lcom/apple/android/music/model/VideoPageData;->getMoreMusicVideosByArtist()Ljava/util/List;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    invoke-virtual {p1}, Lcom/apple/android/music/model/VideoPageResponse;->getContentItems()Ljava/util/Map;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    iget-object v4, v0, Lcom/apple/android/music/video/VideoDetailFragment;->g:Lcom/apple/android/music/model/CollectionItemView;

    .line 71
    .line 72
    invoke-interface {v4}, Lcom/apple/android/music/model/CollectionItemView;->getSubTitle()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v4

    .line 80
    const v5, 0x7f1406f8

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v5, v4}, Landroidx/fragment/app/o;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v4

    .line 87
    invoke-static {v0, v1, v3, v4}, Lcom/apple/android/music/video/VideoDetailFragment;->r1(Lcom/apple/android/music/video/VideoDetailFragment;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;)Lcom/apple/android/music/model/PageModule;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 92
    .line 93
    .line 94
    move-result-object v3

    .line 95
    invoke-virtual {v3, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 96
    .line 97
    .line 98
    move-result v3

    .line 99
    invoke-virtual {v1, v3}, Lcom/apple/android/music/model/PageModule;->setBackgroundColor(I)V

    .line 100
    .line 101
    .line 102
    new-instance v3, Lq8/D8;

    .line 103
    .line 104
    invoke-direct {v3, v1}, Lq8/D8;-><init>(Lcom/apple/android/music/model/PageModule;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    :cond_2
    invoke-virtual {p1}, Lcom/apple/android/music/model/VideoPageResponse;->getPageData()Lcom/apple/android/music/model/VideoPageData;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    invoke-virtual {v1}, Lcom/apple/android/music/model/VideoPageData;->getMoreMusicVideosInGenre()Ljava/util/List;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    if-eqz v1, :cond_3

    .line 119
    .line 120
    invoke-virtual {p1}, Lcom/apple/android/music/model/VideoPageResponse;->getPageData()Lcom/apple/android/music/model/VideoPageData;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-virtual {v1}, Lcom/apple/android/music/model/VideoPageData;->getMoreMusicVideosInGenre()Ljava/util/List;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-virtual {p1}, Lcom/apple/android/music/model/VideoPageResponse;->getContentItems()Ljava/util/Map;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    const v3, 0x7f140629

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0, v3}, Landroidx/fragment/app/o;->getString(I)Ljava/lang/String;

    .line 136
    .line 137
    .line 138
    move-result-object v3

    .line 139
    invoke-static {v0, v1, p1, v3}, Lcom/apple/android/music/video/VideoDetailFragment;->r1(Lcom/apple/android/music/video/VideoDetailFragment;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;)Lcom/apple/android/music/model/PageModule;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getResources()Landroid/content/res/Resources;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    invoke-virtual {p1, v1}, Lcom/apple/android/music/model/PageModule;->setBackgroundColor(I)V

    .line 152
    .line 153
    .line 154
    new-instance v1, Lq8/D8;

    .line 155
    .line 156
    invoke-direct {v1, p1}, Lq8/D8;-><init>(Lcom/apple/android/music/model/PageModule;)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    :cond_3
    iget-object p1, v0, Lcom/apple/android/music/video/VideoDetailFragment;->f:Lcom/apple/android/music/model/PageModule;

    .line 163
    .line 164
    invoke-virtual {p1, p0}, Lcom/apple/android/music/model/PageModule;->setChildren(Ljava/util/List;)V

    .line 165
    .line 166
    .line 167
    new-instance p0, LZ6/d;

    .line 168
    .line 169
    iget-object v1, v0, Lcom/apple/android/music/video/VideoDetailFragment;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 170
    .line 171
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 172
    .line 173
    .line 174
    move-result-object v1

    .line 175
    new-instance v2, Lhc/b;

    .line 176
    .line 177
    iget-object v3, v0, Lcom/apple/android/music/video/VideoDetailFragment;->g:Lcom/apple/android/music/model/CollectionItemView;

    .line 178
    .line 179
    invoke-direct {v2, v3, p1}, Lhc/b;-><init>(Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/PageModule;)V

    .line 180
    .line 181
    .line 182
    new-instance p1, Lhc/d;

    .line 183
    .line 184
    invoke-direct {p1}, Lcom/apple/android/music/common/x;-><init>()V

    .line 185
    .line 186
    .line 187
    const/4 v3, 0x0

    .line 188
    invoke-direct {p0, v1, v2, p1, v3}, LZ6/d;-><init>(Landroid/content/Context;LZ6/f;Lcom/apple/android/music/common/x;Lcom/apple/android/music/common/views/l0;)V

    .line 189
    .line 190
    .line 191
    new-instance p1, Lhc/c;

    .line 192
    .line 193
    iget-object v1, v0, Lcom/apple/android/music/video/VideoDetailFragment;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 194
    .line 195
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 196
    .line 197
    .line 198
    move-result-object v1

    .line 199
    invoke-direct {p1, v1, v3}, Lcom/apple/android/music/common/r;-><init>(Landroid/content/Context;LZ6/f;)V

    .line 200
    .line 201
    .line 202
    new-instance v1, Ljava/util/BitSet;

    .line 203
    .line 204
    const/4 v2, 0x2

    .line 205
    invoke-direct {v1, v2}, Ljava/util/BitSet;-><init>(I)V

    .line 206
    .line 207
    .line 208
    iput-object v1, p1, Lhc/c;->T:Ljava/util/BitSet;

    .line 209
    .line 210
    invoke-virtual {p0, p1}, LZ6/d;->z(Lcom/apple/android/music/common/R0;)V

    .line 211
    .line 212
    .line 213
    iget-object p1, v0, Lcom/apple/android/music/video/VideoDetailFragment;->e:Landroidx/recyclerview/widget/RecyclerView;

    .line 214
    .line 215
    invoke-virtual {p1, p0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$f;)V

    .line 216
    .line 217
    .line 218
    iget-object p0, v0, Lcom/apple/android/music/video/VideoDetailFragment;->d:Lcom/apple/android/music/common/views/Loader;

    .line 219
    .line 220
    invoke-virtual {p0}, Lcom/apple/android/music/common/views/Loader;->b()V

    .line 221
    .line 222
    .line 223
    iget-object p0, v0, Lcom/apple/android/music/video/VideoDetailFragment;->b:Ljava/lang/String;

    .line 224
    .line 225
    invoke-virtual {v0, p0}, Lcom/apple/android/music/common/BaseActivityFragment;->onPageContentReady(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    return-void
.end method
