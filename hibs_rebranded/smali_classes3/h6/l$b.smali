.class public Lh6/l$b;
.super Landroid/widget/BaseAdapter;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh6/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh6/l$b$a;
    }
.end annotation


# static fields
.field public static final e:Ljava/lang/String; = "MyListViewAdapter"


# instance fields
.field public a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;",
            ">;"
        }
    .end annotation
.end field

.field public b:Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

.field public c:I

.field public final synthetic d:Lh6/l;


# direct methods
.method public constructor <init>(Lh6/l;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh6/l$b;->d:Lh6/l;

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
    iput-object p1, p0, Lh6/l$b;->a:Ljava/util/List;

    .line 12
    .line 13
    const/4 p1, -0x1

    .line 14
    iput p1, p0, Lh6/l$b;->c:I

    .line 15
    .line 16
    return-void
.end method

.method public static synthetic a(Lh6/l$b;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lh6/l$b;->c(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public b(I)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->getInstance()Lcom/auraudio/music/smartplayer/player/PlayerManager;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/player/PlayerManager;->currentPlayingAudio()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 14
    .line 15
    iput-object v0, p0, Lh6/l$b;->b:Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 16
    .line 17
    :cond_0
    iput p1, p0, Lh6/l$b;->c:I

    .line 18
    .line 19
    return-void
.end method

.method public final c(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lh6/l$b;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lh6/l$b;->a:Ljava/util/List;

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
    iget-object v0, p0, Lh6/l$b;->a:Ljava/util/List;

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
    iget-object v0, p0, Lh6/l$b;->a:Ljava/util/List;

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

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 5

    .line 1
    const/4 p3, 0x0

    .line 2
    if-nez p2, :cond_0

    .line 3
    .line 4
    iget-object p2, p0, Lh6/l$b;->d:Lh6/l;

    .line 5
    .line 6
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 7
    .line 8
    .line 9
    move-result-object p2

    .line 10
    invoke-static {p2}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    const v0, 0x7f0d029b

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2, v0, p3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    new-instance v0, Lh6/l$b$a;

    .line 22
    .line 23
    invoke-direct {v0, p0}, Lh6/l$b$a;-><init>(Lh6/l$b;)V

    .line 24
    .line 25
    .line 26
    const v1, 0x7f0a04b4

    .line 27
    .line 28
    .line 29
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    check-cast v1, Landroid/widget/ImageView;

    .line 34
    .line 35
    iput-object v1, v0, Lh6/l$b$a;->c:Landroid/widget/ImageView;

    .line 36
    .line 37
    const v1, 0x7f0a04b5

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    check-cast v1, Landroid/widget/TextView;

    .line 45
    .line 46
    iput-object v1, v0, Lh6/l$b$a;->b:Landroid/widget/TextView;

    .line 47
    .line 48
    const v1, 0x7f0a04b7

    .line 49
    .line 50
    .line 51
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Landroid/widget/TextView;

    .line 56
    .line 57
    iput-object v1, v0, Lh6/l$b$a;->a:Landroid/widget/TextView;

    .line 58
    .line 59
    const v1, 0x7f0a04b9

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Landroid/widget/ImageView;

    .line 67
    .line 68
    iput-object v1, v0, Lh6/l$b$a;->e:Landroid/widget/ImageView;

    .line 69
    .line 70
    const v1, 0x7f0a06cc

    .line 71
    .line 72
    .line 73
    invoke-virtual {p2, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    check-cast v1, Landroid/widget/ImageView;

    .line 78
    .line 79
    iput-object v1, v0, Lh6/l$b$a;->d:Landroid/widget/ImageView;

    .line 80
    .line 81
    invoke-virtual {p2, v0}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_0
    invoke-virtual {p2}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    check-cast v0, Lh6/l$b$a;

    .line 90
    .line 91
    :goto_0
    iget-object v1, p0, Lh6/l$b;->a:Ljava/util/List;

    .line 92
    .line 93
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v1

    .line 97
    check-cast v1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;

    .line 98
    .line 99
    iget-object v2, p0, Lh6/l$b;->d:Lh6/l;

    .line 100
    .line 101
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getIcon()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v3

    .line 105
    iget-object v4, v0, Lh6/l$b$a;->c:Landroid/widget/ImageView;

    .line 106
    .line 107
    invoke-static {v2, v3, v4}, Lh6/l;->t1(Lh6/l;Ljava/lang/String;Landroid/widget/ImageView;)V

    .line 108
    .line 109
    .line 110
    iget-object v2, v0, Lh6/l$b$a;->b:Landroid/widget/TextView;

    .line 111
    .line 112
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getName()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v3

    .line 116
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 117
    .line 118
    .line 119
    iget-object v2, v0, Lh6/l$b$a;->a:Landroid/widget/TextView;

    .line 120
    .line 121
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getArtist()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 126
    .line 127
    .line 128
    iget-object v2, v0, Lh6/l$b$a;->d:Landroid/widget/ImageView;

    .line 129
    .line 130
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    invoke-virtual {v2, v3}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 135
    .line 136
    .line 137
    iget-object v2, v0, Lh6/l$b$a;->d:Landroid/widget/ImageView;

    .line 138
    .line 139
    invoke-virtual {v2, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 140
    .line 141
    .line 142
    const-string v2, "MQA"

    .line 143
    .line 144
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getFormat()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    if-eqz v2, :cond_1

    .line 153
    .line 154
    iget-object v2, v0, Lh6/l$b$a;->e:Landroid/widget/ImageView;

    .line 155
    .line 156
    const/4 v3, 0x0

    .line 157
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 158
    .line 159
    .line 160
    goto :goto_1

    .line 161
    :cond_1
    iget-object v2, v0, Lh6/l$b$a;->e:Landroid/widget/ImageView;

    .line 162
    .line 163
    const/16 v3, 0x8

    .line 164
    .line 165
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 166
    .line 167
    .line 168
    :goto_1
    iget v2, p0, Lh6/l$b;->c:I

    .line 169
    .line 170
    if-eq v2, p1, :cond_2

    .line 171
    .line 172
    iget-object v2, p0, Lh6/l$b;->b:Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 173
    .line 174
    if-eqz v2, :cond_3

    .line 175
    .line 176
    iget-object v2, v2, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->id:Ljava/lang/String;

    .line 177
    .line 178
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 179
    .line 180
    .line 181
    move-result-object v3

    .line 182
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result v2

    .line 186
    if-eqz v2, :cond_3

    .line 187
    .line 188
    :cond_2
    iget-object v2, p0, Lh6/l$b;->d:Lh6/l;

    .line 189
    .line 190
    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    iget-object v3, v0, Lh6/l$b$a;->b:Landroid/widget/TextView;

    .line 195
    .line 196
    invoke-static {v2, v3}, Lcom/auraudio/music/tools/AnimationTool;->setCurPlayAnimation(Landroid/content/Context;Landroid/widget/TextView;)V

    .line 197
    .line 198
    .line 199
    :cond_3
    iget v2, p0, Lh6/l$b;->c:I

    .line 200
    .line 201
    if-ne v2, p1, :cond_4

    .line 202
    .line 203
    iget-object p1, p0, Lh6/l$b;->b:Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;

    .line 204
    .line 205
    if-eqz p1, :cond_4

    .line 206
    .line 207
    iget-object p1, p1, Lcom/auraudio/music/smartplayer/online/sony/SonyLocalAudioInfo;->id:Ljava/lang/String;

    .line 208
    .line 209
    invoke-virtual {v1}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyAudioInfoBean;->getId()Ljava/lang/String;

    .line 210
    .line 211
    .line 212
    move-result-object v1

    .line 213
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result p1

    .line 217
    if-nez p1, :cond_5

    .line 218
    .line 219
    :cond_4
    iget-object p1, v0, Lh6/l$b$a;->b:Landroid/widget/TextView;

    .line 220
    .line 221
    invoke-virtual {p1, p3, p3, p3, p3}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    .line 222
    .line 223
    .line 224
    :cond_5
    return-object p2
.end method

.method public onClick(Landroid/view/View;)V
    .locals 3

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
    iget-object v0, p0, Lh6/l$b;->d:Lh6/l;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lh6/l$b;->d:Lh6/l;

    .line 18
    .line 19
    invoke-static {v1}, Lh6/l;->u1(Lh6/l;)Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    const/16 v2, 0x8

    .line 24
    .line 25
    invoke-static {v0, v2, v1, p1}, Lcom/auraudio/music/onlinesource/sonyhires/d;->K(Landroid/content/Context;ILcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
